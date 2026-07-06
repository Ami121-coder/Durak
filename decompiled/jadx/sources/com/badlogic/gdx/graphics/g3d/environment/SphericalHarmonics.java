package com.badlogic.gdx.graphics.g3d.environment;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class SphericalHarmonics {
    private static final float[] coeff = {0.282095f, 0.488603f, 0.488603f, 0.488603f, 1.092548f, 1.092548f, 1.092548f, 0.315392f, 0.546274f};
    public final float[] data;

    public SphericalHarmonics() {
        this.data = new float[27];
    }

    public SphericalHarmonics(float[] fArr) {
        if (fArr.length != 27) {
            throw new GdxRuntimeException(Application.s("ޖ"));
        }
        this.data = (float[]) fArr.clone();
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

    public SphericalHarmonics set(float f4, float f5, float f6) {
        int i4 = 0;
        while (true) {
            float[] fArr = this.data;
            if (i4 >= fArr.length) {
                return this;
            }
            fArr[i4] = f4;
            int i5 = i4 + 2;
            fArr[i4 + 1] = f5;
            i4 += 3;
            fArr[i5] = f6;
        }
    }

    public SphericalHarmonics set(Color color) {
        return set(color.f8773r, color.f8772g, color.f8771b);
    }

    public SphericalHarmonics set(AmbientCubemap ambientCubemap) {
        return set(ambientCubemap.data);
    }

    public SphericalHarmonics set(float[] fArr) {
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
}
