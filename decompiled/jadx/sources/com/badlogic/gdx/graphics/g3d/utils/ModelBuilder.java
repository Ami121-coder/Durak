package com.badlogic.gdx.graphics.g3d.utils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.model.MeshPart;
import com.badlogic.gdx.graphics.g3d.model.Node;
import com.badlogic.gdx.graphics.g3d.model.NodePart;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ModelBuilder {
    private Model model;
    private Node node;
    private Array<MeshBuilder> builders = new Array<>();
    private Matrix4 tmpTransform = new Matrix4();

    private void endnode() {
        if (this.node != null) {
            this.node = null;
        }
    }

    private MeshBuilder getBuilder(VertexAttributes vertexAttributes) {
        Array.ArrayIterator<MeshBuilder> it = this.builders.iterator();
        while (it.hasNext()) {
            MeshBuilder next = it.next();
            if (next.getAttributes().equals(vertexAttributes) && next.lastIndex() < 32768) {
                return next;
            }
        }
        MeshBuilder meshBuilder = new MeshBuilder();
        meshBuilder.begin(vertexAttributes);
        this.builders.add(meshBuilder);
        return meshBuilder;
    }

    public static void rebuildReferences(Model model) {
        model.materials.clear();
        model.meshes.clear();
        model.meshParts.clear();
        Array.ArrayIterator<Node> it = model.nodes.iterator();
        while (it.hasNext()) {
            rebuildReferences(model, it.next());
        }
    }

    private static void rebuildReferences(Model model, Node node) {
        Array.ArrayIterator<NodePart> it = node.parts.iterator();
        while (it.hasNext()) {
            NodePart next = it.next();
            if (!model.materials.contains(next.material, true)) {
                model.materials.add(next.material);
            }
            if (!model.meshParts.contains(next.meshPart, true)) {
                model.meshParts.add(next.meshPart);
                if (!model.meshes.contains(next.meshPart.mesh, true)) {
                    model.meshes.add(next.meshPart.mesh);
                }
                model.manageDisposable(next.meshPart.mesh);
            }
        }
        Iterator<Node> it2 = node.getChildren().iterator();
        while (it2.hasNext()) {
            rebuildReferences(model, it2.next());
        }
    }

    public void begin() {
        if (this.model != null) {
            throw new GdxRuntimeException(Application.s("ࣵ"));
        }
        this.node = null;
        this.model = new Model();
        this.builders.clear();
    }

    public Model createArrow(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, int i4, int i5, Material material, long j2) {
        begin();
        part(Application.s("ࣶ"), i5, j2, material).arrow(f4, f5, f6, f7, f8, f9, f10, f11, i4);
        return end();
    }

    public Model createArrow(Vector3 vector3, Vector3 vector32, Material material, long j2) {
        return createArrow(vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z, 0.1f, 0.1f, 5, 4, material, j2);
    }

    public Model createBox(float f4, float f5, float f6, int i4, Material material, long j2) {
        begin();
        part(Application.s("ࣷ"), i4, j2, material).box(f4, f5, f6);
        return end();
    }

    public Model createBox(float f4, float f5, float f6, Material material, long j2) {
        return createBox(f4, f5, f6, 4, material, j2);
    }

    public Model createCapsule(float f4, float f5, int i4, int i5, Material material, long j2) {
        begin();
        part(Application.s("ࣸ"), i5, j2, material).capsule(f4, f5, i4);
        return end();
    }

    public Model createCapsule(float f4, float f5, int i4, Material material, long j2) {
        return createCapsule(f4, f5, i4, 4, material, j2);
    }

    public Model createCone(float f4, float f5, float f6, int i4, int i5, Material material, long j2) {
        return createCone(f4, f5, f6, i4, i5, material, j2, 0.0f, 360.0f);
    }

    public Model createCone(float f4, float f5, float f6, int i4, int i5, Material material, long j2, float f7, float f8) {
        begin();
        part(Application.s("ࣹ"), i5, j2, material).cone(f4, f5, f6, i4, f7, f8);
        return end();
    }

    public Model createCone(float f4, float f5, float f6, int i4, Material material, long j2) {
        return createCone(f4, f5, f6, i4, 4, material, j2);
    }

    public Model createCone(float f4, float f5, float f6, int i4, Material material, long j2, float f7, float f8) {
        return createCone(f4, f5, f6, i4, 4, material, j2, f7, f8);
    }

    public Model createCylinder(float f4, float f5, float f6, int i4, int i5, Material material, long j2) {
        return createCylinder(f4, f5, f6, i4, i5, material, j2, 0.0f, 360.0f);
    }

    public Model createCylinder(float f4, float f5, float f6, int i4, int i5, Material material, long j2, float f7, float f8) {
        begin();
        part(Application.s("ࣺ"), i5, j2, material).cylinder(f4, f5, f6, i4, f7, f8);
        return end();
    }

    public Model createCylinder(float f4, float f5, float f6, int i4, Material material, long j2) {
        return createCylinder(f4, f5, f6, i4, 4, material, j2);
    }

    public Model createCylinder(float f4, float f5, float f6, int i4, Material material, long j2, float f7, float f8) {
        return createCylinder(f4, f5, f6, i4, 4, material, j2, f7, f8);
    }

    public Model createLineGrid(int i4, int i5, float f4, float f5, Material material, long j2) {
        begin();
        MeshPartBuilder part = part(Application.s("ࣻ"), 1, j2, material);
        float f6 = (i4 * f4) / 2.0f;
        float f7 = (i5 * f5) / 2.0f;
        float f8 = -f6;
        float f9 = -f7;
        float f10 = f8;
        float f11 = f10;
        for (int i6 = 0; i6 <= i4; i6++) {
            part.line(f10, 0.0f, f7, f11, 0.0f, f9);
            f10 += f4;
            f11 += f4;
        }
        float f12 = f9;
        for (int i7 = 0; i7 <= i5; i7++) {
            part.line(f8, 0.0f, f9, f6, 0.0f, f12);
            f9 += f5;
            f12 += f5;
        }
        return end();
    }

    public Model createRect(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, int i4, Material material, long j2) {
        begin();
        part(Application.s("ࣼ"), i4, j2, material).rect(f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18);
        return end();
    }

    public Model createRect(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, Material material, long j2) {
        return createRect(f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, 4, material, j2);
    }

    public Model createSphere(float f4, float f5, float f6, int i4, int i5, int i6, Material material, long j2) {
        return createSphere(f4, f5, f6, i4, i5, i6, material, j2, 0.0f, 360.0f, 0.0f, 180.0f);
    }

    public Model createSphere(float f4, float f5, float f6, int i4, int i5, int i6, Material material, long j2, float f7, float f8, float f9, float f10) {
        begin();
        part(Application.s("ࣽ"), i6, j2, material).sphere(f4, f5, f6, i4, i5, f7, f8, f9, f10);
        return end();
    }

    public Model createSphere(float f4, float f5, float f6, int i4, int i5, Material material, long j2) {
        return createSphere(f4, f5, f6, i4, i5, 4, material, j2);
    }

    public Model createSphere(float f4, float f5, float f6, int i4, int i5, Material material, long j2, float f7, float f8, float f9, float f10) {
        return createSphere(f4, f5, f6, i4, i5, 4, material, j2, f7, f8, f9, f10);
    }

    public Model createXYZCoordinates(float f4, float f5, float f6, int i4, int i5, Material material, long j2) {
        begin();
        node();
        MeshPartBuilder part = part(Application.s("ࣾ"), i5, j2, material);
        part.setColor(Color.RED);
        part.arrow(0.0f, 0.0f, 0.0f, f4, 0.0f, 0.0f, f5, f6, i4);
        part.setColor(Color.GREEN);
        part.arrow(0.0f, 0.0f, 0.0f, 0.0f, f4, 0.0f, f5, f6, i4);
        part.setColor(Color.BLUE);
        part.arrow(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4, f5, f6, i4);
        return end();
    }

    public Model createXYZCoordinates(float f4, Material material, long j2) {
        return createXYZCoordinates(f4, 0.1f, 0.1f, 5, 4, material, j2);
    }

    public Model end() {
        Model model = this.model;
        if (model == null) {
            throw new GdxRuntimeException(Application.s("ࣿ"));
        }
        endnode();
        this.model = null;
        Array.ArrayIterator<MeshBuilder> it = this.builders.iterator();
        while (it.hasNext()) {
            it.next().end();
        }
        this.builders.clear();
        rebuildReferences(model);
        return model;
    }

    public void manage(Disposable disposable) {
        Model model = this.model;
        if (model == null) {
            throw new GdxRuntimeException(Application.s("ࣿ"));
        }
        model.manageDisposable(disposable);
    }

    public Node node() {
        Node node = new Node();
        node(node);
        node.id = Application.s("ऀ") + this.model.nodes.size;
        return node;
    }

    protected Node node(Node node) {
        if (this.model == null) {
            throw new GdxRuntimeException(Application.s("ࣿ"));
        }
        endnode();
        this.model.nodes.add(node);
        this.node = node;
        return node;
    }

    public Node node(String str, Model model) {
        Node node = new Node();
        node.id = str;
        node.addChildren(model.nodes);
        node(node);
        Iterator<Disposable> it = model.getManagedDisposables().iterator();
        while (it.hasNext()) {
            manage(it.next());
        }
        return node;
    }

    public MeshPart part(String str, Mesh mesh, int i4, int i5, int i6, Material material) {
        MeshPart meshPart = new MeshPart();
        meshPart.id = str;
        meshPart.primitiveType = i4;
        meshPart.mesh = mesh;
        meshPart.offset = i5;
        meshPart.size = i6;
        part(meshPart, material);
        return meshPart;
    }

    public MeshPart part(String str, Mesh mesh, int i4, Material material) {
        return part(str, mesh, i4, 0, mesh.getNumIndices(), material);
    }

    public MeshPartBuilder part(String str, int i4, long j2, Material material) {
        return part(str, i4, MeshBuilder.createAttributes(j2), material);
    }

    public MeshPartBuilder part(String str, int i4, VertexAttributes vertexAttributes, Material material) {
        MeshBuilder builder = getBuilder(vertexAttributes);
        part(builder.part(str, i4), material);
        return builder;
    }

    public void part(MeshPart meshPart, Material material) {
        if (this.node == null) {
            node();
        }
        this.node.parts.add(new NodePart(meshPart, material));
    }
}
