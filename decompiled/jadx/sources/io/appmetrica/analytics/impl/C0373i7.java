package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.system.NetworkType;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.i7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0373i7 {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11412b;

    /* renamed from: c, reason: collision with root package name */
    public final wo f11413c;

    /* renamed from: d, reason: collision with root package name */
    public final A8 f11414d;

    /* renamed from: e, reason: collision with root package name */
    public final C0366i0 f11415e;

    /* renamed from: f, reason: collision with root package name */
    public final K8 f11416f;

    /* renamed from: g, reason: collision with root package name */
    public final C0448l7 f11417g;

    /* renamed from: h, reason: collision with root package name */
    public final Q5 f11418h;

    public C0373i7(Context context, Sk sk, int i4, wo woVar, A8 a8, C0366i0 c0366i0, K8 k8, C0448l7 c0448l7) {
        this.a = context;
        this.f11412b = i4;
        this.f11413c = woVar;
        this.f11414d = a8;
        this.f11415e = c0366i0;
        this.f11416f = k8;
        this.f11417g = c0448l7;
        this.f11418h = a8.a;
    }

    public /* synthetic */ C0373i7(Context context, Sk sk, int i4, wo woVar, A8 a8, C0408jh c0408jh, C0366i0 c0366i0) {
        this(context, sk, i4, woVar, a8, c0366i0, new K8(), new C0448l7(c0408jh));
    }

    public static String b() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0514nn C = C0526oa.I.C();
        C0347h7 c0347h7 = new C0347h7(objectRef);
        synchronized (C) {
            C.f11735b.a(c0347h7);
        }
        return (String) objectRef.element;
    }

    public final C0269e7 a() {
        long optLong;
        Ho ho;
        Integer valueOf = Integer.valueOf(this.f11418h.f10492e);
        String name = this.f11418h.getName();
        String value = this.f11418h.getValue();
        wo woVar = this.f11413c;
        int i4 = this.f11412b;
        synchronized (woVar) {
            try {
                JSONObject a = woVar.a.a();
                JSONObject optJSONObject = a.optJSONObject(Application.s("\ufbc8"));
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                }
                optLong = optJSONObject.optLong(String.valueOf(i4));
                optJSONObject.put(String.valueOf(i4), 1 + optLong);
                woVar.a.a(a.put(Application.s("\ufbc8"), optJSONObject));
            } catch (Throwable th) {
                throw th;
            }
        }
        Long valueOf2 = Long.valueOf(optLong);
        C0448l7 c0448l7 = this.f11417g;
        c0448l7.getClass();
        Lb m4 = C0526oa.I.m();
        Location userLocation = m4.getUserLocation();
        if (userLocation != null) {
            int i5 = Ho.f10185b;
            Location location = new Location(userLocation);
            String provider = location.getProvider();
            location.setProvider("");
            ho = new Ho(location, provider);
        } else {
            Location systemLocation = m4.getSystemLocation();
            ho = systemLocation != null ? new Ho(new Location(systemLocation), "") : null;
        }
        boolean z4 = c0448l7.a.f11502d;
        Double valueOf3 = ho != null ? Double.valueOf(ho.getLatitude()) : null;
        Double valueOf4 = ho != null ? Double.valueOf(ho.getLongitude()) : null;
        Long valueOf5 = ho != null ? Long.valueOf(ho.getTime()) : null;
        Integer valueOf6 = ho != null ? Integer.valueOf((int) ho.getAccuracy()) : null;
        Integer valueOf7 = ho != null ? Integer.valueOf((int) ho.getBearing()) : null;
        Integer valueOf8 = ho != null ? Integer.valueOf((int) ho.getSpeed()) : null;
        C0398j7 c0398j7 = new C0398j7(Boolean.valueOf(z4), valueOf4, valueOf3, ho != null ? Integer.valueOf((int) ho.getAltitude()) : null, valueOf7, valueOf6, valueOf8, valueOf5, ho != null ? ho.getProvider() : null, ho != null ? ho.a : null);
        String str = this.f11418h.f10490c;
        C0366i0 c0366i0 = this.f11415e;
        String str2 = c0366i0.a;
        Long valueOf9 = Long.valueOf(c0366i0.f11405b);
        Integer valueOf10 = Integer.valueOf(this.f11418h.f10494g);
        Context context = this.a;
        Ce ce = Ge.a;
        Integer num = (Integer) Ge.f10152c.a((NetworkType) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService(Application.s("\ufbc9")), Application.s("\ufbca"), Application.s("\ufbcb"), NetworkType.UNDEFINED, new Fe()));
        num.intValue();
        String b2 = b();
        J8 j8 = this.f11414d.f9924b;
        Q5 q5 = this.f11418h;
        return new C0269e7(valueOf, name, value, valueOf2, c0398j7, str, str2, valueOf9, valueOf10, num, b2, j8, q5.f10495h, q5.f10498k, q5.f10499l, q5.f10501n, q5.f10502o, this.f11416f.fromModel(q5.f10503p));
    }
}
