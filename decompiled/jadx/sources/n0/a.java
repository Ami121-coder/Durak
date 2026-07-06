package n0;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class a extends c {
    public a f(int i4, ByteBuffer byteBuffer) {
        g(i4, byteBuffer);
        return this;
    }

    public void g(int i4, ByteBuffer byteBuffer) {
        c(i4, byteBuffer);
    }

    public int h(int i4) {
        int b2 = b(16);
        if (b2 != 0) {
            return this.f12808b.getInt(d(b2) + (i4 * 4));
        }
        return 0;
    }

    public int i() {
        int b2 = b(16);
        if (b2 != 0) {
            return e(b2);
        }
        return 0;
    }

    public boolean j() {
        int b2 = b(6);
        return (b2 == 0 || this.f12808b.get(b2 + this.a) == 0) ? false : true;
    }

    public short k() {
        int b2 = b(14);
        if (b2 != 0) {
            return this.f12808b.getShort(b2 + this.a);
        }
        return (short) 0;
    }

    public int l() {
        int b2 = b(4);
        if (b2 != 0) {
            return this.f12808b.getInt(b2 + this.a);
        }
        return 0;
    }

    public short m() {
        int b2 = b(8);
        if (b2 != 0) {
            return this.f12808b.getShort(b2 + this.a);
        }
        return (short) 0;
    }

    public short n() {
        int b2 = b(12);
        if (b2 != 0) {
            return this.f12808b.getShort(b2 + this.a);
        }
        return (short) 0;
    }
}
