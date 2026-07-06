package com.badlogic.gdx.graphics.g3d.decals;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.NumberUtils;

/* loaded from: classes.dex */
public class Decal {
    public static final int C1 = 3;
    public static final int C2 = 9;
    public static final int C3 = 15;
    public static final int C4 = 21;
    public static final int SIZE = 24;
    public static final int U1 = 4;
    public static final int U2 = 10;
    public static final int U3 = 16;
    public static final int U4 = 22;
    public static final int V1 = 5;
    public static final int V2 = 11;
    public static final int V3 = 17;
    public static final int V4 = 23;
    private static final int VERTEX_SIZE = 6;
    public static final int X1 = 0;
    public static final int X2 = 6;
    public static final int X3 = 12;
    public static final int X4 = 18;
    public static final int Y1 = 1;
    public static final int Y2 = 7;
    public static final int Y3 = 13;
    public static final int Y4 = 19;
    public static final int Z1 = 2;
    public static final int Z2 = 8;
    public static final int Z3 = 14;
    public static final int Z4 = 20;
    protected Color color;
    protected Vector2 dimensions;
    protected DecalMaterial material;
    protected Vector3 position;
    protected Quaternion rotation;
    protected Vector2 scale;
    public Vector2 transformationOffset;
    protected boolean updated;
    public int value;
    protected float[] vertices;
    private static Vector3 tmp = new Vector3();
    private static Vector3 tmp2 = new Vector3();
    static final Vector3 dir = new Vector3();
    protected static Quaternion rotator = new Quaternion(0.0f, 0.0f, 0.0f, 0.0f);

    public Decal() {
        this.vertices = new float[24];
        this.position = new Vector3();
        this.rotation = new Quaternion();
        this.scale = new Vector2(1.0f, 1.0f);
        this.color = new Color();
        this.transformationOffset = null;
        this.dimensions = new Vector2();
        this.updated = false;
        this.material = new DecalMaterial();
    }

    public Decal(DecalMaterial decalMaterial) {
        this.vertices = new float[24];
        this.position = new Vector3();
        this.rotation = new Quaternion();
        this.scale = new Vector2(1.0f, 1.0f);
        this.color = new Color();
        this.transformationOffset = null;
        this.dimensions = new Vector2();
        this.updated = false;
        this.material = decalMaterial;
    }

    public static Decal newDecal(float f4, float f5, TextureRegion textureRegion) {
        return newDecal(f4, f5, textureRegion, -1, -1);
    }

    public static Decal newDecal(float f4, float f5, TextureRegion textureRegion, int i4, int i5) {
        Decal decal = new Decal();
        decal.setTextureRegion(textureRegion);
        decal.setBlending(i4, i5);
        Vector2 vector2 = decal.dimensions;
        vector2.f8838x = f4;
        vector2.f8839y = f5;
        decal.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        return decal;
    }

    public static Decal newDecal(float f4, float f5, TextureRegion textureRegion, int i4, int i5, DecalMaterial decalMaterial) {
        Decal decal = new Decal(decalMaterial);
        decal.setTextureRegion(textureRegion);
        decal.setBlending(i4, i5);
        Vector2 vector2 = decal.dimensions;
        vector2.f8838x = f4;
        vector2.f8839y = f5;
        decal.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        return decal;
    }

    public static Decal newDecal(float f4, float f5, TextureRegion textureRegion, boolean z4) {
        return newDecal(f4, f5, textureRegion, z4 ? GL20.GL_SRC_ALPHA : -1, z4 ? GL20.GL_ONE_MINUS_SRC_ALPHA : -1);
    }

    public static Decal newDecal(TextureRegion textureRegion) {
        return newDecal(textureRegion.getRegionWidth(), textureRegion.getRegionHeight(), textureRegion, -1, -1);
    }

    public static Decal newDecal(TextureRegion textureRegion, boolean z4) {
        return newDecal(textureRegion.getRegionWidth(), textureRegion.getRegionHeight(), textureRegion, z4 ? GL20.GL_SRC_ALPHA : -1, z4 ? GL20.GL_ONE_MINUS_SRC_ALPHA : -1);
    }

