package com.badlogic.gdx.graphics.g3d.particles.values;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ScaledNumericValue extends RangedNumericValue {
    private float highMax;
    private float highMin;
    private float[] scaling = {1.0f};
    public float[] timeline = {0.0f};
    private boolean relative = false;

    public float getHighMax() {
        return this.highMax;
    }

    public float getHighMin() {
        return this.highMin;
    }

    public float getScale(float f4) {
        int length = this.timeline.length;
        int i4 = 1;
        while (true) {
            if (i4 >= length) {
                i4 = -1;
                break;
            }
            if (this.timeline[i4] > f4) {
                break;
            }
            i4++;
        }
        if (i4 == -1) {
            return this.scaling[length - 1];
        }
        int i5 = i4 - 1;
        float[] fArr = this.scaling;
        float f5 = fArr[i5];
        float[] fArr2 = this.timeline;
        float f6 = fArr2[i5];
        return f5 + ((fArr[i4] - f5) * ((f4 - f6) / (fArr2[i4] - f6)));
    }

    public float[] getScaling() {
        return this.scaling;
    }

    public float[] getTimeline() {
        return this.timeline;
    }

    public boolean isRelative() {
        return this.relative;
    }

    public void load(ScaledNumericValue scaledNumericValue) {
        super.load((RangedNumericValue) scaledNumericValue);
        this.highMax = scaledNumericValue.highMax;
        this.highMin = scaledNumericValue.highMin;
        float[] fArr = new float[scaledNumericValue.scaling.length];
        this.scaling = fArr;
        System.arraycopy(scaledNumericValue.scaling, 0, fArr, 0, fArr.length);
        float[] fArr2 = new float[scaledNumericValue.timeline.length];
        this.timeline = fArr2;
        System.arraycopy(scaledNumericValue.timeline, 0, fArr2, 0, fArr2.length);
        this.relative = scaledNumericValue.relative;
    }

    public float newHighValue() {
        float f4 = this.highMin;
        return f4 + ((this.highMax - f4) * MathUtils.random());
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.RangedNumericValue, com.badlogic.gdx.graphics.g3d.particles.values.ParticleValue, com.badlogic.gdx.utils.Json.Serializable
    public void read(Json json, JsonValue jsonValue) {
        super.read(json, jsonValue);
        Class cls = Float.TYPE;
        this.highMin = ((Float) json.readValue(Application.s("ࡨ"), cls, jsonValue)).floatValue();
        this.highMax = ((Float) json.readValue(Application.s("ࡩ"), cls, jsonValue)).floatValue();
        this.relative = ((Boolean) json.readValue(Application.s("ࡪ"), Boolean.TYPE, jsonValue)).booleanValue();
        this.scaling = (float[]) json.readValue(Application.s("\u086b"), float[].class, jsonValue);
        this.timeline = (float[]) json.readValue(Application.s("\u086c"), float[].class, jsonValue);
    }

    public void setHigh(float f4) {
        this.highMin = f4;
        this.highMax = f4;
    }

    public void setHigh(float f4, float f5) {
        this.highMin = f4;
        this.highMax = f5;
    }

    public void setHighMax(float f4) {
        this.highMax = f4;
    }

    public void setHighMin(float f4) {
        this.highMin = f4;
    }

    public void setRelative(boolean z4) {
        this.relative = z4;
    }

    public void setScaling(float[] fArr) {
        this.scaling = fArr;
    }

    public void setTimeline(float[] fArr) {
        this.timeline = fArr;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.RangedNumericValue, com.badlogic.gdx.graphics.g3d.particles.values.ParticleValue, com.badlogic.gdx.utils.Json.Serializable
    public void write(Json json) {
        super.write(json);
        json.writeValue(Application.s("ࡨ"), Float.valueOf(this.highMin));
        json.writeValue(Application.s("ࡩ"), Float.valueOf(this.highMax));
        json.writeValue(Application.s("ࡪ"), Boolean.valueOf(this.relative));
        json.writeValue(Application.s("\u086b"), this.scaling);
        json.writeValue(Application.s("\u086c"), this.timeline);
    }
}
