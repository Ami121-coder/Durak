package com.badlogic.gdx.scenes.scene2d.actions;

/* loaded from: classes.dex */
public class SizeByAction extends RelativeTemporalAction {
    private float amountHeight;
    private float amountWidth;

    public float getAmountHeight() {
        return this.amountHeight;
    }

    public float getAmountWidth() {
        return this.amountWidth;
    }

    public void setAmount(float f4, float f5) {
        this.amountWidth = f4;
        this.amountHeight = f5;
    }

    public void setAmountHeight(float f4) {
        this.amountHeight = f4;
    }

    public void setAmountWidth(float f4) {
        this.amountWidth = f4;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.RelativeTemporalAction
    protected void updateRelative(float f4) {
        this.target.sizeBy(this.amountWidth * f4, this.amountHeight * f4);
    }
}
