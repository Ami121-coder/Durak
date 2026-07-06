package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.Metadata;
import e2.b;
import e2.c;
import java.nio.ByteBuffer;
import y0.a0;
import y0.b0;
import y0.g0;

/* loaded from: classes.dex */
public final class a extends c {
    private final b0 a = new b0();

    /* renamed from: b, reason: collision with root package name */
    private final a0 f7597b = new a0();

    /* renamed from: c, reason: collision with root package name */
    private g0 f7598c;

    @Override // e2.c
    protected Metadata b(b bVar, ByteBuffer byteBuffer) {
        g0 g0Var = this.f7598c;
        if (g0Var == null || bVar.f9005k != g0Var.f()) {
            g0 g0Var2 = new g0(bVar.f6055g);
            this.f7598c = g0Var2;
            g0Var2.a(bVar.f6055g - bVar.f9005k);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.a.S(array, limit);
        this.f7597b.o(array, limit);
        this.f7597b.r(39);
        long h4 = (this.f7597b.h(1) << 32) | this.f7597b.h(32);
        this.f7597b.r(20);
        int h5 = this.f7597b.h(12);
        int h6 = this.f7597b.h(8);
        this.a.V(14);
        Metadata.Entry a = h6 != 0 ? h6 != 255 ? h6 != 4 ? h6 != 5 ? h6 != 6 ? null : TimeSignalCommand.a(this.a, h4, this.f7598c) : SpliceInsertCommand.a(this.a, h4, this.f7598c) : SpliceScheduleCommand.a(this.a) : PrivateCommand.a(this.a, h5, h4) : new SpliceNullCommand();
        return a == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(a);
    }
}
