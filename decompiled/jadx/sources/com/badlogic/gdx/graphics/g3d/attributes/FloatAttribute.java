package com.badlogic.gdx.graphics.g3d.attributes;

import com.badlogic.gdx.graphics.g3d.Attribute;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.NumberUtils;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class FloatAttribute extends Attribute {
    public float value;
    public static final String ShininessAlias = Application.s("ݾ");
    public static final String AlphaTestAlias = Application.s("ݿ");
    public static final long Shininess = Attribute.register(Application.s("ݾ"));
    public static final long AlphaTest = Attribute.register(Application.s("ݿ"));

    public FloatAttribute(long j2) {
        super(j2);
    }

    public FloatAttribute(long j2, float f4) {
        super(j2);
        this.value = f4;
    }

    public static FloatAttribute createAlphaTest(float f4) {
        return new FloatAttribute(AlphaTest, f4);
    }

    public static FloatAttribute createShininess(float f4) {
        return new FloatAttribute(Shininess, f4);
    }

    @Override // java.lang.Comparable
    public int compareTo(Attribute attribute) {
        long j2 = this.type;
        long j4 = attribute.type;
        if (j2 != j4) {
            return (int) (j2 - j4);
        }
        float f4 = ((FloatAttribute) attribute).value;
        if (MathUtils.isEqual(this.value, f4)) {
            return 0;
        }
        return this.value < f4 ? -1 : 1;
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public Attribute copy() {
        return new FloatAttribute(this.type, this.value);
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public int hashCode() {
        return (super.hashCode() * 977) + NumberUtils.floatToRawIntBits(this.value);
    }
}
