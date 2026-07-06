package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class f1 {
    private static final Unsafe a = A();

    /* renamed from: b, reason: collision with root package name */
    private static final Class f5007b = androidx.datastore.preferences.protobuf.d.b();

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f5008c = m(Long.TYPE);

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f5009d = m(Integer.TYPE);

    /* renamed from: e, reason: collision with root package name */
    private static final e f5010e = y();

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f5011f = Q();

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f5012g = P();

    /* renamed from: h, reason: collision with root package name */
    static final long f5013h;

    /* renamed from: i, reason: collision with root package name */
    private static final long f5014i;

    /* renamed from: j, reason: collision with root package name */
    private static final long f5015j;

    /* renamed from: k, reason: collision with root package name */
    private static final long f5016k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f5017l;

    /* renamed from: m, reason: collision with root package name */
    private static final long f5018m;

    /* renamed from: n, reason: collision with root package name */
    private static final long f5019n;

    /* renamed from: o, reason: collision with root package name */
    private static final long f5020o;

    /* renamed from: p, reason: collision with root package name */
    private static final long f5021p;

    /* renamed from: q, reason: collision with root package name */
    private static final long f5022q;

    /* renamed from: r, reason: collision with root package name */
    private static final long f5023r;

    /* renamed from: s, reason: collision with root package name */
    private static final long f5024s;

    /* renamed from: t, reason: collision with root package name */
    private static final long f5025t;

    /* renamed from: u, reason: collision with root package name */
    private static final long f5026u;

    /* renamed from: v, reason: collision with root package name */
    private static final int f5027v;

    /* renamed from: w, reason: collision with root package name */
    static final boolean f5028w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements PrivilegedExceptionAction {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public boolean c(Object obj, long j2) {
            return f1.f5028w ? f1.q(obj, j2) : f1.r(obj, j2);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public double d(Object obj, long j2) {
            return Double.longBitsToDouble(g(obj, j2));
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public float e(Object obj, long j2) {
            return Float.intBitsToFloat(f(obj, j2));
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void j(Object obj, long j2, boolean z4) {
            if (f1.f5028w) {
                f1.F(obj, j2, z4);
            } else {
                f1.G(obj, j2, z4);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void k(Object obj, long j2, byte b2) {
            if (f1.f5028w) {
                f1.I(obj, j2, b2);
            } else {
                f1.J(obj, j2, b2);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void l(Object obj, long j2, double d3) {
            o(obj, j2, Double.doubleToLongBits(d3));
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void m(Object obj, long j2, float f4) {
            n(obj, j2, Float.floatToIntBits(f4));
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public boolean r() {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public boolean c(Object obj, long j2) {
            return f1.f5028w ? f1.q(obj, j2) : f1.r(obj, j2);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public double d(Object obj, long j2) {
            return Double.longBitsToDouble(g(obj, j2));
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public float e(Object obj, long j2) {
            return Float.intBitsToFloat(f(obj, j2));
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void j(Object obj, long j2, boolean z4) {
            if (f1.f5028w) {
                f1.F(obj, j2, z4);
            } else {
                f1.G(obj, j2, z4);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void k(Object obj, long j2, byte b2) {
            if (f1.f5028w) {
                f1.I(obj, j2, b2);
            } else {
                f1.J(obj, j2, b2);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void l(Object obj, long j2, double d3) {
            o(obj, j2, Double.doubleToLongBits(d3));
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void m(Object obj, long j2, float f4) {
            n(obj, j2, Float.floatToIntBits(f4));
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public boolean r() {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public boolean c(Object obj, long j2) {
            return this.a.getBoolean(obj, j2);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public double d(Object obj, long j2) {
            return this.a.getDouble(obj, j2);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public float e(Object obj, long j2) {
            return this.a.getFloat(obj, j2);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void j(Object obj, long j2, boolean z4) {
            this.a.putBoolean(obj, j2, z4);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void k(Object obj, long j2, byte b2) {
            this.a.putByte(obj, j2, b2);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void l(Object obj, long j2, double d3) {
            this.a.putDouble(obj, j2, d3);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public void m(Object obj, long j2, float f4) {
            this.a.putFloat(obj, j2, f4);
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public boolean q() {
            if (!super.q()) {
                return false;
            }
            try {
                Class<?> cls = this.a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                f1.D(th);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f1.e
        public boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                f1.D(th);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class e {
        Unsafe a;

        e(Unsafe unsafe) {
            this.a = unsafe;
        }

        public final int a(Class cls) {
            return this.a.arrayBaseOffset(cls);
        }

        public final int b(Class cls) {
            return this.a.arrayIndexScale(cls);
        }

        public abstract boolean c(Object obj, long j2);

        public abstract double d(Object obj, long j2);

        public abstract float e(Object obj, long j2);

        public final int f(Object obj, long j2) {
            return this.a.getInt(obj, j2);
        }

        public final long g(Object obj, long j2) {
            return this.a.getLong(obj, j2);
        }

        public final Object h(Object obj, long j2) {
            return this.a.getObject(obj, j2);
        }

        public final long i(Field field) {
            return this.a.objectFieldOffset(field);
        }

        public abstract void j(Object obj, long j2, boolean z4);

        public abstract void k(Object obj, long j2, byte b2);

        public abstract void l(Object obj, long j2, double d3);

        public abstract void m(Object obj, long j2, float f4);

        public final void n(Object obj, long j2, int i4) {
            this.a.putInt(obj, j2, i4);
        }

        public final void o(Object obj, long j2, long j4) {
            this.a.putLong(obj, j2, j4);
        }

        public final void p(Object obj, long j2, Object obj2) {
            this.a.putObject(obj, j2, obj2);
        }

        public boolean q() {
            Unsafe unsafe = this.a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                f1.D(th);
                return false;
            }
        }

        public boolean r() {
            Unsafe unsafe = this.a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return f1.b() != null;
            } catch (Throwable th) {
                f1.D(th);
                return false;
            }
        }
    }

    static {
        long j2 = j(byte[].class);
        f5013h = j2;
        f5014i = j(boolean[].class);
        f5015j = k(boolean[].class);
        f5016k = j(int[].class);
        f5017l = k(int[].class);
        f5018m = j(long[].class);
        f5019n = k(long[].class);
        f5020o = j(float[].class);
        f5021p = k(float[].class);
        f5022q = j(double[].class);
        f5023r = k(double[].class);
        f5024s = j(Object[].class);
        f5025t = k(Object[].class);
        f5026u = o(l());
        f5027v = (int) (j2 & 7);
        f5028w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Unsafe A() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean B() {
        return f5012g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean C() {
        return f5011f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void D(Throwable th) {
        Logger.getLogger(f1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void E(Object obj, long j2, boolean z4) {
        f5010e.j(obj, j2, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(Object obj, long j2, boolean z4) {
        I(obj, j2, z4 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(Object obj, long j2, boolean z4) {
        J(obj, j2, z4 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void H(byte[] bArr, long j2, byte b2) {
        f5010e.k(bArr, f5013h + j2, b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(Object obj, long j2, byte b2) {
        long j4 = (-4) & j2;
        int w2 = w(obj, j4);
        int i4 = ((~((int) j2)) & 3) << 3;
        M(obj, j4, ((255 & b2) << i4) | (w2 & (~(255 << i4))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(Object obj, long j2, byte b2) {
        long j4 = (-4) & j2;
        int i4 = (((int) j2) & 3) << 3;
        M(obj, j4, ((255 & b2) << i4) | (w(obj, j4) & (~(255 << i4))));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void K(Object obj, long j2, double d3) {
        f5010e.l(obj, j2, d3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void L(Object obj, long j2, float f4) {
        f5010e.m(obj, j2, f4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void M(Object obj, long j2, int i4) {
        f5010e.n(obj, j2, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void N(Object obj, long j2, long j4) {
        f5010e.o(obj, j2, j4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void O(Object obj, long j2, Object obj2) {
        f5010e.p(obj, j2, obj2);
    }

    private static boolean P() {
        e eVar = f5010e;
        if (eVar == null) {
            return false;
        }
        return eVar.q();
    }

    private static boolean Q() {
        e eVar = f5010e;
        if (eVar == null) {
            return false;
        }
        return eVar.r();
    }

    static /* synthetic */ Field b() {
        return l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object i(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e4) {
            throw new IllegalStateException(e4);
        }
    }

    private static int j(Class cls) {
        if (f5012g) {
            return f5010e.a(cls);
        }
        return -1;
    }

    private static int k(Class cls) {
        if (f5012g) {
            return f5010e.b(cls);
        }
        return -1;
    }

    private static Field l() {
        Field n4;
        if (androidx.datastore.preferences.protobuf.d.c() && (n4 = n(Buffer.class, "effectiveDirectAddress")) != null) {
            return n4;
        }
        Field n5 = n(Buffer.class, "address");
        if (n5 == null || n5.getType() != Long.TYPE) {
            return null;
        }
        return n5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean m(Class cls) {
        if (!androidx.datastore.preferences.protobuf.d.c()) {
            return false;
        }
        try {
            Class cls2 = f5007b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Field n(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long o(Field field) {
        e eVar;
        if (field == null || (eVar = f5010e) == null) {
            return -1L;
        }
        return eVar.i(field);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean p(Object obj, long j2) {
        return f5010e.c(obj, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean q(Object obj, long j2) {
        return s(obj, j2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean r(Object obj, long j2) {
        return t(obj, j2) != 0;
    }

    private static byte s(Object obj, long j2) {
        return (byte) ((w(obj, (-4) & j2) >>> ((int) (((~j2) & 3) << 3))) & 255);
    }

    private static byte t(Object obj, long j2) {
        return (byte) ((w(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static double u(Object obj, long j2) {
        return f5010e.d(obj, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float v(Object obj, long j2) {
        return f5010e.e(obj, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int w(Object obj, long j2) {
        return f5010e.f(obj, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long x(Object obj, long j2) {
        return f5010e.g(obj, j2);
    }

    private static e y() {
        Unsafe unsafe = a;
        if (unsafe == null) {
            return null;
        }
        if (!androidx.datastore.preferences.protobuf.d.c()) {
            return new d(unsafe);
        }
        if (f5008c) {
            return new c(unsafe);
        }
        if (f5009d) {
            return new b(unsafe);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object z(Object obj, long j2) {
        return f5010e.h(obj, j2);
    }
}
