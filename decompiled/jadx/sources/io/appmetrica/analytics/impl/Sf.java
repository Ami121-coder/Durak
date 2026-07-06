package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import java.io.File;

/* loaded from: classes4.dex */
public final class Sf implements Runnable {
    public final File a;

    /* renamed from: b, reason: collision with root package name */
    public final Function f10558b;

    /* renamed from: c, reason: collision with root package name */
    public final Consumer f10559c;

    /* renamed from: d, reason: collision with root package name */
    public final Consumer f10560d;

    /* renamed from: e, reason: collision with root package name */
    public final C0169aa f10561e;

    /* renamed from: f, reason: collision with root package name */
    public final Zk f10562f;

    public Sf(File file, Function function, Consumer consumer, Consumer consumer2, C0169aa c0169aa, Zk zk) {
        this.a = file;
        this.f10558b = function;
        this.f10559c = consumer;
        this.f10560d = consumer2;
        this.f10561e = c0169aa;
        this.f10562f = zk;
    }

    public static final void a(File file) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.exists()) {
            C0774y9 b2 = this.f10561e.b(this.a.getName());
            Consumer consumer = this.f10559c;
            try {
                b2.a.lock();
                b2.f12225b.a();
            } catch (Throwable unused) {
            }
            if (!this.a.exists()) {
                consumer.consume(this.a);
                b2.c();
                C0169aa c0169aa = this.f10561e;
                String name = this.a.getName();
                synchronized (c0169aa) {
                    c0169aa.f10924b.remove(name);
                }
                return;
            }
            Object apply = this.f10558b.apply(this.a);
            if (apply != null) {
                if (this.f10562f.a(apply)) {
                    this.f10560d.consume(apply);
                } else {
                    consumer = new Consumer() { // from class: io.appmetrica.analytics.impl.qp
                        @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
                        public final void consume(Object obj) {
                            Sf.a((File) obj);
                        }
                    };
                }
            }
            consumer.consume(this.a);
            b2.c();
            this.f10561e.a(this.a.getName());
        }
    }
}
