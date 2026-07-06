package v1;

import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class j implements s {

    /* renamed from: b, reason: collision with root package name */
    private final v0.i f14233b;

    /* renamed from: c, reason: collision with root package name */
    private final long f14234c;

    /* renamed from: d, reason: collision with root package name */
    private long f14235d;

    /* renamed from: f, reason: collision with root package name */
    private int f14237f;

    /* renamed from: g, reason: collision with root package name */
    private int f14238g;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f14236e = new byte[MeshBuilder.MAX_VERTICES];
    private final byte[] a = new byte[4096];

    static {
        v0.s.a("media3.extractor");
    }

    public j(v0.i iVar, long j2, long j4) {
        this.f14233b = iVar;
        this.f14235d = j2;
        this.f14234c = j4;
    }

    private void k(int i4) {
        if (i4 != -1) {
            this.f14235d += i4;
        }
    }

    private void l(int i4) {
        int i5 = this.f14237f + i4;
        byte[] bArr = this.f14236e;
        if (i5 > bArr.length) {
            this.f14236e = Arrays.copyOf(this.f14236e, y0.n0.o(bArr.length * 2, MeshBuilder.MAX_VERTICES + i5, i5 + 524288));
        }
    }

    private int m(byte[] bArr, int i4, int i5) {
        int i6 = this.f14238g;
        if (i6 == 0) {
            return 0;
        }
        int min = Math.min(i6, i5);
        System.arraycopy(this.f14236e, 0, bArr, i4, min);
        q(min);
        return min;
    }

    private int n(byte[] bArr, int i4, int i5, int i6, boolean z4) {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int read = this.f14233b.read(bArr, i4 + i6, i5 - i6);
        if (read != -1) {
            return i6 + read;
        }
        if (i6 == 0 && z4) {
            return -1;
        }
        throw new EOFException();
    }

    private int o(int i4) {
        int min = Math.min(this.f14238g, i4);
        q(min);
        return min;
    }

    private void q(int i4) {
        int i5 = this.f14238g - i4;
        this.f14238g = i5;
        this.f14237f = 0;
        byte[] bArr = this.f14236e;
        byte[] bArr2 = i5 < bArr.length - 524288 ? new byte[MeshBuilder.MAX_VERTICES + i5] : bArr;
        System.arraycopy(bArr, i4, bArr2, 0, i5);
        this.f14236e = bArr2;
    }

    @Override // v1.s
    public int a(int i4) {
        int o2 = o(i4);
        if (o2 == 0) {
            byte[] bArr = this.a;
            o2 = n(bArr, 0, Math.min(i4, bArr.length), 0, true);
        }
        k(o2);
        return o2;
    }

    @Override // v1.s
    public boolean b(byte[] bArr, int i4, int i5, boolean z4) {
        if (!i(i5, z4)) {
            return false;
        }
        System.arraycopy(this.f14236e, this.f14237f - i5, bArr, i4, i5);
        return true;
    }

    @Override // v1.s
    public void c() {
        this.f14237f = 0;
    }

    @Override // v1.s
    public boolean d(byte[] bArr, int i4, int i5, boolean z4) {
        int m4 = m(bArr, i4, i5);
        while (m4 < i5 && m4 != -1) {
            m4 = n(bArr, i4, i5, m4, z4);
        }
        k(m4);
        return m4 != -1;
    }

    @Override // v1.s
    public long e() {
        return this.f14235d + this.f14237f;
    }

    @Override // v1.s
    public void f(int i4) {
        i(i4, false);
    }

    @Override // v1.s
    public int g(byte[] bArr, int i4, int i5) {
        int min;
        l(i5);
        int i6 = this.f14238g;
        int i7 = this.f14237f;
        int i8 = i6 - i7;
        if (i8 == 0) {
            min = n(this.f14236e, i7, i5, 0, true);
            if (min == -1) {
                return -1;
            }
            this.f14238g += min;
        } else {
            min = Math.min(i5, i8);
        }
        System.arraycopy(this.f14236e, this.f14237f, bArr, i4, min);
        this.f14237f += min;
        return min;
    }

    @Override // v1.s
    public long getLength() {
        return this.f14234c;
    }

    @Override // v1.s
    public long getPosition() {
        return this.f14235d;
    }

    @Override // v1.s
    public void h(int i4) {
        p(i4, false);
    }

    @Override // v1.s
    public boolean i(int i4, boolean z4) {
        l(i4);
        int i5 = this.f14238g - this.f14237f;
        while (i5 < i4) {
            i5 = n(this.f14236e, this.f14237f, i4, i5, z4);
            if (i5 == -1) {
                return false;
            }
            this.f14238g = this.f14237f + i5;
        }
        this.f14237f += i4;
        return true;
    }

    @Override // v1.s
    public void j(byte[] bArr, int i4, int i5) {
        b(bArr, i4, i5, false);
    }

    public boolean p(int i4, boolean z4) {
        int o2 = o(i4);
        while (o2 < i4 && o2 != -1) {
            o2 = n(this.a, -o2, Math.min(i4, this.a.length + o2), o2, z4);
        }
        k(o2);
        return o2 != -1;
    }

    @Override // v1.s, v0.i
    public int read(byte[] bArr, int i4, int i5) {
        int m4 = m(bArr, i4, i5);
        if (m4 == 0) {
            m4 = n(bArr, i4, i5, 0, true);
        }
        k(m4);
        return m4;
    }

    @Override // v1.s
    public void readFully(byte[] bArr, int i4, int i5) {
        d(bArr, i4, i5, false);
    }
}
