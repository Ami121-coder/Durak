package com.badlogic.gdx.scenes.scene2d.actions;

/* loaded from: classes.dex */
public class MoveToAction extends TemporalAction {
    private int alignment = 12;
    private float endX;
    private float endY;
    private float startX;
    private float startY;

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    protected void begin() {
        this.startX = this.target.getX(this.alignment);
        this.startY = this.target.getY(this.alignment);
    }

    public int getAlignment() {
        return this.alignment;
    }

    public float getStartX() {
        return this.startX;
    }

    public float getStartY() {
        return this.startY;
    }

    public float getX() {
        return this.endX;
    }

    public float getY() {
        return this.endY;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction, com.badlogic.gdx.scenes.scene2d.Action, com.badlogic.gdx.utils.Pool.Poolable
    public void reset() {
        super.reset();
        this.alignment = 12;
    }

    public void setAlignment(int i4) {
        this.alignment = i4;
    }

    public void setPosition(float f4, float f5) {
        this.endX = f4;
        this.endY = f5;
    }

    public void setPosition(float f4, float f5, int i4) {
        this.endX = f4;
        this.endY = f5;
        this.alignment = i4;
    }

    public void setStartPosition(float f4, float f5) {
        this.startX = f4;
        this.startY = f5;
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
        this.target.setPosition(f6, f5, this.alignment);
    }
}
