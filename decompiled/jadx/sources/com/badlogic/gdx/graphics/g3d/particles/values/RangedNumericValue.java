package com.badlogic.gdx.graphics.g3d.particles.values;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class RangedNumericValue extends ParticleValue {
    private float lowMax;
    private float lowMin;

    public float getLowMax() {
        return this.lowMax;
    }

    public float getLowMin() {
        return this.lowMin;
    }

    public void load(RangedNumericValue rangedNumericValue) {
        super.load((ParticleValue) rangedNumericValue);
        this.lowMax = rangedNumericValue.lowMax;
        this.lowMin = rangedNumericValue.lowMin;
    }

    public float newLowValue() {
        float f4 = this.lowMin;
        return f4 + ((this.lowMax - f4) * MathUtils.random());
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.ParticleValue, com.badlogic.gdx.utils.Json.Serializable
    public void read(Json json, JsonValue jsonValue) {
        super.read(json, jsonValue);
        Class cls = Float.TYPE;
        this.lowMin = ((Float) json.readValue(Application.s("ࡦ"), cls, jsonValue)).floatValue();
        this.lowMax = ((Float) json.readValue(Application.s("ࡧ"), cls, jsonValue)).floatValue();
    }

    public void setLow(float f4) {
        this.lowMin = f4;
        this.lowMax = f4;
    }

    public void setLow(float f4, float f5) {
        this.lowMin = f4;
        this.lowMax = f5;
    }

    public void setLowMax(float f4) {
        this.lowMax = f4;
    }

    public void setLowMin(float f4) {
        this.lowMin = f4;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.ParticleValue, com.badlogic.gdx.utils.Json.Serializable
    public void write(Json json) {
        super.write(json);
        json.writeValue(Application.s("ࡦ"), Float.valueOf(this.lowMin));
        json.writeValue(Application.s("ࡧ"), Float.valueOf(this.lowMax));
    }
}
