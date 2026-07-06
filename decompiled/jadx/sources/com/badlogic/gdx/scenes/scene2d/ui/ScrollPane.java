package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener;
import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
import com.badlogic.gdx.utils.Null;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ScrollPane extends WidgetGroup {
    private Actor actor;
    final Rectangle actorArea;
    private final Rectangle actorCullingArea;
    float amountX;
    float amountY;
    boolean cancelTouchFocus;
    private boolean clamp;
    boolean disableX;
    boolean disableY;
    int draggingPointer;
    float fadeAlpha;
    float fadeAlphaSeconds;
    float fadeDelay;
    float fadeDelaySeconds;
    boolean fadeScrollBars;
    boolean flickScroll;
    private ActorGestureListener flickScrollListener;
    float flingTime;
    float flingTimer;
    private boolean forceScrollX;
    private boolean forceScrollY;
    final Rectangle hKnobBounds;
    final Rectangle hScrollBounds;
    boolean hScrollOnBottom;
    final Vector2 lastPoint;
    float maxX;
    float maxY;
    private float overscrollDistance;
    private float overscrollSpeedMax;
    private float overscrollSpeedMin;
    private boolean overscrollX;
    private boolean overscrollY;
    boolean scrollBarTouch;
    boolean scrollX;
    boolean scrollY;
    private boolean scrollbarsOnTop;
    boolean smoothScrolling;
    private ScrollPaneStyle style;
    boolean touchScrollH;
    boolean touchScrollV;
    final Rectangle vKnobBounds;
    final Rectangle vScrollBounds;
    boolean vScrollOnRight;
    private boolean variableSizeKnobs;
    float velocityX;
    float velocityY;
    float visualAmountX;
    float visualAmountY;

    /* loaded from: classes.dex */
    public static class ScrollPaneStyle {

        @Null
        public Drawable background;

        @Null
        public Drawable corner;

        @Null
        public Drawable hScroll;

        @Null
        public Drawable hScrollKnob;

        @Null
        public Drawable vScroll;

        @Null
        public Drawable vScrollKnob;

        public ScrollPaneStyle() {
        }

        public ScrollPaneStyle(ScrollPaneStyle scrollPaneStyle) {
            this.background = scrollPaneStyle.background;
            this.corner = scrollPaneStyle.corner;
            this.hScroll = scrollPaneStyle.hScroll;
            this.hScrollKnob = scrollPaneStyle.hScrollKnob;
            this.vScroll = scrollPaneStyle.vScroll;
            this.vScrollKnob = scrollPaneStyle.vScrollKnob;
        }

        public ScrollPaneStyle(@Null Drawable drawable, @Null Drawable drawable2, @Null Drawable drawable3, @Null Drawable drawable4, @Null Drawable drawable5) {
            this.background = drawable;
            this.hScroll = drawable2;
            this.hScrollKnob = drawable3;
            this.vScroll = drawable4;
            this.vScrollKnob = drawable5;
        }
    }

    public ScrollPane(@Null Actor actor) {
        this(actor, new ScrollPaneStyle());
    }

    public ScrollPane(@Null Actor actor, ScrollPaneStyle scrollPaneStyle) {
        this.actorArea = new Rectangle();
        this.hScrollBounds = new Rectangle();
        this.hKnobBounds = new Rectangle();
        this.vScrollBounds = new Rectangle();
        this.vKnobBounds = new Rectangle();
        this.actorCullingArea = new Rectangle();
        this.vScrollOnRight = true;
        this.hScrollOnBottom = true;
        this.lastPoint = new Vector2();
        this.fadeScrollBars = true;
        this.smoothScrolling = true;
        this.scrollBarTouch = true;
        this.fadeAlphaSeconds = 1.0f;
        this.fadeDelaySeconds = 1.0f;
        this.cancelTouchFocus = true;
        this.flickScroll = true;
        this.flingTime = 1.0f;
        this.overscrollX = true;
        this.overscrollY = true;
        this.overscrollDistance = 50.0f;
        this.overscrollSpeedMin = 30.0f;
        this.overscrollSpeedMax = 200.0f;
        this.clamp = true;
        this.variableSizeKnobs = true;
        this.draggingPointer = -1;
        if (scrollPaneStyle == null) {
            throw new IllegalArgumentException(Application.s("న"));
        }
        this.style = scrollPaneStyle;
        setActor(actor);
        setSize(150.0f, 150.0f);
        addCaptureListener();
        ActorGestureListener flickScrollListener = getFlickScrollListener();
        this.flickScrollListener = flickScrollListener;
        addListener(flickScrollListener);
        addScrollListener();
    }

    public ScrollPane(@Null Actor actor, Skin skin) {
        this(actor, (ScrollPaneStyle) skin.get(ScrollPaneStyle.class));
    }

    public ScrollPane(@Null Actor actor, Skin skin, String str) {
        this(actor, (ScrollPaneStyle) skin.get(str, ScrollPaneStyle.class));
    }

    private void updateActorPosition() {
        Rectangle rectangle = this.actorArea;
        float f4 = rectangle.f8836x - (this.scrollX ? (int) this.visualAmountX : 0);
        float f5 = rectangle.f8837y - ((int) (this.scrollY ? this.maxY - this.visualAmountY : this.maxY));
        this.actor.setPosition(f4, f5);
        Object obj = this.actor;
        if (obj instanceof Cullable) {
            Rectangle rectangle2 = this.actorCullingArea;
            Rectangle rectangle3 = this.actorArea;
            rectangle2.f8836x = rectangle3.f8836x - f4;
            rectangle2.f8837y = rectangle3.f8837y - f5;
            rectangle2.width = rectangle3.width;
            rectangle2.height = rectangle3.height;
            ((Cullable) obj).setCullingArea(rectangle2);
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f4) {
        boolean z4;
        Stage stage;
        super.act(f4);
        boolean isPanning = this.flickScrollListener.getGestureDetector().isPanning();
        float f5 = this.fadeAlpha;
        boolean z5 = true;
        if (f5 <= 0.0f || !this.fadeScrollBars || isPanning || this.touchScrollH || this.touchScrollV) {
            z4 = false;
        } else {
            float f6 = this.fadeDelay - f4;
            this.fadeDelay = f6;
            if (f6 <= 0.0f) {
                this.fadeAlpha = Math.max(0.0f, f5 - f4);
            }
            z4 = true;
        }
        if (this.flingTimer > 0.0f) {
            setScrollbarsVisible(true);
            float f7 = this.flingTimer / this.flingTime;
            this.amountX -= (this.velocityX * f7) * f4;
            this.amountY -= (this.velocityY * f7) * f4;
            clamp();
            float f8 = this.amountX;
            float f9 = this.overscrollDistance;
            if (f8 == (-f9)) {
                this.velocityX = 0.0f;
            }
            if (f8 >= this.maxX + f9) {
                this.velocityX = 0.0f;
            }
            float f10 = this.amountY;
            if (f10 == (-f9)) {
                this.velocityY = 0.0f;
            }
            if (f10 >= this.maxY + f9) {
                this.velocityY = 0.0f;
            }
            float f11 = this.flingTimer - f4;
            this.flingTimer = f11;
            if (f11 <= 0.0f) {
                this.velocityX = 0.0f;
                this.velocityY = 0.0f;
            }
            z4 = true;
        }
        if (!this.smoothScrolling || this.flingTimer > 0.0f || isPanning || ((this.touchScrollH && (!this.scrollX || this.maxX / (this.hScrollBounds.width - this.hKnobBounds.width) <= this.actorArea.width * 0.1f)) || (this.touchScrollV && (!this.scrollY || this.maxY / (this.vScrollBounds.height - this.vKnobBounds.height) <= this.actorArea.height * 0.1f)))) {
            float f12 = this.visualAmountX;
            float f13 = this.amountX;
            if (f12 != f13) {
                visualScrollX(f13);
            }
            float f14 = this.visualAmountY;
            float f15 = this.amountY;
            if (f14 != f15) {
                visualScrollY(f15);
            }
        } else {
            float f16 = this.visualAmountX;
            float f17 = this.amountX;
            if (f16 != f17) {
                if (f16 < f17) {
                    visualScrollX(Math.min(f17, f16 + Math.max(f4 * 200.0f, (f17 - f16) * 7.0f * f4)));
                } else {
                    visualScrollX(Math.max(f17, f16 - Math.max(f4 * 200.0f, ((f16 - f17) * 7.0f) * f4)));
                }
                z4 = true;
            }
            float f18 = this.visualAmountY;
            float f19 = this.amountY;
            if (f18 != f19) {
                if (f18 < f19) {
                    visualScrollY(Math.min(f19, f18 + Math.max(200.0f * f4, (f19 - f18) * 7.0f * f4)));
                } else {
                    visualScrollY(Math.max(f19, f18 - Math.max(200.0f * f4, ((f18 - f19) * 7.0f) * f4)));
                }
                z4 = true;
            }
        }
        if (!isPanning) {
            if (this.overscrollX && this.scrollX) {
                float f20 = this.amountX;
                if (f20 < 0.0f) {
                    setScrollbarsVisible(true);
                    float f21 = this.amountX;
                    float f22 = this.overscrollSpeedMin;
                    float f23 = f21 + ((f22 + (((this.overscrollSpeedMax - f22) * (-f21)) / this.overscrollDistance)) * f4);
                    this.amountX = f23;
                    if (f23 > 0.0f) {
                        scrollX(0.0f);
                    }
                } else if (f20 > this.maxX) {
                    setScrollbarsVisible(true);
                    float f24 = this.amountX;
                    float f25 = this.overscrollSpeedMin;
                    float f26 = this.overscrollSpeedMax - f25;
                    float f27 = this.maxX;
                    float f28 = f24 - ((f25 + ((f26 * (-(f27 - f24))) / this.overscrollDistance)) * f4);
                    this.amountX = f28;
                    if (f28 < f27) {
                        scrollX(f27);
                    }
                }
                z4 = true;
            }
            if (this.overscrollY && this.scrollY) {
                float f29 = this.amountY;
                if (f29 < 0.0f) {
                    setScrollbarsVisible(true);
                    float f30 = this.amountY;
                    float f31 = this.overscrollSpeedMin;
                    float f32 = f30 + ((f31 + (((this.overscrollSpeedMax - f31) * (-f30)) / this.overscrollDistance)) * f4);
                    this.amountY = f32;
                    if (f32 > 0.0f) {
                        scrollY(0.0f);
                    }
                } else if (f29 > this.maxY) {
                    setScrollbarsVisible(true);
                    float f33 = this.amountY;
                    float f34 = this.overscrollSpeedMin;
                    float f35 = this.overscrollSpeedMax - f34;
                    float f36 = this.maxY;
                    float f37 = f33 - ((f34 + ((f35 * (-(f36 - f33))) / this.overscrollDistance)) * f4);
                    this.amountY = f37;
                    if (f37 < f36) {
                        scrollY(f36);
                    }
                }
                if (z5 || (stage = getStage()) == null || !stage.getActionsRequestRendering()) {
                    return;
                }
                Gdx.graphics.requestRendering();
                return;
            }
        }
        z5 = z4;
        if (z5) {
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActor(Actor actor) {
        throw new UnsupportedOperationException(Application.s("\u0c29"));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorAfter(Actor actor, Actor actor2) {
        throw new UnsupportedOperationException(Application.s("\u0c29"));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorAt(int i4, Actor actor) {
        throw new UnsupportedOperationException(Application.s("\u0c29"));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorBefore(Actor actor, Actor actor2) {
        throw new UnsupportedOperationException(Application.s("\u0c29"));
    }

    protected void addCaptureListener() {
        addCaptureListener(new InputListener() { // from class: com.badlogic.gdx.scenes.scene2d.ui.ScrollPane.1
            private float handlePosition;

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean mouseMoved(InputEvent inputEvent, float f4, float f5) {
                ScrollPane scrollPane = ScrollPane.this;
                if (scrollPane.flickScroll) {
                    return false;
                }
                scrollPane.setScrollbarsVisible(true);
                return false;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
                ScrollPane scrollPane = ScrollPane.this;
                if (scrollPane.draggingPointer != -1) {
                    return false;
                }
                if (i4 == 0 && i5 != 0) {
                    return false;
                }
                if (scrollPane.getStage() != null) {
                    ScrollPane.this.getStage().setScrollFocus(ScrollPane.this);
                }
                ScrollPane scrollPane2 = ScrollPane.this;
                if (!scrollPane2.flickScroll) {
                    scrollPane2.setScrollbarsVisible(true);
                }
                ScrollPane scrollPane3 = ScrollPane.this;
                if (scrollPane3.fadeAlpha == 0.0f) {
                    return false;
                }
                if (scrollPane3.scrollBarTouch && scrollPane3.scrollX && scrollPane3.hScrollBounds.contains(f4, f5)) {
                    inputEvent.stop();
                    ScrollPane.this.setScrollbarsVisible(true);
                    if (!ScrollPane.this.hKnobBounds.contains(f4, f5)) {
                        ScrollPane scrollPane4 = ScrollPane.this;
                        scrollPane4.setScrollX(scrollPane4.amountX + (scrollPane4.actorArea.width * (f4 >= scrollPane4.hKnobBounds.f8836x ? 1 : -1)));
                        return true;
                    }
                    ScrollPane.this.lastPoint.set(f4, f5);
                    ScrollPane scrollPane5 = ScrollPane.this;
                    this.handlePosition = scrollPane5.hKnobBounds.f8836x;
                    scrollPane5.touchScrollH = true;
                    scrollPane5.draggingPointer = i4;
                    return true;
                }
                ScrollPane scrollPane6 = ScrollPane.this;
                if (!scrollPane6.scrollBarTouch || !scrollPane6.scrollY || !scrollPane6.vScrollBounds.contains(f4, f5)) {
                    return false;
                }
                inputEvent.stop();
                ScrollPane.this.setScrollbarsVisible(true);
                if (!ScrollPane.this.vKnobBounds.contains(f4, f5)) {
                    ScrollPane scrollPane7 = ScrollPane.this;
                    scrollPane7.setScrollY(scrollPane7.amountY + (scrollPane7.actorArea.height * (f5 < scrollPane7.vKnobBounds.f8837y ? 1 : -1)));
                    return true;
                }
                ScrollPane.this.lastPoint.set(f4, f5);
                ScrollPane scrollPane8 = ScrollPane.this;
                this.handlePosition = scrollPane8.vKnobBounds.f8837y;
                scrollPane8.touchScrollV = true;
                scrollPane8.draggingPointer = i4;
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchDragged(InputEvent inputEvent, float f4, float f5, int i4) {
                ScrollPane scrollPane = ScrollPane.this;
                if (i4 != scrollPane.draggingPointer) {
                    return;
                }
                if (scrollPane.touchScrollH) {
                    float f6 = this.handlePosition + (f4 - scrollPane.lastPoint.f8838x);
                    this.handlePosition = f6;
                    float max = Math.max(scrollPane.hScrollBounds.f8836x, f6);
                    ScrollPane scrollPane2 = ScrollPane.this;
                    Rectangle rectangle = scrollPane2.hScrollBounds;
                    float min = Math.min((rectangle.f8836x + rectangle.width) - scrollPane2.hKnobBounds.width, max);
                    ScrollPane scrollPane3 = ScrollPane.this;
                    Rectangle rectangle2 = scrollPane3.hScrollBounds;
                    float f7 = rectangle2.width - scrollPane3.hKnobBounds.width;
                    if (f7 != 0.0f) {
                        scrollPane3.setScrollPercentX((min - rectangle2.f8836x) / f7);
                    }
                    ScrollPane.this.lastPoint.set(f4, f5);
                    return;
                }
                if (scrollPane.touchScrollV) {
                    float f8 = this.handlePosition + (f5 - scrollPane.lastPoint.f8839y);
                    this.handlePosition = f8;
                    float max2 = Math.max(scrollPane.vScrollBounds.f8837y, f8);
                    ScrollPane scrollPane4 = ScrollPane.this;
                    Rectangle rectangle3 = scrollPane4.vScrollBounds;
                    float min2 = Math.min((rectangle3.f8837y + rectangle3.height) - scrollPane4.vKnobBounds.height, max2);
                    ScrollPane scrollPane5 = ScrollPane.this;
                    Rectangle rectangle4 = scrollPane5.vScrollBounds;
                    float f9 = rectangle4.height - scrollPane5.vKnobBounds.height;
                    if (f9 != 0.0f) {
                        scrollPane5.setScrollPercentY(1.0f - ((min2 - rectangle4.f8837y) / f9));
                    }
                    ScrollPane.this.lastPoint.set(f4, f5);
                }
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
                ScrollPane scrollPane = ScrollPane.this;
                if (i4 != scrollPane.draggingPointer) {
                    return;
                }
                scrollPane.cancel();
            }
        });
    }

    protected void addScrollListener() {
        addListener(new InputListener() { // from class: com.badlogic.gdx.scenes.scene2d.ui.ScrollPane.3
            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean scrolled(InputEvent inputEvent, float f4, float f5, float f6, float f7) {
                inputEvent.cancel();
                ScrollPane.this.setScrollbarsVisible(true);
                ScrollPane scrollPane = ScrollPane.this;
                boolean z4 = scrollPane.scrollY;
                if (!z4 && !scrollPane.scrollX) {
                    return false;
                }
                if (z4) {
                    if (!scrollPane.scrollX && f7 == 0.0f) {
                        f7 = f6;
                    }
                    f7 = f6;
                    f6 = f7;
                } else {
                    if (scrollPane.scrollX && f6 == 0.0f) {
                        f6 = f7;
                    }
                    f7 = f6;
                    f6 = f7;
                }
                scrollPane.setScrollY(scrollPane.amountY + (scrollPane.getMouseWheelY() * f6));
                ScrollPane scrollPane2 = ScrollPane.this;
                scrollPane2.setScrollX(scrollPane2.amountX + (scrollPane2.getMouseWheelX() * f7));
                return true;
            }
        });
    }

    public void cancel() {
        this.draggingPointer = -1;
        this.touchScrollH = false;
        this.touchScrollV = false;
        this.flickScrollListener.getGestureDetector().cancel();
    }

    public void cancelTouchFocus() {
        Stage stage = getStage();
        if (stage != null) {
            stage.cancelTouchFocusExcept(this.flickScrollListener, this);
        }
    }

    void clamp() {
        float clamp;
        float clamp2;
        if (this.clamp) {
            if (this.overscrollX) {
                float f4 = this.amountX;
                float f5 = this.overscrollDistance;
                clamp = MathUtils.clamp(f4, -f5, this.maxX + f5);
            } else {
                clamp = MathUtils.clamp(this.amountX, 0.0f, this.maxX);
            }
            scrollX(clamp);
            if (this.overscrollY) {
                float f6 = this.amountY;
                float f7 = this.overscrollDistance;
                clamp2 = MathUtils.clamp(f6, -f7, this.maxY + f7);
            } else {
                clamp2 = MathUtils.clamp(this.amountY, 0.0f, this.maxY);
            }
            scrollY(clamp2);
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float f4) {
        if (this.actor == null) {
            return;
        }
        validate();
        applyTransform(batch, computeTransform());
        if (this.scrollX) {
            this.hKnobBounds.f8836x = this.hScrollBounds.f8836x + ((int) ((r1.width - r0.width) * getVisualScrollPercentX()));
        }
        if (this.scrollY) {
            this.vKnobBounds.f8837y = this.vScrollBounds.f8837y + ((int) ((r1.height - r0.height) * (1.0f - getVisualScrollPercentY())));
        }
        updateActorPosition();
        Color color = getColor();
        float f5 = color.a * f4;
        if (this.style.background != null) {
            batch.setColor(color.f8773r, color.f8772g, color.f8771b, f5);
            this.style.background.draw(batch, 0.0f, 0.0f, getWidth(), getHeight());
        }
        batch.flush();
        Rectangle rectangle = this.actorArea;
        if (clipBegin(rectangle.f8836x, rectangle.f8837y, rectangle.width, rectangle.height)) {
            drawChildren(batch, f4);
            batch.flush();
            clipEnd();
        }
        batch.setColor(color.f8773r, color.f8772g, color.f8771b, f5);
        if (this.fadeScrollBars) {
            f5 *= Interpolation.fade.apply(this.fadeAlpha / this.fadeAlphaSeconds);
        }
        drawScrollBars(batch, color.f8773r, color.f8772g, color.f8771b, f5);
        resetTransform(batch);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebug(ShapeRenderer shapeRenderer) {
        drawDebugBounds(shapeRenderer);
        applyTransform(shapeRenderer, computeTransform());
        Rectangle rectangle = this.actorArea;
        if (clipBegin(rectangle.f8836x, rectangle.f8837y, rectangle.width, rectangle.height)) {
            drawDebugChildren(shapeRenderer);
            shapeRenderer.flush();
            clipEnd();
        }
        resetTransform(shapeRenderer);
    }

    protected void drawScrollBars(Batch batch, float f4, float f5, float f6, float f7) {
        Drawable drawable;
        if (f7 <= 0.0f) {
            return;
        }
        batch.setColor(f4, f5, f6, f7);
        boolean z4 = false;
        boolean z5 = this.scrollX && this.hKnobBounds.width > 0.0f;
        if (this.scrollY && this.vKnobBounds.height > 0.0f) {
            z4 = true;
        }
        if (z5) {
            if (z4 && (drawable = this.style.corner) != null) {
                Rectangle rectangle = this.hScrollBounds;
                float f8 = rectangle.f8836x + rectangle.width;
                float f9 = rectangle.f8837y;
                Rectangle rectangle2 = this.vScrollBounds;
                drawable.draw(batch, f8, f9, rectangle2.width, rectangle2.f8837y);
            }
            Drawable drawable2 = this.style.hScroll;
            if (drawable2 != null) {
                Rectangle rectangle3 = this.hScrollBounds;
                drawable2.draw(batch, rectangle3.f8836x, rectangle3.f8837y, rectangle3.width, rectangle3.height);
            }
            Drawable drawable3 = this.style.hScrollKnob;
            if (drawable3 != null) {
                Rectangle rectangle4 = this.hKnobBounds;
                drawable3.draw(batch, rectangle4.f8836x, rectangle4.f8837y, rectangle4.width, rectangle4.height);
            }
        }
        if (z4) {
            Drawable drawable4 = this.style.vScroll;
            if (drawable4 != null) {
                Rectangle rectangle5 = this.vScrollBounds;
                drawable4.draw(batch, rectangle5.f8836x, rectangle5.f8837y, rectangle5.width, rectangle5.height);
            }
            Drawable drawable5 = this.style.vScrollKnob;
            if (drawable5 != null) {
                Rectangle rectangle6 = this.vKnobBounds;
                drawable5.draw(batch, rectangle6.f8836x, rectangle6.f8837y, rectangle6.width, rectangle6.height);
            }
        }
    }

    public void fling(float f4, float f5, float f6) {
        this.flingTimer = f4;
        this.velocityX = f5;
        this.velocityY = f6;
    }

    @Null
    public Actor getActor() {
        return this.actor;
    }

    public boolean getFadeScrollBars() {
        return this.fadeScrollBars;
    }

    protected ActorGestureListener getFlickScrollListener() {
        return new ActorGestureListener() { // from class: com.badlogic.gdx.scenes.scene2d.ui.ScrollPane.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener
            public void fling(InputEvent inputEvent, float f4, float f5, int i4) {
                if (Math.abs(f4) <= 150.0f || !ScrollPane.this.scrollX) {
                    f4 = 0.0f;
                }
                float f6 = (Math.abs(f5) <= 150.0f || !ScrollPane.this.scrollY) ? 0.0f : -f5;
                if (f4 == 0.0f && f6 == 0.0f) {
                    return;
                }
                ScrollPane scrollPane = ScrollPane.this;
                if (scrollPane.cancelTouchFocus) {
                    scrollPane.cancelTouchFocus();
                }
                ScrollPane scrollPane2 = ScrollPane.this;
                scrollPane2.fling(scrollPane2.flingTime, f4, f6);
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener, com.badlogic.gdx.scenes.scene2d.EventListener
            public boolean handle(Event event) {
                if (super.handle(event)) {
                    if (((InputEvent) event).getType() != InputEvent.Type.touchDown) {
                        return true;
                    }
                    ScrollPane.this.flingTimer = 0.0f;
                    return true;
                }
                if (!(event instanceof InputEvent) || !((InputEvent) event).isTouchFocusCancel()) {
                    return false;
                }
                ScrollPane.this.cancel();
                return false;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener
            public void pan(InputEvent inputEvent, float f4, float f5, float f6, float f7) {
                ScrollPane.this.setScrollbarsVisible(true);
                ScrollPane scrollPane = ScrollPane.this;
                if (!scrollPane.scrollX) {
                    f6 = 0.0f;
                }
                if (!scrollPane.scrollY) {
                    f7 = 0.0f;
                }
                scrollPane.amountX -= f6;
                scrollPane.amountY += f7;
                scrollPane.clamp();
                ScrollPane scrollPane2 = ScrollPane.this;
                if (scrollPane2.cancelTouchFocus) {
                    if (f6 == 0.0f && f7 == 0.0f) {
                        return;
                    }
                    scrollPane2.cancelTouchFocus();
                }
            }
        };
    }

    public float getMaxX() {
        return this.maxX;
    }

    public float getMaxY() {
        return this.maxY;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinHeight() {
        return 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinWidth() {
        return 0.0f;
    }

    protected float getMouseWheelX() {
        float f4 = this.actorArea.width;
        return Math.min(f4, Math.max(0.9f * f4, this.maxX * 0.1f) / 4.0f);
    }

    protected float getMouseWheelY() {
        float f4 = this.actorArea.height;
        return Math.min(f4, Math.max(0.9f * f4, this.maxY * 0.1f) / 4.0f);
    }

    public float getOverscrollDistance() {
        return this.overscrollDistance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        Actor actor = this.actor;
        float prefHeight = actor instanceof Layout ? ((Layout) actor).getPrefHeight() : actor != 0 ? actor.getHeight() : 0.0f;
        Drawable drawable = this.style.background;
        if (drawable != null) {
            prefHeight = Math.max(prefHeight + drawable.getTopHeight() + drawable.getBottomHeight(), drawable.getMinHeight());
        }
        if (!this.scrollX) {
            return prefHeight;
        }
        Drawable drawable2 = this.style.hScrollKnob;
        float minHeight = drawable2 != null ? drawable2.getMinHeight() : 0.0f;
        Drawable drawable3 = this.style.hScroll;
        if (drawable3 != null) {
            minHeight = Math.max(minHeight, drawable3.getMinHeight());
        }
        return prefHeight + minHeight;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        Actor actor = this.actor;
        float prefWidth = actor instanceof Layout ? ((Layout) actor).getPrefWidth() : actor != 0 ? actor.getWidth() : 0.0f;
        Drawable drawable = this.style.background;
        if (drawable != null) {
            prefWidth = Math.max(prefWidth + drawable.getLeftWidth() + drawable.getRightWidth(), drawable.getMinWidth());
        }
        if (!this.scrollY) {
            return prefWidth;
        }
        Drawable drawable2 = this.style.vScrollKnob;
        float minWidth = drawable2 != null ? drawable2.getMinWidth() : 0.0f;
        Drawable drawable3 = this.style.vScroll;
        if (drawable3 != null) {
            minWidth = Math.max(minWidth, drawable3.getMinWidth());
        }
        return prefWidth + minWidth;
    }

    public float getScrollBarHeight() {
        if (!this.scrollX) {
            return 0.0f;
        }
        Drawable drawable = this.style.hScrollKnob;
        float minHeight = drawable != null ? drawable.getMinHeight() : 0.0f;
        Drawable drawable2 = this.style.hScroll;
        return drawable2 != null ? Math.max(minHeight, drawable2.getMinHeight()) : minHeight;
    }

    public float getScrollBarWidth() {
        if (!this.scrollY) {
            return 0.0f;
        }
        Drawable drawable = this.style.vScrollKnob;
        float minWidth = drawable != null ? drawable.getMinWidth() : 0.0f;
        Drawable drawable2 = this.style.vScroll;
        return drawable2 != null ? Math.max(minWidth, drawable2.getMinWidth()) : minWidth;
    }

    public float getScrollHeight() {
        return this.actorArea.height;
    }

    public float getScrollPercentX() {
        float f4 = this.maxX;
        if (f4 == 0.0f) {
            return 0.0f;
        }
        return MathUtils.clamp(this.amountX / f4, 0.0f, 1.0f);
    }

    public float getScrollPercentY() {
        float f4 = this.maxY;
        if (f4 == 0.0f) {
            return 0.0f;
        }
        return MathUtils.clamp(this.amountY / f4, 0.0f, 1.0f);
    }

    public float getScrollWidth() {
        return this.actorArea.width;
    }

    public float getScrollX() {
        return this.amountX;
    }

    public float getScrollY() {
        return this.amountY;
    }

    public ScrollPaneStyle getStyle() {
        return this.style;
    }

    public boolean getVariableSizeKnobs() {
        return this.variableSizeKnobs;
    }

    public float getVelocityX() {
        return this.velocityX;
    }

    public float getVelocityY() {
        return this.velocityY;
    }

    public float getVisualScrollPercentX() {
        float f4 = this.maxX;
        if (f4 == 0.0f) {
            return 0.0f;
        }
        return MathUtils.clamp(this.visualAmountX / f4, 0.0f, 1.0f);
    }

    public float getVisualScrollPercentY() {
        float f4 = this.maxY;
        if (f4 == 0.0f) {
            return 0.0f;
        }
        return MathUtils.clamp(this.visualAmountY / f4, 0.0f, 1.0f);
    }

    public float getVisualScrollX() {
        if (this.scrollX) {
            return this.visualAmountX;
        }
        return 0.0f;
    }

    public float getVisualScrollY() {
        if (this.scrollY) {
            return this.visualAmountY;
        }
        return 0.0f;
    }

    @Null
    @Deprecated
    public Actor getWidget() {
        return this.actor;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    @Null
    public Actor hit(float f4, float f5, boolean z4) {
        if (f4 < 0.0f || f4 >= getWidth() || f5 < 0.0f || f5 >= getHeight()) {
            return null;
        }
        if (z4 && getTouchable() == Touchable.enabled && isVisible()) {
            if (this.scrollX && this.touchScrollH && this.hScrollBounds.contains(f4, f5)) {
                return this;
            }
            if (this.scrollY && this.touchScrollV && this.vScrollBounds.contains(f4, f5)) {
                return this;
            }
        }
        return super.hit(f4, f5, z4);
    }

    public boolean isBottomEdge() {
        return !this.scrollY || this.amountY >= this.maxY;
    }

    public boolean isDragging() {
        return this.draggingPointer != -1;
    }

    public boolean isFlinging() {
        return this.flingTimer > 0.0f;
    }

    public boolean isForceScrollX() {
        return this.forceScrollX;
    }

    public boolean isForceScrollY() {
        return this.forceScrollY;
    }

    public boolean isLeftEdge() {
        return !this.scrollX || this.amountX <= 0.0f;
    }

    public boolean isPanning() {
        return this.flickScrollListener.getGestureDetector().isPanning();
    }

    public boolean isRightEdge() {
        return !this.scrollX || this.amountX >= this.maxX;
    }

    public boolean isScrollX() {
        return this.scrollX;
    }

    public boolean isScrollY() {
        return this.scrollY;
    }

    public boolean isScrollingDisabledX() {
        return this.disableX;
    }

    public boolean isScrollingDisabledY() {
        return this.disableY;
    }

    public boolean isTopEdge() {
        return !this.scrollY || this.amountY <= 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        float f4;
        float f5;
        float f6;
        float f7;
        float width;
        float height;
        float f8;
        ScrollPaneStyle scrollPaneStyle = this.style;
        Drawable drawable = scrollPaneStyle.background;
        Drawable drawable2 = scrollPaneStyle.hScrollKnob;
        Drawable drawable3 = scrollPaneStyle.vScrollKnob;
        if (drawable != null) {
            f5 = drawable.getLeftWidth();
            f6 = drawable.getRightWidth();
            f7 = drawable.getTopHeight();
            f4 = drawable.getBottomHeight();
        } else {
            f4 = 0.0f;
            f5 = 0.0f;
            f6 = 0.0f;
            f7 = 0.0f;
        }
        float width2 = getWidth();
        float height2 = getHeight() - f7;
        this.actorArea.set(f5, f4, (width2 - f5) - f6, height2 - f4);
        if (this.actor == null) {
            return;
        }
        float minHeight = drawable2 != null ? drawable2.getMinHeight() : 0.0f;
        Drawable drawable4 = this.style.hScroll;
        if (drawable4 != null) {
            minHeight = Math.max(minHeight, drawable4.getMinHeight());
        }
        float minWidth = drawable3 != null ? drawable3.getMinWidth() : 0.0f;
        Drawable drawable5 = this.style.vScroll;
        if (drawable5 != null) {
            minWidth = Math.max(minWidth, drawable5.getMinWidth());
        }
        Actor actor = this.actor;
        if (actor instanceof Layout) {
            Layout layout = (Layout) actor;
            width = layout.getPrefWidth();
            height = layout.getPrefHeight();
        } else {
            width = actor.getWidth();
            height = this.actor.getHeight();
        }
        boolean z4 = this.forceScrollX || (width > this.actorArea.width && !this.disableX);
        this.scrollX = z4;
        boolean z5 = this.forceScrollY || (height > this.actorArea.height && !this.disableY);
        this.scrollY = z5;
        if (this.scrollbarsOnTop) {
            f8 = f4;
        } else {
            if (z5) {
                Rectangle rectangle = this.actorArea;
                float f9 = rectangle.width - minWidth;
                rectangle.width = f9;
                f8 = f4;
                if (!this.vScrollOnRight) {
                    rectangle.f8836x += minWidth;
                }
                if (!z4 && width > f9 && !this.disableX) {
                    this.scrollX = true;
                }
            } else {
                f8 = f4;
            }
            if (this.scrollX) {
                Rectangle rectangle2 = this.actorArea;
                float f10 = rectangle2.height - minHeight;
                rectangle2.height = f10;
                if (this.hScrollOnBottom) {
                    rectangle2.f8837y += minHeight;
                }
                if (!z5 && height > f10 && !this.disableY) {
                    this.scrollY = true;
                    rectangle2.width -= minWidth;
                    if (!this.vScrollOnRight) {
                        rectangle2.f8836x += minWidth;
                    }
                }
            }
        }
        float max = this.disableX ? this.actorArea.width : Math.max(this.actorArea.width, width);
        float max2 = this.disableY ? this.actorArea.height : Math.max(this.actorArea.height, height);
        Rectangle rectangle3 = this.actorArea;
        float f11 = max - rectangle3.width;
        this.maxX = f11;
        this.maxY = max2 - rectangle3.height;
        scrollX(MathUtils.clamp(this.amountX, 0.0f, f11));
        scrollY(MathUtils.clamp(this.amountY, 0.0f, this.maxY));
        if (this.scrollX) {
            if (drawable2 != null) {
                this.hScrollBounds.set(this.scrollbarsOnTop ? f5 : this.actorArea.f8836x, this.hScrollOnBottom ? f8 : height2 - minHeight, this.actorArea.width, minHeight);
                if (this.scrollY && this.scrollbarsOnTop) {
                    Rectangle rectangle4 = this.hScrollBounds;
                    rectangle4.width -= minWidth;
                    if (!this.vScrollOnRight) {
                        rectangle4.f8836x += minWidth;
                    }
                }
                if (this.variableSizeKnobs) {
                    this.hKnobBounds.width = Math.max(drawable2.getMinWidth(), (int) ((this.hScrollBounds.width * this.actorArea.width) / max));
                } else {
                    this.hKnobBounds.width = drawable2.getMinWidth();
                }
                Rectangle rectangle5 = this.hKnobBounds;
                if (rectangle5.width > max) {
                    rectangle5.width = 0.0f;
                }
                rectangle5.height = drawable2.getMinHeight();
                this.hKnobBounds.f8836x = this.hScrollBounds.f8836x + ((int) ((r9.width - r3.width) * getScrollPercentX()));
                this.hKnobBounds.f8837y = this.hScrollBounds.f8837y;
            } else {
                this.hScrollBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.hKnobBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
        if (this.scrollY) {
            if (drawable3 != null) {
                this.vScrollBounds.set(this.vScrollOnRight ? (width2 - f6) - minWidth : f5, this.scrollbarsOnTop ? f8 : this.actorArea.f8837y, minWidth, this.actorArea.height);
                if (this.scrollX && this.scrollbarsOnTop) {
                    Rectangle rectangle6 = this.vScrollBounds;
                    rectangle6.height -= minHeight;
                    if (this.hScrollOnBottom) {
                        rectangle6.f8837y += minHeight;
                    }
                }
                this.vKnobBounds.width = drawable3.getMinWidth();
                if (this.variableSizeKnobs) {
                    this.vKnobBounds.height = Math.max(drawable3.getMinHeight(), (int) ((this.vScrollBounds.height * this.actorArea.height) / max2));
                } else {
                    this.vKnobBounds.height = drawable3.getMinHeight();
                }
                Rectangle rectangle7 = this.vKnobBounds;
                if (rectangle7.height > max2) {
                    rectangle7.height = 0.0f;
                }
                if (this.vScrollOnRight) {
                    f5 = (width2 - f6) - drawable3.getMinWidth();
                }
                rectangle7.f8836x = f5;
                this.vKnobBounds.f8837y = this.vScrollBounds.f8837y + ((int) ((r3.height - r1.height) * (1.0f - getScrollPercentY())));
            } else {
                this.vScrollBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.vKnobBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
        updateActorPosition();
        Actor actor2 = this.actor;
        if (actor2 instanceof Layout) {
            actor2.setSize(max, max2);
            ((Layout) this.actor).validate();
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor) {
        if (actor == null) {
            throw new IllegalArgumentException(Application.s("ప"));
        }
        if (actor != this.actor) {
            return false;
        }
        setActor(null);
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor, boolean z4) {
        if (actor == null) {
            throw new IllegalArgumentException(Application.s("ప"));
        }
        if (actor != this.actor) {
            return false;
        }
        this.actor = null;
        return super.removeActor(actor, z4);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public Actor removeActorAt(int i4, boolean z4) {
        Actor removeActorAt = super.removeActorAt(i4, z4);
        if (removeActorAt == this.actor) {
            this.actor = null;
        }
        return removeActorAt;
    }

    public void scrollTo(float f4, float f5, float f6, float f7) {
        scrollTo(f4, f5, f6, f7, false, false);
    }

    public void scrollTo(float f4, float f5, float f6, float f7, boolean z4, boolean z5) {
        validate();
        scrollX(MathUtils.clamp(z4 ? f4 + ((f6 - this.actorArea.width) / 2.0f) : MathUtils.clamp(this.amountX, f4, (f6 + f4) - this.actorArea.width), 0.0f, this.maxX));
        float f8 = this.amountY;
        float f9 = this.maxY - f5;
        scrollY(MathUtils.clamp(z5 ? f9 + ((this.actorArea.height + f7) / 2.0f) : MathUtils.clamp(f8, f7 + f9, f9 + this.actorArea.height), 0.0f, this.maxY));
    }

    protected void scrollX(float f4) {
        this.amountX = f4;
    }

    protected void scrollY(float f4) {
        this.amountY = f4;
    }

    public void setActor(@Null Actor actor) {
        Actor actor2 = this.actor;
        if (actor2 == this) {
            throw new IllegalArgumentException(Application.s("ఫ"));
        }
        if (actor2 != null) {
            super.removeActor(actor2);
        }
        this.actor = actor;
        if (actor != null) {
            super.addActor(actor);
        }
    }

    public void setCancelTouchFocus(boolean z4) {
        this.cancelTouchFocus = z4;
    }

    public void setClamp(boolean z4) {
        this.clamp = z4;
    }

    public void setFadeScrollBars(boolean z4) {
        if (this.fadeScrollBars == z4) {
            return;
        }
        this.fadeScrollBars = z4;
        if (!z4) {
            this.fadeAlpha = this.fadeAlphaSeconds;
        }
        invalidate();
    }

    public void setFlickScroll(boolean z4) {
        if (this.flickScroll == z4) {
            return;
        }
        this.flickScroll = z4;
        if (z4) {
            addListener(this.flickScrollListener);
        } else {
            removeListener(this.flickScrollListener);
        }
        invalidate();
    }

    public void setFlickScrollTapSquareSize(float f4) {
        this.flickScrollListener.getGestureDetector().setTapSquareSize(f4);
    }

    public void setFlingTime(float f4) {
        this.flingTime = f4;
    }

    public void setForceScroll(boolean z4, boolean z5) {
        this.forceScrollX = z4;
        this.forceScrollY = z5;
    }

    public void setOverscroll(boolean z4, boolean z5) {
        this.overscrollX = z4;
        this.overscrollY = z5;
    }

    public void setScrollBarPositions(boolean z4, boolean z5) {
        this.hScrollOnBottom = z4;
        this.vScrollOnRight = z5;
    }

    public void setScrollBarTouch(boolean z4) {
        this.scrollBarTouch = z4;
    }

    public void setScrollPercentX(float f4) {
        scrollX(this.maxX * MathUtils.clamp(f4, 0.0f, 1.0f));
    }

    public void setScrollPercentY(float f4) {
        scrollY(this.maxY * MathUtils.clamp(f4, 0.0f, 1.0f));
    }

    public void setScrollX(float f4) {
        scrollX(MathUtils.clamp(f4, 0.0f, this.maxX));
    }

    public void setScrollY(float f4) {
        scrollY(MathUtils.clamp(f4, 0.0f, this.maxY));
    }

    public void setScrollbarsOnTop(boolean z4) {
        this.scrollbarsOnTop = z4;
        invalidate();
    }

    public void setScrollbarsVisible(boolean z4) {
        if (z4) {
            this.fadeAlpha = this.fadeAlphaSeconds;
            this.fadeDelay = this.fadeDelaySeconds;
        } else {
            this.fadeAlpha = 0.0f;
            this.fadeDelay = 0.0f;
        }
    }

    public void setScrollingDisabled(boolean z4, boolean z5) {
        if (z4 == this.disableX && z5 == this.disableY) {
            return;
        }
        this.disableX = z4;
        this.disableY = z5;
        invalidate();
    }

    public void setSmoothScrolling(boolean z4) {
        this.smoothScrolling = z4;
    }

    public void setStyle(ScrollPaneStyle scrollPaneStyle) {
        if (scrollPaneStyle == null) {
            throw new IllegalArgumentException(Application.s("న"));
        }
        this.style = scrollPaneStyle;
        invalidateHierarchy();
    }

    public void setVariableSizeKnobs(boolean z4) {
        this.variableSizeKnobs = z4;
    }

    public void setVelocityX(float f4) {
        this.velocityX = f4;
    }

    public void setVelocityY(float f4) {
        this.velocityY = f4;
    }

    @Deprecated
    public void setWidget(@Null Actor actor) {
        setActor(actor);
    }

    public void setupFadeScrollBars(float f4, float f5) {
        this.fadeAlphaSeconds = f4;
        this.fadeDelaySeconds = f5;
    }

    public void setupOverscroll(float f4, float f5, float f6) {
        this.overscrollDistance = f4;
        this.overscrollSpeedMin = f5;
        this.overscrollSpeedMax = f6;
    }

    public void updateVisualScroll() {
        this.visualAmountX = this.amountX;
        this.visualAmountY = this.amountY;
    }

    protected void visualScrollX(float f4) {
        this.visualAmountX = f4;
    }

    protected void visualScrollY(float f4) {
        this.visualAmountY = f4;
    }
}
