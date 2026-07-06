package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.utils.Null;

/* loaded from: classes.dex */
public class IntAction extends TemporalAction {
    private int end;
    private int start;
    private int value;

    public IntAction() {
        this.start = 0;
        this.end = 1;
    }

    public IntAction(int i4, int i5) {
        this.start = i4;
        this.end = i5;
    }

    public IntAction(int i4, int i5, float f4) {
        super(f4);
        this.start = i4;
        this.end = i5;
    }

    public IntAction(int i4, int i5, float f4, @Null Interpolation interpolation) {
        super(f4, interpolation);
        this.start = i4;
        this.end = i5;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    protected void begin() {
        this.value = this.start;
    }

    public int getEnd() {
        return this.end;
    }

    public int getStart() {
        return this.start;
    }

    public int getValue() {
        return this.value;
    }

    public void setEnd(int i4) {
        this.end = i4;
    }

    public void setStart(int i4) {
        this.start = i4;
    }

    public void setValue(int i4) {
        this.value = i4;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    protected void update(float f4) {
        if (f4 == 0.0f) {
            this.value = this.start;
        } else if (f4 == 1.0f) {
            this.value = this.end;
        } else {
            this.value = (int) (this.start + ((this.end - r0) * f4));
        }
    }
}
