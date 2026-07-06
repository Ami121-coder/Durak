package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.glutils.IndexArray;
import com.badlogic.gdx.graphics.glutils.IndexBufferObject;
import com.badlogic.gdx.graphics.glutils.IndexBufferObjectSubData;
import com.badlogic.gdx.graphics.glutils.IndexData;
import com.badlogic.gdx.graphics.glutils.InstanceBufferObject;
import com.badlogic.gdx.graphics.glutils.InstanceData;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.graphics.glutils.VertexArray;
import com.badlogic.gdx.graphics.glutils.VertexBufferObject;
import com.badlogic.gdx.graphics.glutils.VertexBufferObjectSubData;
import com.badlogic.gdx.graphics.glutils.VertexBufferObjectWithVAO;
import com.badlogic.gdx.graphics.glutils.VertexData;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.BoundingBox;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class Mesh implements Disposable {
    static final Map<Application, Array<Mesh>> meshes = new HashMap();
    boolean autoBind;
    final IndexData indices;
    InstanceData instances;
    boolean isInstanced;
    final boolean isVertexArray;
    private final Vector3 tmpV;
    final VertexData vertices;

    /* renamed from: com.badlogic.gdx.graphics.Mesh$1, reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$graphics$Mesh$VertexDataType;

        static {
            int[] iArr = new int[VertexDataType.values().length];
            $SwitchMap$com$badlogic$gdx$graphics$Mesh$VertexDataType = iArr;
            try {
                iArr[VertexDataType.VertexBufferObject.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Mesh$VertexDataType[VertexDataType.VertexBufferObjectSubData.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Mesh$VertexDataType[VertexDataType.VertexBufferObjectWithVAO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Mesh$VertexDataType[VertexDataType.VertexArray.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum VertexDataType {
        VertexArray,
        VertexBufferObject,
        VertexBufferObjectSubData,
        VertexBufferObjectWithVAO
    }

    public Mesh(VertexDataType vertexDataType, boolean z4, int i4, int i5, VertexAttributes vertexAttributes) {
        this.autoBind = true;
        this.isInstanced = false;
        this.tmpV = new Vector3();
        int i6 = AnonymousClass1.$SwitchMap$com$badlogic$gdx$graphics$Mesh$VertexDataType[vertexDataType.ordinal()];
        if (i6 == 1) {
            this.vertices = new VertexBufferObject(z4, i4, vertexAttributes);
            this.indices = new IndexBufferObject(z4, i5);
            this.isVertexArray = false;
        } else if (i6 == 2) {
            this.vertices = new VertexBufferObjectSubData(z4, i4, vertexAttributes);
            this.indices = new IndexBufferObjectSubData(z4, i5);
            this.isVertexArray = false;
        } else if (i6 != 3) {
            this.vertices = new VertexArray(i4, vertexAttributes);
            this.indices = new IndexArray(i5);
            this.isVertexArray = true;
        } else {
            this.vertices = new VertexBufferObjectWithVAO(z4, i4, vertexAttributes);
            this.indices = new IndexBufferObjectSubData(z4, i5);
            this.isVertexArray = false;
        }
        addManagedMesh(Gdx.app, this);
    }

    public Mesh(VertexDataType vertexDataType, boolean z4, int i4, int i5, VertexAttribute... vertexAttributeArr) {
        this(vertexDataType, z4, i4, i5, new VertexAttributes(vertexAttributeArr));
    }

    protected Mesh(VertexData vertexData, IndexData indexData, boolean z4) {
        this.autoBind = true;
        this.isInstanced = false;
        this.tmpV = new Vector3();
        this.vertices = vertexData;
        this.indices = indexData;
        this.isVertexArray = z4;
        addManagedMesh(Gdx.app, this);
    }

    public Mesh(boolean z4, int i4, int i5, VertexAttributes vertexAttributes) {
        this.autoBind = true;
        this.isInstanced = false;
        this.tmpV = new Vector3();
        this.vertices = makeVertexBuffer(z4, i4, vertexAttributes);
        this.indices = new IndexBufferObject(z4, i5);
        this.isVertexArray = false;
        addManagedMesh(Gdx.app, this);
    }

    public Mesh(boolean z4, int i4, int i5, VertexAttribute... vertexAttributeArr) {
        this.autoBind = true;
        this.isInstanced = false;
        this.tmpV = new Vector3();
        this.vertices = makeVertexBuffer(z4, i4, new VertexAttributes(vertexAttributeArr));
        this.indices = new IndexBufferObject(z4, i5);
        this.isVertexArray = false;
        addManagedMesh(Gdx.app, this);
    }

    public Mesh(boolean z4, boolean z5, int i4, int i5, VertexAttributes vertexAttributes) {
        this.autoBind = true;
        this.isInstanced = false;
        this.tmpV = new Vector3();
        this.vertices = makeVertexBuffer(z4, i4, vertexAttributes);
        this.indices = new IndexBufferObject(z5, i5);
        this.isVertexArray = false;
        addManagedMesh(Gdx.app, this);
    }

    private static void addManagedMesh(Application application, Mesh mesh) {
        Map<Application, Array<Mesh>> map = meshes;
        Array<Mesh> array = map.get(application);
        if (array == null) {
            array = new Array<>();
        }
        array.add(mesh);
        map.put(application, array);
    }

    public static void clearAllMeshes(Application application) {
        meshes.remove(application);
    }

    public static String getManagedStatus() {
        StringBuilder sb = new StringBuilder();
        sb.append(com.google.android.play.core.common.Application.s("ֻ"));
        Iterator<Application> it = meshes.keySet().iterator();
        while (it.hasNext()) {
            sb.append(meshes.get(it.next()).size);
            sb.append(com.google.android.play.core.common.Application.s("ּ"));
        }
        sb.append(com.google.android.play.core.common.Application.s("ֽ"));
        return sb.toString();
    }

    public static void invalidateAllMeshes(Application application) {
        Array<Mesh> array = meshes.get(application);
        if (array == null) {
            return;
        }
        for (int i4 = 0; i4 < array.size; i4++) {
            array.get(i4).vertices.invalidate();
            array.get(i4).indices.invalidate();
        }
    }

    private VertexData makeVertexBuffer(boolean z4, int i4, VertexAttributes vertexAttributes) {
        return Gdx.gl30 != null ? new VertexBufferObjectWithVAO(z4, i4, vertexAttributes) : new VertexBufferObject(z4, i4, vertexAttributes);
    }

    public static void transform(Matrix4 matrix4, float[] fArr, int i4, int i5, int i6, int i7, int i8) {
        if (i5 < 0 || i6 < 1 || i5 + i6 > i4) {
            throw new IndexOutOfBoundsException();
        }
        if (i7 < 0 || i8 < 1 || (i7 + i8) * i4 > fArr.length) {
            throw new IndexOutOfBoundsException(com.google.android.play.core.common.Application.s("־") + i7 + com.google.android.play.core.common.Application.s("ֿ") + i8 + com.google.android.play.core.common.Application.s("׀") + i4 + com.google.android.play.core.common.Application.s("ׁ") + fArr.length);
        }
        Vector3 vector3 = new Vector3();
        int i9 = i5 + (i7 * i4);
        int i10 = 0;
        if (i6 == 1) {
            while (i10 < i8) {
                vector3.set(fArr[i9], 0.0f, 0.0f).mul(matrix4);
                fArr[i9] = vector3.f8840x;
                i9 += i4;
                i10++;
            }
            return;
        }
        if (i6 == 2) {
            while (i10 < i8) {
                int i11 = i9 + 1;
                vector3.set(fArr[i9], fArr[i11], 0.0f).mul(matrix4);
                fArr[i9] = vector3.f8840x;
                fArr[i11] = vector3.f8841y;
                i9 += i4;
                i10++;
            }
            return;
        }
        if (i6 != 3) {
            return;
        }
        while (i10 < i8) {
            int i12 = i9 + 1;
            int i13 = i9 + 2;
            vector3.set(fArr[i9], fArr[i12], fArr[i13]).mul(matrix4);
            fArr[i9] = vector3.f8840x;
            fArr[i12] = vector3.f8841y;
            fArr[i13] = vector3.f8842z;
            i9 += i4;
            i10++;
        }
    }

    public static void transformUV(Matrix3 matrix3, float[] fArr, int i4, int i5, int i6, int i7) {
        if (i6 < 0 || i7 < 1 || (i6 + i7) * i4 > fArr.length) {
            throw new IndexOutOfBoundsException(com.google.android.play.core.common.Application.s("־") + i6 + com.google.android.play.core.common.Application.s("ֿ") + i7 + com.google.android.play.core.common.Application.s("׀") + i4 + com.google.android.play.core.common.Application.s("ׁ") + fArr.length);
        }
        Vector2 vector2 = new Vector2();
        int i8 = i5 + (i6 * i4);
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = i8 + 1;
            vector2.set(fArr[i8], fArr[i10]).mul(matrix3);
            fArr[i8] = vector2.f8838x;
            fArr[i10] = vector2.f8839y;
            i8 += i4;
        }
    }

    public void bind(ShaderProgram shaderProgram) {
        bind(shaderProgram, null, null);
    }

    public void bind(ShaderProgram shaderProgram, int[] iArr, int[] iArr2) {
        this.vertices.bind(shaderProgram, iArr);
        InstanceData instanceData = this.instances;
        if (instanceData != null && instanceData.getNumInstances() > 0) {
            this.instances.bind(shaderProgram, iArr2);
        }
        if (this.indices.getNumIndices() > 0) {
            this.indices.bind();
        }
    }

    public BoundingBox calculateBoundingBox() {
        BoundingBox boundingBox = new BoundingBox();
        calculateBoundingBox(boundingBox);
        return boundingBox;
    }

    public BoundingBox calculateBoundingBox(BoundingBox boundingBox, int i4, int i5) {
        return extendBoundingBox(boundingBox.inf(), i4, i5);
    }

    public BoundingBox calculateBoundingBox(BoundingBox boundingBox, int i4, int i5, Matrix4 matrix4) {
        return extendBoundingBox(boundingBox.inf(), i4, i5, matrix4);
    }

    public void calculateBoundingBox(BoundingBox boundingBox) {
        int numVertices = getNumVertices();
        if (numVertices == 0) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ׂ"));
        }
        int i4 = 0;
        FloatBuffer buffer = this.vertices.getBuffer(false);
        boundingBox.inf();
        VertexAttribute vertexAttribute = getVertexAttribute(1);
        int i5 = vertexAttribute.offset / 4;
        int i6 = this.vertices.getAttributes().vertexSize / 4;
        int i7 = vertexAttribute.numComponents;
        if (i7 == 1) {
            while (i4 < numVertices) {
                boundingBox.ext(buffer.get(i5), 0.0f, 0.0f);
                i5 += i6;
                i4++;
            }
            return;
        }
        if (i7 == 2) {
            while (i4 < numVertices) {
                boundingBox.ext(buffer.get(i5), buffer.get(i5 + 1), 0.0f);
                i5 += i6;
                i4++;
            }
            return;
        }
        if (i7 != 3) {
            return;
        }
        while (i4 < numVertices) {
            boundingBox.ext(buffer.get(i5), buffer.get(i5 + 1), buffer.get(i5 + 2));
            i5 += i6;
            i4++;
        }
    }

    public float calculateRadius(float f4, float f5, float f6) {
        return calculateRadius(f4, f5, f6, 0, getNumIndices(), null);
    }

    public float calculateRadius(float f4, float f5, float f6, int i4, int i5) {
        return calculateRadius(f4, f5, f6, i4, i5, null);
    }

    public float calculateRadius(float f4, float f5, float f6, int i4, int i5, Matrix4 matrix4) {
        return (float) Math.sqrt(calculateRadiusSquared(f4, f5, f6, i4, i5, matrix4));
    }

    public float calculateRadius(Vector3 vector3) {
        return calculateRadius(vector3.f8840x, vector3.f8841y, vector3.f8842z, 0, getNumIndices(), null);
    }

    public float calculateRadius(Vector3 vector3, int i4, int i5) {
        return calculateRadius(vector3.f8840x, vector3.f8841y, vector3.f8842z, i4, i5, null);
    }

    public float calculateRadius(Vector3 vector3, int i4, int i5, Matrix4 matrix4) {
        return calculateRadius(vector3.f8840x, vector3.f8841y, vector3.f8842z, i4, i5, matrix4);
    }

    public float calculateRadiusSquared(float f4, float f5, float f6, int i4, int i5, Matrix4 matrix4) {
        int i6;
        int numIndices = getNumIndices();
        if (i4 < 0 || i5 < 1 || (i6 = i4 + i5) > numIndices) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("׃"));
        }
        FloatBuffer buffer = this.vertices.getBuffer(false);
        ShortBuffer buffer2 = this.indices.getBuffer(false);
        VertexAttribute vertexAttribute = getVertexAttribute(1);
        int i7 = vertexAttribute.offset / 4;
        int i8 = this.vertices.getAttributes().vertexSize / 4;
        int i9 = vertexAttribute.numComponents;
        short s4 = 65535;
        float f7 = 0.0f;
        if (i9 == 1) {
            float f8 = 0.0f;
            for (int i10 = i4; i10 < i6; i10++) {
                this.tmpV.set(buffer.get(((buffer2.get(i10) & 65535) * i8) + i7), 0.0f, 0.0f);
                if (matrix4 != null) {
                    this.tmpV.mul(matrix4);
                }
                float len2 = this.tmpV.sub(f4, f5, f6).len2();
                if (len2 > f8) {
                    f8 = len2;
                }
            }
            return f8;
        }
        if (i9 == 2) {
            float f9 = 0.0f;
            for (int i11 = i4; i11 < i6; i11++) {
                int i12 = ((buffer2.get(i11) & 65535) * i8) + i7;
                this.tmpV.set(buffer.get(i12), buffer.get(i12 + 1), 0.0f);
                if (matrix4 != null) {
                    this.tmpV.mul(matrix4);
                }
                float len22 = this.tmpV.sub(f4, f5, f6).len2();
                if (len22 > f9) {
                    f9 = len22;
                }
            }
            return f9;
        }
        if (i9 != 3) {
            return 0.0f;
        }
        int i13 = i4;
        while (i13 < i6) {
            int i14 = ((buffer2.get(i13) & s4) * i8) + i7;
            int i15 = i7;
            this.tmpV.set(buffer.get(i14), buffer.get(i14 + 1), buffer.get(i14 + 2));
            if (matrix4 != null) {
                this.tmpV.mul(matrix4);
            }
            float len23 = this.tmpV.sub(f4, f5, f6).len2();
            if (len23 > f7) {
                f7 = len23;
            }
            i13++;
            i7 = i15;
            s4 = 65535;
        }
        return f7;
    }

    public Mesh copy(boolean z4) {
        return copy(z4, false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.badlogic.gdx.graphics.Mesh copy(boolean r19, boolean r20, int[] r21) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.Mesh.copy(boolean, boolean, int[]):com.badlogic.gdx.graphics.Mesh");
    }

    public Mesh disableInstancedRendering() {
        if (this.isInstanced) {
            this.isInstanced = false;
            this.instances.dispose();
            this.instances = null;
        }
        return this;
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        Map<Application, Array<Mesh>> map = meshes;
        if (map.get(Gdx.app) != null) {
            map.get(Gdx.app).removeValue(this, true);
        }
        this.vertices.dispose();
        InstanceData instanceData = this.instances;
        if (instanceData != null) {
            instanceData.dispose();
        }
        this.indices.dispose();
    }

    public Mesh enableInstancedRendering(boolean z4, int i4, VertexAttribute... vertexAttributeArr) {
        if (this.isInstanced) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ׄ"));
        }
        this.isInstanced = true;
        this.instances = new InstanceBufferObject(z4, i4, vertexAttributeArr);
        return this;
    }

    public BoundingBox extendBoundingBox(BoundingBox boundingBox, int i4, int i5) {
        return extendBoundingBox(boundingBox, i4, i5, null);
    }

    public BoundingBox extendBoundingBox(BoundingBox boundingBox, int i4, int i5, Matrix4 matrix4) {
        int i6;
        int numIndices = getNumIndices();
        int numVertices = getNumVertices();
        if (numIndices != 0) {
            numVertices = numIndices;
        }
        if (i4 < 0 || i5 < 1 || (i6 = i4 + i5) > numVertices) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ׅ") + i4 + com.google.android.play.core.common.Application.s("׆") + i5 + com.google.android.play.core.common.Application.s("ׇ") + numVertices + com.google.android.play.core.common.Application.s("\u05c8"));
        }
        FloatBuffer buffer = this.vertices.getBuffer(false);
        ShortBuffer buffer2 = this.indices.getBuffer(false);
        VertexAttribute vertexAttribute = getVertexAttribute(1);
        int i7 = vertexAttribute.offset / 4;
        int i8 = this.vertices.getAttributes().vertexSize / 4;
        int i9 = vertexAttribute.numComponents;
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 == 3) {
                    if (numIndices > 0) {
                        while (i4 < i6) {
                            int i10 = ((buffer2.get(i4) & 65535) * i8) + i7;
                            this.tmpV.set(buffer.get(i10), buffer.get(i10 + 1), buffer.get(i10 + 2));
                            if (matrix4 != null) {
                                this.tmpV.mul(matrix4);
                            }
                            boundingBox.ext(this.tmpV);
                            i4++;
                        }
                    } else {
                        while (i4 < i6) {
                            int i11 = (i4 * i8) + i7;
                            this.tmpV.set(buffer.get(i11), buffer.get(i11 + 1), buffer.get(i11 + 2));
                            if (matrix4 != null) {
                                this.tmpV.mul(matrix4);
                            }
                            boundingBox.ext(this.tmpV);
                            i4++;
                        }
                    }
                }
            } else if (numIndices > 0) {
                while (i4 < i6) {
                    int i12 = ((buffer2.get(i4) & 65535) * i8) + i7;
                    this.tmpV.set(buffer.get(i12), buffer.get(i12 + 1), 0.0f);
                    if (matrix4 != null) {
                        this.tmpV.mul(matrix4);
                    }
                    boundingBox.ext(this.tmpV);
                    i4++;
                }
            } else {
                while (i4 < i6) {
                    int i13 = (i4 * i8) + i7;
                    this.tmpV.set(buffer.get(i13), buffer.get(i13 + 1), 0.0f);
                    if (matrix4 != null) {
                        this.tmpV.mul(matrix4);
                    }
                    boundingBox.ext(this.tmpV);
                    i4++;
                }
            }
        } else if (numIndices > 0) {
            while (i4 < i6) {
                this.tmpV.set(buffer.get(((buffer2.get(i4) & 65535) * i8) + i7), 0.0f, 0.0f);
                if (matrix4 != null) {
                    this.tmpV.mul(matrix4);
                }
                boundingBox.ext(this.tmpV);
                i4++;
            }
        } else {
            while (i4 < i6) {
                this.tmpV.set(buffer.get((i4 * i8) + i7), 0.0f, 0.0f);
                if (matrix4 != null) {
                    this.tmpV.mul(matrix4);
                }
                boundingBox.ext(this.tmpV);
                i4++;
            }
        }
        return boundingBox;
    }

    public IndexData getIndexData() {
        return this.indices;
    }

    public void getIndices(int i4, int i5, short[] sArr, int i6) {
        int numIndices = getNumIndices();
        if (i5 < 0) {
            i5 = numIndices - i4;
        }
        if (i4 < 0 || i4 >= numIndices || i4 + i5 > numIndices) {
            throw new IllegalArgumentException(com.google.android.play.core.common.Application.s("\u05cb") + i4 + com.google.android.play.core.common.Application.s("\u05cc") + i5 + com.google.android.play.core.common.Application.s("\u05cd") + numIndices);
        }
        if (sArr.length - i6 >= i5) {
            ShortBuffer indicesBuffer = getIndicesBuffer(false);
            int position = indicesBuffer.position();
            indicesBuffer.position(i4);
            indicesBuffer.get(sArr, i6, i5);
            indicesBuffer.position(position);
            return;
        }
        throw new IllegalArgumentException(com.google.android.play.core.common.Application.s("\u05c9") + sArr.length + com.google.android.play.core.common.Application.s("\u05ca") + i5);
    }

    public void getIndices(int i4, short[] sArr, int i5) {
        getIndices(i4, -1, sArr, i5);
    }

    public void getIndices(short[] sArr) {
        getIndices(sArr, 0);
    }

    public void getIndices(short[] sArr, int i4) {
        getIndices(0, sArr, i4);
    }

    @Deprecated
    public ShortBuffer getIndicesBuffer() {
        return this.indices.getBuffer(true);
    }

    public ShortBuffer getIndicesBuffer(boolean z4) {
        return this.indices.getBuffer(z4);
    }

    public VertexAttributes getInstancedAttributes() {
        InstanceData instanceData = this.instances;
        if (instanceData != null) {
            return instanceData.getAttributes();
        }
        return null;
    }

    public int getMaxIndices() {
        return this.indices.getNumMaxIndices();
    }

    public int getMaxVertices() {
        return this.vertices.getNumMaxVertices();
    }

    public int getNumIndices() {
        return this.indices.getNumIndices();
    }

    public int getNumVertices() {
        return this.vertices.getNumVertices();
    }

    public VertexAttribute getVertexAttribute(int i4) {
        VertexAttributes attributes = this.vertices.getAttributes();
        int size = attributes.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (attributes.get(i5).usage == i4) {
                return attributes.get(i5);
            }
        }
        return null;
    }

    public VertexAttributes getVertexAttributes() {
        return this.vertices.getAttributes();
    }

    public int getVertexSize() {
        return this.vertices.getAttributes().vertexSize;
    }

    public float[] getVertices(int i4, int i5, float[] fArr) {
        return getVertices(i4, i5, fArr, 0);
    }

    public float[] getVertices(int i4, int i5, float[] fArr, int i6) {
        int numVertices = (getNumVertices() * getVertexSize()) / 4;
        if (i5 == -1 && (i5 = numVertices - i4) > fArr.length - i6) {
            i5 = fArr.length - i6;
        }
        if (i4 < 0 || i5 <= 0 || i4 + i5 > numVertices || i6 < 0 || i6 >= fArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (fArr.length - i6 >= i5) {
            FloatBuffer verticesBuffer = getVerticesBuffer(false);
            int position = verticesBuffer.position();
            verticesBuffer.position(i4);
            verticesBuffer.get(fArr, i6, i5);
            verticesBuffer.position(position);
            return fArr;
        }
        throw new IllegalArgumentException(com.google.android.play.core.common.Application.s("\u05ce") + fArr.length + com.google.android.play.core.common.Application.s("\u05cf") + i5);
    }

    public float[] getVertices(int i4, float[] fArr) {
        return getVertices(i4, -1, fArr);
    }

    public float[] getVertices(float[] fArr) {
        return getVertices(0, -1, fArr);
    }

    @Deprecated
    public FloatBuffer getVerticesBuffer() {
        return this.vertices.getBuffer(true);
    }

    public FloatBuffer getVerticesBuffer(boolean z4) {
        return this.vertices.getBuffer(z4);
    }

    public boolean isInstanced() {
        return this.isInstanced;
    }

    public void render(ShaderProgram shaderProgram, int i4) {
        render(shaderProgram, i4, 0, this.indices.getNumMaxIndices() > 0 ? getNumIndices() : getNumVertices(), this.autoBind);
    }

    public void render(ShaderProgram shaderProgram, int i4, int i5, int i6) {
        render(shaderProgram, i4, i5, i6, this.autoBind);
    }

    public void render(ShaderProgram shaderProgram, int i4, int i5, int i6, boolean z4) {
        if (i6 == 0) {
            return;
        }
        if (z4) {
            bind(shaderProgram);
        }
        if (!this.isVertexArray) {
            int numInstances = this.isInstanced ? this.instances.getNumInstances() : 0;
            if (this.indices.getNumIndices() > 0) {
                if (i6 + i5 > this.indices.getNumMaxIndices()) {
                    throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("א") + i6 + com.google.android.play.core.common.Application.s("ב") + i5 + com.google.android.play.core.common.Application.s("\u05cd") + this.indices.getNumMaxIndices() + com.google.android.play.core.common.Application.s("ג"));
                }
                if (!this.isInstanced || numInstances <= 0) {
                    Gdx.gl20.glDrawElements(i4, i6, GL20.GL_UNSIGNED_SHORT, i5 * 2);
                } else {
                    Gdx.gl30.glDrawElementsInstanced(i4, i6, GL20.GL_UNSIGNED_SHORT, i5 * 2, numInstances);
                }
            } else if (!this.isInstanced || numInstances <= 0) {
                Gdx.gl20.glDrawArrays(i4, i5, i6);
            } else {
                Gdx.gl30.glDrawArraysInstanced(i4, i5, i6, numInstances);
            }
        } else if (this.indices.getNumIndices() > 0) {
            ShortBuffer buffer = this.indices.getBuffer(false);
            int position = buffer.position();
            buffer.limit();
            buffer.position(i5);
            Gdx.gl20.glDrawElements(i4, i6, GL20.GL_UNSIGNED_SHORT, buffer);
            buffer.position(position);
        } else {
            Gdx.gl20.glDrawArrays(i4, i5, i6);
        }
        if (z4) {
            unbind(shaderProgram);
        }
    }

    public void scale(float f4, float f5, float f6) {
        VertexAttribute vertexAttribute = getVertexAttribute(1);
        int i4 = vertexAttribute.offset / 4;
        int i5 = vertexAttribute.numComponents;
        int numVertices = getNumVertices();
        int vertexSize = getVertexSize() / 4;
        float[] fArr = new float[numVertices * vertexSize];
        getVertices(fArr);
        int i6 = 0;
        if (i5 == 1) {
            while (i6 < numVertices) {
                fArr[i4] = fArr[i4] * f4;
                i4 += vertexSize;
                i6++;
            }
        } else if (i5 == 2) {
            while (i6 < numVertices) {
                fArr[i4] = fArr[i4] * f4;
                int i7 = i4 + 1;
                fArr[i7] = fArr[i7] * f5;
                i4 += vertexSize;
                i6++;
            }
        } else if (i5 == 3) {
            while (i6 < numVertices) {
                fArr[i4] = fArr[i4] * f4;
                int i8 = i4 + 1;
                fArr[i8] = fArr[i8] * f5;
                int i9 = i4 + 2;
                fArr[i9] = fArr[i9] * f6;
                i4 += vertexSize;
                i6++;
            }
        }
        setVertices(fArr);
    }

    public void setAutoBind(boolean z4) {
        this.autoBind = z4;
    }

    public Mesh setIndices(short[] sArr) {
        this.indices.setIndices(sArr, 0, sArr.length);
        return this;
    }

    public Mesh setIndices(short[] sArr, int i4, int i5) {
        this.indices.setIndices(sArr, i4, i5);
        return this;
    }

    public Mesh setInstanceData(FloatBuffer floatBuffer) {
        InstanceData instanceData = this.instances;
        if (instanceData == null) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ד"));
        }
        instanceData.setInstanceData(floatBuffer, floatBuffer.limit());
        return this;
    }

    public Mesh setInstanceData(FloatBuffer floatBuffer, int i4) {
        InstanceData instanceData = this.instances;
        if (instanceData == null) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ד"));
        }
        instanceData.setInstanceData(floatBuffer, i4);
        return this;
    }

    public Mesh setInstanceData(float[] fArr) {
        InstanceData instanceData = this.instances;
        if (instanceData == null) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ד"));
        }
        instanceData.setInstanceData(fArr, 0, fArr.length);
        return this;
    }

    public Mesh setInstanceData(float[] fArr, int i4, int i5) {
        InstanceData instanceData = this.instances;
        if (instanceData == null) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ד"));
        }
        instanceData.setInstanceData(fArr, i4, i5);
        return this;
    }

    public Mesh setVertices(float[] fArr) {
        this.vertices.setVertices(fArr, 0, fArr.length);
        return this;
    }

    public Mesh setVertices(float[] fArr, int i4, int i5) {
        this.vertices.setVertices(fArr, i4, i5);
        return this;
    }

    public void transform(Matrix4 matrix4) {
        transform(matrix4, 0, getNumVertices());
    }

    public void transform(Matrix4 matrix4, int i4, int i5) {
        VertexAttribute vertexAttribute = getVertexAttribute(1);
        int i6 = vertexAttribute.offset / 4;
        int vertexSize = getVertexSize() / 4;
        int i7 = vertexAttribute.numComponents;
        getNumVertices();
        int i8 = i5 * vertexSize;
        float[] fArr = new float[i8];
        int i9 = i4 * vertexSize;
        getVertices(i9, i8, fArr);
        transform(matrix4, fArr, vertexSize, i6, i7, 0, i5);
        updateVertices(i9, fArr);
    }

    public void transformUV(Matrix3 matrix3) {
        transformUV(matrix3, 0, getNumVertices());
    }

    protected void transformUV(Matrix3 matrix3, int i4, int i5) {
        int i6 = getVertexAttribute(16).offset / 4;
        int vertexSize = getVertexSize() / 4;
        int numVertices = getNumVertices() * vertexSize;
        float[] fArr = new float[numVertices];
        getVertices(0, numVertices, fArr);
        transformUV(matrix3, fArr, vertexSize, i6, i4, i5);
        setVertices(fArr, 0, numVertices);
    }

    public void unbind(ShaderProgram shaderProgram) {
        unbind(shaderProgram, null, null);
    }

    public void unbind(ShaderProgram shaderProgram, int[] iArr, int[] iArr2) {
        this.vertices.unbind(shaderProgram, iArr);
        InstanceData instanceData = this.instances;
        if (instanceData != null && instanceData.getNumInstances() > 0) {
            this.instances.unbind(shaderProgram, iArr2);
        }
        if (this.indices.getNumIndices() > 0) {
            this.indices.unbind();
        }
    }

    public Mesh updateInstanceData(int i4, FloatBuffer floatBuffer) {
        return updateInstanceData(i4, floatBuffer, 0, floatBuffer.limit());
    }

    public Mesh updateInstanceData(int i4, FloatBuffer floatBuffer, int i5, int i6) {
        this.instances.updateInstanceData(i4, floatBuffer, i5, i6);
        return this;
    }

    public Mesh updateInstanceData(int i4, float[] fArr) {
        return updateInstanceData(i4, fArr, 0, fArr.length);
    }

    public Mesh updateInstanceData(int i4, float[] fArr, int i5, int i6) {
        this.instances.updateInstanceData(i4, fArr, i5, i6);
        return this;
    }

    public Mesh updateVertices(int i4, float[] fArr) {
        return updateVertices(i4, fArr, 0, fArr.length);
    }

    public Mesh updateVertices(int i4, float[] fArr, int i5, int i6) {
        this.vertices.updateVertices(i4, fArr, i5, i6);
        return this;
    }
}
