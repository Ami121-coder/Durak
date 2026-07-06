package androidx.datastore.core;

import kotlin.coroutines.d;

/* loaded from: classes.dex */
public final class y implements d.b {

    /* renamed from: d, reason: collision with root package name */
    public static final a f4853d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final String f4854e = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    /* renamed from: b, reason: collision with root package name */
    private final y f4855b;

    /* renamed from: c, reason: collision with root package name */
    private final DataStoreImpl f4856c;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: androidx.datastore.core.y$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0030a implements d.c {

            /* renamed from: b, reason: collision with root package name */
            public static final C0030a f4857b = new C0030a();

            private C0030a() {
            }
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.i iVar) {
            this();
        }
    }

    public y(y yVar, DataStoreImpl dataStoreImpl) {
        kotlin.jvm.internal.p.i(dataStoreImpl, "instance");
        this.f4855b = yVar;
        this.f4856c = dataStoreImpl;
    }

    public final void b(g gVar) {
        kotlin.jvm.internal.p.i(gVar, "candidate");
        if (this.f4856c == gVar) {
            throw new IllegalStateException(f4854e.toString());
        }
        y yVar = this.f4855b;
        if (yVar != null) {
            yVar.b(gVar);
        }
    }

    public Object fold(Object obj, l7.p pVar) {
        return d.b.a.a(this, obj, pVar);
    }

    public d.b get(d.c cVar) {
        return d.b.a.b(this, cVar);
    }

    public d.c getKey() {
        return a.C0030a.f4857b;
    }

    public kotlin.coroutines.d minusKey(d.c cVar) {
        return d.b.a.c(this, cVar);
    }

    public kotlin.coroutines.d plus(kotlin.coroutines.d dVar) {
        return d.b.a.d(this, dVar);
    }
}
