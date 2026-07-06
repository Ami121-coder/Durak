package com.badlogic.gdx.graphics.g3d.attributes;

import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g3d.Attribute;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.NumberUtils;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class DepthTestAttribute extends Attribute {
    public static final String Alias = Application.s("ݻ");
    protected static long Mask;
    public static final long Type;
    public int depthFunc;
    public boolean depthMask;
    public float depthRangeFar;
    public float depthRangeNear;

    static {
        long register = Attribute.register(Application.s("ݻ"));
        Type = register;
        Mask = register;
    }

    public DepthTestAttribute() {
        this(GL20.GL_LEQUAL);
    }

    public DepthTestAttribute(int i4) {
        this(i4, true);
    }

    public DepthTestAttribute(int i4, float f4, float f5) {
        this(i4, f4, f5, true);
    }

    public DepthTestAttribute(int i4, float f4, float f5, boolean z4) {
        this(Type, i4, f4, f5, z4);
    }

    public DepthTestAttribute(int i4, boolean z4) {
        this(i4, 0.0f, 1.0f, z4);
    }

    public DepthTestAttribute(long j2, int i4, float f4, float f5, boolean z4) {
        super(j2);
        if (!is(j2)) {
            throw new GdxRuntimeException(Application.s("ݼ"));
        }
        this.depthFunc = i4;
        this.depthRangeNear = f4;
        this.depthRangeFar = f5;
        this.depthMask = z4;
    }

    public DepthTestAttribute(DepthTestAttribute depthTestAttribute) {
        this(depthTestAttribute.type, depthTestAttribute.depthFunc, depthTestAttribute.depthRangeNear, depthTestAttribute.depthRangeFar, depthTestAttribute.depthMask);
    }

    public DepthTestAttribute(boolean z4) {
        this(GL20.GL_LEQUAL, z4);
    }

    public static final boolean is(long j2) {
        return (j2 & Mask) != 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(Attribute attribute) {
        long j2 = this.type;
        long j4 = attribute.type;
        if (j2 != j4) {
            return (int) (j2 - j4);
        }
        DepthTestAttribute depthTestAttribute = (DepthTestAttribute) attribute;
        int i4 = this.depthFunc;
        int i5 = depthTestAttribute.depthFunc;
        if (i4 != i5) {
            return i4 - i5;
        }
        boolean z4 = this.depthMask;
        if (z4 != depthTestAttribute.depthMask) {
            return z4 ? -1 : 1;
        }
        if (!MathUtils.isEqual(this.depthRangeNear, depthTestAttribute.depthRangeNear)) {
            return this.depthRangeNear < depthTestAttribute.depthRangeNear ? -1 : 1;
        }
        if (MathUtils.isEqual(this.depthRangeFar, depthTestAttribute.depthRangeFar)) {
            return 0;
        }
        return this.depthRangeFar < depthTestAttribute.depthRangeFar ? -1 : 1;
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public Attribute copy() {
        return new DepthTestAttribute(this);
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public int hashCode() {
        return (((((((super.hashCode() * 971) + this.depthFunc) * 971) + NumberUtils.floatToRawIntBits(this.depthRangeNear)) * 971) + NumberUtils.floatToRawIntBits(this.depthRangeFar)) * 971) + (this.depthMask ? 1 : 0);
    }
}
