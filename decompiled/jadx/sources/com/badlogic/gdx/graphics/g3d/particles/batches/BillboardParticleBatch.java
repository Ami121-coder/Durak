package com.badlogic.gdx.graphics.g3d.particles.batches;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.VertexAttribute;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Renderable;
import com.badlogic.gdx.graphics.g3d.Shader;
import com.badlogic.gdx.graphics.g3d.attributes.BlendingAttribute;
import com.badlogic.gdx.graphics.g3d.attributes.DepthTestAttribute;
import com.badlogic.gdx.graphics.g3d.attributes.TextureAttribute;
import com.badlogic.gdx.graphics.g3d.model.MeshPart;
import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
import com.badlogic.gdx.graphics.g3d.particles.ParticleShader;
import com.badlogic.gdx.graphics.g3d.particles.ResourceData;
import com.badlogic.gdx.graphics.g3d.particles.renderers.BillboardControllerRenderData;
import com.badlogic.gdx.graphics.g3d.shaders.DefaultShader;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class BillboardParticleBatch extends BufferedParticleBatch<BillboardControllerRenderData> {
    private static final VertexAttributes CPU_ATTRIBUTES;
    private static final int CPU_COLOR_OFFSET;
    private static final int CPU_POSITION_OFFSET;
    private static final int CPU_UV_OFFSET;
    private static final int CPU_VERTEX_SIZE;
    private static final VertexAttributes GPU_ATTRIBUTES;
    private static final int GPU_COLOR_OFFSET;
    private static final int GPU_POSITION_OFFSET;
    private static final int GPU_SIZE_ROTATION_OFFSET;
    private static final int GPU_UV_OFFSET;
    private static final int GPU_VERTEX_SIZE;
    private static final int MAX_PARTICLES_PER_MESH = 8191;
    private static final int MAX_VERTICES_PER_MESH = 32764;
    protected static final int directionUsage = 1024;
    protected static final int sizeAndRotationUsage = 512;
    protected BlendingAttribute blendingAttribute;
    private VertexAttributes currentAttributes;
    private int currentVertexSize;
    protected DepthTestAttribute depthTestAttribute;
    private short[] indices;
    protected ParticleShader.AlignMode mode;
    private RenderablePool renderablePool;
    private Array<Renderable> renderables;
    Shader shader;
    protected Texture texture;
    protected boolean useGPU;
    private float[] vertices;
    protected static final Vector3 TMP_V1 = new Vector3();
    protected static final Vector3 TMP_V2 = new Vector3();
    protected static final Vector3 TMP_V3 = new Vector3();
    protected static final Vector3 TMP_V4 = new Vector3();
    protected static final Vector3 TMP_V5 = new Vector3();
    protected static final Vector3 TMP_V6 = new Vector3();
    protected static final Matrix3 TMP_M3 = new Matrix3();

    /* loaded from: classes.dex */
    public static class Config {
        ParticleShader.AlignMode mode;
        boolean useGPU;

        public Config() {
        }

        public Config(boolean z4, ParticleShader.AlignMode alignMode) {
            this.useGPU = z4;
            this.mode = alignMode;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class RenderablePool extends Pool<Renderable> {
        public RenderablePool() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.badlogic.gdx.utils.Pool
        public Renderable newObject() {
            return BillboardParticleBatch.this.allocRenderable();
        }
    }

    static {
        String s4 = Application.s("\u082f");
        VertexAttribute vertexAttribute = new VertexAttribute(1, 3, s4);
        String s5 = Application.s("࠰");
        VertexAttribute vertexAttribute2 = new VertexAttribute(16, 2, s5);
        String s6 = Application.s("࠱");
        VertexAttributes vertexAttributes = new VertexAttributes(vertexAttribute, vertexAttribute2, new VertexAttribute(2, 4, s6), new VertexAttribute(512, 4, Application.s("࠲")));
        GPU_ATTRIBUTES = vertexAttributes;
        VertexAttributes vertexAttributes2 = new VertexAttributes(new VertexAttribute(1, 3, s4), new VertexAttribute(16, 2, s5), new VertexAttribute(2, 4, s6));
        CPU_ATTRIBUTES = vertexAttributes2;
        GPU_POSITION_OFFSET = (short) (vertexAttributes.findByUsage(1).offset / 4);
        GPU_UV_OFFSET = (short) (vertexAttributes.findByUsage(16).offset / 4);
        GPU_SIZE_ROTATION_OFFSET = (short) (vertexAttributes.findByUsage(512).offset / 4);
        GPU_COLOR_OFFSET = (short) (vertexAttributes.findByUsage(2).offset / 4);
        GPU_VERTEX_SIZE = vertexAttributes.vertexSize / 4;
        CPU_POSITION_OFFSET = (short) (vertexAttributes2.findByUsage(1).offset / 4);
        CPU_UV_OFFSET = (short) (vertexAttributes2.findByUsage(16).offset / 4);
        CPU_COLOR_OFFSET = (short) (vertexAttributes2.findByUsage(2).offset / 4);
        CPU_VERTEX_SIZE = vertexAttributes2.vertexSize / 4;
    }

    public BillboardParticleBatch() {
        this(ParticleShader.AlignMode.Screen, false, 100);
    }

    public BillboardParticleBatch(int i4) {
        this(ParticleShader.AlignMode.Screen, false, i4);
    }

    public BillboardParticleBatch(ParticleShader.AlignMode alignMode, boolean z4, int i4) {
        this(alignMode, z4, i4, null, null);
    }

    public BillboardParticleBatch(ParticleShader.AlignMode alignMode, boolean z4, int i4, BlendingAttribute blendingAttribute, DepthTestAttribute depthTestAttribute) {
        super(BillboardControllerRenderData.class);
        this.currentVertexSize = 0;
        this.useGPU = false;
        this.mode = ParticleShader.AlignMode.Screen;
        this.renderables = new Array<>();
        this.renderablePool = new RenderablePool();
        this.blendingAttribute = blendingAttribute;
        this.depthTestAttribute = depthTestAttribute;
        if (blendingAttribute == null) {
            this.blendingAttribute = new BlendingAttribute(1, GL20.GL_ONE_MINUS_SRC_ALPHA, 1.0f);
        }
        if (this.depthTestAttribute == null) {
            this.depthTestAttribute = new DepthTestAttribute(GL20.GL_LEQUAL, false);
        }
        allocIndices();
        initRenderData();
        ensureCapacity(i4);
        setUseGpu(z4);
        setAlignMode(alignMode);
    }

    private void allocIndices() {
        this.indices = new short[49146];
        int i4 = 0;
        int i5 = 0;
        while (i4 < 49146) {
            short[] sArr = this.indices;
            short s4 = (short) i5;
            sArr[i4] = s4;
            sArr[i4 + 1] = (short) (i5 + 1);
            short s5 = (short) (i5 + 2);
            sArr[i4 + 2] = s5;
            sArr[i4 + 3] = s5;
            sArr[i4 + 4] = (short) (i5 + 3);
            sArr[i4 + 5] = s4;
            i4 += 6;
            i5 += 4;
        }
    }

    private void allocRenderables(int i4) {
        int ceil = MathUtils.ceil(i4 / MAX_PARTICLES_PER_MESH);
        int free = this.renderablePool.getFree();
        if (free < ceil) {
            int i5 = ceil - free;
            for (int i6 = 0; i6 < i5; i6++) {
                RenderablePool renderablePool = this.renderablePool;
                renderablePool.free(renderablePool.newObject());
            }
        }
    }

    private void allocShader() {
        Renderable allocRenderable = allocRenderable();
        Shader shader = getShader(allocRenderable);
        allocRenderable.shader = shader;
        this.shader = shader;
        this.renderablePool.free(allocRenderable);
    }

    private void clearRenderablesPool() {
        this.renderablePool.freeAll(this.renderables);
        int free = this.renderablePool.getFree();
        for (int i4 = 0; i4 < free; i4++) {
            this.renderablePool.obtain().meshPart.mesh.dispose();
        }
        this.renderables.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void fillVerticesGPU(int[] iArr) {
        Array.ArrayIterator it = this.renderData.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            BillboardControllerRenderData billboardControllerRenderData = (BillboardControllerRenderData) it.next();
            ParallelArray.FloatChannel floatChannel = billboardControllerRenderData.scaleChannel;
            ParallelArray.FloatChannel floatChannel2 = billboardControllerRenderData.regionChannel;
            ParallelArray.FloatChannel floatChannel3 = billboardControllerRenderData.positionChannel;
            ParallelArray.FloatChannel floatChannel4 = billboardControllerRenderData.colorChannel;
            ParallelArray.FloatChannel floatChannel5 = billboardControllerRenderData.rotationChannel;
            int i5 = billboardControllerRenderData.controller.particles.size;
            int i6 = 0;
            while (i6 < i5) {
                int i7 = iArr[i4] * this.currentVertexSize * 4;
                float f4 = floatChannel.data[floatChannel.strideSize * i6];
                int i8 = floatChannel2.strideSize * i6;
                int i9 = floatChannel3.strideSize * i6;
                int i10 = floatChannel4.strideSize * i6;
                int i11 = floatChannel5.strideSize * i6;
                Array.ArrayIterator arrayIterator = it;
                float[] fArr = floatChannel3.data;
                float f5 = fArr[i9];
                float f6 = fArr[i9 + 1];
                float f7 = fArr[i9 + 2];
                float[] fArr2 = floatChannel2.data;
                float f8 = fArr2[i8];
                float f9 = fArr2[i8 + 1];
                float f10 = fArr2[i8 + 2];
                float f11 = fArr2[i8 + 3];
                int i12 = i5;
                float f12 = fArr2[i8 + 4] * f4;
                float f13 = fArr2[i8 + 5] * f4;
                float[] fArr3 = floatChannel4.data;
                float f14 = fArr3[i10];
                float f15 = fArr3[i10 + 1];
                float f16 = fArr3[i10 + 2];
                float f17 = fArr3[i10 + 3];
                float[] fArr4 = floatChannel5.data;
                float f18 = fArr4[i11];
                float f19 = fArr4[i11 + 1];
                float f20 = -f12;
                float f21 = -f13;
                putVertex(this.vertices, i7, f5, f6, f7, f8, f11, f20, f21, f18, f19, f14, f15, f16, f17);
                int i13 = i7 + this.currentVertexSize;
                putVertex(this.vertices, i13, f5, f6, f7, f10, f11, f12, f21, f18, f19, f14, f15, f16, f17);
                int i14 = i13 + this.currentVertexSize;
                putVertex(this.vertices, i14, f5, f6, f7, f10, f9, f12, f13, f18, f19, f14, f15, f16, f17);
                putVertex(this.vertices, i14 + this.currentVertexSize, f5, f6, f7, f8, f9, f20, f13, f18, f19, f14, f15, f16, f17);
                i6++;
                i4++;
                it = arrayIterator;
                i5 = i12;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void fillVerticesToScreenCPU(int[] iArr) {
        Vector3 vector3;
        Vector3 vector32;
        Vector3 vector33;
        Vector3 scl = TMP_V3.set(this.camera.direction).scl(-1.0f);
        Vector3 nor = TMP_V4.set(this.camera.up).crs(scl).nor();
        Vector3 vector34 = this.camera.up;
        Array.ArrayIterator it = this.renderData.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            BillboardControllerRenderData billboardControllerRenderData = (BillboardControllerRenderData) it.next();
            ParallelArray.FloatChannel floatChannel = billboardControllerRenderData.scaleChannel;
            ParallelArray.FloatChannel floatChannel2 = billboardControllerRenderData.regionChannel;
            ParallelArray.FloatChannel floatChannel3 = billboardControllerRenderData.positionChannel;
            ParallelArray.FloatChannel floatChannel4 = billboardControllerRenderData.colorChannel;
            ParallelArray.FloatChannel floatChannel5 = billboardControllerRenderData.rotationChannel;
            int i5 = billboardControllerRenderData.controller.particles.size;
            int i6 = 0;
            while (i6 < i5) {
                int i7 = iArr[i4] * this.currentVertexSize * 4;
                float f4 = floatChannel.data[floatChannel.strideSize * i6];
                int i8 = floatChannel2.strideSize * i6;
                Array.ArrayIterator arrayIterator = it;
                int i9 = floatChannel3.strideSize * i6;
                int i10 = i5;
                int i11 = floatChannel4.strideSize * i6;
                ParallelArray.FloatChannel floatChannel6 = floatChannel;
                int i12 = floatChannel5.strideSize * i6;
                int i13 = i4;
                float[] fArr = floatChannel3.data;
                ParallelArray.FloatChannel floatChannel7 = floatChannel3;
                float f5 = fArr[i9];
                int i14 = i6;
                float f6 = fArr[i9 + 1];
                float f7 = fArr[i9 + 2];
                float[] fArr2 = floatChannel2.data;
                float f8 = fArr2[i8];
                float f9 = fArr2[i8 + 1];
                float f10 = fArr2[i8 + 2];
                float f11 = fArr2[i8 + 3];
                ParallelArray.FloatChannel floatChannel8 = floatChannel2;
                float f12 = fArr2[i8 + 4] * f4;
                float f13 = fArr2[i8 + 5] * f4;
                float[] fArr3 = floatChannel4.data;
                float f14 = fArr3[i11];
                float f15 = fArr3[i11 + 1];
                float f16 = fArr3[i11 + 2];
                float f17 = fArr3[i11 + 3];
                float[] fArr4 = floatChannel5.data;
                float f18 = fArr4[i12];
                float f19 = fArr4[i12 + 1];
                Vector3 vector35 = TMP_V1;
                ParallelArray.FloatChannel floatChannel9 = floatChannel4;
                vector35.set(nor).scl(f12);
                Vector3 vector36 = TMP_V2;
                vector36.set(vector34).scl(f13);
                if (f18 != 1.0f) {
                    Matrix3 matrix3 = TMP_M3;
                    matrix3.setToRotation(scl, f18, f19);
                    float[] fArr5 = this.vertices;
                    Vector3 vector37 = TMP_V6;
                    vector3 = scl;
                    vector32 = nor;
                    vector33 = vector34;
                    putVertex(fArr5, i7, vector37.set((-vector35.f8840x) - vector36.f8840x, (-vector35.f8841y) - vector36.f8841y, (-vector35.f8842z) - vector36.f8842z).mul(matrix3).add(f5, f6, f7), f8, f11, f14, f15, f16, f17);
                    int i15 = i7 + this.currentVertexSize;
                    putVertex(this.vertices, i15, vector37.set(vector35.f8840x - vector36.f8840x, vector35.f8841y - vector36.f8841y, vector35.f8842z - vector36.f8842z).mul(matrix3).add(f5, f6, f7), f10, f11, f14, f15, f16, f17);
                    int i16 = i15 + this.currentVertexSize;
                    putVertex(this.vertices, i16, vector37.set(vector35.f8840x + vector36.f8840x, vector35.f8841y + vector36.f8841y, vector35.f8842z + vector36.f8842z).mul(matrix3).add(f5, f6, f7), f10, f9, f14, f15, f16, f17);
                    putVertex(this.vertices, i16 + this.currentVertexSize, vector37.set((-vector35.f8840x) + vector36.f8840x, (-vector35.f8841y) + vector36.f8841y, (-vector35.f8842z) + vector36.f8842z).mul(matrix3).add(f5, f6, f7), f8, f9, f14, f15, f16, f17);
                } else {
                    vector3 = scl;
                    vector32 = nor;
                    vector33 = vector34;
                    float[] fArr6 = this.vertices;
                    Vector3 vector38 = TMP_V6;
                    putVertex(fArr6, i7, vector38.set(((-vector35.f8840x) - vector36.f8840x) + f5, ((-vector35.f8841y) - vector36.f8841y) + f6, ((-vector35.f8842z) - vector36.f8842z) + f7), f8, f11, f14, f15, f16, f17);
                    int i17 = i7 + this.currentVertexSize;
                    putVertex(this.vertices, i17, vector38.set((vector35.f8840x - vector36.f8840x) + f5, (vector35.f8841y - vector36.f8841y) + f6, (vector35.f8842z - vector36.f8842z) + f7), f10, f11, f14, f15, f16, f17);
                    int i18 = i17 + this.currentVertexSize;
                    putVertex(this.vertices, i18, vector38.set(vector35.f8840x + vector36.f8840x + f5, vector35.f8841y + vector36.f8841y + f6, vector35.f8842z + vector36.f8842z + f7), f10, f9, f14, f15, f16, f17);
                    putVertex(this.vertices, i18 + this.currentVertexSize, vector38.set((-vector35.f8840x) + vector36.f8840x + f5, (-vector35.f8841y) + vector36.f8841y + f6, (-vector35.f8842z) + vector36.f8842z + f7), f8, f9, f14, f15, f16, f17);
                }
                i6 = i14 + 1;
                i4 = i13 + 1;
                it = arrayIterator;
                i5 = i10;
                floatChannel = floatChannel6;
                floatChannel3 = floatChannel7;
                floatChannel2 = floatChannel8;
                floatChannel4 = floatChannel9;
                scl = vector3;
                nor = vector32;
                vector34 = vector33;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void fillVerticesToViewPointCPU(int[] iArr) {
        Array.ArrayIterator it = this.renderData.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            BillboardControllerRenderData billboardControllerRenderData = (BillboardControllerRenderData) it.next();
            ParallelArray.FloatChannel floatChannel = billboardControllerRenderData.scaleChannel;
            ParallelArray.FloatChannel floatChannel2 = billboardControllerRenderData.regionChannel;
            ParallelArray.FloatChannel floatChannel3 = billboardControllerRenderData.positionChannel;
            ParallelArray.FloatChannel floatChannel4 = billboardControllerRenderData.colorChannel;
            ParallelArray.FloatChannel floatChannel5 = billboardControllerRenderData.rotationChannel;
            int i5 = billboardControllerRenderData.controller.particles.size;
            int i6 = 0;
            while (i6 < i5) {
                int i7 = iArr[i4] * this.currentVertexSize * 4;
                float f4 = floatChannel.data[floatChannel.strideSize * i6];
                int i8 = floatChannel2.strideSize * i6;
                int i9 = floatChannel3.strideSize * i6;
                int i10 = floatChannel4.strideSize * i6;
                int i11 = floatChannel5.strideSize * i6;
                Array.ArrayIterator arrayIterator = it;
                float[] fArr = floatChannel3.data;
                int i12 = i5;
                float f5 = fArr[i9];
                ParallelArray.FloatChannel floatChannel6 = floatChannel;
                float f6 = fArr[i9 + 1];
                float f7 = fArr[i9 + 2];
                float[] fArr2 = floatChannel2.data;
                float f8 = fArr2[i8];
                float f9 = fArr2[i8 + 1];
                float f10 = fArr2[i8 + 2];
                float f11 = fArr2[i8 + 3];
                ParallelArray.FloatChannel floatChannel7 = floatChannel2;
                float f12 = fArr2[i8 + 4] * f4;
                float f13 = fArr2[i8 + 5] * f4;
                float[] fArr3 = floatChannel4.data;
                float f14 = fArr3[i10];
                float f15 = fArr3[i10 + 1];
                float f16 = fArr3[i10 + 2];
                float f17 = fArr3[i10 + 3];
                float[] fArr4 = floatChannel5.data;
                float f18 = fArr4[i11];
                float f19 = fArr4[i11 + 1];
                Vector3 nor = TMP_V3.set(this.camera.position).sub(f5, f6, f7).nor();
                Vector3 vector3 = TMP_V1;
                ParallelArray.FloatChannel floatChannel8 = floatChannel3;
                Vector3 nor2 = vector3.set(this.camera.up).crs(nor).nor();
                ParallelArray.FloatChannel floatChannel9 = floatChannel4;
                Vector3 vector32 = TMP_V2;
                ParallelArray.FloatChannel floatChannel10 = floatChannel5;
                Vector3 crs = vector32.set(nor).crs(nor2);
                nor2.scl(f12);
                crs.scl(f13);
                if (f18 != 1.0f) {
                    Matrix3 matrix3 = TMP_M3;
                    matrix3.setToRotation(nor, f18, f19);
                    float[] fArr5 = this.vertices;
                    Vector3 vector33 = TMP_V6;
                    putVertex(fArr5, i7, vector33.set((-vector3.f8840x) - vector32.f8840x, (-vector3.f8841y) - vector32.f8841y, (-vector3.f8842z) - vector32.f8842z).mul(matrix3).add(f5, f6, f7), f8, f11, f14, f15, f16, f17);
                    int i13 = i7 + this.currentVertexSize;
                    putVertex(this.vertices, i13, vector33.set(vector3.f8840x - vector32.f8840x, vector3.f8841y - vector32.f8841y, vector3.f8842z - vector32.f8842z).mul(matrix3).add(f5, f6, f7), f10, f11, f14, f15, f16, f17);
                    int i14 = i13 + this.currentVertexSize;
                    putVertex(this.vertices, i14, vector33.set(vector3.f8840x + vector32.f8840x, vector3.f8841y + vector32.f8841y, vector3.f8842z + vector32.f8842z).mul(matrix3).add(f5, f6, f7), f10, f9, f14, f15, f16, f17);
                    putVertex(this.vertices, i14 + this.currentVertexSize, vector33.set((-vector3.f8840x) + vector32.f8840x, (-vector3.f8841y) + vector32.f8841y, (-vector3.f8842z) + vector32.f8842z).mul(matrix3).add(f5, f6, f7), f8, f9, f14, f15, f16, f17);
                } else {
                    float[] fArr6 = this.vertices;
                    Vector3 vector34 = TMP_V6;
                    putVertex(fArr6, i7, vector34.set(((-vector3.f8840x) - vector32.f8840x) + f5, ((-vector3.f8841y) - vector32.f8841y) + f6, ((-vector3.f8842z) - vector32.f8842z) + f7), f8, f11, f14, f15, f16, f17);
                    int i15 = i7 + this.currentVertexSize;
                    putVertex(this.vertices, i15, vector34.set((vector3.f8840x - vector32.f8840x) + f5, (vector3.f8841y - vector32.f8841y) + f6, (vector3.f8842z - vector32.f8842z) + f7), f10, f11, f14, f15, f16, f17);
                    int i16 = i15 + this.currentVertexSize;
                    putVertex(this.vertices, i16, vector34.set(vector3.f8840x + vector32.f8840x + f5, vector3.f8841y + vector32.f8841y + f6, vector3.f8842z + vector32.f8842z + f7), f10, f9, f14, f15, f16, f17);
                    putVertex(this.vertices, i16 + this.currentVertexSize, vector34.set((-vector3.f8840x) + vector32.f8840x + f5, (-vector3.f8841y) + vector32.f8841y + f6, (-vector3.f8842z) + vector32.f8842z + f7), f8, f9, f14, f15, f16, f17);
                }
                i6++;
                i4++;
                it = arrayIterator;
                i5 = i12;
                floatChannel = floatChannel6;
                floatChannel2 = floatChannel7;
                floatChannel3 = floatChannel8;
                floatChannel4 = floatChannel9;
                floatChannel5 = floatChannel10;
            }
        }
    }

    private void initRenderData() {
        setVertexData();
        clearRenderablesPool();
        allocShader();
        resetCapacity();
    }

    private static void putVertex(float[] fArr, int i4, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        int i5 = GPU_POSITION_OFFSET;
        fArr[i4 + i5] = f4;
        fArr[i4 + i5 + 1] = f5;
        fArr[i5 + i4 + 2] = f6;
        int i6 = GPU_UV_OFFSET;
        fArr[i4 + i6] = f7;
        fArr[i6 + i4 + 1] = f8;
        int i7 = GPU_SIZE_ROTATION_OFFSET;
        fArr[i4 + i7] = f9;
        fArr[i4 + i7 + 1] = f10;
        fArr[i4 + i7 + 2] = f11;
        fArr[i7 + i4 + 3] = f12;
        int i8 = GPU_COLOR_OFFSET;
        fArr[i4 + i8] = f13;
        fArr[i4 + i8 + 1] = f14;
        fArr[i4 + i8 + 2] = f15;
        fArr[i8 + i4 + 3] = f16;
    }

    private static void putVertex(float[] fArr, int i4, Vector3 vector3, float f4, float f5, float f6, float f7, float f8, float f9) {
        int i5 = CPU_POSITION_OFFSET;
        fArr[i4 + i5] = vector3.f8840x;
        fArr[i4 + i5 + 1] = vector3.f8841y;
        fArr[i5 + i4 + 2] = vector3.f8842z;
        int i6 = CPU_UV_OFFSET;
        fArr[i4 + i6] = f4;
        fArr[i6 + i4 + 1] = f5;
        int i7 = CPU_COLOR_OFFSET;
        fArr[i4 + i7] = f6;
        fArr[i4 + i7 + 1] = f7;
        fArr[i4 + i7 + 2] = f8;
        fArr[i4 + i7 + 3] = f9;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.batches.BufferedParticleBatch
    public void allocParticlesData(int i4) {
        this.vertices = new float[this.currentVertexSize * 4 * i4];
        allocRenderables(i4);
    }

    protected Renderable allocRenderable() {
        Renderable renderable = new Renderable();
        MeshPart meshPart = renderable.meshPart;
        meshPart.primitiveType = 4;
        meshPart.offset = 0;
        renderable.material = new Material(this.blendingAttribute, this.depthTestAttribute, TextureAttribute.createDiffuse(this.texture));
        renderable.meshPart.mesh = new Mesh(false, MAX_VERTICES_PER_MESH, 49146, this.currentAttributes);
        renderable.meshPart.mesh.setIndices(this.indices);
        renderable.shader = this.shader;
        return renderable;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.batches.BufferedParticleBatch, com.badlogic.gdx.graphics.g3d.particles.batches.ParticleBatch
    public void begin() {
        super.begin();
        this.renderablePool.freeAll(this.renderables);
        this.renderables.clear();
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.batches.BufferedParticleBatch
    protected void flush(int[] iArr) {
        if (this.useGPU) {
            fillVerticesGPU(iArr);
        } else {
            ParticleShader.AlignMode alignMode = this.mode;
            if (alignMode == ParticleShader.AlignMode.Screen) {
                fillVerticesToScreenCPU(iArr);
            } else if (alignMode == ParticleShader.AlignMode.ViewPoint) {
                fillVerticesToViewPointCPU(iArr);
            }
        }
        int i4 = this.bufferedParticlesCount * 4;
        int i5 = 0;
        while (i5 < i4) {
            int min = Math.min(i4 - i5, MAX_VERTICES_PER_MESH);
            Renderable obtain = this.renderablePool.obtain();
            MeshPart meshPart = obtain.meshPart;
            meshPart.size = (min / 4) * 6;
            Mesh mesh = meshPart.mesh;
            float[] fArr = this.vertices;
            int i6 = this.currentVertexSize;
            mesh.setVertices(fArr, i6 * i5, i6 * min);
            obtain.meshPart.update();
            this.renderables.add(obtain);
            i5 += min;
        }
    }

    public ParticleShader.AlignMode getAlignMode() {
        return this.mode;
    }

    public BlendingAttribute getBlendingAttribute() {
        return this.blendingAttribute;
    }

    @Override // com.badlogic.gdx.graphics.g3d.RenderableProvider
    public void getRenderables(Array<Renderable> array, Pool<Renderable> pool) {
        Array.ArrayIterator<Renderable> it = this.renderables.iterator();
        while (it.hasNext()) {
            array.add(pool.obtain().set(it.next()));
        }
    }

    protected Shader getShader(Renderable renderable) {
        Shader particleShader = this.useGPU ? new ParticleShader(renderable, new ParticleShader.Config(this.mode)) : new DefaultShader(renderable);
        particleShader.init();
        return particleShader;
    }

    public Texture getTexture() {
        return this.texture;
    }

    public boolean isUseGPU() {
        return this.useGPU;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.batches.ParticleBatch, com.badlogic.gdx.graphics.g3d.particles.ResourceData.Configurable
    public void load(AssetManager assetManager, ResourceData resourceData) {
        ResourceData.SaveData saveData = resourceData.getSaveData(Application.s("࠳"));
        if (saveData != null) {
            setTexture((Texture) assetManager.get(saveData.loadAsset()));
            Config config = (Config) saveData.load(Application.s("࠴"));
            setUseGpu(config.useGPU);
            setAlignMode(config.mode);
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.batches.ParticleBatch, com.badlogic.gdx.graphics.g3d.particles.ResourceData.Configurable
    public void save(AssetManager assetManager, ResourceData resourceData) {
        ResourceData.SaveData createSaveData = resourceData.createSaveData(Application.s("࠳"));
        createSaveData.save(Application.s("࠴"), new Config(this.useGPU, this.mode));
        createSaveData.saveAsset(assetManager.getAssetFileName(this.texture), Texture.class);
    }

    public void setAlignMode(ParticleShader.AlignMode alignMode) {
        if (alignMode != this.mode) {
            this.mode = alignMode;
            if (this.useGPU) {
                initRenderData();
                allocRenderables(this.bufferedParticlesCount);
            }
        }
    }

    public void setTexture(Texture texture) {
        this.renderablePool.freeAll(this.renderables);
        this.renderables.clear();
        int free = this.renderablePool.getFree();
        for (int i4 = 0; i4 < free; i4++) {
            ((TextureAttribute) this.renderablePool.obtain().material.get(TextureAttribute.Diffuse)).textureDescription.texture = texture;
        }
        this.texture = texture;
    }

    public void setUseGpu(boolean z4) {
        if (this.useGPU != z4) {
            this.useGPU = z4;
            initRenderData();
            allocRenderables(this.bufferedParticlesCount);
        }
    }

    public void setVertexData() {
        if (this.useGPU) {
            this.currentAttributes = GPU_ATTRIBUTES;
            this.currentVertexSize = GPU_VERTEX_SIZE;
        } else {
            this.currentAttributes = CPU_ATTRIBUTES;
            this.currentVertexSize = CPU_VERTEX_SIZE;
        }
    }
}
