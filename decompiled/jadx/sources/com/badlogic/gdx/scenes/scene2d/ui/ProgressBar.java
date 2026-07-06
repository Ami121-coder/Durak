package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Disableable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.Pools;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ProgressBar extends Widget implements Disableable {
    private float animateDuration;
    private float animateFromValue;
    private Interpolation animateInterpolation;
    private float animateTime;
    boolean disabled;
    float max;
    float min;
    float position;
    private boolean programmaticChangeEvents;
    private boolean round;
    float stepSize;
    private ProgressBarStyle style;
    private float value;
    final boolean vertical;
    private Interpolation visualInterpolation;

    /* loaded from: classes.dex */
    public static class ProgressBarStyle {

        @Null
        public Drawable background;

        @Null
        public Drawable disabledBackground;

        @Null
        public Drawable disabledKnob;

        @Null
        public Drawable disabledKnobAfter;

        @Null
        public Drawable disabledKnobBefore;

        @Null
        public Drawable knob;

        @Null
        public Drawable knobAfter;

        @Null
        public Drawable knobBefore;

        public ProgressBarStyle() {
        }

        public ProgressBarStyle(ProgressBarStyle progressBarStyle) {
            this.background = progressBarStyle.background;
            this.disabledBackground = progressBarStyle.disabledBackground;
            this.knob = progressBarStyle.knob;
            this.disabledKnob = progressBarStyle.disabledKnob;
            this.knobBefore = progressBarStyle.knobBefore;
            this.disabledKnobBefore = progressBarStyle.disabledKnobBefore;
            this.knobAfter = progressBarStyle.knobAfter;
            this.disabledKnobAfter = progressBarStyle.disabledKnobAfter;
        }

        public ProgressBarStyle(@Null Drawable drawable, @Null Drawable drawable2) {
            this.background = drawable;
            this.knob = drawable2;
        }
    }

    public ProgressBar(float f4, float f5, float f6, boolean z4, ProgressBarStyle progressBarStyle) {
        Interpolation interpolation = Interpolation.linear;
        this.animateInterpolation = interpolation;
        this.visualInterpolation = interpolation;
        this.round = true;
        this.programmaticChangeEvents = true;
        if (f4 > f5) {
            throw new IllegalArgumentException(Application.s("ఞ") + f4 + Application.s("ట") + f5);
        }
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException(Application.s("ఝ") + f6);
        }
        setStyle(progressBarStyle);
        this.min = f4;
        this.max = f5;
        this.stepSize = f6;
        this.vertical = z4;
        this.value = f4;
        setSize(getPrefWidth(), getPrefHeight());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ProgressBar(float r7, float r8, float r9, boolean r10, com.badlogic.gdx.scenes.scene2d.ui.Skin r11) {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "ఠ"
            java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)
            r0.append(r1)
            if (r10 == 0) goto L17
            java.lang.String r1 = "డ"
            java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)
            goto L1d
        L17:
            java.lang.String r1 = "ఢ"
            java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)
        L1d:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.Class<com.badlogic.gdx.scenes.scene2d.ui.ProgressBar$ProgressBarStyle> r1 = com.badlogic.gdx.scenes.scene2d.ui.ProgressBar.ProgressBarStyle.class
            java.lang.Object r11 = r11.get(r0, r1)
            r5 = r11
            com.badlogic.gdx.scenes.scene2d.ui.ProgressBar$ProgressBarStyle r5 = (com.badlogic.gdx.scenes.scene2d.ui.ProgressBar.ProgressBarStyle) r5
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.scenes.scene2d.ui.ProgressBar.<init>(float, float, float, boolean, com.badlogic.gdx.scenes.scene2d.ui.Skin):void");
    }

    public ProgressBar(float f4, float f5, float f6, boolean z4, Skin skin, String str) {
        this(f4, f5, f6, z4, (ProgressBarStyle) skin.get(str, ProgressBarStyle.class));
    }

    private void drawRound(Batch batch, Drawable drawable, float f4, float f5, float f6, float f7) {
        if (this.round) {
            f4 = (float) Math.floor(f4);
            f5 = (float) Math.floor(f5);
            f6 = (float) Math.ceil(f6);
            f7 = (float) Math.ceil(f7);
        }
        drawable.draw(batch, f4, f5, f6, f7);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f4) {
        super.act(f4);
        float f5 = this.animateTime;
        if (f5 > 0.0f) {
            this.animateTime = f5 - f4;
            Stage stage = getStage();
            if (stage == null || !stage.getActionsRequestRendering()) {
                return;
            }
            Gdx.graphics.requestRendering();
        }
    }

    protected float clamp(float f4) {
        return MathUtils.clamp(f4, this.min, this.max);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float f4) {
        float f5;
        Drawable drawable;
        float f6;
        Drawable drawable2 = this.style.knob;
        Drawable knobDrawable = getKnobDrawable();
        Drawable backgroundDrawable = getBackgroundDrawable();
        Drawable knobBeforeDrawable = getKnobBeforeDrawable();
        Drawable knobAfterDrawable = getKnobAfterDrawable();
        Color color = getColor();
        float x4 = getX();
        float y4 = getY();
        float width = getWidth();
        float height = getHeight();
        float f7 = 0.0f;
        float minHeight = drawable2 == null ? 0.0f : drawable2.getMinHeight();
        float minWidth = drawable2 == null ? 0.0f : drawable2.getMinWidth();
        float visualPercent = getVisualPercent();
        batch.setColor(color.f8773r, color.f8772g, color.f8771b, color.a * f4);
        if (!this.vertical) {
            if (backgroundDrawable != null) {
                drawRound(batch, backgroundDrawable, x4, Math.round(((height - backgroundDrawable.getMinHeight()) * 0.5f) + y4), width, Math.round(backgroundDrawable.getMinHeight()));
                f5 = backgroundDrawable.getLeftWidth();
                width -= backgroundDrawable.getRightWidth() + f5;
            } else {
                f5 = 0.0f;
            }
            float f8 = width - minWidth;
            float clamp = MathUtils.clamp(f8 * visualPercent, 0.0f, f8);
            this.position = f5 + clamp;
            float f9 = minWidth * 0.5f;
            if (knobBeforeDrawable != null) {
                drawRound(batch, knobBeforeDrawable, x4 + f5, y4 + ((height - knobBeforeDrawable.getMinHeight()) * 0.5f), clamp + f9, knobBeforeDrawable.getMinHeight());
            }
            if (knobAfterDrawable != null) {
                drawRound(batch, knobAfterDrawable, this.position + x4 + f9, y4 + ((height - knobAfterDrawable.getMinHeight()) * 0.5f), f8 - (this.round ? (float) Math.ceil(clamp - f9) : clamp - f9), knobAfterDrawable.getMinHeight());
            }
            if (knobDrawable != null) {
                float minWidth2 = knobDrawable.getMinWidth();
                float minHeight2 = knobDrawable.getMinHeight();
                drawRound(batch, knobDrawable, x4 + this.position + ((minWidth - minWidth2) * 0.5f), y4 + ((height - minHeight2) * 0.5f), minWidth2, minHeight2);
                return;
            }
            return;
        }
        if (backgroundDrawable != null) {
            drawable = knobDrawable;
            f6 = 0.0f;
            drawRound(batch, backgroundDrawable, x4 + ((width - backgroundDrawable.getMinWidth()) * 0.5f), y4, backgroundDrawable.getMinWidth(), height);
            float topHeight = backgroundDrawable.getTopHeight();
            f7 = backgroundDrawable.getBottomHeight();
            height -= topHeight + f7;
        } else {
            drawable = knobDrawable;
            f6 = 0.0f;
        }
        float f10 = height - minHeight;
        float clamp2 = MathUtils.clamp(f10 * visualPercent, f6, f10);
        this.position = f7 + clamp2;
        float f11 = minHeight * 0.5f;
        if (knobBeforeDrawable != null) {
            drawRound(batch, knobBeforeDrawable, x4 + ((width - knobBeforeDrawable.getMinWidth()) * 0.5f), y4 + f7, knobBeforeDrawable.getMinWidth(), clamp2 + f11);
        }
        if (knobAfterDrawable != null) {
            drawRound(batch, knobAfterDrawable, x4 + ((width - knobAfterDrawable.getMinWidth()) * 0.5f), this.position + y4 + f11, knobAfterDrawable.getMinWidth(), f10 - (this.round ? (float) Math.ceil(clamp2 - f11) : clamp2 - f11));
        }
        if (drawable != null) {
            float minWidth3 = drawable.getMinWidth();
            float minHeight3 = drawable.getMinHeight();
            drawRound(batch, drawable, x4 + ((width - minWidth3) * 0.5f), y4 + this.position + ((minHeight - minHeight3) * 0.5f), minWidth3, minHeight3);
        }
    }

    @Null
    protected Drawable getBackgroundDrawable() {
        Drawable drawable;
        return (!this.disabled || (drawable = this.style.disabledBackground) == null) ? this.style.background : drawable;
    }

    protected Drawable getKnobAfterDrawable() {
        Drawable drawable;
        return (!this.disabled || (drawable = this.style.disabledKnobAfter) == null) ? this.style.knobAfter : drawable;
    }

    protected Drawable getKnobBeforeDrawable() {
        Drawable drawable;
        return (!this.disabled || (drawable = this.style.disabledKnobBefore) == null) ? this.style.knobBefore : drawable;
    }

    @Null
    protected Drawable getKnobDrawable() {
        Drawable drawable;
        return (!this.disabled || (drawable = this.style.disabledKnob) == null) ? this.style.knob : drawable;
    }

    protected float getKnobPosition() {
        return this.position;
    }

    public float getMaxValue() {
        return this.max;
    }

    public float getMinValue() {
        return this.min;
    }

    public float getPercent() {
        float f4 = this.min;
        float f5 = this.max;
        if (f4 == f5) {
            return 0.0f;
        }
        return (this.value - f4) / (f5 - f4);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        if (this.vertical) {
            return 140.0f;
        }
        Drawable drawable = this.style.knob;
        Drawable backgroundDrawable = getBackgroundDrawable();
        return Math.max(drawable == null ? 0.0f : drawable.getMinHeight(), backgroundDrawable != null ? backgroundDrawable.getMinHeight() : 0.0f);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        if (!this.vertical) {
            return 140.0f;
        }
        Drawable drawable = this.style.knob;
        Drawable backgroundDrawable = getBackgroundDrawable();
        return Math.max(drawable == null ? 0.0f : drawable.getMinWidth(), backgroundDrawable != null ? backgroundDrawable.getMinWidth() : 0.0f);
    }

    public float getStepSize() {
        return this.stepSize;
    }

    public ProgressBarStyle getStyle() {
        return this.style;
    }

    public float getValue() {
        return this.value;
    }

    public float getVisualPercent() {
        if (this.min == this.max) {
            return 0.0f;
        }
        Interpolation interpolation = this.visualInterpolation;
        float visualValue = getVisualValue();
        float f4 = this.min;
        return interpolation.apply((visualValue - f4) / (this.max - f4));
    }

    public float getVisualValue() {
        float f4 = this.animateTime;
        return f4 > 0.0f ? this.animateInterpolation.apply(this.animateFromValue, this.value, 1.0f - (f4 / this.animateDuration)) : this.value;
    }

    public boolean isAnimating() {
        return this.animateTime > 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Disableable
    public boolean isDisabled() {
        return this.disabled;
    }

    public boolean isVertical() {
        return this.vertical;
    }

    protected float round(float f4) {
        return Math.round(f4 / this.stepSize) * this.stepSize;
    }

    public void setAnimateDuration(float f4) {
        this.animateDuration = f4;
    }

    public void setAnimateInterpolation(Interpolation interpolation) {
        if (interpolation == null) {
            throw new IllegalArgumentException(Application.s("ణ"));
        }
        this.animateInterpolation = interpolation;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Disableable
    public void setDisabled(boolean z4) {
        this.disabled = z4;
    }

    public void setProgrammaticChangeEvents(boolean z4) {
        this.programmaticChangeEvents = z4;
    }

    public void setRange(float f4, float f5) {
        if (f4 > f5) {
            throw new IllegalArgumentException(Application.s("త") + f4 + Application.s("థ") + f5);
        }
        this.min = f4;
        this.max = f5;
        float f6 = this.value;
        if (f6 < f4) {
            setValue(f4);
        } else if (f6 > f5) {
            setValue(f5);
        }
    }

    public void setRound(boolean z4) {
        this.round = z4;
    }

    public void setStepSize(float f4) {
        if (f4 > 0.0f) {
            this.stepSize = f4;
            return;
        }
        throw new IllegalArgumentException(Application.s("ద") + f4);
    }

    public void setStyle(ProgressBarStyle progressBarStyle) {
        if (progressBarStyle == null) {
            throw new IllegalArgumentException(Application.s("ధ"));
        }
        this.style = progressBarStyle;
        invalidateHierarchy();
    }

    public boolean setValue(float f4) {
        float clamp = clamp(round(f4));
        float f5 = this.value;
        if (clamp == f5) {
            return false;
        }
        float visualValue = getVisualValue();
        this.value = clamp;
        if (this.programmaticChangeEvents) {
            ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent) Pools.obtain(ChangeListener.ChangeEvent.class);
            boolean fire = fire(changeEvent);
            Pools.free(changeEvent);
            if (fire) {
                this.value = f5;
                return false;
            }
        }
        float f6 = this.animateDuration;
        if (f6 <= 0.0f) {
            return true;
        }
        this.animateFromValue = visualValue;
        this.animateTime = f6;
        return true;
    }

    public void setVisualInterpolation(Interpolation interpolation) {
        this.visualInterpolation = interpolation;
    }

    public void updateVisualValue() {
        this.animateTime = 0.0f;
    }
}
