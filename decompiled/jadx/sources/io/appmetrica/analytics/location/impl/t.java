package io.appmetrica.analytics.location.impl;

import android.location.Location;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
public final class t {
    public LocationFilter a;

    /* renamed from: d, reason: collision with root package name */
    public Location f12283d;

    /* renamed from: e, reason: collision with root package name */
    public long f12284e;

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f12282c = new CopyOnWriteArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final TimePassedChecker f12281b = new TimePassedChecker();

    public t(LocationFilter locationFilter) {
        this.a = locationFilter;
    }
}
