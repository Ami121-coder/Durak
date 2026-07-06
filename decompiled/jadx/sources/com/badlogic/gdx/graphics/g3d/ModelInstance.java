package com.badlogic.gdx.graphics.g3d;

import com.badlogic.gdx.graphics.g3d.model.Animation;
import com.badlogic.gdx.graphics.g3d.model.Node;
import com.badlogic.gdx.graphics.g3d.model.NodeAnimation;
import com.badlogic.gdx.graphics.g3d.model.NodeKeyframe;
import com.badlogic.gdx.graphics.g3d.model.NodePart;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.BoundingBox;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ArrayMap;
import com.badlogic.gdx.utils.Pool;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ModelInstance implements RenderableProvider {
    public static boolean defaultShareKeyframes = true;
    public final Array<Animation> animations;
    public final Array<Material> materials;
    public final Model model;
    public final Array<Node> nodes;
    public Matrix4 transform;
    public Object userData;

    public ModelInstance(Model model) {
        this(model, (String[]) null);
    }

    public ModelInstance(Model model, float f4, float f5, float f6) {
        this(model);
        this.transform.setToTranslation(f4, f5, f6);
    }

    public ModelInstance(Model model, Matrix4 matrix4) {
        this(model, matrix4, (String[]) null);
    }

    public ModelInstance(Model model, Matrix4 matrix4, Array<String> array) {
        this(model, matrix4, array, defaultShareKeyframes);
    }

    public ModelInstance(Model model, Matrix4 matrix4, Array<String> array, boolean z4) {
        this.materials = new Array<>();
        this.nodes = new Array<>();
        this.animations = new Array<>();
        this.model = model;
        this.transform = matrix4 == null ? new Matrix4() : matrix4;
        copyNodes(model.nodes, array);
        copyAnimations(model.animations, z4);
        calculateTransforms();
    }

    public ModelInstance(Model model, Matrix4 matrix4, String str, boolean z4) {
        this(model, matrix4, str, false, false, z4);
    }

    public ModelInstance(Model model, Matrix4 matrix4, String str, boolean z4, boolean z5) {
        this(model, matrix4, str, true, z4, z5);
    }

    public ModelInstance(Model model, Matrix4 matrix4, String str, boolean z4, boolean z5, boolean z6) {
        this(model, matrix4, str, z4, z5, z6, defaultShareKeyframes);
    }

    public ModelInstance(Model model, Matrix4 matrix4, String str, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.materials = new Array<>();
        Array<Node> array = new Array<>();
        this.nodes = array;
        this.animations = new Array<>();
        this.model = model;
        this.transform = matrix4 == null ? new Matrix4() : matrix4;
        Node node = model.getNode(str, z4);
        Node copy = node.copy();
        array.add(copy);
        if (z6) {
            this.transform.mul(z5 ? node.globalTransform : node.localTransform);
            copy.translation.set(0.0f, 0.0f, 0.0f);
            copy.rotation.idt();
            copy.scale.set(1.0f, 1.0f, 1.0f);
        } else if (z5 && copy.hasParent()) {
            this.transform.mul(node.getParent().globalTransform);
        }
        invalidate();
        copyAnimations(model.animations, z7);
        calculateTransforms();
    }

    public ModelInstance(Model model, Matrix4 matrix4, String... strArr) {
        this.materials = new Array<>();
        this.nodes = new Array<>();
        this.animations = new Array<>();
        this.model = model;
        this.transform = matrix4 == null ? new Matrix4() : matrix4;
        if (strArr == null) {
            copyNodes(model.nodes);
        } else {
            copyNodes(model.nodes, strArr);
        }
        copyAnimations(model.animations, defaultShareKeyframes);
        calculateTransforms();
    }

    public ModelInstance(Model model, Vector3 vector3) {
        this(model);
        this.transform.setToTranslation(vector3);
    }

    public ModelInstance(Model model, Array<String> array) {
        this(model, (Matrix4) null, array);
    }

    public ModelInstance(Model model, String str, boolean z4) {
        this(model, null, str, false, false, z4);
    }

    public ModelInstance(Model model, String str, boolean z4, boolean z5) {
        this(model, null, str, true, z4, z5);
    }

    public ModelInstance(Model model, String str, boolean z4, boolean z5, boolean z6) {
        this(model, null, str, z4, z5, z6);
    }

    public ModelInstance(Model model, String... strArr) {
        this(model, (Matrix4) null, strArr);
    }

    public ModelInstance(ModelInstance modelInstance) {
        this(modelInstance, modelInstance.transform.cpy());
    }

    public ModelInstance(ModelInstance modelInstance, Matrix4 matrix4) {
        this(modelInstance, matrix4, defaultShareKeyframes);
    }

    public ModelInstance(ModelInstance modelInstance, Matrix4 matrix4, boolean z4) {
        this.materials = new Array<>();
        this.nodes = new Array<>();
        this.animations = new Array<>();
        this.model = modelInstance.model;
        this.transform = matrix4 == null ? new Matrix4() : matrix4;
        copyNodes(modelInstance.nodes);
        copyAnimations(modelInstance.animations, z4);
        calculateTransforms();
    }

    private void copyNodes(Array<Node> array) {
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.nodes.add(array.get(i5).copy());
        }
        invalidate();
    }

    private void copyNodes(Array<Node> array, Array<String> array2) {
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            Node node = array.get(i5);
            Array.ArrayIterator<String> it = array2.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().equals(node.id)) {
                        this.nodes.add(node.copy());
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        invalidate();
    }

    private void copyNodes(Array<Node> array, String... strArr) {
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            Node node = array.get(i5);
            int length = strArr.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                if (strArr[i6].equals(node.id)) {
                    this.nodes.add(node.copy());
                    break;
                }
                i6++;
            }
        }
        invalidate();
    }

    private void invalidate() {
        int i4 = this.nodes.size;
        for (int i5 = 0; i5 < i4; i5++) {
            invalidate(this.nodes.get(i5));
        }
    }

    private void invalidate(Node node) {
        int i4 = node.parts.size;
        for (int i5 = 0; i5 < i4; i5++) {
            NodePart nodePart = node.parts.get(i5);
            ArrayMap<Node, Matrix4> arrayMap = nodePart.invBoneBindTransforms;
            if (arrayMap != null) {
                for (int i6 = 0; i6 < arrayMap.size; i6++) {
                    Node[] nodeArr = arrayMap.keys;
                    nodeArr[i6] = getNode(nodeArr[i6].id);
                }
            }
            if (!this.materials.contains(nodePart.material, true)) {
                int indexOf = this.materials.indexOf(nodePart.material, false);
                if (indexOf < 0) {
                    Array<Material> array = this.materials;
                    Material copy = nodePart.material.copy();
                    nodePart.material = copy;
                    array.add(copy);
                } else {
                    nodePart.material = this.materials.get(indexOf);
                }
            }
        }
        int childCount = node.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            invalidate(node.getChild(i7));
        }
    }

    public BoundingBox calculateBoundingBox(BoundingBox boundingBox) {
        boundingBox.inf();
        return extendBoundingBox(boundingBox);
    }

    public void calculateTransforms() {
        int i4 = this.nodes.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.nodes.get(i5).calculateTransforms(true);
        }
        for (int i6 = 0; i6 < i4; i6++) {
            this.nodes.get(i6).calculateBoneTransforms(true);
        }
    }

    public ModelInstance copy() {
        return new ModelInstance(this);
    }

    public void copyAnimation(Animation animation) {
        copyAnimation(animation, defaultShareKeyframes);
    }

    public void copyAnimation(Animation animation, boolean z4) {
        Animation animation2 = new Animation();
        animation2.id = animation.id;
        animation2.duration = animation.duration;
        Array.ArrayIterator<NodeAnimation> it = animation.nodeAnimations.iterator();
        while (it.hasNext()) {
            NodeAnimation next = it.next();
            Node node = getNode(next.node.id);
            if (node != null) {
                NodeAnimation nodeAnimation = new NodeAnimation();
                nodeAnimation.node = node;
                if (z4) {
                    nodeAnimation.translation = next.translation;
                    nodeAnimation.rotation = next.rotation;
                    nodeAnimation.scaling = next.scaling;
                } else {
                    if (next.translation != null) {
                        nodeAnimation.translation = new Array<>();
                        Array.ArrayIterator<NodeKeyframe<Vector3>> it2 = next.translation.iterator();
                        while (it2.hasNext()) {
                            NodeKeyframe<Vector3> next2 = it2.next();
                            nodeAnimation.translation.add(new NodeKeyframe<>(next2.keytime, next2.value));
                        }
                    }
                    if (next.rotation != null) {
                        nodeAnimation.rotation = new Array<>();
                        Array.ArrayIterator<NodeKeyframe<Quaternion>> it3 = next.rotation.iterator();
                        while (it3.hasNext()) {
                            NodeKeyframe<Quaternion> next3 = it3.next();
                            nodeAnimation.rotation.add(new NodeKeyframe<>(next3.keytime, next3.value));
                        }
                    }
                    if (next.scaling != null) {
                        nodeAnimation.scaling = new Array<>();
                        Array.ArrayIterator<NodeKeyframe<Vector3>> it4 = next.scaling.iterator();
                        while (it4.hasNext()) {
                            NodeKeyframe<Vector3> next4 = it4.next();
                            nodeAnimation.scaling.add(new NodeKeyframe<>(next4.keytime, next4.value));
                        }
                    }
                }
                if (nodeAnimation.translation != null || nodeAnimation.rotation != null || nodeAnimation.scaling != null) {
                    animation2.nodeAnimations.add(nodeAnimation);
                }
            }
        }
        if (animation2.nodeAnimations.size > 0) {
            this.animations.add(animation2);
        }
    }

    public void copyAnimations(Iterable<Animation> iterable) {
        Iterator<Animation> it = iterable.iterator();
        while (it.hasNext()) {
            copyAnimation(it.next(), defaultShareKeyframes);
        }
    }

    public void copyAnimations(Iterable<Animation> iterable, boolean z4) {
        Iterator<Animation> it = iterable.iterator();
        while (it.hasNext()) {
            copyAnimation(it.next(), z4);
        }
    }

    public BoundingBox extendBoundingBox(BoundingBox boundingBox) {
        int i4 = this.nodes.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.nodes.get(i5).extendBoundingBox(boundingBox);
        }
        return boundingBox;
    }

    public Animation getAnimation(String str) {
        return getAnimation(str, false);
    }

    public Animation getAnimation(String str, boolean z4) {
        int i4 = this.animations.size;
        int i5 = 0;
        if (z4) {
            while (i5 < i4) {
                Animation animation = this.animations.get(i5);
                if (animation.id.equalsIgnoreCase(str)) {
                    return animation;
                }
                i5++;
            }
            return null;
        }
        while (i5 < i4) {
            Animation animation2 = this.animations.get(i5);
            if (animation2.id.equals(str)) {
                return animation2;
            }
            i5++;
        }
        return null;
    }

    public Material getMaterial(String str) {
        return getMaterial(str, true);
    }

    public Material getMaterial(String str, boolean z4) {
        int i4 = this.materials.size;
        int i5 = 0;
        if (z4) {
            while (i5 < i4) {
                Material material = this.materials.get(i5);
                if (material.id.equalsIgnoreCase(str)) {
                    return material;
                }
                i5++;
            }
            return null;
        }
        while (i5 < i4) {
            Material material2 = this.materials.get(i5);
            if (material2.id.equals(str)) {
                return material2;
            }
            i5++;
        }
        return null;
    }

    public Node getNode(String str) {
        return getNode(str, true);
    }

    public Node getNode(String str, boolean z4) {
        return getNode(str, z4, false);
    }

    public Node getNode(String str, boolean z4, boolean z5) {
        return Node.getNode(this.nodes, str, z4, z5);
    }

    public Renderable getRenderable(Renderable renderable) {
        return getRenderable(renderable, this.nodes.get(0));
    }

    public Renderable getRenderable(Renderable renderable, Node node) {
        return getRenderable(renderable, node, node.parts.get(0));
    }

    public Renderable getRenderable(Renderable renderable, Node node, NodePart nodePart) {
        Matrix4 matrix4;
        nodePart.setRenderable(renderable);
        if (nodePart.bones != null || (matrix4 = this.transform) == null) {
            Matrix4 matrix42 = this.transform;
            if (matrix42 != null) {
                renderable.worldTransform.set(matrix42);
            } else {
                renderable.worldTransform.idt();
            }
        } else {
            renderable.worldTransform.set(matrix4).mul(node.globalTransform);
        }
        renderable.userData = this.userData;
        return renderable;
    }

    protected void getRenderables(Node node, Array<Renderable> array, Pool<Renderable> pool) {
        Array<NodePart> array2 = node.parts;
        if (array2.size > 0) {
            Array.ArrayIterator<NodePart> it = array2.iterator();
            while (it.hasNext()) {
                NodePart next = it.next();
                if (next.enabled) {
                    array.add(getRenderable(pool.obtain(), node, next));
                }
            }
        }
        Iterator<Node> it2 = node.getChildren().iterator();
        while (it2.hasNext()) {
            getRenderables(it2.next(), array, pool);
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.RenderableProvider
    public void getRenderables(Array<Renderable> array, Pool<Renderable> pool) {
        Array.ArrayIterator<Node> it = this.nodes.iterator();
        while (it.hasNext()) {
            getRenderables(it.next(), array, pool);
        }
    }
}
