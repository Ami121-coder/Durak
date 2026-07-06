package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public abstract class We {

    /* renamed from: c, reason: collision with root package name */
    public static final String f10768c = Application.s("龍");
    public final Ia a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10769b;

    public We(Ia ia, String str) {
        this.a = ia;
        this.f10769b = str;
    }

    public final int a(String str, int i4) {
        return this.a.getInt(str, i4);
    }

    public final long a(String str, long j2) {
        return this.a.getLong(str, j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends We> T a(String str, float f4) {
        synchronized (this) {
            this.a.a(str, f4);
        }
        return this;
    }

    public final <T extends We> T a(String str, List<String> list) {
        return (T) a(str, (String[]) list.toArray(new String[list.size()]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends We> T a(String str, String[] strArr) {
        String str2;
        try {
            JSONArray jSONArray = new JSONArray();
            for (String str3 : strArr) {
                jSONArray.put(str3);
            }
            str2 = jSONArray.toString();
        } catch (Throwable unused) {
            str2 = null;
        }
        this.a.a(str, str2);
        return this;
    }

    public final String a(String str, String str2) {
        return this.a.getString(str, str2);
    }

    public final boolean a(String str, boolean z4) {
        return this.a.getBoolean(str, z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends We> T b(String str, int i4) {
        synchronized (this) {
            this.a.a(i4, str);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends We> T b(String str, long j2) {
        synchronized (this) {
            this.a.a(str, j2);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends We> T b(String str, String str2) {
        synchronized (this) {
            this.a.a(str, str2);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends We> T b(String str, boolean z4) {
        synchronized (this) {
            this.a.a(str, z4);
        }
        return this;
    }

    public final void b() {
        synchronized (this) {
            this.a.b();
        }
    }

    public final boolean b(String str) {
        return this.a.a(str);
    }

    public final Xe c(String str) {
        return new Xe(str, this.f10769b);
    }

    public Set<String> c() {
        return this.a.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends We> T d(String str) {
        synchronized (this) {
            this.a.remove(str);
        }
        return this;
    }
}
