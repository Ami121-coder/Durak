package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.idsync.internal.model.IdSyncConfig;
import java.util.ArrayList;

/* renamed from: io.appmetrica.analytics.idsync.impl.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0155e implements ProtobufConverter {
    public final C a = new C();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final m fromModel(IdSyncConfig idSyncConfig) {
        m mVar = new m();
        mVar.a = idSyncConfig.getEnabled();
        l lVar = new l();
        lVar.a = idSyncConfig.getLaunchDelay();
        int size = idSyncConfig.getRequests().size();
        k[] kVarArr = new k[size];
        for (int i4 = 0; i4 < size; i4++) {
            kVarArr[i4] = this.a.fromModel(idSyncConfig.getRequests().get(i4));
        }
        lVar.f9882b = kVarArr;
        mVar.f9886b = lVar;
        return mVar;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final IdSyncConfig toModel(m mVar) {
        l lVar = mVar.f9886b;
        if (lVar == null) {
            lVar = new l();
        }
        boolean z4 = mVar.a;
        long j2 = lVar.a;
        k[] kVarArr = lVar.f9882b;
        ArrayList arrayList = new ArrayList(kVarArr.length);
        for (k kVar : kVarArr) {
            arrayList.add(this.a.toModel(kVar));
        }
        return new IdSyncConfig(z4, j2, arrayList);
    }
}
