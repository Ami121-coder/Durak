package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.Writer;
import androidx.datastore.preferences.protobuf.u;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l0 implements w0 {

    /* renamed from: r, reason: collision with root package name */
    private static final int[] f5054r = new int[0];

    /* renamed from: s, reason: collision with root package name */
    private static final Unsafe f5055s = f1.A();
    private final int[] a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f5056b;

    /* renamed from: c, reason: collision with root package name */
    private final int f5057c;

    /* renamed from: d, reason: collision with root package name */
    private final int f5058d;

    /* renamed from: e, reason: collision with root package name */
    private final i0 f5059e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f5060f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f5061g;

    /* renamed from: h, reason: collision with root package name */
    private final ProtoSyntax f5062h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f5063i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f5064j;

    /* renamed from: k, reason: collision with root package name */
    private final int f5065k;

    /* renamed from: l, reason: collision with root package name */
    private final int f5066l;

    /* renamed from: m, reason: collision with root package name */
    private final n0 f5067m;

    /* renamed from: n, reason: collision with root package name */
    private final x f5068n;

    /* renamed from: o, reason: collision with root package name */
    private final c1 f5069o;

    /* renamed from: p, reason: collision with root package name */
    private final n f5070p;

    /* renamed from: q, reason: collision with root package name */
    private final d0 f5071q;

    private l0(int[] iArr, Object[] objArr, int i4, int i5, i0 i0Var, ProtoSyntax protoSyntax, boolean z4, int[] iArr2, int i6, int i7, n0 n0Var, x xVar, c1 c1Var, n nVar, d0 d0Var) {
        this.a = iArr;
        this.f5056b = objArr;
        this.f5057c = i4;
        this.f5058d = i5;
        this.f5061g = i0Var instanceof GeneratedMessageLite;
        this.f5062h = protoSyntax;
        this.f5060f = nVar != null && nVar.e(i0Var);
        this.f5063i = z4;
        this.f5064j = iArr2;
        this.f5065k = i6;
        this.f5066l = i7;
        this.f5067m = n0Var;
        this.f5068n = xVar;
        this.f5069o = c1Var;
        this.f5070p = nVar;
        this.f5059e = i0Var;
        this.f5071q = d0Var;
    }

    private final void A(Object obj, int i4, Object obj2, m mVar, v0 v0Var) {
        long K = K(d0(i4));
        Object z4 = f1.z(obj, K);
        if (z4 == null) {
            z4 = this.f5071q.newMapField(obj2);
            f1.O(obj, K, z4);
        } else if (this.f5071q.isImmutable(z4)) {
            Object newMapField = this.f5071q.newMapField(obj2);
            this.f5071q.mergeFrom(newMapField, z4);
            f1.O(obj, K, newMapField);
            z4 = newMapField;
        }
        v0Var.c(this.f5071q.forMutableMapData(z4), this.f5071q.forMapMetadata(obj2), mVar);
    }

    private void B(Object obj, Object obj2, int i4) {
        if (p(obj2, i4)) {
            long K = K(d0(i4));
            Unsafe unsafe = f5055s;
            Object object = unsafe.getObject(obj2, K);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + J(i4) + " is present but null: " + obj2);
            }
            w0 l4 = l(i4);
            if (!p(obj, i4)) {
                if (u(object)) {
                    Object newInstance = l4.newInstance();
                    l4.mergeFrom(newInstance, object);
                    unsafe.putObject(obj, K, newInstance);
                } else {
                    unsafe.putObject(obj, K, object);
                }
                X(obj, i4);
                return;
            }
            Object object2 = unsafe.getObject(obj, K);
            if (!u(object2)) {
                Object newInstance2 = l4.newInstance();
                l4.mergeFrom(newInstance2, object2);
                unsafe.putObject(obj, K, newInstance2);
                object2 = newInstance2;
            }
            l4.mergeFrom(object2, object);
        }
    }

    private void C(Object obj, Object obj2, int i4) {
        int J = J(i4);
        if (w(obj2, J, i4)) {
            long K = K(d0(i4));
            Unsafe unsafe = f5055s;
            Object object = unsafe.getObject(obj2, K);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + J(i4) + " is present but null: " + obj2);
            }
            w0 l4 = l(i4);
            if (!w(obj, J, i4)) {
                if (u(object)) {
                    Object newInstance = l4.newInstance();
                    l4.mergeFrom(newInstance, object);
                    unsafe.putObject(obj, K, newInstance);
                } else {
                    unsafe.putObject(obj, K, object);
                }
                Y(obj, J, i4);
                return;
            }
            Object object2 = unsafe.getObject(obj, K);
            if (!u(object2)) {
                Object newInstance2 = l4.newInstance();
                l4.mergeFrom(newInstance2, object2);
                unsafe.putObject(obj, K, newInstance2);
                object2 = newInstance2;
            }
            l4.mergeFrom(object2, object);
        }
    }

    private void D(Object obj, Object obj2, int i4) {
        int d02 = d0(i4);
        long K = K(d02);
        int J = J(i4);
        switch (c0(d02)) {
            case 0:
                if (p(obj2, i4)) {
                    f1.K(obj, K, f1.u(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 1:
                if (p(obj2, i4)) {
                    f1.L(obj, K, f1.v(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 2:
                if (p(obj2, i4)) {
                    f1.N(obj, K, f1.x(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 3:
                if (p(obj2, i4)) {
                    f1.N(obj, K, f1.x(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 4:
                if (p(obj2, i4)) {
                    f1.M(obj, K, f1.w(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 5:
                if (p(obj2, i4)) {
                    f1.N(obj, K, f1.x(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 6:
                if (p(obj2, i4)) {
                    f1.M(obj, K, f1.w(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 7:
                if (p(obj2, i4)) {
                    f1.E(obj, K, f1.p(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 8:
                if (p(obj2, i4)) {
                    f1.O(obj, K, f1.z(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 9:
                B(obj, obj2, i4);
                return;
            case 10:
                if (p(obj2, i4)) {
                    f1.O(obj, K, f1.z(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 11:
                if (p(obj2, i4)) {
                    f1.M(obj, K, f1.w(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 12:
                if (p(obj2, i4)) {
                    f1.M(obj, K, f1.w(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 13:
                if (p(obj2, i4)) {
                    f1.M(obj, K, f1.w(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 14:
                if (p(obj2, i4)) {
                    f1.N(obj, K, f1.x(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 15:
                if (p(obj2, i4)) {
                    f1.M(obj, K, f1.w(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 16:
                if (p(obj2, i4)) {
                    f1.N(obj, K, f1.x(obj2, K));
                    X(obj, i4);
                    return;
                }
                return;
            case 17:
                B(obj, obj2, i4);
                return;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f5068n.b(obj, obj2, K);
                return;
            case 50:
                y0.E(this.f5071q, obj, obj2, K);
                return;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (w(obj2, J, i4)) {
                    f1.O(obj, K, f1.z(obj2, K));
                    Y(obj, J, i4);
                    return;
                }
                return;
            case 60:
                C(obj, obj2, i4);
                return;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (w(obj2, J, i4)) {
                    f1.O(obj, K, f1.z(obj2, K));
                    Y(obj, J, i4);
                    return;
                }
                return;
            case 68:
                C(obj, obj2, i4);
                return;
            default:
                return;
        }
    }

    private Object E(Object obj, int i4) {
        w0 l4 = l(i4);
        long K = K(d0(i4));
        if (!p(obj, i4)) {
            return l4.newInstance();
        }
        Object object = f5055s.getObject(obj, K);
        if (u(object)) {
            return object;
        }
        Object newInstance = l4.newInstance();
        if (object != null) {
            l4.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    private Object F(Object obj, int i4, int i5) {
        w0 l4 = l(i5);
        if (!w(obj, i4, i5)) {
            return l4.newInstance();
        }
        Object object = f5055s.getObject(obj, K(d0(i5)));
        if (u(object)) {
            return object;
        }
        Object newInstance = l4.newInstance();
        if (object != null) {
            l4.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static l0 G(Class cls, g0 g0Var, n0 n0Var, x xVar, c1 c1Var, n nVar, d0 d0Var) {
        if (g0Var instanceof u0) {
            return I((u0) g0Var, n0Var, xVar, c1Var, nVar, d0Var);
        }
        androidx.appcompat.app.b0.a(g0Var);
        return H(null, n0Var, xVar, c1Var, nVar, d0Var);
    }

    static l0 H(a1 a1Var, n0 n0Var, x xVar, c1 c1Var, n nVar, d0 d0Var) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static androidx.datastore.preferences.protobuf.l0 I(androidx.datastore.preferences.protobuf.u0 r31, androidx.datastore.preferences.protobuf.n0 r32, androidx.datastore.preferences.protobuf.x r33, androidx.datastore.preferences.protobuf.c1 r34, androidx.datastore.preferences.protobuf.n r35, androidx.datastore.preferences.protobuf.d0 r36) {
        /*
            Method dump skipped, instructions count: 993
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l0.I(androidx.datastore.preferences.protobuf.u0, androidx.datastore.preferences.protobuf.n0, androidx.datastore.preferences.protobuf.x, androidx.datastore.preferences.protobuf.c1, androidx.datastore.preferences.protobuf.n, androidx.datastore.preferences.protobuf.d0):androidx.datastore.preferences.protobuf.l0");
    }

    private int J(int i4) {
        return this.a[i4];
    }

    private static long K(int i4) {
        return i4 & 1048575;
    }

    private static boolean L(Object obj, long j2) {
        return ((Boolean) f1.z(obj, j2)).booleanValue();
    }

    private static double M(Object obj, long j2) {
        return ((Double) f1.z(obj, j2)).doubleValue();
    }

    private static float N(Object obj, long j2) {
        return ((Float) f1.z(obj, j2)).floatValue();
    }

    private static int O(Object obj, long j2) {
        return ((Integer) f1.z(obj, j2)).intValue();
    }

    private static long P(Object obj, long j2) {
        return ((Long) f1.z(obj, j2)).longValue();
    }

    private int Q(int i4) {
        if (i4 < this.f5057c || i4 > this.f5058d) {
            return -1;
        }
        return Z(i4, 0);
    }

    private int R(int i4) {
        return this.a[i4 + 2];
    }

    private void S(Object obj, long j2, v0 v0Var, w0 w0Var, m mVar) {
        v0Var.e(this.f5068n.c(obj, j2), w0Var, mVar);
    }

    private void T(Object obj, int i4, v0 v0Var, w0 w0Var, m mVar) {
        v0Var.b(this.f5068n.c(obj, K(i4)), w0Var, mVar);
    }

    private void U(Object obj, int i4, v0 v0Var) {
        if (o(i4)) {
            f1.O(obj, K(i4), v0Var.readStringRequireUtf8());
        } else if (this.f5061g) {
            f1.O(obj, K(i4), v0Var.readString());
        } else {
            f1.O(obj, K(i4), v0Var.readBytes());
        }
    }

    private void V(Object obj, int i4, v0 v0Var) {
        if (o(i4)) {
            v0Var.readStringListRequireUtf8(this.f5068n.c(obj, K(i4)));
        } else {
            v0Var.readStringList(this.f5068n.c(obj, K(i4)));
        }
    }

    private static Field W(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void X(Object obj, int i4) {
        int R = R(i4);
        long j2 = 1048575 & R;
        if (j2 == 1048575) {
            return;
        }
        f1.M(obj, j2, (1 << (R >>> 20)) | f1.w(obj, j2));
    }

    private void Y(Object obj, int i4, int i5) {
        f1.M(obj, R(i5) & 1048575, i4);
    }

    private int Z(int i4, int i5) {
        int length = (this.a.length / 3) - 1;
        while (i5 <= length) {
            int i6 = (length + i5) >>> 1;
            int i7 = i6 * 3;
            int J = J(i7);
            if (i4 == J) {
                return i7;
            }
            if (i4 < J) {
                length = i6 - 1;
            } else {
                i5 = i6 + 1;
            }
        }
        return -1;
    }

    private void a0(Object obj, int i4, Object obj2) {
        f5055s.putObject(obj, K(d0(i4)), obj2);
        X(obj, i4);
    }

    private void b0(Object obj, int i4, int i5, Object obj2) {
        f5055s.putObject(obj, K(d0(i5)), obj2);
        Y(obj, i4, i5);
    }

    private boolean c(Object obj, Object obj2, int i4) {
        return p(obj, i4) == p(obj2, i4);
    }

    private static int c0(int i4) {
        return (i4 & 267386880) >>> 20;
    }

    private static boolean d(Object obj, long j2) {
        return f1.p(obj, j2);
    }

    private int d0(int i4) {
        return this.a[i4 + 1];
    }

    private static void e(Object obj) {
        if (u(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0095. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e0(java.lang.Object r22, androidx.datastore.preferences.protobuf.Writer r23) {
        /*
            Method dump skipped, instructions count: 1746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l0.e0(java.lang.Object, androidx.datastore.preferences.protobuf.Writer):void");
    }

    private static double f(Object obj, long j2) {
        return f1.u(obj, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f0(java.lang.Object r11, androidx.datastore.preferences.protobuf.Writer r12) {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l0.f0(java.lang.Object, androidx.datastore.preferences.protobuf.Writer):void");
    }

    private boolean g(Object obj, Object obj2, int i4) {
        int d02 = d0(i4);
        long K = K(d02);
        switch (c0(d02)) {
            case 0:
                return c(obj, obj2, i4) && Double.doubleToLongBits(f1.u(obj, K)) == Double.doubleToLongBits(f1.u(obj2, K));
            case 1:
                return c(obj, obj2, i4) && Float.floatToIntBits(f1.v(obj, K)) == Float.floatToIntBits(f1.v(obj2, K));
            case 2:
                return c(obj, obj2, i4) && f1.x(obj, K) == f1.x(obj2, K);
            case 3:
                return c(obj, obj2, i4) && f1.x(obj, K) == f1.x(obj2, K);
            case 4:
                return c(obj, obj2, i4) && f1.w(obj, K) == f1.w(obj2, K);
            case 5:
                return c(obj, obj2, i4) && f1.x(obj, K) == f1.x(obj2, K);
            case 6:
                return c(obj, obj2, i4) && f1.w(obj, K) == f1.w(obj2, K);
            case 7:
                return c(obj, obj2, i4) && f1.p(obj, K) == f1.p(obj2, K);
            case 8:
                return c(obj, obj2, i4) && y0.H(f1.z(obj, K), f1.z(obj2, K));
            case 9:
                return c(obj, obj2, i4) && y0.H(f1.z(obj, K), f1.z(obj2, K));
            case 10:
                return c(obj, obj2, i4) && y0.H(f1.z(obj, K), f1.z(obj2, K));
            case 11:
                return c(obj, obj2, i4) && f1.w(obj, K) == f1.w(obj2, K);
            case 12:
                return c(obj, obj2, i4) && f1.w(obj, K) == f1.w(obj2, K);
            case 13:
                return c(obj, obj2, i4) && f1.w(obj, K) == f1.w(obj2, K);
            case 14:
                return c(obj, obj2, i4) && f1.x(obj, K) == f1.x(obj2, K);
            case 15:
                return c(obj, obj2, i4) && f1.w(obj, K) == f1.w(obj2, K);
            case 16:
                return c(obj, obj2, i4) && f1.x(obj, K) == f1.x(obj2, K);
            case 17:
                return c(obj, obj2, i4) && y0.H(f1.z(obj, K), f1.z(obj2, K));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return y0.H(f1.z(obj, K), f1.z(obj2, K));
            case 50:
                return y0.H(f1.z(obj, K), f1.z(obj2, K));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return v(obj, obj2, i4) && y0.H(f1.z(obj, K), f1.z(obj2, K));
            default:
                return true;
        }
    }

    private void g0(Writer writer, int i4, Object obj, int i5) {
        if (obj != null) {
            writer.d(i4, this.f5071q.forMapMetadata(k(i5)), this.f5071q.forMapData(obj));
        }
    }

    private Object h(Object obj, int i4, Object obj2, c1 c1Var, Object obj3) {
        J(i4);
        if (f1.z(obj, K(d0(i4))) == null) {
            return obj2;
        }
        j(i4);
        return obj2;
    }

    private void h0(int i4, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.writeString(i4, (String) obj);
        } else {
            writer.b(i4, (ByteString) obj);
        }
    }

    private static float i(Object obj, long j2) {
        return f1.v(obj, j2);
    }

    private void i0(c1 c1Var, Object obj, Writer writer) {
        c1Var.t(c1Var.g(obj), writer);
    }

    private u.a j(int i4) {
        androidx.appcompat.app.b0.a(this.f5056b[((i4 / 3) * 2) + 1]);
        return null;
    }

    private Object k(int i4) {
        return this.f5056b[(i4 / 3) * 2];
    }

    private w0 l(int i4) {
        int i5 = (i4 / 3) * 2;
        w0 w0Var = (w0) this.f5056b[i5];
        if (w0Var != null) {
            return w0Var;
        }
        w0 c2 = s0.a().c((Class) this.f5056b[i5 + 1]);
        this.f5056b[i5] = c2;
        return c2;
    }

    private int m(c1 c1Var, Object obj) {
        return c1Var.h(c1Var.g(obj));
    }

    private static int n(Object obj, long j2) {
        return f1.w(obj, j2);
    }

    private static boolean o(int i4) {
        return (i4 & 536870912) != 0;
    }

    private boolean p(Object obj, int i4) {
        int R = R(i4);
        long j2 = 1048575 & R;
        if (j2 != 1048575) {
            return (f1.w(obj, j2) & (1 << (R >>> 20))) != 0;
        }
        int d02 = d0(i4);
        long K = K(d02);
        switch (c0(d02)) {
            case 0:
                return Double.doubleToRawLongBits(f1.u(obj, K)) != 0;
            case 1:
                return Float.floatToRawIntBits(f1.v(obj, K)) != 0;
            case 2:
                return f1.x(obj, K) != 0;
            case 3:
                return f1.x(obj, K) != 0;
            case 4:
                return f1.w(obj, K) != 0;
            case 5:
                return f1.x(obj, K) != 0;
            case 6:
                return f1.w(obj, K) != 0;
            case 7:
                return f1.p(obj, K);
            case 8:
                Object z4 = f1.z(obj, K);
                if (z4 instanceof String) {
                    return !((String) z4).isEmpty();
                }
                if (z4 instanceof ByteString) {
                    return !ByteString.f4882b.equals(z4);
                }
                throw new IllegalArgumentException();
            case 9:
                return f1.z(obj, K) != null;
            case 10:
                return !ByteString.f4882b.equals(f1.z(obj, K));
            case 11:
                return f1.w(obj, K) != 0;
            case 12:
                return f1.w(obj, K) != 0;
            case 13:
                return f1.w(obj, K) != 0;
            case 14:
                return f1.x(obj, K) != 0;
            case 15:
                return f1.w(obj, K) != 0;
            case 16:
                return f1.x(obj, K) != 0;
            case 17:
                return f1.z(obj, K) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean q(Object obj, int i4, int i5, int i6, int i7) {
        return i5 == 1048575 ? p(obj, i4) : (i6 & i7) != 0;
    }

    private static boolean r(Object obj, int i4, w0 w0Var) {
        return w0Var.isInitialized(f1.z(obj, K(i4)));
    }

    private boolean s(Object obj, int i4, int i5) {
        List list = (List) f1.z(obj, K(i4));
        if (list.isEmpty()) {
            return true;
        }
        w0 l4 = l(i5);
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (!l4.isInitialized(list.get(i6))) {
                return false;
            }
        }
        return true;
    }

    private boolean t(Object obj, int i4, int i5) {
        Map forMapData = this.f5071q.forMapData(f1.z(obj, K(i4)));
        if (forMapData.isEmpty()) {
            return true;
        }
        if (this.f5071q.forMapMetadata(k(i5)).f4997c.a() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        w0 w0Var = null;
        for (Object obj2 : forMapData.values()) {
            if (w0Var == null) {
                w0Var = s0.a().c(obj2.getClass());
            }
            if (!w0Var.isInitialized(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).y();
        }
        return true;
    }

    private boolean v(Object obj, Object obj2, int i4) {
        long R = R(i4) & 1048575;
        return f1.w(obj, R) == f1.w(obj2, R);
    }

    private boolean w(Object obj, int i4, int i5) {
        return f1.w(obj, (long) (R(i5) & 1048575)) == i4;
    }

    private static boolean x(int i4) {
        return (i4 & 268435456) != 0;
    }

    private static long y(Object obj, long j2) {
        return f1.x(obj, j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:196:0x009c, code lost:
    
        r0 = r19.f5065k;
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x00a2, code lost:
    
        if (r0 >= r19.f5066l) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x00a4, code lost:
    
        r5 = h(r22, r19.f5064j[r0], r5, r20, r22);
        r0 = r0 + 1;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x00ba, code lost:
    
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x00bb, code lost:
    
        if (r5 == null) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x00bd, code lost:
    
        r7.o(r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x00c0, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:?, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x00d4. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0604 A[Catch: all -> 0x0291, TRY_LEAVE, TryCatch #2 {all -> 0x0291, blocks: (B:42:0x05fe, B:44:0x0604, B:57:0x062d, B:117:0x028c, B:120:0x0294, B:121:0x02a5, B:122:0x02b6, B:123:0x02c7, B:124:0x02d8, B:125:0x02f9, B:126:0x030a, B:127:0x031b, B:128:0x032c, B:129:0x033d, B:130:0x034e, B:131:0x035f, B:132:0x0370, B:133:0x0381, B:134:0x0392, B:135:0x03a3, B:136:0x03b4, B:137:0x03c5, B:138:0x03d6, B:139:0x03f7, B:140:0x0408, B:141:0x0419, B:142:0x042d, B:143:0x0434, B:144:0x0445, B:145:0x0456, B:146:0x0467, B:147:0x0478, B:148:0x0489, B:149:0x049a, B:150:0x04ab, B:151:0x04bc, B:152:0x04d0, B:153:0x04e2, B:154:0x04f4, B:155:0x0506, B:156:0x0518, B:157:0x052d, B:158:0x053f, B:159:0x0551, B:160:0x0565, B:161:0x056f, B:162:0x0581, B:163:0x0593, B:164:0x05a5, B:165:0x05b7, B:166:0x05c9, B:167:0x05db, B:168:0x05ed), top: B:41:0x05fe }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x066d A[LOOP:4: B:76:0x0669->B:78:0x066d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0682  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void z(androidx.datastore.preferences.protobuf.c1 r20, androidx.datastore.preferences.protobuf.n r21, java.lang.Object r22, androidx.datastore.preferences.protobuf.v0 r23, androidx.datastore.preferences.protobuf.m r24) {
        /*
            Method dump skipped, instructions count: 1812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l0.z(androidx.datastore.preferences.protobuf.c1, androidx.datastore.preferences.protobuf.n, java.lang.Object, androidx.datastore.preferences.protobuf.v0, androidx.datastore.preferences.protobuf.m):void");
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public void a(Object obj, v0 v0Var, m mVar) {
        mVar.getClass();
        e(obj);
        z(this.f5069o, this.f5070p, obj, v0Var, mVar);
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public void b(Object obj, Writer writer) {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            f0(obj, writer);
        } else {
            e0(obj, writer);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public boolean equals(Object obj, Object obj2) {
        int length = this.a.length;
        for (int i4 = 0; i4 < length; i4 += 3) {
            if (!g(obj, obj2, i4)) {
                return false;
            }
        }
        if (!this.f5069o.g(obj).equals(this.f5069o.g(obj2))) {
            return false;
        }
        if (this.f5060f) {
            return this.f5070p.c(obj).equals(this.f5070p.c(obj2));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0060. Please report as an issue. */
    @Override // androidx.datastore.preferences.protobuf.w0
    public int getSerializedSize(Object obj) {
        int i4;
        int i5;
        int i6;
        int h4;
        int c2;
        int E;
        boolean z4;
        int f4;
        int i7;
        int O;
        int Q;
        Unsafe unsafe = f5055s;
        int i8 = 1048575;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < this.a.length) {
            int d02 = d0(i11);
            int c02 = c0(d02);
            int J = J(i11);
            int i13 = this.a[i11 + 2];
            int i14 = i13 & i8;
            if (c02 <= 17) {
                if (i14 != i9) {
                    i10 = i14 == i8 ? 0 : unsafe.getInt(obj, i14);
                    i9 = i14;
                }
                i4 = i9;
                i5 = i10;
                i6 = 1 << (i13 >>> 20);
            } else {
                i4 = i9;
                i5 = i10;
                i6 = 0;
            }
            long K = K(d02);
            if (c02 < FieldType.K.a() || c02 > FieldType.X.a()) {
                i14 = 0;
            }
            switch (c02) {
                case 0:
                    if (!q(obj, i11, i4, i5, i6)) {
                        break;
                    } else {
                        h4 = CodedOutputStream.h(J, 0.0d);
                        i12 += h4;
                        break;
                    }
                case 1:
                    if (!q(obj, i11, i4, i5, i6)) {
                        break;
                    } else {
                        h4 = CodedOutputStream.p(J, 0.0f);
                        i12 += h4;
                        break;
                    }
                case 2:
                    if (!q(obj, i11, i4, i5, i6)) {
                        break;
                    } else {
                        h4 = CodedOutputStream.w(J, unsafe.getLong(obj, K));
                        i12 += h4;
                        break;
                    }
                case 3:
                    if (!q(obj, i11, i4, i5, i6)) {
                        break;
                    } else {
                        h4 = CodedOutputStream.R(J, unsafe.getLong(obj, K));
                        i12 += h4;
                        break;
                    }
                case 4:
                    if (!q(obj, i11, i4, i5, i6)) {
                        break;
                    } else {
                        h4 = CodedOutputStream.u(J, unsafe.getInt(obj, K));
                        i12 += h4;
                        break;
                    }
                case 5:
                    if (!q(obj, i11, i4, i5, i6)) {
                        break;
                    } else {
                        h4 = CodedOutputStream.n(J, 0L);
                        i12 += h4;
                        break;
                    }
                case 6:
                    if (q(obj, i11, i4, i5, i6)) {
                        h4 = CodedOutputStream.l(J, 0);
                        i12 += h4;
                        break;
                    }
                    break;
                case 7:
                    if (q(obj, i11, i4, i5, i6)) {
                        c2 = CodedOutputStream.c(J, true);
                        i12 += c2;
                    }
                    break;
                case 8:
                    if (q(obj, i11, i4, i5, i6)) {
                        Object object = unsafe.getObject(obj, K);
                        c2 = object instanceof ByteString ? CodedOutputStream.f(J, (ByteString) object) : CodedOutputStream.M(J, (String) object);
                        i12 += c2;
                    }
                    break;
                case 9:
                    if (q(obj, i11, i4, i5, i6)) {
                        c2 = y0.o(J, unsafe.getObject(obj, K), l(i11));
                        i12 += c2;
                    }
                    break;
                case 10:
                    if (q(obj, i11, i4, i5, i6)) {
                        c2 = CodedOutputStream.f(J, (ByteString) unsafe.getObject(obj, K));
                        i12 += c2;
                    }
                    break;
                case 11:
                    if (q(obj, i11, i4, i5, i6)) {
                        c2 = CodedOutputStream.P(J, unsafe.getInt(obj, K));
                        i12 += c2;
                    }
                    break;
                case 12:
                    if (q(obj, i11, i4, i5, i6)) {
                        c2 = CodedOutputStream.j(J, unsafe.getInt(obj, K));
                        i12 += c2;
                    }
                    break;
                case 13:
                    if (q(obj, i11, i4, i5, i6)) {
                        E = CodedOutputStream.E(J, 0);
                        i12 += E;
                    }
                    break;
                case 14:
                    if (q(obj, i11, i4, i5, i6)) {
                        c2 = CodedOutputStream.G(J, 0L);
                        i12 += c2;
                    }
                    break;
                case 15:
                    if (q(obj, i11, i4, i5, i6)) {
                        c2 = CodedOutputStream.I(J, unsafe.getInt(obj, K));
                        i12 += c2;
                    }
                    break;
                case 16:
                    if (q(obj, i11, i4, i5, i6)) {
                        c2 = CodedOutputStream.K(J, unsafe.getLong(obj, K));
                        i12 += c2;
                    }
                    break;
                case 17:
                    if (q(obj, i11, i4, i5, i6)) {
                        c2 = CodedOutputStream.r(J, (i0) unsafe.getObject(obj, K), l(i11));
                        i12 += c2;
                    }
                    break;
                case 18:
                    c2 = y0.h(J, (List) unsafe.getObject(obj, K), false);
                    i12 += c2;
                    break;
                case 19:
                    z4 = false;
                    f4 = y0.f(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 20:
                    z4 = false;
                    f4 = y0.m(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 21:
                    z4 = false;
                    f4 = y0.x(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 22:
                    z4 = false;
                    f4 = y0.k(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 23:
                    z4 = false;
                    f4 = y0.h(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 24:
                    z4 = false;
                    f4 = y0.f(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 25:
                    z4 = false;
                    f4 = y0.a(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 26:
                    c2 = y0.u(J, (List) unsafe.getObject(obj, K));
                    i12 += c2;
                    break;
                case 27:
                    c2 = y0.p(J, (List) unsafe.getObject(obj, K), l(i11));
                    i12 += c2;
                    break;
                case 28:
                    c2 = y0.c(J, (List) unsafe.getObject(obj, K));
                    i12 += c2;
                    break;
                case 29:
                    c2 = y0.v(J, (List) unsafe.getObject(obj, K), false);
                    i12 += c2;
                    break;
                case 30:
                    z4 = false;
                    f4 = y0.d(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 31:
                    z4 = false;
                    f4 = y0.f(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 32:
                    z4 = false;
                    f4 = y0.h(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 33:
                    z4 = false;
                    f4 = y0.q(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 34:
                    z4 = false;
                    f4 = y0.s(J, (List) unsafe.getObject(obj, K), false);
                    i12 += f4;
                    break;
                case 35:
                    i7 = y0.i((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 36:
                    i7 = y0.g((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 37:
                    i7 = y0.n((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 38:
                    i7 = y0.y((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 39:
                    i7 = y0.l((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 40:
                    i7 = y0.i((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 41:
                    i7 = y0.g((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 42:
                    i7 = y0.b((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 43:
                    i7 = y0.w((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 44:
                    i7 = y0.e((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 45:
                    i7 = y0.g((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 46:
                    i7 = y0.i((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 47:
                    i7 = y0.r((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 48:
                    i7 = y0.t((List) unsafe.getObject(obj, K));
                    if (i7 > 0) {
                        if (this.f5063i) {
                            unsafe.putInt(obj, i14, i7);
                        }
                        O = CodedOutputStream.O(J);
                        Q = CodedOutputStream.Q(i7);
                        E = O + Q + i7;
                        i12 += E;
                    }
                    break;
                case 49:
                    c2 = y0.j(J, (List) unsafe.getObject(obj, K), l(i11));
                    i12 += c2;
                    break;
                case 50:
                    c2 = this.f5071q.getSerializedSize(J, unsafe.getObject(obj, K), k(i11));
                    i12 += c2;
                    break;
                case 51:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.h(J, 0.0d);
                        i12 += c2;
                    }
                    break;
                case 52:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.p(J, 0.0f);
                        i12 += c2;
                    }
                    break;
                case 53:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.w(J, P(obj, K));
                        i12 += c2;
                    }
                    break;
                case 54:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.R(J, P(obj, K));
                        i12 += c2;
                    }
                    break;
                case 55:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.u(J, O(obj, K));
                        i12 += c2;
                    }
                    break;
                case 56:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.n(J, 0L);
                        i12 += c2;
                    }
                    break;
                case 57:
                    if (w(obj, J, i11)) {
                        E = CodedOutputStream.l(J, 0);
                        i12 += E;
                    }
                    break;
                case 58:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.c(J, true);
                        i12 += c2;
                    }
                    break;
                case 59:
                    if (w(obj, J, i11)) {
                        Object object2 = unsafe.getObject(obj, K);
                        c2 = object2 instanceof ByteString ? CodedOutputStream.f(J, (ByteString) object2) : CodedOutputStream.M(J, (String) object2);
                        i12 += c2;
                    }
                    break;
                case 60:
                    if (w(obj, J, i11)) {
                        c2 = y0.o(J, unsafe.getObject(obj, K), l(i11));
                        i12 += c2;
                    }
                    break;
                case 61:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.f(J, (ByteString) unsafe.getObject(obj, K));
                        i12 += c2;
                    }
                    break;
                case 62:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.P(J, O(obj, K));
                        i12 += c2;
                    }
                    break;
                case 63:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.j(J, O(obj, K));
                        i12 += c2;
                    }
                    break;
                case 64:
                    if (w(obj, J, i11)) {
                        E = CodedOutputStream.E(J, 0);
                        i12 += E;
                    }
                    break;
                case 65:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.G(J, 0L);
                        i12 += c2;
                    }
                    break;
                case 66:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.I(J, O(obj, K));
                        i12 += c2;
                    }
                    break;
                case 67:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.K(J, P(obj, K));
                        i12 += c2;
                    }
                    break;
                case 68:
                    if (w(obj, J, i11)) {
                        c2 = CodedOutputStream.r(J, (i0) unsafe.getObject(obj, K), l(i11));
                        i12 += c2;
                    }
                    break;
            }
            i11 += 3;
            i9 = i4;
            i10 = i5;
            i8 = 1048575;
        }
        int m4 = i12 + m(this.f5069o, obj);
        return this.f5060f ? m4 + this.f5070p.c(obj).h() : m4;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0019. Please report as an issue. */
    @Override // androidx.datastore.preferences.protobuf.w0
    public int hashCode(Object obj) {
        int i4;
        int f4;
        int length = this.a.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int d02 = d0(i6);
            int J = J(i6);
            long K = K(d02);
            int i7 = 37;
            switch (c0(d02)) {
                case 0:
                    i4 = i5 * 53;
                    f4 = u.f(Double.doubleToLongBits(f1.u(obj, K)));
                    i5 = i4 + f4;
                    break;
                case 1:
                    i4 = i5 * 53;
                    f4 = Float.floatToIntBits(f1.v(obj, K));
                    i5 = i4 + f4;
                    break;
                case 2:
                    i4 = i5 * 53;
                    f4 = u.f(f1.x(obj, K));
                    i5 = i4 + f4;
                    break;
                case 3:
                    i4 = i5 * 53;
                    f4 = u.f(f1.x(obj, K));
                    i5 = i4 + f4;
                    break;
                case 4:
                    i4 = i5 * 53;
                    f4 = f1.w(obj, K);
                    i5 = i4 + f4;
                    break;
                case 5:
                    i4 = i5 * 53;
                    f4 = u.f(f1.x(obj, K));
                    i5 = i4 + f4;
                    break;
                case 6:
                    i4 = i5 * 53;
                    f4 = f1.w(obj, K);
                    i5 = i4 + f4;
                    break;
                case 7:
                    i4 = i5 * 53;
                    f4 = u.c(f1.p(obj, K));
                    i5 = i4 + f4;
                    break;
                case 8:
                    i4 = i5 * 53;
                    f4 = ((String) f1.z(obj, K)).hashCode();
                    i5 = i4 + f4;
                    break;
                case 9:
                    Object z4 = f1.z(obj, K);
                    if (z4 != null) {
                        i7 = z4.hashCode();
                    }
                    i5 = (i5 * 53) + i7;
                    break;
                case 10:
                    i4 = i5 * 53;
                    f4 = f1.z(obj, K).hashCode();
                    i5 = i4 + f4;
                    break;
                case 11:
                    i4 = i5 * 53;
                    f4 = f1.w(obj, K);
                    i5 = i4 + f4;
                    break;
                case 12:
                    i4 = i5 * 53;
                    f4 = f1.w(obj, K);
                    i5 = i4 + f4;
                    break;
                case 13:
                    i4 = i5 * 53;
                    f4 = f1.w(obj, K);
                    i5 = i4 + f4;
                    break;
                case 14:
                    i4 = i5 * 53;
                    f4 = u.f(f1.x(obj, K));
                    i5 = i4 + f4;
                    break;
                case 15:
                    i4 = i5 * 53;
                    f4 = f1.w(obj, K);
                    i5 = i4 + f4;
                    break;
                case 16:
                    i4 = i5 * 53;
                    f4 = u.f(f1.x(obj, K));
                    i5 = i4 + f4;
                    break;
                case 17:
                    Object z5 = f1.z(obj, K);
                    if (z5 != null) {
                        i7 = z5.hashCode();
                    }
                    i5 = (i5 * 53) + i7;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i4 = i5 * 53;
                    f4 = f1.z(obj, K).hashCode();
                    i5 = i4 + f4;
                    break;
                case 50:
                    i4 = i5 * 53;
                    f4 = f1.z(obj, K).hashCode();
                    i5 = i4 + f4;
                    break;
                case 51:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = u.f(Double.doubleToLongBits(M(obj, K)));
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = Float.floatToIntBits(N(obj, K));
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = u.f(P(obj, K));
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = u.f(P(obj, K));
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = O(obj, K);
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = u.f(P(obj, K));
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = O(obj, K);
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = u.c(L(obj, K));
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = ((String) f1.z(obj, K)).hashCode();
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = f1.z(obj, K).hashCode();
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = f1.z(obj, K).hashCode();
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = O(obj, K);
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = O(obj, K);
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = O(obj, K);
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = u.f(P(obj, K));
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = O(obj, K);
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = u.f(P(obj, K));
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (w(obj, J, i6)) {
                        i4 = i5 * 53;
                        f4 = f1.z(obj, K).hashCode();
                        i5 = i4 + f4;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i5 * 53) + this.f5069o.g(obj).hashCode();
        return this.f5060f ? (hashCode * 53) + this.f5070p.c(obj).hashCode() : hashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public final boolean isInitialized(Object obj) {
        int i4;
        int i5;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i8 < this.f5065k) {
            int i9 = this.f5064j[i8];
            int J = J(i9);
            int d02 = d0(i9);
            int i10 = this.a[i9 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i6) {
                if (i11 != 1048575) {
                    i7 = f5055s.getInt(obj, i11);
                }
                i5 = i7;
                i4 = i11;
            } else {
                i4 = i6;
                i5 = i7;
            }
            if (x(d02) && !q(obj, i9, i4, i5, i12)) {
                return false;
            }
            int c02 = c0(d02);
            if (c02 != 9 && c02 != 17) {
                if (c02 != 27) {
                    if (c02 == 60 || c02 == 68) {
                        if (w(obj, J, i9) && !r(obj, d02, l(i9))) {
                            return false;
                        }
                    } else if (c02 != 49) {
                        if (c02 == 50 && !t(obj, d02, i9)) {
                            return false;
                        }
                    }
                }
                if (!s(obj, d02, i9)) {
                    return false;
                }
            } else if (q(obj, i9, i4, i5, i12) && !r(obj, d02, l(i9))) {
                return false;
            }
            i8++;
            i6 = i4;
            i7 = i5;
        }
        return !this.f5060f || this.f5070p.c(obj).k();
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public void makeImmutable(Object obj) {
        if (u(obj)) {
            if (obj instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                generatedMessageLite.i();
                generatedMessageLite.h();
                generatedMessageLite.A();
            }
            int length = this.a.length;
            for (int i4 = 0; i4 < length; i4 += 3) {
                int d02 = d0(i4);
                long K = K(d02);
                int c02 = c0(d02);
                if (c02 != 9) {
                    if (c02 != 60 && c02 != 68) {
                        switch (c02) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f5068n.a(obj, K);
                                break;
                            case 50:
                                Unsafe unsafe = f5055s;
                                Object object = unsafe.getObject(obj, K);
                                if (object != null) {
                                    unsafe.putObject(obj, K, this.f5071q.toImmutable(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (w(obj, J(i4), i4)) {
                        l(i4).makeImmutable(f5055s.getObject(obj, K));
                    }
                }
                if (p(obj, i4)) {
                    l(i4).makeImmutable(f5055s.getObject(obj, K));
                }
            }
            this.f5069o.j(obj);
            if (this.f5060f) {
                this.f5070p.f(obj);
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public void mergeFrom(Object obj, Object obj2) {
        e(obj);
        obj2.getClass();
        for (int i4 = 0; i4 < this.a.length; i4 += 3) {
            D(obj, obj2, i4);
        }
        y0.F(this.f5069o, obj, obj2);
        if (this.f5060f) {
            y0.D(this.f5070p, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w0
    public Object newInstance() {
        return this.f5067m.newInstance(this.f5059e);
    }
}
