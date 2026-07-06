package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes4.dex */
public final class Tg {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final Zk f10606b;

    /* renamed from: c, reason: collision with root package name */
    public final C0527ob f10607c = new C0527ob();

    /* renamed from: d, reason: collision with root package name */
    public final C0570q4 f10608d = new C0570q4(new Yl(), new C0545p4(), null);

    /* renamed from: e, reason: collision with root package name */
    public final Consumer f10609e;

    public Tg(Context context, final InterfaceC0268e6 interfaceC0268e6, final EnumC0222cb enumC0222cb, Zk zk) {
        this.a = context;
        this.f10606b = zk;
        this.f10609e = new Consumer() { // from class: io.appmetrica.analytics.impl.tp
            @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
            public final void consume(Object obj) {
                Tg.a(EnumC0222cb.this, interfaceC0268e6, this, (C0427kb) obj);
            }
        };
    }

    public static final void a(EnumC0222cb enumC0222cb, InterfaceC0268e6 interfaceC0268e6, Tg tg, C0427kb c0427kb) {
        String str = c0427kb.f11563h;
        Q3 q32 = new Q3(str, c0427kb.f11560e, c0427kb.f11561f, c0427kb.f11562g, c0427kb.f11564i);
        String str2 = c0427kb.f11557b;
        byte[] bArr = c0427kb.a;
        int i4 = c0427kb.f11558c;
        HashMap hashMap = c0427kb.f11559d;
        String str3 = c0427kb.f11565j;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(str);
        Set set = AbstractC0749x9.a;
        N3 n32 = new N3(bArr, str2, enumC0222cb.a, orCreatePublicLogger);
        n32.f10387q = hashMap;
        n32.f10494g = i4;
        n32.f10490c = str3;
        ((Rg) interfaceC0268e6).a(q32, n32, tg.f10608d);
    }
}
