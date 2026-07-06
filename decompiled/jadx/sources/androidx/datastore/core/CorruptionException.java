package androidx.datastore.core;

import java.io.IOException;

/* loaded from: classes.dex */
public final class CorruptionException extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorruptionException(String str, Throwable th) {
        super(str, th);
        kotlin.jvm.internal.p.i(str, "message");
    }

    public /* synthetic */ CorruptionException(String str, Throwable th, int i4, kotlin.jvm.internal.i iVar) {
        this(str, (i4 & 2) != 0 ? null : th);
    }
}
