package com.badlogic.gdx.graphics.g3d.utils.shapebuilders;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.g3d.Renderable;
import com.badlogic.gdx.graphics.g3d.RenderableProvider;
import com.badlogic.gdx.graphics.g3d.model.MeshPart;
import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.FlushablePool;

/* loaded from: classes.dex */
public class RenderableShapeBuilder extends BaseShapeBuilder {
    private static final int FLOAT_BYTES = 4;
    private static short[] indices;
    private static float[] vertices;
    private static final RenderablePool renderablesPool = new RenderablePool();
    private static final Array<Renderable> renderables = new Array<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class RenderablePool extends FlushablePool<Renderable> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.badlogic.gdx.utils.Pool
        public Renderable newObject() {
            return new Renderable();
        }

        @Override // com.badlogic.gdx.utils.FlushablePool, com.badlogic.gdx.utils.Pool
        public Renderable obtain() {
            Renderable renderable = (Renderable) super.obtain();
            renderable.environment = null;
            renderable.material = null;
            renderable.meshPart.set("", null, 0, 0, 0);
            renderable.shader = null;
            renderable.userData = null;
            return renderable;
        }
    }

    public static void buildNormals(MeshPartBuilder meshPartBuilder, Renderable renderable, float f4, Color color, Color color2, Color color3) {
        int i4;
        int i5;
        int i6;
        int i7;
        Mesh mesh = renderable.meshPart.mesh;
        int i8 = mesh.getVertexAttribute(1) != null ? mesh.getVertexAttribute(1).offset / 4 : -1;
        int i9 = mesh.getVertexAttribute(8) != null ? mesh.getVertexAttribute(8).offset / 4 : -1;
        int i10 = mesh.getVertexAttribute(128) != null ? mesh.getVertexAttribute(128).offset / 4 : -1;
        int i11 = mesh.getVertexAttribute(256) != null ? mesh.getVertexAttribute(256).offset / 4 : -1;
        int vertexSize = mesh.getVertexSize() / 4;
        if (mesh.getNumIndices() > 0) {
            ensureIndicesCapacity(mesh.getNumIndices());
            MeshPart meshPart = renderable.meshPart;
            mesh.getIndices(meshPart.offset, meshPart.size, indices, 0);
            i5 = minVerticeInIndices();
            i4 = maxVerticeInIndices() - i5;
        } else {
            MeshPart meshPart2 = renderable.meshPart;
            int i12 = meshPart2.offset;
            i4 = meshPart2.size;
            i5 = i12;
        }
        int i13 = i4 * vertexSize;
        ensureVerticesCapacity(i13);
        mesh.getVertices(i5 * vertexSize, i13, vertices, 0);
        while (i5 < i4) {
            int i14 = i5 * vertexSize;
            Vector3 vector3 = BaseShapeBuilder.tmpV0;
            float[] fArr = vertices;
            int i15 = i14 + i8;
            vector3.set(fArr[i15], fArr[i15 + 1], fArr[i15 + 2]);
            if (i9 != -1) {
                Vector3 vector32 = BaseShapeBuilder.tmpV1;
                float[] fArr2 = vertices;
                int i16 = i14 + i9;
                i6 = i8;
                vector32.set(fArr2[i16], fArr2[i16 + 1], fArr2[i16 + 2]);
                BaseShapeBuilder.tmpV2.set(vector3).add(vector32.scl(f4));
                i7 = -1;
            } else {
                i6 = i8;
                i7 = -1;
            }
            if (i10 != i7) {
                Vector3 vector33 = BaseShapeBuilder.tmpV3;
                float[] fArr3 = vertices;
                int i17 = i14 + i10;
                vector33.set(fArr3[i17], fArr3[i17 + 1], fArr3[i17 + 2]);
                BaseShapeBuilder.tmpV4.set(vector3).add(vector33.scl(f4));
                i7 = -1;
            }
            if (i11 != i7) {
                Vector3 vector34 = BaseShapeBuilder.tmpV5;
                float[] fArr4 = vertices;
                int i18 = i14 + i11;
                vector34.set(fArr4[i18], fArr4[i18 + 1], fArr4[i18 + 2]);
                BaseShapeBuilder.tmpV6.set(vector3).add(vector34.scl(f4));
            }
            vector3.mul(renderable.worldTransform);
            Vector3 vector35 = BaseShapeBuilder.tmpV2;
            vector35.mul(renderable.worldTransform);
            Vector3 vector36 = BaseShapeBuilder.tmpV4;
            vector36.mul(renderable.worldTransform);
            Vector3 vector37 = BaseShapeBuilder.tmpV6;
            vector37.mul(renderable.worldTransform);
            if (i9 != -1) {
                meshPartBuilder.setColor(color);
                meshPartBuilder.line(vector3, vector35);
            }
            if (i10 != -1) {
                meshPartBuilder.setColor(color2);
                meshPartBuilder.line(vector3, vector36);
            }
            if (i11 != -1) {
                meshPartBuilder.setColor(color3);
                meshPartBuilder.line(vector3, vector37);
            }
            i5++;
            i8 = i6;
        }
    }

    public static void buildNormals(MeshPartBuilder meshPartBuilder, RenderableProvider renderableProvider, float f4) {
        buildNormals(meshPartBuilder, renderableProvider, f4, BaseShapeBuilder.tmpColor0.set(0.0f, 0.0f, 1.0f, 1.0f), BaseShapeBuilder.tmpColor1.set(1.0f, 0.0f, 0.0f, 1.0f), BaseShapeBuilder.tmpColor2.set(0.0f, 1.0f, 0.0f, 1.0f));
    }

    public static void buildNormals(MeshPartBuilder meshPartBuilder, RenderableProvider renderableProvider, float f4, Color color, Color color2, Color color3) {
        Array<Renderable> array = renderables;
        renderableProvider.getRenderables(array, renderablesPool);
        Array.ArrayIterator<Renderable> it = array.iterator();
        while (it.hasNext()) {
            buildNormals(meshPartBuilder, it.next(), f4, color, color2, color3);
        }
        renderablesPool.flush();
        renderables.clear();
    }

    private static void ensureIndicesCapacity(int i4) {
        short[] sArr = indices;
        if (sArr == null || sArr.length < i4) {
            indices = new short[i4];
        }
    }

    private static void ensureVerticesCapacity(int i4) {
        float[] fArr = vertices;
        if (fArr == null || fArr.length < i4) {
            vertices = new float[i4];
        }
    }

    private static short maxVerticeInIndices() {
        short s4 = Short.MIN_VALUE;
        int i4 = 0;
        while (true) {
            short[] sArr = indices;
            if (i4 >= sArr.length) {
                return s4;
            }
            short s5 = sArr[i4];
            if (s5 > s4) {
                s4 = s5;
            }
            i4++;
        }
    }

    private static short minVerticeInIndices() {
        short s4 = Short.MAX_VALUE;
        int i4 = 0;
        while (true) {
            short[] sArr = indices;
            if (i4 >= sArr.length) {
                return s4;
            }
            short s5 = sArr[i4];
            if (s5 < s4) {
                s4 = s5;
            }
            i4++;
        }
    }
}
