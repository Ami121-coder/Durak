package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ParallelAction extends Action {
    Array<Action> actions = new Array<>(4);
    private boolean complete;

    public ParallelAction() {
    }

    public ParallelAction(Action action) {
        addAction(action);
    }

    public ParallelAction(Action action, Action action2) {
        addAction(action);
        addAction(action2);
    }

    public ParallelAction(Action action, Action action2, Action action3) {
        addAction(action);
        addAction(action2);
        addAction(action3);
    }

    public ParallelAction(Action action, Action action2, Action action3, Action action4) {
        addAction(action);
        addAction(action2);
        addAction(action3);
        addAction(action4);
    }

    public ParallelAction(Action action, Action action2, Action action3, Action action4, Action action5) {
        addAction(action);
        addAction(action2);
        addAction(action3);
        addAction(action4);
        addAction(action5);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public boolean act(float f4) {
        if (this.complete) {
            return true;
        }
        this.complete = true;
        Pool pool = getPool();
        setPool(null);
        try {
            Array<Action> array = this.actions;
            int i4 = array.size;
            for (int i5 = 0; i5 < i4 && this.actor != null; i5++) {
                Action action = array.get(i5);
                if (action.getActor() != null && !action.act(f4)) {
                    this.complete = false;
                }
                if (this.actor == null) {
                    setPool(pool);
                    return true;
                }
            }
            boolean z4 = this.complete;
            setPool(pool);
            return z4;
        } catch (Throwable th) {
            setPool(pool);
            throw th;
        }
    }

    public void addAction(Action action) {
        this.actions.add(action);
        Actor actor = this.actor;
        if (actor != null) {
            action.setActor(actor);
        }
    }

    public Array<Action> getActions() {
        return this.actions;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action, com.badlogic.gdx.utils.Pool.Poolable
    public void reset() {
        super.reset();
        this.actions.clear();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public void restart() {
        this.complete = false;
        Array<Action> array = this.actions;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            array.get(i5).restart();
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public void setActor(Actor actor) {
        Array<Action> array = this.actions;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            array.get(i5).setActor(actor);
        }
        super.setActor(actor);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(super.toString());
        sb.append('(');
        Array<Action> array = this.actions;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(Application.s("\u0bba"));
            }
            sb.append(array.get(i5));
        }
        sb.append(')');
        return sb.toString();
    }
}
