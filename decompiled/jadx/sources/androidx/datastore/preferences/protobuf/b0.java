package androidx.datastore.preferences.protobuf;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b0 implements x0 {

    /* renamed from: b, reason: collision with root package name */
    private static final h0 f4992b = new a();
    private final h0 a;

    /* loaded from: classes.dex */
    class a implements h0 {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.h0
        public boolean isSupported(Class cls) {
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.h0
        public g0 messageInfoFor(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            a = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c implements h0 {
        private h0[] a;

        c(h0... h0VarArr) {
            this.a = h0VarArr;
        }

        @Override // androidx.datastore.preferences.protobuf.h0
        public boolean isSupported(Class cls) {
            for (h0 h0Var : this.a) {
                if (h0Var.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.h0
        public g0 messageInfoFor(Class cls) {
            for (h0 h0Var : this.a) {
                if (h0Var.isSupported(cls)) {
                    return h0Var.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public b0() {
        this(b());
    }

    private b0(h0 h0Var) {
        this.a = (h0) u.b(h0Var, "messageInfoFactory");
    }

    private static boolean a(g0 g0Var) {
        return b.a[g0Var.getSyntax().ordinal()] != 1;
    }

    private static h0 b() {
        return new c(s.a(), c());
    }

    private static h0 c() {
        if (s0.f5085d) {
            return f4992b;
        }
        try {
            return (h0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f4992b;
        }
    }

    private static w0 d(Class cls, g0 g0Var) {
        if (e(cls)) {
            return l0.G(cls, g0Var, p0.b(), z.b(), y0.K(), a(g0Var) ? p.b() : null, f0.b());
        }
        return l0.G(cls, g0Var, p0.a(), z.a(), y0.J(), a(g0Var) ? p.a() : null, f0.a());
    }

    private static boolean e(Class cls) {
        return s0.f5085d || GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public w0 createSchema(Class cls) {
        y0.G(cls);
        g0 messageInfoFor = this.a.messageInfoFor(cls);
        return messageInfoFor.isMessageSetWireFormat() ? e(cls) ? m0.e(y0.K(), p.b(), messageInfoFor.getDefaultInstance()) : m0.e(y0.J(), p.a(), messageInfoFor.getDefaultInstance()) : d(cls, messageInfoFor);
    }
}
