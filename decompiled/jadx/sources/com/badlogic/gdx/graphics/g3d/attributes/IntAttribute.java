package com.badlogic.gdx.graphics.g3d.attributes;

import com.badlogic.gdx.graphics.g3d.Attribute;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class IntAttribute extends Attribute {
    public int value;
    public static final String CullFaceAlias = Application.s("ހ");
    public static final long CullFace = Attribute.register(Application.s("ހ"));

    public IntAttribute(long j2) {
        super(j2);
    }

    public IntAttribute(long j2, int i4) {
        super(j2);
        this.value = i4;
    }

    public static IntAttribute createCullFace(int i4) {
        return new IntAttribute(CullFace, i4);
    }

    @Override // java.lang.Comparable
    public int compareTo(Attribute attribute) {
        long j2 = this.type;
        long j4 = attribute.type;
        return j2 != j4 ? (int) (j2 - j4) : this.value - ((IntAttribute) attribute).value;
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public Attribute copy() {
        return new IntAttribute(this.type, this.value);
    }

    @Override // com.badlogic.gdx.graphics.g3d.Attribute
    public int hashCode() {
        return (super.hashCode() * 983) + this.value;
    }
}
