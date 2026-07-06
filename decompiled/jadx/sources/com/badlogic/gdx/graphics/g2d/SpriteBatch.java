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
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public class SpriteBatch implements Batch {

    @Deprecated
    public static Mesh.VertexDataType defaultVertexDataType = Mesh.VertexDataType.VertexBufferObject;

    @Deprecated
    public static Mesh.VertexDataType overrideVertexType = null;
    private int blendDstFunc;
    private int blendDstFuncAlpha;
    private int blendSrcFunc;
    private int blendSrcFuncAlpha;
    private boolean blendingDisabled;
    private final Color color;
    float colorPacked;
    private final Matrix4 combinedMatrix;
    private Mesh.VertexDataType currentDataType;
    private ShaderProgram customShader;
    boolean drawing;
    int idx;
    float invTexHeight;
    float invTexWidth;
    Texture lastTexture;
    public int maxSpritesInBatch;
    private Mesh mesh;
    private boolean ownsShader;
    private final Matrix4 projectionMatrix;
    public int renderCalls;
    private final ShaderProgram shader;
    public int totalRenderCalls;
    private final Matrix4 transformMatrix;
    final float[] vertices;

    public SpriteBatch() {
        this(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT, null);
    }

    public SpriteBatch(int i4) {
        this(i4, null);
    }

    public SpriteBatch(int i4, ShaderProgram shaderProgram) {
        this.idx = 0;
        this.lastTexture = null;
        this.invTexWidth = 0.0f;
        this.invTexHeight = 0.0f;
        this.drawing = false;
        this.transformMatrix = new Matrix4();
        Matrix4 matrix4 = new Matrix4();
        this.projectionMatrix = matrix4;
        this.combinedMatrix = new Matrix4();
        this.blendingDisabled = false;
        this.blendSrcFunc = GL20.GL_SRC_ALPHA;
        this.blendDstFunc = GL20.GL_ONE_MINUS_SRC_ALPHA;
        this.blendSrcFuncAlpha = GL20.GL_SRC_ALPHA;
        this.blendDstFuncAlpha = GL20.GL_ONE_MINUS_SRC_ALPHA;
        this.customShader = null;
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.colorPacked = Color.WHITE_FLOAT_BITS;
        this.renderCalls = 0;
        this.totalRenderCalls = 0;
        this.maxSpritesInBatch = 0;
        if (i4 > 8191) {
            throw new IllegalArgumentException(Application.s("ي") + i4);
        }
        Mesh.VertexDataType vertexDataType = Gdx.gl30 != null ? Mesh.VertexDataType.VertexBufferObjectWithVAO : defaultVertexDataType;
        Mesh.VertexDataType vertexDataType2 = overrideVertexType;
        vertexDataType = vertexDataType2 != null ? vertexDataType2 : vertexDataType;
        this.currentDataType = vertexDataType;
        int i5 = i4 * 6;
        int i6 = 0;
        this.mesh = new Mesh(this.currentDataType, false, i4 * 4, i5, new VertexAttribute(1, 2, Application.s("ه")), new VertexAttribute(4, 4, Application.s("و")), new VertexAttribute(16, 2, Application.s("ى")));
        matrix4.setToOrtho2D(0.0f, 0.0f, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.vertices = new float[i4 * 20];
        short[] sArr = new short[i5];
        short s4 = 0;
        while (i6 < i5) {
            sArr[i6] = s4;
            sArr[i6 + 1] = (short) (s4 + 1);
            short s5 = (short) (s4 + 2);
            sArr[i6 + 2] = s5;
            sArr[i6 + 3] = s5;
            sArr[i6 + 4] = (short) (s4 + 3);
            sArr[i6 + 5] = s4;
            i6 += 6;
            s4 = (short) (s4 + 4);
        }
        this.mesh.setIndices(sArr);
        if (shaderProgram == null) {
            this.shader = createDefaultShader();
            this.ownsShader = true;
        } else {
            this.shader = shaderProgram;
        }
        if (vertexDataType != Mesh.VertexDataType.VertexArray) {
            this.mesh.getIndexData().bind();
            this.mesh.getIndexData().unbind();
        }
    }

    public static ShaderProgram createDefaultShader() {
        ShaderProgram shaderProgram = new ShaderProgram(Application.s("ً"), Application.s("ٌ"));
        if (shaderProgram.isCompiled()) {
            return shaderProgram;
        }
        throw new IllegalArgumentException(Application.s("ٍ") + shaderProgram.getLog());
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void begin() {
        if (this.drawing) {
            throw new IllegalStateException(Application.s("َ"));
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
        if (this.blendingDisabled) {
            return;
        }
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
            throw new IllegalStateException(Application.s("ُ"));
        }
        float[] fArr = this.vertices;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.idx == fArr.length) {
            flush();
        }
        float f8 = f6 + f4;
        float f9 = f7 + f5;
        float f10 = this.colorPacked;
        int i4 = this.idx;
        fArr[i4] = f4;
        fArr[i4 + 1] = f5;
        fArr[i4 + 2] = f10;
        fArr[i4 + 3] = 0.0f;
        fArr[i4 + 4] = 1.0f;
        fArr[i4 + 5] = f4;
        fArr[i4 + 6] = f9;
        fArr[i4 + 7] = f10;
        fArr[i4 + 8] = 0.0f;
        fArr[i4 + 9] = 0.0f;
        fArr[i4 + 10] = f8;
        fArr[i4 + 11] = f9;
        fArr[i4 + 12] = f10;
        fArr[i4 + 13] = 1.0f;
        fArr[i4 + 14] = 0.0f;
        fArr[i4 + 15] = f8;
        fArr[i4 + 16] = f5;
        fArr[i4 + 17] = f10;
        fArr[i4 + 18] = 1.0f;
        fArr[i4 + 19] = 1.0f;
        this.idx = i4 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(Texture texture, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ُ"));
        }
        float[] fArr = this.vertices;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.idx == fArr.length) {
            flush();
        }
        float f12 = f6 + f4;
        float f13 = f7 + f5;
        float f14 = this.colorPacked;
        int i4 = this.idx;
        fArr[i4] = f4;
        fArr[i4 + 1] = f5;
        fArr[i4 + 2] = f14;
        fArr[i4 + 3] = f8;
        fArr[i4 + 4] = f9;
        fArr[i4 + 5] = f4;
        fArr[i4 + 6] = f13;
        fArr[i4 + 7] = f14;
        fArr[i4 + 8] = f8;
        fArr[i4 + 9] = f11;
        fArr[i4 + 10] = f12;
        fArr[i4 + 11] = f13;
        fArr[i4 + 12] = f14;
        fArr[i4 + 13] = f10;
        fArr[i4 + 14] = f11;
        fArr[i4 + 15] = f12;
        fArr[i4 + 16] = f5;
        fArr[i4 + 17] = f14;
        fArr[i4 + 18] = f10;
        fArr[i4 + 19] = f9;
        this.idx = i4 + 20;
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
            throw new IllegalStateException(Application.s("ُ"));
        }
        float[] fArr = this.vertices;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.idx == fArr.length) {
            flush();
        }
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
        int i8 = this.idx;
        fArr[i8] = f33;
        fArr[i8 + 1] = f34;
        fArr[i8 + 2] = f47;
        fArr[i8 + 3] = f42;
        fArr[i8 + 4] = f44;
        fArr[i8 + 5] = f35;
        fArr[i8 + 6] = f36;
        fArr[i8 + 7] = f47;
        fArr[i8 + 8] = f42;
        fArr[i8 + 9] = f46;
        fArr[i8 + 10] = f37;
        fArr[i8 + 11] = f38;
        fArr[i8 + 12] = f47;
        fArr[i8 + 13] = f45;
        fArr[i8 + 14] = f46;
        fArr[i8 + 15] = f39;
        fArr[i8 + 16] = f40;
        fArr[i8 + 17] = f47;
        fArr[i8 + 18] = f45;
        fArr[i8 + 19] = f44;
        this.idx = i8 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(Texture texture, float f4, float f5, float f6, float f7, int i4, int i5, int i6, int i7, boolean z4, boolean z5) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ُ"));
        }
        float[] fArr = this.vertices;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.idx == fArr.length) {
            flush();
        }
        float f8 = this.invTexWidth;
        float f9 = i4 * f8;
        float f10 = this.invTexHeight;
        float f11 = (i7 + i5) * f10;
        float f12 = (i4 + i6) * f8;
        float f13 = i5 * f10;
        float f14 = f6 + f4;
        float f15 = f7 + f5;
        if (z4) {
            f12 = f9;
            f9 = f12;
        }
        if (z5) {
            f11 = f13;
            f13 = f11;
        }
        float f16 = this.colorPacked;
        int i8 = this.idx;
        fArr[i8] = f4;
        fArr[i8 + 1] = f5;
        fArr[i8 + 2] = f16;
        fArr[i8 + 3] = f9;
        fArr[i8 + 4] = f11;
        fArr[i8 + 5] = f4;
        fArr[i8 + 6] = f15;
        fArr[i8 + 7] = f16;
        fArr[i8 + 8] = f9;
        fArr[i8 + 9] = f13;
        fArr[i8 + 10] = f14;
        fArr[i8 + 11] = f15;
        fArr[i8 + 12] = f16;
        fArr[i8 + 13] = f12;
        fArr[i8 + 14] = f13;
        fArr[i8 + 15] = f14;
        fArr[i8 + 16] = f5;
        fArr[i8 + 17] = f16;
        fArr[i8 + 18] = f12;
        fArr[i8 + 19] = f11;
        this.idx = i8 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(Texture texture, float f4, float f5, int i4, int i5, int i6, int i7) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ُ"));
        }
        float[] fArr = this.vertices;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.idx == fArr.length) {
            flush();
        }
        float f6 = this.invTexWidth;
        float f7 = i4 * f6;
        float f8 = this.invTexHeight;
        float f9 = (i5 + i7) * f8;
        float f10 = (i4 + i6) * f6;
        float f11 = i5 * f8;
        float f12 = i6 + f4;
        float f13 = i7 + f5;
        float f14 = this.colorPacked;
        int i8 = this.idx;
        fArr[i8] = f4;
        fArr[i8 + 1] = f5;
        fArr[i8 + 2] = f14;
        fArr[i8 + 3] = f7;
        fArr[i8 + 4] = f9;
        fArr[i8 + 5] = f4;
        fArr[i8 + 6] = f13;
        fArr[i8 + 7] = f14;
        fArr[i8 + 8] = f7;
        fArr[i8 + 9] = f11;
        fArr[i8 + 10] = f12;
        fArr[i8 + 11] = f13;
        fArr[i8 + 12] = f14;
        fArr[i8 + 13] = f10;
        fArr[i8 + 14] = f11;
        fArr[i8 + 15] = f12;
        fArr[i8 + 16] = f5;
        fArr[i8 + 17] = f14;
        fArr[i8 + 18] = f10;
        fArr[i8 + 19] = f9;
        this.idx = i8 + 20;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c A[LOOP:0: B:8:0x0029->B:10:0x002c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0040 A[SYNTHETIC] */
    @Override // com.badlogic.gdx.graphics.g2d.Batch
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(com.badlogic.gdx.graphics.Texture r4, float[] r5, int r6, int r7) {
        /*
            r3 = this;
            boolean r0 = r3.drawing
            if (r0 == 0) goto L41
            float[] r0 = r3.vertices
            int r0 = r0.length
            com.badlogic.gdx.graphics.Texture r1 = r3.lastTexture
            if (r4 == r1) goto Lf
            r3.switchTexture(r4)
            goto L18
        Lf:
            int r4 = r3.idx
            int r4 = r0 - r4
            if (r4 != 0) goto L19
            r3.flush()
        L18:
            r4 = r0
        L19:
            int r4 = java.lang.Math.min(r4, r7)
            float[] r1 = r3.vertices
            int r2 = r3.idx
            java.lang.System.arraycopy(r5, r6, r1, r2, r4)
            int r1 = r3.idx
            int r1 = r1 + r4
            r3.idx = r1
        L29:
            int r7 = r7 - r4
            if (r7 <= 0) goto L40
            int r6 = r6 + r4
            r3.flush()
            int r4 = java.lang.Math.min(r0, r7)
            float[] r1 = r3.vertices
            r2 = 0
            java.lang.System.arraycopy(r5, r6, r1, r2, r4)
            int r1 = r3.idx
            int r1 = r1 + r4
            r3.idx = r1
            goto L29
        L40:
            return
        L41:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "ُ"
            java.lang.String r5 = com.google.android.play.core.common.Application.s(r5)
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.g2d.SpriteBatch.draw(com.badlogic.gdx.graphics.Texture, float[], int, int):void");
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(TextureRegion textureRegion, float f4, float f5) {
        draw(textureRegion, f4, f5, textureRegion.getRegionWidth(), textureRegion.getRegionHeight());
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(TextureRegion textureRegion, float f4, float f5, float f6, float f7) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ُ"));
        }
        float[] fArr = this.vertices;
        Texture texture = textureRegion.texture;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.idx == fArr.length) {
            flush();
        }
        float f8 = f6 + f4;
        float f9 = f7 + f5;
        float f10 = textureRegion.f8792u;
        float f11 = textureRegion.f8794v2;
        float f12 = textureRegion.u2;
        float f13 = textureRegion.f8793v;
        float f14 = this.colorPacked;
        int i4 = this.idx;
        fArr[i4] = f4;
        fArr[i4 + 1] = f5;
        fArr[i4 + 2] = f14;
        fArr[i4 + 3] = f10;
        fArr[i4 + 4] = f11;
        fArr[i4 + 5] = f4;
        fArr[i4 + 6] = f9;
        fArr[i4 + 7] = f14;
        fArr[i4 + 8] = f10;
        fArr[i4 + 9] = f13;
        fArr[i4 + 10] = f8;
        fArr[i4 + 11] = f9;
        fArr[i4 + 12] = f14;
        fArr[i4 + 13] = f12;
        fArr[i4 + 14] = f13;
        fArr[i4 + 15] = f8;
        fArr[i4 + 16] = f5;
        fArr[i4 + 17] = f14;
        fArr[i4 + 18] = f12;
        fArr[i4 + 19] = f11;
        this.idx = i4 + 20;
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
            throw new IllegalStateException(Application.s("ُ"));
        }
        float[] fArr = this.vertices;
        Texture texture = textureRegion.texture;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.idx == fArr.length) {
            flush();
        }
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
        int i4 = this.idx;
        fArr[i4] = f33;
        fArr[i4 + 1] = f34;
        fArr[i4 + 2] = f45;
        fArr[i4 + 3] = f41;
        fArr[i4 + 4] = f42;
        fArr[i4 + 5] = f35;
        fArr[i4 + 6] = f36;
        fArr[i4 + 7] = f45;
        fArr[i4 + 8] = f41;
        fArr[i4 + 9] = f44;
        fArr[i4 + 10] = f37;
        fArr[i4 + 11] = f38;
        fArr[i4 + 12] = f45;
        fArr[i4 + 13] = f43;
        fArr[i4 + 14] = f44;
        fArr[i4 + 15] = f39;
        fArr[i4 + 16] = f40;
        fArr[i4 + 17] = f45;
        fArr[i4 + 18] = f43;
        fArr[i4 + 19] = f42;
        this.idx = i4 + 20;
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
            throw new IllegalStateException(Application.s("ُ"));
        }
        float[] fArr = this.vertices;
        Texture texture = textureRegion.texture;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.idx == fArr.length) {
            flush();
        }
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
        int i4 = this.idx;
        fArr[i4] = f37;
        fArr[i4 + 1] = f38;
        fArr[i4 + 2] = f49;
        fArr[i4 + 3] = f48;
        fArr[i4 + 4] = f46;
        fArr[i4 + 5] = f39;
        fArr[i4 + 6] = f40;
        fArr[i4 + 7] = f49;
        fArr[i4 + 8] = f47;
        fArr[i4 + 9] = f46;
        fArr[i4 + 10] = f41;
        fArr[i4 + 11] = f42;
        fArr[i4 + 12] = f49;
        fArr[i4 + 13] = f47;
        fArr[i4 + 14] = f23;
        fArr[i4 + 15] = f43;
        fArr[i4 + 16] = f44;
        fArr[i4 + 17] = f49;
        fArr[i4 + 18] = f48;
        fArr[i4 + 19] = f45;
        this.idx = i4 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void draw(TextureRegion textureRegion, float f4, float f5, Affine2 affine2) {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ُ"));
        }
        float[] fArr = this.vertices;
        Texture texture = textureRegion.texture;
        if (texture != this.lastTexture) {
            switchTexture(texture);
        } else if (this.idx == fArr.length) {
            flush();
        }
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
        float f16 = (f12 * f4) + f6;
        float f17 = (f14 * f4) + f7;
        float f18 = textureRegion.f8792u;
        float f19 = textureRegion.f8794v2;
        float f20 = textureRegion.u2;
        float f21 = textureRegion.f8793v;
        float f22 = this.colorPacked;
        int i4 = this.idx;
        fArr[i4] = f6;
        fArr[i4 + 1] = f7;
        fArr[i4 + 2] = f22;
        fArr[i4 + 3] = f18;
        fArr[i4 + 4] = f19;
        fArr[i4 + 5] = f9;
        fArr[i4 + 6] = f11;
        fArr[i4 + 7] = f22;
        fArr[i4 + 8] = f18;
        fArr[i4 + 9] = f21;
        fArr[i4 + 10] = f13;
        fArr[i4 + 11] = f15;
        fArr[i4 + 12] = f22;
        fArr[i4 + 13] = f20;
        fArr[i4 + 14] = f21;
        fArr[i4 + 15] = f16;
        fArr[i4 + 16] = f17;
        fArr[i4 + 17] = f22;
        fArr[i4 + 18] = f20;
        fArr[i4 + 19] = f19;
        this.idx = i4 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void enableBlending() {
        if (this.blendingDisabled) {
            flush();
            this.blendingDisabled = false;
        }
    }

    @Override // com.badlogic.gdx.graphics.g2d.Batch
    public void end() {
        if (!this.drawing) {
            throw new IllegalStateException(Application.s("ِ"));
        }
        if (this.idx > 0) {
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
        int i4 = this.idx;
        if (i4 == 0) {
            return;
        }
        this.renderCalls++;
        this.totalRenderCalls++;
        int i5 = i4 / 20;
        if (i5 > this.maxSpritesInBatch) {
            this.maxSpritesInBatch = i5;
        }
        int i6 = i5 * 6;
        this.lastTexture.bind();
        Mesh mesh = this.mesh;
        mesh.setVertices(this.vertices, 0, this.idx);
        if (this.currentDataType == Mesh.VertexDataType.VertexArray) {
            ShortBuffer indicesBuffer = mesh.getIndicesBuffer(true);
            indicesBuffer.position(0);
            indicesBuffer.limit(i6);
        }
        if (this.blendingDisabled) {
            Gdx.gl.glDisable(GL20.GL_BLEND);
        } else {
            Gdx.gl.glEnable(GL20.GL_BLEND);
            int i7 = this.blendSrcFunc;
            if (i7 != -1) {
                Gdx.gl.glBlendFuncSeparate(i7, this.blendDstFunc, this.blendSrcFuncAlpha, this.blendDstFuncAlpha);
            }
        }
        ShaderProgram shaderProgram = this.customShader;
        if (shaderProgram == null) {
            shaderProgram = this.shader;
        }
        mesh.render(shaderProgram, 4, 0, i6);
        this.idx = 0;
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
        if (shaderProgram == this.customShader) {
            return;
        }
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
        String s4 = Application.s("ّ");
        String s5 = Application.s("ْ");
        if (shaderProgram != null) {
            shaderProgram.setUniformMatrix(s5, this.combinedMatrix);
            this.customShader.setUniformi(s4, 0);
        } else {
            this.shader.setUniformMatrix(s5, this.combinedMatrix);
            this.shader.setUniformi(s4, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void switchTexture(Texture texture) {
        flush();
        this.lastTexture = texture;
        this.invTexWidth = 1.0f / texture.getWidth();
        this.invTexHeight = 1.0f / texture.getHeight();
    }
}
