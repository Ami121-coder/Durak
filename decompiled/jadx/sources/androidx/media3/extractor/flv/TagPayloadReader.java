package androidx.media3.extractor.flv;

import androidx.media3.common.ParserException;
import v1.s0;
import y0.b0;

/* loaded from: classes.dex */
abstract class TagPayloadReader {
    protected final s0 a;

    /* loaded from: classes.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TagPayloadReader(s0 s0Var) {
        this.a = s0Var;
    }

    public final boolean a(b0 b0Var, long j2) {
        return b(b0Var) && c(b0Var, j2);
    }

    protected abstract boolean b(b0 b0Var);

    protected abstract boolean c(b0 b0Var, long j2);
}
