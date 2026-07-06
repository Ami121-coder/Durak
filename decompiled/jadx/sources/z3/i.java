package z3;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class i implements h {
    private final RoomDatabase a;

    /* renamed from: b, reason: collision with root package name */
    private final f3.a f15010b;

    /* renamed from: c, reason: collision with root package name */
    private final f3.d f15011c;

    /* loaded from: classes.dex */
    class a extends f3.a {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // f3.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(j3.f fVar, g gVar) {
            String str = gVar.a;
            if (str == null) {
                fVar.T(1);
            } else {
                fVar.F(1, str);
            }
            fVar.M(2, gVar.f15009b);
        }
    }

    /* loaded from: classes.dex */
    class b extends f3.d {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public i(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f15010b = new a(roomDatabase);
        this.f15011c = new b(roomDatabase);
    }

    @Override // z3.h
    public void a(g gVar) {
        this.a.b();
        this.a.c();
        try {
            this.f15010b.h(gVar);
            this.a.r();
        } finally {
            this.a.g();
        }
    }

    @Override // z3.h
    public g b(String str) {
        f3.c c2 = f3.c.c("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            c2.T(1);
        } else {
            c2.F(1, str);
        }
        this.a.b();
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            return b2.moveToFirst() ? new g(b2.getString(h3.b.b(b2, "work_spec_id")), b2.getInt(h3.b.b(b2, "system_id"))) : null;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // z3.h
    public List c() {
        f3.c c2 = f3.c.c("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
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

    @Override // z3.h
    public void d(String str) {
        this.a.b();
        j3.f a3 = this.f15011c.a();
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
            this.f15011c.f(a3);
        }
    }
}
