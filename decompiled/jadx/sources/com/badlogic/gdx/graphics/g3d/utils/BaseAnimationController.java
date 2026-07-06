package com.badlogic.gdx.graphics.g3d.utils;

import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.model.Animation;
import com.badlogic.gdx.graphics.g3d.model.Node;
import com.badlogic.gdx.graphics.g3d.model.NodeAnimation;
import com.badlogic.gdx.graphics.g3d.model.NodeKeyframe;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.Pool;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class BaseAnimationController {
    public final ModelInstance target;
    private static final ObjectMap<Node, Transform> transforms = new ObjectMap<>();
    private static final Transform tmpT = new Transform();
    private final Pool<Transform> transformPool = new Pool<Transform>() { // from class: com.badlogic.gdx.graphics.g3d.utils.BaseAnimationController.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.badlogic.gdx.utils.Pool
        public Transform newObject() {
            return new Transform();
        }
    };
    private boolean applying = false;

    /* loaded from: classes.dex */
    public static final class Transform implements Pool.Poolable {
        public final Vector3 translation = new Vector3();
        public final Quaternion rotation = new Quaternion();
        public final Vector3 scale = new Vector3(1.0f, 1.0f, 1.0f);

        public Transform idt() {
            this.translation.set(0.0f, 0.0f, 0.0f);
            this.rotation.idt();
            this.scale.set(1.0f, 1.0f, 1.0f);
            return this;
        }

        public Transform lerp(Transform transform, float f4) {
            return lerp(transform.translation, transform.rotation, transform.scale, f4);
        }

        public Transform lerp(Vector3 vector3, Quaternion quaternion, Vector3 vector32, float f4) {
            this.translation.lerp(vector3, f4);
            this.rotation.slerp(quaternion, f4);
            this.scale.lerp(vector32, f4);
            return this;
        }

        @Override // com.badlogic.gdx.utils.Pool.Poolable
        public void reset() {
            idt();
        }

        public Transform set(Transform transform) {
            return set(transform.translation, transform.rotation, transform.scale);
        }

        public Transform set(Vector3 vector3, Quaternion quaternion, Vector3 vector32) {
            this.translation.set(vector3);
            this.rotation.set(quaternion);
            this.scale.set(vector32);
            return this;
        }

        public Matrix4 toMatrix4(Matrix4 matrix4) {
            return matrix4.set(this.translation, this.rotation, this.scale);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.translation.toString());
            String s4 = Application.s("ࣞ");
            sb.append(s4);
            sb.append(this.rotation.toString());
            sb.append(s4);
            sb.append(this.scale.toString());
            return sb.toString();
        }
    }

    public BaseAnimationController(ModelInstance modelInstance) {
        this.target = modelInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected static void applyAnimation(ObjectMap<Node, Transform> objectMap, Pool<Transform> pool, float f4, Animation animation, float f5) {
        if (objectMap == null) {
            Array.ArrayIterator<NodeAnimation> it = animation.nodeAnimations.iterator();
            while (it.hasNext()) {
                applyNodeAnimationDirectly(it.next(), f5);
            }
            return;
        }
        ObjectMap.Keys<Node> it2 = objectMap.keys().iterator();
        while (it2.hasNext()) {
            it2.next().isAnimated = false;
        }
        Array.ArrayIterator<NodeAnimation> it3 = animation.nodeAnimations.iterator();
        while (it3.hasNext()) {
            applyNodeAnimationBlending(it3.next(), objectMap, pool, f4, f5);
        }
        ObjectMap.Entries<Node, Transform> it4 = objectMap.entries().iterator();
        while (it4.hasNext()) {
            ObjectMap.Entry next = it4.next();
            K k4 = next.key;
            if (!((Node) k4).isAnimated) {
                ((Node) k4).isAnimated = true;
                ((Transform) next.value).lerp(((Node) k4).translation, ((Node) k4).rotation, ((Node) k4).scale, f4);
            }
        }
    }

    private static final void applyNodeAnimationBlending(NodeAnimation nodeAnimation, ObjectMap<Node, Transform> objectMap, Pool<Transform> pool, float f4, float f5) {
        Node node = nodeAnimation.node;
        node.isAnimated = true;
        Transform nodeAnimationTransform = getNodeAnimationTransform(nodeAnimation, f5);
        Transform transform = objectMap.get(node, null);
        if (transform != null) {
            if (f4 > 0.999999f) {
                transform.set(nodeAnimationTransform);
                return;
            } else {
                transform.lerp(nodeAnimationTransform, f4);
                return;
            }
        }
        if (f4 > 0.999999f) {
            objectMap.put(node, pool.obtain().set(nodeAnimationTransform));
        } else {
            objectMap.put(node, pool.obtain().set(node.translation, node.rotation, node.scale).lerp(nodeAnimationTransform, f4));
        }
    }

    private static final void applyNodeAnimationDirectly(NodeAnimation nodeAnimation, float f4) {
        Node node = nodeAnimation.node;
        node.isAnimated = true;
        getNodeAnimationTransform(nodeAnimation, f4).toMatrix4(node.localTransform);
    }

    static final <T> int getFirstKeyframeIndexAtTime(Array<NodeKeyframe<T>> array, float f4) {
        int i4 = array.size - 1;
        int i5 = 0;
        if (i4 > 0 && f4 >= array.get(0).keytime && f4 <= array.get(i4).keytime) {
            while (i5 < i4) {
                int i6 = (i5 + i4) / 2;
                int i7 = i6 + 1;
                if (f4 > array.get(i7).keytime) {
                    i5 = i7;
                } else {
                    if (f4 >= array.get(i6).keytime) {
                        return i6;
                    }
                    i4 = i6 - 1;
                }
            }
        }
        return i5;
    }

    private static final Transform getNodeAnimationTransform(NodeAnimation nodeAnimation, float f4) {
        Transform transform = tmpT;
        getTranslationAtTime(nodeAnimation, f4, transform.translation);
        getRotationAtTime(nodeAnimation, f4, transform.rotation);
        getScalingAtTime(nodeAnimation, f4, transform.scale);
        return transform;
    }

    private static final Quaternion getRotationAtTime(NodeAnimation nodeAnimation, float f4, Quaternion quaternion) {
        Array<NodeKeyframe<Quaternion>> array = nodeAnimation.rotation;
        if (array == null) {
            return quaternion.set(nodeAnimation.node.rotation);
        }
        if (array.size == 1) {
            return quaternion.set(array.get(0).value);
        }
        int firstKeyframeIndexAtTime = getFirstKeyframeIndexAtTime(array, f4);
        NodeKeyframe<Quaternion> nodeKeyframe = nodeAnimation.rotation.get(firstKeyframeIndexAtTime);
        quaternion.set(nodeKeyframe.value);
        int i4 = firstKeyframeIndexAtTime + 1;
        Array<NodeKeyframe<Quaternion>> array2 = nodeAnimation.rotation;
        if (i4 < array2.size) {
            NodeKeyframe<Quaternion> nodeKeyframe2 = array2.get(i4);
            float f5 = nodeKeyframe.keytime;
            quaternion.slerp(nodeKeyframe2.value, (f4 - f5) / (nodeKeyframe2.keytime - f5));
        }
        return quaternion;
    }

    private static final Vector3 getScalingAtTime(NodeAnimation nodeAnimation, float f4, Vector3 vector3) {
        Array<NodeKeyframe<Vector3>> array = nodeAnimation.scaling;
        if (array == null) {
            return vector3.set(nodeAnimation.node.scale);
        }
        if (array.size == 1) {
            return vector3.set(array.get(0).value);
        }
        int firstKeyframeIndexAtTime = getFirstKeyframeIndexAtTime(array, f4);
        NodeKeyframe<Vector3> nodeKeyframe = nodeAnimation.scaling.get(firstKeyframeIndexAtTime);
        vector3.set(nodeKeyframe.value);
        int i4 = firstKeyframeIndexAtTime + 1;
        Array<NodeKeyframe<Vector3>> array2 = nodeAnimation.scaling;
        if (i4 < array2.size) {
            NodeKeyframe<Vector3> nodeKeyframe2 = array2.get(i4);
            float f5 = nodeKeyframe.keytime;
            vector3.lerp(nodeKeyframe2.value, (f4 - f5) / (nodeKeyframe2.keytime - f5));
        }
        return vector3;
    }

    private static final Vector3 getTranslationAtTime(NodeAnimation nodeAnimation, float f4, Vector3 vector3) {
        Array<NodeKeyframe<Vector3>> array = nodeAnimation.translation;
        if (array == null) {
            return vector3.set(nodeAnimation.node.translation);
        }
        if (array.size == 1) {
            return vector3.set(array.get(0).value);
        }
        int firstKeyframeIndexAtTime = getFirstKeyframeIndexAtTime(array, f4);
        NodeKeyframe<Vector3> nodeKeyframe = nodeAnimation.translation.get(firstKeyframeIndexAtTime);
        vector3.set(nodeKeyframe.value);
        int i4 = firstKeyframeIndexAtTime + 1;
        Array<NodeKeyframe<Vector3>> array2 = nodeAnimation.translation;
        if (i4 < array2.size) {
            NodeKeyframe<Vector3> nodeKeyframe2 = array2.get(i4);
            float f5 = nodeKeyframe.keytime;
            vector3.lerp(nodeKeyframe2.value, (f4 - f5) / (nodeKeyframe2.keytime - f5));
        }
        return vector3;
    }

    protected void apply(Animation animation, float f4, float f5) {
        if (!this.applying) {
            throw new GdxRuntimeException(Application.s("ࣘ"));
        }
        applyAnimation(transforms, this.transformPool, f5, animation, f4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void applyAnimation(Animation animation, float f4) {
        if (this.applying) {
            throw new GdxRuntimeException(Application.s("ࣙ"));
        }
        applyAnimation(null, null, 1.0f, animation, f4);
        this.target.calculateTransforms();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void applyAnimations(Animation animation, float f4, Animation animation2, float f5, float f6) {
        if (animation2 == null || f6 == 0.0f) {
            applyAnimation(animation, f4);
            return;
        }
        if (animation == null || f6 == 1.0f) {
            applyAnimation(animation2, f5);
        } else {
            if (this.applying) {
                throw new GdxRuntimeException(Application.s("ࣙ"));
            }
            begin();
            apply(animation, f4, 1.0f);
            apply(animation2, f5, f6);
            end();
        }
    }

    protected void begin() {
        if (this.applying) {
            throw new GdxRuntimeException(Application.s("ࣚ"));
        }
        this.applying = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void end() {
        if (!this.applying) {
            throw new GdxRuntimeException(Application.s("ࣛ"));
        }
        ObjectMap.Entries<Node, Transform> it = transforms.entries().iterator();
        while (it.hasNext()) {
            ObjectMap.Entry next = it.next();
            ((Transform) next.value).toMatrix4(((Node) next.key).localTransform);
            this.transformPool.free(next.value);
        }
        transforms.clear();
        this.target.calculateTransforms();
        this.applying = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void removeAnimation(Animation animation) {
        Array.ArrayIterator<NodeAnimation> it = animation.nodeAnimations.iterator();
        while (it.hasNext()) {
            it.next().node.isAnimated = false;
        }
    }
}
