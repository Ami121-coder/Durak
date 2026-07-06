package a4;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import z3.d;

/* loaded from: classes.dex */
public class f {
    private final WorkDatabase a;

    public f(WorkDatabase workDatabase) {
        this.a = workDatabase;
    }

    public static void a(Context context, j3.b bVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i4 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i5 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            bVar.beginTransaction();
            try {
                bVar.p("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i4)});
                bVar.p("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i5)});
                sharedPreferences.edit().clear().apply();
                bVar.setTransactionSuccessful();
            } finally {
                bVar.endTransaction();
            }
        }
    }

    private int c(String str) {
        this.a.c();
        try {
            Long b2 = this.a.x().b(str);
            int i4 = 0;
            int intValue = b2 != null ? b2.intValue() : 0;
            if (intValue != Integer.MAX_VALUE) {
                i4 = intValue + 1;
            }
            e(str, i4);
            this.a.r();
            this.a.g();
            return intValue;
        } catch (Throwable th) {
            this.a.g();
            throw th;
        }
    }

    private void e(String str, int i4) {
        this.a.x().a(new d(str, i4));
    }

    public int b() {
        int c2;
        synchronized (f.class) {
            c2 = c("next_alarm_manager_id");
        }
        return c2;
    }

    public int d(int i4, int i5) {
        synchronized (f.class) {
            int c2 = c("next_job_scheduler_id");
            if (c2 >= i4 && c2 <= i5) {
                i4 = c2;
            }
            e("next_job_scheduler_id", i4 + 1);
        }
        return i4;
    }
}
