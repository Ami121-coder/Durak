package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.location.Location;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.ExternalAttribution;
import java.util.List;

/* loaded from: classes4.dex */
public interface Ja extends Ea, Ic {
    void a(Activity activity);

    @Override // io.appmetrica.analytics.impl.Ic
    /* synthetic */ void a(Location location);

    void a(AnrListener anrListener);

    void a(ExternalAttribution externalAttribution);

    void a(Go go);

    void a(EnumC0490n enumC0490n);

    @Override // io.appmetrica.analytics.impl.Ic
    /* synthetic */ void a(String str);

    @Override // io.appmetrica.analytics.impl.Ic
    /* synthetic */ void a(String str, String str2);

    void a(String str, boolean z4);

    @Override // io.appmetrica.analytics.impl.Ic
    /* synthetic */ void a(boolean z4);

    @Override // io.appmetrica.analytics.impl.Ic
    /* synthetic */ void a(boolean z4, boolean z5);

    void b(Activity activity);

    @Override // io.appmetrica.analytics.impl.Ea
    /* synthetic */ void b(String str);

    @Override // io.appmetrica.analytics.impl.Ea
    /* synthetic */ void b(String str, String str2);

    @Override // io.appmetrica.analytics.impl.Ea
    /* synthetic */ boolean b();

    void c();

    void c(String str);

    List<String> f();
}
