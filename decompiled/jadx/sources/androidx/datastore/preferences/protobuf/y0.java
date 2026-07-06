package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.u;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class y0 {
    private static final Class a = A();

    /* renamed from: b, reason: collision with root package name */
    private static final c1 f5099b = B();

    /* renamed from: c, reason: collision with root package name */
    private static final c1 f5100c = new e1();

    private static Class A() {
        if (s0.f5085d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static c1 B() {
        try {
            Class C = C();
            if (C == null) {
                return null;
            }
            return (c1) C.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class C() {
        if (s0.f5085d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void D(n nVar, Object obj, Object obj2) {
        q c2 = nVar.c(obj2);
        if (c2.j()) {
            return;
        }
        nVar.d(obj).p(c2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void E(d0 d0Var, Object obj, Object obj2, long j2) {
        f1.O(obj, j2, d0Var.mergeFrom(f1.z(obj, j2), f1.z(obj2, j2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void F(c1 c1Var, Object obj, Object obj2) {
        c1Var.p(obj, c1Var.k(c1Var.g(obj), c1Var.g(obj2)));
    }

    public static void G(Class cls) {
        Class cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && !s0.f5085d && (cls2 = a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean H(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    static Object I(Object obj, int i4, int i5, Object obj2, c1 c1Var) {
        if (obj2 == null) {
            obj2 = c1Var.f(obj);
        }
        c1Var.e(obj2, i4, i5);
        return obj2;
    }

    public static c1 J() {
        return f5099b;
    }

    public static c1 K() {
        return f5100c;
    }

    public static void L(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeBoolList(i4, list, z4);
    }

    public static void M(int i4, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeBytesList(i4, list);
    }

    public static void N(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeDoubleList(i4, list, z4);
    }

    public static void O(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeEnumList(i4, list, z4);
    }

    public static void P(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFixed32List(i4, list, z4);
    }

    public static void Q(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFixed64List(i4, list, z4);
    }

    public static void R(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFloatList(i4, list, z4);
    }

    public static void S(int i4, List list, Writer writer, w0 w0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.a(i4, list, w0Var);
    }

    public static void T(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeInt32List(i4, list, z4);
    }

    public static void U(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeInt64List(i4, list, z4);
    }

    public static void V(int i4, List list, Writer writer, w0 w0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.f(i4, list, w0Var);
    }

    public static void W(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSFixed32List(i4, list, z4);
    }

    public static void X(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSFixed64List(i4, list, z4);
    }

    public static void Y(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSInt32List(i4, list, z4);
    }

    public static void Z(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSInt64List(i4, list, z4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i4, List list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z4 ? CodedOutputStream.O(i4) + CodedOutputStream.y(size) : size * CodedOutputStream.c(i4, true);
    }

    public static void a0(int i4, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeStringList(i4, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(List list) {
        return list.size();
    }

    public static void b0(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeUInt32List(i4, list, z4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int O = size * CodedOutputStream.O(i4);
        for (int i5 = 0; i5 < list.size(); i5++) {
            O += CodedOutputStream.g((ByteString) list.get(i5));
        }
        return O;
    }

    public static void c0(int i4, List list, Writer writer, boolean z4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeUInt64List(i4, list, z4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(int i4, List list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e4 = e(list);
        return z4 ? CodedOutputStream.O(i4) + CodedOutputStream.y(e4) : e4 + (size * CodedOutputStream.O(i4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof t) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i4 += CodedOutputStream.k(((Integer) list.get(i5)).intValue());
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int f(int i4, List list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z4 ? CodedOutputStream.O(i4) + CodedOutputStream.y(size * 4) : size * CodedOutputStream.l(i4, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int g(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int h(int i4, List list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z4 ? CodedOutputStream.O(i4) + CodedOutputStream.y(size * 8) : size * CodedOutputStream.n(i4, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int i(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int j(int i4, List list, w0 w0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += CodedOutputStream.r(i4, (i0) list.get(i6), w0Var);
        }
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int k(int i4, List list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int l4 = l(list);
        return z4 ? CodedOutputStream.O(i4) + CodedOutputStream.y(l4) : l4 + (size * CodedOutputStream.O(i4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof t) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i4 += CodedOutputStream.v(((Integer) list.get(i5)).intValue());
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int m(int i4, List list, boolean z4) {
        if (list.size() == 0) {
            return 0;
        }
        int n4 = n(list);
        return z4 ? CodedOutputStream.O(i4) + CodedOutputStream.y(n4) : n4 + (list.size() * CodedOutputStream.O(i4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof a0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i4 += CodedOutputStream.x(((Long) list.get(i5)).longValue());
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int o(int i4, Object obj, w0 w0Var) {
        return CodedOutputStream.z(i4, (i0) obj, w0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int p(int i4, List list, w0 w0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int O = CodedOutputStream.O(i4) * size;
        for (int i5 = 0; i5 < size; i5++) {
            O += CodedOutputStream.B((i0) list.get(i5), w0Var);
        }
        return O;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int q(int i4, List list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int r4 = r(list);
        return z4 ? CodedOutputStream.O(i4) + CodedOutputStream.y(r4) : r4 + (size * CodedOutputStream.O(i4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof t) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i4 += CodedOutputStream.J(((Integer) list.get(i5)).intValue());
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int s(int i4, List list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int t4 = t(list);
        return z4 ? CodedOutputStream.O(i4) + CodedOutputStream.y(t4) : t4 + (size * CodedOutputStream.O(i4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof a0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i4 += CodedOutputStream.L(((Long) list.get(i5)).longValue());
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int u(int i4, List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        int O = CodedOutputStream.O(i4) * size;
        if (list instanceof w) {
            w wVar = (w) list;
            while (i5 < size) {
                Object raw = wVar.getRaw(i5);
                O += raw instanceof ByteString ? CodedOutputStream.g((ByteString) raw) : CodedOutputStream.N((String) raw);
                i5++;
            }
        } else {
            while (i5 < size) {
                Object obj = list.get(i5);
                O += obj instanceof ByteString ? CodedOutputStream.g((ByteString) obj) : CodedOutputStream.N((String) obj);
                i5++;
            }
        }
        return O;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int v(int i4, List list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int w2 = w(list);
        return z4 ? CodedOutputStream.O(i4) + CodedOutputStream.y(w2) : w2 + (size * CodedOutputStream.O(i4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof t) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i4 += CodedOutputStream.Q(((Integer) list.get(i5)).intValue());
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int x(int i4, List list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int y4 = y(list);
        return z4 ? CodedOutputStream.O(i4) + CodedOutputStream.y(y4) : y4 + (size * CodedOutputStream.O(i4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof a0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i4 += CodedOutputStream.S(((Long) list.get(i5)).longValue());
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object z(Object obj, int i4, List list, u.a aVar, Object obj2, c1 c1Var) {
        if (aVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                Integer num = (Integer) list.get(i6);
                int intValue = num.intValue();
                if (aVar.isInRange(intValue)) {
                    if (i6 != i5) {
                        list.set(i5, num);
                    }
                    i5++;
                } else {
                    obj2 = I(obj, i4, intValue, obj2, c1Var);
                }
            }
            if (i5 != size) {
                list.subList(i5, size).clear();
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = ((Integer) it.next()).intValue();
                if (!aVar.isInRange(intValue2)) {
                    obj2 = I(obj, i4, intValue2, obj2, c1Var);
                    it.remove();
                }
            }
        }
        return obj2;
    }
}
