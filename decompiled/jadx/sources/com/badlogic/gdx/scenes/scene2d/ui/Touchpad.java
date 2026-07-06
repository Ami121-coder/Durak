package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.Pools;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class Touchpad extends Widget {
    private final Circle deadzoneBounds;
    private float deadzoneRadius;
    private final Circle knobBounds;
    private final Vector2 knobPercent;
    private final Vector2 knobPosition;
    boolean resetOnTouchUp;
    private TouchpadStyle style;
    private final Circle touchBounds;
    boolean touched;

    /* loaded from: classes.dex */
    public static class TouchpadStyle {

        @Null
        public Drawable background;

        @Null
        public Drawable knob;

        public TouchpadStyle() {
        }

        public TouchpadStyle(TouchpadStyle touchpadStyle) {
            this.background = touchpadStyle.background;
            this.knob = touchpadStyle.knob;
        }

        public TouchpadStyle(@Null Drawable drawable, @Null Drawable drawable2) {
            this.background = drawable;
            this.knob = drawable2;
        }
    }

    public Touchpad(float f4, Skin skin) {
        this(f4, (TouchpadStyle) skin.get(TouchpadStyle.class));
    }

    public Touchpad(float f4, Skin skin, String str) {
        this(f4, (TouchpadStyle) skin.get(str, TouchpadStyle.class));
    }

    public Touchpad(float f4, TouchpadStyle touchpadStyle) {
        this.resetOnTouchUp = true;
        this.knobBounds = new Circle(0.0f, 0.0f, 0.0f);
        this.touchBounds = new Circle(0.0f, 0.0f, 0.0f);
        this.deadzoneBounds = new Circle(0.0f, 0.0f, 0.0f);
        Vector2 vector2 = new Vector2();
        this.knobPosition = vector2;
        this.knobPercent = new Vector2();
        if (f4 < 0.0f) {
            throw new IllegalArgumentException(Application.s("ಎ"));
        }
        this.deadzoneRadius = f4;
        vector2.set(getWidth() / 2.0f, getHeight() / 2.0f);
        setStyle(touchpadStyle);
        setSize(getPrefWidth(), getPrefHeight());
        addListener(new InputListener() { // from class: com.badlogic.gdx.scenes.scene2d.ui.Touchpad.1
            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent inputEvent, float f5, float f6, int i4, int i5) {
                Touchpad touchpad = Touchpad.this;
                if (touchpad.touched) {
                    return false;
                }
                touchpad.touched = true;
                touchpad.calculatePositionAndValue(f5, f6, false);
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchDragged(InputEvent inputEvent, float f5, float f6, int i4) {
                Touchpad.this.calculatePositionAndValue(f5, f6, false);
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent inputEvent, float f5, float f6, int i4, int i5) {
                Touchpad touchpad = Touchpad.this;
                touchpad.touched = false;
                touchpad.calculatePositionAndValue(f5, f6, touchpad.resetOnTouchUp);
            }
        });
    }

    void calculatePositionAndValue(float f4, float f5, boolean z4) {
        Vector2 vector2 = this.knobPosition;
        float f6 = vector2.f8838x;
        float f7 = vector2.f8839y;
        Vector2 vector22 = this.knobPercent;
        float f8 = vector22.f8838x;
        float f9 = vector22.f8839y;
        Circle circle = this.knobBounds;
        float f10 = circle.f8811x;
        float f11 = circle.f8812y;
        vector2.set(f10, f11);
        this.knobPercent.set(0.0f, 0.0f);
        if (!z4 && !this.deadzoneBounds.contains(f4, f5)) {
            Vector2 vector23 = this.knobPercent;
            float f12 = f4 - f10;
            float f13 = this.knobBounds.radius;
            vector23.set(f12 / f13, (f5 - f11) / f13);
            float len = this.knobPercent.len();
            if (len > 1.0f) {
                this.knobPercent.scl(1.0f / len);
            }
            if (this.knobBounds.contains(f4, f5)) {
                this.knobPosition.set(f4, f5);
            } else {
                Vector2 scl = this.knobPosition.set(this.knobPercent).nor().scl(this.knobBounds.radius);
                Circle circle2 = this.knobBounds;
                scl.add(circle2.f8811x, circle2.f8812y);
            }
        }
        Vector2 vector24 = this.knobPercent;
        if (f8 == vector24.f8838x && f9 == vector24.f8839y) {
            return;
        }
        ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent) Pools.obtain(ChangeListener.ChangeEvent.class);
        if (fire(changeEvent)) {
            this.knobPercent.set(f8, f9);
            this.knobPosition.set(f6, f7);
        }
        Pools.free(changeEvent);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float f4) {
        validate();
        Color color = getColor();
        batch.setColor(color.f8773r, color.f8772g, color.f8771b, color.a * f4);
        float x4 = getX();
        float y4 = getY();
        float width = getWidth();
        float height = getHeight();
        Drawable drawable = this.style.background;
        if (drawable != null) {
            drawable.draw(batch, x4, y4, width, height);
        }
        Drawable drawable2 = this.style.knob;
        if (drawable2 != null) {
            drawable2.draw(batch, x4 + (this.knobPosition.f8838x - (drawable2.getMinWidth() / 2.0f)), y4 + (this.knobPosition.f8839y - (drawable2.getMinHeight() / 2.0f)), drawable2.getMinWidth(), drawable2.getMinHeight());
        }
    }

    public float getKnobPercentX() {
        return this.knobPercent.f8838x;
    }

    public float getKnobPercentY() {
        return this.knobPercent.f8839y;
    }

    public float getKnobX() {
        return this.knobPosition.f8838x;
    }

    public float getKnobY() {
        return this.knobPosition.f8839y;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        Drawable drawable = this.style.background;
        if (drawable != null) {
            return drawable.getMinHeight();
        }
        return 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        Drawable drawable = this.style.background;
        if (drawable != null) {
            return drawable.getMinWidth();
        }
        return 0.0f;
    }

    public boolean getResetOnTouchUp() {
        return this.resetOnTouchUp;
    }

    public TouchpadStyle getStyle() {
        return this.style;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public Actor hit(float f4, float f5, boolean z4) {
        if ((!z4 || getTouchable() == Touchable.enabled) && isVisible() && this.touchBounds.contains(f4, f5)) {
            return this;
        }
        return null;
    }

    public boolean isTouched() {
        return this.touched;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float min = Math.min(width, height);
        this.touchBounds.set(width, height, min);
        Drawable drawable = this.style.knob;
        if (drawable != null) {
            min -= Math.max(drawable.getMinWidth(), this.style.knob.getMinHeight()) / 2.0f;
        }
        this.knobBounds.set(width, height, min);
        this.deadzoneBounds.set(width, height, this.deadzoneRadius);
        this.knobPosition.set(width, height);
        this.knobPercent.set(0.0f, 0.0f);
    }

    public void setDeadzone(float f4) {
        if (f4 < 0.0f) {
            throw new IllegalArgumentException(Application.s("ಎ"));
        }
        this.deadzoneRadius = f4;
        invalidate();
    }

    public void setResetOnTouchUp(boolean z4) {
        this.resetOnTouchUp = z4;
    }

    public void setStyle(TouchpadStyle touchpadStyle) {
        if (touchpadStyle == null) {
            throw new IllegalArgumentException(Application.s("ಏ"));
        }
        this.style = touchpadStyle;
        invalidateHierarchy();
    }
}
