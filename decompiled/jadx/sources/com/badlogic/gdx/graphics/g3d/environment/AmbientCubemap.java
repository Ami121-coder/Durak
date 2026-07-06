package com.badlogic.gdx.graphics.g3d.environment;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class AmbientCubemap {
    private static final int NUM_VALUES = 18;
    public final float[] data;

    public AmbientCubemap() {
        this.data = new float[18];
    }

    public AmbientCubemap(AmbientCubemap ambientCubemap) {
        this(ambientCubemap.data);
    }

    public AmbientCubemap(float[] fArr) {
        if (fArr.length != 18) {
            throw new GdxRuntimeException(Application.s("ޓ"));
        }
        float[] fArr2 = new float[fArr.length];
        this.data = fArr2;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
    }

    private static final float clamp(float f4) {
        float f5 = 0.0f;
        if (f4 >= 0.0f) {
            f5 = 1.0f;
            if (f4 <= 1.0f) {
                return f4;
            }
        }
        return f5;
    }

    public AmbientCubemap add(float f4, float f5, float f6) {
        int i4 = 0;
        while (true) {
            float[] fArr = this.data;
            if (i4 >= fArr.length) {
                return this;
            }
            int i5 = i4 + 1;
            fArr[i4] = fArr[i4] + f4;
            int i6 = i4 + 2;
            fArr[i5] = fArr[i5] + f5;
            i4 += 3;
            fArr[i6] = fArr[i6] + f6;
        }
    }

    public AmbientCubemap add(float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = f7 * f7;
        float f11 = f8 * f8;
        float f12 = f9 * f9;
        float f13 = f10 + f11 + f12;
        if (f13 == 0.0f) {
            return this;
        }
        float f14 = (1.0f / f13) * (f13 + 1.0f);
        float f15 = f4 * f14;
        float f16 = f5 * f14;
        float f17 = f6 * f14;
        int i4 = f7 > 0.0f ? 0 : 3;
        float[] fArr = this.data;
        fArr[i4] = fArr[i4] + (f10 * f15);
        int i5 = i4 + 1;
        fArr[i5] = fArr[i5] + (f10 * f16);
        int i6 = i4 + 2;
        fArr[i6] = fArr[i6] + (f10 * f17);
        int i7 = f8 > 0.0f ? 6 : 9;
        fArr[i7] = fArr[i7] + (f11 * f15);
        int i8 = i7 + 1;
        fArr[i8] = fArr[i8] + (f11 * f16);
        int i9 = i7 + 2;
        fArr[i9] = fArr[i9] + (f11 * f17);
        int i10 = f9 > 0.0f ? 12 : 15;
        fArr[i10] = fArr[i10] + (f15 * f12);
        int i11 = i10 + 1;
        fArr[i11] = fArr[i11] + (f16 * f12);
        int i12 = i10 + 2;
        fArr[i12] = fArr[i12] + (f12 * f17);
        return this;
    }

    public AmbientCubemap add(float f4, float f5, float f6, Vector3 vector3) {
        return add(f4, f5, f6, vector3.f8840x, vector3.f8841y, vector3.f8842z);
    }

    public AmbientCubemap add(Color color) {
        return add(color.f8773r, color.f8772g, color.f8771b);
    }

    public AmbientCubemap add(Color color, float f4, float f5, float f6) {
        return add(color.f8773r, color.f8772g, color.f8771b, f4, f5, f6);
    }

    public AmbientCubemap add(Color color, Vector3 vector3) {
        return add(color.f8773r, color.f8772g, color.f8771b, vector3.f8840x, vector3.f8841y, vector3.f8842z);
    }

    public AmbientCubemap add(Color color, Vector3 vector3, Vector3 vector32) {
        return add(color.f8773r, color.f8772g, color.f8771b, vector32.f8840x - vector3.f8840x, vector32.f8841y - vector3.f8841y, vector32.f8842z - vector3.f8842z);
    }

    public AmbientCubemap add(Color color, Vector3 vector3, Vector3 vector32, float f4) {
        float dst = f4 / (vector32.dst(vector3) + 1.0f);
        return add(color.f8773r * dst, color.f8772g * dst, color.f8771b * dst, vector32.f8840x - vector3.f8840x, vector32.f8841y - vector3.f8841y, vector32.f8842z - vector3.f8842z);
    }

    public AmbientCubemap clamp() {
        int i4 = 0;
        while (true) {
            float[] fArr = this.data;
            if (i4 >= fArr.length) {
                return this;
            }
            fArr[i4] = clamp(fArr[i4]);
            i4++;
        }
    }

    public AmbientCubemap clear() {
        int i4 = 0;
        while (true) {
            float[] fArr = this.data;
            if (i4 >= fArr.length) {
                return this;
            }
            fArr[i4] = 0.0f;
            i4++;
        }
    }

    public Color getColor(Color color, int i4) {
        int i5 = i4 * 3;
        float[] fArr = this.data;
        return color.set(fArr[i5], fArr[i5 + 1], fArr[i5 + 2], 1.0f);
    }

    public AmbientCubemap set(float f4, float f5, float f6) {
        for (int i4 = 0; i4 < 18; i4 += 3) {
            float[] fArr = this.data;
            fArr[i4] = f4;
            fArr[i4 + 1] = f5;
            fArr[i4 + 2] = f6;
        }
        return this;
    }

    public AmbientCubemap set(Color color) {
        return set(color.f8773r, color.f8772g, color.f8771b);
    }

    public AmbientCubemap set(AmbientCubemap ambientCubemap) {
        return set(ambientCubemap.data);
    }

    public AmbientCubemap set(float[] fArr) {
        int i4 = 0;
        while (true) {
            float[] fArr2 = this.data;
            if (i4 >= fArr2.length) {
                return this;
            }
            fArr2[i4] = fArr[i4];
            i4++;
        }
    }

    public String toString() {
        String str = "";
        for (int i4 = 0; i4 < this.data.length; i4 += 3) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(Float.toString(this.data[i4]));
            String s4 = Application.s("ޔ");
            sb.append(s4);
            sb.append(Float.toString(this.data[i4 + 1]));
            sb.append(s4);
            sb.append(Float.toString(this.data[i4 + 2]));
            sb.append(Application.s("ޕ"));
            str = sb.toString();
        }
        return str;
    }
}
