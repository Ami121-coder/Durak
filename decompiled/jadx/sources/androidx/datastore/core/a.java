package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/* loaded from: classes.dex */
final class a {
    public static final a a = new a();

    private a() {
    }

    public final boolean a(File file, File file2) {
        kotlin.jvm.internal.p.i(file, "srcFile");
        kotlin.jvm.internal.p.i(file2, "dstFile");
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
