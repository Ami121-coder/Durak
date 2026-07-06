package androidx.datastore.core;

import android.os.Build;
import java.io.File;

/* loaded from: classes.dex */
public abstract class j {
    public static final boolean a(File file, File file2) {
        kotlin.jvm.internal.p.i(file, "<this>");
        kotlin.jvm.internal.p.i(file2, "toFile");
        return Build.VERSION.SDK_INT >= 26 ? a.a.a(file, file2) : file.renameTo(file2);
    }
}
