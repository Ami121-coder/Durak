package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Align;

/* loaded from: classes.dex */
public class TiledDrawable extends TextureRegionDrawable {
    private int align;
    private final Color color;
    private float scale;

    public TiledDrawable() {
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.scale = 1.0f;
        this.align = 12;
    }

    public TiledDrawable(TextureRegion textureRegion) {
        super(textureRegion);
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.scale = 1.0f;
        this.align = 12;
    }

    public TiledDrawable(TextureRegionDrawable textureRegionDrawable) {
        super(textureRegionDrawable);
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.scale = 1.0f;
        this.align = 12;
    }

    public static void draw(Batch batch, TextureRegion textureRegion, float f4, float f5, float f6, float f7, float f8, int i4) {
        int i5;
        float f9;
        float f10;
        int i6;
        float f11;
        float f12;
        float f13;
        float f14;
        int i7;
        int i8;
        float f15;
        float f16;
        int i9;
        float f17;
        int i10;
        float f18;
        float f19;
        float f20;
        float f21;
        int i11;
        float f22;
        float f23;
        float f24;
        float f25;
        float regionWidth = textureRegion.getRegionWidth() * f8;
        float regionHeight = textureRegion.getRegionHeight() * f8;
        Texture texture = textureRegion.getTexture();
        float width = texture.getWidth() * f8;
        float height = texture.getHeight() * f8;
        float u2 = textureRegion.getU();
        float v4 = textureRegion.getV();
        float u22 = textureRegion.getU2();
        float v22 = textureRegion.getV2();
        float f26 = f6 / regionWidth;
        int i12 = (int) f26;
        if (Align.isLeft(i4)) {
            i5 = i12;
            f10 = f6 - (i12 * regionWidth);
            f9 = 0.0f;
        } else if (Align.isRight(i4)) {
            i5 = i12;
            f9 = f6 - (i12 * regionWidth);
            f10 = 0.0f;
        } else {
            if (i12 != 0) {
                if (i12 % 2 != 1) {
                    i12--;
                }
                i5 = i12;
                f9 = (f6 - (i12 * regionWidth)) * 0.5f;
            } else {
                i5 = i12;
                f9 = 0.0f;
            }
            f10 = f9;
        }
        float f27 = f7 / regionHeight;
        int i13 = (int) f27;
        if (Align.isTop(i4)) {
            i6 = i13;
            f11 = f7 - (i13 * regionHeight);
            f12 = 0.0f;
        } else if (Align.isBottom(i4)) {
            i6 = i13;
            f12 = f7 - (i13 * regionHeight);
            f11 = 0.0f;
        } else {
            if (i13 != 0) {
                if (i13 % 2 != 1) {
                    i13--;
                }
                i6 = i13;
                f11 = (f7 - (i13 * regionHeight)) * 0.5f;
            } else {
                i6 = i13;
                f11 = 0.0f;
            }
            f12 = f11;
        }
        if (f9 > 0.0f) {
            float f28 = u22 - (f9 / width);
            if (f11 > 0.0f) {
                f16 = width;
                i9 = i6;
                f14 = f27;
                f13 = regionWidth;
                i7 = i5;
                i8 = 1;
                batch.draw(texture, f4, f5, f9, f11, f28, v4 + (f11 / height), u22, v4);
                f17 = f5 + f11;
            } else {
                f13 = regionWidth;
                f14 = f27;
                i7 = i5;
                i8 = 1;
                f16 = width;
                i9 = i6;
                f17 = f5;
            }
            if (i9 == 0 && Align.isCenterVertical(i4)) {
                float f29 = (v22 - v4) * 0.5f * (1.0f - f14);
                batch.draw(texture, f4, f17, f9, f7, f28, v22 - f29, u22, v4 + f29);
                f17 += f7;
            } else {
                int i14 = 0;
                while (i14 < i9) {
                    batch.draw(texture, f4, f17, f9, regionHeight, f28, v22, u22, v4);
                    f17 += regionHeight;
                    i14++;
                    f26 = f26;
                }
            }
            f15 = f26;
            if (f12 > 0.0f) {
                batch.draw(texture, f4, f17, f9, f12, f28, v22, u22, v22 - (f12 / height));
            }
        } else {
            f13 = regionWidth;
            f14 = f27;
            i7 = i5;
            i8 = 1;
            f15 = f26;
            f16 = width;
            i9 = i6;
            f17 = f5;
        }
        if (f11 > 0.0f) {
            float f30 = f4 + f9;
            float f31 = v4 + (f11 / height);
            if (i7 == 0 && Align.isCenterHorizontal(i4)) {
                float f32 = (u22 - u2) * 0.5f * (1.0f - f15);
                batch.draw(texture, f30, f5, f6, f11, u2 + f32, f31, u22 - f32, v4);
            } else {
                float f33 = f30;
                for (int i15 = 0; i15 < i7; i15++) {
                    batch.draw(texture, f33, f5, f13, f11, u2, f31, u22, v4);
                    f33 += f13;
                }
            }
            f17 = f5;
        }
        float f34 = f4 + f9;
        if (i7 == 0 && Align.isCenterHorizontal(i4)) {
            float f35 = (u22 - u2) * 0.5f * (1.0f - f15);
            f20 = f6;
            f19 = u22 - f35;
            f18 = u2 + f35;
            i10 = i8;
        } else {
            i10 = i7;
            f18 = u2;
            f19 = u22;
            f20 = f13;
        }
        if (i9 == 0 && Align.isCenterVertical(i4)) {
            float f36 = (v22 - v4) * 0.5f * (1.0f - f14);
            f21 = f7;
            f23 = v22 - f36;
            i11 = i8;
            f22 = v4 + f36;
        } else {
            f21 = regionHeight;
            i11 = i9;
            f22 = v4;
            f23 = v22;
        }
        float f37 = f34;
        int i16 = 0;
        while (i16 < i10) {
            f17 = f5 + f11;
            int i17 = 0;
            while (i17 < i11) {
                batch.draw(texture, f37, f17, f20, f21, f18, f23, f19, f22);
                f17 += f21;
                i17++;
                i16 = i16;
                i11 = i11;
                i10 = i10;
            }
            f37 += f20;
            i16++;
        }
        if (f12 > 0.0f) {
            float f38 = v22 - (f12 / height);
            if (i7 == 0 && Align.isCenterHorizontal(i4)) {
                float f39 = (u22 - u2) * 0.5f * (1.0f - f15);
                batch.draw(texture, f34, f17, f6, f12, u2 + f39, v22, u22 - f39, f38);
                f34 += f6;
            } else {
                for (int i18 = 0; i18 < i7; i18++) {
                    batch.draw(texture, f34, f17, f13, f12, u2, v22, u22, f38);
                    f34 += f13;
                }
            }
        } else {
            f34 = f37;
        }
        if (f10 > 0.0f) {
            float f40 = u2 + (f10 / f16);
            if (f11 > 0.0f) {
                batch.draw(texture, f34, f5, f10, f11, u2, v4 + (f11 / height), f40, v4);
                f24 = f5 + f11;
            } else {
                f24 = f5;
            }
            if (i9 == 0 && Align.isCenterVertical(i4)) {
                float f41 = (v22 - v4) * 0.5f * (1.0f - f14);
                batch.draw(texture, f34, f24, f10, f7, u2, v22 - f41, f40, v4 + f41);
                f25 = f24 + f7;
            } else {
                float f42 = f24;
                for (int i19 = 0; i19 < i9; i19++) {
                    batch.draw(texture, f34, f42, f10, regionHeight, u2, v22, f40, v4);
                    f42 += regionHeight;
                }
                f25 = f42;
            }
            if (f12 > 0.0f) {
                batch.draw(texture, f34, f25, f10, f12, u2, v22, f40, v22 - (f12 / height));
            }
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable, com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable, com.badlogic.gdx.scenes.scene2d.utils.Drawable
    public void draw(Batch batch, float f4, float f5, float f6, float f7) {
        float packedColor = batch.getPackedColor();
        batch.setColor(batch.getColor().mul(this.color));
        draw(batch, getRegion(), f4, f5, f6, f7, this.scale, this.align);
        batch.setPackedColor(packedColor);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable, com.badlogic.gdx.scenes.scene2d.utils.TransformDrawable
    public void draw(Batch batch, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        throw new UnsupportedOperationException();
    }

    public int getAlign() {
        return this.align;
    }

    public Color getColor() {
        return this.color;
    }

    public float getScale() {
        return this.scale;
    }

    public void setAlign(int i4) {
        this.align = i4;
    }

    public void setScale(float f4) {
        this.scale = f4;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable
    public TiledDrawable tint(Color color) {
        TiledDrawable tiledDrawable = new TiledDrawable(this);
        tiledDrawable.color.set(color);
        tiledDrawable.setLeftWidth(getLeftWidth());
        tiledDrawable.setRightWidth(getRightWidth());
        tiledDrawable.setTopHeight(getTopHeight());
        tiledDrawable.setBottomHeight(getBottomHeight());
        return tiledDrawable;
    }
}
