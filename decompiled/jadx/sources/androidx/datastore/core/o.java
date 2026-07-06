package androidx.datastore.core;

import java.io.File;

/* loaded from: classes.dex */
public abstract class o {
    public static final m a(File file) {
        kotlin.jvm.internal.p.i(file, "file");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        kotlin.jvm.internal.p.h(absolutePath, "file.canonicalFile.absolutePath");
        return n.a(absolutePath);
    }
}
