package z3;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class l implements k {
    private final RoomDatabase a;

    /* renamed from: b, reason: collision with root package name */
    private final f3.a f15015b;

    /* loaded from: classes.dex */
    class a extends f3.a {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // f3.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(j3.f fVar, j jVar) {
            String str = jVar.a;
            if (str == null) {
                fVar.T(1);
            } else {
                fVar.F(1, str);
            }
            String str2 = jVar.f15014b;
            if (str2 == null) {
                fVar.T(2);
            } else {
                fVar.F(2, str2);
            }
        }
    }

    public l(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f15015b = new a(roomDatabase);
    }

    @Override // z3.k
    public void a(j jVar) {
        this.a.b();
        this.a.c();
        try {
            this.f15015b.h(jVar);
            this.a.r();
        } finally {
            this.a.g();
        }
    }

    @Override // z3.k
    public List b(String str) {
        f3.c c2 = f3.c.c("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            c2.T(1);
        } else {
            c2.F(1, str);
        }
        this.a.b();
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                arrayList.add(b2.getString(0));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }
}
