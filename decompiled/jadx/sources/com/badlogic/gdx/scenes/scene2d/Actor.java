package com.badlogic.gdx.scenes.scene2d;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.DelayedRemovalArray;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.Pools;
import com.badlogic.gdx.utils.SnapshotArray;
import com.badlogic.gdx.utils.reflect.ClassReflection;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class Actor {
    private boolean debug;
    float height;

    @Null
    private String name;
    float originX;
    float originY;

    @Null
    Group parent;
    float rotation;

    @Null
    private Stage stage;

    @Null
    private Object userObject;
    float width;

    /* renamed from: x, reason: collision with root package name */
    float f8848x;

    /* renamed from: y, reason: collision with root package name */
    float f8849y;
    private final DelayedRemovalArray<EventListener> listeners = new DelayedRemovalArray<>(0);
    private final DelayedRemovalArray<EventListener> captureListeners = new DelayedRemovalArray<>(0);
    private final Array<Action> actions = new Array<>(0);
    private Touchable touchable = Touchable.enabled;
    private boolean visible = true;
    float scaleX = 1.0f;
    float scaleY = 1.0f;
    final Color color = new Color(1.0f, 1.0f, 1.0f, 1.0f);

    public void act(float f4) {
        Array<Action> array = this.actions;
        if (array.size == 0) {
            return;
        }
        Stage stage = this.stage;
        if (stage != null && stage.getActionsRequestRendering()) {
            Gdx.graphics.requestRendering();
        }
        int i4 = 0;
        while (i4 < array.size) {
            try {
                Action action = array.get(i4);
                if (action.act(f4) && i4 < array.size) {
                    int indexOf = array.get(i4) == action ? i4 : array.indexOf(action, true);
                    if (indexOf != -1) {
                        array.removeIndex(indexOf);
                        action.setActor(null);
                        i4--;
                    }
                }
                i4++;
            } catch (RuntimeException e4) {
                String actor = toString();
                throw new RuntimeException(Application.s("\u0ba0") + actor.substring(0, Math.min(actor.length(), 128)), e4);
            }
        }
    }

    public void addAction(Action action) {
        action.setActor(this);
        this.actions.add(action);
        Stage stage = this.stage;
        if (stage == null || !stage.getActionsRequestRendering()) {
            return;
        }
        Gdx.graphics.requestRendering();
    }

    public boolean addCaptureListener(EventListener eventListener) {
        if (eventListener == null) {
            throw new IllegalArgumentException(Application.s("\u0ba1"));
        }
        if (!this.captureListeners.contains(eventListener, true)) {
            this.captureListeners.add(eventListener);
        }
        return true;
    }

    public boolean addListener(EventListener eventListener) {
        if (eventListener == null) {
            throw new IllegalArgumentException(Application.s("\u0ba1"));
        }
        if (this.listeners.contains(eventListener, true)) {
            return false;
        }
        this.listeners.add(eventListener);
        return true;
    }

    @Deprecated
    public boolean ancestorsVisible() {
        return ascendantsVisible();
    }

    public boolean ascendantsVisible() {
        Actor actor = this;
        while (actor.isVisible()) {
            actor = actor.parent;
            if (actor == null) {
                return true;
            }
        }
        return false;
    }

    public void clear() {
        clearActions();
        clearListeners();
    }

    public void clearActions() {
        for (int i4 = this.actions.size - 1; i4 >= 0; i4--) {
            this.actions.get(i4).setActor(null);
        }
        this.actions.clear();
    }

    public void clearListeners() {
        this.listeners.clear();
        this.captureListeners.clear();
    }

    public boolean clipBegin() {
        return clipBegin(this.f8848x, this.f8849y, this.width, this.height);
    }

    public boolean clipBegin(float f4, float f5, float f6, float f7) {
        Stage stage;
        if (f6 <= 0.0f || f7 <= 0.0f || (stage = this.stage) == null) {
            return false;
        }
        Rectangle rectangle = Rectangle.tmp;
        rectangle.f8836x = f4;
        rectangle.f8837y = f5;
        rectangle.width = f6;
        rectangle.height = f7;
        Rectangle rectangle2 = (Rectangle) Pools.obtain(Rectangle.class);
        stage.calculateScissors(rectangle, rectangle2);
        if (ScissorStack.pushScissors(rectangle2)) {
            return true;
        }
        Pools.free(rectangle2);
        return false;
    }

    public void clipEnd() {
        Pools.free(ScissorStack.popScissors());
    }

    public Actor debug() {
        setDebug(true);
        return this;
    }

    public void draw(Batch batch, float f4) {
    }

    public void drawDebug(ShapeRenderer shapeRenderer) {
        drawDebugBounds(shapeRenderer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void drawDebugBounds(ShapeRenderer shapeRenderer) {
        if (this.debug) {
            shapeRenderer.set(ShapeRenderer.ShapeType.Line);
            Stage stage = this.stage;
            if (stage != null) {
                shapeRenderer.setColor(stage.getDebugColor());
            }
            shapeRenderer.rect(this.f8848x, this.f8849y, this.originX, this.originY, this.width, this.height, this.scaleX, this.scaleY, this.rotation);
        }
    }

    public boolean fire(Event event) {
        boolean isCancelled;
        if (event.getStage() == null) {
            event.setStage(getStage());
        }
        event.setTarget(this);
        Array array = (Array) Pools.obtain(Array.class);
        for (Group group = this.parent; group != null; group = group.parent) {
            array.add(group);
        }
        try {
            Object[] objArr = array.items;
            int i4 = array.size - 1;
            while (true) {
                if (i4 < 0) {
                    notify(event, true);
                    if (!event.isStopped()) {
                        notify(event, false);
                        if (!event.getBubbles()) {
                            isCancelled = event.isCancelled();
                        } else if (!event.isStopped()) {
                            int i5 = array.size;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= i5) {
                                    isCancelled = event.isCancelled();
                                    break;
                                }
                                ((Group) objArr[i6]).notify(event, false);
                                if (event.isStopped()) {
                                    isCancelled = event.isCancelled();
                                    break;
                                }
                                i6++;
                            }
                        } else {
                            isCancelled = event.isCancelled();
                        }
                    } else {
                        isCancelled = event.isCancelled();
                    }
                } else {
                    ((Group) objArr[i4]).notify(event, true);
                    if (event.isStopped()) {
                        isCancelled = event.isCancelled();
                        break;
                    }
                    i4--;
                }
            }
            return isCancelled;
        } finally {
            array.clear();
            Pools.free(array);
        }
    }

    @Null
    public <T extends Actor> T firstAscendant(Class<T> cls) {
        if (cls == null) {
            throw new IllegalArgumentException(Application.s("\u0ba2"));
        }
        Group group = (T) this;
        while (!ClassReflection.isInstance(cls, group)) {
            group = group.parent;
            if (group == null) {
                return null;
            }
        }
        return group;
    }

    public Array<Action> getActions() {
        return this.actions;
    }

    public DelayedRemovalArray<EventListener> getCaptureListeners() {
        return this.captureListeners;
    }

    public Color getColor() {
        return this.color;
    }

    public boolean getDebug() {
        return this.debug;
    }

    public float getHeight() {
        return this.height;
    }

    public DelayedRemovalArray<EventListener> getListeners() {
        return this.listeners;
    }

    @Null
    public String getName() {
        return this.name;
    }

    public float getOriginX() {
        return this.originX;
    }

    public float getOriginY() {
        return this.originY;
    }

    @Null
    public Group getParent() {
        return this.parent;
    }

    public float getRight() {
        return this.f8848x + this.width;
    }

    public float getRotation() {
        return this.rotation;
    }

    public float getScaleX() {
        return this.scaleX;
    }

    public float getScaleY() {
        return this.scaleY;
    }

    @Null
    public Stage getStage() {
        return this.stage;
    }

    public float getTop() {
        return this.f8849y + this.height;
    }

    public Touchable getTouchable() {
        return this.touchable;
    }

    @Null
    public Object getUserObject() {
        return this.userObject;
    }

    public float getWidth() {
        return this.width;
    }

    public float getX() {
        return this.f8848x;
    }

    public float getX(int i4) {
        float f4;
        float f5 = this.f8848x;
        if ((i4 & 16) != 0) {
            f4 = this.width;
        } else {
            if ((i4 & 8) != 0) {
                return f5;
            }
            f4 = this.width / 2.0f;
        }
        return f5 + f4;
    }

    public float getY() {
        return this.f8849y;
    }

    public float getY(int i4) {
        float f4;
        float f5 = this.f8849y;
        if ((i4 & 2) != 0) {
            f4 = this.height;
        } else {
            if ((i4 & 4) != 0) {
                return f5;
            }
            f4 = this.height / 2.0f;
        }
        return f5 + f4;
    }

    public int getZIndex() {
        Group group = this.parent;
        if (group == null) {
            return -1;
        }
        return group.children.indexOf(this, true);
    }

    public boolean hasActions() {
        return this.actions.size > 0;
    }

    public boolean hasKeyboardFocus() {
        Stage stage = getStage();
        return stage != null && stage.getKeyboardFocus() == this;
    }

    public boolean hasParent() {
        return this.parent != null;
    }

    public boolean hasScrollFocus() {
        Stage stage = getStage();
        return stage != null && stage.getScrollFocus() == this;
    }

    @Null
    public Actor hit(float f4, float f5, boolean z4) {
        if ((!z4 || this.touchable == Touchable.enabled) && isVisible() && f4 >= 0.0f && f4 < this.width && f5 >= 0.0f && f5 < this.height) {
            return this;
        }
        return null;
    }

    public boolean isAscendantOf(Actor actor) {
        if (actor == null) {
            throw new IllegalArgumentException(Application.s("\u0ba2"));
        }
        while (actor != this) {
            actor = actor.parent;
            if (actor == null) {
                return false;
            }
        }
        return true;
    }

    public boolean isDescendantOf(Actor actor) {
        if (actor == null) {
            throw new IllegalArgumentException(Application.s("\u0ba2"));
        }
        Actor actor2 = this;
        while (actor2 != actor) {
            actor2 = actor2.parent;
            if (actor2 == null) {
                return false;
            }
        }
        return true;
    }

    public boolean isTouchFocusListener() {
        Stage stage = getStage();
        if (stage == null) {
            return false;
        }
        int i4 = stage.touchFocuses.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (stage.touchFocuses.get(i5).listenerActor == this) {
                return true;
            }
        }
        return false;
    }

    public boolean isTouchFocusTarget() {
        Stage stage = getStage();
        if (stage == null) {
            return false;
        }
        int i4 = stage.touchFocuses.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (stage.touchFocuses.get(i5).target == this) {
                return true;
            }
        }
        return false;
    }

    public boolean isTouchable() {
        return this.touchable == Touchable.enabled;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public Vector2 localToActorCoordinates(Actor actor, Vector2 vector2) {
        localToStageCoordinates(vector2);
        return actor.stageToLocalCoordinates(vector2);
    }

    public Vector2 localToAscendantCoordinates(@Null Actor actor, Vector2 vector2) {
        Actor actor2 = this;
        do {
            actor2.localToParentCoordinates(vector2);
            actor2 = actor2.parent;
            if (actor2 == actor) {
                return vector2;
            }
        } while (actor2 != null);
        throw new IllegalArgumentException(Application.s("ண") + actor);
    }

    public Vector2 localToParentCoordinates(Vector2 vector2) {
        float f4 = -this.rotation;
        float f5 = this.scaleX;
        float f6 = this.scaleY;
        float f7 = this.f8848x;
        float f8 = this.f8849y;
        if (f4 != 0.0f) {
            double d3 = f4 * 0.017453292f;
            float cos = (float) Math.cos(d3);
            float sin = (float) Math.sin(d3);
            float f9 = this.originX;
            float f10 = this.originY;
            float f11 = (vector2.f8838x - f9) * f5;
            float f12 = (vector2.f8839y - f10) * f6;
            vector2.f8838x = (f11 * cos) + (f12 * sin) + f9 + f7;
            vector2.f8839y = (f11 * (-sin)) + (f12 * cos) + f10 + f8;
        } else if (f5 == 1.0f && f6 == 1.0f) {
            vector2.f8838x += f7;
            vector2.f8839y += f8;
        } else {
            float f13 = this.originX;
            float f14 = this.originY;
            vector2.f8838x = ((vector2.f8838x - f13) * f5) + f13 + f7;
            vector2.f8839y = ((vector2.f8839y - f14) * f6) + f14 + f8;
        }
        return vector2;
    }

    public Vector2 localToScreenCoordinates(Vector2 vector2) {
        Stage stage = this.stage;
        return stage == null ? vector2 : stage.stageToScreenCoordinates(localToAscendantCoordinates(null, vector2));
    }

    public Vector2 localToStageCoordinates(Vector2 vector2) {
        return localToAscendantCoordinates(null, vector2);
    }

    public void moveBy(float f4, float f5) {
        if (f4 == 0.0f && f5 == 0.0f) {
            return;
        }
        this.f8848x += f4;
        this.f8849y += f5;
        positionChanged();
    }

    public boolean notify(Event event, boolean z4) {
        if (event.getTarget() == null) {
            throw new IllegalArgumentException(Application.s("த"));
        }
        DelayedRemovalArray<EventListener> delayedRemovalArray = z4 ? this.captureListeners : this.listeners;
        if (delayedRemovalArray.size == 0) {
            return event.isCancelled();
        }
        event.setListenerActor(this);
        event.setCapture(z4);
        if (event.getStage() == null) {
            event.setStage(this.stage);
        }
        try {
            delayedRemovalArray.begin();
            int i4 = delayedRemovalArray.size;
            for (int i5 = 0; i5 < i4; i5++) {
                if (delayedRemovalArray.get(i5).handle(event)) {
                    event.handle();
                }
            }
            delayedRemovalArray.end();
            return event.isCancelled();
        } catch (RuntimeException e4) {
            String actor = toString();
            throw new RuntimeException(Application.s("\u0ba0") + actor.substring(0, Math.min(actor.length(), 128)), e4);
        }
    }

    public Vector2 parentToLocalCoordinates(Vector2 vector2) {
        float f4 = this.rotation;
        float f5 = this.scaleX;
        float f6 = this.scaleY;
        float f7 = this.f8848x;
        float f8 = this.f8849y;
        if (f4 != 0.0f) {
            double d3 = f4 * 0.017453292f;
            float cos = (float) Math.cos(d3);
            float sin = (float) Math.sin(d3);
            float f9 = this.originX;
            float f10 = this.originY;
            float f11 = (vector2.f8838x - f7) - f9;
            float f12 = (vector2.f8839y - f8) - f10;
            vector2.f8838x = (((f11 * cos) + (f12 * sin)) / f5) + f9;
            vector2.f8839y = (((f11 * (-sin)) + (f12 * cos)) / f6) + f10;
        } else if (f5 == 1.0f && f6 == 1.0f) {
            vector2.f8838x -= f7;
            vector2.f8839y -= f8;
        } else {
            float f13 = this.originX;
            float f14 = this.originY;
            vector2.f8838x = (((vector2.f8838x - f7) - f13) / f5) + f13;
            vector2.f8839y = (((vector2.f8839y - f8) - f14) / f6) + f14;
        }
        return vector2;
    }

    protected void positionChanged() {
    }

    public boolean remove() {
        Group group = this.parent;
        if (group != null) {
            return group.removeActor(this, true);
        }
        return false;
    }

    public void removeAction(@Null Action action) {
        if (action == null || !this.actions.removeValue(action, true)) {
            return;
        }
        action.setActor(null);
    }

    public boolean removeCaptureListener(EventListener eventListener) {
        if (eventListener != null) {
            return this.captureListeners.removeValue(eventListener, true);
        }
        throw new IllegalArgumentException(Application.s("\u0ba1"));
    }

    public boolean removeListener(EventListener eventListener) {
        if (eventListener != null) {
            return this.listeners.removeValue(eventListener, true);
        }
        throw new IllegalArgumentException(Application.s("\u0ba1"));
    }

    public void rotateBy(float f4) {
        if (f4 != 0.0f) {
            this.rotation = (this.rotation + f4) % 360.0f;
            rotationChanged();
        }
    }

    protected void rotationChanged() {
    }

    public void scaleBy(float f4) {
        if (f4 != 0.0f) {
            this.scaleX += f4;
            this.scaleY += f4;
            scaleChanged();
        }
    }

    public void scaleBy(float f4, float f5) {
        if (f4 == 0.0f && f5 == 0.0f) {
            return;
        }
        this.scaleX += f4;
        this.scaleY += f5;
        scaleChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void scaleChanged() {
    }

    public Vector2 screenToLocalCoordinates(Vector2 vector2) {
        Stage stage = this.stage;
        return stage == null ? vector2 : stageToLocalCoordinates(stage.screenToStageCoordinates(vector2));
    }

    public void setBounds(float f4, float f5, float f6, float f7) {
        if (this.f8848x != f4 || this.f8849y != f5) {
            this.f8848x = f4;
            this.f8849y = f5;
            positionChanged();
        }
        if (this.width == f6 && this.height == f7) {
            return;
        }
        this.width = f6;
        this.height = f7;
        sizeChanged();
    }

    public void setColor(float f4, float f5, float f6, float f7) {
        this.color.set(f4, f5, f6, f7);
    }

    public void setColor(Color color) {
        this.color.set(color);
    }

    public void setDebug(boolean z4) {
        this.debug = z4;
        if (z4) {
            Stage.debug = true;
        }
    }

    public void setHeight(float f4) {
        if (this.height != f4) {
            this.height = f4;
            sizeChanged();
        }
    }

    public void setName(@Null String str) {
        this.name = str;
    }

    public void setOrigin(float f4, float f5) {
        this.originX = f4;
        this.originY = f5;
    }

    public void setOrigin(int i4) {
        if ((i4 & 8) != 0) {
            this.originX = 0.0f;
        } else if ((i4 & 16) != 0) {
            this.originX = this.width;
        } else {
            this.originX = this.width / 2.0f;
        }
        if ((i4 & 4) != 0) {
            this.originY = 0.0f;
        } else if ((i4 & 2) != 0) {
            this.originY = this.height;
        } else {
            this.originY = this.height / 2.0f;
        }
    }

    public void setOriginX(float f4) {
        this.originX = f4;
    }

    public void setOriginY(float f4) {
        this.originY = f4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setParent(@Null Group group) {
        this.parent = group;
    }

    public void setPosition(float f4, float f5) {
        if (this.f8848x == f4 && this.f8849y == f5) {
            return;
        }
        this.f8848x = f4;
        this.f8849y = f5;
        positionChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setPosition(float r3, float r4, int r5) {
        /*
            r2 = this;
            r0 = r5 & 16
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 == 0) goto La
            float r0 = r2.width
        L8:
            float r3 = r3 - r0
            goto L12
        La:
            r0 = r5 & 8
            if (r0 != 0) goto L12
            float r0 = r2.width
            float r0 = r0 / r1
            goto L8
        L12:
            r0 = r5 & 2
            if (r0 == 0) goto L1a
            float r5 = r2.height
        L18:
            float r4 = r4 - r5
            goto L22
        L1a:
            r5 = r5 & 4
            if (r5 != 0) goto L22
            float r5 = r2.height
            float r5 = r5 / r1
            goto L18
        L22:
            float r5 = r2.f8848x
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 != 0) goto L2e
            float r5 = r2.f8849y
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r5 == 0) goto L35
        L2e:
            r2.f8848x = r3
            r2.f8849y = r4
            r2.positionChanged()
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.scenes.scene2d.Actor.setPosition(float, float, int):void");
    }

    public void setRotation(float f4) {
        if (this.rotation != f4) {
            this.rotation = f4;
            rotationChanged();
        }
    }

    public void setScale(float f4) {
        if (this.scaleX == f4 && this.scaleY == f4) {
            return;
        }
        this.scaleX = f4;
        this.scaleY = f4;
        scaleChanged();
    }

    public void setScale(float f4, float f5) {
        if (this.scaleX == f4 && this.scaleY == f5) {
            return;
        }
        this.scaleX = f4;
        this.scaleY = f5;
        scaleChanged();
    }

    public void setScaleX(float f4) {
        if (this.scaleX != f4) {
            this.scaleX = f4;
            scaleChanged();
        }
    }

    public void setScaleY(float f4) {
        if (this.scaleY != f4) {
            this.scaleY = f4;
            scaleChanged();
        }
    }

    public void setSize(float f4, float f5) {
        if (this.width == f4 && this.height == f5) {
            return;
        }
        this.width = f4;
        this.height = f5;
        sizeChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setTouchable(Touchable touchable) {
        this.touchable = touchable;
    }

    public void setUserObject(@Null Object obj) {
        this.userObject = obj;
    }

    public void setVisible(boolean z4) {
        this.visible = z4;
    }

    public void setWidth(float f4) {
        if (this.width != f4) {
            this.width = f4;
            sizeChanged();
        }
    }

    public void setX(float f4) {
        if (this.f8848x != f4) {
            this.f8848x = f4;
            positionChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setX(float r2, int r3) {
        /*
            r1 = this;
            r0 = r3 & 16
            if (r0 == 0) goto L8
            float r3 = r1.width
        L6:
            float r2 = r2 - r3
            goto L12
        L8:
            r3 = r3 & 8
            if (r3 != 0) goto L12
            float r3 = r1.width
            r0 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r0
            goto L6
        L12:
            float r3 = r1.f8848x
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 == 0) goto L1d
            r1.f8848x = r2
            r1.positionChanged()
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.scenes.scene2d.Actor.setX(float, int):void");
    }

    public void setY(float f4) {
        if (this.f8849y != f4) {
            this.f8849y = f4;
            positionChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setY(float r2, int r3) {
        /*
            r1 = this;
            r0 = r3 & 2
            if (r0 == 0) goto L8
            float r3 = r1.height
        L6:
            float r2 = r2 - r3
            goto L12
        L8:
            r3 = r3 & 4
            if (r3 != 0) goto L12
            float r3 = r1.height
            r0 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r0
            goto L6
        L12:
            float r3 = r1.f8849y
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 == 0) goto L1d
            r1.f8849y = r2
            r1.positionChanged()
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.scenes.scene2d.Actor.setY(float, int):void");
    }

    public boolean setZIndex(int i4) {
        SnapshotArray<Actor> snapshotArray;
        int i5;
        if (i4 < 0) {
            throw new IllegalArgumentException(Application.s("\u0ba5"));
        }
        Group group = this.parent;
        if (group == null || (i5 = (snapshotArray = group.children).size) <= 1) {
            return false;
        }
        int min = Math.min(i4, i5 - 1);
        if (snapshotArray.get(min) == this || !snapshotArray.removeValue(this, true)) {
            return false;
        }
        snapshotArray.insert(min, this);
        return true;
    }

    public void sizeBy(float f4) {
        if (f4 != 0.0f) {
            this.width += f4;
            this.height += f4;
            sizeChanged();
        }
    }

    public void sizeBy(float f4, float f5) {
        if (f4 == 0.0f && f5 == 0.0f) {
            return;
        }
        this.width += f4;
        this.height += f5;
        sizeChanged();
    }

    protected void sizeChanged() {
    }

    public Vector2 stageToLocalCoordinates(Vector2 vector2) {
        Group group = this.parent;
        if (group != null) {
            group.stageToLocalCoordinates(vector2);
        }
        parentToLocalCoordinates(vector2);
        return vector2;
    }

    public void toBack() {
        setZIndex(0);
    }

    public void toFront() {
        setZIndex(Integer.MAX_VALUE);
    }

    public String toString() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        String name = getClass().getName();
        int lastIndexOf = name.lastIndexOf(46);
        return lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : name;
    }
}
