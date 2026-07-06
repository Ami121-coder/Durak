package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import com.badlogic.gdx.graphics.GL20;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class Hc {

    /* renamed from: c, reason: collision with root package name */
    public static final SparseArray f10175c;
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10176b;

    static {
        SparseArray sparseArray = new SparseArray();
        f10175c = sparseArray;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        String s4 = Application.s("\uf7a2");
        String s5 = Application.s("\uf7a3");
        sparseArray.put(5891, new Hc(s5, s4));
        String s6 = Application.s("\uf7a4");
        sparseArray.put(GL20.GL_TEXTURE, new Hc(s5, s6));
        sparseArray.put(5889, new Hc(s5, s6));
        String s7 = Application.s("\uf7a5");
        sparseArray.put(5897, new Hc(s7, s6));
        sparseArray.put(5898, new Hc(s7, s6));
    }

    public Hc(String str, String str2) {
        this.a = str;
        this.f10176b = str2;
    }
}
