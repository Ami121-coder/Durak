package z2;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.net.HttpStatus;
import v1.s0;
import v1.t;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
final class b$a implements b$b {

    /* renamed from: m, reason: collision with root package name */
    private static final int[] f14972m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* renamed from: n, reason: collision with root package name */
    private static final int[] f14973n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, Input.Keys.CONTROL_RIGHT, Input.Keys.NUM_LOCK, Input.Keys.NUMPAD_ADD, 173, Input.Keys.F20, 209, 230, 253, 279, HttpStatus.SC_TEMPORARY_REDIRECT, 337, 371, HttpStatus.SC_REQUEST_TIMEOUT, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, GL20.GL_INVALID_OPERATION, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, GL20.GL_DITHER, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final t a;

    /* renamed from: b, reason: collision with root package name */
    private final s0 f14974b;

    /* renamed from: c, reason: collision with root package name */
    private final c f14975c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14976d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f14977e;

    /* renamed from: f, reason: collision with root package name */
    private final b0 f14978f;

    /* renamed from: g, reason: collision with root package name */
    private final int f14979g;

    /* renamed from: h, reason: collision with root package name */
    private final a f14980h;

    /* renamed from: i, reason: collision with root package name */
    private int f14981i;

    /* renamed from: j, reason: collision with root package name */
    private long f14982j;

    /* renamed from: k, reason: collision with root package name */
    private int f14983k;

    /* renamed from: l, reason: collision with root package name */
    private long f14984l;

    public b$a(t tVar, s0 s0Var, c cVar) {
        this.a = tVar;
        this.f14974b = s0Var;
        this.f14975c = cVar;
        int max = Math.max(1, cVar.f14993c / 10);
        this.f14979g = max;
        b0 b0Var = new b0(cVar.f14997g);
        b0Var.z();
        int z4 = b0Var.z();
        this.f14976d = z4;
        int i4 = cVar.f14992b;
        int i5 = (((cVar.f14995e - (i4 * 4)) * 8) / (cVar.f14996f * i4)) + 1;
        if (z4 == i5) {
            int j2 = n0.j(max, z4);
            this.f14977e = new byte[cVar.f14995e * j2];
            this.f14978f = new b0(j2 * h(z4, i4));
            int i6 = ((cVar.f14993c * cVar.f14995e) * 8) / z4;
            this.f14980h = new a.b().o0("audio/raw").M(i6).j0(i6).f0(h(max, i4)).N(cVar.f14992b).p0(cVar.f14993c).i0(2).K();
            return;
        }
        throw ParserException.a("Expected frames per block: " + i5 + "; got: " + z4, null);
    }

    private void d(byte[] bArr, int i4, b0 b0Var) {
        for (int i5 = 0; i5 < i4; i5++) {
            for (int i6 = 0; i6 < this.f14975c.f14992b; i6++) {
                e(bArr, i5, i6, b0Var.e());
            }
        }
        int g4 = g(this.f14976d * i4);
        b0Var.U(0);
        b0Var.T(g4);
    }

    private void e(byte[] bArr, int i4, int i5, byte[] bArr2) {
        c cVar = this.f14975c;
        int i6 = cVar.f14995e;
        int i7 = cVar.f14992b;
        int i8 = (i4 * i6) + (i5 * 4);
        int i9 = (i7 * 4) + i8;
        int i10 = (i6 / i7) - 4;
        int i11 = (short) (((bArr[i8 + 1] & 255) << 8) | (bArr[i8] & 255));
        int min = Math.min(bArr[i8 + 2] & 255, 88);
        int i12 = f14973n[min];
        int i13 = ((i4 * this.f14976d * i7) + i5) * 2;
        bArr2[i13] = (byte) (i11 & 255);
        bArr2[i13 + 1] = (byte) (i11 >> 8);
        for (int i14 = 0; i14 < i10 * 2; i14++) {
            byte b2 = bArr[((i14 / 8) * i7 * 4) + i9 + ((i14 / 2) % 4)];
            int i15 = i14 % 2 == 0 ? b2 & 15 : (b2 & 255) >> 4;
            int i16 = ((((i15 & 7) * 2) + 1) * i12) >> 3;
            if ((i15 & 8) != 0) {
                i16 = -i16;
            }
            i11 = n0.o(i11 + i16, -32768, 32767);
            i13 += i7 * 2;
            bArr2[i13] = (byte) (i11 & 255);
            bArr2[i13 + 1] = (byte) (i11 >> 8);
            int i17 = min + f14972m[i15];
            int[] iArr = f14973n;
            min = n0.o(i17, 0, iArr.length - 1);
            i12 = iArr[min];
        }
    }

