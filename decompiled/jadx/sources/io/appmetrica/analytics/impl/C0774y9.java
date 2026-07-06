package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: io.appmetrica.analytics.impl.y9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0774y9 {
    public final ReentrantLock a;

    /* renamed from: b, reason: collision with root package name */
    public final Z9 f12225b;

    public C0774y9(Context context, String str) {
        this(new ReentrantLock(), new Z9(context, str));
    }

    public C0774y9(ReentrantLock reentrantLock, Z9 z9) {
        this.a = reentrantLock;
        this.f12225b = z9;
    }

    public final void a() {
        this.a.lock();
        this.f12225b.a();
    }

    public final void b() {
        this.f12225b.b();
        this.a.unlock();
    }

    public final void c() {
        Z9 z9 = this.f12225b;
        synchronized (z9) {
            z9.b();
            z9.a.delete();
        }
        this.a.unlock();
    }
}
