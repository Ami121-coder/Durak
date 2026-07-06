package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class q {

    /* renamed from: d, reason: collision with root package name */
    private static final q f5080d = new q(true);
    private final z0 a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5081b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5082c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f5083b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f5083b = iArr;
            try {
                iArr[WireFormat.FieldType.f4960b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5083b[WireFormat.FieldType.f4961c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5083b[WireFormat.FieldType.f4962d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5083b[WireFormat.FieldType.f4963e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5083b[WireFormat.FieldType.f4964f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5083b[WireFormat.FieldType.f4965g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5083b[WireFormat.FieldType.f4966h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5083b[WireFormat.FieldType.f4967i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5083b[WireFormat.FieldType.f4969k.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5083b[WireFormat.FieldType.f4970l.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5083b[WireFormat.FieldType.f4968j.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5083b[WireFormat.FieldType.f4971m.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f5083b[WireFormat.FieldType.f4972n.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f5083b[WireFormat.FieldType.f4974p.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f5083b[WireFormat.FieldType.f4975q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f5083b[WireFormat.FieldType.f4976r.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f5083b[WireFormat.FieldType.f4977s.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f5083b[WireFormat.FieldType.f4973o.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b extends Comparable {
        WireFormat.FieldType getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    private q() {
        this.a = z0.s();
    }

    private q(z0 z0Var) {
        this.a = z0Var;
        o();
    }

    private q(boolean z4) {
        this(z0.s());
        o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(WireFormat.FieldType fieldType, int i4, Object obj) {
        int O = CodedOutputStream.O(i4);
        if (fieldType == WireFormat.FieldType.f4969k) {
            O *= 2;
        }
        return O + c(fieldType, obj);
    }

    static int c(WireFormat.FieldType fieldType, Object obj) {
        switch (a.f5083b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.i(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.q(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.x(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.S(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.v(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.o(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.d(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.s((i0) obj);
            case 10:
                return CodedOutputStream.A((i0) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.g((ByteString) obj) : CodedOutputStream.N((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.g((ByteString) obj) : CodedOutputStream.e((byte[]) obj);
            case 13:
                return CodedOutputStream.Q(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.F(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.H(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.J(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.L(((Long) obj).longValue());
            case 18:
                return CodedOutputStream.k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(b bVar, Object obj) {
        WireFormat.FieldType liteType = bVar.getLiteType();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return b(liteType, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i4 = 0;
        if (!bVar.isPacked()) {
            int i5 = 0;
            while (i4 < size) {
                i5 += b(liteType, number, list.get(i4));
                i4++;
            }
            return i5;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int i6 = 0;
        while (i4 < size) {
            i6 += c(liteType, list.get(i4));
            i4++;
        }
        return CodedOutputStream.O(number) + i6 + CodedOutputStream.Q(i6);
    }

    private int g(Map.Entry entry) {
        androidx.appcompat.app.b0.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    static int i(WireFormat.FieldType fieldType, boolean z4) {
        if (z4) {
            return 2;
        }
        return fieldType.b();
    }

    private static boolean l(Map.Entry entry) {
        androidx.appcompat.app.b0.a(entry.getKey());
        throw null;
    }

    private static boolean m(WireFormat.FieldType fieldType, Object obj) {
        u.a(obj);
        switch (a.a[fieldType.a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof ByteString) || (obj instanceof byte[]);
            case 8:
                return obj instanceof Integer;
            case 9:
                return obj instanceof i0;
            default:
                return false;
        }
    }

    private void q(Map.Entry entry) {
        androidx.appcompat.app.b0.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    public static q r() {
        return new q();
    }

    private void t(b bVar, Object obj) {
        if (!m(bVar.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.getNumber()), bVar.getLiteType().a(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void u(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i4, Object obj) {
        if (fieldType == WireFormat.FieldType.f4969k) {
            codedOutputStream.q0(i4, (i0) obj);
        } else {
            codedOutputStream.M0(i4, i(fieldType, false));
            v(codedOutputStream, fieldType, obj);
        }
    }

    static void v(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) {
        switch (a.f5083b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.h0(((Double) obj).doubleValue());
                return;
            case 2:
                codedOutputStream.p0(((Float) obj).floatValue());
                return;
            case 3:
                codedOutputStream.x0(((Long) obj).longValue());
                return;
            case 4:
                codedOutputStream.Q0(((Long) obj).longValue());
                return;
            case 5:
                codedOutputStream.v0(((Integer) obj).intValue());
                return;
            case 6:
                codedOutputStream.n0(((Long) obj).longValue());
                return;
            case 7:
                codedOutputStream.l0(((Integer) obj).intValue());
                return;
            case 8:
                codedOutputStream.b0(((Boolean) obj).booleanValue());
                return;
            case 9:
                codedOutputStream.s0((i0) obj);
                return;
            case 10:
                codedOutputStream.z0((i0) obj);
                return;
            case 11:
                if (obj instanceof ByteString) {
                    codedOutputStream.f0((ByteString) obj);
                    return;
                } else {
                    codedOutputStream.L0((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof ByteString) {
                    codedOutputStream.f0((ByteString) obj);
                    return;
                } else {
                    codedOutputStream.c0((byte[]) obj);
                    return;
                }
            case 13:
                codedOutputStream.O0(((Integer) obj).intValue());
                return;
            case 14:
                codedOutputStream.D0(((Integer) obj).intValue());
                return;
            case 15:
                codedOutputStream.F0(((Long) obj).longValue());
                return;
            case 16:
                codedOutputStream.H0(((Integer) obj).intValue());
                return;
            case 17:
                codedOutputStream.J0(((Long) obj).longValue());
                return;
            case 18:
                codedOutputStream.j0(((Integer) obj).intValue());
                return;
            default:
                return;
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public q clone() {
        q r4 = r();
        int l4 = this.a.l();
        for (int i4 = 0; i4 < l4; i4++) {
            Map.Entry k4 = this.a.k(i4);
            androidx.appcompat.app.b0.a(k4.getKey());
            r4.s(null, k4.getValue());
        }
        for (Map.Entry entry : this.a.o()) {
            androidx.appcompat.app.b0.a(entry.getKey());
            r4.s(null, entry.getValue());
        }
        r4.f5082c = this.f5082c;
        return r4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Iterator e() {
        return j() ? Collections.emptyIterator() : this.f5082c ? new v(this.a.h().iterator()) : this.a.h().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            return this.a.equals(((q) obj).a);
        }
        return false;
    }

    public int f() {
        int l4 = this.a.l();
        int i4 = 0;
        for (int i5 = 0; i5 < l4; i5++) {
            i4 += g(this.a.k(i5));
        }
        Iterator it = this.a.o().iterator();
        while (it.hasNext()) {
            i4 += g((Map.Entry) it.next());
        }
        return i4;
    }

    public int h() {
        int l4 = this.a.l();
        int i4 = 0;
        for (int i5 = 0; i5 < l4; i5++) {
            Map.Entry k4 = this.a.k(i5);
            androidx.appcompat.app.b0.a(k4.getKey());
            i4 += d(null, k4.getValue());
        }
        for (Map.Entry entry : this.a.o()) {
            androidx.appcompat.app.b0.a(entry.getKey());
            i4 += d(null, entry.getValue());
        }
        return i4;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j() {
        return this.a.isEmpty();
    }

    public boolean k() {
        int l4 = this.a.l();
        for (int i4 = 0; i4 < l4; i4++) {
            if (!l(this.a.k(i4))) {
                return false;
            }
        }
        Iterator it = this.a.o().iterator();
        while (it.hasNext()) {
            if (!l((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator n() {
        return j() ? Collections.emptyIterator() : this.f5082c ? new v(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public void o() {
        if (this.f5081b) {
            return;
        }
        int l4 = this.a.l();
        for (int i4 = 0; i4 < l4; i4++) {
            Map.Entry k4 = this.a.k(i4);
            if (k4.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) k4.getValue()).z();
            }
        }
        this.a.r();
        this.f5081b = true;
    }

    public void p(q qVar) {
        int l4 = qVar.a.l();
        for (int i4 = 0; i4 < l4; i4++) {
            q(qVar.a.k(i4));
        }
        Iterator it = qVar.a.o().iterator();
        while (it.hasNext()) {
            q((Map.Entry) it.next());
        }
    }

    public void s(b bVar, Object obj) {
        if (!bVar.isRepeated()) {
            t(bVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                t(bVar, it.next());
            }
            obj = arrayList;
        }
        this.a.t(bVar, obj);
    }
}
