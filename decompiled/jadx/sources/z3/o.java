package z3;

import androidx.room.RoomDatabase;

/* loaded from: classes.dex */
public final class o implements n {
    private final RoomDatabase a;

    /* renamed from: b, reason: collision with root package name */
    private final f3.a f15018b;

    /* renamed from: c, reason: collision with root package name */
    private final f3.d f15019c;

    /* renamed from: d, reason: collision with root package name */
    private final f3.d f15020d;

    /* loaded from: classes.dex */
    class a extends f3.a {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // f3.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(j3.f fVar, m mVar) {
            String str = mVar.a;
            if (str == null) {
                fVar.T(1);
            } else {
                fVar.F(1, str);
            }
            byte[] k4 = androidx.work.d.k(mVar.f15017b);
            if (k4 == null) {
                fVar.T(2);
            } else {
                fVar.N(2, k4);
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends f3.d {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* loaded from: classes.dex */
    class c extends f3.d {
        c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "DELETE FROM WorkProgress";
        }
    }

    public o(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f15018b = new a(roomDatabase);
        this.f15019c = new b(roomDatabase);
        this.f15020d = new c(roomDatabase);
    }

    @Override // z3.n
    public void a(String str) {
        this.a.b();
        j3.f a3 = this.f15019c.a();
        if (str == null) {
            a3.T(1);
        } else {
            a3.F(1, str);
        }
        this.a.c();
        try {
            a3.i();
            this.a.r();
        } finally {
            this.a.g();
            this.f15019c.f(a3);
        }
    }

    @Override // z3.n
    public void b() {
        this.a.b();
        j3.f a3 = this.f15020d.a();
        this.a.c();
        try {
            a3.i();
            this.a.r();
        } finally {
            this.a.g();
            this.f15020d.f(a3);
        }
    }

    @Override // z3.n
    public void c(m mVar) {
        this.a.b();
        this.a.c();
        try {
            this.f15018b.h(mVar);
            this.a.r();
        } finally {
            this.a.g();
        }
    }
}
