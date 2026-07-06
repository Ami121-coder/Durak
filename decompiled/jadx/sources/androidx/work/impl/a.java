package androidx.work.impl;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class a {
    public static g3.a a = new C0081a(1, 2);

    /* renamed from: b, reason: collision with root package name */
    public static g3.a f8553b = new b(3, 4);

    /* renamed from: c, reason: collision with root package name */
    public static g3.a f8554c = new c(4, 5);

    /* renamed from: d, reason: collision with root package name */
    public static g3.a f8555d = new d(6, 7);

    /* renamed from: e, reason: collision with root package name */
    public static g3.a f8556e = new e(7, 8);

    /* renamed from: f, reason: collision with root package name */
    public static g3.a f8557f = new f(8, 9);

    /* renamed from: g, reason: collision with root package name */
    public static g3.a f8558g = new g(11, 12);

    /* renamed from: androidx.work.impl.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0081a extends g3.a {
        C0081a(int i4, int i5) {
            super(i4, i5);
        }

        @Override // g3.a
        public void a(j3.b bVar) {
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.execSQL("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            bVar.execSQL("DROP TABLE IF EXISTS alarmInfo");
            bVar.execSQL("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    /* loaded from: classes.dex */
    class b extends g3.a {
        b(int i4, int i5) {
            super(i4, i5);
        }

        @Override // g3.a
        public void a(j3.b bVar) {
            bVar.execSQL("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
        }
    }

    /* loaded from: classes.dex */
    class c extends g3.a {
        c(int i4, int i5) {
            super(i4, i5);
        }

        @Override // g3.a
        public void a(j3.b bVar) {
            bVar.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            bVar.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    /* loaded from: classes.dex */
    class d extends g3.a {
        d(int i4, int i5) {
            super(i4, i5);
        }

        @Override // g3.a
        public void a(j3.b bVar) {
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    /* loaded from: classes.dex */
    class e extends g3.a {
        e(int i4, int i5) {
            super(i4, i5);
        }

        @Override // g3.a
        public void a(j3.b bVar) {
            bVar.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    /* loaded from: classes.dex */
    class f extends g3.a {
        f(int i4, int i5) {
            super(i4, i5);
        }

        @Override // g3.a
        public void a(j3.b bVar) {
            bVar.execSQL("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* loaded from: classes.dex */
    class g extends g3.a {
        g(int i4, int i5) {
            super(i4, i5);
        }

        @Override // g3.a
        public void a(j3.b bVar) {
            bVar.execSQL("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* loaded from: classes.dex */
    public static class h extends g3.a {

        /* renamed from: c, reason: collision with root package name */
        final Context f8559c;

        public h(Context context, int i4, int i5) {
            super(i4, i5);
            this.f8559c = context;
        }

        @Override // g3.a
        public void a(j3.b bVar) {
            if (this.f9303b >= 10) {
                bVar.p("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.f8559c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class i extends g3.a {

        /* renamed from: c, reason: collision with root package name */
        final Context f8560c;

        public i(Context context) {
            super(9, 10);
            this.f8560c = context;
        }

        @Override // g3.a
        public void a(j3.b bVar) {
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            a4.h.b(this.f8560c, bVar);
            a4.f.a(this.f8560c, bVar);
        }
    }
}
