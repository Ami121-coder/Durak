package com.badlogic.gdx.graphics.g3d.particles.values;

import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class GradientColorValue extends ParticleValue {
    private static float[] temp = new float[3];
    private float[] colors = {1.0f, 1.0f, 1.0f};
    public float[] timeline = {0.0f};

    public void getColor(float f4, float[] fArr, int i4) {
        int i5;
        float[] fArr2 = this.timeline;
        int length = fArr2.length;
        int i6 = 0;
        int i7 = 1;
        while (true) {
            int i8 = i7;
            i5 = i6;
            i6 = i8;
            if (i6 >= length) {
                i6 = -1;
                break;
            } else if (fArr2[i6] > f4) {
                break;
            } else {
                i7 = i6 + 1;
            }
        }
        float f5 = fArr2[i5];
        int i9 = i5 * 3;
        float[] fArr3 = this.colors;
        float f6 = fArr3[i9];
        float f7 = fArr3[i9 + 1];
        float f8 = fArr3[i9 + 2];
        if (i6 == -1) {
            fArr[i4] = f6;
            fArr[i4 + 1] = f7;
            fArr[i4 + 2] = f8;
        } else {
            float f9 = (f4 - f5) / (fArr2[i6] - f5);
            int i10 = i6 * 3;
            fArr[i4] = f6 + ((fArr3[i10] - f6) * f9);
            fArr[i4 + 1] = f7 + ((fArr3[i10 + 1] - f7) * f9);
            fArr[i4 + 2] = f8 + ((fArr3[i10 + 2] - f8) * f9);
        }
    }

    public float[] getColor(float f4) {
        getColor(f4, temp, 0);
        return temp;
    }

    public float[] getColors() {
        return this.colors;
    }

    public float[] getTimeline() {
        return this.timeline;
    }

    public void load(GradientColorValue gradientColorValue) {
        super.load((ParticleValue) gradientColorValue);
        float[] fArr = new float[gradientColorValue.colors.length];
        this.colors = fArr;
        System.arraycopy(gradientColorValue.colors, 0, fArr, 0, fArr.length);
        float[] fArr2 = new float[gradientColorValue.timeline.length];
        this.timeline = fArr2;
        System.arraycopy(gradientColorValue.timeline, 0, fArr2, 0, fArr2.length);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.ParticleValue, com.badlogic.gdx.utils.Json.Serializable
    public void read(Json json, JsonValue jsonValue) {
        super.read(json, jsonValue);
        this.colors = (float[]) json.readValue(Application.s("࡞"), float[].class, jsonValue);
        this.timeline = (float[]) json.readValue(Application.s("\u085f"), float[].class, jsonValue);
    }

    public void setColors(float[] fArr) {
        this.colors = fArr;
    }

    public void setTimeline(float[] fArr) {
        this.timeline = fArr;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.ParticleValue, com.badlogic.gdx.utils.Json.Serializable
    public void write(Json json) {
        super.write(json);
        json.writeValue(Application.s("࡞"), this.colors);
        json.writeValue(Application.s("\u085f"), this.timeline);
    }
}
