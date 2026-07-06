package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Texture;
import com.google.android.play.core.common.Application;
import java.lang.reflect.Array;

/* loaded from: classes.dex */
public class TextureRegion {
    int regionHeight;
    int regionWidth;
    Texture texture;

    /* renamed from: u, reason: collision with root package name */
    float f8792u;
    float u2;

    /* renamed from: v, reason: collision with root package name */
    float f8793v;

    /* renamed from: v2, reason: collision with root package name */
    float f8794v2;

    public TextureRegion() {
    }

    public TextureRegion(Texture texture) {
        if (texture == null) {
            throw new IllegalArgumentException(Application.s("ڙ"));
        }
        this.texture = texture;
        setRegion(0, 0, texture.getWidth(), texture.getHeight());
    }

    public TextureRegion(Texture texture, float f4, float f5, float f6, float f7) {
        this.texture = texture;
        setRegion(f4, f5, f6, f7);
    }

    public TextureRegion(Texture texture, int i4, int i5) {
        this.texture = texture;
        setRegion(0, 0, i4, i5);
    }

    public TextureRegion(Texture texture, int i4, int i5, int i6, int i7) {
        this.texture = texture;
        setRegion(i4, i5, i6, i7);
    }

    public TextureRegion(TextureRegion textureRegion) {
        setRegion(textureRegion);
    }

    public TextureRegion(TextureRegion textureRegion, int i4, int i5, int i6, int i7) {
        setRegion(textureRegion, i4, i5, i6, i7);
    }

    public static TextureRegion[][] split(Texture texture, int i4, int i5) {
        return new TextureRegion(texture).split(i4, i5);
    }

    public void flip(boolean z4, boolean z5) {
        if (z4) {
            float f4 = this.f8792u;
            this.f8792u = this.u2;
            this.u2 = f4;
        }
        if (z5) {
            float f5 = this.f8793v;
            this.f8793v = this.f8794v2;
            this.f8794v2 = f5;
        }
    }

    public int getRegionHeight() {
        return this.regionHeight;
    }

    public int getRegionWidth() {
        return this.regionWidth;
    }

    public int getRegionX() {
        return Math.round(this.f8792u * this.texture.getWidth());
    }

    public int getRegionY() {
        return Math.round(this.f8793v * this.texture.getHeight());
    }

    public Texture getTexture() {
        return this.texture;
    }

    public float getU() {
        return this.f8792u;
    }

    public float getU2() {
        return this.u2;
    }

    public float getV() {
        return this.f8793v;
    }

    public float getV2() {
        return this.f8794v2;
    }

    public boolean isFlipX() {
        return this.f8792u > this.u2;
    }

    public boolean isFlipY() {
        return this.f8793v > this.f8794v2;
    }

    public void scroll(float f4, float f5) {
        if (f4 != 0.0f) {
            float width = (this.u2 - this.f8792u) * this.texture.getWidth();
            float f6 = (this.f8792u + f4) % 1.0f;
            this.f8792u = f6;
            this.u2 = f6 + (width / this.texture.getWidth());
        }
        if (f5 != 0.0f) {
            float height = (this.f8794v2 - this.f8793v) * this.texture.getHeight();
            float f7 = (this.f8793v + f5) % 1.0f;
            this.f8793v = f7;
            this.f8794v2 = f7 + (height / this.texture.getHeight());
        }
    }

    public void setRegion(float f4, float f5, float f6, float f7) {
        int width = this.texture.getWidth();
        int height = this.texture.getHeight();
        float f8 = width;
        this.regionWidth = Math.round(Math.abs(f6 - f4) * f8);
        float f9 = height;
        int round = Math.round(Math.abs(f7 - f5) * f9);
        this.regionHeight = round;
        if (this.regionWidth == 1 && round == 1) {
            float f10 = 0.25f / f8;
            f4 += f10;
            f6 -= f10;
            float f11 = 0.25f / f9;
            f5 += f11;
            f7 -= f11;
        }
        this.f8792u = f4;
        this.f8793v = f5;
        this.u2 = f6;
        this.f8794v2 = f7;
    }

    public void setRegion(int i4, int i5, int i6, int i7) {
        float width = 1.0f / this.texture.getWidth();
        float height = 1.0f / this.texture.getHeight();
        setRegion(i4 * width, i5 * height, (i4 + i6) * width, (i5 + i7) * height);
        this.regionWidth = Math.abs(i6);
        this.regionHeight = Math.abs(i7);
    }

    public void setRegion(Texture texture) {
        this.texture = texture;
        setRegion(0, 0, texture.getWidth(), texture.getHeight());
    }

    public void setRegion(TextureRegion textureRegion) {
        this.texture = textureRegion.texture;
        setRegion(textureRegion.f8792u, textureRegion.f8793v, textureRegion.u2, textureRegion.f8794v2);
    }

    public void setRegion(TextureRegion textureRegion, int i4, int i5, int i6, int i7) {
        this.texture = textureRegion.texture;
        setRegion(textureRegion.getRegionX() + i4, textureRegion.getRegionY() + i5, i6, i7);
    }

    public void setRegionHeight(int i4) {
        if (isFlipY()) {
            setV(this.f8794v2 + (i4 / this.texture.getHeight()));
        } else {
            setV2(this.f8793v + (i4 / this.texture.getHeight()));
        }
    }

    public void setRegionWidth(int i4) {
        if (isFlipX()) {
            setU(this.u2 + (i4 / this.texture.getWidth()));
        } else {
            setU2(this.f8792u + (i4 / this.texture.getWidth()));
        }
    }

    public void setRegionX(int i4) {
        setU(i4 / this.texture.getWidth());
    }

    public void setRegionY(int i4) {
        setV(i4 / this.texture.getHeight());
    }

    public void setTexture(Texture texture) {
        this.texture = texture;
    }

    public void setU(float f4) {
        this.f8792u = f4;
        this.regionWidth = Math.round(Math.abs(this.u2 - f4) * this.texture.getWidth());
    }

    public void setU2(float f4) {
        this.u2 = f4;
        this.regionWidth = Math.round(Math.abs(f4 - this.f8792u) * this.texture.getWidth());
    }

    public void setV(float f4) {
        this.f8793v = f4;
        this.regionHeight = Math.round(Math.abs(this.f8794v2 - f4) * this.texture.getHeight());
    }

    public void setV2(float f4) {
        this.f8794v2 = f4;
        this.regionHeight = Math.round(Math.abs(f4 - this.f8793v) * this.texture.getHeight());
    }

    public TextureRegion[][] split(int i4, int i5) {
        int regionX = getRegionX();
        int regionY = getRegionY();
        int i6 = this.regionWidth;
        int i7 = this.regionHeight / i5;
        int i8 = i6 / i4;
        TextureRegion[][] textureRegionArr = (TextureRegion[][]) Array.newInstance((Class<?>) TextureRegion.class, i7, i8);
        int i9 = 0;
        while (i9 < i7) {
            int i10 = regionX;
            int i11 = 0;
            while (i11 < i8) {
                textureRegionArr[i9][i11] = new TextureRegion(this.texture, i10, regionY, i4, i5);
                i11++;
                i10 += i4;
            }
            i9++;
            regionY += i5;
        }
        return textureRegionArr;
    }
}
