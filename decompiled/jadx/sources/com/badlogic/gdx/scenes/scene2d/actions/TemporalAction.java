package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.Pool;

/* loaded from: classes.dex */
public abstract class TemporalAction extends Action {
    private boolean began;
    private boolean complete;
    private float duration;

    @Null
    private Interpolation interpolation;
    private boolean reverse;
    private float time;

    public TemporalAction() {
    }

    public TemporalAction(float f4) {
        this.duration = f4;
    }

    public TemporalAction(float f4, @Null Interpolation interpolation) {
        this.duration = f4;
        this.interpolation = interpolation;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public boolean act(float f4) {
        boolean z4 = true;
        if (this.complete) {
            return true;
        }
        Pool pool = getPool();
        setPool(null);
        try {
            if (!this.began) {
                begin();
                this.began = true;
            }
            float f5 = this.time + f4;
            this.time = f5;
            float f6 = this.duration;
            if (f5 < f6) {
                z4 = false;
            }
            this.complete = z4;
            float f7 = z4 ? 1.0f : f5 / f6;
            Interpolation interpolation = this.interpolation;
            if (interpolation != null) {
                f7 = interpolation.apply(f7);
            }
            if (this.reverse) {
                f7 = 1.0f - f7;
            }
            update(f7);
            if (this.complete) {
                end();
            }
            boolean z5 = this.complete;
            setPool(pool);
            return z5;
        } catch (Throwable th) {
            setPool(pool);
            throw th;
        }
    }

    protected void begin() {
    }

    protected void end() {
    }

    public void finish() {
        this.time = this.duration;
    }

    public float getDuration() {
        return this.duration;
    }

    @Null
    public Interpolation getInterpolation() {
        return this.interpolation;
    }

    public float getTime() {
        return this.time;
    }

    public boolean isComplete() {
        return this.complete;
    }

    public boolean isReverse() {
        return this.reverse;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action, com.badlogic.gdx.utils.Pool.Poolable
    public void reset() {
        super.reset();
        this.reverse = false;
        this.interpolation = null;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public void restart() {
        this.time = 0.0f;
        this.began = false;
        this.complete = false;
    }

    public void setDuration(float f4) {
        this.duration = f4;
    }

    public void setInterpolation(@Null Interpolation interpolation) {
        this.interpolation = interpolation;
    }

    public void setReverse(boolean z4) {
        this.reverse = z4;
    }

    public void setTime(float f4) {
        this.time = f4;
    }

    protected abstract void update(float f4);
}
