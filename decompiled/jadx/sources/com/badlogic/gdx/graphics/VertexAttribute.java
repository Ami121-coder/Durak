package com.badlogic.gdx.graphics;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public final class VertexAttribute {
    public String alias;
    public final boolean normalized;
    public final int numComponents;
    public int offset;
    public final int type;
    public int unit;
    public final int usage;
    private final int usageIndex;

    public VertexAttribute(int i4, int i5, int i6, boolean z4, String str) {
        this(i4, i5, i6, z4, str, 0);
    }

    public VertexAttribute(int i4, int i5, int i6, boolean z4, String str, int i7) {
        this.usage = i4;
        this.numComponents = i5;
        this.type = i6;
        this.normalized = z4;
        this.alias = str;
        this.unit = i7;
        this.usageIndex = Integer.numberOfTrailingZeros(i4);
    }

    public VertexAttribute(int i4, int i5, String str) {
        this(i4, i5, str, 0);
    }

    public VertexAttribute(int i4, int i5, String str, int i6) {
        this(i4, i5, i4 == 4 ? GL20.GL_UNSIGNED_BYTE : GL20.GL_FLOAT, i4 == 4, str, i6);
    }

    public static VertexAttribute Binormal() {
        return new VertexAttribute(256, 3, Application.s("؏"));
    }

    public static VertexAttribute BoneWeight(int i4) {
        return new VertexAttribute(64, 2, Application.s("ؐ") + i4, i4);
    }

    public static VertexAttribute ColorPacked() {
        return new VertexAttribute(4, 4, GL20.GL_UNSIGNED_BYTE, true, Application.s("ؑ"));
    }

    public static VertexAttribute ColorUnpacked() {
        return new VertexAttribute(2, 4, GL20.GL_FLOAT, false, Application.s("ؑ"));
    }

    public static VertexAttribute Normal() {
        return new VertexAttribute(8, 3, Application.s("ؒ"));
    }

    public static VertexAttribute Position() {
        return new VertexAttribute(1, 3, Application.s("ؓ"));
    }

    public static VertexAttribute Tangent() {
        return new VertexAttribute(128, 3, Application.s("ؔ"));
    }

    public static VertexAttribute TexCoords(int i4) {
        return new VertexAttribute(16, 2, Application.s("ؕ") + i4, i4);
    }

    public VertexAttribute copy() {
        return new VertexAttribute(this.usage, this.numComponents, this.type, this.normalized, this.alias, this.unit);
    }

    public boolean equals(VertexAttribute vertexAttribute) {
        return vertexAttribute != null && this.usage == vertexAttribute.usage && this.numComponents == vertexAttribute.numComponents && this.type == vertexAttribute.type && this.normalized == vertexAttribute.normalized && this.alias.equals(vertexAttribute.alias) && this.unit == vertexAttribute.unit;
    }

    public boolean equals(Object obj) {
        if (obj instanceof VertexAttribute) {
            return equals((VertexAttribute) obj);
        }
        return false;
    }

    public int getKey() {
        return (this.usageIndex << 8) + (this.unit & 255);
    }

    public int getSizeInBytes() {
        int i4 = this.type;
        if (i4 == 5126 || i4 == 5132) {
            return this.numComponents * 4;
        }
        switch (i4) {
            case GL20.GL_BYTE /* 5120 */:
            case GL20.GL_UNSIGNED_BYTE /* 5121 */:
                return this.numComponents;
            case GL20.GL_SHORT /* 5122 */:
            case GL20.GL_UNSIGNED_SHORT /* 5123 */:
                return this.numComponents * 2;
            default:
                return 0;
        }
    }

    public int hashCode() {
        return (((getKey() * 541) + this.numComponents) * 541) + this.alias.hashCode();
    }
}
