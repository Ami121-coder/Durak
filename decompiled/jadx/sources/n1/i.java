package n1;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: h, reason: collision with root package name */
    private static final AtomicLong f12818h = new AtomicLong();
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final b1.h f12819b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f12820c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f12821d;

    /* renamed from: e, reason: collision with root package name */
    public final long f12822e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12823f;

    /* renamed from: g, reason: collision with root package name */
    public final long f12824g;

    public i(long j2, b1.h hVar, long j4) {
        this(j2, hVar, hVar.a, Collections.emptyMap(), j4, 0L, 0L);
    }

    public i(long j2, b1.h hVar, Uri uri, Map map, long j4, long j5, long j6) {
        this.a = j2;
        this.f12819b = hVar;
        this.f12820c = uri;
        this.f12821d = map;
        this.f12822e = j4;
        this.f12823f = j5;
        this.f12824g = j6;
    }

    public static long a() {
        return f12818h.getAndIncrement();
    }
}
