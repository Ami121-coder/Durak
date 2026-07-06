package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class NinePatch {
    public static final int BOTTOM_CENTER = 7;
    public static final int BOTTOM_LEFT = 6;
    public static final int BOTTOM_RIGHT = 8;
    public static final int MIDDLE_CENTER = 4;
    public static final int MIDDLE_LEFT = 3;
    public static final int MIDDLE_RIGHT = 5;
    public static final int TOP_CENTER = 1;
    public static final int TOP_LEFT = 0;
    public static final int TOP_RIGHT = 2;
    private static final Color tmpDrawColor = new Color();
    private int bottomCenter;
    private float bottomHeight;
    private int bottomLeft;
    private int bottomRight;
    private final Color color;
    private int idx;
    private float leftWidth;
    private int middleCenter;
    private float middleHeight;
    private int middleLeft;
    private int middleRight;
    private float middleWidth;
    private float padBottom;
    private float padLeft;
    private float padRight;
    private float padTop;
    private float rightWidth;
    private Texture texture;
    private int topCenter;
    private float topHeight;
    private int topLeft;
    private int topRight;
    private float[] vertices;

    public NinePatch(Texture texture) {
        this(new TextureRegion(texture));
    }

    public NinePatch(Texture texture, int i4, int i5, int i6, int i7) {
        this(new TextureRegion(texture), i4, i5, i6, i7);
    }

    public NinePatch(Texture texture, Color color) {
        this(texture);
        setColor(color);
    }

    public NinePatch(NinePatch ninePatch) {
        this(ninePatch, ninePatch.color);
    }

    public NinePatch(NinePatch ninePatch, Color color) {
        this.vertices = new float[180];
        Color color2 = new Color(Color.WHITE);
        this.color = color2;
        this.padLeft = -1.0f;
        this.padRight = -1.0f;
        this.padTop = -1.0f;
        this.padBottom = -1.0f;
        this.texture = ninePatch.texture;
        this.bottomLeft = ninePatch.bottomLeft;
        this.bottomCenter = ninePatch.bottomCenter;
        this.bottomRight = ninePatch.bottomRight;
        this.middleLeft = ninePatch.middleLeft;
        this.middleCenter = ninePatch.middleCenter;
        this.middleRight = ninePatch.middleRight;
        this.topLeft = ninePatch.topLeft;
        this.topCenter = ninePatch.topCenter;
        this.topRight = ninePatch.topRight;
        this.leftWidth = ninePatch.leftWidth;
        this.rightWidth = ninePatch.rightWidth;
        this.middleWidth = ninePatch.middleWidth;
        this.middleHeight = ninePatch.middleHeight;
        this.topHeight = ninePatch.topHeight;
        this.bottomHeight = ninePatch.bottomHeight;
        this.padLeft = ninePatch.padLeft;
        this.padTop = ninePatch.padTop;
        this.padBottom = ninePatch.padBottom;
        this.padRight = ninePatch.padRight;
        float[] fArr = new float[ninePatch.vertices.length];
        this.vertices = fArr;
        float[] fArr2 = ninePatch.vertices;
        System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
        this.idx = ninePatch.idx;
        color2.set(color);
    }

    public NinePatch(TextureRegion textureRegion) {
        this.vertices = new float[180];
        this.color = new Color(Color.WHITE);
        this.padLeft = -1.0f;
        this.padRight = -1.0f;
        this.padTop = -1.0f;
        this.padBottom = -1.0f;
        load(new TextureRegion[]{null, null, null, null, textureRegion, null, null, null, null});
    }

    public NinePatch(TextureRegion textureRegion, int i4, int i5, int i6, int i7) {
        this.vertices = new float[180];
        this.color = new Color(Color.WHITE);
        this.padLeft = -1.0f;
        this.padRight = -1.0f;
        this.padTop = -1.0f;
        this.padBottom = -1.0f;
        if (textureRegion == null) {
            throw new IllegalArgumentException(Application.s("٨"));
        }
        int regionWidth = (textureRegion.getRegionWidth() - i4) - i5;
        int regionHeight = (textureRegion.getRegionHeight() - i6) - i7;
        TextureRegion[] textureRegionArr = new TextureRegion[9];
        if (i6 > 0) {
            if (i4 > 0) {
                textureRegionArr[0] = new TextureRegion(textureRegion, 0, 0, i4, i6);
            }
            if (regionWidth > 0) {
                textureRegionArr[1] = new TextureRegion(textureRegion, i4, 0, regionWidth, i6);
            }
            if (i5 > 0) {
                textureRegionArr[2] = new TextureRegion(textureRegion, i4 + regionWidth, 0, i5, i6);
            }
        }
        if (regionHeight > 0) {
            if (i4 > 0) {
                textureRegionArr[3] = new TextureRegion(textureRegion, 0, i6, i4, regionHeight);
            }
            if (regionWidth > 0) {
                textureRegionArr[4] = new TextureRegion(textureRegion, i4, i6, regionWidth, regionHeight);
            }
            if (i5 > 0) {
                textureRegionArr[5] = new TextureRegion(textureRegion, i4 + regionWidth, i6, i5, regionHeight);
            }
        }
        if (i7 > 0) {
            if (i4 > 0) {
                textureRegionArr[6] = new TextureRegion(textureRegion, 0, i6 + regionHeight, i4, i7);
            }
            if (regionWidth > 0) {
                textureRegionArr[7] = new TextureRegion(textureRegion, i4, i6 + regionHeight, regionWidth, i7);
            }
            if (i5 > 0) {
                textureRegionArr[8] = new TextureRegion(textureRegion, i4 + regionWidth, i6 + regionHeight, i5, i7);
            }
        }
        if (i4 == 0 && regionWidth == 0) {
            textureRegionArr[1] = textureRegionArr[2];
            textureRegionArr[4] = textureRegionArr[5];
            textureRegionArr[7] = textureRegionArr[8];
            textureRegionArr[2] = null;
            textureRegionArr[5] = null;
            textureRegionArr[8] = null;
        }
        if (i6 == 0 && regionHeight == 0) {
            textureRegionArr[3] = textureRegionArr[6];
            textureRegionArr[4] = textureRegionArr[7];
            textureRegionArr[5] = textureRegionArr[8];
            textureRegionArr[6] = null;
            textureRegionArr[7] = null;
            textureRegionArr[8] = null;
        }
        load(textureRegionArr);
    }

    public NinePatch(TextureRegion textureRegion, Color color) {
        this(textureRegion);
        setColor(color);
    }

    public NinePatch(TextureRegion... textureRegionArr) {
        TextureRegion textureRegion;
        TextureRegion textureRegion2;
        TextureRegion textureRegion3;
        TextureRegion textureRegion4;
        TextureRegion textureRegion5;
        TextureRegion textureRegion6;
        TextureRegion textureRegion7;
        TextureRegion textureRegion8;
        this.vertices = new float[180];
        this.color = new Color(Color.WHITE);
        this.padLeft = -1.0f;
        this.padRight = -1.0f;
        this.padTop = -1.0f;
        this.padBottom = -1.0f;
        if (textureRegionArr == null || textureRegionArr.length != 9) {
            throw new IllegalArgumentException(Application.s("٭"));
        }
        load(textureRegionArr);
        if ((textureRegionArr[0] != null && r1.getRegionWidth() != this.leftWidth) || (((textureRegion = textureRegionArr[3]) != null && textureRegion.getRegionWidth() != this.leftWidth) || ((textureRegion2 = textureRegionArr[6]) != null && textureRegion2.getRegionWidth() != this.leftWidth))) {
            throw new GdxRuntimeException(Application.s("٩"));
        }
        if ((textureRegionArr[2] != null && r3.getRegionWidth() != this.rightWidth) || (((textureRegion3 = textureRegionArr[5]) != null && textureRegion3.getRegionWidth() != this.rightWidth) || ((textureRegion4 = textureRegionArr[8]) != null && textureRegion4.getRegionWidth() != this.rightWidth))) {
            throw new GdxRuntimeException(Application.s("٪"));
        }
        if ((textureRegionArr[6] != null && r1.getRegionHeight() != this.bottomHeight) || (((textureRegion5 = textureRegionArr[7]) != null && textureRegion5.getRegionHeight() != this.bottomHeight) || ((textureRegion6 = textureRegionArr[8]) != null && textureRegion6.getRegionHeight() != this.bottomHeight))) {
            throw new GdxRuntimeException(Application.s("٫"));
        }
        if ((textureRegionArr[0] != null && r0.getRegionHeight() != this.topHeight) || (((textureRegion7 = textureRegionArr[1]) != null && textureRegion7.getRegionHeight() != this.topHeight) || ((textureRegion8 = textureRegionArr[2]) != null && textureRegion8.getRegionHeight() != this.topHeight))) {
            throw new GdxRuntimeException(Application.s("٬"));
        }
    }

    private int add(TextureRegion textureRegion, boolean z4, boolean z5) {
        Texture texture = this.texture;
        if (texture == null) {
            this.texture = textureRegion.getTexture();
        } else if (texture != textureRegion.getTexture()) {
            throw new IllegalArgumentException(Application.s("ٮ"));
        }
        float f4 = textureRegion.f8792u;
        float f5 = textureRegion.f8794v2;
        float f6 = textureRegion.u2;
        float f7 = textureRegion.f8793v;
        Texture.TextureFilter magFilter = this.texture.getMagFilter();
        Texture.TextureFilter textureFilter = Texture.TextureFilter.Linear;
        if (magFilter == textureFilter || this.texture.getMinFilter() == textureFilter) {
            if (z4) {
                float width = 0.5f / this.texture.getWidth();
                f4 += width;
                f6 -= width;
            }
            if (z5) {
                float height = 0.5f / this.texture.getHeight();
                f5 -= height;
                f7 += height;
            }
        }
        float[] fArr = this.vertices;
        int i4 = this.idx;
        fArr[i4 + 3] = f4;
        fArr[i4 + 4] = f5;
        fArr[i4 + 8] = f4;
        fArr[i4 + 9] = f7;
        fArr[i4 + 13] = f6;
        fArr[i4 + 14] = f7;
        fArr[i4 + 18] = f6;
        fArr[i4 + 19] = f5;
        this.idx = i4 + 20;
        return i4;
    }

    private void load(TextureRegion[] textureRegionArr) {
        TextureRegion textureRegion = textureRegionArr[6];
        if (textureRegion != null) {
            this.bottomLeft = add(textureRegion, false, false);
            this.leftWidth = textureRegionArr[6].getRegionWidth();
            this.bottomHeight = textureRegionArr[6].getRegionHeight();
        } else {
            this.bottomLeft = -1;
        }
        TextureRegion textureRegion2 = textureRegionArr[7];
        if (textureRegion2 != null) {
            this.bottomCenter = add(textureRegion2, (textureRegionArr[6] == null && textureRegionArr[8] == null) ? false : true, false);
            this.middleWidth = Math.max(this.middleWidth, textureRegionArr[7].getRegionWidth());
            this.bottomHeight = Math.max(this.bottomHeight, textureRegionArr[7].getRegionHeight());
        } else {
            this.bottomCenter = -1;
        }
        TextureRegion textureRegion3 = textureRegionArr[8];
        if (textureRegion3 != null) {
            this.bottomRight = add(textureRegion3, false, false);
            this.rightWidth = Math.max(this.rightWidth, textureRegionArr[8].getRegionWidth());
            this.bottomHeight = Math.max(this.bottomHeight, textureRegionArr[8].getRegionHeight());
        } else {
            this.bottomRight = -1;
        }
        TextureRegion textureRegion4 = textureRegionArr[3];
        if (textureRegion4 != null) {
            this.middleLeft = add(textureRegion4, false, (textureRegionArr[0] == null && textureRegionArr[6] == null) ? false : true);
            this.leftWidth = Math.max(this.leftWidth, textureRegionArr[3].getRegionWidth());
            this.middleHeight = Math.max(this.middleHeight, textureRegionArr[3].getRegionHeight());
        } else {
            this.middleLeft = -1;
        }
        TextureRegion textureRegion5 = textureRegionArr[4];
        if (textureRegion5 != null) {
            this.middleCenter = add(textureRegion5, (textureRegionArr[3] == null && textureRegionArr[5] == null) ? false : true, (textureRegionArr[1] == null && textureRegionArr[7] == null) ? false : true);
            this.middleWidth = Math.max(this.middleWidth, textureRegionArr[4].getRegionWidth());
            this.middleHeight = Math.max(this.middleHeight, textureRegionArr[4].getRegionHeight());
        } else {
            this.middleCenter = -1;
        }
        TextureRegion textureRegion6 = textureRegionArr[5];
        if (textureRegion6 != null) {
            this.middleRight = add(textureRegion6, false, (textureRegionArr[2] == null && textureRegionArr[8] == null) ? false : true);
            this.rightWidth = Math.max(this.rightWidth, textureRegionArr[5].getRegionWidth());
            this.middleHeight = Math.max(this.middleHeight, textureRegionArr[5].getRegionHeight());
        } else {
            this.middleRight = -1;
        }
        TextureRegion textureRegion7 = textureRegionArr[0];
        if (textureRegion7 != null) {
            this.topLeft = add(textureRegion7, false, false);
            this.leftWidth = Math.max(this.leftWidth, textureRegionArr[0].getRegionWidth());
            this.topHeight = Math.max(this.topHeight, textureRegionArr[0].getRegionHeight());
        } else {
            this.topLeft = -1;
        }
        TextureRegion textureRegion8 = textureRegionArr[1];
        if (textureRegion8 != null) {
            this.topCenter = add(textureRegion8, (textureRegionArr[0] == null && textureRegionArr[2] == null) ? false : true, false);
            this.middleWidth = Math.max(this.middleWidth, textureRegionArr[1].getRegionWidth());
            this.topHeight = Math.max(this.topHeight, textureRegionArr[1].getRegionHeight());
        } else {
            this.topCenter = -1;
        }
        TextureRegion textureRegion9 = textureRegionArr[2];
        if (textureRegion9 != null) {
            this.topRight = add(textureRegion9, false, false);
            this.rightWidth = Math.max(this.rightWidth, textureRegionArr[2].getRegionWidth());
            this.topHeight = Math.max(this.topHeight, textureRegionArr[2].getRegionHeight());
        } else {
            this.topRight = -1;
        }
        int i4 = this.idx;
        float[] fArr = this.vertices;
        if (i4 < fArr.length) {
            float[] fArr2 = new float[i4];
            System.arraycopy(fArr, 0, fArr2, 0, i4);
            this.vertices = fArr2;
        }
    }

    private void prepareVertices(Batch batch, float f4, float f5, float f6, float f7) {
        float f8 = this.leftWidth;
        float f9 = f4 + f8;
        float f10 = this.bottomHeight;
        float f11 = f5 + f10;
        float f12 = this.rightWidth;
        float f13 = (f6 - f12) - f8;
        float f14 = this.topHeight;
        float f15 = (f7 - f14) - f10;
        float f16 = (f4 + f6) - f12;
        float f17 = (f5 + f7) - f14;
        float floatBits = tmpDrawColor.set(this.color).mul(batch.getColor()).toFloatBits();
        int i4 = this.bottomLeft;
        if (i4 != -1) {
            set(i4, f4, f5, this.leftWidth, this.bottomHeight, floatBits);
        }
        int i5 = this.bottomCenter;
        if (i5 != -1) {
            set(i5, f9, f5, f13, this.bottomHeight, floatBits);
        }
        int i6 = this.bottomRight;
        if (i6 != -1) {
            set(i6, f16, f5, this.rightWidth, this.bottomHeight, floatBits);
        }
        int i7 = this.middleLeft;
        if (i7 != -1) {
            set(i7, f4, f11, this.leftWidth, f15, floatBits);
        }
        int i8 = this.middleCenter;
        if (i8 != -1) {
            set(i8, f9, f11, f13, f15, floatBits);
        }
        int i9 = this.middleRight;
        if (i9 != -1) {
            set(i9, f16, f11, this.rightWidth, f15, floatBits);
        }
        int i10 = this.topLeft;
        if (i10 != -1) {
            set(i10, f4, f17, this.leftWidth, this.topHeight, floatBits);
        }
        int i11 = this.topCenter;
        if (i11 != -1) {
            set(i11, f9, f17, f13, this.topHeight, floatBits);
        }
        int i12 = this.topRight;
        if (i12 != -1) {
            set(i12, f16, f17, this.rightWidth, this.topHeight, floatBits);
        }
    }

    private void set(int i4, float f4, float f5, float f6, float f7, float f8) {
        float f9 = f6 + f4;
        float f10 = f7 + f5;
        float[] fArr = this.vertices;
        fArr[i4] = f4;
        fArr[i4 + 1] = f5;
        fArr[i4 + 2] = f8;
        fArr[i4 + 5] = f4;
        fArr[i4 + 6] = f10;
        fArr[i4 + 7] = f8;
        fArr[i4 + 10] = f9;
        fArr[i4 + 11] = f10;
        fArr[i4 + 12] = f8;
        fArr[i4 + 15] = f9;
        fArr[i4 + 16] = f5;
        fArr[i4 + 17] = f8;
    }

    public void draw(Batch batch, float f4, float f5, float f6, float f7) {
        prepareVertices(batch, f4, f5, f6, f7);
        batch.draw(this.texture, this.vertices, 0, this.idx);
    }

    public void draw(Batch batch, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        prepareVertices(batch, f4, f5, f8, f9);
        float f13 = f4 + f6;
        float f14 = f5 + f7;
        int i4 = this.idx;
        float[] fArr = this.vertices;
        if (f12 != 0.0f) {
            for (int i5 = 0; i5 < i4; i5 += 5) {
                float f15 = (fArr[i5] - f13) * f10;
                int i6 = i5 + 1;
                float f16 = (fArr[i6] - f14) * f11;
                float cosDeg = MathUtils.cosDeg(f12);
                float sinDeg = MathUtils.sinDeg(f12);
                fArr[i5] = ((cosDeg * f15) - (sinDeg * f16)) + f13;
                fArr[i6] = (sinDeg * f15) + (cosDeg * f16) + f14;
            }
        } else if (f10 != 1.0f || f11 != 1.0f) {
            for (int i7 = 0; i7 < i4; i7 += 5) {
                fArr[i7] = ((fArr[i7] - f13) * f10) + f13;
                int i8 = i7 + 1;
                fArr[i8] = ((fArr[i8] - f14) * f11) + f14;
            }
        }
        batch.draw(this.texture, fArr, 0, i4);
    }

    public float getBottomHeight() {
        return this.bottomHeight;
    }

    public Color getColor() {
        return this.color;
    }

    public float getLeftWidth() {
        return this.leftWidth;
    }

    public float getMiddleHeight() {
        return this.middleHeight;
    }

    public float getMiddleWidth() {
        return this.middleWidth;
    }

    public float getPadBottom() {
        float f4 = this.padBottom;
        return f4 == -1.0f ? getBottomHeight() : f4;
    }

    public float getPadLeft() {
        float f4 = this.padLeft;
        return f4 == -1.0f ? getLeftWidth() : f4;
    }

    public float getPadRight() {
        float f4 = this.padRight;
        return f4 == -1.0f ? getRightWidth() : f4;
    }

    public float getPadTop() {
        float f4 = this.padTop;
        return f4 == -1.0f ? getTopHeight() : f4;
    }

    public float getRightWidth() {
        return this.rightWidth;
    }

    public Texture getTexture() {
        return this.texture;
    }

    public float getTopHeight() {
        return this.topHeight;
    }

    public float getTotalHeight() {
        return this.topHeight + this.middleHeight + this.bottomHeight;
    }

    public float getTotalWidth() {
        return this.leftWidth + this.middleWidth + this.rightWidth;
    }

    public void scale(float f4, float f5) {
        this.leftWidth *= f4;
        this.rightWidth *= f4;
        this.topHeight *= f5;
        this.bottomHeight *= f5;
        this.middleWidth *= f4;
        this.middleHeight *= f5;
        float f6 = this.padLeft;
        if (f6 != -1.0f) {
            this.padLeft = f6 * f4;
        }
        float f7 = this.padRight;
        if (f7 != -1.0f) {
            this.padRight = f7 * f4;
        }
        float f8 = this.padTop;
        if (f8 != -1.0f) {
            this.padTop = f8 * f5;
        }
        float f9 = this.padBottom;
        if (f9 != -1.0f) {
            this.padBottom = f9 * f5;
        }
    }

    public void setBottomHeight(float f4) {
        this.bottomHeight = f4;
    }

    public void setColor(Color color) {
        this.color.set(color);
    }

    public void setLeftWidth(float f4) {
        this.leftWidth = f4;
    }

    public void setMiddleHeight(float f4) {
        this.middleHeight = f4;
    }

    public void setMiddleWidth(float f4) {
        this.middleWidth = f4;
    }

    public void setPadBottom(float f4) {
        this.padBottom = f4;
    }

    public void setPadLeft(float f4) {
        this.padLeft = f4;
    }

    public void setPadRight(float f4) {
        this.padRight = f4;
    }

    public void setPadTop(float f4) {
        this.padTop = f4;
    }

    public void setPadding(float f4, float f5, float f6, float f7) {
        this.padLeft = f4;
        this.padRight = f5;
        this.padTop = f6;
        this.padBottom = f7;
    }

    public void setRightWidth(float f4) {
        this.rightWidth = f4;
    }

    public void setTopHeight(float f4) {
        this.topHeight = f4;
    }
}
