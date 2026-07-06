package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.qh, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0583qh implements InterfaceC0539on {
    public final /* synthetic */ C0425k9 a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0657th f11870b;

    public C0583qh(C0657th c0657th, C0425k9 c0425k9) {
        this.f11870b = c0657th;
        this.a = c0425k9;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0539on
    public final void a(Object obj) {
        List list = (List) obj;
        C0425k9 c0425k9 = this.a;
        if (ko.a((Collection) list)) {
            return;
        }
        c0425k9.f11554d = new C0375i9[list.size()];
        for (int i4 = 0; i4 < list.size(); i4++) {
            C0361hl c0361hl = (C0361hl) list.get(i4);
            C0375i9[] c0375i9Arr = c0425k9.f11554d;
            Map map = Of.a;
            C0375i9 c0375i9 = new C0375i9();
            Integer num = c0361hl.a;
            if (num != null) {
                c0375i9.a = num.intValue();
            }
            Integer num2 = c0361hl.f11373b;
            if (num2 != null) {
                c0375i9.f11425b = num2.intValue();
            }
            if (!TextUtils.isEmpty(c0361hl.f11375d)) {
                c0375i9.f11426c = c0361hl.f11375d;
            }
            c0375i9.f11427d = c0361hl.f11374c;
            c0375i9Arr[i4] = c0375i9;
            this.f11870b.f11994g += CodedOutputByteBufferNano.computeMessageSizeNoTag(c0425k9.f11554d[i4]);
            this.f11870b.f11994g += CodedOutputByteBufferNano.computeTagSize(10);
        }
    }
}
