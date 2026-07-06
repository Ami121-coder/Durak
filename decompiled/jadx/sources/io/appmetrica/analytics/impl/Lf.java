package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateSerializer;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* loaded from: classes4.dex */
public final class Lf implements ProtobufStateStorage {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final IBinaryDataHelper f10314b;

    /* renamed from: c, reason: collision with root package name */
    public final ProtobufStateSerializer f10315c;

    /* renamed from: d, reason: collision with root package name */
    public final ProtobufConverter f10316d;

    public Lf(String str, IBinaryDataHelper iBinaryDataHelper, ProtobufStateSerializer<MessageNano> protobufStateSerializer, ProtobufConverter<Object, MessageNano> protobufConverter) {
        this.a = str;
        this.f10314b = iBinaryDataHelper;
        this.f10315c = protobufStateSerializer;
        this.f10316d = protobufConverter;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage
    public final void delete() {
        this.f10314b.remove(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage
    public final Object read() {
        try {
            byte[] bArr = this.f10314b.get(this.a);
            if (bArr != null && bArr.length != 0) {
                return this.f10316d.toModel((MessageNano) this.f10315c.toState(bArr));
            }
            return this.f10316d.toModel((MessageNano) this.f10315c.defaultValue());
        } catch (Throwable unused) {
            return this.f10316d.toModel((MessageNano) this.f10315c.defaultValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage
    public final void save(Object obj) {
        this.f10314b.insert(this.a, this.f10315c.toByteArray((MessageNano) this.f10316d.fromModel(obj)));
    }
}
