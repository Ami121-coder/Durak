package com.badlogic.gdx.graphics.g3d.attributes;

import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g3d.Attribute;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.NumberUtils;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class BlendingAttribute extends Attribute {
    public static final String Alias = Application.s("ݰ");
    public static final long Type = Attribute.register(Application.s("ݰ"));
    public boolean blended;
    public int destFunction;
    public float opacity;
    public int sourceFunction;

    public BlendingAttribute() {
        this((BlendingAttribute) null);
    }

    public BlendingAttribute(float f4) {
        this(true, f4);
    }

    public BlendingAttribute(int i4, int i5) {
        this(i4, i5, 1.0f);
    }

    public BlendingAttribute(int i4, int i5, float f4) {
        this(true, i4, i5, f4);
    }

    public BlendingAttribute(BlendingAttribute blendingAttribute) {
        this(blendingAttribute == null || blendingAttribute.blended, blendingAttribute == null ? GL20.GL_SRC_ALPHA : blendingAttribute.sourceFunction, blendingAttribute == null ? GL20.GL_ONE_MINUS_SRC_ALPHA : blendingAttribute.destFunction, blendingAttribute == null ? 1.0f : blendingAttribute.opacity);
    }

    public BlendingAttribute(boolean z4, float f4) {
        this(z4, GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA, f4);
    }

    public BlendingAttribute(boolean z4, int i4, int i5, float f4) {
        super(Type);
        this.blended = z4;
        this.sourceFunction = i4;
        this.destFunction = i5;
        this.opacity = f4;
    }

    public static final boolean is(long j2) {
        return (Type & j2) == j2;
    }

    @Override // java.lang.Comparable
    public int compareTo(Attribute attribute) {
        long j2 = this.type;
        long j4 = attribute.type;
        if (j2 != j4) {
            return (int) (j2 - j4);
        }
        BlendingAttribute blendingAttribute = (BlendingAttribute) attribute;
        boolean z4 = this.blended;
        if (z4 != blendingAttribute.blended) {
            return z4 ? 1 : -1;
        }
        int i4 = this.sourceFunction;
        int i5 = blendingAttribute.sourceFunction;
        if (i4 != i5) {
            return i4 - i5;
        }
        int i6 = this.destFunction;
        int i7 = blendingAttribute.destFunction;
        if (i6 != i7) {
            return i6 - i7;
        }
        if (MathUtils.isEqual(this.opacity, blendingAttribute.opacity)) {
            return 0;
        }
        return this.opacity < blendingAttribute.opacity ? 1 : -1;
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public BlendingAttribute copy() {
        return new BlendingAttribute(this);
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public int hashCode() {
        return (((((((super.hashCode() * 947) + (this.blended ? 1 : 0)) * 947) + this.sourceFunction) * 947) + this.destFunction) * 947) + NumberUtils.floatToRawIntBits(this.opacity);
    }
}
