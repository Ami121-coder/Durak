package com.badlogic.gdx.scenes.scene2d.actions;

/* loaded from: classes.dex */
public class ScaleToAction extends TemporalAction {
    private float endX;
    private float endY;
    private float startX;
    private float startY;

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    protected void begin() {
        this.startX = this.target.getScaleX();
        this.startY = this.target.getScaleY();
    }

    public float getX() {
        return this.endX;
    }

    public float getY() {
        return this.endY;
    }

    public void setScale(float f4) {
        this.endX = f4;
        this.endY = f4;
    }

    public void setScale(float f4, float f5) {
        this.endX = f4;
        this.endY = f5;
    }

    public void setX(float f4) {
        this.endX = f4;
    }

    public void setY(float f4) {
        this.endY = f4;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    protected void update(float f4) {
        float f5;
        float f6;
        if (f4 == 0.0f) {
            f6 = this.startX;
            f5 = this.startY;
        } else if (f4 == 1.0f) {
            f6 = this.endX;
            f5 = this.endY;
        } else {
            float f7 = this.startX;
            float f8 = f7 + ((this.endX - f7) * f4);
            float f9 = this.startY;
            f5 = f9 + ((this.endY - f9) * f4);
            f6 = f8;
        }
        this.target.setScale(f6, f5);
    }
}
