package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;

/* renamed from: io.appmetrica.analytics.impl.dm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0259dm {
    public final ProtobufStateStorage a;

    /* renamed from: b, reason: collision with root package name */
    public final vo f11148b;

    public C0259dm(Context context) {
        this(((Qm) Om.a(C0387im.class)).create(context), C0526oa.k().D().a());
    }

    public C0259dm(ProtobufStateStorage protobufStateStorage, vo voVar) {
        this.a = protobufStateStorage;
        this.f11148b = voVar;
    }
}
