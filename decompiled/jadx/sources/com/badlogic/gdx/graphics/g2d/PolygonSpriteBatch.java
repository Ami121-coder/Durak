package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.VertexAttribute;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.math.Affine2;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix4;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class PolygonSpriteBatch implements PolygonBatch {
    private int blendDstFunc;
    private int blendDstFuncAlpha;
    private int blendSrcFunc;
    private int blendSrcFuncAlpha;
    private boolean blendingDisabled;
    private final Color color;
    float colorPacked;
    private final Matrix4 combinedMatrix;
    private ShaderProgram customShader;
    private boolean drawing;
    private float invTexHeight;
    private float invTexWidth;
    private Texture lastTexture;
    public int maxTrianglesInBatch;
    private Mesh mesh;
    private boolean ownsShader;
    private final Matrix4 projectionMatrix;
    public int renderCalls;
    private final ShaderProgram shader;
    public int totalRenderCalls;
    private final Matrix4 transformMatrix;
    private int triangleIndex;
    private final short[] triangles;
    private int vertexIndex;
    private final float[] vertices;

    public PolygonSpriteBatch() {
        this(2000, null);
    }

    public PolygonSpriteBatch(int i4) {
        this(i4, i4 * 2, null);
    }

    public PolygonSpriteBatch(int i4, int i5, ShaderProgram shaderProgram) {
        this.invTexWidth = 0.0f;
        this.invTexHeight = 0.0f;
        this.transformMatrix = new Matrix4();
        Matrix4 matrix4 = new Matrix4();
        this.projectionMatrix = matrix4;
        this.combinedMatrix = new Matrix4();
        this.blendSrcFunc = GL20.GL_SRC_ALPHA;
        this.blendDstFunc = GL20.GL_ONE_MINUS_SRC_ALPHA;
        this.blendSrcFuncAlpha = GL20.GL_SRC_ALPHA;
        this.blendDstFuncAlpha = GL20.GL_ONE_MINUS_SRC_ALPHA;
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.colorPacked = Color.WHITE_FLOAT_BITS;
        this.renderCalls = 0;
        this.totalRenderCalls = 0;
        this.maxTrianglesInBatch = 0;
        if (i4 > 32767) {
            throw new IllegalArgumentException(Application.s("ܗ") + i4);
        }
        int i6 = i5 * 3;
        this.mesh = new Mesh(Gdx.gl30 != null ? Mesh.VertexDataType.VertexBufferObjectWithVAO : Mesh.VertexDataType.VertexArray, false, i4, i6, new VertexAttribute(1, 2, Application.s("ܔ")), new VertexAttribute(4, 4, Application.s("ܕ")), new VertexAttribute(16, 2, Application.s("ܖ")));
        this.vertices = new float[i4 * 5];
        this.triangles = new short[i6];
        if (shaderProgram == null) {
            this.shader = SpriteBatch.createDefaultShader();
            this.ownsShader = true;
        } else {
            this.shader = shaderProgram;
        }
        matrix4.setToOrtho2D(0.0f, 0.0f, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    public PolygonSpriteBatch(int i4, ShaderProgram shaderProgram) {
        this(i4, i4 * 2, shaderProgram);
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void begin() {
        if (this.drawing) {
            throw new IllegalStateException(Application.s("ܘ"));
        }
        this.renderCalls = 0;
        Gdx.gl.glDepthMask(false);
        ShaderProgram shaderProgram = this.customShader;
        if (shaderProgram != null) {
            shaderProgram.bind();
        } else {
            this.shader.bind();
        }
        setupMatrices();
        this.drawing = true;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void disableBlending() {
        flush();
        this.blendingDisabled = true;
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        ShaderProgram shaderProgram;
        this.mesh.dispose();
        if (!this.ownsShader || (shaderProgram = this.shader) == null) {
            return;
        }
        shaderProgram.dispose();
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(Texture texture, float f4, float f5) {
        draw(texture, f4, f5, texture.getWidth(), texture.getHeight());
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(Texture texture, float f4, float f5, float f6, float f7) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        float[] fArr = this.vertices;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + 6 > sArr.length || this.vertexIndex + 20 > fArr.length) {
            flush();
        }
        int i4 = this.triangleIndex;
        int i5 = this.vertexIndex;
        int i6 = i5 / 5;
        short s4 = (short) i6;
        sArr[i4] = s4;
        sArr[i4 + 1] = (short) (i6 + 1);
        short s5 = (short) (i6 + 2);
        sArr[i4 + 2] = s5;
        sArr[i4 + 3] = s5;
        sArr[i4 + 4] = (short) (i6 + 3);
        sArr[i4 + 5] = s4;
        this.triangleIndex = i4 + 6;
        float f8 = f6 + f4;
        float f9 = f7 + f5;
        float f10 = this.colorPacked;
        fArr[i5] = f4;
        fArr[i5 + 1] = f5;
        fArr[i5 + 2] = f10;
        fArr[i5 + 3] = 0.0f;
        fArr[i5 + 4] = 1.0f;
        fArr[i5 + 5] = f4;
        fArr[i5 + 6] = f9;
        fArr[i5 + 7] = f10;
        fArr[i5 + 8] = 0.0f;
        fArr[i5 + 9] = 0.0f;
        fArr[i5 + 10] = f8;
        fArr[i5 + 11] = f9;
        fArr[i5 + 12] = f10;
        fArr[i5 + 13] = 1.0f;
        fArr[i5 + 14] = 0.0f;
        fArr[i5 + 15] = f8;
        fArr[i5 + 16] = f5;
        fArr[i5 + 17] = f10;
        fArr[i5 + 18] = 1.0f;
        fArr[i5 + 19] = 1.0f;
        this.vertexIndex = i5 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(Texture texture, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        float[] fArr = this.vertices;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + 6 > sArr.length || this.vertexIndex + 20 > fArr.length) {
            flush();
        }
        int i4 = this.triangleIndex;
        int i5 = this.vertexIndex;
        int i6 = i5 / 5;
        short s4 = (short) i6;
        sArr[i4] = s4;
        sArr[i4 + 1] = (short) (i6 + 1);
        short s5 = (short) (i6 + 2);
        sArr[i4 + 2] = s5;
        sArr[i4 + 3] = s5;
        sArr[i4 + 4] = (short) (i6 + 3);
        sArr[i4 + 5] = s4;
        this.triangleIndex = i4 + 6;
        float f12 = f4 + f6;
        float f13 = f5 + f7;
        float f14 = this.colorPacked;
        fArr[i5] = f4;
        fArr[i5 + 1] = f5;
        fArr[i5 + 2] = f14;
        fArr[i5 + 3] = f8;
        fArr[i5 + 4] = f9;
        fArr[i5 + 5] = f4;
        fArr[i5 + 6] = f13;
        fArr[i5 + 7] = f14;
        fArr[i5 + 8] = f8;
        fArr[i5 + 9] = f11;
        fArr[i5 + 10] = f12;
        fArr[i5 + 11] = f13;
        fArr[i5 + 12] = f14;
        fArr[i5 + 13] = f10;
        fArr[i5 + 14] = f11;
        fArr[i5 + 15] = f12;
        fArr[i5 + 16] = f5;
        fArr[i5 + 17] = f14;
        fArr[i5 + 18] = f10;
        fArr[i5 + 19] = f9;
        this.vertexIndex = i5 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(Texture texture, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, int i4, int i5, int i6, int i7, boolean z4, boolean z5) {
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        float[] fArr = this.vertices;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + 6 > sArr.length || this.vertexIndex + 20 > fArr.length) {
            flush();
        }
        int i8 = this.triangleIndex;
        int i9 = this.vertexIndex / 5;
        short s4 = (short) i9;
        sArr[i8] = s4;
        sArr[i8 + 1] = (short) (i9 + 1);
        short s5 = (short) (i9 + 2);
        sArr[i8 + 2] = s5;
        sArr[i8 + 3] = s5;
        sArr[i8 + 4] = (short) (i9 + 3);
        sArr[i8 + 5] = s4;
        this.triangleIndex = i8 + 6;
        float f20 = f4 + f6;
        float f21 = f5 + f7;
        float f22 = -f6;
        float f23 = -f7;
        float f24 = f8 - f6;
        float f25 = f9 - f7;
        if (f10 != 1.0f || f11 != 1.0f) {
            f22 *= f10;
            f23 *= f11;
            f24 *= f10;
            f25 *= f11;
        }
        if (f12 != 0.0f) {
            float cosDeg = MathUtils.cosDeg(f12);
            float sinDeg = MathUtils.sinDeg(f12);
            float f26 = cosDeg * f22;
            f14 = f26 - (sinDeg * f23);
            float f27 = f22 * sinDeg;
            float f28 = (f23 * cosDeg) + f27;
            float f29 = sinDeg * f25;
            f13 = f26 - f29;
            float f30 = f25 * cosDeg;
            f17 = f27 + f30;
            float f31 = (cosDeg * f24) - f29;
            float f32 = f30 + (sinDeg * f24);
            f16 = f32 - (f17 - f28);
            f19 = (f31 - f13) + f14;
            f24 = f31;
            f15 = f28;
            f18 = f32;
        } else {
            f13 = f22;
            f14 = f13;
            f15 = f23;
            f16 = f15;
            f17 = f25;
            f18 = f17;
            f19 = f24;
        }
        float f33 = f14 + f20;
        float f34 = f15 + f21;
        float f35 = f13 + f20;
        float f36 = f17 + f21;
        float f37 = f24 + f20;
        float f38 = f18 + f21;
        float f39 = f19 + f20;
        float f40 = f16 + f21;
        float f41 = this.invTexWidth;
        float f42 = i4 * f41;
        float f43 = this.invTexHeight;
        float f44 = (i5 + i7) * f43;
        float f45 = (i4 + i6) * f41;
        float f46 = i5 * f43;
        if (z4) {
            f42 = f45;
            f45 = f42;
        }
        if (z5) {
            f44 = f46;
            f46 = f44;
        }
        float f47 = this.colorPacked;
        int i10 = this.vertexIndex;
        fArr[i10] = f33;
        fArr[i10 + 1] = f34;
        fArr[i10 + 2] = f47;
        fArr[i10 + 3] = f42;
        fArr[i10 + 4] = f44;
        fArr[i10 + 5] = f35;
        fArr[i10 + 6] = f36;
        fArr[i10 + 7] = f47;
        fArr[i10 + 8] = f42;
        fArr[i10 + 9] = f46;
        fArr[i10 + 10] = f37;
        fArr[i10 + 11] = f38;
        fArr[i10 + 12] = f47;
        fArr[i10 + 13] = f45;
        fArr[i10 + 14] = f46;
        fArr[i10 + 15] = f39;
        fArr[i10 + 16] = f40;
        fArr[i10 + 17] = f47;
        fArr[i10 + 18] = f45;
        fArr[i10 + 19] = f44;
        this.vertexIndex = i10 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(Texture texture, float f4, float f5, float f6, float f7, int i4, int i5, int i6, int i7, boolean z4, boolean z5) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        float[] fArr = this.vertices;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + 6 > sArr.length || this.vertexIndex + 20 > fArr.length) {
            flush();
        }
        int i8 = this.triangleIndex;
        int i9 = this.vertexIndex;
        int i10 = i9 / 5;
        short s4 = (short) i10;
        sArr[i8] = s4;
        sArr[i8 + 1] = (short) (i10 + 1);
        short s5 = (short) (i10 + 2);
        sArr[i8 + 2] = s5;
        sArr[i8 + 3] = s5;
        sArr[i8 + 4] = (short) (i10 + 3);
        sArr[i8 + 5] = s4;
        this.triangleIndex = i8 + 6;
        float f8 = this.invTexWidth;
        float f9 = i4 * f8;
        float f10 = this.invTexHeight;
        float f11 = (i5 + i7) * f10;
        float f12 = (i4 + i6) * f8;
        float f13 = i5 * f10;
        float f14 = f4 + f6;
        float f15 = f5 + f7;
        if (z4) {
            f9 = f12;
            f12 = f9;
        }
        if (z5) {
            f11 = f13;
            f13 = f11;
        }
        float f16 = this.colorPacked;
        fArr[i9] = f4;
        fArr[i9 + 1] = f5;
        fArr[i9 + 2] = f16;
        fArr[i9 + 3] = f9;
        fArr[i9 + 4] = f11;
        fArr[i9 + 5] = f4;
        fArr[i9 + 6] = f15;
        fArr[i9 + 7] = f16;
        fArr[i9 + 8] = f9;
        fArr[i9 + 9] = f13;
        fArr[i9 + 10] = f14;
        fArr[i9 + 11] = f15;
        fArr[i9 + 12] = f16;
        fArr[i9 + 13] = f12;
        fArr[i9 + 14] = f13;
        fArr[i9 + 15] = f14;
        fArr[i9 + 16] = f5;
        fArr[i9 + 17] = f16;
        fArr[i9 + 18] = f12;
        fArr[i9 + 19] = f11;
        this.vertexIndex = i9 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(Texture texture, float f4, float f5, int i4, int i5, int i6, int i7) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        float[] fArr = this.vertices;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + 6 > sArr.length || this.vertexIndex + 20 > fArr.length) {
            flush();
        }
        int i8 = this.triangleIndex;
        int i9 = this.vertexIndex;
        int i10 = i9 / 5;
        short s4 = (short) i10;
        sArr[i8] = s4;
        sArr[i8 + 1] = (short) (i10 + 1);
        short s5 = (short) (i10 + 2);
        sArr[i8 + 2] = s5;
        sArr[i8 + 3] = s5;
        sArr[i8 + 4] = (short) (i10 + 3);
        sArr[i8 + 5] = s4;
        this.triangleIndex = i8 + 6;
        float f6 = this.invTexWidth;
        float f7 = i4 * f6;
        float f8 = this.invTexHeight;
        float f9 = (i5 + i7) * f8;
        float f10 = (i4 + i6) * f6;
        float f11 = i5 * f8;
        float f12 = i6 + f4;
        float f13 = i7 + f5;
        float f14 = this.colorPacked;
        fArr[i9] = f4;
        fArr[i9 + 1] = f5;
        fArr[i9 + 2] = f14;
        fArr[i9 + 3] = f7;
        fArr[i9 + 4] = f9;
        fArr[i9 + 5] = f4;
        fArr[i9 + 6] = f13;
        fArr[i9 + 7] = f14;
        fArr[i9 + 8] = f7;
        fArr[i9 + 9] = f11;
        fArr[i9 + 10] = f12;
        fArr[i9 + 11] = f13;
        fArr[i9 + 12] = f14;
        fArr[i9 + 13] = f10;
        fArr[i9 + 14] = f11;
        fArr[i9 + 15] = f12;
        fArr[i9 + 16] = f5;
        fArr[i9 + 17] = f14;
        fArr[i9 + 18] = f10;
        fArr[i9 + 19] = f9;
        this.vertexIndex = i9 + 20;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005b A[LOOP:0: B:8:0x0059->B:9:0x005b, LOOP_END] */
    @Override // com.badlogic.gdx.graphics.g2d.Batch
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(com.badlogic.gdx.graphics.Texture r9, float[] r10, int r11, int r12) {
        /*
            r8 = this;
            boolean r0 = r8.drawing
            if (r0 == 0) goto La1
            short[] r0 = r8.triangles
            float[] r1 = r8.vertices
            int r2 = r12 / 20
            int r2 = r2 * 6
            com.badlogic.gdx.graphics.Texture r3 = r8.lastTexture
            if (r9 == r3) goto L2a
            r8.switchTexture(r9)
            int r9 = r1.length
            int r2 = r1.length
            int r2 = r2 % 20
            int r9 = r9 - r2
            int r9 = java.lang.Math.min(r12, r9)
            int r2 = r0.length
            int r2 = r2 / 6
            int r2 = r2 * 20
            int r9 = java.lang.Math.min(r9, r2)
            int r2 = r9 / 20
        L27:
            int r2 = r2 * 6
            goto L51
        L2a:
            int r9 = r8.triangleIndex
            int r9 = r9 + r2
            int r3 = r0.length
            if (r9 > r3) goto L39
            int r9 = r8.vertexIndex
            int r9 = r9 + r12
            int r3 = r1.length
            if (r9 <= r3) goto L37
            goto L39
        L37:
            r9 = r12
            goto L51
        L39:
            r8.flush()
            int r9 = r1.length
            int r2 = r1.length
            int r2 = r2 % 20
            int r9 = r9 - r2
            int r9 = java.lang.Math.min(r12, r9)
            int r2 = r0.length
            int r2 = r2 / 6
            int r2 = r2 * 20
            int r9 = java.lang.Math.min(r9, r2)
            int r2 = r9 / 20
            goto L27
        L51:
            int r3 = r8.vertexIndex
            int r4 = r3 / 5
            short r4 = (short) r4
            int r5 = r8.triangleIndex
            int r2 = r2 + r5
        L59:
            if (r5 >= r2) goto L80
            r0[r5] = r4
            int r6 = r5 + 1
            int r7 = r4 + 1
            short r7 = (short) r7
            r0[r6] = r7
            int r6 = r5 + 2
            int r7 = r4 + 2
            short r7 = (short) r7
            r0[r6] = r7
            int r6 = r5 + 3
            r0[r6] = r7
            int r6 = r5 + 4
            int r7 = r4 + 3
            short r7 = (short) r7
            r0[r6] = r7
            int r6 = r5 + 5
            r0[r6] = r4
            int r5 = r5 + 6
            int r4 = r4 + 4
            short r4 = (short) r4
            goto L59
        L80:
            java.lang.System.arraycopy(r10, r11, r1, r3, r9)
            int r3 = r3 + r9
            r8.vertexIndex = r3
            r8.triangleIndex = r5
            int r12 = r12 - r9
            if (r12 != 0) goto L8c
            return
        L8c:
            int r11 = r11 + r9
            r8.flush()
            r3 = 0
            if (r9 <= r12) goto L80
            int r9 = r0.length
            int r9 = r9 / 6
            int r9 = r9 * 20
            int r9 = java.lang.Math.min(r12, r9)
            int r2 = r9 / 20
            int r5 = r2 * 6
            goto L80
        La1:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "ܙ"
            java.lang.String r10 = com.google.android.play.core.common.Application.s(r10)
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.g2d.PolygonSpriteBatch.draw(com.badlogic.gdx.graphics.Texture, float[], int, int):void");
    }

    @Override // com.badlogic.gdx.graphics.g2d.PolygonBatch
    public void draw(Texture texture, float[] fArr, int i4, int i5, short[] sArr, int i6, int i7) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr2 = this.triangles;
        float[] fArr2 = this.vertices;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + i7 > sArr2.length || this.vertexIndex + i5 > fArr2.length) {
            flush();
        }
        int i8 = this.triangleIndex;
        int i9 = this.vertexIndex;
        int i10 = i9 / 5;
        int i11 = i7 + i6;
        while (i6 < i11) {
            sArr2[i8] = (short) (sArr[i6] + i10);
            i6++;
            i8++;
        }
        this.triangleIndex = i8;
        System.arraycopy(fArr, i4, fArr2, i9, i5);
        this.vertexIndex += i5;
    }

    @Override // com.badlogic.gdx.graphics.g2d.PolygonBatch
    public void draw(PolygonRegion polygonRegion, float f4, float f5) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        short[] sArr2 = polygonRegion.triangles;
        int length = sArr2.length;
        float[] fArr = polygonRegion.vertices;
        int length2 = fArr.length;
        Texture texture = polygonRegion.region.texture;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + length > sArr.length || this.vertexIndex + ((length2 * 5) / 2) > this.vertices.length) {
            flush();
        }
        int i4 = this.triangleIndex;
        int i5 = this.vertexIndex;
        int i6 = i5 / 5;
        int i7 = 0;
        while (i7 < length) {
            sArr[i4] = (short) (sArr2[i7] + i6);
            i7++;
            i4++;
        }
        this.triangleIndex = i4;
        float[] fArr2 = this.vertices;
        float f6 = this.colorPacked;
        float[] fArr3 = polygonRegion.textureCoords;
        for (int i8 = 0; i8 < length2; i8 += 2) {
            fArr2[i5] = fArr[i8] + f4;
            int i9 = i8 + 1;
            fArr2[i5 + 1] = fArr[i9] + f5;
            fArr2[i5 + 2] = f6;
            int i10 = i5 + 4;
            fArr2[i5 + 3] = fArr3[i8];
            i5 += 5;
            fArr2[i10] = fArr3[i9];
        }
        this.vertexIndex = i5;
    }

    @Override // com.badlogic.gdx.graphics.g2d.PolygonBatch
    public void draw(PolygonRegion polygonRegion, float f4, float f5, float f6, float f7) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        short[] sArr2 = polygonRegion.triangles;
        int length = sArr2.length;
        float[] fArr = polygonRegion.vertices;
        int length2 = fArr.length;
        Texture texture = polygonRegion.region.texture;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + length > sArr.length || this.vertexIndex + ((length2 * 5) / 2) > this.vertices.length) {
            flush();
        }
        int i4 = this.triangleIndex;
        int i5 = this.vertexIndex;
        int i6 = i5 / 5;
        int length3 = sArr2.length;
        int i7 = 0;
        while (i7 < length3) {
            sArr[i4] = (short) (sArr2[i7] + i6);
            i7++;
            i4++;
        }
        this.triangleIndex = i4;
        float[] fArr2 = this.vertices;
        float f8 = this.colorPacked;
        float[] fArr3 = polygonRegion.textureCoords;
        float f9 = f6 / r7.regionWidth;
        float f10 = f7 / r7.regionHeight;
        for (int i8 = 0; i8 < length2; i8 += 2) {
            fArr2[i5] = (fArr[i8] * f9) + f4;
            int i9 = i8 + 1;
            fArr2[i5 + 1] = (fArr[i9] * f10) + f5;
            fArr2[i5 + 2] = f8;
            int i10 = i5 + 4;
            fArr2[i5 + 3] = fArr3[i8];
            i5 += 5;
            fArr2[i10] = fArr3[i9];
        }
        this.vertexIndex = i5;
    }

    @Override // com.badlogic.gdx.graphics.g2d.PolygonBatch
    public void draw(PolygonRegion polygonRegion, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        short[] sArr2 = polygonRegion.triangles;
        int length = sArr2.length;
        float[] fArr = polygonRegion.vertices;
        int length2 = fArr.length;
        Texture texture = polygonRegion.region.texture;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + length > sArr.length || this.vertexIndex + ((length2 * 5) / 2) > this.vertices.length) {
            flush();
        }
        int i4 = this.triangleIndex;
        int i5 = this.vertexIndex;
        int i6 = i5 / 5;
        int i7 = 0;
        while (i7 < length) {
            sArr[i4] = (short) (sArr2[i7] + i6);
            i7++;
            i4++;
        }
        this.triangleIndex = i4;
        float[] fArr2 = this.vertices;
        float f13 = this.colorPacked;
        float[] fArr3 = polygonRegion.textureCoords;
        float f14 = f4 + f6;
        float f15 = f5 + f7;
        float f16 = f8 / r7.regionWidth;
        float f17 = f9 / r7.regionHeight;
        float cosDeg = MathUtils.cosDeg(f12);
        float sinDeg = MathUtils.sinDeg(f12);
        for (int i8 = 0; i8 < length2; i8 += 2) {
            float f18 = ((fArr[i8] * f16) - f6) * f10;
            int i9 = i8 + 1;
            float f19 = ((fArr[i9] * f17) - f7) * f11;
            fArr2[i5] = ((cosDeg * f18) - (sinDeg * f19)) + f14;
            fArr2[i5 + 1] = (f18 * sinDeg) + (f19 * cosDeg) + f15;
            fArr2[i5 + 2] = f13;
            int i10 = i5 + 4;
            fArr2[i5 + 3] = fArr3[i8];
            i5 += 5;
            fArr2[i10] = fArr3[i9];
        }
        this.vertexIndex = i5;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(TextureRegion textureRegion, float f4, float f5) {
        draw(textureRegion, f4, f5, textureRegion.getRegionWidth(), textureRegion.getRegionHeight());
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(TextureRegion textureRegion, float f4, float f5, float f6, float f7) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        float[] fArr = this.vertices;
        Texture texture = textureRegion.texture;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + 6 > sArr.length || this.vertexIndex + 20 > fArr.length) {
            flush();
        }
        int i4 = this.triangleIndex;
        int i5 = this.vertexIndex;
        int i6 = i5 / 5;
        short s4 = (short) i6;
        sArr[i4] = s4;
        sArr[i4 + 1] = (short) (i6 + 1);
        short s5 = (short) (i6 + 2);
        sArr[i4 + 2] = s5;
        sArr[i4 + 3] = s5;
        sArr[i4 + 4] = (short) (i6 + 3);
        sArr[i4 + 5] = s4;
        this.triangleIndex = i4 + 6;
        float f8 = f6 + f4;
        float f9 = f7 + f5;
        float f10 = textureRegion.f8792u;
        float f11 = textureRegion.f8794v2;
        float f12 = textureRegion.u2;
        float f13 = textureRegion.f8793v;
        float f14 = this.colorPacked;
        fArr[i5] = f4;
        fArr[i5 + 1] = f5;
        fArr[i5 + 2] = f14;
        fArr[i5 + 3] = f10;
        fArr[i5 + 4] = f11;
        fArr[i5 + 5] = f4;
        fArr[i5 + 6] = f9;
        fArr[i5 + 7] = f14;
        fArr[i5 + 8] = f10;
        fArr[i5 + 9] = f13;
        fArr[i5 + 10] = f8;
        fArr[i5 + 11] = f9;
        fArr[i5 + 12] = f14;
        fArr[i5 + 13] = f12;
        fArr[i5 + 14] = f13;
        fArr[i5 + 15] = f8;
        fArr[i5 + 16] = f5;
        fArr[i5 + 17] = f14;
        fArr[i5 + 18] = f12;
        fArr[i5 + 19] = f11;
        this.vertexIndex = i5 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(TextureRegion textureRegion, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        float[] fArr = this.vertices;
        Texture texture = textureRegion.texture;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + 6 > sArr.length || this.vertexIndex + 20 > fArr.length) {
            flush();
        }
        int i4 = this.triangleIndex;
        int i5 = this.vertexIndex / 5;
        short s4 = (short) i5;
        sArr[i4] = s4;
        sArr[i4 + 1] = (short) (i5 + 1);
        short s5 = (short) (i5 + 2);
        sArr[i4 + 2] = s5;
        sArr[i4 + 3] = s5;
        sArr[i4 + 4] = (short) (i5 + 3);
        sArr[i4 + 5] = s4;
        this.triangleIndex = i4 + 6;
        float f20 = f4 + f6;
        float f21 = f5 + f7;
        float f22 = -f6;
        float f23 = -f7;
        float f24 = f8 - f6;
        float f25 = f9 - f7;
        if (f10 != 1.0f || f11 != 1.0f) {
            f22 *= f10;
            f23 *= f11;
            f24 *= f10;
            f25 *= f11;
        }
        if (f12 != 0.0f) {
            float cosDeg = MathUtils.cosDeg(f12);
            float sinDeg = MathUtils.sinDeg(f12);
            float f26 = cosDeg * f22;
            f14 = f26 - (sinDeg * f23);
            float f27 = f22 * sinDeg;
            float f28 = (f23 * cosDeg) + f27;
            float f29 = sinDeg * f25;
            f13 = f26 - f29;
            float f30 = f25 * cosDeg;
            f17 = f27 + f30;
            float f31 = (cosDeg * f24) - f29;
            float f32 = f30 + (sinDeg * f24);
            f16 = f32 - (f17 - f28);
            f19 = (f31 - f13) + f14;
            f24 = f31;
            f15 = f28;
            f18 = f32;
        } else {
            f13 = f22;
            f14 = f13;
            f15 = f23;
            f16 = f15;
            f17 = f25;
            f18 = f17;
            f19 = f24;
        }
        float f33 = f14 + f20;
        float f34 = f15 + f21;
        float f35 = f13 + f20;
        float f36 = f17 + f21;
        float f37 = f24 + f20;
        float f38 = f18 + f21;
        float f39 = f19 + f20;
        float f40 = f16 + f21;
        float f41 = textureRegion.f8792u;
        float f42 = textureRegion.f8794v2;
        float f43 = textureRegion.u2;
        float f44 = textureRegion.f8793v;
        float f45 = this.colorPacked;
        int i6 = this.vertexIndex;
        fArr[i6] = f33;
        fArr[i6 + 1] = f34;
        fArr[i6 + 2] = f45;
        fArr[i6 + 3] = f41;
        fArr[i6 + 4] = f42;
        fArr[i6 + 5] = f35;
        fArr[i6 + 6] = f36;
        fArr[i6 + 7] = f45;
        fArr[i6 + 8] = f41;
        fArr[i6 + 9] = f44;
        fArr[i6 + 10] = f37;
        fArr[i6 + 11] = f38;
        fArr[i6 + 12] = f45;
        fArr[i6 + 13] = f43;
        fArr[i6 + 14] = f44;
        fArr[i6 + 15] = f39;
        fArr[i6 + 16] = f40;
        fArr[i6 + 17] = f45;
        fArr[i6 + 18] = f43;
        fArr[i6 + 19] = f42;
        this.vertexIndex = i6 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(TextureRegion textureRegion, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, boolean z4) {
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        float[] fArr = this.vertices;
        Texture texture = textureRegion.texture;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + 6 > sArr.length || this.vertexIndex + 20 > fArr.length) {
            flush();
        }
        int i4 = this.triangleIndex;
        int i5 = this.vertexIndex / 5;
        short s4 = (short) i5;
        sArr[i4] = s4;
        sArr[i4 + 1] = (short) (i5 + 1);
        short s5 = (short) (i5 + 2);
        sArr[i4 + 2] = s5;
        sArr[i4 + 3] = s5;
        sArr[i4 + 4] = (short) (i5 + 3);
        sArr[i4 + 5] = s4;
        this.triangleIndex = i4 + 6;
        float f24 = f4 + f6;
        float f25 = f5 + f7;
        float f26 = -f6;
        float f27 = -f7;
        float f28 = f8 - f6;
        float f29 = f9 - f7;
        if (f10 != 1.0f || f11 != 1.0f) {
            f26 *= f10;
            f27 *= f11;
            f28 *= f10;
            f29 *= f11;
        }
        if (f12 != 0.0f) {
            float cosDeg = MathUtils.cosDeg(f12);
            float sinDeg = MathUtils.sinDeg(f12);
            float f30 = cosDeg * f26;
            f14 = f30 - (sinDeg * f27);
            float f31 = f26 * sinDeg;
            float f32 = (f27 * cosDeg) + f31;
            float f33 = sinDeg * f29;
            f13 = f30 - f33;
            float f34 = f29 * cosDeg;
            f17 = f31 + f34;
            float f35 = (cosDeg * f28) - f33;
            float f36 = f34 + (sinDeg * f28);
            f16 = f36 - (f17 - f32);
            f19 = (f35 - f13) + f14;
            f28 = f35;
            f15 = f32;
            f18 = f36;
        } else {
            f13 = f26;
            f14 = f13;
            f15 = f27;
            f16 = f15;
            f17 = f29;
            f18 = f17;
            f19 = f28;
        }
        float f37 = f14 + f24;
        float f38 = f15 + f25;
        float f39 = f13 + f24;
        float f40 = f17 + f25;
        float f41 = f28 + f24;
        float f42 = f18 + f25;
        float f43 = f19 + f24;
        float f44 = f16 + f25;
        if (z4) {
            f20 = textureRegion.u2;
            f21 = textureRegion.f8794v2;
            f22 = textureRegion.f8792u;
            f23 = textureRegion.f8793v;
        } else {
            f20 = textureRegion.f8792u;
            f21 = textureRegion.f8793v;
            f22 = textureRegion.u2;
            f23 = textureRegion.f8794v2;
        }
        float f45 = f23;
        float f46 = f21;
        float f47 = f22;
        float f48 = f20;
        float f49 = this.colorPacked;
        int i6 = this.vertexIndex;
        fArr[i6] = f37;
        fArr[i6 + 1] = f38;
        fArr[i6 + 2] = f49;
        fArr[i6 + 3] = f48;
        fArr[i6 + 4] = f46;
        fArr[i6 + 5] = f39;
        fArr[i6 + 6] = f40;
        fArr[i6 + 7] = f49;
        fArr[i6 + 8] = f47;
        fArr[i6 + 9] = f46;
        fArr[i6 + 10] = f41;
        fArr[i6 + 11] = f42;
        fArr[i6 + 12] = f49;
        fArr[i6 + 13] = f47;
        fArr[i6 + 14] = f23;
        fArr[i6 + 15] = f43;
        fArr[i6 + 16] = f44;
        fArr[i6 + 17] = f49;
        fArr[i6 + 18] = f48;
        fArr[i6 + 19] = f45;
        this.vertexIndex = i6 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(TextureRegion textureRegion, float f4, float f5, Affine2 affine2) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܙ"));
        }
        short[] sArr = this.triangles;
        float[] fArr = this.vertices;
        Texture texture = textureRegion.texture;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.triangleIndex + 6 > sArr.length || this.vertexIndex + 20 > fArr.length) {
            flush();
        }
        int i4 = this.triangleIndex;
        int i5 = this.vertexIndex;
        int i6 = i5 / 5;
        short s4 = (short) i6;
        sArr[i4] = s4;
        sArr[i4 + 1] = (short) (i6 + 1);
        short s5 = (short) (i6 + 2);
        sArr[i4 + 2] = s5;
        sArr[i4 + 3] = s5;
        sArr[i4 + 4] = (short) (i6 + 3);
        sArr[i4 + 5] = s4;
        this.triangleIndex = i4 + 6;
        float f6 = affine2.m02;
        float f7 = affine2.m12;
        float f8 = affine2.m01;
        float f9 = (f8 * f5) + f6;
        float f10 = affine2.m11;
        float f11 = (f10 * f5) + f7;
        float f12 = affine2.m00;
        float f13 = (f12 * f4) + (f8 * f5) + f6;
        float f14 = affine2.m10;
        float f15 = (f14 * f4) + (f10 * f5) + f7;
        float f16 = textureRegion.f8792u;
        float f17 = textureRegion.f8794v2;
        float f18 = textureRegion.u2;
        float f19 = textureRegion.f8793v;
        float f20 = this.colorPacked;
        fArr[i5] = f6;
        fArr[i5 + 1] = f7;
        fArr[i5 + 2] = f20;
        fArr[i5 + 3] = f16;
        fArr[i5 + 4] = f17;
        fArr[i5 + 5] = f9;
        fArr[i5 + 6] = f11;
        fArr[i5 + 7] = f20;
        fArr[i5 + 8] = f16;
        fArr[i5 + 9] = f19;
        fArr[i5 + 10] = f13;
        fArr[i5 + 11] = f15;
        fArr[i5 + 12] = f20;
        fArr[i5 + 13] = f18;
        fArr[i5 + 14] = f19;
        fArr[i5 + 15] = (f12 * f4) + f6;
        fArr[i5 + 16] = (f14 * f4) + f7;
        fArr[i5 + 17] = f20;
        fArr[i5 + 18] = f18;
        fArr[i5 + 19] = f17;
        this.vertexIndex = i5 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void enableBlending() {
        flush();
        this.blendingDisabled = false;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void end() {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ܚ"));
        }
        if (this.vertexIndex > 0) {
            flush();
        }
        this.lastTexture = null;
        this.drawing = false;
        GL20 gl20 = Gdx.gl;
        gl20.glDepthMask(true);
        if (isBlendingEnabled()) {
            gl20.glDisable(GL20.GL_BLEND);
        }
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void flush() {
        if (this.vertexIndex == 0) {
            return;
        }
        this.renderCalls++;
        this.totalRenderCalls++;
        int i4 = this.triangleIndex;
        if (i4 > this.maxTrianglesInBatch) {
            this.maxTrianglesInBatch = i4;
        }
        this.lastTexture.bind();
        Mesh mesh = this.mesh;
        mesh.setVertices(this.vertices, 0, this.vertexIndex);
        mesh.setIndices(this.triangles, 0, i4);
        if (this.blendingDisabled) {
            Gdx.gl.glDisable(GL20.GL_BLEND);
        } else {
            Gdx.gl.glEnable(GL20.GL_BLEND);
            int i5 = this.blendSrcFunc;
            if (i5 != -1) {
                Gdx.gl.glBlendFuncSeparate(i5, this.blendDstFunc, this.blendSrcFuncAlpha, this.blendDstFuncAlpha);
            }
        }
        ShaderProgram shaderProgram = this.customShader;
        if (shaderProgram == null) {
            shaderProgram = this.shader;
        }
        mesh.render(shaderProgram, 4, 0, i4);
        this.vertexIndex = 0;
        this.triangleIndex = 0;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public int getBlendDstFunc() {
        return this.blendDstFunc;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public int getBlendDstFuncAlpha() {
        return this.blendDstFuncAlpha;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public int getBlendSrcFunc() {
        return this.blendSrcFunc;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public int getBlendSrcFuncAlpha() {
        return this.blendSrcFuncAlpha;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public Color getColor() {
        return this.color;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public float getPackedColor() {
        return this.colorPacked;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public Matrix4 getProjectionMatrix() {
        return this.projectionMatrix;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public ShaderProgram getShader() {
        ShaderProgram shaderProgram = this.customShader;
        return shaderProgram == null ? this.shader : shaderProgram;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public Matrix4 getTransformMatrix() {
        return this.transformMatrix;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public boolean isBlendingEnabled() {
        return !this.blendingDisabled;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public boolean isDrawing() {
        return this.drawing;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void setBlendFunction(int i4, int i5) {
        setBlendFunctionSeparate(i4, i5, i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void setBlendFunctionSeparate(int i4, int i5, int i6, int i7) {
        if (this.blendSrcFunc == i4 && this.blendDstFunc == i5 && this.blendSrcFuncAlpha == i6 && this.blendDstFuncAlpha == i7) {
            return;
        }
        flush();
        this.blendSrcFunc = i4;
        this.blendDstFunc = i5;
        this.blendSrcFuncAlpha = i6;
        this.blendDstFuncAlpha = i7;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void setColor(float f4, float f5, float f6, float f7) {
        this.color.set(f4, f5, f6, f7);
        this.colorPacked = this.color.toFloatBits();
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void setColor(Color color) {
        this.color.set(color);
        this.colorPacked = color.toFloatBits();
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void setPackedColor(float f4) {
        Color.abgr8888ToColor(this.color, f4);
        this.colorPacked = f4;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void setProjectionMatrix(Matrix4 matrix4) {
        if (this.drawing) {
            flush();
        }
        this.projectionMatrix.set(matrix4);
        if (this.drawing) {
            setupMatrices();
        }
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void setShader(ShaderProgram shaderProgram) {
        if (this.drawing) {
            flush();
        }
        this.customShader = shaderProgram;
        if (this.drawing) {
            if (shaderProgram != null) {
                shaderProgram.bind();
            } else {
                this.shader.bind();
            }
            setupMatrices();
        }
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void setTransformMatrix(Matrix4 matrix4) {
        if (this.drawing) {
            flush();
        }
        this.transformMatrix.set(matrix4);
        if (this.drawing) {
            setupMatrices();
        }
    }

    protected void setupMatrices() {
        this.combinedMatrix.set(this.projectionMatrix).mul(this.transformMatrix);
        ShaderProgram shaderProgram = this.customShader;
        String s4 = Application.s("ܛ");
        String s5 = Application.s("ܜ");
        if (shaderProgram != null) {
            shaderProgram.setUniformMatrix(s5, this.combinedMatrix);
            this.customShader.setUniformi(s4, 0);
        } else {
            this.shader.setUniformMatrix(s5, this.combinedMatrix);
            this.shader.setUniformi(s4, 0);
        }
    }

    protected void switchTexture(Texture texture) {
        flush();
        this.lastTexture = texture;
        this.invTexWidth = 1.0f / texture.getWidth();
        this.invTexHeight = 1.0f / texture.getHeight();
    }
}
