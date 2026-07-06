package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.oe, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0530oe implements InterfaceC0219c8 {
    public final C0629se a;

    /* renamed from: b, reason: collision with root package name */
    public final C0419k3 f11786b;

    /* renamed from: c, reason: collision with root package name */
    public final C0650ta f11787c;

    /* renamed from: d, reason: collision with root package name */
    public final If f11788d;

    public C0530oe() {
        this(new C0629se(), new C0419k3(), new C0650ta(100), new If());
    }

    public C0530oe(C0629se c0629se, C0419k3 c0419k3, C0650ta c0650ta, If r4) {
        this.a = c0629se;
        this.f11786b = c0419k3;
        this.f11787c = c0650ta;
        this.f11788d = r4;
    }

    public final C0505ne a(List<Ci> list) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<Ci> fromModel(C0505ne c0505ne) {
        Ci ci;
        C0698v8 c0698v8 = new C0698v8();
        c0698v8.a = c0505ne.a;
        c0698v8.f12068f = new C0424k8();
        C0555pe c0555pe = c0505ne.f11722b;
        C0374i8 c0374i8 = new C0374i8();
        c0374i8.a = StringUtils.getUTF8Bytes(c0555pe.a);
        Ln a = this.f11787c.a(c0555pe.f11832b);
        c0374i8.f11420b = StringUtils.getUTF8Bytes((String) a.a);
        c0374i8.f11423e = c0555pe.f11833c.size();
        Map<String, String> map = c0555pe.f11834d;
        if (map != null) {
            ci = this.a.fromModel(map);
            c0374i8.f11421c = (C0474m8) ci.a;
        } else {
            ci = null;
        }
        c0698v8.f12068f.a = c0374i8;
        C0188b3 c0188b3 = new C0188b3(C0188b3.b(a, ci));
        List list = c0555pe.f11833c;
        ArrayList arrayList = new ArrayList();
        this.f11788d.getClass();
        int computeInt32Size = c0698v8.a != new C0698v8().a ? CodedOutputByteBufferNano.computeInt32Size(1, c0698v8.a) : 0;
        C0673u8 c0673u8 = c0698v8.f12064b;
        if (c0673u8 != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(2, c0673u8);
        }
        C0623s8 c0623s8 = c0698v8.f12065c;
        if (c0623s8 != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(3, c0623s8);
        }
        C0648t8 c0648t8 = c0698v8.f12066d;
        int i4 = 4;
        if (c0648t8 != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(4, c0648t8);
        }
        C0270e8 c0270e8 = c0698v8.f12067e;
        if (c0270e8 != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(5, c0270e8);
        }
        C0424k8 c0424k8 = c0698v8.f12068f;
        if (c0424k8 != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(6, c0424k8);
        }
        ArrayList arrayList2 = new ArrayList();
        C0698v8 c0698v82 = new C0698v8();
        c0698v82.a = c0698v8.a;
        C0424k8 c0424k82 = new C0424k8();
        c0698v82.f12068f = c0424k82;
        c0424k82.a = new C0374i8();
        C0374i8 c0374i82 = c0698v82.f12068f.a;
        C0374i8 c0374i83 = c0698v8.f12068f.a;
        c0374i82.f11420b = c0374i83.f11420b;
        c0374i82.a = c0374i83.a;
        c0374i82.f11423e = c0374i83.f11423e;
        c0374i82.f11421c = c0374i83.f11421c;
        int i5 = 0;
        C0188b3 c0188b32 = c0188b3;
        int i6 = computeInt32Size;
        while (i5 < list.size()) {
            C0444l3 c0444l3 = (C0444l3) list.get(i5);
            C0399j8 c0399j8 = new C0399j8();
            c0399j8.a = i5;
            Ci fromModel = this.f11786b.fromModel(c0444l3);
            c0399j8.f11494b = (C0296f8) fromModel.a;
            fromModel.f10046b.getBytesTruncated();
            Ci ci2 = new Ci(c0399j8, fromModel);
            If r22 = this.f11788d;
            C0399j8 c0399j82 = (C0399j8) ci2.a;
            r22.getClass();
            int computeTagSize = CodedOutputByteBufferNano.computeTagSize(i4);
            int computeMessageSizeNoTag = CodedOutputByteBufferNano.computeMessageSizeNoTag(c0399j82);
            int computeRawVarint32Size = computeTagSize + computeMessageSizeNoTag + ((computeMessageSizeNoTag & (-128)) == 0 ? 0 : CodedOutputByteBufferNano.computeRawVarint32Size(computeMessageSizeNoTag));
            if (arrayList2.size() != 0 && i6 + computeRawVarint32Size > 204800) {
                c0698v82.f12068f.a.f11422d = (C0399j8[]) arrayList2.toArray(new C0399j8[arrayList2.size()]);
                ArrayList arrayList3 = new ArrayList();
                arrayList.add(new Ci(c0698v82, c0188b32));
                C0698v8 c0698v83 = new C0698v8();
                c0698v83.a = c0698v8.a;
                C0424k8 c0424k83 = new C0424k8();
                c0698v83.f12068f = c0424k83;
                c0424k83.a = new C0374i8();
                C0374i8 c0374i84 = c0698v83.f12068f.a;
                C0374i8 c0374i85 = c0698v8.f12068f.a;
                c0374i84.f11420b = c0374i85.f11420b;
                c0374i84.a = c0374i85.a;
                c0374i84.f11423e = c0374i85.f11423e;
                c0374i84.f11421c = c0374i85.f11421c;
                c0188b32 = c0188b3;
                i6 = computeInt32Size;
                c0698v82 = c0698v83;
                arrayList2 = arrayList3;
            }
            arrayList2.add((C0399j8) ci2.a);
            c0188b32 = new C0188b3(C0188b3.b(c0188b32, ci2.f10046b));
            i6 += computeRawVarint32Size;
            i5++;
            i4 = 4;
        }
        c0698v82.f12068f.a.f11422d = (C0399j8[]) arrayList2.toArray(new C0399j8[arrayList2.size()]);
        arrayList.add(new Ci(c0698v82, c0188b32));
        return arrayList;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
