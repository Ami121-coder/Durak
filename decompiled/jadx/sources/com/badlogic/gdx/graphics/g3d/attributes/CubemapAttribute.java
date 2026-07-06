package com.badlogic.gdx.graphics.g3d.attributes;

import com.badlogic.gdx.graphics.Cubemap;
import com.badlogic.gdx.graphics.g3d.Attribute;
import com.badlogic.gdx.graphics.g3d.utils.TextureDescriptor;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class CubemapAttribute extends Attribute {
    public static final long EnvironmentMap;
    public static final String EnvironmentMapAlias = Application.s("ݹ");
    protected static long Mask;
    public final TextureDescriptor<Cubemap> textureDescription;

    static {
        long register = Attribute.register(Application.s("ݹ"));
        EnvironmentMap = register;
        Mask = register;
    }

    public CubemapAttribute(long j2) {
        super(j2);
        if (!is(j2)) {
            throw new GdxRuntimeException(Application.s("ݺ"));
        }
        this.textureDescription = new TextureDescriptor<>();
    }

    public CubemapAttribute(long j2, Cubemap cubemap) {
        this(j2);
        this.textureDescription.texture = cubemap;
    }

    public <T extends Cubemap> CubemapAttribute(long j2, TextureDescriptor<T> textureDescriptor) {
        this(j2);
        this.textureDescription.set(textureDescriptor);
    }

    public CubemapAttribute(CubemapAttribute cubemapAttribute) {
        this(cubemapAttribute.type, cubemapAttribute.textureDescription);
    }

    public static final boolean is(long j2) {
        return (j2 & Mask) != 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(Attribute attribute) {
        long j2 = this.type;
        long j4 = attribute.type;
        return j2 != j4 ? (int) (j2 - j4) : this.textureDescription.compareTo(((CubemapAttribute) attribute).textureDescription);
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public Attribute copy() {
        return new CubemapAttribute(this);
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public int hashCode() {
        return (super.hashCode() * 967) + this.textureDescription.hashCode();
    }
}
