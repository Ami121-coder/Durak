package g2;

import androidx.media3.common.Metadata;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import e2.c;
import java.nio.ByteBuffer;
import java.util.Arrays;
import y0.b0;

/* loaded from: classes.dex */
public final class a extends c {
    @Override // e2.c
    protected Metadata b(e2.b bVar, ByteBuffer byteBuffer) {
        return new Metadata(c(new b0(byteBuffer.array(), byteBuffer.limit())));
    }

    public EventMessage c(b0 b0Var) {
        return new EventMessage((String) y0.a.e(b0Var.B()), (String) y0.a.e(b0Var.B()), b0Var.A(), b0Var.A(), Arrays.copyOfRange(b0Var.e(), b0Var.f(), b0Var.g()));
    }
}
