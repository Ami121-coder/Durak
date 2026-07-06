package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.utils.Null;

/* loaded from: classes.dex */
public class Tooltip<T extends Actor> extends InputListener {
    static Vector2 tmp = new Vector2();
    boolean always;
    final Container<T> container;
    boolean instant;
    private final TooltipManager manager;
    Actor targetActor;
    boolean touchIndependent;

    public Tooltip(@Null T t4) {
        this(t4, TooltipManager.getInstance());
    }

    public Tooltip(@Null T t4, TooltipManager tooltipManager) {
        this.manager = tooltipManager;
        Container<T> container = new Container(t4) { // from class: com.badlogic.gdx.scenes.scene2d.ui.Tooltip.1
            @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float f4) {
                super.act(f4);
                Actor actor = Tooltip.this.targetActor;
                if (actor == null || actor.getStage() != null) {
                    return;
                }
                remove();
            }
        };
        this.container = container;
        container.setTouchable(Touchable.disabled);
    }

    private void setContainerPosition(Actor actor, float f4, float f5) {
        this.targetActor = actor;
        Stage stage = actor.getStage();
        if (stage == null) {
            return;
        }
        this.container.setSize(this.manager.maxWidth, 2.1474836E9f);
        this.container.validate();
        Container<T> container = this.container;
        container.width(container.getActor().getWidth());
        this.container.pack();
        TooltipManager tooltipManager = this.manager;
        float f6 = tooltipManager.offsetX;
        float f7 = tooltipManager.offsetY;
        float f8 = tooltipManager.edgeDistance;
        float f9 = f4 + f6;
        Vector2 localToStageCoordinates = actor.localToStageCoordinates(tmp.set(f9, (f5 - f7) - this.container.getHeight()));
        if (localToStageCoordinates.f8839y < f8) {
            localToStageCoordinates = actor.localToStageCoordinates(tmp.set(f9, f5 + f7));
        }
        if (localToStageCoordinates.f8838x < f8) {
            localToStageCoordinates.f8838x = f8;
        }
        if (localToStageCoordinates.f8838x + this.container.getWidth() > stage.getWidth() - f8) {
            localToStageCoordinates.f8838x = (stage.getWidth() - f8) - this.container.getWidth();
        }
        if (localToStageCoordinates.f8839y + this.container.getHeight() > stage.getHeight() - f8) {
            localToStageCoordinates.f8839y = (stage.getHeight() - f8) - this.container.getHeight();
        }
        this.container.setPosition(localToStageCoordinates.f8838x, localToStageCoordinates.f8839y);
        Vector2 localToStageCoordinates2 = actor.localToStageCoordinates(tmp.set(actor.getWidth() / 2.0f, actor.getHeight() / 2.0f));
        localToStageCoordinates2.sub(this.container.getX(), this.container.getY());
        this.container.setOrigin(localToStageCoordinates2.f8838x, localToStageCoordinates2.f8839y);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void enter(InputEvent inputEvent, float f4, float f5, int i4, @Null Actor actor) {
        if (i4 != -1) {
            return;
        }
        if (this.touchIndependent && Gdx.input.isTouched()) {
            return;
        }
        Actor listenerActor = inputEvent.getListenerActor();
        if (actor == null || !actor.isDescendantOf(listenerActor)) {
            setContainerPosition(listenerActor, f4, f5);
            this.manager.enter(this);
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void exit(InputEvent inputEvent, float f4, float f5, int i4, @Null Actor actor) {
        if (actor == null || !actor.isDescendantOf(inputEvent.getListenerActor())) {
            hide();
        }
    }

    @Null
    public T getActor() {
        return this.container.getActor();
    }

    public Container<T> getContainer() {
        return this.container;
    }

    public TooltipManager getManager() {
        return this.manager;
    }

    public void hide() {
        this.manager.hide(this);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public boolean mouseMoved(InputEvent inputEvent, float f4, float f5) {
        if (this.container.hasParent()) {
            return false;
        }
        setContainerPosition(inputEvent.getListenerActor(), f4, f5);
        return true;
    }

    public void setActor(@Null T t4) {
        this.container.setActor(t4);
    }

    public void setAlways(boolean z4) {
        this.always = z4;
    }

    public void setInstant(boolean z4) {
        this.instant = z4;
    }

    public void setTouchIndependent(boolean z4) {
        this.touchIndependent = z4;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public boolean touchDown(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
        if (this.instant) {
            this.container.toFront();
            return false;
        }
        this.manager.touchDown(this);
        return false;
    }
}