    public Color getColor() {
        return this.color;
    }

    public float getHeight() {
        return this.dimensions.f8839y;
    }

    public DecalMaterial getMaterial() {
        return this.material;
    }

    public Vector3 getPosition() {
        return this.position;
    }

    public Quaternion getRotation() {
        return this.rotation;
    }

    public float getScaleX() {
        return this.scale.f8838x;
    }

    public float getScaleY() {
        return this.scale.f8839y;
    }

    public TextureRegion getTextureRegion() {
        return this.material.textureRegion;
    }

    public float[] getVertices() {
        update();
        return this.vertices;
    }

    public float getWidth() {
        return this.dimensions.f8838x;
    }

    public float getX() {
        return this.position.f8840x;
    }

    public float getY() {
        return this.position.f8841y;
    }

    public float getZ() {
        return this.position.f8842z;
    }

    public void lookAt(Vector3 vector3, Vector3 vector32) {
        Vector3 vector33 = dir;
        vector33.set(vector3).sub(this.position).nor();
        setRotation(vector33, vector32);
    }

    protected void resetVertices() {
        Vector2 vector2 = this.dimensions;
        float f4 = vector2.f8838x;
        float f5 = (-f4) / 2.0f;
        float f6 = f4 + f5;
        float f7 = vector2.f8839y;
        float f8 = f7 / 2.0f;
        float f9 = f8 - f7;
        float[] fArr = this.vertices;
        fArr[0] = f5;
        fArr[1] = f8;
        fArr[2] = 0.0f;
        fArr[6] = f6;
        fArr[7] = f8;
        fArr[8] = 0.0f;
        fArr[12] = f5;
        fArr[13] = f9;
        fArr[14] = 0.0f;
        fArr[18] = f6;
        fArr[19] = f9;
        fArr[20] = 0.0f;
        this.updated = false;
    }

    public void rotateX(float f4) {
        rotator.set(Vector3.X, f4);
        this.rotation.mul(rotator);
        this.updated = false;
    }

    public void rotateY(float f4) {
        rotator.set(Vector3.Y, f4);
        this.rotation.mul(rotator);
        this.updated = false;
    }

    public void rotateZ(float f4) {
        rotator.set(Vector3.Z, f4);
        this.rotation.mul(rotator);
        this.updated = false;
    }

    public void setBlending(int i4, int i5) {
        DecalMaterial decalMaterial = this.material;
        decalMaterial.srcBlendFactor = i4;
        decalMaterial.dstBlendFactor = i5;
    }

    public void setColor(float f4, float f5, float f6, float f7) {
        this.color.set(f4, f5, f6, f7);
        int i4 = ((int) (f5 * 255.0f)) << 8;
        int i5 = (int) (f4 * 255.0f);
        float intToFloatColor = NumberUtils.intToFloatColor(i5 | i4 | (((int) (f6 * 255.0f)) << 16) | (((int) (f7 * 255.0f)) << 24));
        float[] fArr = this.vertices;
        fArr[3] = intToFloatColor;
        fArr[9] = intToFloatColor;
        fArr[15] = intToFloatColor;
        fArr[21] = intToFloatColor;
    }

    public void setColor(Color color) {
        this.color.set(color);
        float floatBits = color.toFloatBits();
        float[] fArr = this.vertices;
        fArr[3] = floatBits;
        fArr[9] = floatBits;
        fArr[15] = floatBits;
        fArr[21] = floatBits;
    }

    public void setDimensions(float f4, float f5) {
        this.dimensions.set(f4, f5);
        this.updated = false;
    }

    public void setHeight(float f4) {
        this.dimensions.f8839y = f4;
        this.updated = false;
    }

    public void setMaterial(DecalMaterial decalMaterial) {
        this.material = decalMaterial;
    }

