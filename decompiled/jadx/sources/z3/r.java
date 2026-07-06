package z3;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.work.WorkInfo$State;
import java.util.ArrayList;
import java.util.List;
import z3.p;

/* loaded from: classes.dex */
public final class r implements q {
    private final RoomDatabase a;

    /* renamed from: b, reason: collision with root package name */
    private final f3.a f15044b;

    /* renamed from: c, reason: collision with root package name */
    private final f3.d f15045c;

    /* renamed from: d, reason: collision with root package name */
    private final f3.d f15046d;

    /* renamed from: e, reason: collision with root package name */
    private final f3.d f15047e;

    /* renamed from: f, reason: collision with root package name */
    private final f3.d f15048f;

    /* renamed from: g, reason: collision with root package name */
    private final f3.d f15049g;

    /* renamed from: h, reason: collision with root package name */
    private final f3.d f15050h;

    /* renamed from: i, reason: collision with root package name */
    private final f3.d f15051i;

    /* renamed from: j, reason: collision with root package name */
    private final f3.d f15052j;

    /* loaded from: classes.dex */
    class a extends f3.a {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // f3.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(j3.f fVar, p pVar) {
            String str = pVar.a;
            if (str == null) {
                fVar.T(1);
            } else {
                fVar.F(1, str);
            }
            fVar.M(2, v.j(pVar.f15026b));
            String str2 = pVar.f15027c;
            if (str2 == null) {
                fVar.T(3);
            } else {
                fVar.F(3, str2);
            }
            String str3 = pVar.f15028d;
            if (str3 == null) {
                fVar.T(4);
            } else {
                fVar.F(4, str3);
            }
            byte[] k4 = androidx.work.d.k(pVar.f15029e);
            if (k4 == null) {
                fVar.T(5);
            } else {
                fVar.N(5, k4);
            }
            byte[] k5 = androidx.work.d.k(pVar.f15030f);
            if (k5 == null) {
                fVar.T(6);
            } else {
                fVar.N(6, k5);
            }
            fVar.M(7, pVar.f15031g);
            fVar.M(8, pVar.f15032h);
            fVar.M(9, pVar.f15033i);
            fVar.M(10, pVar.f15035k);
            fVar.M(11, v.a(pVar.f15036l));
            fVar.M(12, pVar.f15037m);
            fVar.M(13, pVar.f15038n);
            fVar.M(14, pVar.f15039o);
            fVar.M(15, pVar.f15040p);
            fVar.M(16, pVar.f15041q ? 1L : 0L);
            fVar.M(17, v.i(pVar.f15042r));
            androidx.work.b bVar = pVar.f15034j;
            if (bVar == null) {
                fVar.T(18);
                fVar.T(19);
                fVar.T(20);
                fVar.T(21);
                fVar.T(22);
                fVar.T(23);
                fVar.T(24);
                fVar.T(25);
                return;
            }
            fVar.M(18, v.h(bVar.b()));
            fVar.M(19, bVar.g() ? 1L : 0L);
            fVar.M(20, bVar.h() ? 1L : 0L);
            fVar.M(21, bVar.f() ? 1L : 0L);
            fVar.M(22, bVar.i() ? 1L : 0L);
            fVar.M(23, bVar.c());
            fVar.M(24, bVar.d());
            byte[] c2 = v.c(bVar.a());
            if (c2 == null) {
                fVar.T(25);
            } else {
                fVar.N(25, c2);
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
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    class c extends f3.d {
        c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    class d extends f3.d {
        d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    class e extends f3.d {
        e(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    class f extends f3.d {
        f(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    class g extends f3.d {
        g(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    class h extends f3.d {
        h(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* loaded from: classes.dex */
    class i extends f3.d {
        i(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // f3.d
        public String d() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public r(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f15044b = new a(roomDatabase);
        this.f15045c = new b(roomDatabase);
        this.f15046d = new c(roomDatabase);
        this.f15047e = new d(roomDatabase);
        this.f15048f = new e(roomDatabase);
        this.f15049g = new f(roomDatabase);
        this.f15050h = new g(roomDatabase);
        this.f15051i = new h(roomDatabase);
        this.f15052j = new i(roomDatabase);
    }

    @Override // z3.q
    public void a(String str) {
        this.a.b();
        j3.f a3 = this.f15045c.a();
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
            this.f15045c.f(a3);
        }
    }

    @Override // z3.q
    public int b(WorkInfo$State workInfo$State, String... strArr) {
        this.a.b();
        StringBuilder b2 = h3.e.b();
        b2.append("UPDATE workspec SET state=");
        b2.append("?");
        b2.append(" WHERE id IN (");
        h3.e.a(b2, strArr.length);
        b2.append(")");
        j3.f d3 = this.a.d(b2.toString());
        d3.M(1, v.j(workInfo$State));
        int i4 = 2;
        for (String str : strArr) {
            if (str == null) {
                d3.T(i4);
            } else {
                d3.F(i4, str);
            }
            i4++;
        }
        this.a.c();
        try {
            int i5 = d3.i();
            this.a.r();
            return i5;
        } finally {
            this.a.g();
        }
    }

    @Override // z3.q
    public List c(long j2) {
        f3.c cVar;
        f3.c c2 = f3.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        c2.M(1, j2);
        this.a.b();
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            int b5 = h3.b.b(b2, "required_network_type");
            int b6 = h3.b.b(b2, "requires_charging");
            int b7 = h3.b.b(b2, "requires_device_idle");
            int b8 = h3.b.b(b2, "requires_battery_not_low");
            int b9 = h3.b.b(b2, "requires_storage_not_low");
            int b10 = h3.b.b(b2, "trigger_content_update_delay");
            int b11 = h3.b.b(b2, "trigger_max_content_delay");
            int b12 = h3.b.b(b2, "content_uri_triggers");
            int b13 = h3.b.b(b2, "id");
            int b14 = h3.b.b(b2, "state");
            int b15 = h3.b.b(b2, "worker_class_name");
            int b16 = h3.b.b(b2, "input_merger_class_name");
            int b17 = h3.b.b(b2, "input");
            int b18 = h3.b.b(b2, "output");
            cVar = c2;
            try {
                int b19 = h3.b.b(b2, "initial_delay");
                int b20 = h3.b.b(b2, "interval_duration");
                int b21 = h3.b.b(b2, "flex_duration");
                int b22 = h3.b.b(b2, "run_attempt_count");
                int b23 = h3.b.b(b2, "backoff_policy");
                int b24 = h3.b.b(b2, "backoff_delay_duration");
                int b25 = h3.b.b(b2, "period_start_time");
                int b26 = h3.b.b(b2, "minimum_retention_duration");
                int b27 = h3.b.b(b2, "schedule_requested_at");
                int b28 = h3.b.b(b2, "run_in_foreground");
                int b29 = h3.b.b(b2, "out_of_quota_policy");
                int i4 = b18;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(b13);
                    int i5 = b13;
                    String string2 = b2.getString(b15);
                    int i6 = b15;
                    androidx.work.b bVar = new androidx.work.b();
                    int i7 = b5;
                    bVar.k(v.e(b2.getInt(b5)));
                    bVar.m(b2.getInt(b6) != 0);
                    bVar.n(b2.getInt(b7) != 0);
                    bVar.l(b2.getInt(b8) != 0);
                    bVar.o(b2.getInt(b9) != 0);
                    int i8 = b6;
                    int i9 = b7;
                    bVar.p(b2.getLong(b10));
                    bVar.q(b2.getLong(b11));
                    bVar.j(v.b(b2.getBlob(b12)));
                    p pVar = new p(string, string2);
                    pVar.f15026b = v.g(b2.getInt(b14));
                    pVar.f15028d = b2.getString(b16);
                    pVar.f15029e = androidx.work.d.g(b2.getBlob(b17));
                    int i10 = i4;
                    pVar.f15030f = androidx.work.d.g(b2.getBlob(i10));
                    int i11 = b19;
                    i4 = i10;
                    pVar.f15031g = b2.getLong(i11);
                    int i12 = b16;
                    int i13 = b20;
                    pVar.f15032h = b2.getLong(i13);
                    int i14 = b8;
                    int i15 = b21;
                    pVar.f15033i = b2.getLong(i15);
                    int i16 = b22;
                    pVar.f15035k = b2.getInt(i16);
                    int i17 = b23;
                    pVar.f15036l = v.d(b2.getInt(i17));
                    b21 = i15;
                    int i18 = b24;
                    pVar.f15037m = b2.getLong(i18);
                    int i19 = b25;
                    pVar.f15038n = b2.getLong(i19);
                    b25 = i19;
                    int i20 = b26;
                    pVar.f15039o = b2.getLong(i20);
                    int i21 = b27;
                    pVar.f15040p = b2.getLong(i21);
                    int i22 = b28;
                    pVar.f15041q = b2.getInt(i22) != 0;
                    int i23 = b29;
                    pVar.f15042r = v.f(b2.getInt(i23));
                    pVar.f15034j = bVar;
                    arrayList.add(pVar);
                    b6 = i8;
                    b29 = i23;
                    b16 = i12;
                    b19 = i11;
                    b20 = i13;
                    b22 = i16;
                    b27 = i21;
                    b13 = i5;
                    b15 = i6;
                    b5 = i7;
                    b28 = i22;
                    b26 = i20;
                    b7 = i9;
                    b24 = i18;
                    b8 = i14;
                    b23 = i17;
                }
                b2.close();
                cVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                cVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cVar = c2;
        }
    }

    @Override // z3.q
    public List d() {
        f3.c cVar;
        f3.c c2 = f3.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.a.b();
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            int b5 = h3.b.b(b2, "required_network_type");
            int b6 = h3.b.b(b2, "requires_charging");
            int b7 = h3.b.b(b2, "requires_device_idle");
            int b8 = h3.b.b(b2, "requires_battery_not_low");
            int b9 = h3.b.b(b2, "requires_storage_not_low");
            int b10 = h3.b.b(b2, "trigger_content_update_delay");
            int b11 = h3.b.b(b2, "trigger_max_content_delay");
            int b12 = h3.b.b(b2, "content_uri_triggers");
            int b13 = h3.b.b(b2, "id");
            int b14 = h3.b.b(b2, "state");
            int b15 = h3.b.b(b2, "worker_class_name");
            int b16 = h3.b.b(b2, "input_merger_class_name");
            int b17 = h3.b.b(b2, "input");
            int b18 = h3.b.b(b2, "output");
            cVar = c2;
            try {
                int b19 = h3.b.b(b2, "initial_delay");
                int b20 = h3.b.b(b2, "interval_duration");
                int b21 = h3.b.b(b2, "flex_duration");
                int b22 = h3.b.b(b2, "run_attempt_count");
                int b23 = h3.b.b(b2, "backoff_policy");
                int b24 = h3.b.b(b2, "backoff_delay_duration");
                int b25 = h3.b.b(b2, "period_start_time");
                int b26 = h3.b.b(b2, "minimum_retention_duration");
                int b27 = h3.b.b(b2, "schedule_requested_at");
                int b28 = h3.b.b(b2, "run_in_foreground");
                int b29 = h3.b.b(b2, "out_of_quota_policy");
                int i4 = b18;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(b13);
                    int i5 = b13;
                    String string2 = b2.getString(b15);
                    int i6 = b15;
                    androidx.work.b bVar = new androidx.work.b();
                    int i7 = b5;
                    bVar.k(v.e(b2.getInt(b5)));
                    bVar.m(b2.getInt(b6) != 0);
                    bVar.n(b2.getInt(b7) != 0);
                    bVar.l(b2.getInt(b8) != 0);
                    bVar.o(b2.getInt(b9) != 0);
                    int i8 = b6;
                    int i9 = b7;
                    bVar.p(b2.getLong(b10));
                    bVar.q(b2.getLong(b11));
                    bVar.j(v.b(b2.getBlob(b12)));
                    p pVar = new p(string, string2);
                    pVar.f15026b = v.g(b2.getInt(b14));
                    pVar.f15028d = b2.getString(b16);
                    pVar.f15029e = androidx.work.d.g(b2.getBlob(b17));
                    int i10 = i4;
                    pVar.f15030f = androidx.work.d.g(b2.getBlob(i10));
                    i4 = i10;
                    int i11 = b19;
                    pVar.f15031g = b2.getLong(i11);
                    int i12 = b17;
                    int i13 = b20;
                    pVar.f15032h = b2.getLong(i13);
                    int i14 = b8;
                    int i15 = b21;
                    pVar.f15033i = b2.getLong(i15);
                    int i16 = b22;
                    pVar.f15035k = b2.getInt(i16);
                    int i17 = b23;
                    pVar.f15036l = v.d(b2.getInt(i17));
                    b21 = i15;
                    int i18 = b24;
                    pVar.f15037m = b2.getLong(i18);
                    int i19 = b25;
                    pVar.f15038n = b2.getLong(i19);
                    b25 = i19;
                    int i20 = b26;
                    pVar.f15039o = b2.getLong(i20);
                    int i21 = b27;
                    pVar.f15040p = b2.getLong(i21);
                    int i22 = b28;
                    pVar.f15041q = b2.getInt(i22) != 0;
                    int i23 = b29;
                    pVar.f15042r = v.f(b2.getInt(i23));
                    pVar.f15034j = bVar;
                    arrayList.add(pVar);
                    b29 = i23;
                    b6 = i8;
                    b17 = i12;
                    b19 = i11;
                    b20 = i13;
                    b22 = i16;
                    b27 = i21;
                    b13 = i5;
                    b15 = i6;
                    b5 = i7;
                    b28 = i22;
                    b26 = i20;
                    b7 = i9;
                    b24 = i18;
                    b8 = i14;
                    b23 = i17;
                }
                b2.close();
                cVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                cVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cVar = c2;
        }
    }

    @Override // z3.q
    public List e(String str) {
        f3.c c2 = f3.c.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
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

    @Override // z3.q
    public WorkInfo$State f(String str) {
        f3.c c2 = f3.c.c("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            c2.T(1);
        } else {
            c2.F(1, str);
        }
        this.a.b();
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            return b2.moveToFirst() ? v.g(b2.getInt(0)) : null;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // z3.q
    public p g(String str) {
        f3.c cVar;
        int b2;
        int b5;
        int b6;
        int b7;
        int b8;
        int b9;
        int b10;
        int b11;
        int b12;
        int b13;
        int b14;
        int b15;
        int b16;
        int b17;
        p pVar;
        f3.c c2 = f3.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            c2.T(1);
        } else {
            c2.F(1, str);
        }
        this.a.b();
        Cursor b18 = h3.c.b(this.a, c2, false, null);
        try {
            b2 = h3.b.b(b18, "required_network_type");
            b5 = h3.b.b(b18, "requires_charging");
            b6 = h3.b.b(b18, "requires_device_idle");
            b7 = h3.b.b(b18, "requires_battery_not_low");
            b8 = h3.b.b(b18, "requires_storage_not_low");
            b9 = h3.b.b(b18, "trigger_content_update_delay");
            b10 = h3.b.b(b18, "trigger_max_content_delay");
            b11 = h3.b.b(b18, "content_uri_triggers");
            b12 = h3.b.b(b18, "id");
            b13 = h3.b.b(b18, "state");
            b14 = h3.b.b(b18, "worker_class_name");
            b15 = h3.b.b(b18, "input_merger_class_name");
            b16 = h3.b.b(b18, "input");
            b17 = h3.b.b(b18, "output");
            cVar = c2;
        } catch (Throwable th) {
            th = th;
            cVar = c2;
        }
        try {
            int b19 = h3.b.b(b18, "initial_delay");
            int b20 = h3.b.b(b18, "interval_duration");
            int b21 = h3.b.b(b18, "flex_duration");
            int b22 = h3.b.b(b18, "run_attempt_count");
            int b23 = h3.b.b(b18, "backoff_policy");
            int b24 = h3.b.b(b18, "backoff_delay_duration");
            int b25 = h3.b.b(b18, "period_start_time");
            int b26 = h3.b.b(b18, "minimum_retention_duration");
            int b27 = h3.b.b(b18, "schedule_requested_at");
            int b28 = h3.b.b(b18, "run_in_foreground");
            int b29 = h3.b.b(b18, "out_of_quota_policy");
            if (b18.moveToFirst()) {
                String string = b18.getString(b12);
                String string2 = b18.getString(b14);
                androidx.work.b bVar = new androidx.work.b();
                bVar.k(v.e(b18.getInt(b2)));
                bVar.m(b18.getInt(b5) != 0);
                bVar.n(b18.getInt(b6) != 0);
                bVar.l(b18.getInt(b7) != 0);
                bVar.o(b18.getInt(b8) != 0);
                bVar.p(b18.getLong(b9));
                bVar.q(b18.getLong(b10));
                bVar.j(v.b(b18.getBlob(b11)));
                p pVar2 = new p(string, string2);
                pVar2.f15026b = v.g(b18.getInt(b13));
                pVar2.f15028d = b18.getString(b15);
                pVar2.f15029e = androidx.work.d.g(b18.getBlob(b16));
                pVar2.f15030f = androidx.work.d.g(b18.getBlob(b17));
                pVar2.f15031g = b18.getLong(b19);
                pVar2.f15032h = b18.getLong(b20);
                pVar2.f15033i = b18.getLong(b21);
                pVar2.f15035k = b18.getInt(b22);
                pVar2.f15036l = v.d(b18.getInt(b23));
                pVar2.f15037m = b18.getLong(b24);
                pVar2.f15038n = b18.getLong(b25);
                pVar2.f15039o = b18.getLong(b26);
                pVar2.f15040p = b18.getLong(b27);
                pVar2.f15041q = b18.getInt(b28) != 0;
                pVar2.f15042r = v.f(b18.getInt(b29));
                pVar2.f15034j = bVar;
                pVar = pVar2;
            } else {
                pVar = null;
            }
            b18.close();
            cVar.release();
            return pVar;
        } catch (Throwable th2) {
            th = th2;
            b18.close();
            cVar.release();
            throw th;
        }
    }

    @Override // z3.q
    public List h(String str) {
        f3.c c2 = f3.c.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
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

    @Override // z3.q
    public List i(String str) {
        f3.c c2 = f3.c.c("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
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
                arrayList.add(androidx.work.d.g(b2.getBlob(0)));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // z3.q
    public List j(int i4) {
        f3.c cVar;
        f3.c c2 = f3.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        c2.M(1, i4);
        this.a.b();
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            int b5 = h3.b.b(b2, "required_network_type");
            int b6 = h3.b.b(b2, "requires_charging");
            int b7 = h3.b.b(b2, "requires_device_idle");
            int b8 = h3.b.b(b2, "requires_battery_not_low");
            int b9 = h3.b.b(b2, "requires_storage_not_low");
            int b10 = h3.b.b(b2, "trigger_content_update_delay");
            int b11 = h3.b.b(b2, "trigger_max_content_delay");
            int b12 = h3.b.b(b2, "content_uri_triggers");
            int b13 = h3.b.b(b2, "id");
            int b14 = h3.b.b(b2, "state");
            int b15 = h3.b.b(b2, "worker_class_name");
            int b16 = h3.b.b(b2, "input_merger_class_name");
            int b17 = h3.b.b(b2, "input");
            int b18 = h3.b.b(b2, "output");
            cVar = c2;
            try {
                int b19 = h3.b.b(b2, "initial_delay");
                int b20 = h3.b.b(b2, "interval_duration");
                int b21 = h3.b.b(b2, "flex_duration");
                int b22 = h3.b.b(b2, "run_attempt_count");
                int b23 = h3.b.b(b2, "backoff_policy");
                int b24 = h3.b.b(b2, "backoff_delay_duration");
                int b25 = h3.b.b(b2, "period_start_time");
                int b26 = h3.b.b(b2, "minimum_retention_duration");
                int b27 = h3.b.b(b2, "schedule_requested_at");
                int b28 = h3.b.b(b2, "run_in_foreground");
                int b29 = h3.b.b(b2, "out_of_quota_policy");
                int i5 = b18;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(b13);
                    int i6 = b13;
                    String string2 = b2.getString(b15);
                    int i7 = b15;
                    androidx.work.b bVar = new androidx.work.b();
                    int i8 = b5;
                    bVar.k(v.e(b2.getInt(b5)));
                    bVar.m(b2.getInt(b6) != 0);
                    bVar.n(b2.getInt(b7) != 0);
                    bVar.l(b2.getInt(b8) != 0);
                    bVar.o(b2.getInt(b9) != 0);
                    int i9 = b6;
                    int i10 = b7;
                    bVar.p(b2.getLong(b10));
                    bVar.q(b2.getLong(b11));
                    bVar.j(v.b(b2.getBlob(b12)));
                    p pVar = new p(string, string2);
                    pVar.f15026b = v.g(b2.getInt(b14));
                    pVar.f15028d = b2.getString(b16);
                    pVar.f15029e = androidx.work.d.g(b2.getBlob(b17));
                    int i11 = i5;
                    pVar.f15030f = androidx.work.d.g(b2.getBlob(i11));
                    i5 = i11;
                    int i12 = b19;
                    pVar.f15031g = b2.getLong(i12);
                    int i13 = b16;
                    int i14 = b20;
                    pVar.f15032h = b2.getLong(i14);
                    int i15 = b8;
                    int i16 = b21;
                    pVar.f15033i = b2.getLong(i16);
                    int i17 = b22;
                    pVar.f15035k = b2.getInt(i17);
                    int i18 = b23;
                    pVar.f15036l = v.d(b2.getInt(i18));
                    b21 = i16;
                    int i19 = b24;
                    pVar.f15037m = b2.getLong(i19);
                    int i20 = b25;
                    pVar.f15038n = b2.getLong(i20);
                    b25 = i20;
                    int i21 = b26;
                    pVar.f15039o = b2.getLong(i21);
                    int i22 = b27;
                    pVar.f15040p = b2.getLong(i22);
                    int i23 = b28;
                    pVar.f15041q = b2.getInt(i23) != 0;
                    int i24 = b29;
                    pVar.f15042r = v.f(b2.getInt(i24));
                    pVar.f15034j = bVar;
                    arrayList.add(pVar);
                    b29 = i24;
                    b6 = i9;
                    b16 = i13;
                    b19 = i12;
                    b20 = i14;
                    b22 = i17;
                    b27 = i22;
                    b13 = i6;
                    b15 = i7;
                    b5 = i8;
                    b28 = i23;
                    b26 = i21;
                    b7 = i10;
                    b24 = i19;
                    b8 = i15;
                    b23 = i18;
                }
                b2.close();
                cVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                cVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cVar = c2;
        }
    }

    @Override // z3.q
    public int k() {
        this.a.b();
        j3.f a3 = this.f15051i.a();
        this.a.c();
        try {
            int i4 = a3.i();
            this.a.r();
            return i4;
        } finally {
            this.a.g();
            this.f15051i.f(a3);
        }
    }

    @Override // z3.q
    public int l(String str, long j2) {
        this.a.b();
        j3.f a3 = this.f15050h.a();
        a3.M(1, j2);
        if (str == null) {
            a3.T(2);
        } else {
            a3.F(2, str);
        }
        this.a.c();
        try {
            int i4 = a3.i();
            this.a.r();
            return i4;
        } finally {
            this.a.g();
            this.f15050h.f(a3);
        }
    }

    @Override // z3.q
    public List m(String str) {
        f3.c c2 = f3.c.c("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c2.T(1);
        } else {
            c2.F(1, str);
        }
        this.a.b();
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            int b5 = h3.b.b(b2, "id");
            int b6 = h3.b.b(b2, "state");
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                p.b bVar = new p.b();
                bVar.a = b2.getString(b5);
                bVar.f15043b = v.g(b2.getInt(b6));
                arrayList.add(bVar);
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // z3.q
    public List n(int i4) {
        f3.c cVar;
        f3.c c2 = f3.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        c2.M(1, i4);
        this.a.b();
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            int b5 = h3.b.b(b2, "required_network_type");
            int b6 = h3.b.b(b2, "requires_charging");
            int b7 = h3.b.b(b2, "requires_device_idle");
            int b8 = h3.b.b(b2, "requires_battery_not_low");
            int b9 = h3.b.b(b2, "requires_storage_not_low");
            int b10 = h3.b.b(b2, "trigger_content_update_delay");
            int b11 = h3.b.b(b2, "trigger_max_content_delay");
            int b12 = h3.b.b(b2, "content_uri_triggers");
            int b13 = h3.b.b(b2, "id");
            int b14 = h3.b.b(b2, "state");
            int b15 = h3.b.b(b2, "worker_class_name");
            int b16 = h3.b.b(b2, "input_merger_class_name");
            int b17 = h3.b.b(b2, "input");
            int b18 = h3.b.b(b2, "output");
            cVar = c2;
            try {
                int b19 = h3.b.b(b2, "initial_delay");
                int b20 = h3.b.b(b2, "interval_duration");
                int b21 = h3.b.b(b2, "flex_duration");
                int b22 = h3.b.b(b2, "run_attempt_count");
                int b23 = h3.b.b(b2, "backoff_policy");
                int b24 = h3.b.b(b2, "backoff_delay_duration");
                int b25 = h3.b.b(b2, "period_start_time");
                int b26 = h3.b.b(b2, "minimum_retention_duration");
                int b27 = h3.b.b(b2, "schedule_requested_at");
                int b28 = h3.b.b(b2, "run_in_foreground");
                int b29 = h3.b.b(b2, "out_of_quota_policy");
                int i5 = b18;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(b13);
                    int i6 = b13;
                    String string2 = b2.getString(b15);
                    int i7 = b15;
                    androidx.work.b bVar = new androidx.work.b();
                    int i8 = b5;
                    bVar.k(v.e(b2.getInt(b5)));
                    bVar.m(b2.getInt(b6) != 0);
                    bVar.n(b2.getInt(b7) != 0);
                    bVar.l(b2.getInt(b8) != 0);
                    bVar.o(b2.getInt(b9) != 0);
                    int i9 = b6;
                    int i10 = b7;
                    bVar.p(b2.getLong(b10));
                    bVar.q(b2.getLong(b11));
                    bVar.j(v.b(b2.getBlob(b12)));
                    p pVar = new p(string, string2);
                    pVar.f15026b = v.g(b2.getInt(b14));
                    pVar.f15028d = b2.getString(b16);
                    pVar.f15029e = androidx.work.d.g(b2.getBlob(b17));
                    int i11 = i5;
                    pVar.f15030f = androidx.work.d.g(b2.getBlob(i11));
                    i5 = i11;
                    int i12 = b19;
                    pVar.f15031g = b2.getLong(i12);
                    int i13 = b16;
                    int i14 = b20;
                    pVar.f15032h = b2.getLong(i14);
                    int i15 = b8;
                    int i16 = b21;
                    pVar.f15033i = b2.getLong(i16);
                    int i17 = b22;
                    pVar.f15035k = b2.getInt(i17);
                    int i18 = b23;
                    pVar.f15036l = v.d(b2.getInt(i18));
                    b21 = i16;
                    int i19 = b24;
                    pVar.f15037m = b2.getLong(i19);
                    int i20 = b25;
                    pVar.f15038n = b2.getLong(i20);
                    b25 = i20;
                    int i21 = b26;
                    pVar.f15039o = b2.getLong(i21);
                    int i22 = b27;
                    pVar.f15040p = b2.getLong(i22);
                    int i23 = b28;
                    pVar.f15041q = b2.getInt(i23) != 0;
                    int i24 = b29;
                    pVar.f15042r = v.f(b2.getInt(i24));
                    pVar.f15034j = bVar;
                    arrayList.add(pVar);
                    b29 = i24;
                    b6 = i9;
                    b16 = i13;
                    b19 = i12;
                    b20 = i14;
                    b22 = i17;
                    b27 = i22;
                    b13 = i6;
                    b15 = i7;
                    b5 = i8;
                    b28 = i23;
                    b26 = i21;
                    b7 = i10;
                    b24 = i19;
                    b8 = i15;
                    b23 = i18;
                }
                b2.close();
                cVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                cVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cVar = c2;
        }
    }

    @Override // z3.q
    public void o(String str, androidx.work.d dVar) {
        this.a.b();
        j3.f a3 = this.f15046d.a();
        byte[] k4 = androidx.work.d.k(dVar);
        if (k4 == null) {
            a3.T(1);
        } else {
            a3.N(1, k4);
        }
        if (str == null) {
            a3.T(2);
        } else {
            a3.F(2, str);
        }
        this.a.c();
        try {
            a3.i();
            this.a.r();
        } finally {
            this.a.g();
            this.f15046d.f(a3);
        }
    }

    @Override // z3.q
    public List p() {
        f3.c cVar;
        f3.c c2 = f3.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.a.b();
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            int b5 = h3.b.b(b2, "required_network_type");
            int b6 = h3.b.b(b2, "requires_charging");
            int b7 = h3.b.b(b2, "requires_device_idle");
            int b8 = h3.b.b(b2, "requires_battery_not_low");
            int b9 = h3.b.b(b2, "requires_storage_not_low");
            int b10 = h3.b.b(b2, "trigger_content_update_delay");
            int b11 = h3.b.b(b2, "trigger_max_content_delay");
            int b12 = h3.b.b(b2, "content_uri_triggers");
            int b13 = h3.b.b(b2, "id");
            int b14 = h3.b.b(b2, "state");
            int b15 = h3.b.b(b2, "worker_class_name");
            int b16 = h3.b.b(b2, "input_merger_class_name");
            int b17 = h3.b.b(b2, "input");
            int b18 = h3.b.b(b2, "output");
            cVar = c2;
            try {
                int b19 = h3.b.b(b2, "initial_delay");
                int b20 = h3.b.b(b2, "interval_duration");
                int b21 = h3.b.b(b2, "flex_duration");
                int b22 = h3.b.b(b2, "run_attempt_count");
                int b23 = h3.b.b(b2, "backoff_policy");
                int b24 = h3.b.b(b2, "backoff_delay_duration");
                int b25 = h3.b.b(b2, "period_start_time");
                int b26 = h3.b.b(b2, "minimum_retention_duration");
                int b27 = h3.b.b(b2, "schedule_requested_at");
                int b28 = h3.b.b(b2, "run_in_foreground");
                int b29 = h3.b.b(b2, "out_of_quota_policy");
                int i4 = b18;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(b13);
                    int i5 = b13;
                    String string2 = b2.getString(b15);
                    int i6 = b15;
                    androidx.work.b bVar = new androidx.work.b();
                    int i7 = b5;
                    bVar.k(v.e(b2.getInt(b5)));
                    bVar.m(b2.getInt(b6) != 0);
                    bVar.n(b2.getInt(b7) != 0);
                    bVar.l(b2.getInt(b8) != 0);
                    bVar.o(b2.getInt(b9) != 0);
                    int i8 = b6;
                    int i9 = b7;
                    bVar.p(b2.getLong(b10));
                    bVar.q(b2.getLong(b11));
                    bVar.j(v.b(b2.getBlob(b12)));
                    p pVar = new p(string, string2);
                    pVar.f15026b = v.g(b2.getInt(b14));
                    pVar.f15028d = b2.getString(b16);
                    pVar.f15029e = androidx.work.d.g(b2.getBlob(b17));
                    int i10 = i4;
                    pVar.f15030f = androidx.work.d.g(b2.getBlob(i10));
                    i4 = i10;
                    int i11 = b19;
                    pVar.f15031g = b2.getLong(i11);
                    int i12 = b17;
                    int i13 = b20;
                    pVar.f15032h = b2.getLong(i13);
                    int i14 = b8;
                    int i15 = b21;
                    pVar.f15033i = b2.getLong(i15);
                    int i16 = b22;
                    pVar.f15035k = b2.getInt(i16);
                    int i17 = b23;
                    pVar.f15036l = v.d(b2.getInt(i17));
                    b21 = i15;
                    int i18 = b24;
                    pVar.f15037m = b2.getLong(i18);
                    int i19 = b25;
                    pVar.f15038n = b2.getLong(i19);
                    b25 = i19;
                    int i20 = b26;
                    pVar.f15039o = b2.getLong(i20);
                    int i21 = b27;
                    pVar.f15040p = b2.getLong(i21);
                    int i22 = b28;
                    pVar.f15041q = b2.getInt(i22) != 0;
                    int i23 = b29;
                    pVar.f15042r = v.f(b2.getInt(i23));
                    pVar.f15034j = bVar;
                    arrayList.add(pVar);
                    b29 = i23;
                    b6 = i8;
                    b17 = i12;
                    b19 = i11;
                    b20 = i13;
                    b22 = i16;
                    b27 = i21;
                    b13 = i5;
                    b15 = i6;
                    b5 = i7;
                    b28 = i22;
                    b26 = i20;
                    b7 = i9;
                    b24 = i18;
                    b8 = i14;
                    b23 = i17;
                }
                b2.close();
                cVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                cVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cVar = c2;
        }
    }

    @Override // z3.q
    public void q(p pVar) {
        this.a.b();
        this.a.c();
        try {
            this.f15044b.h(pVar);
            this.a.r();
        } finally {
            this.a.g();
        }
    }

    @Override // z3.q
    public boolean r() {
        boolean z4 = false;
        f3.c c2 = f3.c.c("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.a.b();
        Cursor b2 = h3.c.b(this.a, c2, false, null);
        try {
            if (b2.moveToFirst()) {
                if (b2.getInt(0) != 0) {
                    z4 = true;
                }
            }
            return z4;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // z3.q
    public int s(String str) {
        this.a.b();
        j3.f a3 = this.f15049g.a();
        if (str == null) {
            a3.T(1);
        } else {
            a3.F(1, str);
        }
        this.a.c();
        try {
            int i4 = a3.i();
            this.a.r();
            return i4;
        } finally {
            this.a.g();
            this.f15049g.f(a3);
        }
    }

    @Override // z3.q
    public int t(String str) {
        this.a.b();
        j3.f a3 = this.f15048f.a();
        if (str == null) {
            a3.T(1);
        } else {
            a3.F(1, str);
        }
        this.a.c();
        try {
            int i4 = a3.i();
            this.a.r();
            return i4;
        } finally {
            this.a.g();
            this.f15048f.f(a3);
        }
    }

    @Override // z3.q
    public void u(String str, long j2) {
        this.a.b();
        j3.f a3 = this.f15047e.a();
        a3.M(1, j2);
        if (str == null) {
            a3.T(2);
        } else {
            a3.F(2, str);
        }
        this.a.c();
        try {
            a3.i();
            this.a.r();
        } finally {
            this.a.g();
            this.f15047e.f(a3);
        }
    }
}
