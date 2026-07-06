package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.AppMetricaConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class Af implements Parcelable {
    public final ContentValues a;

    /* renamed from: b, reason: collision with root package name */
    public final ResultReceiver f9935b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f9934c = UUID.randomUUID().toString();
    public static final Parcelable.Creator<Af> CREATOR = new C0805zf();

    public Af(ContentValues contentValues, ResultReceiver resultReceiver) {
        this.a = contentValues == null ? new ContentValues() : contentValues;
        this.f9935b = resultReceiver;
    }

    public Af(Context context, ResultReceiver resultReceiver) {
        ContentValues contentValues = new ContentValues();
        this.a = contentValues;
        contentValues.put(Application.s("\uf6c6"), Integer.valueOf(Process.myPid()));
        contentValues.put(Application.s("\uf6c7"), f9934c);
        contentValues.put(Application.s("\uf6c8"), Integer.valueOf(AppMetrica.getLibraryApiLevel()));
        contentValues.put(Application.s("\uf6c9"), context.getPackageName());
        this.f9935b = resultReceiver;
    }

    public Af(Af af) {
        synchronized (af) {
            this.a = new ContentValues(af.a);
            this.f9935b = af.f9935b;
        }
    }

    public final HashMap a() {
        return AbstractC0351hb.c(this.a.getAsString(Application.s("\uf6ca")));
    }

    public final void a(AppMetricaConfig appMetricaConfig) {
        Object obj = appMetricaConfig.additionalConfig.get(Application.s("\uf6cb"));
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            HashMap b2 = Em.b(map);
            synchronized (this) {
                this.a.put(Application.s("\uf6ca"), AbstractC0351hb.b(b2));
            }
        }
    }

    public final ArrayList b() {
        String asString = this.a.getAsString(Application.s("\uf6cc"));
        if (TextUtils.isEmpty(asString)) {
            return null;
        }
        return AbstractC0351hb.b(asString);
    }

    public final void b(AppMetricaConfig appMetricaConfig) {
        List<String> list = appMetricaConfig.customHosts;
        if (list != null) {
            synchronized (this) {
                this.a.put(Application.s("\uf6cc"), ko.a((Collection) list) ? null : new JSONArray((Collection) list).toString());
            }
        }
    }

    public final String c() {
        return this.a.getAsString(Application.s("\uf6cd"));
    }

    public final void c(AppMetricaConfig appMetricaConfig) {
        String str = (String) appMetricaConfig.additionalConfig.get(Application.s("\uf6ce"));
        if (str != null) {
            synchronized (this) {
                this.a.put(Application.s("\uf6cd"), str);
            }
            i();
        }
    }

    public final String d() {
        return this.a.getAsString(Application.s("\uf6cf"));
    }

    public final void d(AppMetricaConfig appMetricaConfig) {
        if (appMetricaConfig != null) {
            synchronized (this) {
                b(appMetricaConfig);
                a(appMetricaConfig);
                c(appMetricaConfig);
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.a.getAsString(Application.s("\uf6c9"));
    }

    public final Integer f() {
        return this.a.getAsInteger(Application.s("\uf6c6"));
    }

    public final String g() {
        return this.a.getAsString(Application.s("\uf6c7"));
    }

    public final boolean h() {
        return this.a.containsKey(Application.s("\uf6cc"));
    }

    public final synchronized void i() {
        this.a.put(Application.s("\uf6cf"), Application.s("\uf6d0"));
    }

    public final String toString() {
        return Application.s("\uf6d1") + this.a + Application.s("\uf6d2") + this.f9935b + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(Application.s("\uf6d3"), this.a);
        bundle.putParcelable(Application.s("\uf6d4"), this.f9935b);
        parcel.writeBundle(bundle);
    }
}
