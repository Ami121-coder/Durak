package androidx.datastore.core;

/* loaded from: classes.dex */
public abstract class n {
    public static final m a(String str) {
        kotlin.jvm.internal.p.i(str, "filePath");
        return new SingleProcessCoordinator(str);
    }
}
