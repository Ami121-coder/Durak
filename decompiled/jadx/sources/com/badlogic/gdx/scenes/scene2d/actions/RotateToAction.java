package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.math.MathUtils;

/* loaded from: classes.dex */
public class RotateToAction extends TemporalAction {
    private float end;
    private float start;
    private boolean useShortestDirection;

    public RotateToAction() {
        this.useShortestDirection = false;
    }

    public RotateToAction(boolean z4) {
        this.useShortestDirection = z4;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    protected void begin() {
        this.start = this.target.getRotation();
    }

    public float getRotation() {
        return this.end;
    }

    public boolean isUseShortestDirection() {
        return this.useShortestDirection;
    }

    public void setRotation(float f4) {
        this.end = f4;
    }

    public void setUseShortestDirection(boolean z4) {
        this.useShortestDirection = z4;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    protected void update(float f4) {
        float f5;
        if (f4 == 0.0f) {
            f5 = this.start;
        } else if (f4 == 1.0f) {
            f5 = this.end;
        } else if (this.useShortestDirection) {
            f5 = MathUtils.lerpAngleDeg(this.start, this.end, f4);
        } else {
            float f6 = this.start;
            f5 = f6 + ((this.end - f6) * f4);
        }
        this.target.setRotation(f5);
    }
}
