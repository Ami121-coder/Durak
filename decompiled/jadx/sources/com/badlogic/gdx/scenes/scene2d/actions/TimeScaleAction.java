package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.scenes.scene2d.Action;

/* loaded from: classes.dex */
public class TimeScaleAction extends DelegateAction {
    private float scale;

    @Override // com.badlogic.gdx.scenes.scene2d.actions.DelegateAction
    protected boolean delegate(float f4) {
        Action action = this.action;
        if (action == null) {
            return true;
        }
        return action.act(f4 * this.scale);
    }

    public float getScale() {
        return this.scale;
    }

    public void setScale(float f4) {
        this.scale = f4;
    }
}
