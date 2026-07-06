package io.appmetrica.analytics.impl;

import android.content.Context;

/* loaded from: classes4.dex */
public abstract class Bi {
    protected final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10002b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10003c;

    public Bi(Context context, String str, String str2) {
        this.a = context;
        this.f10002b = str;
        this.f10003c = str2;
    }

    public final Object a() {
        int identifier = this.a.getResources().getIdentifier(this.f10002b, this.f10003c, this.a.getPackageName());
        if (identifier == 0) {
            return null;
        }
        try {
            return a(identifier);
        } catch (Throwable unused) {
            return null;
        }
    }

    public abstract Object a(int i4);
}
