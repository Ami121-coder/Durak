package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;
import java.util.concurrent.Executor;

/* renamed from: io.appmetrica.analytics.impl.h6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0346h6 implements Consumer {
    public final Executor a;

    /* renamed from: b, reason: collision with root package name */
    public final Tg f11348b;

    public C0346h6(Context context, InterfaceC0268e6 interfaceC0268e6, EnumC0222cb enumC0222cb, Zk zk, Executor executor, String str) {
        this.a = executor;
        this.f11348b = new Tg(context, interfaceC0268e6, enumC0222cb, zk);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void consume(File file) {
        if (file == null) {
            return;
        }
        Executor executor = this.a;
        Tg tg = this.f11348b;
        C0527ob c0527ob = tg.f10607c;
        Consumer consumer = tg.f10609e;
        Context context = tg.a;
        if (C0169aa.f10923c == null) {
            synchronized (kotlin.jvm.internal.s.b(C0169aa.class)) {
                try {
                    if (C0169aa.f10923c == null) {
                        C0169aa.f10923c = new C0169aa(context);
                    }
                    z6.q qVar = z6.q.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0169aa c0169aa = C0169aa.f10923c;
        if (c0169aa == null) {
            kotlin.jvm.internal.p.w(Application.s("﮻"));
            c0169aa = null;
        }
        executor.execute(new Sf(file, c0527ob, c0527ob, consumer, c0169aa, tg.f10606b));
    }
}
