package z3;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class c implements b {
    private final RoomDatabase a;

    /* renamed from: b, reason: collision with root package name */
    private final f3.a f15004b;

    /* loaded from: classes.dex */
    class a extends f3.a {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // f3.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(j3.f fVar, z3.a aVar) {
            String str = aVar.a;
            if (str == null) {
                fVar.T(1);
            } else {
                fVar.F(1, str);
            }
            String str2 = aVar.f15003b;
            if (str2 == null) {
                fVar.T(2);
            } else {
                fVar.F(2, str2);
            }
        }
    }

    public c(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f15004b = new a(roomDatabase);
    }

    @Override // z3.b
    public List a(String str) {
        f3.c c2 = f3.c.c("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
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

    @Override // z3.b
    public boolean b(String str) {
        f3.c c2 = f3.c.c("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            c2.T(1);
        } else {
            c2.F(1, str);
        }
        this.a.b();
        boolean z4 = false;
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            if (b2.moveToFirst()) {
                z4 = b2.getInt(0) != 0;
            }
            return z4;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // z3.b
    public void c(z3.a aVar) {
        this.a.b();
        this.a.c();
        try {
            this.f15004b.h(aVar);
            this.a.r();
        } finally {
            this.a.g();
        }
    }

    @Override // z3.b
    public boolean d(String str) {
        f3.c c2 = f3.c.c("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            c2.T(1);
        } else {
            c2.F(1, str);
        }
        this.a.b();
        boolean z4 = false;
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            if (b2.moveToFirst()) {
                z4 = b2.getInt(0) != 0;
            }
            return z4;
        } finally {
            b2.close();
            c2.release();
        }
    }
}
