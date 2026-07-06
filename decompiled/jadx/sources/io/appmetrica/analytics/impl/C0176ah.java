package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.ah, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0176ah extends Qg {

    /* renamed from: b, reason: collision with root package name */
    public final C0729we f10929b;

    /* renamed from: c, reason: collision with root package name */
    public final ProtobufStateStorage f10930c;

    /* renamed from: d, reason: collision with root package name */
    public final C0792z2 f10931d;

    /* renamed from: e, reason: collision with root package name */
    public final C0239d2 f10932e;

    /* renamed from: f, reason: collision with root package name */
    public final C0617s2 f10933f;

    public C0176ah(Y4 y4, C0729we c0729we) {
        this(y4, c0729we, ((Qm) Om.a(U1.class)).create(y4.getContext()), new C0792z2(y4.getContext()), new C0239d2(), new C0617s2(y4.getContext()));
    }

    public C0176ah(Y4 y4, C0729we c0729we, ProtobufStateStorage protobufStateStorage, C0792z2 c0792z2, C0239d2 c0239d2, C0617s2 c0617s2) {
        super(y4);
        this.f10929b = c0729we;
        this.f10930c = protobufStateStorage;
        this.f10931d = c0792z2;
        this.f10932e = c0239d2;
        this.f10933f = c0617s2;
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        Y4 y4 = this.a;
        y4.f10811b.toString();
        if (!y4.f10829t.c() || !y4.x()) {
            return false;
        }
        U1 u12 = (U1) this.f10930c.read();
        List list = u12.a;
        C0767y2 c0767y2 = u12.f10632b;
        C0792z2 c0792z2 = this.f10931d;
        c0792z2.getClass();
        U1 u13 = null;
        C0767y2 a = AndroidUtils.isApiAchieved(28) ? C0692v2.a(c0792z2.a, c0792z2.f12231b) : null;
        List list2 = u12.f10633c;
        List list3 = (List) SystemServiceUtils.accessSystemServiceSafelyOrDefault(this.f10933f.a, Application.s("𥉉"), Application.s("𥳐"), Collections.emptyList(), new C0592r2());
        C0729we c0729we = this.f10929b;
        Context context = this.a.a;
        c0729we.getClass();
        ArrayList a3 = new Oi(context, new SafePackageManager()).a();
        if (CollectionUtils.areCollectionsEqual(a3, list)) {
            a3 = null;
        }
        if (a3 != null || !ko.a(c0767y2, a) || !CollectionUtils.areCollectionsEqual(list2, list3)) {
            if (a3 != null) {
                list = a3;
            }
            u13 = new U1(list, a, list3);
        }
        if (u13 != null) {
            C0450l9 c0450l9 = y4.f10823n;
            Q5 a5 = Q5.a(q5, u13.a, u13.f10632b, this.f10932e, u13.f10633c);
            c0450l9.a(a5, Qk.a(c0450l9.f11604c.b(a5), a5.f10496i));
            long currentTimeSeconds = c0450l9.f11610i.currentTimeSeconds();
            c0450l9.f11612k = currentTimeSeconds;
            c0450l9.a.a(currentTimeSeconds).b();
            this.f10930c.save(u13);
            return false;
        }
        if (!y4.A()) {
            return false;
        }
        C0450l9 c0450l92 = y4.f10823n;
        Q5 a6 = Q5.a(q5, u12.a, u12.f10632b, this.f10932e, u12.f10633c);
        c0450l92.a(a6, Qk.a(c0450l92.f11604c.b(a6), a6.f10496i));
        long currentTimeSeconds2 = c0450l92.f11610i.currentTimeSeconds();
        c0450l92.f11612k = currentTimeSeconds2;
        c0450l92.a.a(currentTimeSeconds2).b();
        return false;
    }
}
