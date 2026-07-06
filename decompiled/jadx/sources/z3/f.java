package z3;

import android.database.Cursor;
import androidx.room.RoomDatabase;

/* loaded from: classes.dex */
public final class f implements e {
    private final RoomDatabase a;

    /* renamed from: b, reason: collision with root package name */
    private final f3.a f15007b;

    /* loaded from: classes.dex */
    class a extends f3.a {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // f3.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(j3.f fVar, d dVar) {
            String str = dVar.a;
            if (str == null) {
                fVar.T(1);
            } else {
                fVar.F(1, str);
            }
            Long l4 = dVar.f15006b;
            if (l4 == null) {
                fVar.T(2);
            } else {
                fVar.M(2, l4.longValue());
            }
        }
    }

    public f(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f15007b = new a(roomDatabase);
    }

    @Override // z3.e
    public void a(d dVar) {
        this.a.b();
        this.a.c();
        try {
            this.f15007b.h(dVar);
            this.a.r();
        } finally {
            this.a.g();
        }
    }

    @Override // z3.e
    public Long b(String str) {
        f3.c c2 = f3.c.c("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            c2.T(1);
        } else {
            c2.F(1, str);
        }
        this.a.b();
        Long l4 = null;
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            if (b2.moveToFirst() && !b2.isNull(0)) {
                l4 = Long.valueOf(b2.getLong(0));
            }
            return l4;
        } finally {
            b2.close();
            c2.release();
        }
    }
}
