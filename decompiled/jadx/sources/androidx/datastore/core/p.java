package androidx.datastore.core;

/* loaded from: classes.dex */
public abstract class p {

    /* loaded from: classes.dex */
    public static final class a extends p {
        private final l7.p a;

        /* renamed from: b, reason: collision with root package name */
        private final kotlinx.coroutines.x f4847b;

        /* renamed from: c, reason: collision with root package name */
        private final t f4848c;

        /* renamed from: d, reason: collision with root package name */
        private final kotlin.coroutines.d f4849d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l7.p pVar, kotlinx.coroutines.x xVar, t tVar, kotlin.coroutines.d dVar) {
            super(null);
            kotlin.jvm.internal.p.i(pVar, "transform");
            kotlin.jvm.internal.p.i(xVar, "ack");
            kotlin.jvm.internal.p.i(dVar, "callerContext");
            this.a = pVar;
            this.f4847b = xVar;
            this.f4848c = tVar;
            this.f4849d = dVar;
        }

        public final kotlinx.coroutines.x a() {
            return this.f4847b;
        }

        public final kotlin.coroutines.d b() {
            return this.f4849d;
        }

        public t c() {
            return this.f4848c;
        }

        public final l7.p d() {
            return this.a;
        }
    }

    private p() {
    }

    public /* synthetic */ p(kotlin.jvm.internal.i iVar) {
        this();
    }
}
