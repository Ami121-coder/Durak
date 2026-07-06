package com.badlogic.gdx.graphics.g3d.model;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.BoundingBox;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ArrayMap;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.util.Iterator;

/* loaded from: classes.dex */
public class Node {
    public String id;
    public boolean isAnimated;
    protected Node parent;
    public boolean inheritTransform = true;
    public final Vector3 translation = new Vector3();
    public final Quaternion rotation = new Quaternion(0.0f, 0.0f, 0.0f, 1.0f);
    public final Vector3 scale = new Vector3(1.0f, 1.0f, 1.0f);
    public final Matrix4 localTransform = new Matrix4();
    public final Matrix4 globalTransform = new Matrix4();
    public Array<NodePart> parts = new Array<>(2);
    private final Array<Node> children = new Array<>(2);

    public static Node getNode(Array<Node> array, String str, boolean z4, boolean z5) {
        int i4 = array.size;
        if (z5) {
            for (int i5 = 0; i5 < i4; i5++) {
                Node node = array.get(i5);
                if (node.id.equalsIgnoreCase(str)) {
                    return node;
                }
            }
        } else {
            for (int i6 = 0; i6 < i4; i6++) {
                Node node2 = array.get(i6);
                if (node2.id.equals(str)) {
                    return node2;
                }
            }
        }
        if (!z4) {
            return null;
        }
        for (int i7 = 0; i7 < i4; i7++) {
            Node node3 = getNode(array.get(i7).children, str, true, z5);
            if (node3 != null) {
                return node3;
            }
        }
        return null;
    }

    public <T extends Node> int addChild(T t4) {
        return insertChild(-1, t4);
    }

    public <T extends Node> int addChildren(Iterable<T> iterable) {
        return insertChildren(-1, iterable);
    }

    public <T extends Node> void attachTo(T t4) {
        t4.addChild(this);
    }

    public void calculateBoneTransforms(boolean z4) {
        Matrix4[] matrix4Arr;
        int i4;
        Array.ArrayIterator<NodePart> it = this.parts.iterator();
        while (it.hasNext()) {
            NodePart next = it.next();
            ArrayMap<Node, Matrix4> arrayMap = next.invBoneBindTransforms;
            if (arrayMap != null && (matrix4Arr = next.bones) != null && (i4 = arrayMap.size) == matrix4Arr.length) {
                for (int i5 = 0; i5 < i4; i5++) {
                    next.bones[i5].set(next.invBoneBindTransforms.keys[i5].globalTransform).mul(next.invBoneBindTransforms.values[i5]);
                }
            }
        }
        if (z4) {
            Array.ArrayIterator<Node> it2 = this.children.iterator();
            while (it2.hasNext()) {
                it2.next().calculateBoneTransforms(true);
            }
        }
    }

    public BoundingBox calculateBoundingBox(BoundingBox boundingBox) {
        boundingBox.inf();
        return extendBoundingBox(boundingBox);
    }

    public BoundingBox calculateBoundingBox(BoundingBox boundingBox, boolean z4) {
        boundingBox.inf();
        return extendBoundingBox(boundingBox, z4);
    }

    public Matrix4 calculateLocalTransform() {
        if (!this.isAnimated) {
            this.localTransform.set(this.translation, this.rotation, this.scale);
        }
        return this.localTransform;
    }

    public void calculateTransforms(boolean z4) {
        calculateLocalTransform();
        calculateWorldTransform();
        if (z4) {
            Array.ArrayIterator<Node> it = this.children.iterator();
            while (it.hasNext()) {
                it.next().calculateTransforms(true);
            }
        }
    }

    public Matrix4 calculateWorldTransform() {
        Node node;
        if (!this.inheritTransform || (node = this.parent) == null) {
            this.globalTransform.set(this.localTransform);
        } else {
            this.globalTransform.set(node.globalTransform).mul(this.localTransform);
        }
        return this.globalTransform;
    }

    public Node copy() {
        return new Node().set(this);
    }

    public void detach() {
        Node node = this.parent;
        if (node != null) {
            node.removeChild(this);
            this.parent = null;
        }
    }

    public BoundingBox extendBoundingBox(BoundingBox boundingBox) {
        return extendBoundingBox(boundingBox, true);
    }

    public BoundingBox extendBoundingBox(BoundingBox boundingBox, boolean z4) {
        int i4 = this.parts.size;
        for (int i5 = 0; i5 < i4; i5++) {
            NodePart nodePart = this.parts.get(i5);
            if (nodePart.enabled) {
                MeshPart meshPart = nodePart.meshPart;
                if (z4) {
                    meshPart.mesh.extendBoundingBox(boundingBox, meshPart.offset, meshPart.size, this.globalTransform);
                } else {
                    meshPart.mesh.extendBoundingBox(boundingBox, meshPart.offset, meshPart.size);
                }
            }
        }
        int i6 = this.children.size;
        for (int i7 = 0; i7 < i6; i7++) {
            this.children.get(i7).extendBoundingBox(boundingBox);
        }
        return boundingBox;
    }

    public Node getChild(int i4) {
        return this.children.get(i4);
    }

    public Node getChild(String str, boolean z4, boolean z5) {
        return getNode(this.children, str, z4, z5);
    }

    public int getChildCount() {
        return this.children.size;
    }

    public Iterable<Node> getChildren() {
        return this.children;
    }

    public Node getParent() {
        return this.parent;
    }

    public boolean hasChildren() {
        Array<Node> array = this.children;
        return array != null && array.size > 0;
    }

    public boolean hasParent() {
        return this.parent != null;
    }

    public <T extends Node> int insertChild(int i4, T t4) {
        for (Node node = this; node != null; node = node.getParent()) {
            if (node == t4) {
                throw new GdxRuntimeException(Application.s("ࠆ"));
            }
        }
        Node parent = t4.getParent();
        if (parent != null && !parent.removeChild(t4)) {
            throw new GdxRuntimeException(Application.s("ࠇ"));
        }
        if (i4 >= 0) {
            Array<Node> array = this.children;
            if (i4 < array.size) {
                array.insert(i4, t4);
                t4.parent = this;
                return i4;
            }
        }
        Array<Node> array2 = this.children;
        int i5 = array2.size;
        array2.add(t4);
        i4 = i5;
        t4.parent = this;
        return i4;
    }

    public <T extends Node> int insertChildren(int i4, Iterable<T> iterable) {
        if (i4 < 0 || i4 > this.children.size) {
            i4 = this.children.size;
        }
        Iterator<T> it = iterable.iterator();
        int i5 = i4;
        while (it.hasNext()) {
            insertChild(i5, it.next());
            i5++;
        }
        return i4;
    }

    public <T extends Node> boolean removeChild(T t4) {
        if (!this.children.removeValue(t4, true)) {
            return false;
        }
        t4.parent = null;
        return true;
    }

    protected Node set(Node node) {
        detach();
        this.id = node.id;
        this.isAnimated = node.isAnimated;
        this.inheritTransform = node.inheritTransform;
        this.translation.set(node.translation);
        this.rotation.set(node.rotation);
        this.scale.set(node.scale);
        this.localTransform.set(node.localTransform);
        this.globalTransform.set(node.globalTransform);
        this.parts.clear();
        Array.ArrayIterator<NodePart> it = node.parts.iterator();
        while (it.hasNext()) {
            this.parts.add(it.next().copy());
        }
        this.children.clear();
        Iterator<Node> it2 = node.getChildren().iterator();
        while (it2.hasNext()) {
            addChild(it2.next().copy());
        }
        return this;
    }
}
