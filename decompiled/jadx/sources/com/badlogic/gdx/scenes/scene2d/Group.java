package com.badlogic.gdx.scenes.scene2d;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Affine2;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.SnapshotArray;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class Group extends Actor implements Cullable {
    private static final Vector2 tmp = new Vector2();

    @Null
    private Rectangle cullingArea;
    final SnapshotArray<Actor> children = new SnapshotArray<>(true, 4, Actor.class);
    private final Affine2 worldTransform = new Affine2();
    private final Matrix4 computedTransform = new Matrix4();
    private final Matrix4 oldTransform = new Matrix4();
    boolean transform = true;

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f4) {
        super.act(f4);
        Actor[] begin = this.children.begin();
        int i4 = this.children.size;
        for (int i5 = 0; i5 < i4; i5++) {
            begin[i5].act(f4);
        }
        this.children.end();
    }

    public void addActor(Actor actor) {
        Group group = actor.parent;
        if (group != null) {
            if (group == this) {
                return;
            } else {
                group.removeActor(actor, false);
            }
        }
        this.children.add(actor);
        actor.setParent(this);
        actor.setStage(getStage());
        childrenChanged();
    }

    public void addActorAfter(Actor actor, Actor actor2) {
        Group group = actor2.parent;
        if (group != null) {
            if (group == this) {
                return;
            } else {
                group.removeActor(actor2, false);
            }
        }
        int indexOf = this.children.indexOf(actor, true);
        SnapshotArray<Actor> snapshotArray = this.children;
        if (indexOf == snapshotArray.size || indexOf == -1) {
            snapshotArray.add(actor2);
        } else {
            snapshotArray.insert(indexOf + 1, actor2);
        }
        actor2.setParent(this);
        actor2.setStage(getStage());
        childrenChanged();
    }

    public void addActorAt(int i4, Actor actor) {
        Group group = actor.parent;
        if (group != null) {
            if (group == this) {
                return;
            } else {
                group.removeActor(actor, false);
            }
        }
        SnapshotArray<Actor> snapshotArray = this.children;
        if (i4 >= snapshotArray.size) {
            snapshotArray.add(actor);
        } else {
            snapshotArray.insert(i4, actor);
        }
        actor.setParent(this);
        actor.setStage(getStage());
        childrenChanged();
    }

    public void addActorBefore(Actor actor, Actor actor2) {
        Group group = actor2.parent;
        if (group != null) {
            if (group == this) {
                return;
            } else {
                group.removeActor(actor2, false);
            }
        }
        this.children.insert(this.children.indexOf(actor, true), actor2);
        actor2.setParent(this);
        actor2.setStage(getStage());
        childrenChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void applyTransform(Batch batch, Matrix4 matrix4) {
        this.oldTransform.set(batch.getTransformMatrix());
        batch.setTransformMatrix(matrix4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void applyTransform(ShapeRenderer shapeRenderer, Matrix4 matrix4) {
        this.oldTransform.set(shapeRenderer.getTransformMatrix());
        shapeRenderer.setTransformMatrix(matrix4);
        shapeRenderer.flush();
    }

    protected void childrenChanged() {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void clear() {
        super.clear();
        clearChildren(true);
    }

    public void clear(boolean z4) {
        super.clear();
        clearChildren(z4);
    }

    public void clearChildren() {
        clearChildren(true);
    }

    public void clearChildren(boolean z4) {
        Stage stage;
        Actor[] begin = this.children.begin();
        int i4 = this.children.size;
        for (int i5 = 0; i5 < i4; i5++) {
            Actor actor = begin[i5];
            if (z4 && (stage = getStage()) != null) {
                stage.unfocus(actor);
            }
            actor.setStage(null);
            actor.setParent(null);
        }
        this.children.end();
        this.children.clear();
        childrenChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Matrix4 computeTransform() {
        Affine2 affine2 = this.worldTransform;
        float f4 = this.originX;
        float f5 = this.originY;
        affine2.setToTrnRotScl(this.f8848x + f4, this.f8849y + f5, this.rotation, this.scaleX, this.scaleY);
        if (f4 != 0.0f || f5 != 0.0f) {
            affine2.translate(-f4, -f5);
        }
        Group group = this.parent;
        while (group != null && !group.transform) {
            group = group.parent;
        }
        if (group != null) {
            affine2.preMul(group.worldTransform);
        }
        this.computedTransform.set(affine2);
        return this.computedTransform;
    }

    public Group debugAll() {
        setDebug(true, true);
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float f4) {
        if (this.transform) {
            applyTransform(batch, computeTransform());
        }
        drawChildren(batch, f4);
        if (this.transform) {
            resetTransform(batch);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void drawChildren(Batch batch, float f4) {
        float f5;
        float f6 = this.color.a * f4;
        SnapshotArray<Actor> snapshotArray = this.children;
        Actor[] begin = snapshotArray.begin();
        Rectangle rectangle = this.cullingArea;
        int i4 = 0;
        if (rectangle != null) {
            float f7 = rectangle.f8836x;
            float f8 = rectangle.width + f7;
            float f9 = rectangle.f8837y;
            float f10 = rectangle.height + f9;
            if (this.transform) {
                int i5 = snapshotArray.size;
                while (i4 < i5) {
                    Actor actor = begin[i4];
                    if (actor.isVisible()) {
                        float f11 = actor.f8848x;
                        float f12 = actor.f8849y;
                        if (f11 <= f8 && f12 <= f10 && f11 + actor.width >= f7 && f12 + actor.height >= f9) {
                            actor.draw(batch, f6);
                        }
                    }
                    i4++;
                }
            } else {
                float f13 = this.f8848x;
                float f14 = this.f8849y;
                this.f8848x = 0.0f;
                this.f8849y = 0.0f;
                int i6 = snapshotArray.size;
                while (i4 < i6) {
                    Actor actor2 = begin[i4];
                    if (actor2.isVisible()) {
                        float f15 = actor2.f8848x;
                        float f16 = actor2.f8849y;
                        if (f15 <= f8 && f16 <= f10) {
                            f5 = f10;
                            if (actor2.width + f15 >= f7 && actor2.height + f16 >= f9) {
                                actor2.f8848x = f15 + f13;
                                actor2.f8849y = f16 + f14;
                                actor2.draw(batch, f6);
                                actor2.f8848x = f15;
                                actor2.f8849y = f16;
                            }
                            i4++;
                            f10 = f5;
                        }
                    }
                    f5 = f10;
                    i4++;
                    f10 = f5;
                }
                this.f8848x = f13;
                this.f8849y = f14;
            }
        } else if (this.transform) {
            int i7 = snapshotArray.size;
            while (i4 < i7) {
                Actor actor3 = begin[i4];
                if (actor3.isVisible()) {
                    actor3.draw(batch, f6);
                }
                i4++;
            }
        } else {
            float f17 = this.f8848x;
            float f18 = this.f8849y;
            this.f8848x = 0.0f;
            this.f8849y = 0.0f;
            int i8 = snapshotArray.size;
            while (i4 < i8) {
                Actor actor4 = begin[i4];
                if (actor4.isVisible()) {
                    float f19 = actor4.f8848x;
                    float f20 = actor4.f8849y;
                    actor4.f8848x = f19 + f17;
                    actor4.f8849y = f20 + f18;
                    actor4.draw(batch, f6);
                    actor4.f8848x = f19;
                    actor4.f8849y = f20;
                }
                i4++;
            }
            this.f8848x = f17;
            this.f8849y = f18;
        }
        snapshotArray.end();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebug(ShapeRenderer shapeRenderer) {
        drawDebugBounds(shapeRenderer);
        if (this.transform) {
            applyTransform(shapeRenderer, computeTransform());
        }
        drawDebugChildren(shapeRenderer);
        if (this.transform) {
            resetTransform(shapeRenderer);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void drawDebugChildren(ShapeRenderer shapeRenderer) {
        SnapshotArray<Actor> snapshotArray = this.children;
        Actor[] begin = snapshotArray.begin();
        int i4 = 0;
        if (this.transform) {
            int i5 = snapshotArray.size;
            while (i4 < i5) {
                Actor actor = begin[i4];
                if (actor.isVisible() && (actor.getDebug() || (actor instanceof Group))) {
                    actor.drawDebug(shapeRenderer);
                }
                i4++;
            }
            shapeRenderer.flush();
        } else {
            float f4 = this.f8848x;
            float f5 = this.f8849y;
            this.f8848x = 0.0f;
            this.f8849y = 0.0f;
            int i6 = snapshotArray.size;
            while (i4 < i6) {
                Actor actor2 = begin[i4];
                if (actor2.isVisible() && (actor2.getDebug() || (actor2 instanceof Group))) {
                    float f6 = actor2.f8848x;
                    float f7 = actor2.f8849y;
                    actor2.f8848x = f6 + f4;
                    actor2.f8849y = f7 + f5;
                    actor2.drawDebug(shapeRenderer);
                    actor2.f8848x = f6;
                    actor2.f8849y = f7;
                }
                i4++;
            }
            this.f8848x = f4;
            this.f8849y = f5;
        }
        snapshotArray.end();
    }

    @Null
    public <T extends Actor> T findActor(String str) {
        T t4;
        SnapshotArray<Actor> snapshotArray = this.children;
        int i4 = snapshotArray.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (str.equals(snapshotArray.get(i5).getName())) {
                return (T) snapshotArray.get(i5);
            }
        }
        int i6 = snapshotArray.size;
        for (int i7 = 0; i7 < i6; i7++) {
            Actor actor = snapshotArray.get(i7);
            if ((actor instanceof Group) && (t4 = (T) ((Group) actor).findActor(str)) != null) {
                return t4;
            }
        }
        return null;
    }

    public Actor getChild(int i4) {
        return this.children.get(i4);
    }

    public SnapshotArray<Actor> getChildren() {
        return this.children;
    }

    @Null
    public Rectangle getCullingArea() {
        return this.cullingArea;
    }

    public boolean hasChildren() {
        return this.children.size > 0;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    @Null
    public Actor hit(float f4, float f5, boolean z4) {
        if ((z4 && getTouchable() == Touchable.disabled) || !isVisible()) {
            return null;
        }
        Vector2 vector2 = tmp;
        SnapshotArray<Actor> snapshotArray = this.children;
        Actor[] actorArr = snapshotArray.items;
        for (int i4 = snapshotArray.size - 1; i4 >= 0; i4--) {
            Actor actor = actorArr[i4];
            actor.parentToLocalCoordinates(vector2.set(f4, f5));
            Actor hit = actor.hit(vector2.f8838x, vector2.f8839y, z4);
            if (hit != null) {
                return hit;
            }
        }
        return super.hit(f4, f5, z4);
    }

    public boolean isTransform() {
        return this.transform;
    }

    public Vector2 localToDescendantCoordinates(Actor actor, Vector2 vector2) {
        Group group = actor.parent;
        if (group != null) {
            if (group != this) {
                localToDescendantCoordinates(group, vector2);
            }
            actor.parentToLocalCoordinates(vector2);
            return vector2;
        }
        throw new IllegalArgumentException(Application.s("\u0ba6") + actor);
    }

    public boolean removeActor(Actor actor) {
        return removeActor(actor, true);
    }

    public boolean removeActor(Actor actor, boolean z4) {
        int indexOf = this.children.indexOf(actor, true);
        if (indexOf == -1) {
            return false;
        }
        removeActorAt(indexOf, z4);
        return true;
    }

    public Actor removeActorAt(int i4, boolean z4) {
        Actor removeIndex = this.children.removeIndex(i4);
        Stage stage = getStage();
        if (stage != null) {
            if (z4) {
                stage.unfocus(removeIndex);
            }
            stage.actorRemoved(removeIndex);
        }
        removeIndex.setParent(null);
        removeIndex.setStage(null);
        childrenChanged();
        return removeIndex;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resetTransform(Batch batch) {
        batch.setTransformMatrix(this.oldTransform);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resetTransform(ShapeRenderer shapeRenderer) {
        shapeRenderer.setTransformMatrix(this.oldTransform);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Cullable
    public void setCullingArea(@Null Rectangle rectangle) {
        this.cullingArea = rectangle;
    }

    public void setDebug(boolean z4, boolean z5) {
        setDebug(z4);
        if (z5) {
            Array.ArrayIterator<Actor> it = this.children.iterator();
            while (it.hasNext()) {
                Actor next = it.next();
                if (next instanceof Group) {
                    ((Group) next).setDebug(z4, z5);
                } else {
                    next.setDebug(z4);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void setStage(Stage stage) {
        super.setStage(stage);
        SnapshotArray<Actor> snapshotArray = this.children;
        Actor[] actorArr = snapshotArray.items;
        int i4 = snapshotArray.size;
        for (int i5 = 0; i5 < i4; i5++) {
            actorArr[i5].setStage(stage);
        }
    }

    public void setTransform(boolean z4) {
        this.transform = z4;
    }

    public boolean swapActor(int i4, int i5) {
        SnapshotArray<Actor> snapshotArray = this.children;
        int i6 = snapshotArray.size;
        if (i4 < 0 || i4 >= i6 || i5 < 0 || i5 >= i6) {
            return false;
        }
        snapshotArray.swap(i4, i5);
        return true;
    }

    public boolean swapActor(Actor actor, Actor actor2) {
        int indexOf = this.children.indexOf(actor, true);
        int indexOf2 = this.children.indexOf(actor2, true);
        if (indexOf == -1 || indexOf2 == -1) {
            return false;
        }
        this.children.swap(indexOf, indexOf2);
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        toString(sb, 1);
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    void toString(StringBuilder sb, int i4) {
        sb.append(super.toString());
        sb.append('\n');
        Actor[] begin = this.children.begin();
        int i5 = this.children.size;
        for (int i6 = 0; i6 < i5; i6++) {
            for (int i7 = 0; i7 < i4; i7++) {
                sb.append(Application.s("\u0ba7"));
            }
            Actor actor = begin[i6];
            if (actor instanceof Group) {
                ((Group) actor).toString(sb, i4 + 1);
            } else {
                sb.append(actor);
                sb.append('\n');
            }
        }
        this.children.end();
    }
}
