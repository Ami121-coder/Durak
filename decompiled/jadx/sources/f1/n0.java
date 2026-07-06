package f1;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.decoder.DecoderInputBuffer;
import com.google.common.primitives.UnsignedBytes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import v1.k0;
import y0.a;

/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: d, reason: collision with root package name */
    private static final byte[] f9020d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, Byte.MIN_VALUE, -69, 0, 0, 0, 0, 0};

    /* renamed from: e, reason: collision with root package name */
    private static final byte[] f9021e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    private ByteBuffer a = AudioProcessor.a;

    /* renamed from: c, reason: collision with root package name */
    private int f9023c = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f9022b = 2;

    private ByteBuffer b(ByteBuffer byteBuffer, byte[] bArr) {
        int i4;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i5 = limit - position;
        int i6 = (i5 + 255) / 255;
        int i7 = i6 + 27 + i5;
        if (this.f9022b == 2) {
            int length = bArr != null ? bArr.length + 28 : f9020d.length;
            i7 += f9021e.length + length;
            i4 = length;
        } else {
            i4 = 0;
        }
        ByteBuffer c2 = c(i7);
        if (this.f9022b == 2) {
            if (bArr != null) {
                e(c2, bArr);
            } else {
                c2.put(f9020d);
            }
            c2.put(f9021e);
        }
        int j2 = this.f9023c + k0.j(byteBuffer);
        this.f9023c = j2;
        f(c2, j2, this.f9022b, i6, false);
        for (int i8 = 0; i8 < i6; i8++) {
            if (i5 >= 255) {
                c2.put((byte) -1);
                i5 -= 255;
            } else {
                c2.put((byte) i5);
                i5 = 0;
            }
        }
        while (position < limit) {
            c2.put(byteBuffer.get(position));
            position++;
        }
        byteBuffer.position(byteBuffer.limit());
        c2.flip();
        if (this.f9022b == 2) {
            byte[] array = c2.array();
            int arrayOffset = c2.arrayOffset() + i4;
            byte[] bArr2 = f9021e;
            c2.putInt(i4 + bArr2.length + 22, y0.n0.w(array, arrayOffset + bArr2.length, c2.limit() - c2.position(), 0));
        } else {
            c2.putInt(22, y0.n0.w(c2.array(), c2.arrayOffset(), c2.limit() - c2.position(), 0));
        }
        this.f9022b++;
        return c2;
    }

    private ByteBuffer c(int i4) {
        if (this.a.capacity() < i4) {
            this.a = ByteBuffer.allocate(i4).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.a.clear();
        }
        return this.a;
    }

    private void e(ByteBuffer byteBuffer, byte[] bArr) {
        f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(UnsignedBytes.checkedCast(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, y0.n0.w(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    private void f(ByteBuffer byteBuffer, long j2, int i4, int i5, boolean z4) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z4 ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j2);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i4);
        byteBuffer.putInt(0);
        byteBuffer.put(UnsignedBytes.checkedCast(i5));
    }

    public void a(DecoderInputBuffer decoderInputBuffer, List list) {
        a.e(decoderInputBuffer.f6053e);
        if (decoderInputBuffer.f6053e.limit() - decoderInputBuffer.f6053e.position() == 0) {
            return;
        }
        this.a = b(decoderInputBuffer.f6053e, (this.f9022b == 2 && (list.size() == 1 || list.size() == 3)) ? (byte[]) list.get(0) : null);
        decoderInputBuffer.g();
        decoderInputBuffer.p(this.a.remaining());
        decoderInputBuffer.f6053e.put(this.a);
        decoderInputBuffer.q();
    }

    public void d() {
        this.a = AudioProcessor.a;
        this.f9023c = 0;
        this.f9022b = 2;
    }
}
