package androidx.emoji2.text;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
abstract class m {

    /* loaded from: classes.dex */
    private static class a implements c {
        private final ByteBuffer a;

        a(ByteBuffer byteBuffer) {
            this.a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.m.c
        public void a(int i4) {
            ByteBuffer byteBuffer = this.a;
            byteBuffer.position(byteBuffer.position() + i4);
        }

        @Override // androidx.emoji2.text.m.c
        public int b() {
            return this.a.getInt();
        }

        @Override // androidx.emoji2.text.m.c
        public long c() {
            return m.c(this.a.getInt());
        }

        @Override // androidx.emoji2.text.m.c
        public long getPosition() {
            return this.a.position();
        }

        @Override // androidx.emoji2.text.m.c
        public int readUnsignedShort() {
            return m.d(this.a.getShort());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        private final long a;

        /* renamed from: b, reason: collision with root package name */
        private final long f5224b;

        b(long j2, long j4) {
            this.a = j2;
            this.f5224b = j4;
        }

        long a() {
            return this.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface c {
        void a(int i4);

        int b();

        long c();

        long getPosition();

        int readUnsignedShort();
    }

    private static b a(c cVar) {
        long j2;
        cVar.a(4);
        int readUnsignedShort = cVar.readUnsignedShort();
        if (readUnsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        cVar.a(6);
        int i4 = 0;
        while (true) {
            if (i4 >= readUnsignedShort) {
                j2 = -1;
                break;
            }
            int b2 = cVar.b();
            cVar.a(4);
            j2 = cVar.c();
            cVar.a(4);
            if (1835365473 == b2) {
                break;
            }
            i4++;
        }
        if (j2 != -1) {
            cVar.a((int) (j2 - cVar.getPosition()));
            cVar.a(12);
            long c2 = cVar.c();
            for (int i5 = 0; i5 < c2; i5++) {
                int b5 = cVar.b();
                long c4 = cVar.c();
                long c5 = cVar.c();
                if (1164798569 == b5 || 1701669481 == b5) {
                    return new b(c4 + j2, c5);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static n0.b b(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position((int) a(new a(duplicate)).a());
        return n0.b.h(duplicate);
    }

    static long c(int i4) {
        return i4 & 4294967295L;
    }

    static int d(short s4) {
        return s4 & 65535;
    }
}