    private int f(int i4) {
        return i4 / (this.f14975c.f14992b * 2);
    }

    private int g(int i4) {
        return h(i4, this.f14975c.f14992b);
    }

    private static int h(int i4, int i5) {
        return i4 * 2 * i5;
    }

    private void i(int i4) {
        long S0 = this.f14982j + n0.S0(this.f14984l, 1000000L, this.f14975c.f14993c);
        int g4 = g(i4);
        this.f14974b.a(S0, 1, g4, this.f14983k - g4, null);
        this.f14984l += i4;
        this.f14983k -= g4;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0035 -> B:3:0x001b). Please report as a decompilation issue!!! */
    @Override // z2.b$b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(v1.s r7, long r8) {
        /*
            r6 = this;
            int r0 = r6.f14979g
            int r1 = r6.f14983k
            int r1 = r6.f(r1)
            int r0 = r0 - r1
            int r1 = r6.f14976d
            int r0 = y0.n0.j(r0, r1)
            z2.c r1 = r6.f14975c
            int r1 = r1.f14995e
            int r0 = r0 * r1
            r1 = 0
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            r2 = 1
            if (r1 != 0) goto L1d
        L1b:
            r1 = r2
            goto L1e
        L1d:
            r1 = 0
        L1e:
            if (r1 != 0) goto L3e
            int r3 = r6.f14981i
            if (r3 >= r0) goto L3e
            int r3 = r0 - r3
            long r3 = (long) r3
            long r3 = java.lang.Math.min(r3, r8)
            int r3 = (int) r3
            byte[] r4 = r6.f14977e
            int r5 = r6.f14981i
            int r3 = r7.read(r4, r5, r3)
            r4 = -1
            if (r3 != r4) goto L38
            goto L1b
        L38:
            int r4 = r6.f14981i
            int r4 = r4 + r3
            r6.f14981i = r4
            goto L1e
        L3e:
            int r7 = r6.f14981i
            z2.c r8 = r6.f14975c
            int r8 = r8.f14995e
            int r7 = r7 / r8
            if (r7 <= 0) goto L75
            byte[] r8 = r6.f14977e
            y0.b0 r9 = r6.f14978f
            r6.d(r8, r7, r9)
            int r8 = r6.f14981i
            z2.c r9 = r6.f14975c
            int r9 = r9.f14995e
            int r7 = r7 * r9
            int r8 = r8 - r7
            r6.f14981i = r8
            y0.b0 r7 = r6.f14978f
            int r7 = r7.g()
            v1.s0 r8 = r6.f14974b
            y0.b0 r9 = r6.f14978f
            r8.e(r9, r7)
            int r8 = r6.f14983k
            int r8 = r8 + r7
            r6.f14983k = r8
            int r7 = r6.f(r8)
            int r8 = r6.f14979g
            if (r7 < r8) goto L75
            r6.i(r8)
        L75:
            if (r1 == 0) goto L82
            int r7 = r6.f14983k
            int r7 = r6.f(r7)
            if (r7 <= 0) goto L82
            r6.i(r7)
        L82:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.b$a.a(v1.s, long):boolean");
    }

    @Override // z2.b$b
    public void b(int i4, long j2) {
        this.a.e(new e(this.f14975c, this.f14976d, i4, j2));
        this.f14974b.b(this.f14980h);
    }

    @Override // z2.b$b
    public void c(long j2) {
        this.f14981i = 0;
        this.f14982j = j2;
        this.f14983k = 0;
        this.f14984l = 0L;
    }
}
