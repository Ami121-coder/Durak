package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.utils.Null;

/* loaded from: classes.dex */
public class FloatAction extends TemporalAction {
    private float end;
    private float start;
    private float value;

    public FloatAction() {
        this.start = 0.0f;
        this.end = 1.0f;
    }

    public FloatAction(float f4, float f5) {
        this.start = f4;
        this.end = f5;
    }

    public FloatAction(float f4, float f5, float f6) {
        super(f6);
        this.start = f4;
        this.end = f5;
    }

    public FloatAction(float f4, float f5, float f6, @Null Interpolation interpolation) {
        super(f6, interpolation);
        this.start = f4;
        this.end = f5;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    protected void begin() {
        this.value = this.start;
    }

    public float getEnd() {
        return this.end;
    }

    public float getStart() {
        return this.start;
    }

    public float getValue() {
        return this.value;
    }

    public void setEnd(float f4) {
        this.end = f4;
    }

    public void setStart(float f4) {
        this.start = f4;
    }

    public void setValue(float f4) {
        this.value = f4;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    protected void update(float f4) {
        if (f4 == 0.0f) {
            this.value = this.start;
        } else if (f4 == 1.0f) {
            this.value = this.end;
        } else {
            float f5 = this.start;
            this.value = f5 + ((this.end - f5) * f4);
        }
    }
}
