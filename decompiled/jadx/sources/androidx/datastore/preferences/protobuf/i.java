package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.Writer;
import androidx.datastore.preferences.protobuf.c0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class i implements Writer {
    private final CodedOutputStream a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.f4967i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.f4966h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.f4964f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.f4974p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.f4976r.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.f4972n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.f4965g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.f4962d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.f4975q.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.f4977s.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.f4963e.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.f4968j.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private i(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) u.b(codedOutputStream, "output");
        this.a = codedOutputStream2;
        codedOutputStream2.a = this;
    }

    private void A(int i4, a0 a0Var, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void B(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.w0(i4, ((Long) list.get(i5)).longValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.x(((Long) list.get(i7)).longValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.x0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    private void C(int i4, Object obj) {
        if (obj instanceof String) {
            this.a.K0(i4, (String) obj);
        } else {
            this.a.e0(i4, (ByteString) obj);
        }
    }

    private void D(int i4, t tVar, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void E(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.C0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.F(((Integer) list.get(i7)).intValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.D0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    private void F(int i4, a0 a0Var, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void G(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.E0(i4, ((Long) list.get(i5)).longValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.H(((Long) list.get(i7)).longValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.F0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    private void H(int i4, t tVar, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void J(int i4, a0 a0Var, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void K(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.I0(i4, ((Long) list.get(i5)).longValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.L(((Long) list.get(i7)).longValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.J0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    private void L(int i4, t tVar, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void N(int i4, a0 a0Var, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void O(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.P0(i4, ((Long) list.get(i5)).longValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.S(((Long) list.get(i7)).longValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.Q0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    public static i g(CodedOutputStream codedOutputStream) {
        i iVar = codedOutputStream.a;
        return iVar != null ? iVar : new i(codedOutputStream);
    }

    private void h(int i4, e eVar, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void i(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.a0(i4, ((Boolean) list.get(i5)).booleanValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.d(((Boolean) list.get(i7)).booleanValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.b0(((Boolean) list.get(i5)).booleanValue());
            i5++;
        }
    }

    private void j(int i4, boolean z4, Object obj, c0.a aVar) {
        this.a.M0(i4, 2);
        this.a.O0(c0.b(aVar, Boolean.valueOf(z4), obj));
        c0.e(this.a, aVar, Boolean.valueOf(z4), obj);
    }

    private void k(int i4, c0.a aVar, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i5 = 0;
        while (it.hasNext()) {
            iArr[i5] = ((Integer) it.next()).intValue();
            i5++;
        }
        Arrays.sort(iArr);
        for (int i6 = 0; i6 < size; i6++) {
            int i7 = iArr[i6];
            Object obj = map.get(Integer.valueOf(i7));
            this.a.M0(i4, 2);
            this.a.O0(c0.b(aVar, Integer.valueOf(i7), obj));
            c0.e(this.a, aVar, Integer.valueOf(i7), obj);
        }
    }

    private void l(int i4, c0.a aVar, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i5 = 0;
        while (it.hasNext()) {
            jArr[i5] = ((Long) it.next()).longValue();
            i5++;
        }
        Arrays.sort(jArr);
        for (int i6 = 0; i6 < size; i6++) {
            long j2 = jArr[i6];
            Object obj = map.get(Long.valueOf(j2));
            this.a.M0(i4, 2);
            this.a.O0(c0.b(aVar, Long.valueOf(j2), obj));
            c0.e(this.a, aVar, Long.valueOf(j2), obj);
        }
    }

    private void m(int i4, c0.a aVar, Map map) {
        switch (a.a[aVar.a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    j(i4, false, obj, aVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    j(i4, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                k(i4, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                l(i4, aVar, map);
                return;
            case 12:
                n(i4, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.a);
        }
    }

    private void n(int i4, c0.a aVar, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i5 = 0;
        while (it.hasNext()) {
            strArr[i5] = (String) it.next();
            i5++;
        }
        Arrays.sort(strArr);
        for (int i6 = 0; i6 < size; i6++) {
            String str = strArr[i6];
            Object obj = map.get(str);
            this.a.M0(i4, 2);
            this.a.O0(c0.b(aVar, str, obj));
            c0.e(this.a, aVar, str, obj);
        }
    }

    private void o(int i4, j jVar, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void p(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.g0(i4, ((Double) list.get(i5)).doubleValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.i(((Double) list.get(i7)).doubleValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.h0(((Double) list.get(i5)).doubleValue());
            i5++;
        }
    }

    private void q(int i4, t tVar, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void r(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.i0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.k(((Integer) list.get(i7)).intValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.j0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    private void s(int i4, t tVar, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void t(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.k0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.m(((Integer) list.get(i7)).intValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.l0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    private void u(int i4, a0 a0Var, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void v(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.m0(i4, ((Long) list.get(i5)).longValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.o(((Long) list.get(i7)).longValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.n0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    private void w(int i4, r rVar, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void x(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.o0(i4, ((Float) list.get(i5)).floatValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.q(((Float) list.get(i7)).floatValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.p0(((Float) list.get(i5)).floatValue());
            i5++;
        }
    }

    private void y(int i4, t tVar, boolean z4) {
        if (!z4) {
            throw null;
        }
        this.a.M0(i4, 2);
        throw null;
    }

    private void z(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.u0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.v(((Integer) list.get(i7)).intValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.v0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public void I(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.G0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.J(((Integer) list.get(i7)).intValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.H0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public void M(int i4, List list, boolean z4) {
        int i5 = 0;
        if (!z4) {
            while (i5 < list.size()) {
                this.a.N0(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        this.a.M0(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            i6 += CodedOutputStream.Q(((Integer) list.get(i7)).intValue());
        }
        this.a.O0(i6);
        while (i5 < list.size()) {
            this.a.O0(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void a(int i4, List list, w0 w0Var) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            e(i4, list.get(i5), w0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void b(int i4, ByteString byteString) {
        this.a.e0(i4, byteString);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void c(int i4, Object obj, w0 w0Var) {
        this.a.y0(i4, (i0) obj, w0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void d(int i4, c0.a aVar, Map map) {
        if (this.a.X()) {
            m(i4, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.a.M0(i4, 2);
            this.a.O0(c0.b(aVar, entry.getKey(), entry.getValue()));
            c0.e(this.a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void e(int i4, Object obj, w0 w0Var) {
        this.a.r0(i4, (i0) obj, w0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void f(int i4, List list, w0 w0Var) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            c(i4, list.get(i5), w0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeBool(int i4, boolean z4) {
        this.a.a0(i4, z4);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeBoolList(int i4, List list, boolean z4) {
        if (!(list instanceof e)) {
            i(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            h(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeBytesList(int i4, List list) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            this.a.e0(i4, (ByteString) list.get(i5));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeDouble(int i4, double d3) {
        this.a.g0(i4, d3);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeDoubleList(int i4, List list, boolean z4) {
        if (!(list instanceof j)) {
            p(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            o(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeEndGroup(int i4) {
        this.a.M0(i4, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeEnum(int i4, int i5) {
        this.a.i0(i4, i5);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeEnumList(int i4, List list, boolean z4) {
        if (!(list instanceof t)) {
            r(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            q(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeFixed32(int i4, int i5) {
        this.a.k0(i4, i5);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeFixed32List(int i4, List list, boolean z4) {
        if (!(list instanceof t)) {
            t(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            s(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeFixed64(int i4, long j2) {
        this.a.m0(i4, j2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeFixed64List(int i4, List list, boolean z4) {
        if (!(list instanceof a0)) {
            v(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            u(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeFloat(int i4, float f4) {
        this.a.o0(i4, f4);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeFloatList(int i4, List list, boolean z4) {
        if (!(list instanceof r)) {
            x(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            w(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeInt32(int i4, int i5) {
        this.a.u0(i4, i5);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeInt32List(int i4, List list, boolean z4) {
        if (!(list instanceof t)) {
            z(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            y(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeInt64(int i4, long j2) {
        this.a.w0(i4, j2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeInt64List(int i4, List list, boolean z4) {
        if (!(list instanceof a0)) {
            B(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            A(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void writeMessageSetItem(int i4, Object obj) {
        if (obj instanceof ByteString) {
            this.a.B0(i4, (ByteString) obj);
        } else {
            this.a.A0(i4, (i0) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeSFixed32(int i4, int i5) {
        this.a.C0(i4, i5);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeSFixed32List(int i4, List list, boolean z4) {
        if (!(list instanceof t)) {
            E(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            D(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeSFixed64(int i4, long j2) {
        this.a.E0(i4, j2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeSFixed64List(int i4, List list, boolean z4) {
        if (!(list instanceof a0)) {
            G(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            F(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeSInt32(int i4, int i5) {
        this.a.G0(i4, i5);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeSInt32List(int i4, List list, boolean z4) {
        if (!(list instanceof t)) {
            I(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            H(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeSInt64(int i4, long j2) {
        this.a.I0(i4, j2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeSInt64List(int i4, List list, boolean z4) {
        if (!(list instanceof a0)) {
            K(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            J(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeStartGroup(int i4) {
        this.a.M0(i4, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeString(int i4, String str) {
        this.a.K0(i4, str);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeStringList(int i4, List list) {
        int i5 = 0;
        if (!(list instanceof w)) {
            while (i5 < list.size()) {
                this.a.K0(i4, (String) list.get(i5));
                i5++;
            }
        } else {
            w wVar = (w) list;
            while (i5 < list.size()) {
                C(i4, wVar.getRaw(i5));
                i5++;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeUInt32(int i4, int i5) {
        this.a.N0(i4, i5);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeUInt32List(int i4, List list, boolean z4) {
        if (!(list instanceof t)) {
            M(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            L(i4, null, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeUInt64(int i4, long j2) {
        this.a.P0(i4, j2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void writeUInt64List(int i4, List list, boolean z4) {
        if (!(list instanceof a0)) {
            O(i4, list, z4);
        } else {
            androidx.appcompat.app.b0.a(list);
            N(i4, null, z4);
        }
    }
}
