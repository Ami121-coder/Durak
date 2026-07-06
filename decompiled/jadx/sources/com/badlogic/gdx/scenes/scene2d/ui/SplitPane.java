package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Null;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class SplitPane extends WidgetGroup {
    boolean cursorOverHandle;

    @Null
    private Actor firstWidget;
    private final Rectangle firstWidgetBounds;
    final Rectangle handleBounds;
    Vector2 handlePosition;
    Vector2 lastPoint;
    float maxAmount;
    float minAmount;

    @Null
    private Actor secondWidget;
    private final Rectangle secondWidgetBounds;
    float splitAmount;
    SplitPaneStyle style;
    private final Rectangle tempScissors;
    boolean vertical;

    /* loaded from: classes.dex */
    public static class SplitPaneStyle {
        public Drawable handle;

        public SplitPaneStyle() {
        }

        public SplitPaneStyle(SplitPaneStyle splitPaneStyle) {
            this.handle = splitPaneStyle.handle;
        }

        public SplitPaneStyle(Drawable drawable) {
            this.handle = drawable;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SplitPane(@com.badlogic.gdx.utils.Null com.badlogic.gdx.scenes.scene2d.Actor r9, @com.badlogic.gdx.utils.Null com.badlogic.gdx.scenes.scene2d.Actor r10, boolean r11, com.badlogic.gdx.scenes.scene2d.ui.Skin r12) {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "౹"
            java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)
            r0.append(r1)
            if (r11 == 0) goto L17
            java.lang.String r1 = "౺"
            java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)
            goto L1d
        L17:
            java.lang.String r1 = "౻"
            java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)
        L1d:
            r0.append(r1)
            java.lang.String r7 = r0.toString()
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.scenes.scene2d.ui.SplitPane.<init>(com.badlogic.gdx.scenes.scene2d.Actor, com.badlogic.gdx.scenes.scene2d.Actor, boolean, com.badlogic.gdx.scenes.scene2d.ui.Skin):void");
    }

    public SplitPane(@Null Actor actor, @Null Actor actor2, boolean z4, Skin skin, String str) {
        this(actor, actor2, z4, (SplitPaneStyle) skin.get(str, SplitPaneStyle.class));
    }

    public SplitPane(@Null Actor actor, @Null Actor actor2, boolean z4, SplitPaneStyle splitPaneStyle) {
        this.splitAmount = 0.5f;
        this.maxAmount = 1.0f;
        this.firstWidgetBounds = new Rectangle();
        this.secondWidgetBounds = new Rectangle();
        this.handleBounds = new Rectangle();
        this.tempScissors = new Rectangle();
        this.lastPoint = new Vector2();
        this.handlePosition = new Vector2();
        this.vertical = z4;
        setStyle(splitPaneStyle);
        setFirstWidget(actor);
        setSecondWidget(actor2);
        setSize(getPrefWidth(), getPrefHeight());
        initialize();
    }

    private void calculateHorizBoundsAndPositions() {
        Drawable drawable = this.style.handle;
        float height = getHeight();
        float width = getWidth() - drawable.getMinWidth();
        float f4 = (int) (this.splitAmount * width);
        float minWidth = drawable.getMinWidth();
        this.firstWidgetBounds.set(0.0f, 0.0f, f4, height);
        this.secondWidgetBounds.set(f4 + minWidth, 0.0f, width - f4, height);
        this.handleBounds.set(f4, 0.0f, minWidth, height);
    }

    private void calculateVertBoundsAndPositions() {
        Drawable drawable = this.style.handle;
        float width = getWidth();
        float height = getHeight();
        float minHeight = height - drawable.getMinHeight();
        float f4 = (int) (this.splitAmount * minHeight);
        float f5 = minHeight - f4;
        float minHeight2 = drawable.getMinHeight();
        this.firstWidgetBounds.set(0.0f, height - f4, width, f4);
        this.secondWidgetBounds.set(0.0f, 0.0f, width, f5);
        this.handleBounds.set(0.0f, f5, width, minHeight2);
    }

    private void initialize() {
        addListener(new InputListener() { // from class: com.badlogic.gdx.scenes.scene2d.ui.SplitPane.1
            int draggingPointer = -1;

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean mouseMoved(InputEvent inputEvent, float f4, float f5) {
                SplitPane splitPane = SplitPane.this;
                splitPane.cursorOverHandle = splitPane.handleBounds.contains(f4, f5);
                return false;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
                if (this.draggingPointer != -1) {
                    return false;
                }
                if ((i4 == 0 && i5 != 0) || !SplitPane.this.handleBounds.contains(f4, f5)) {
                    return false;
                }
                this.draggingPointer = i4;
                SplitPane.this.lastPoint.set(f4, f5);
                SplitPane splitPane = SplitPane.this;
                Vector2 vector2 = splitPane.handlePosition;
                Rectangle rectangle = splitPane.handleBounds;
                vector2.set(rectangle.f8836x, rectangle.f8837y);
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchDragged(InputEvent inputEvent, float f4, float f5, int i4) {
                if (i4 != this.draggingPointer) {
                    return;
                }
                SplitPane splitPane = SplitPane.this;
                Drawable drawable = splitPane.style.handle;
                if (splitPane.vertical) {
                    float f6 = f5 - splitPane.lastPoint.f8839y;
                    float height = splitPane.getHeight() - drawable.getMinHeight();
                    Vector2 vector2 = SplitPane.this.handlePosition;
                    float f7 = vector2.f8839y + f6;
                    vector2.f8839y = f7;
                    float min = Math.min(height, Math.max(0.0f, f7));
                    SplitPane splitPane2 = SplitPane.this;
                    splitPane2.splitAmount = 1.0f - (min / height);
                    splitPane2.lastPoint.set(f4, f5);
                } else {
                    float f8 = f4 - splitPane.lastPoint.f8838x;
                    float width = splitPane.getWidth() - drawable.getMinWidth();
                    Vector2 vector22 = SplitPane.this.handlePosition;
                    float f9 = vector22.f8838x + f8;
                    vector22.f8838x = f9;
                    float min2 = Math.min(width, Math.max(0.0f, f9));
                    SplitPane splitPane3 = SplitPane.this;
                    splitPane3.splitAmount = min2 / width;
                    splitPane3.lastPoint.set(f4, f5);
                }
                SplitPane.this.invalidate();
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
                if (i4 == this.draggingPointer) {
                    this.draggingPointer = -1;
                }
            }
        });
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void addActor(Actor actor) {
        throw new UnsupportedOperationException(Application.s("౼"));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void addActorAt(int i4, Actor actor) {
        throw new UnsupportedOperationException(Application.s("౼"));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void addActorBefore(Actor actor, Actor actor2) {
        throw new UnsupportedOperationException(Application.s("౼"));
    }

    protected void clampSplitAmount() {
        float f4 = this.minAmount;
        float f5 = this.maxAmount;
        if (this.vertical) {
            float height = getHeight() - this.style.handle.getMinHeight();
            Object obj = this.firstWidget;
            if (obj instanceof Layout) {
                f4 = Math.max(f4, Math.min(((Layout) obj).getMinHeight() / height, 1.0f));
            }
            Object obj2 = this.secondWidget;
            if (obj2 instanceof Layout) {
                f5 = Math.min(f5, 1.0f - Math.min(((Layout) obj2).getMinHeight() / height, 1.0f));
            }
        } else {
            float width = getWidth() - this.style.handle.getMinWidth();
            Object obj3 = this.firstWidget;
            if (obj3 instanceof Layout) {
                f4 = Math.max(f4, Math.min(((Layout) obj3).getMinWidth() / width, 1.0f));
            }
            Object obj4 = this.secondWidget;
            if (obj4 instanceof Layout) {
                f5 = Math.min(f5, 1.0f - Math.min(((Layout) obj4).getMinWidth() / width, 1.0f));
            }
        }
        if (f4 > f5) {
            this.splitAmount = (f4 + f5) * 0.5f;
        } else {
            this.splitAmount = Math.max(Math.min(this.splitAmount, f5), f4);
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float f4) {
        Stage stage = getStage();
        if (stage == null) {
            return;
        }
        validate();
        Color color = getColor();
        float f5 = color.a * f4;
        applyTransform(batch, computeTransform());
        Actor actor = this.firstWidget;
        if (actor != null && actor.isVisible()) {
            batch.flush();
            stage.calculateScissors(this.firstWidgetBounds, this.tempScissors);
            if (ScissorStack.pushScissors(this.tempScissors)) {
                this.firstWidget.draw(batch, f5);
                batch.flush();
                ScissorStack.popScissors();
            }
        }
        Actor actor2 = this.secondWidget;
        if (actor2 != null && actor2.isVisible()) {
            batch.flush();
            stage.calculateScissors(this.secondWidgetBounds, this.tempScissors);
            if (ScissorStack.pushScissors(this.tempScissors)) {
                this.secondWidget.draw(batch, f5);
                batch.flush();
                ScissorStack.popScissors();
            }
        }
        batch.setColor(color.f8773r, color.f8772g, color.f8771b, f5);
        Drawable drawable = this.style.handle;
        Rectangle rectangle = this.handleBounds;
        drawable.draw(batch, rectangle.f8836x, rectangle.f8837y, rectangle.width, rectangle.height);
        resetTransform(batch);
    }

    public float getMaxSplitAmount() {
        return this.maxAmount;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinHeight() {
        Object obj = this.firstWidget;
        float minHeight = obj instanceof Layout ? ((Layout) obj).getMinHeight() : 0.0f;
        Object obj2 = this.secondWidget;
        float minHeight2 = obj2 instanceof Layout ? ((Layout) obj2).getMinHeight() : 0.0f;
        return !this.vertical ? Math.max(minHeight, minHeight2) : minHeight + this.style.handle.getMinHeight() + minHeight2;
    }

    public float getMinSplitAmount() {
        return this.minAmount;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinWidth() {
        Object obj = this.firstWidget;
        float minWidth = obj instanceof Layout ? ((Layout) obj).getMinWidth() : 0.0f;
        Object obj2 = this.secondWidget;
        float minWidth2 = obj2 instanceof Layout ? ((Layout) obj2).getMinWidth() : 0.0f;
        return this.vertical ? Math.max(minWidth, minWidth2) : minWidth + this.style.handle.getMinWidth() + minWidth2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        Actor actor = this.firstWidget;
        float prefHeight = actor == 0 ? 0.0f : actor instanceof Layout ? ((Layout) actor).getPrefHeight() : actor.getHeight();
        Actor actor2 = this.secondWidget;
        float prefHeight2 = actor2 != 0 ? actor2 instanceof Layout ? ((Layout) actor2).getPrefHeight() : actor2.getHeight() : 0.0f;
        return !this.vertical ? Math.max(prefHeight, prefHeight2) : prefHeight + this.style.handle.getMinHeight() + prefHeight2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        Actor actor = this.firstWidget;
        float prefWidth = actor == 0 ? 0.0f : actor instanceof Layout ? ((Layout) actor).getPrefWidth() : actor.getWidth();
        Actor actor2 = this.secondWidget;
        float prefWidth2 = actor2 != 0 ? actor2 instanceof Layout ? ((Layout) actor2).getPrefWidth() : actor2.getWidth() : 0.0f;
        return this.vertical ? Math.max(prefWidth, prefWidth2) : prefWidth + this.style.handle.getMinWidth() + prefWidth2;
    }

    public float getSplitAmount() {
        return this.splitAmount;
    }

    public SplitPaneStyle getStyle() {
        return this.style;
    }

    public boolean isCursorOverHandle() {
        return this.cursorOverHandle;
    }

    public boolean isVertical() {
        return this.vertical;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        clampSplitAmount();
        if (this.vertical) {
            calculateVertBoundsAndPositions();
        } else {
            calculateHorizBoundsAndPositions();
        }
        Actor actor = this.firstWidget;
        if (actor != 0) {
            Rectangle rectangle = this.firstWidgetBounds;
            actor.setBounds(rectangle.f8836x, rectangle.f8837y, rectangle.width, rectangle.height);
            if (actor instanceof Layout) {
                ((Layout) actor).validate();
            }
        }
        Actor actor2 = this.secondWidget;
        if (actor2 != 0) {
            Rectangle rectangle2 = this.secondWidgetBounds;
            actor2.setBounds(rectangle2.f8836x, rectangle2.f8837y, rectangle2.width, rectangle2.height);
            if (actor2 instanceof Layout) {
                ((Layout) actor2).validate();
            }
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor) {
        if (actor == null) {
            throw new IllegalArgumentException(Application.s("౽"));
        }
        if (actor == this.firstWidget) {
            setFirstWidget(null);
            return true;
        }
        if (actor == this.secondWidget) {
            setSecondWidget(null);
        }
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor, boolean z4) {
        if (actor == null) {
            throw new IllegalArgumentException(Application.s("౽"));
        }
        if (actor == this.firstWidget) {
            super.removeActor(actor, z4);
            this.firstWidget = null;
            invalidate();
            return true;
        }
        if (actor != this.secondWidget) {
            return false;
        }
        super.removeActor(actor, z4);
        this.secondWidget = null;
        invalidate();
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public Actor removeActorAt(int i4, boolean z4) {
        Actor removeActorAt = super.removeActorAt(i4, z4);
        if (removeActorAt == this.firstWidget) {
            super.removeActor(removeActorAt, z4);
            this.firstWidget = null;
            invalidate();
        } else if (removeActorAt == this.secondWidget) {
            super.removeActor(removeActorAt, z4);
            this.secondWidget = null;
            invalidate();
        }
        return removeActorAt;
    }

    public void setFirstWidget(@Null Actor actor) {
        Actor actor2 = this.firstWidget;
        if (actor2 != null) {
            super.removeActor(actor2);
        }
        this.firstWidget = actor;
        if (actor != null) {
            super.addActor(actor);
        }
        invalidate();
    }

    public void setMaxSplitAmount(float f4) {
        if (f4 < 0.0f || f4 > 1.0f) {
            throw new GdxRuntimeException(Application.s("౾"));
        }
        this.maxAmount = f4;
    }

    public void setMinSplitAmount(float f4) {
        if (f4 < 0.0f || f4 > 1.0f) {
            throw new GdxRuntimeException(Application.s("౿"));
        }
        this.minAmount = f4;
    }

    public void setSecondWidget(@Null Actor actor) {
        Actor actor2 = this.secondWidget;
        if (actor2 != null) {
            super.removeActor(actor2);
        }
        this.secondWidget = actor;
        if (actor != null) {
            super.addActor(actor);
        }
        invalidate();
    }

    public void setSplitAmount(float f4) {
        this.splitAmount = f4;
        invalidate();
    }

    public void setStyle(SplitPaneStyle splitPaneStyle) {
        this.style = splitPaneStyle;
        invalidateHierarchy();
    }

    public void setVertical(boolean z4) {
        if (this.vertical == z4) {
            return;
        }
        this.vertical = z4;
        invalidateHierarchy();
    }
}
