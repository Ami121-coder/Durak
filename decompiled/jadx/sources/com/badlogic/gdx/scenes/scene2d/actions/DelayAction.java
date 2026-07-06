package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.scenes.scene2d.Action;

/* loaded from: classes.dex */
public class DelayAction extends DelegateAction {
    private float duration;
    private float time;

    public DelayAction() {
    }

    public DelayAction(float f4) {
        this.duration = f4;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.DelegateAction
    protected boolean delegate(float f4) {
        float f5 = this.time;
        float f6 = this.duration;
        if (f5 < f6) {
            float f7 = f5 + f4;
            this.time = f7;
            if (f7 < f6) {
                return false;
            }
            f4 = f7 - f6;
        }
        Action action = this.action;
        if (action == null) {
            return true;
        }
        return action.act(f4);
    }

    public void finish() {
        this.time = this.duration;
    }

    public float getDuration() {
        return this.duration;
    }

    public float getTime() {
        return this.time;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.DelegateAction, com.badlogic.gdx.scenes.scene2d.Action
    public void restart() {
        super.restart();
        this.time = 0.0f;
    }

    public void setDuration(float f4) {
        this.duration = f4;
    }

    public void setTime(float f4) {
        this.time = f4;
    }
}