    public void setPackedColor(float f4) {
        Color.abgr8888ToColor(this.color, f4);
        float[] fArr = this.vertices;
        fArr[3] = f4;
        fArr[9] = f4;
        fArr[15] = f4;
        fArr[21] = f4;
    }

    public void setPosition(float f4, float f5, float f6) {
        this.position.set(f4, f5, f6);
        this.updated = false;
    }

    public void setPosition(Vector3 vector3) {
        this.position.set(vector3);
        this.updated = false;
    }

    public void setRotation(float f4, float f5, float f6) {
        this.rotation.setEulerAngles(f4, f5, f6);
        this.updated = false;
    }

    public void setRotation(Quaternion quaternion) {
        this.rotation.set(quaternion);
        this.updated = false;
    }

    public void setRotation(Vector3 vector3, Vector3 vector32) {
        tmp.set(vector32).crs(vector3).nor();
        tmp2.set(vector3).crs(tmp).nor();
        Quaternion quaternion = this.rotation;
        Vector3 vector33 = tmp;
        float f4 = vector33.f8840x;
        Vector3 vector34 = tmp2;
        quaternion.setFromAxes(f4, vector34.f8840x, vector3.f8840x, vector33.f8841y, vector34.f8841y, vector3.f8841y, vector33.f8842z, vector34.f8842z, vector3.f8842z);
        this.updated = false;
    }

    public void setRotationX(float f4) {
        this.rotation.set(Vector3.X, f4);
        this.updated = false;
    }

    public void setRotationY(float f4) {
        this.rotation.set(Vector3.Y, f4);
        this.updated = false;
    }

    public void setRotationZ(float f4) {
        this.rotation.set(Vector3.Z, f4);
        this.updated = false;
    }

    public void setScale(float f4) {
        this.scale.set(f4, f4);
        this.updated = false;
    }

    public void setScale(float f4, float f5) {
        this.scale.set(f4, f5);
        this.updated = false;
    }

    public void setScaleX(float f4) {
        this.scale.f8838x = f4;
        this.updated = false;
    }

    public void setScaleY(float f4) {
        this.scale.f8839y = f4;
        this.updated = false;
    }

    public void setTextureRegion(TextureRegion textureRegion) {
        this.material.textureRegion = textureRegion;
        updateUVs();
    }

    public void setWidth(float f4) {
        this.dimensions.f8838x = f4;
        this.updated = false;
    }

    public void setX(float f4) {
        this.position.f8840x = f4;
        this.updated = false;
    }

    public void setY(float f4) {
        this.position.f8841y = f4;
        this.updated = false;
    }

    public void setZ(float f4) {
        this.position.f8842z = f4;
        this.updated = false;
    }

