package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class K1 {
    public final C0576qa a = new C0576qa();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f10266b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f10267c = new LinkedHashMap();

    public static int a(Intent intent) {
        Uri data = intent.getData();
        if (data != null && kotlin.jvm.internal.p.e(data.getPath(), Application.s("\uf825"))) {
            try {
                String queryParameter = data.getQueryParameter(Application.s("\uf826"));
                kotlin.jvm.internal.p.f(queryParameter);
                return Integer.parseInt(queryParameter);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    public static final boolean a(K1 k12, Intent intent) {
        Collection collection;
        k12.getClass();
        String action = intent.getAction();
        String s4 = Application.s("\uf827");
        return kotlin.jvm.internal.p.e(s4, action) && ((collection = (Collection) k12.a.a.get(s4)) == null || collection.size() == 0);
    }

    public static final boolean b(K1 k12, Intent intent) {
        Collection collection;
        k12.getClass();
        String action = intent.getAction();
        String s4 = Application.s("\uf827");
        return kotlin.jvm.internal.p.e(s4, action) && (collection = (Collection) k12.a.a.get(s4)) != null && collection.size() == 1;
    }

    public static final boolean c(K1 k12, Intent intent) {
        k12.getClass();
        return kotlin.jvm.internal.p.e(Application.s("\uf827"), intent.getAction());
    }

    public final void a() {
    }

    public final void a(Intent intent, int i4) {
    }

    public final void a(Intent intent, int i4, int i5) {
    }

    public final void a(Configuration configuration) {
    }

    public final void a(J1 j12) {
        this.f10267c.put(j12, new I1() { // from class: io.appmetrica.analytics.impl.hp
            @Override // io.appmetrica.analytics.impl.I1
            public final boolean a(Intent intent) {
                return K1.a(K1.this, intent);
            }
        });
    }

    public final void b() {
    }

    public final void b(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.a.a(action, Integer.valueOf(a(intent)));
            }
            for (Map.Entry entry : this.f10266b.entrySet()) {
                J1 j12 = (J1) entry.getKey();
                if (((I1) entry.getValue()).a(intent)) {
                    j12.a(intent);
                }
            }
        }
    }

    public final void b(J1 j12) {
        this.f10266b.put(j12, new I1() { // from class: io.appmetrica.analytics.impl.ip
            @Override // io.appmetrica.analytics.impl.I1
            public final boolean a(Intent intent) {
                return K1.b(K1.this, intent);
            }
        });
    }

    public final void c(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.a.a(action, Integer.valueOf(a(intent)));
            }
            for (Map.Entry entry : this.f10266b.entrySet()) {
                J1 j12 = (J1) entry.getKey();
                if (((I1) entry.getValue()).a(intent)) {
                    j12.a(intent);
                }
            }
        }
    }

    public final void c(J1 j12) {
        this.f10266b.put(j12, new I1() { // from class: io.appmetrica.analytics.impl.jp
            @Override // io.appmetrica.analytics.impl.I1
            public final boolean a(Intent intent) {
                return K1.c(K1.this, intent);
            }
        });
    }

    public final void d(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                C0576qa c0576qa = this.a;
                Integer valueOf = Integer.valueOf(a(intent));
                Collection collection = (Collection) c0576qa.a.get(action);
                if (collection != null && collection.remove(valueOf)) {
                    if (collection.isEmpty() && c0576qa.f11864b) {
                        c0576qa.a.remove(action);
                    }
                    new ArrayList(collection);
                }
            }
            for (Map.Entry entry : this.f10267c.entrySet()) {
                J1 j12 = (J1) entry.getKey();
                if (((I1) entry.getValue()).a(intent)) {
                    j12.a(intent);
                }
            }
        }
    }
}
