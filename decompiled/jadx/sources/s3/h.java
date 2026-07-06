package s3;

import android.content.Context;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class h {
    private static final String a = androidx.work.k.f("WrkDbPathHelper");

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f13590b = {"-journal", "-shm", "-wal"};

    public static File a(Context context) {
        return c(context, "androidx.work.workdb");
    }

    public static File b(Context context) {
        return context.getDatabasePath("androidx.work.workdb");
    }

    private static File c(Context context, String str) {
        return new File(context.getNoBackupFilesDir(), str);
    }

    public static String d() {
        return "androidx.work.workdb";
    }

    public static void e(Context context) {
        if (b(context).exists()) {
            androidx.work.k.c().a(a, "Migrating WorkDatabase to the no-backup directory", new Throwable[0]);
            Map f4 = f(context);
            for (File file : f4.keySet()) {
                File file2 = (File) f4.get(file);
                if (file.exists() && file2 != null) {
                    if (file2.exists()) {
                        androidx.work.k.c().h(a, String.format("Over-writing contents of %s", file2), new Throwable[0]);
                    }
                    androidx.work.k.c().a(a, file.renameTo(file2) ? String.format("Migrated %s to %s", file, file2) : String.format("Renaming %s to %s failed", file, file2), new Throwable[0]);
                }
            }
        }
    }

    public static Map f(Context context) {
        HashMap hashMap = new HashMap();
        File b2 = b(context);
        File a3 = a(context);
        hashMap.put(b2, a3);
        for (String str : f13590b) {
            hashMap.put(new File(b2.getPath() + str), new File(a3.getPath() + str));
        }
        return hashMap;
    }
}
