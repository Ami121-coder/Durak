package k2;

import androidx.media3.common.ParserException;
import java.util.ArrayDeque;
import v1.s;

/* loaded from: classes.dex */
final class a implements c {
    private final byte[] a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    private final ArrayDeque f12571b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    private final g f12572c = new g();

    /* renamed from: d, reason: collision with root package name */
    private k2.b f12573d;

    /* renamed from: e, reason: collision with root package name */
    private int f12574e;

    /* renamed from: f, reason: collision with root package name */
    private int f12575f;

    /* renamed from: g, reason: collision with root package name */
    private long f12576g;

    /* loaded from: classes.dex */
    private static final class b {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final long f12577b;

        private b(int i4, long j2) {
            this.a = i4;
            this.f12577b = j2;
        }
    }

    private long c(s sVar) {
        sVar.c();
        while (true) {
            sVar.j(this.a, 0, 4);
            int c2 = g.c(this.a[0]);
            if (c2 != -1 && c2 <= 4) {
                int a = (int) g.a(this.a, c2, false);
                if (this.f12573d.e(a)) {
                    sVar.h(c2);
                    return a;
                }
            }
            sVar.h(1);
        }
    }

    private double d(s sVar, int i4) {
        return i4 == 4 ? Float.intBitsToFloat((int) r0) : Double.longBitsToDouble(e(sVar, i4));
    }

    private long e(s sVar, int i4) {
        sVar.readFully(this.a, 0, i4);
        long j2 = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            j2 = (j2 << 8) | (this.a[i5] & 255);
        }
        return j2;
    }

    private static String f(s sVar, int i4) {
        if (i4 == 0) {
            return "";
        }
        byte[] bArr = new byte[i4];
        sVar.readFully(bArr, 0, i4);
        while (i4 > 0 && bArr[i4 - 1] == 0) {
            i4--;
        }
        return new String(bArr, 0, i4);
    }

    @Override // k2.c
    public boolean a(s sVar) {
        y0.a.i(this.f12573d);
        while (true) {
            b bVar = (b) this.f12571b.peek();
            if (bVar != null && sVar.getPosition() >= bVar.f12577b) {
                this.f12573d.a(((b) this.f12571b.pop()).a);
                return true;
            }
            if (this.f12574e == 0) {
                long d3 = this.f12572c.d(sVar, true, false, 4);
                if (d3 == -2) {
                    d3 = c(sVar);
                }
                if (d3 == -1) {
                    return false;
                }
                this.f12575f = (int) d3;
                this.f12574e = 1;
            }
            if (this.f12574e == 1) {
                this.f12576g = this.f12572c.d(sVar, false, true, 8);
                this.f12574e = 2;
            }
            int d4 = this.f12573d.d(this.f12575f);
            if (d4 != 0) {
                if (d4 == 1) {
                    long position = sVar.getPosition();
                    this.f12571b.push(new b(this.f12575f, this.f12576g + position));
                    this.f12573d.h(this.f12575f, position, this.f12576g);
                    this.f12574e = 0;
                    return true;
                }
                if (d4 == 2) {
                    long j2 = this.f12576g;
                    if (j2 <= 8) {
                        this.f12573d.c(this.f12575f, e(sVar, (int) j2));
                        this.f12574e = 0;
                        return true;
                    }
                    throw ParserException.a("Invalid integer size: " + this.f12576g, null);
                }
                if (d4 == 3) {
                    long j4 = this.f12576g;
                    if (j4 <= 2147483647L) {
                        this.f12573d.g(this.f12575f, f(sVar, (int) j4));
                        this.f12574e = 0;
                        return true;
                    }
                    throw ParserException.a("String element size: " + this.f12576g, null);
                }
                if (d4 == 4) {
                    this.f12573d.f(this.f12575f, (int) this.f12576g, sVar);
                    this.f12574e = 0;
                    return true;
                }
                if (d4 != 5) {
                    throw ParserException.a("Invalid element type " + d4, null);
                }
                long j5 = this.f12576g;
                if (j5 == 4 || j5 == 8) {
                    this.f12573d.b(this.f12575f, d(sVar, (int) j5));
                    this.f12574e = 0;
                    return true;
                }
                throw ParserException.a("Invalid float size: " + this.f12576g, null);
            }
            sVar.h((int) this.f12576g);
            this.f12574e = 0;
        }
    }

    @Override // k2.c
    public void b(k2.b bVar) {
        this.f12573d = bVar;
    }

    @Override // k2.c
    public void reset() {
        this.f12574e = 0;
        this.f12571b.clear();
        this.f12572c.e();
    }
}
