package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.appmetrica.analytics.impl.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0261e {

    /* renamed from: g, reason: collision with root package name */
    public static final long f11152g = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: h, reason: collision with root package name */
    public static final String f11153h = Application.s("ﭥ") + ThreadFactoryC0803zd.a.incrementAndGet();
    public final CopyOnWriteArrayList a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f11154b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f11155c;

    /* renamed from: d, reason: collision with root package name */
    public C0236d f11156d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f11157e;

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f11158f;

    public C0261e(Eb eb) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.a = copyOnWriteArrayList;
        this.f11154b = new AtomicInteger();
        this.f11155c = new Handler(Looper.getMainLooper());
        this.f11157e = new AtomicBoolean();
        this.f11158f = new Runnable() { // from class: io.appmetrica.analytics.impl.fq
            @Override // java.lang.Runnable
            public final void run() {
                C0261e.this.a();
            }
        };
        copyOnWriteArrayList.add(eb);
    }

    public final /* synthetic */ void a() {
        this.f11157e.set(true);
    }

    public final synchronized void a(int i4) {
        AtomicInteger atomicInteger = this.f11154b;
        int i5 = 5;
        if (i4 >= 5) {
            i5 = i4;
        }
        atomicInteger.set(i5);
        if (this.f11156d == null) {
            C0236d c0236d = new C0236d(this);
            this.f11156d = c0236d;
            try {
                c0236d.setName(f11153h);
            } catch (SecurityException unused) {
            }
            this.f11156d.start();
            PublicLogger.getAnonymousInstance().info(Application.s("ﭦ"), Integer.valueOf(i4));
        }
    }

    public final synchronized void b() {
        C0236d c0236d = this.f11156d;
        if (c0236d != null) {
            c0236d.a.set(false);
            this.f11156d = null;
            PublicLogger.getAnonymousInstance().info(Application.s("ﭧ"), new Object[0]);
        }
    }
}
