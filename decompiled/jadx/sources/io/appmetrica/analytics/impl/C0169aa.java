package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.aa, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0169aa {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0169aa f10923c;
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f10924b = new HashMap();

    public C0169aa(Context context) {
        this.a = context;
    }

    public static final C0169aa a(Context context) {
        if (f10923c == null) {
            synchronized (kotlin.jvm.internal.s.b(C0169aa.class)) {
                try {
                    if (f10923c == null) {
                        f10923c = new C0169aa(context);
                    }
                    z6.q qVar = z6.q.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0169aa c0169aa = f10923c;
        if (c0169aa != null) {
            return c0169aa;
        }
        kotlin.jvm.internal.p.w(Application.s("䀹"));
        return null;
    }

    public final synchronized void a(String str) {
        this.f10924b.remove(str);
    }

    public final synchronized C0774y9 b(String str) {
        Object obj;
        try {
            HashMap hashMap = this.f10924b;
            obj = hashMap.get(str);
            if (obj == null) {
                obj = new C0774y9(this.a, str);
                hashMap.put(str, obj);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C0774y9) obj;
    }
}
