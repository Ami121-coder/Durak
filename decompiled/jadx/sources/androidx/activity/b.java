package androidx.activity;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final a f1995e = new a(null);
    private final float a;

    /* renamed from: b, reason: collision with root package name */
    private final float f1996b;

    /* renamed from: c, reason: collision with root package name */
    private final float f1997c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1998d;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.i iVar) {
            this();
        }
    }

    public b(float f4, float f5, float f6, int i4) {
        this.a = f4;
        this.f1996b = f5;
        this.f1997c = f6;
        this.f1998d = i4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(android.window.BackEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.p.i(r5, r0)
            androidx.activity.a r0 = androidx.activity.a.a
            float r1 = r0.d(r5)
            float r2 = r0.e(r5)
            float r3 = r0.b(r5)
            int r5 = r0.c(r5)
            r4.<init>(r1, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.b.<init>(android.window.BackEvent):void");
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.f1996b + ", progress=" + this.f1997c + ", swipeEdge=" + this.f1998d + '}';
    }
}
