package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Pair;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.net.HttpStatus;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.event.CounterReportApi;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionState;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class Q5 implements CounterReportApi, Parcelable {
    public static final Parcelable.Creator<Q5> CREATOR = new P5();
    protected String a;

    /* renamed from: b, reason: collision with root package name */
    protected String f10489b;

    /* renamed from: c, reason: collision with root package name */
    public String f10490c;

    /* renamed from: d, reason: collision with root package name */
    public int f10491d;

    /* renamed from: e, reason: collision with root package name */
    public int f10492e;

    /* renamed from: f, reason: collision with root package name */
    public Pair f10493f;

    /* renamed from: g, reason: collision with root package name */
    public int f10494g;

    /* renamed from: h, reason: collision with root package name */
    public String f10495h;

    /* renamed from: i, reason: collision with root package name */
    public long f10496i;

    /* renamed from: j, reason: collision with root package name */
    public long f10497j;

    /* renamed from: k, reason: collision with root package name */
    public EnumC0272ea f10498k;

    /* renamed from: l, reason: collision with root package name */
    public EnumC0500n9 f10499l;

    /* renamed from: m, reason: collision with root package name */
    public Bundle f10500m;

    /* renamed from: n, reason: collision with root package name */
    public Boolean f10501n;

    /* renamed from: o, reason: collision with root package name */
    public Integer f10502o;

    /* renamed from: p, reason: collision with root package name */
    public Map f10503p;

    public Q5() {
        this("", 0);
    }

    public Q5(String str, int i4) {
        this("", str, i4);
    }

    public Q5(String str, String str2, int i4) {
        this(str, str2, i4, new SystemTimeProvider());
    }

    public Q5(String str, String str2, int i4, SystemTimeProvider systemTimeProvider) {
        this.f10498k = EnumC0272ea.f11187b;
        this.f10503p = new HashMap();
        this.a = str2;
        this.f10491d = i4;
        this.f10489b = str;
        this.f10496i = systemTimeProvider.elapsedRealtime();
        this.f10497j = systemTimeProvider.currentTimeMillis();
    }

    public static Pair a(Bundle bundle) {
        String s4 = Application.s("\uf881");
        if (bundle.containsKey(s4)) {
            String s5 = Application.s("\uf882");
            if (bundle.containsKey(s5)) {
                return new Pair(bundle.getString(s4), bundle.getString(s5));
            }
        }
        return null;
    }

    public static Q5 a() {
        Q5 q5 = new Q5("", 0);
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        q5.f10491d = GL20.GL_COLOR_BUFFER_BIT;
        return q5;
    }

    public static Q5 a(Q5 q5) {
        return a(q5, EnumC0222cb.f11048g);
    }

    public static Q5 a(Q5 q5, N9 n9) {
        Q5 a = a(q5, EnumC0222cb.B);
        a.setValueBytes(MessageNano.toByteArray(new C0575q9().fromModel(new C0550p9((String) n9.f10398b.a()))));
        a.f10497j = q5.f10497j;
        a.f10496i = q5.f10496i;
        return a;
    }

    public static Q5 a(Q5 q5, EnumC0222cb enumC0222cb) {
        Q5 d3 = d(q5);
        d3.f10491d = enumC0222cb.a;
        return d3;
    }

    public static Q5 a(Q5 q5, String str) {
        Q5 d3 = d(q5);
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        d3.f10491d = 12289;
        d3.setValue(str);
        return d3;
    }

    public static Q5 a(Q5 q5, Collection<PermissionState> collection, C0767y2 c0767y2, C0239d2 c0239d2, List<String> list) {
        String str;
        String s4;
        Q5 d3 = d(q5);
        try {
            JSONArray jSONArray = new JSONArray();
            for (PermissionState permissionState : collection) {
                jSONArray.put(new JSONObject().put(Application.s("\uf883"), permissionState.name).put(Application.s("\uf884"), permissionState.granted));
            }
            JSONObject jSONObject = new JSONObject();
            if (c0767y2 != null) {
                jSONObject.put(Application.s("\uf885"), c0767y2.f12201b);
                String s5 = Application.s("\uf886");
                EnumC0742x2 enumC0742x2 = c0767y2.a;
                c0239d2.getClass();
                if (enumC0742x2 != null) {
                    int ordinal = enumC0742x2.ordinal();
                    if (ordinal == 0) {
                        s4 = Application.s("\uf88c");
                    } else if (ordinal == 1) {
                        s4 = Application.s("\uf88b");
                    } else if (ordinal == 2) {
                        s4 = Application.s("\uf88a");
                    } else if (ordinal == 3) {
                        s4 = Application.s("\uf889");
                    } else if (ordinal == 4) {
                        s4 = Application.s("\uf888");
                    } else if (ordinal == 5) {
                        s4 = Application.s("\uf887");
                    }
                    jSONObject.put(s5, s4);
                }
                s4 = null;
                jSONObject.put(s5, s4);
            }
            str = new JSONObject().put(Application.s("\uf88d"), jSONArray).put(Application.s("\uf88e"), jSONObject).put(Application.s("\uf88f"), new JSONArray((Collection) list)).toString();
        } catch (Throwable unused) {
            str = "";
        }
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        d3.f10491d = 12288;
        d3.setValue(str);
        return d3;
    }

    public static Q5 a(String str) {
        Q5 q5 = new Q5("", 0);
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        q5.f10491d = 12320;
        q5.f10489b = str;
        q5.f10499l = EnumC0500n9.f11714c;
        return q5;
    }

    public static Q5 b(Bundle bundle) {
        if (bundle != null) {
            try {
                Q5 q5 = (Q5) bundle.getParcelable(Application.s("\uf890"));
                if (q5 != null) {
                    return q5;
                }
            } catch (Throwable unused) {
                return new Q5("", 0);
            }
        }
        return new Q5("", 0);
    }

    public static Q5 b(Q5 q5) {
        return a(q5, EnumC0222cb.A);
    }

    public static Q5 c(Q5 q5) {
        return a(q5, EnumC0222cb.f11045d);
    }

    public static Q5 d(Q5 q5) {
        Q5 q52 = new Q5("", 0);
        q52.f10497j = q5.f10497j;
        q52.f10496i = q5.f10496i;
        q52.f10493f = q5.f10493f;
        q52.f10490c = q5.f10490c;
        q52.f10500m = q5.f10500m;
        q52.f10503p = q5.f10503p;
        q52.f10495h = q5.f10495h;
        return q52;
    }

    public static Q5 e(Q5 q5) {
        return a(q5, EnumC0222cb.F);
    }

    public final void a(long j2) {
        this.f10496i = j2;
    }

    public final void a(EnumC0272ea enumC0272ea) {
        this.f10498k = enumC0272ea;
    }

    public final void a(EnumC0500n9 enumC0500n9) {
        this.f10499l = enumC0500n9;
    }

    public final void a(Boolean bool) {
        this.f10501n = bool;
    }

    public final void a(Integer num) {
        this.f10502o = num;
    }

    public final void a(String str, String str2) {
        if (this.f10493f == null) {
            this.f10493f = new Pair(str, str2);
        }
    }

    public final Pair<String, String> b() {
        return this.f10493f;
    }

    public final void b(long j2) {
        this.f10497j = j2;
    }

    public final void b(String str) {
        this.f10490c = str;
    }

    public final Boolean c() {
        return this.f10501n;
    }

    public final void c(Bundle bundle) {
        this.f10500m = bundle;
    }

    public void c(String str) {
        this.f10495h = str;
    }

    public final long d() {
        return this.f10496i;
    }

    public final Bundle d(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putParcelable(Application.s("\uf890"), this);
        return bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final long e() {
        return this.f10497j;
    }

    public final String f() {
        return this.f10490c;
    }

    public final EnumC0272ea g() {
        return this.f10498k;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final int getBytesTruncated() {
        return this.f10494g;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final int getCustomType() {
        return this.f10492e;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final Map<String, byte[]> getExtras() {
        return this.f10503p;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final String getName() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final int getType() {
        return this.f10491d;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final String getValue() {
        return this.f10489b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final byte[] getValueBytes() {
        String str = this.f10489b;
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    public final Integer h() {
        return this.f10502o;
    }

    public final Bundle i() {
        return this.f10500m;
    }

    public final String j() {
        return this.f10495h;
    }

    public final EnumC0500n9 k() {
        return this.f10499l;
    }

    public final boolean l() {
        return this.a == null;
    }

    public final boolean m() {
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        return -1 == this.f10491d;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setBytesTruncated(int i4) {
        this.f10494g = i4;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setCustomType(int i4) {
        this.f10492e = i4;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setExtras(Map<String, byte[]> map) {
        this.f10503p = map;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public void setName(String str) {
        this.a = str;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setType(int i4) {
        this.f10491d = i4;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public void setValue(String str) {
        this.f10489b = str;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public void setValueBytes(byte[] bArr) {
        this.f10489b = bArr == null ? null : new String(Base64.encode(bArr, 0));
    }

    public final String toString() {
        Locale locale = Locale.US;
        String str = this.a;
        String str2 = EnumC0222cb.a(this.f10491d).f11068b;
        String str3 = this.f10489b;
        if (str3 == null) {
            str3 = null;
        } else if (str3.length() > 500) {
            str3 = str3.substring(0, HttpStatus.SC_INTERNAL_SERVER_ERROR);
        }
        return String.format(locale, Application.s("\uf891"), str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        Bundle bundle = new Bundle();
        bundle.putString(Application.s("\uf892"), this.a);
        bundle.putString(Application.s("\uf893"), this.f10489b);
        bundle.putInt(Application.s("\uf894"), this.f10491d);
        bundle.putInt(Application.s("\uf895"), this.f10492e);
        bundle.putInt(Application.s("\uf896"), this.f10494g);
        bundle.putString(Application.s("\uf897"), this.f10495h);
        bundle.putInt(Application.s("\uf898"), this.f10498k.a);
        Bundle bundle2 = this.f10500m;
        if (bundle2 != null) {
            bundle.putParcelable(Application.s("\uf899"), bundle2);
        }
        String str = this.f10490c;
        if (str != null) {
            bundle.putString(Application.s("\uf89a"), str);
        }
        Pair pair = this.f10493f;
        if (pair != null) {
            bundle.putString(Application.s("\uf881"), (String) pair.first);
            bundle.putString(Application.s("\uf882"), (String) pair.second);
        }
        bundle.putLong(Application.s("\uf89b"), this.f10496i);
        bundle.putLong(Application.s("\uf89c"), this.f10497j);
        EnumC0500n9 enumC0500n9 = this.f10499l;
        if (enumC0500n9 != null) {
            bundle.putInt(Application.s("\uf89d"), enumC0500n9.a);
        }
        Boolean bool = this.f10501n;
        if (bool != null) {
            bundle.putBoolean(Application.s("\uf89e"), bool.booleanValue());
        }
        Integer num = this.f10502o;
        if (num != null) {
            bundle.putInt(Application.s("\uf89f"), num.intValue());
        }
        bundle.putBundle(Application.s("\uf8a0"), CollectionUtils.mapToBundle(this.f10503p));
        parcel.writeBundle(bundle);
    }
}
