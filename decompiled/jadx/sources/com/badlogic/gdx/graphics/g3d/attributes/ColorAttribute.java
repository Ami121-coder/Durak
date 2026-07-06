package com.badlogic.gdx.graphics.g3d.attributes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g3d.Attribute;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ColorAttribute extends Attribute {
    public static final long Ambient;
    public static final long AmbientLight;
    public static final long Diffuse;
    public static final long Emissive;
    public static final long Fog;
    protected static long Mask;
    public static final long Reflection;
    public static final long Specular;
    public final Color color;
    public static final String AmbientLightAlias = Application.s("ݱ");
    public static final String DiffuseAlias = Application.s("ݲ");
    public static final String ReflectionAlias = Application.s("ݳ");
    public static final String SpecularAlias = Application.s("ݴ");
    public static final String FogAlias = Application.s("ݵ");
    public static final String AmbientAlias = Application.s("ݶ");
    public static final String EmissiveAlias = Application.s("ݷ");

    static {
        long register = Attribute.register(Application.s("ݲ"));
        Diffuse = register;
        long register2 = Attribute.register(Application.s("ݴ"));
        Specular = register2;
        long register3 = Attribute.register(Application.s("ݶ"));
        Ambient = register3;
        long register4 = Attribute.register(Application.s("ݷ"));
        Emissive = register4;
        long register5 = Attribute.register(Application.s("ݳ"));
        Reflection = register5;
        long register6 = Attribute.register(Application.s("ݱ"));
        AmbientLight = register6;
        long register7 = Attribute.register(Application.s("ݵ"));
        Fog = register7;
        Mask = register | register3 | register2 | register4 | register5 | register6 | register7;
    }

    public ColorAttribute(long j2) {
        super(j2);
        this.color = new Color();
        if (!is(j2)) {
            throw new GdxRuntimeException(Application.s("ݸ"));
        }
    }

    public ColorAttribute(long j2, float f4, float f5, float f6, float f7) {
        this(j2);
        this.color.set(f4, f5, f6, f7);
    }

    public ColorAttribute(long j2, Color color) {
        this(j2);
        if (color != null) {
            this.color.set(color);
        }
    }

    public ColorAttribute(ColorAttribute colorAttribute) {
        this(colorAttribute.type, colorAttribute.color);
    }

    public static final ColorAttribute createAmbient(float f4, float f5, float f6, float f7) {
        return new ColorAttribute(Ambient, f4, f5, f6, f7);
    }

    public static final ColorAttribute createAmbient(Color color) {
        return new ColorAttribute(Ambient, color);
    }

    public static final ColorAttribute createAmbientLight(float f4, float f5, float f6, float f7) {
        return new ColorAttribute(AmbientLight, f4, f5, f6, f7);
    }

    public static final ColorAttribute createAmbientLight(Color color) {
        return new ColorAttribute(AmbientLight, color);
    }

    public static final ColorAttribute createDiffuse(float f4, float f5, float f6, float f7) {
        return new ColorAttribute(Diffuse, f4, f5, f6, f7);
    }

    public static final ColorAttribute createDiffuse(Color color) {
        return new ColorAttribute(Diffuse, color);
    }

    public static final ColorAttribute createEmissive(float f4, float f5, float f6, float f7) {
        return new ColorAttribute(Emissive, f4, f5, f6, f7);
    }

    public static final ColorAttribute createEmissive(Color color) {
        return new ColorAttribute(Emissive, color);
    }

    public static final ColorAttribute createFog(float f4, float f5, float f6, float f7) {
        return new ColorAttribute(Fog, f4, f5, f6, f7);
    }

    public static final ColorAttribute createFog(Color color) {
        return new ColorAttribute(Fog, color);
    }

    public static final ColorAttribute createReflection(float f4, float f5, float f6, float f7) {
        return new ColorAttribute(Reflection, f4, f5, f6, f7);
    }

    public static final ColorAttribute createReflection(Color color) {
        return new ColorAttribute(Reflection, color);
    }

    public static final ColorAttribute createSpecular(float f4, float f5, float f6, float f7) {
        return new ColorAttribute(Specular, f4, f5, f6, f7);
    }

    public static final ColorAttribute createSpecular(Color color) {
        return new ColorAttribute(Specular, color);
    }

    public static final boolean is(long j2) {
        return (j2 & Mask) != 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(Attribute attribute) {
        long j2 = this.type;
        long j4 = attribute.type;
        return j2 != j4 ? (int) (j2 - j4) : ((ColorAttribute) attribute).color.toIntBits() - this.color.toIntBits();
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public Attribute copy() {
        return new ColorAttribute(this);
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public int hashCode() {
        return (super.hashCode() * 953) + this.color.toIntBits();
    }
}
