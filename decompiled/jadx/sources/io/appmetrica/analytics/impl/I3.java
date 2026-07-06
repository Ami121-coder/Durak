package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.internal.CounterConfiguration;

/* loaded from: classes4.dex */
public class I3 {
    public final Af a;

    /* renamed from: b, reason: collision with root package name */
    public final CounterConfiguration f10186b;

    public I3(Af af, CounterConfiguration counterConfiguration) {
        this.a = af;
        this.f10186b = counterConfiguration;
    }

    public static I3 a(Context context, Bundle bundle) {
        Af af;
        CounterConfiguration fromBundle;
        String str = Af.f9934c;
        if (bundle != null) {
            try {
                af = (Af) bundle.getParcelable(Application.s("\uf73a"));
            } catch (Throwable unused) {
            }
            fromBundle = CounterConfiguration.fromBundle(bundle);
            if (fromBundle == null && af != null && context.getPackageName().equals(af.a.getAsString(Application.s("\uf73b"))) && af.a.getAsInteger(Application.s("\uf73c")).intValue() == AppMetrica.getLibraryApiLevel()) {
                return new I3(af, fromBundle);
            }
            return null;
        }
        af = null;
        fromBundle = CounterConfiguration.fromBundle(bundle);
        if (fromBundle == null) {
        }
        return null;
    }

    public final Af a() {
        return this.a;
    }

    public final CounterConfiguration b() {
        return this.f10186b;
    }

    public final String toString() {
        return Application.s("\uf73d") + this.a + Application.s("\uf73e") + this.f10186b + '}';
    }
}
