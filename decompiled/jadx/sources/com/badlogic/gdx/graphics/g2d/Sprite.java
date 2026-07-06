package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class Sprite extends TextureRegion {
    static final int SPRITE_SIZE = 20;
    static final int VERTEX_SIZE = 5;
    private Rectangle bounds;
    private final Color color;
    private boolean dirty;
    float height;
    private float originX;
    private float originY;
    private float packedColor;
    private float rotation;
    private float scaleX;
    private float scaleY;
    final float[] vertices;
    float width;

    /* renamed from: x, reason: collision with root package name */
    private float f8790x;

    /* renamed from: y, reason: collision with root package name */
    private float f8791y;

    public Sprite() {
        this.vertices = new float[20];
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.packedColor = Color.WHITE_FLOAT_BITS;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        setColor(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public Sprite(Texture texture) {
        this(texture, 0, 0, texture.getWidth(), texture.getHeight());
    }

    public Sprite(Texture texture, int i4, int i5) {
        this(texture, 0, 0, i4, i5);
    }

    public Sprite(Texture texture, int i4, int i5, int i6, int i7) {
        this.vertices = new float[20];
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.packedColor = Color.WHITE_FLOAT_BITS;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        if (texture == null) {
            throw new IllegalArgumentException(Application.s("ښ"));
        }
        this.texture = texture;
        setRegion(i4, i5, i6, i7);
        setColor(1.0f, 1.0f, 1.0f, 1.0f);
        setSize(Math.abs(i6), Math.abs(i7));
        setOrigin(this.width / 2.0f, this.height / 2.0f);
    }

    public Sprite(Sprite sprite) {
        this.vertices = new float[20];
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.packedColor = Color.WHITE_FLOAT_BITS;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        set(sprite);
    }

    public Sprite(TextureRegion textureRegion) {
        this.vertices = new float[20];
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.packedColor = Color.WHITE_FLOAT_BITS;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        setRegion(textureRegion);
        setColor(1.0f, 1.0f, 1.0f, 1.0f);
        setSize(textureRegion.getRegionWidth(), textureRegion.getRegionHeight());
        setOrigin(this.width / 2.0f, this.height / 2.0f);
    }

    public Sprite(TextureRegion textureRegion, int i4, int i5, int i6, int i7) {
        this.vertices = new float[20];
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.packedColor = Color.WHITE_FLOAT_BITS;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        setRegion(textureRegion, i4, i5, i6, i7);
        setColor(1.0f, 1.0f, 1.0f, 1.0f);
        setSize(Math.abs(i6), Math.abs(i7));
        setOrigin(this.width / 2.0f, this.height / 2.0f);
    }

    public void draw(Batch batch) {
        batch.draw(this.texture, getVertices(), 0, 20);
    }

    public void draw(Batch batch, float f4) {
        float f5 = getColor().a;
        setAlpha(f4 * f5);
        draw(batch);
        setAlpha(f5);
    }

    @Override // com.badlogic.gdx.graphics.g2d.TextureRegion
    public void flip(boolean z4, boolean z5) {
        super.flip(z4, z5);
        float[] fArr = this.vertices;
        if (z4) {
            float f4 = fArr[3];
            fArr[3] = fArr[13];
            fArr[13] = f4;
            float f5 = fArr[8];
            fArr[8] = fArr[18];
            fArr[18] = f5;
        }
        if (z5) {
            float f6 = fArr[4];
            fArr[4] = fArr[14];
            fArr[14] = f6;
            float f7 = fArr[9];
            fArr[9] = fArr[19];
            fArr[19] = f7;
        }
    }

    public Rectangle getBoundingRectangle() {
        float[] vertices = getVertices();
        float f4 = vertices[0];
        float f5 = vertices[1];
        float f6 = vertices[5];
        float f7 = f4 > f6 ? f6 : f4;
        float f8 = vertices[10];
        if (f7 > f8) {
            f7 = f8;
        }
        float f9 = vertices[15];
        if (f7 > f9) {
            f7 = f9;
        }
        if (f4 < f6) {
            f4 = f6;
        }
        if (f4 >= f8) {
            f8 = f4;
        }
        if (f8 >= f9) {
            f9 = f8;
        }
        float f10 = vertices[6];
        float f11 = f5 > f10 ? f10 : f5;
        float f12 = vertices[11];
        if (f11 > f12) {
            f11 = f12;
        }
        float f13 = vertices[16];
        if (f11 > f13) {
            f11 = f13;
        }
        if (f5 < f10) {
            f5 = f10;
        }
        if (f5 >= f12) {
            f12 = f5;
        }
        if (f12 >= f13) {
            f13 = f12;
        }
        if (this.bounds == null) {
            this.bounds = new Rectangle();
        }
        Rectangle rectangle = this.bounds;
        rectangle.f8836x = f7;
        rectangle.f8837y = f11;
        rectangle.width = f9 - f7;
        rectangle.height = f13 - f11;
        return rectangle;
    }

    public Color getColor() {
        return this.color;
    }

    public float getHeight() {
        return this.height;
    }

    public float getOriginX() {
        return this.originX;
    }

    public float getOriginY() {
        return this.originY;
    }

    public float getPackedColor() {
        return this.packedColor;
    }

    public float getRotation() {
        return this.rotation;
    }

    public float getScaleX() {
        return this.scaleX;
    }

    public float getScaleY() {
        return this.scaleY;
    }

    public float[] getVertices() {
        if (this.dirty) {
            this.dirty = false;
            float[] fArr = this.vertices;
            float f4 = -this.originX;
            float f5 = -this.originY;
            float f6 = this.width + f4;
            float f7 = this.height + f5;
            float f8 = this.f8790x - f4;
            float f9 = this.f8791y - f5;
            float f10 = this.scaleX;
            if (f10 != 1.0f || this.scaleY != 1.0f) {
                f4 *= f10;
                float f11 = this.scaleY;
                f5 *= f11;
                f6 *= f10;
                f7 *= f11;
            }
            float f12 = this.rotation;
            if (f12 != 0.0f) {
                float cosDeg = MathUtils.cosDeg(f12);
                float sinDeg = MathUtils.sinDeg(this.rotation);
                float f13 = f4 * cosDeg;
                float f14 = f4 * sinDeg;
                float f15 = f5 * cosDeg;
                float f16 = f6 * cosDeg;
                float f17 = cosDeg * f7;
                float f18 = f7 * sinDeg;
                float f19 = (f13 - (f5 * sinDeg)) + f8;
                float f20 = f15 + f14 + f9;
                fArr[0] = f19;
                fArr[1] = f20;
                float f21 = (f13 - f18) + f8;
                float f22 = f14 + f17 + f9;
                fArr[5] = f21;
                fArr[6] = f22;
                float f23 = (f16 - f18) + f8;
                float f24 = f17 + (f6 * sinDeg) + f9;
                fArr[10] = f23;
                fArr[11] = f24;
                fArr[15] = f19 + (f23 - f21);
                fArr[16] = f24 - (f22 - f20);
            } else {
                float f25 = f4 + f8;
                float f26 = f5 + f9;
                float f27 = f6 + f8;
                float f28 = f7 + f9;
                fArr[0] = f25;
                fArr[1] = f26;
                fArr[5] = f25;
                fArr[6] = f28;
                fArr[10] = f27;
                fArr[11] = f28;
                fArr[15] = f27;
                fArr[16] = f26;
            }
        }
        return this.vertices;
    }

    public float getWidth() {
        return this.width;
    }

    public float getX() {
        return this.f8790x;
    }

    public float getY() {
        return this.f8791y;
    }

    public void rotate(float f4) {
        if (f4 == 0.0f) {
            return;
        }
        this.rotation += f4;
        this.dirty = true;
    }

    public void rotate90(boolean z4) {
        float[] fArr = this.vertices;
        if (z4) {
            float f4 = fArr[4];
            fArr[4] = fArr[19];
            fArr[19] = fArr[14];
            fArr[14] = fArr[9];
            fArr[9] = f4;
            float f5 = fArr[3];
            fArr[3] = fArr[18];
            fArr[18] = fArr[13];
            fArr[13] = fArr[8];
            fArr[8] = f5;
            return;
        }
        float f6 = fArr[4];
        fArr[4] = fArr[9];
        fArr[9] = fArr[14];
        fArr[14] = fArr[19];
        fArr[19] = f6;
        float f7 = fArr[3];
        fArr[3] = fArr[8];
        fArr[8] = fArr[13];
        fArr[13] = fArr[18];
        fArr[18] = f7;
    }

    public void scale(float f4) {
        this.scaleX += f4;
        this.scaleY += f4;
        this.dirty = true;
    }

    @Override // com.badlogic.gdx.graphics.g2d.TextureRegion
    public void scroll(float f4, float f5) {
        float[] fArr = this.vertices;
        if (f4 != 0.0f) {
            float f6 = (fArr[3] + f4) % 1.0f;
            float width = (this.width / this.texture.getWidth()) + f6;
            this.f8792u = f6;
            this.u2 = width;
            fArr[3] = f6;
            fArr[8] = f6;
            fArr[13] = width;
            fArr[18] = width;
        }
        if (f5 != 0.0f) {
            float f7 = (fArr[9] + f5) % 1.0f;
            float height = (this.height / this.texture.getHeight()) + f7;
            this.f8793v = f7;
            this.f8794v2 = height;
            fArr[4] = height;
            fArr[9] = f7;
            fArr[14] = f7;
            fArr[19] = height;
        }
    }

    public void set(Sprite sprite) {
        if (sprite == null) {
            throw new IllegalArgumentException(Application.s("ڛ"));
        }
        System.arraycopy(sprite.vertices, 0, this.vertices, 0, 20);
        this.texture = sprite.texture;
        this.f8792u = sprite.f8792u;
        this.f8793v = sprite.f8793v;
        this.u2 = sprite.u2;
        this.f8794v2 = sprite.f8794v2;
        this.f8790x = sprite.f8790x;
        this.f8791y = sprite.f8791y;
        this.width = sprite.width;
        this.height = sprite.height;
        this.regionWidth = sprite.regionWidth;
        this.regionHeight = sprite.regionHeight;
        this.originX = sprite.originX;
        this.originY = sprite.originY;
        this.rotation = sprite.rotation;
        this.scaleX = sprite.scaleX;
        this.scaleY = sprite.scaleY;
        this.color.set(sprite.color);
        this.dirty = sprite.dirty;
    }

    public void setAlpha(float f4) {
        Color color = this.color;
        if (color.a != f4) {
            color.a = f4;
            float floatBits = color.toFloatBits();
            this.packedColor = floatBits;
            float[] fArr = this.vertices;
            fArr[2] = floatBits;
            fArr[7] = floatBits;
            fArr[12] = floatBits;
            fArr[17] = floatBits;
        }
    }

    public void setBounds(float f4, float f5, float f6, float f7) {
        this.f8790x = f4;
        this.f8791y = f5;
        this.width = f6;
        this.height = f7;
        if (this.dirty) {
            return;
        }
        if (this.rotation != 0.0f || this.scaleX != 1.0f || this.scaleY != 1.0f) {
            this.dirty = true;
            return;
        }
        float f8 = f6 + f4;
        float f9 = f7 + f5;
        float[] fArr = this.vertices;
        fArr[0] = f4;
        fArr[1] = f5;
        fArr[5] = f4;
        fArr[6] = f9;
        fArr[10] = f8;
        fArr[11] = f9;
        fArr[15] = f8;
        fArr[16] = f5;
    }

    public void setCenter(float f4, float f5) {
        setPosition(f4 - (this.width / 2.0f), f5 - (this.height / 2.0f));
    }

    public void setCenterX(float f4) {
        setX(f4 - (this.width / 2.0f));
    }

    public void setCenterY(float f4) {
        setY(f4 - (this.height / 2.0f));
    }

    public void setColor(float f4, float f5, float f6, float f7) {
        this.color.set(f4, f5, f6, f7);
        float floatBits = this.color.toFloatBits();
        this.packedColor = floatBits;
        float[] fArr = this.vertices;
        fArr[2] = floatBits;
        fArr[7] = floatBits;
        fArr[12] = floatBits;
        fArr[17] = floatBits;
    }

    public void setColor(Color color) {
        this.color.set(color);
        float floatBits = color.toFloatBits();
        this.packedColor = floatBits;
        float[] fArr = this.vertices;
        fArr[2] = floatBits;
        fArr[7] = floatBits;
        fArr[12] = floatBits;
        fArr[17] = floatBits;
    }

    public void setFlip(boolean z4, boolean z5) {
        flip(isFlipX() != z4, isFlipY() != z5);
    }

    public void setOrigin(float f4, float f5) {
        this.originX = f4;
        this.originY = f5;
        this.dirty = true;
    }

    public void setOriginBasedPosition(float f4, float f5) {
        setPosition(f4 - this.originX, f5 - this.originY);
    }

    public void setOriginCenter() {
        this.originX = this.width / 2.0f;
        this.originY = this.height / 2.0f;
        this.dirty = true;
    }

    public void setPackedColor(float f4) {
        float f5 = this.packedColor;
        if (f4 != f5 || (f4 == 0.0f && f5 == 0.0f && Float.floatToIntBits(f4) != Float.floatToIntBits(this.packedColor))) {
            this.packedColor = f4;
            Color.abgr8888ToColor(this.color, f4);
            float[] fArr = this.vertices;
            fArr[2] = f4;
            fArr[7] = f4;
            fArr[12] = f4;
            fArr[17] = f4;
        }
    }

    public void setPosition(float f4, float f5) {
        this.f8790x = f4;
        this.f8791y = f5;
        if (this.dirty) {
            return;
        }
        if (this.rotation != 0.0f || this.scaleX != 1.0f || this.scaleY != 1.0f) {
            this.dirty = true;
            return;
        }
        float f6 = this.width + f4;
        float f7 = this.height + f5;
        float[] fArr = this.vertices;
        fArr[0] = f4;
        fArr[1] = f5;
        fArr[5] = f4;
        fArr[6] = f7;
        fArr[10] = f6;
        fArr[11] = f7;
        fArr[15] = f6;
        fArr[16] = f5;
    }

    @Override // com.badlogic.gdx.graphics.g2d.TextureRegion
    public void setRegion(float f4, float f5, float f6, float f7) {
        super.setRegion(f4, f5, f6, f7);
        float[] fArr = this.vertices;
        fArr[3] = f4;
        fArr[4] = f7;
        fArr[8] = f4;
        fArr[9] = f5;
        fArr[13] = f6;
        fArr[14] = f5;
        fArr[18] = f6;
        fArr[19] = f7;
    }

    public void setRotation(float f4) {
        this.rotation = f4;
        this.dirty = true;
    }

    public void setScale(float f4) {
        this.scaleX = f4;
        this.scaleY = f4;
        this.dirty = true;
    }

    public void setScale(float f4, float f5) {
        this.scaleX = f4;
        this.scaleY = f5;
        this.dirty = true;
    }

    public void setSize(float f4, float f5) {
        this.width = f4;
        this.height = f5;
        if (this.dirty) {
            return;
        }
        if (this.rotation != 0.0f || this.scaleX != 1.0f || this.scaleY != 1.0f) {
            this.dirty = true;
            return;
        }
        float f6 = this.f8790x;
        float f7 = f4 + f6;
        float f8 = this.f8791y;
        float f9 = f5 + f8;
        float[] fArr = this.vertices;
        fArr[0] = f6;
        fArr[1] = f8;
        fArr[5] = f6;
        fArr[6] = f9;
        fArr[10] = f7;
        fArr[11] = f9;
        fArr[15] = f7;
        fArr[16] = f8;
    }

    @Override // com.badlogic.gdx.graphics.g2d.TextureRegion
    public void setU(float f4) {
        super.setU(f4);
        float[] fArr = this.vertices;
        fArr[3] = f4;
        fArr[8] = f4;
    }

    @Override // com.badlogic.gdx.graphics.g2d.TextureRegion
    public void setU2(float f4) {
        super.setU2(f4);
        float[] fArr = this.vertices;
        fArr[13] = f4;
        fArr[18] = f4;
    }

    @Override // com.badlogic.gdx.graphics.g2d.TextureRegion
    public void setV(float f4) {
        super.setV(f4);
        float[] fArr = this.vertices;
        fArr[9] = f4;
        fArr[14] = f4;
    }

    @Override // com.badlogic.gdx.graphics.g2d.TextureRegion
    public void setV2(float f4) {
        super.setV2(f4);
        float[] fArr = this.vertices;
        fArr[4] = f4;
        fArr[19] = f4;
    }

    public void setX(float f4) {
        this.f8790x = f4;
        if (this.dirty) {
            return;
        }
        if (this.rotation != 0.0f || this.scaleX != 1.0f || this.scaleY != 1.0f) {
            this.dirty = true;
            return;
        }
        float f5 = this.width + f4;
        float[] fArr = this.vertices;
        fArr[0] = f4;
        fArr[5] = f4;
        fArr[10] = f5;
        fArr[15] = f5;
    }

    public void setY(float f4) {
        this.f8791y = f4;
        if (this.dirty) {
            return;
        }
        if (this.rotation != 0.0f || this.scaleX != 1.0f || this.scaleY != 1.0f) {
            this.dirty = true;
            return;
        }
        float f5 = this.height + f4;
        float[] fArr = this.vertices;
        fArr[1] = f4;
        fArr[6] = f5;
        fArr[11] = f5;
        fArr[16] = f4;
    }

    public void translate(float f4, float f5) {
        this.f8790x += f4;
        this.f8791y += f5;
        if (this.dirty) {
            return;
        }
        if (this.rotation != 0.0f || this.scaleX != 1.0f || this.scaleY != 1.0f) {
            this.dirty = true;
            return;
        }
        float[] fArr = this.vertices;
        fArr[0] = fArr[0] + f4;
        fArr[1] = fArr[1] + f5;
        fArr[5] = fArr[5] + f4;
        fArr[6] = fArr[6] + f5;
        fArr[10] = fArr[10] + f4;
        fArr[11] = fArr[11] + f5;
        fArr[15] = fArr[15] + f4;
        fArr[16] = fArr[16] + f5;
    }

    public void translateX(float f4) {
        this.f8790x += f4;
        if (this.dirty) {
            return;
        }
        if (this.rotation != 0.0f || this.scaleX != 1.0f || this.scaleY != 1.0f) {
            this.dirty = true;
            return;
        }
        float[] fArr = this.vertices;
        fArr[0] = fArr[0] + f4;
        fArr[5] = fArr[5] + f4;
        fArr[10] = fArr[10] + f4;
        fArr[15] = fArr[15] + f4;
    }

    public void translateY(float f4) {
        this.f8791y += f4;
        if (this.dirty) {
            return;
        }
        if (this.rotation != 0.0f || this.scaleX != 1.0f || this.scaleY != 1.0f) {
            this.dirty = true;
            return;
        }
        float[] fArr = this.vertices;
        fArr[1] = fArr[1] + f4;
        fArr[6] = fArr[6] + f4;
        fArr[11] = fArr[11] + f4;
        fArr[16] = fArr[16] + f4;
    }
}
