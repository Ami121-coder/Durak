package com.badlogic.gdx.graphics.g3d.environment;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;

/* loaded from: classes.dex */
public class SpotLight extends BaseLight<SpotLight> {
    public float cutoffAngle;
    public float exponent;
    public float intensity;
    public final Vector3 position = new Vector3();
    public final Vector3 direction = new Vector3();

    public boolean equals(SpotLight spotLight) {
        return spotLight != null && (spotLight == this || (this.color.equals(spotLight.color) && this.position.equals(spotLight.position) && this.direction.equals(spotLight.direction) && MathUtils.isEqual(this.intensity, spotLight.intensity) && MathUtils.isEqual(this.cutoffAngle, spotLight.cutoffAngle) && MathUtils.isEqual(this.exponent, spotLight.exponent)));
    }

    public boolean equals(Object obj) {
        return (obj instanceof SpotLight) && equals((SpotLight) obj);
    }

    public SpotLight set(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        this.color.set(f4, f5, f6, 1.0f);
        this.position.set(f7, f8, f9);
        this.direction.set(f10, f11, f12).nor();
        this.intensity = f13;
        this.cutoffAngle = f14;
        this.exponent = f15;
        return this;
    }

    public SpotLight set(float f4, float f5, float f6, Vector3 vector3, Vector3 vector32, float f7, float f8, float f9) {
        this.color.set(f4, f5, f6, 1.0f);
        if (vector3 != null) {
            this.position.set(vector3);
        }
        if (vector32 != null) {
            this.direction.set(vector32).nor();
        }
        this.intensity = f7;
        this.cutoffAngle = f8;
        this.exponent = f9;
        return this;
    }

    public SpotLight set(Color color, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        if (color != null) {
            this.color.set(color);
        }
        this.position.set(f4, f5, f6);
        this.direction.set(f7, f8, f9).nor();
        this.intensity = f10;
        this.cutoffAngle = f11;
        this.exponent = f12;
        return this;
    }

    public SpotLight set(Color color, Vector3 vector3, Vector3 vector32, float f4, float f5, float f6) {
        if (color != null) {
            this.color.set(color);
        }
        if (vector3 != null) {
            this.position.set(vector3);
        }
        if (vector32 != null) {
            this.direction.set(vector32).nor();
        }
        this.intensity = f4;
        this.cutoffAngle = f5;
        this.exponent = f6;
        return this;
    }

    public SpotLight set(SpotLight spotLight) {
        return set(spotLight.color, spotLight.position, spotLight.direction, spotLight.intensity, spotLight.cutoffAngle, spotLight.exponent);
    }

    public SpotLight setCutoffAngle(float f4) {
        this.cutoffAngle = f4;
        return this;
    }

    public SpotLight setDirection(float f4, float f5, float f6) {
        this.direction.set(f4, f5, f6);
        return this;
    }

    public SpotLight setDirection(Vector3 vector3) {
        this.direction.set(vector3);
        return this;
    }

    public SpotLight setExponent(float f4) {
        this.exponent = f4;
        return this;
    }

    public SpotLight setIntensity(float f4) {
        this.intensity = f4;
        return this;
    }

    public SpotLight setPosition(float f4, float f5, float f6) {
        this.position.set(f4, f5, f6);
        return this;
    }

    public SpotLight setPosition(Vector3 vector3) {
        this.position.set(vector3);
        return this;
    }

    public SpotLight setTarget(Vector3 vector3) {
        this.direction.set(vector3).sub(this.position).nor();
        return this;
    }
}