    protected void transformVertices() {
        float f4;
        float f5;
        Vector2 vector2 = this.transformationOffset;
        if (vector2 != null) {
            f4 = -vector2.f8838x;
            f5 = -vector2.f8839y;
        } else {
            f4 = 0.0f;
            f5 = 0.0f;
        }
        float[] fArr = this.vertices;
        float f6 = fArr[0] + f4;
        Vector2 vector22 = this.scale;
        float f7 = f6 * vector22.f8838x;
        float f8 = (fArr[1] + f5) * vector22.f8839y;
        float f9 = fArr[2];
        Quaternion quaternion = this.rotation;
        float f10 = quaternion.f8832w;
        float f11 = quaternion.f8834y;
        float f12 = quaternion.f8835z;
        fArr[0] = ((f10 * f7) + (f11 * f9)) - (f12 * f8);
        float f13 = quaternion.f8833x;
        fArr[1] = ((f10 * f8) + (f12 * f7)) - (f13 * f9);
        fArr[2] = ((f10 * f9) + (f13 * f8)) - (f11 * f7);
        float f14 = (((-f13) * f7) - (f11 * f8)) - (f12 * f9);
        quaternion.conjugate();
        float[] fArr2 = this.vertices;
        float f15 = fArr2[0];
        float f16 = fArr2[1];
        float f17 = fArr2[2];
        Quaternion quaternion2 = this.rotation;
        float f18 = quaternion2.f8833x;
        float f19 = quaternion2.f8832w;
        float f20 = quaternion2.f8835z;
        float f21 = quaternion2.f8834y;
        fArr2[0] = (((f14 * f18) + (f15 * f19)) + (f16 * f20)) - (f17 * f21);
        fArr2[1] = (((f14 * f21) + (f16 * f19)) + (f17 * f18)) - (f15 * f20);
        fArr2[2] = (((f14 * f20) + (f17 * f19)) + (f15 * f21)) - (f16 * f18);
        quaternion2.conjugate();
        float[] fArr3 = this.vertices;
        float f22 = fArr3[0];
        Vector3 vector3 = this.position;
        fArr3[0] = f22 + (vector3.f8840x - f4);
        fArr3[1] = fArr3[1] + (vector3.f8841y - f5);
        fArr3[2] = fArr3[2] + vector3.f8842z;
        float f23 = fArr3[6] + f4;
        Vector2 vector23 = this.scale;
        float f24 = f23 * vector23.f8838x;
        float f25 = (fArr3[7] + f5) * vector23.f8839y;
        float f26 = fArr3[8];
        Quaternion quaternion3 = this.rotation;
        float f27 = quaternion3.f8832w;
        float f28 = quaternion3.f8834y;
        float f29 = quaternion3.f8835z;
        fArr3[6] = ((f27 * f24) + (f28 * f26)) - (f29 * f25);
        float f30 = quaternion3.f8833x;
        fArr3[7] = ((f27 * f25) + (f29 * f24)) - (f30 * f26);
        fArr3[8] = ((f27 * f26) + (f30 * f25)) - (f28 * f24);
        float f31 = (((-f30) * f24) - (f28 * f25)) - (f29 * f26);
        quaternion3.conjugate();
        float[] fArr4 = this.vertices;
        float f32 = fArr4[6];
        float f33 = fArr4[7];
        float f34 = fArr4[8];
        Quaternion quaternion4 = this.rotation;
        float f35 = quaternion4.f8833x;
        float f36 = quaternion4.f8832w;
        float f37 = quaternion4.f8835z;
        float f38 = quaternion4.f8834y;
        fArr4[6] = (((f31 * f35) + (f32 * f36)) + (f33 * f37)) - (f34 * f38);
        fArr4[7] = (((f31 * f38) + (f33 * f36)) + (f34 * f35)) - (f32 * f37);
        fArr4[8] = (((f31 * f37) + (f34 * f36)) + (f32 * f38)) - (f33 * f35);
        quaternion4.conjugate();
        float[] fArr5 = this.vertices;
        float f39 = fArr5[6];
        Vector3 vector32 = this.position;
        fArr5[6] = f39 + (vector32.f8840x - f4);
        fArr5[7] = fArr5[7] + (vector32.f8841y - f5);
        fArr5[8] = fArr5[8] + vector32.f8842z;
        float f40 = fArr5[12] + f4;
        Vector2 vector24 = this.scale;
        float f41 = f40 * vector24.f8838x;
        float f42 = (fArr5[13] + f5) * vector24.f8839y;
        float f43 = fArr5[14];
        Quaternion quaternion5 = this.rotation;
        float f44 = quaternion5.f8832w;
        float f45 = quaternion5.f8834y;
        float f46 = quaternion5.f8835z;
        fArr5[12] = ((f44 * f41) + (f45 * f43)) - (f46 * f42);
        float f47 = quaternion5.f8833x;
        fArr5[13] = ((f44 * f42) + (f46 * f41)) - (f47 * f43);
        fArr5[14] = ((f44 * f43) + (f47 * f42)) - (f45 * f41);
        float f48 = (((-f47) * f41) - (f45 * f42)) - (f46 * f43);
        quaternion5.conjugate();
        float[] fArr6 = this.vertices;
        float f49 = fArr6[12];
        float f50 = fArr6[13];
        float f51 = fArr6[14];
        Quaternion quaternion6 = this.rotation;
        float f52 = quaternion6.f8833x;
        float f53 = quaternion6.f8832w;
        float f54 = quaternion6.f8835z;
        float f55 = quaternion6.f8834y;
        fArr6[12] = (((f48 * f52) + (f49 * f53)) + (f50 * f54)) - (f51 * f55);
        fArr6[13] = (((f48 * f55) + (f50 * f53)) + (f51 * f52)) - (f49 * f54);
        fArr6[14] = (((f48 * f54) + (f51 * f53)) + (f49 * f55)) - (f50 * f52);
        quaternion6.conjugate();
        float[] fArr7 = this.vertices;
        float f56 = fArr7[12];
        Vector3 vector33 = this.position;
        fArr7[12] = f56 + (vector33.f8840x - f4);
        fArr7[13] = fArr7[13] + (vector33.f8841y - f5);
        fArr7[14] = fArr7[14] + vector33.f8842z;
        float f57 = fArr7[18] + f4;
        Vector2 vector25 = this.scale;
        float f58 = f57 * vector25.f8838x;
        float f59 = (fArr7[19] + f5) * vector25.f8839y;
        float f60 = fArr7[20];
        Quaternion quaternion7 = this.rotation;
        float f61 = quaternion7.f8832w;
        float f62 = quaternion7.f8834y;
        float f63 = quaternion7.f8835z;
        fArr7[18] = ((f61 * f58) + (f62 * f60)) - (f63 * f59);
        float f64 = quaternion7.f8833x;
        fArr7[19] = ((f61 * f59) + (f63 * f58)) - (f64 * f60);
        fArr7[20] = ((f61 * f60) + (f64 * f59)) - (f62 * f58);
        float f65 = (((-f64) * f58) - (f62 * f59)) - (f63 * f60);
        quaternion7.conjugate();
        float[] fArr8 = this.vertices;
        float f66 = fArr8[18];
        float f67 = fArr8[19];
        float f68 = fArr8[20];
        Quaternion quaternion8 = this.rotation;
        float f69 = quaternion8.f8833x;
        float f70 = quaternion8.f8832w;
        float f71 = quaternion8.f8835z;
        float f72 = quaternion8.f8834y;
        fArr8[18] = (((f65 * f69) + (f66 * f70)) + (f67 * f71)) - (f68 * f72);
        fArr8[19] = (((f65 * f72) + (f67 * f70)) + (f68 * f69)) - (f66 * f71);
        fArr8[20] = (((f65 * f71) + (f68 * f70)) + (f66 * f72)) - (f67 * f69);
        quaternion8.conjugate();
        float[] fArr9 = this.vertices;
        float f73 = fArr9[18];
        Vector3 vector34 = this.position;
        fArr9[18] = f73 + (vector34.f8840x - f4);
        fArr9[19] = fArr9[19] + (vector34.f8841y - f5);
        fArr9[20] = fArr9[20] + vector34.f8842z;
        this.updated = true;
    }

    public void translate(float f4, float f5, float f6) {
        this.position.add(f4, f5, f6);
        this.updated = false;
    }

    public void translate(Vector3 vector3) {
        this.position.add(vector3);
        this.updated = false;
    }

    public void translateX(float f4) {
        this.position.f8840x += f4;
        this.updated = false;
    }

    public void translateY(float f4) {
        this.position.f8841y += f4;
        this.updated = false;
    }

    public void translateZ(float f4) {
        this.position.f8842z += f4;
        this.updated = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void update() {
        if (this.updated) {
            return;
        }
        resetVertices();
        transformVertices();
    }

    protected void updateUVs() {
        TextureRegion textureRegion = this.material.textureRegion;
        this.vertices[4] = textureRegion.getU();
        this.vertices[5] = textureRegion.getV();
        this.vertices[10] = textureRegion.getU2();
        this.vertices[11] = textureRegion.getV();
        this.vertices[16] = textureRegion.getU();
        this.vertices[17] = textureRegion.getV2();
        this.vertices[22] = textureRegion.getU2();
        this.vertices[23] = textureRegion.getV2();
    }
}
