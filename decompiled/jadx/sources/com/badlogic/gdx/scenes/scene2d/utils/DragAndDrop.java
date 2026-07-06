package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.EventListener;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.ObjectMap;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class DragAndDrop {
    static final Vector2 tmpVector = new Vector2();
    private int button;
    Actor dragActor;
    Source dragSource;
    long dragValidTime;
    boolean isValidTarget;
    Payload payload;
    boolean removeDragActor;
    Target target;
    float touchOffsetX;
    float touchOffsetY;
    final Array<Target> targets = new Array<>(8);
    final ObjectMap<Source, DragListener> sourceListeners = new ObjectMap<>(8);
    private float tapSquareSize = 8.0f;
    float dragActorX = 0.0f;
    float dragActorY = 0.0f;
    int dragTime = 250;
    int activePointer = -1;
    boolean cancelTouchFocus = true;
    boolean keepWithinStage = true;

    /* loaded from: classes.dex */
    public static class Payload {

        @Null
        Actor dragActor;

        @Null
        Actor invalidDragActor;

        @Null
        Object object;

        @Null
        Actor validDragActor;

        @Null
        public Actor getDragActor() {
            return this.dragActor;
        }

        @Null
        public Actor getInvalidDragActor() {
            return this.invalidDragActor;
        }

        @Null
        public Object getObject() {
            return this.object;
        }

        @Null
        public Actor getValidDragActor() {
            return this.validDragActor;
        }

        public void setDragActor(@Null Actor actor) {
            this.dragActor = actor;
        }

        public void setInvalidDragActor(@Null Actor actor) {
            this.invalidDragActor = actor;
        }

        public void setObject(@Null Object obj) {
            this.object = obj;
        }

        public void setValidDragActor(@Null Actor actor) {
            this.validDragActor = actor;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Source {
        final Actor actor;

        public Source(Actor actor) {
            if (actor == null) {
                throw new IllegalArgumentException(Application.s("ಔ"));
            }
            this.actor = actor;
        }

        public void drag(InputEvent inputEvent, float f4, float f5, int i4) {
        }

        @Null
        public abstract Payload dragStart(InputEvent inputEvent, float f4, float f5, int i4);

        public void dragStop(InputEvent inputEvent, float f4, float f5, int i4, @Null Payload payload, @Null Target target) {
        }

        public Actor getActor() {
            return this.actor;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Target {
        final Actor actor;

        public Target(Actor actor) {
            if (actor == null) {
                throw new IllegalArgumentException(Application.s("ಖ"));
            }
            this.actor = actor;
            Stage stage = actor.getStage();
            if (stage != null && actor == stage.getRoot()) {
                throw new IllegalArgumentException(Application.s("ಕ"));
            }
        }

        public abstract boolean drag(Source source, Payload payload, float f4, float f5, int i4);

        public abstract void drop(Source source, Payload payload, float f4, float f5, int i4);

        public Actor getActor() {
            return this.actor;
        }

        public void reset(Source source, Payload payload) {
        }
    }

    public void addSource(final Source source) {
        DragListener dragListener = new DragListener() { // from class: com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.DragListener
            public void drag(InputEvent inputEvent, float f4, float f5, int i4) {
                float f6;
                float f7;
                Target target;
                DragAndDrop dragAndDrop = DragAndDrop.this;
                if (dragAndDrop.payload != null && i4 == dragAndDrop.activePointer) {
                    source.drag(inputEvent, f4, f5, i4);
                    Stage stage = inputEvent.getStage();
                    Actor actor = DragAndDrop.this.dragActor;
                    if (actor != null) {
                        f6 = actor.getX();
                        f7 = actor.getY();
                        actor.setPosition(2.1474836E9f, 2.1474836E9f);
                    } else {
                        f6 = 0.0f;
                        f7 = 0.0f;
                    }
                    float stageX = inputEvent.getStageX() + DragAndDrop.this.touchOffsetX;
                    float stageY = inputEvent.getStageY() + DragAndDrop.this.touchOffsetY;
                    Actor hit = inputEvent.getStage().hit(stageX, stageY, true);
                    if (hit == null) {
                        hit = inputEvent.getStage().hit(stageX, stageY, false);
                    }
                    if (actor != null) {
                        actor.setPosition(f6, f7);
                    }
                    DragAndDrop dragAndDrop2 = DragAndDrop.this;
                    dragAndDrop2.isValidTarget = false;
                    if (hit != null) {
                        int i5 = dragAndDrop2.targets.size;
                        for (int i6 = 0; i6 < i5; i6++) {
                            Target target2 = DragAndDrop.this.targets.get(i6);
                            if (target2.actor.isAscendantOf(hit)) {
                                target2.actor.stageToLocalCoordinates(DragAndDrop.tmpVector.set(stageX, stageY));
                                target = target2;
                                break;
                            }
                        }
                    }
                    target = null;
                    DragAndDrop dragAndDrop3 = DragAndDrop.this;
                    Target target3 = dragAndDrop3.target;
                    if (target != target3) {
                        if (target3 != null) {
                            target3.reset(source, dragAndDrop3.payload);
                        }
                        DragAndDrop.this.target = target;
                    }
                    if (target != null) {
                        DragAndDrop dragAndDrop4 = DragAndDrop.this;
                        Source source2 = source;
                        Payload payload = dragAndDrop4.payload;
                        Vector2 vector2 = DragAndDrop.tmpVector;
                        dragAndDrop4.isValidTarget = target.drag(source2, payload, vector2.f8838x, vector2.f8839y, i4);
                    }
                    DragAndDrop dragAndDrop5 = DragAndDrop.this;
                    Actor actor2 = dragAndDrop5.target != null ? dragAndDrop5.isValidTarget ? dragAndDrop5.payload.validDragActor : dragAndDrop5.payload.invalidDragActor : null;
                    if (actor2 == null) {
                        actor2 = dragAndDrop5.payload.dragActor;
                    }
                    if (actor2 != actor) {
                        if (actor != null && dragAndDrop5.removeDragActor) {
                            actor.remove();
                        }
                        DragAndDrop dragAndDrop6 = DragAndDrop.this;
                        dragAndDrop6.dragActor = actor2;
                        dragAndDrop6.removeDragActor = actor2.getStage() == null;
                        if (DragAndDrop.this.removeDragActor) {
                            stage.addActor(actor2);
                        }
                    }
                    if (actor2 == null) {
                        return;
                    }
                    float stageX2 = (inputEvent.getStageX() - actor2.getWidth()) + DragAndDrop.this.dragActorX;
                    float stageY2 = inputEvent.getStageY();
                    DragAndDrop dragAndDrop7 = DragAndDrop.this;
                    float f8 = stageY2 + dragAndDrop7.dragActorY;
                    if (dragAndDrop7.keepWithinStage) {
                        if (stageX2 < 0.0f) {
                            stageX2 = 0.0f;
                        }
                        float f9 = f8 >= 0.0f ? f8 : 0.0f;
                        if (actor2.getWidth() + stageX2 > stage.getWidth()) {
                            stageX2 = stage.getWidth() - actor2.getWidth();
                        }
                        f8 = actor2.getHeight() + f9 > stage.getHeight() ? stage.getHeight() - actor2.getHeight() : f9;
                    }
                    actor2.setPosition(stageX2, f8);
                }
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.DragListener
            public void dragStart(InputEvent inputEvent, float f4, float f5, int i4) {
                Stage stage;
                DragAndDrop dragAndDrop = DragAndDrop.this;
                if (dragAndDrop.activePointer != -1) {
                    inputEvent.stop();
                    return;
                }
                dragAndDrop.activePointer = i4;
                long currentTimeMillis = System.currentTimeMillis();
                DragAndDrop dragAndDrop2 = DragAndDrop.this;
                dragAndDrop.dragValidTime = currentTimeMillis + dragAndDrop2.dragTime;
                Source source2 = source;
                dragAndDrop2.dragSource = source2;
                dragAndDrop2.payload = source2.dragStart(inputEvent, getTouchDownX(), getTouchDownY(), i4);
                inputEvent.stop();
                DragAndDrop dragAndDrop3 = DragAndDrop.this;
                if (!dragAndDrop3.cancelTouchFocus || dragAndDrop3.payload == null || (stage = source.getActor().getStage()) == null) {
                    return;
                }
                stage.cancelTouchFocusExcept(this, source.getActor());
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.DragListener
            public void dragStop(InputEvent inputEvent, float f4, float f5, int i4) {
                DragAndDrop dragAndDrop = DragAndDrop.this;
                if (i4 != dragAndDrop.activePointer) {
                    return;
                }
                dragAndDrop.activePointer = -1;
                if (dragAndDrop.payload == null) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                DragAndDrop dragAndDrop2 = DragAndDrop.this;
                if (currentTimeMillis < dragAndDrop2.dragValidTime) {
                    dragAndDrop2.isValidTarget = false;
                } else if (!dragAndDrop2.isValidTarget && dragAndDrop2.target != null) {
                    float stageX = inputEvent.getStageX() + DragAndDrop.this.touchOffsetX;
                    float stageY = inputEvent.getStageY();
                    DragAndDrop dragAndDrop3 = DragAndDrop.this;
                    float f6 = stageY + dragAndDrop3.touchOffsetY;
                    Actor actor = dragAndDrop3.target.actor;
                    Vector2 vector2 = DragAndDrop.tmpVector;
                    actor.stageToLocalCoordinates(vector2.set(stageX, f6));
                    DragAndDrop dragAndDrop4 = DragAndDrop.this;
                    dragAndDrop4.isValidTarget = dragAndDrop4.target.drag(source, dragAndDrop4.payload, vector2.f8838x, vector2.f8839y, i4);
                }
                DragAndDrop dragAndDrop5 = DragAndDrop.this;
                Actor actor2 = dragAndDrop5.dragActor;
                if (actor2 != null && dragAndDrop5.removeDragActor) {
                    actor2.remove();
                }
                if (DragAndDrop.this.isValidTarget) {
                    float stageX2 = inputEvent.getStageX() + DragAndDrop.this.touchOffsetX;
                    float stageY2 = inputEvent.getStageY();
                    DragAndDrop dragAndDrop6 = DragAndDrop.this;
                    float f7 = stageY2 + dragAndDrop6.touchOffsetY;
                    Actor actor3 = dragAndDrop6.target.actor;
                    Vector2 vector22 = DragAndDrop.tmpVector;
                    actor3.stageToLocalCoordinates(vector22.set(stageX2, f7));
                    DragAndDrop dragAndDrop7 = DragAndDrop.this;
                    dragAndDrop7.target.drop(source, dragAndDrop7.payload, vector22.f8838x, vector22.f8839y, i4);
                }
                Source source2 = source;
                DragAndDrop dragAndDrop8 = DragAndDrop.this;
                source2.dragStop(inputEvent, f4, f5, i4, dragAndDrop8.payload, dragAndDrop8.isValidTarget ? dragAndDrop8.target : null);
                DragAndDrop dragAndDrop9 = DragAndDrop.this;
                Target target = dragAndDrop9.target;
                if (target != null) {
                    target.reset(source, dragAndDrop9.payload);
                }
                DragAndDrop dragAndDrop10 = DragAndDrop.this;
                dragAndDrop10.dragSource = null;
                dragAndDrop10.payload = null;
                dragAndDrop10.target = null;
                dragAndDrop10.isValidTarget = false;
                dragAndDrop10.dragActor = null;
            }
        };
        dragListener.setTapSquareSize(this.tapSquareSize);
        dragListener.setButton(this.button);
        source.actor.addCaptureListener(dragListener);
        this.sourceListeners.put(source, dragListener);
    }

    public void addTarget(Target target) {
        this.targets.add(target);
    }

    public void cancelTouchFocusExcept(Source source) {
        Stage stage;
        DragListener dragListener = this.sourceListeners.get(source);
        if (dragListener == null || (stage = source.getActor().getStage()) == null) {
            return;
        }
        stage.cancelTouchFocusExcept(dragListener, source.getActor());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void clear() {
        this.targets.clear();
        ObjectMap.Entries<Source, DragListener> it = this.sourceListeners.entries().iterator();
        while (it.hasNext()) {
            ObjectMap.Entry next = it.next();
            ((Source) next.key).actor.removeCaptureListener((EventListener) next.value);
        }
        this.sourceListeners.clear(8);
    }

    @Null
    public Actor getDragActor() {
        return this.dragActor;
    }

    @Null
    public Payload getDragPayload() {
        return this.payload;
    }

    @Null
    public Source getDragSource() {
        return this.dragSource;
    }

    public int getDragTime() {
        return this.dragTime;
    }

    public boolean isDragValid() {
        return this.payload != null && System.currentTimeMillis() >= this.dragValidTime;
    }

    public boolean isDragging() {
        return this.payload != null;
    }

    public void removeSource(Source source) {
        source.actor.removeCaptureListener(this.sourceListeners.remove(source));
    }

    public void removeTarget(Target target) {
        this.targets.removeValue(target, true);
    }

    public void setButton(int i4) {
        this.button = i4;
    }

    public void setCancelTouchFocus(boolean z4) {
        this.cancelTouchFocus = z4;
    }

    public void setDragActorPosition(float f4, float f5) {
        this.dragActorX = f4;
        this.dragActorY = f5;
    }

    public void setDragTime(int i4) {
        this.dragTime = i4;
    }

    public void setKeepWithinStage(boolean z4) {
        this.keepWithinStage = z4;
    }

    public void setTapSquareSize(float f4) {
        this.tapSquareSize = f4;
    }

    public void setTouchOffset(float f4, float f5) {
        this.touchOffsetX = f4;
        this.touchOffsetY = f5;
    }
}
