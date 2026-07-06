package m2;

import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4LocationData;
import androidx.media3.container.Mp4TimestampData;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import m2.a;
import v0.h;
import v1.a;
import v1.e0;
import v1.f0;
import v1.k0;
import v1.v0;
import y0.a0;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
abstract class b {
    private static final byte[] a = n0.o0("OpusHead");

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public int f12694b;

        /* renamed from: c, reason: collision with root package name */
        public int f12695c;

        /* renamed from: d, reason: collision with root package name */
        public long f12696d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f12697e;

        /* renamed from: f, reason: collision with root package name */
        private final b0 f12698f;

        /* renamed from: g, reason: collision with root package name */
        private final b0 f12699g;

        /* renamed from: h, reason: collision with root package name */
        private int f12700h;

        /* renamed from: i, reason: collision with root package name */
        private int f12701i;

        public a(b0 b0Var, b0 b0Var2, boolean z4) {
            this.f12699g = b0Var;
            this.f12698f = b0Var2;
            this.f12697e = z4;
            b0Var2.U(12);
            this.a = b0Var2.L();
            b0Var.U(12);
            this.f12701i = b0Var.L();
            v1.u.a(b0Var.q() == 1, "first_chunk must be 1");
            this.f12694b = -1;
        }

        public boolean a() {
            int i4 = this.f12694b + 1;
            this.f12694b = i4;
            if (i4 == this.a) {
                return false;
            }
            this.f12696d = this.f12697e ? this.f12698f.M() : this.f12698f.J();
            if (this.f12694b == this.f12700h) {
                this.f12695c = this.f12699g.L();
                this.f12699g.V(4);
                int i5 = this.f12701i - 1;
                this.f12701i = i5;
                this.f12700h = i5 > 0 ? this.f12699g.L() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m2.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0116b {
        private final String a;

        /* renamed from: b, reason: collision with root package name */
        private final byte[] f12702b;

        /* renamed from: c, reason: collision with root package name */
        private final long f12703c;

        /* renamed from: d, reason: collision with root package name */
        private final long f12704d;

        public C0116b(String str, byte[] bArr, long j2, long j4) {
            this.a = str;
            this.f12702b = bArr;
            this.f12703c = j2;
            this.f12704d = j4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface c {
        int a();

        int b();

        int c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d {
        public final t[] a;

        /* renamed from: b, reason: collision with root package name */
        public androidx.media3.common.a f12705b;

        /* renamed from: c, reason: collision with root package name */
        public int f12706c;

        /* renamed from: d, reason: collision with root package name */
        public int f12707d = 0;

        public d(int i4) {
            this.a = new t[i4];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class e implements c {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final int f12708b;

        /* renamed from: c, reason: collision with root package name */
        private final b0 f12709c;

        public e(a.b bVar, androidx.media3.common.a aVar) {
            b0 b0Var = bVar.f12693b;
            this.f12709c = b0Var;
            b0Var.U(12);
            int L = b0Var.L();
            if ("audio/raw".equals(aVar.f5726n)) {
                int e02 = n0.e0(aVar.D, aVar.B);
                if (L == 0 || L % e02 != 0) {
                    y0.n.h("AtomParsers", "Audio sample size mismatch. stsd sample size: " + e02 + ", stsz sample size: " + L);
                    L = e02;
                }
            }
            this.a = L == 0 ? -1 : L;
            this.f12708b = b0Var.L();
        }

        @Override // m2.b.c
        public int a() {
            int i4 = this.a;
            return i4 == -1 ? this.f12709c.L() : i4;
        }

        @Override // m2.b.c
        public int b() {
            return this.a;
        }

        @Override // m2.b.c
        public int c() {
            return this.f12708b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class f implements c {
        private final b0 a;

        /* renamed from: b, reason: collision with root package name */
        private final int f12710b;

        /* renamed from: c, reason: collision with root package name */
        private final int f12711c;

        /* renamed from: d, reason: collision with root package name */
        private int f12712d;

        /* renamed from: e, reason: collision with root package name */
        private int f12713e;

        public f(a.b bVar) {
            b0 b0Var = bVar.f12693b;
            this.a = b0Var;
            b0Var.U(12);
            this.f12711c = b0Var.L() & 255;
            this.f12710b = b0Var.L();
        }

        @Override // m2.b.c
        public int a() {
            int i4 = this.f12711c;
            if (i4 == 8) {
                return this.a.H();
            }
            if (i4 == 16) {
                return this.a.N();
            }
            int i5 = this.f12712d;
            this.f12712d = i5 + 1;
            if (i5 % 2 != 0) {
                return this.f12713e & 15;
            }
            int H = this.a.H();
            this.f12713e = H;
            return (H & 240) >> 4;
        }

        @Override // m2.b.c
        public int b() {
            return -1;
        }

        @Override // m2.b.c
        public int c() {
            return this.f12710b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class g {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final long f12714b;

        /* renamed from: c, reason: collision with root package name */
        private final int f12715c;

        public g(int i4, long j2, int i5) {
            this.a = i4;
            this.f12714b = j2;
            this.f12715c = i5;
        }
    }

    private static s A(a.C0115a c0115a, a.b bVar, long j2, DrmInitData drmInitData, boolean z4, boolean z5) {
        a.b bVar2;
        long j4;
        long[] jArr;
        long[] jArr2;
        a.C0115a f4;
        Pair j5;
        a.C0115a c0115a2 = (a.C0115a) y0.a.e(c0115a.f(1835297121));
        int e4 = e(m(((a.b) y0.a.e(c0115a2.g(1751411826))).f12693b));
        if (e4 == -1) {
            return null;
        }
        g z6 = z(((a.b) y0.a.e(c0115a.g(1953196132))).f12693b);
        if (j2 == -9223372036854775807L) {
            bVar2 = bVar;
            j4 = z6.f12714b;
        } else {
            bVar2 = bVar;
            j4 = j2;
        }
        long j6 = r(bVar2.f12693b).f5911d;
        long S0 = j4 != -9223372036854775807L ? n0.S0(j4, 1000000L, j6) : -9223372036854775807L;
        a.C0115a c0115a3 = (a.C0115a) y0.a.e(((a.C0115a) y0.a.e(c0115a2.f(1835626086))).f(1937007212));
        Pair o2 = o(((a.b) y0.a.e(c0115a2.g(1835296868))).f12693b);
        a.b g4 = c0115a3.g(1937011556);
        if (g4 == null) {
            throw ParserException.a("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        d x4 = x(g4.f12693b, z6.a, z6.f12715c, (String) o2.second, drmInitData, z5);
        if (z4 || (f4 = c0115a.f(1701082227)) == null || (j5 = j(f4)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) j5.first;
            jArr2 = (long[]) j5.second;
            jArr = jArr3;
        }
        if (x4.f12705b == null) {
            return null;
        }
        return new s(z6.a, e4, ((Long) o2.first).longValue(), j6, S0, x4.f12705b, x4.f12707d, x4.a, x4.f12706c, jArr, jArr2);
    }

    public static List B(a.C0115a c0115a, e0 e0Var, long j2, DrmInitData drmInitData, boolean z4, boolean z5, Function function) {
        s sVar;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < c0115a.f12692d.size(); i4++) {
            a.C0115a c0115a2 = (a.C0115a) c0115a.f12692d.get(i4);
            if (c0115a2.a == 1953653099 && (sVar = (s) function.apply(A(c0115a2, (a.b) y0.a.e(c0115a.g(1836476516)), j2, drmInitData, z4, z5))) != null) {
                arrayList.add(w(sVar, (a.C0115a) y0.a.e(((a.C0115a) y0.a.e(((a.C0115a) y0.a.e(c0115a2.f(1835297121))).f(1835626086))).f(1937007212)), e0Var));
            }
        }
        return arrayList;
    }

    public static Metadata C(a.b bVar) {
        b0 b0Var = bVar.f12693b;
        b0Var.U(8);
        Metadata metadata = new Metadata(new Metadata.Entry[0]);
        while (b0Var.a() >= 8) {
            int f4 = b0Var.f();
            int q4 = b0Var.q();
            int q5 = b0Var.q();
            if (q5 == 1835365473) {
                b0Var.U(f4);
                metadata = metadata.b(D(b0Var, f4 + q4));
            } else if (q5 == 1936553057) {
                b0Var.U(f4);
                metadata = metadata.b(q.b(b0Var, f4 + q4));
            } else if (q5 == -1451722374) {
                metadata = metadata.b(F(b0Var));
            }
            b0Var.U(f4 + q4);
        }
        return metadata;
    }

    private static Metadata D(b0 b0Var, int i4) {
        b0Var.V(8);
        f(b0Var);
        while (b0Var.f() < i4) {
            int f4 = b0Var.f();
            int q4 = b0Var.q();
            if (b0Var.q() == 1768715124) {
                b0Var.U(f4);
                return n(b0Var, f4 + q4);
            }
            b0Var.U(f4 + q4);
        }
        return null;
    }

    private static void E(b0 b0Var, int i4, int i5, int i6, int i7, int i8, DrmInitData drmInitData, d dVar, int i9) {
        DrmInitData drmInitData2;
        int i10;
        String str;
        float f4;
        int i11;
        int i12;
        int i13;
        int i14 = i5;
        int i15 = i6;
        DrmInitData drmInitData3 = drmInitData;
        d dVar2 = dVar;
        b0Var.U(i14 + 16);
        b0Var.V(16);
        int N = b0Var.N();
        int N2 = b0Var.N();
        b0Var.V(50);
        int f5 = b0Var.f();
        int i16 = i4;
        if (i16 == 1701733238) {
            Pair u2 = u(b0Var, i14, i15);
            if (u2 != null) {
                i16 = ((Integer) u2.first).intValue();
                drmInitData3 = drmInitData3 == null ? null : drmInitData3.c(((t) u2.second).f12764b);
                dVar2.a[i9] = (t) u2.second;
            }
            b0Var.U(f5);
        }
        String str2 = "video/3gpp";
        String str3 = i16 == 1831958048 ? "video/mpeg" : i16 == 1211250227 ? "video/3gpp" : null;
        float f6 = 1.0f;
        int i17 = 8;
        int i18 = 8;
        ImmutableList immutableList = null;
        String str4 = null;
        byte[] bArr = null;
        int i19 = -1;
        int i20 = -1;
        int i21 = -1;
        int i22 = -1;
        int i23 = -1;
        ByteBuffer byteBuffer = null;
        C0116b c0116b = null;
        boolean z4 = false;
        while (f5 - i14 < i15) {
            b0Var.U(f5);
            int f7 = b0Var.f();
            int q4 = b0Var.q();
            if (q4 == 0 && b0Var.f() - i14 == i15) {
                break;
            }
            v1.u.a(q4 > 0, "childAtomSize must be positive");
            int q5 = b0Var.q();
            if (q5 == 1635148611) {
                v1.u.a(str3 == null, null);
                b0Var.U(f7 + 8);
                v1.d b2 = v1.d.b(b0Var);
                ImmutableList immutableList2 = b2.a;
                dVar2.f12706c = b2.f14164b;
                if (!z4) {
                    f6 = b2.f14173k;
                }
                String str5 = b2.f14174l;
                int i24 = b2.f14172j;
                int i25 = b2.f14169g;
                int i26 = b2.f14170h;
                int i27 = b2.f14171i;
                int i28 = b2.f14167e;
                drmInitData2 = drmInitData3;
                i10 = i16;
                str = str2;
                i20 = i24;
                i21 = i25;
                i22 = i26;
                i23 = i27;
                i18 = b2.f14168f;
                i17 = i28;
                immutableList = immutableList2;
                str3 = "video/avc";
                str4 = str5;
            } else if (q5 == 1752589123) {
                v1.u.a(str3 == null, null);
                b0Var.U(f7 + 8);
                f0 a3 = f0.a(b0Var);
                ImmutableList immutableList3 = a3.a;
                dVar2.f12706c = a3.f14196b;
                if (!z4) {
                    f6 = a3.f14204j;
                }
                int i29 = a3.f14205k;
                String str6 = a3.f14206l;
                drmInitData2 = drmInitData3;
                i20 = i29;
                i10 = i16;
                str = str2;
                i21 = a3.f14201g;
                i22 = a3.f14202h;
                i23 = a3.f14203i;
                str3 = "video/hevc";
                i17 = a3.f14199e;
                str4 = str6;
                immutableList = immutableList3;
                i18 = a3.f14200f;
            } else {
                if (q5 == 1685480259 || q5 == 1685485123) {
                    drmInitData2 = drmInitData3;
                    i10 = i16;
                    str = str2;
                    f4 = f6;
                    i11 = i17;
                    i12 = i21;
                    i13 = i23;
                    v1.o a5 = v1.o.a(b0Var);
                    if (a5 != null) {
                        str4 = a5.f14246c;
                        str3 = "video/dolby-vision";
                    }
                } else if (q5 == 1987076931) {
                    v1.u.a(str3 == null, null);
                    String str7 = i16 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                    b0Var.U(f7 + 12);
                    b0Var.V(2);
                    int H = b0Var.H();
                    int i30 = H >> 4;
                    boolean z5 = (H & 1) != 0;
                    int H2 = b0Var.H();
                    int H3 = b0Var.H();
                    i21 = h.j(H2);
                    i22 = z5 ? 1 : 2;
                    i23 = h.k(H3);
                    drmInitData2 = drmInitData3;
                    i17 = i30;
                    i18 = i17;
                    i10 = i16;
                    str = str2;
                    str3 = str7;
                } else if (q5 == 1635135811) {
                    int i31 = q4 - 8;
                    byte[] bArr2 = new byte[i31];
                    b0Var.l(bArr2, 0, i31);
                    immutableList = ImmutableList.of(bArr2);
                    b0Var.U(f7 + 8);
                    h h4 = h(b0Var);
                    int i32 = h4.f13940e;
                    int i33 = h4.f13941f;
                    int i34 = h4.a;
                    int i35 = h4.f13937b;
                    i23 = h4.f13938c;
                    drmInitData2 = drmInitData3;
                    i10 = i16;
                    str = str2;
                    i21 = i34;
                    i22 = i35;
                    str3 = "video/av01";
                    i17 = i32;
                    i18 = i33;
                } else if (q5 == 1668050025) {
                    if (byteBuffer == null) {
                        byteBuffer = a();
                    }
                    ByteBuffer byteBuffer2 = byteBuffer;
                    byteBuffer2.position(21);
                    byteBuffer2.putShort(b0Var.D());
                    byteBuffer2.putShort(b0Var.D());
                    byteBuffer = byteBuffer2;
                    drmInitData2 = drmInitData3;
                    i10 = i16;
                    str = str2;
                } else if (q5 == 1835295606) {
                    if (byteBuffer == null) {
                        byteBuffer = a();
                    }
                    ByteBuffer byteBuffer3 = byteBuffer;
                    short D = b0Var.D();
                    short D2 = b0Var.D();
                    short D3 = b0Var.D();
                    i10 = i16;
                    short D4 = b0Var.D();
                    str = str2;
                    short D5 = b0Var.D();
                    short D6 = b0Var.D();
                    int i36 = i17;
                    short D7 = b0Var.D();
                    drmInitData2 = drmInitData3;
                    short D8 = b0Var.D();
                    long J = b0Var.J();
                    long J2 = b0Var.J();
                    byteBuffer3.position(1);
                    byteBuffer3.putShort(D5);
                    byteBuffer3.putShort(D6);
                    byteBuffer3.putShort(D);
                    byteBuffer3.putShort(D2);
                    byteBuffer3.putShort(D3);
                    byteBuffer3.putShort(D4);
                    byteBuffer3.putShort(D7);
                    byteBuffer3.putShort(D8);
                    byteBuffer3.putShort((short) (J / 10000));
                    byteBuffer3.putShort((short) (J2 / 10000));
                    byteBuffer = byteBuffer3;
                    i17 = i36;
                    f6 = f6;
                } else {
                    drmInitData2 = drmInitData3;
                    i10 = i16;
                    str = str2;
                    f4 = f6;
                    i11 = i17;
                    if (q5 == 1681012275) {
                        v1.u.a(str3 == null, null);
                        str3 = str;
                    } else if (q5 == 1702061171) {
                        v1.u.a(str3 == null, null);
                        c0116b = k(b0Var, f7);
                        String str8 = c0116b.a;
                        byte[] bArr3 = c0116b.f12702b;
                        if (bArr3 != null) {
                            immutableList = ImmutableList.of(bArr3);
                        }
                        str3 = str8;
                    } else if (q5 == 1885434736) {
                        f6 = s(b0Var, f7);
                        i17 = i11;
                        z4 = true;
                    } else if (q5 == 1937126244) {
                        bArr = t(b0Var, f7, q4);
                    } else if (q5 == 1936995172) {
                        int H4 = b0Var.H();
                        b0Var.V(3);
                        if (H4 == 0) {
                            int H5 = b0Var.H();
                            if (H5 == 0) {
                                i19 = 0;
                            } else if (H5 == 1) {
                                i19 = 1;
                            } else if (H5 == 2) {
                                i19 = 2;
                            } else if (H5 == 3) {
                                i19 = 3;
                            }
                        }
                    } else if (q5 == 1668246642) {
                        i12 = i21;
                        i13 = i23;
                        if (i12 == -1 && i13 == -1) {
                            int q6 = b0Var.q();
                            if (q6 == 1852009592 || q6 == 1852009571) {
                                int N3 = b0Var.N();
                                int N4 = b0Var.N();
                                b0Var.V(2);
                                boolean z6 = q4 == 19 && (b0Var.H() & 128) != 0;
                                i21 = h.j(N3);
                                i22 = z6 ? 1 : 2;
                                i23 = h.k(N4);
                                i17 = i11;
                                f6 = f4;
                            } else {
                                y0.n.h("AtomParsers", "Unsupported color type: " + m2.a.a(q6));
                            }
                        }
                    } else {
                        i12 = i21;
                        i13 = i23;
                    }
                    i17 = i11;
                    f6 = f4;
                }
                i21 = i12;
                i23 = i13;
                i17 = i11;
                f6 = f4;
            }
            f5 += q4;
            i14 = i5;
            i15 = i6;
            dVar2 = dVar;
            i16 = i10;
            str2 = str;
            drmInitData3 = drmInitData2;
        }
        DrmInitData drmInitData4 = drmInitData3;
        float f8 = f6;
        int i37 = i17;
        int i38 = i21;
        int i39 = i23;
        if (str3 == null) {
            return;
        }
        a.b P = new a.b().Z(i7).o0(str3).O(str4).v0(N).Y(N2).k0(f8).n0(i8).l0(bArr).r0(i19).b0(immutableList).g0(i20).U(drmInitData4).P(new h.b().d(i38).c(i22).e(i39).f(byteBuffer != null ? byteBuffer.array() : null).g(i37).b(i18).a());
        if (c0116b != null) {
            P.M(Ints.saturatedCast(c0116b.f12703c)).j0(Ints.saturatedCast(c0116b.f12704d));
        }
        dVar.f12705b = P.K();
    }

    private static Metadata F(b0 b0Var) {
        short D = b0Var.D();
        b0Var.V(2);
        String E = b0Var.E(D);
        int max = Math.max(E.lastIndexOf(43), E.lastIndexOf(45));
        try {
            return new Metadata(new Mp4LocationData(Float.parseFloat(E.substring(0, max)), Float.parseFloat(E.substring(max, E.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j2, long j4, long j5) {
        int length = jArr.length - 1;
        return jArr[0] <= j4 && j4 < jArr[n0.o(4, 0, length)] && jArr[n0.o(jArr.length - 4, 0, length)] < j5 && j5 <= j2;
    }

    private static boolean c(int i4) {
        return i4 != 1;
    }

    private static int d(b0 b0Var, int i4, int i5, int i6) {
        int f4 = b0Var.f();
        v1.u.a(f4 >= i5, null);
        while (f4 - i5 < i6) {
            b0Var.U(f4);
            int q4 = b0Var.q();
            v1.u.a(q4 > 0, "childAtomSize must be positive");
            if (b0Var.q() == i4) {
                return f4;
            }
            f4 += q4;
        }
        return -1;
    }

    private static int e(int i4) {
        if (i4 == 1936684398) {
            return 1;
        }
        if (i4 == 1986618469) {
            return 2;
        }
        if (i4 == 1952807028 || i4 == 1935832172 || i4 == 1937072756 || i4 == 1668047728) {
            return 3;
        }
        return i4 == 1835365473 ? 5 : -1;
    }

    public static void f(b0 b0Var) {
        int f4 = b0Var.f();
        b0Var.V(4);
        if (b0Var.q() != 1751411826) {
            f4 += 4;
        }
        b0Var.U(f4);
    }

    private static void g(b0 b0Var, int i4, int i5, int i6, int i7, String str, boolean z4, DrmInitData drmInitData, d dVar, int i8) {
        int i9;
        int N;
        int I;
        int q4;
        int i10;
        String str2;
        String str3;
        char c2;
        char c4;
        int i11;
        int i12 = i5;
        int i13 = i6;
        DrmInitData drmInitData2 = drmInitData;
        b0Var.U(i12 + 16);
        if (z4) {
            i9 = b0Var.N();
            b0Var.V(6);
        } else {
            b0Var.V(8);
            i9 = 0;
        }
        if (i9 == 0 || i9 == 1) {
            N = b0Var.N();
            b0Var.V(6);
            I = b0Var.I();
            b0Var.U(b0Var.f() - 4);
            q4 = b0Var.q();
            if (i9 == 1) {
                b0Var.V(16);
            }
            i10 = -1;
        } else {
            if (i9 != 2) {
                return;
            }
            b0Var.V(16);
            I = (int) Math.round(b0Var.o());
            N = b0Var.L();
            b0Var.V(4);
            int L = b0Var.L();
            int L2 = b0Var.L();
            boolean z5 = (L2 & 1) != 0;
            boolean z6 = (L2 & 2) != 0;
            if (z5) {
                if (L == 32) {
                    i10 = 4;
                    b0Var.V(8);
                    q4 = 0;
                }
                i10 = -1;
                b0Var.V(8);
                q4 = 0;
            } else {
                if (L == 8) {
                    i10 = 3;
                } else if (L == 16) {
                    i10 = z6 ? 268435456 : 2;
                } else if (L == 24) {
                    i10 = z6 ? 1342177280 : 21;
                } else {
                    if (L == 32) {
                        i10 = z6 ? 1610612736 : 22;
                    }
                    i10 = -1;
                }
                b0Var.V(8);
                q4 = 0;
            }
        }
        int f4 = b0Var.f();
        int i14 = i4;
        if (i14 == 1701733217) {
            Pair u2 = u(b0Var, i12, i13);
            if (u2 != null) {
                i14 = ((Integer) u2.first).intValue();
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.c(((t) u2.second).f12764b);
                dVar.a[i8] = (t) u2.second;
            }
            b0Var.U(f4);
        }
        String str4 = "audio/mhm1";
        if (i14 == 1633889587) {
            str2 = "audio/ac3";
        } else if (i14 == 1700998451) {
            str2 = "audio/eac3";
        } else if (i14 == 1633889588) {
            str2 = "audio/ac4";
        } else if (i14 == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (i14 == 1685353320 || i14 == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (i14 == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (i14 == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (i14 == 1935764850) {
            str2 = "audio/3gpp";
        } else if (i14 == 1935767394) {
            str2 = "audio/amr-wb";
        } else {
            if (i14 != 1936684916) {
                if (i14 == 1953984371) {
                    str2 = "audio/raw";
                    i10 = 268435456;
                } else if (i14 != 1819304813) {
                    str2 = (i14 == 778924082 || i14 == 778924083) ? "audio/mpeg" : i14 == 1835557169 ? "audio/mha1" : i14 == 1835560241 ? "audio/mhm1" : i14 == 1634492771 ? "audio/alac" : i14 == 1634492791 ? "audio/g711-alaw" : i14 == 1970037111 ? "audio/g711-mlaw" : i14 == 1332770163 ? "audio/opus" : i14 == 1716281667 ? "audio/flac" : i14 == 1835823201 ? "audio/true-hd" : null;
                } else if (i10 != -1) {
                    str2 = "audio/raw";
                }
            }
            str2 = "audio/raw";
            i10 = 2;
        }
        int i15 = i10;
        String str5 = null;
        List list = null;
        C0116b c0116b = null;
        while (f4 - i12 < i13) {
            b0Var.U(f4);
            int q5 = b0Var.q();
            v1.u.a(q5 > 0, "childAtomSize must be positive");
            int q6 = b0Var.q();
            if (q6 == 1835557187) {
                b0Var.U(f4 + 8);
                b0Var.V(1);
                int H = b0Var.H();
                b0Var.V(1);
                if (Objects.equals(str2, str4)) {
                    i11 = 0;
                    str5 = String.format("mhm1.%02X", Integer.valueOf(H));
                    str3 = str4;
                } else {
                    i11 = 0;
                    str3 = str4;
                    str5 = String.format("mha1.%02X", Integer.valueOf(H));
                }
                int N2 = b0Var.N();
                byte[] bArr = new byte[N2];
                b0Var.l(bArr, i11, N2);
                list = list == null ? ImmutableList.of(bArr) : ImmutableList.of(bArr, (byte[]) list.get(i11));
            } else {
                str3 = str4;
                if (q6 == 1835557200) {
                    b0Var.U(f4 + 8);
                    int H2 = b0Var.H();
                    if (H2 > 0) {
                        byte[] bArr2 = new byte[H2];
                        b0Var.l(bArr2, 0, H2);
                        list = list == null ? ImmutableList.of(bArr2) : ImmutableList.of((byte[]) list.get(0), bArr2);
                    }
                } else {
                    if (q6 == 1702061171 || (z4 && q6 == 2002876005)) {
                        int d3 = q6 == 1702061171 ? f4 : d(b0Var, 1702061171, f4, q5);
                        if (d3 != -1) {
                            c0116b = k(b0Var, d3);
                            str2 = c0116b.a;
                            byte[] bArr3 = c0116b.f12702b;
                            if (bArr3 != null) {
                                if ("audio/vorbis".equals(str2)) {
                                    list = v0.e(bArr3);
                                } else {
                                    if ("audio/mp4a-latm".equals(str2)) {
                                        a.b e4 = v1.a.e(bArr3);
                                        int i16 = e4.a;
                                        N = e4.f14134b;
                                        str5 = e4.f14135c;
                                        I = i16;
                                    }
                                    list = ImmutableList.of(bArr3);
                                }
                            }
                        }
                    } else {
                        if (q6 == 1684103987) {
                            c2 = '\b';
                            b0Var.U(f4 + 8);
                            dVar.f12705b = v1.b.d(b0Var, Integer.toString(i7), str, drmInitData2);
                        } else {
                            c2 = '\b';
                            if (q6 == 1684366131) {
                                b0Var.U(f4 + 8);
                                dVar.f12705b = v1.b.h(b0Var, Integer.toString(i7), str, drmInitData2);
                            } else if (q6 == 1684103988) {
                                b0Var.U(f4 + 8);
                                dVar.f12705b = v1.c.b(b0Var, Integer.toString(i7), str, drmInitData2);
                                c4 = 24931;
                            } else if (q6 == 1684892784) {
                                if (q4 <= 0) {
                                    throw ParserException.a("Invalid sample rate for Dolby TrueHD MLP stream: " + q4, null);
                                }
                                I = q4;
                                N = 2;
                            } else if (q6 == 1684305011 || q6 == 1969517683) {
                                c4 = 24931;
                                dVar.f12705b = new a.b().Z(i7).o0(str2).N(N).p0(I).U(drmInitData2).e0(str).K();
                            } else if (q6 == 1682927731) {
                                int i17 = q5 - 8;
                                byte[] bArr4 = a;
                                byte[] copyOf = Arrays.copyOf(bArr4, bArr4.length + i17);
                                b0Var.U(f4 + 8);
                                b0Var.l(copyOf, bArr4.length, i17);
                                list = k0.a(copyOf);
                            } else if (q6 == 1684425825) {
                                byte[] bArr5 = new byte[q5 - 8];
                                bArr5[0] = 102;
                                bArr5[1] = 76;
                                bArr5[2] = 97;
                                bArr5[3] = 67;
                                b0Var.U(f4 + 12);
                                b0Var.l(bArr5, 4, q5 - 12);
                                list = ImmutableList.of(bArr5);
                            } else {
                                c4 = 24931;
                                if (q6 == 1634492771) {
                                    int i18 = q5 - 12;
                                    byte[] bArr6 = new byte[i18];
                                    b0Var.U(f4 + 12);
                                    b0Var.l(bArr6, 0, i18);
                                    Pair e5 = y0.e.e(bArr6);
                                    int intValue = ((Integer) e5.first).intValue();
                                    N = ((Integer) e5.second).intValue();
                                    list = ImmutableList.of(bArr6);
                                    I = intValue;
                                }
                            }
                        }
                        c4 = 24931;
                    }
                    f4 += q5;
                    i12 = i5;
                    i13 = i6;
                    str4 = str3;
                }
            }
            f4 += q5;
            i12 = i5;
            i13 = i6;
            str4 = str3;
        }
        if (dVar.f12705b != null || str2 == null) {
            return;
        }
        a.b e02 = new a.b().Z(i7).o0(str2).O(str5).N(N).p0(I).i0(i15).b0(list).U(drmInitData2).e0(str);
        if (c0116b != null) {
            e02.M(Ints.saturatedCast(c0116b.f12703c)).j0(Ints.saturatedCast(c0116b.f12704d));
        }
        dVar.f12705b = e02.K();
    }

    private static h h(b0 b0Var) {
        h.b bVar = new h.b();
        a0 a0Var = new a0(b0Var.e());
        a0Var.p(b0Var.f() * 8);
        a0Var.s(1);
        int h4 = a0Var.h(3);
        a0Var.r(6);
        boolean g4 = a0Var.g();
        boolean g5 = a0Var.g();
        if (h4 == 2 && g4) {
            bVar.g(g5 ? 12 : 10);
            bVar.b(g5 ? 12 : 10);
        } else if (h4 <= 2) {
            bVar.g(g4 ? 10 : 8);
            bVar.b(g4 ? 10 : 8);
        }
        a0Var.r(13);
        a0Var.q();
        int h5 = a0Var.h(4);
        if (h5 != 1) {
            y0.n.f("AtomParsers", "Unsupported obu_type: " + h5);
            return bVar.a();
        }
        if (a0Var.g()) {
            y0.n.f("AtomParsers", "Unsupported obu_extension_flag");
            return bVar.a();
        }
        boolean g6 = a0Var.g();
        a0Var.q();
        if (g6 && a0Var.h(8) > 127) {
            y0.n.f("AtomParsers", "Excessive obu_size");
            return bVar.a();
        }
        int h6 = a0Var.h(3);
        a0Var.q();
        if (a0Var.g()) {
            y0.n.f("AtomParsers", "Unsupported reduced_still_picture_header");
            return bVar.a();
        }
        if (a0Var.g()) {
            y0.n.f("AtomParsers", "Unsupported timing_info_present_flag");
            return bVar.a();
        }
        if (a0Var.g()) {
            y0.n.f("AtomParsers", "Unsupported initial_display_delay_present_flag");
            return bVar.a();
        }
        int h7 = a0Var.h(5);
        boolean z4 = false;
        for (int i4 = 0; i4 <= h7; i4++) {
            a0Var.r(12);
            if (a0Var.h(5) > 7) {
                a0Var.q();
            }
        }
        int h8 = a0Var.h(4);
        int h9 = a0Var.h(4);
        a0Var.r(h8 + 1);
        a0Var.r(h9 + 1);
        if (a0Var.g()) {
            a0Var.r(7);
        }
        a0Var.r(7);
        boolean g7 = a0Var.g();
        if (g7) {
            a0Var.r(2);
        }
        if ((a0Var.g() ? 2 : a0Var.h(1)) > 0 && !a0Var.g()) {
            a0Var.r(1);
        }
        if (g7) {
            a0Var.r(3);
        }
        a0Var.r(3);
        boolean g8 = a0Var.g();
        if (h6 == 2 && g8) {
            a0Var.q();
        }
        if (h6 != 1 && a0Var.g()) {
            z4 = true;
        }
        if (a0Var.g()) {
            int h10 = a0Var.h(8);
            int h11 = a0Var.h(8);
            bVar.d(h.j(h10)).c(((z4 || h10 != 1 || h11 != 13 || a0Var.h(8) != 0) ? a0Var.h(1) : 1) != 1 ? 2 : 1).e(h.k(h11));
        }
        return bVar.a();
    }

    static Pair i(b0 b0Var, int i4, int i5) {
        int i6 = i4 + 8;
        int i7 = -1;
        int i8 = 0;
        String str = null;
        Integer num = null;
        while (i6 - i4 < i5) {
            b0Var.U(i6);
            int q4 = b0Var.q();
            int q5 = b0Var.q();
            if (q5 == 1718775137) {
                num = Integer.valueOf(b0Var.q());
            } else if (q5 == 1935894637) {
                b0Var.V(4);
                str = b0Var.E(4);
            } else if (q5 == 1935894633) {
                i7 = i6;
                i8 = q4;
            }
            i6 += q4;
        }
        if (!"cenc".equals(str) && !"cbc1".equals(str) && !"cens".equals(str) && !"cbcs".equals(str)) {
            return null;
        }
        v1.u.a(num != null, "frma atom is mandatory");
        v1.u.a(i7 != -1, "schi atom is mandatory");
        t v4 = v(b0Var, i7, i8, str);
        v1.u.a(v4 != null, "tenc atom is mandatory");
        return Pair.create(num, (t) n0.h(v4));
    }

    private static Pair j(a.C0115a c0115a) {
        a.b g4 = c0115a.g(1701606260);
        if (g4 == null) {
            return null;
        }
        b0 b0Var = g4.f12693b;
        b0Var.U(8);
        int c2 = m2.a.c(b0Var.q());
        int L = b0Var.L();
        long[] jArr = new long[L];
        long[] jArr2 = new long[L];
        for (int i4 = 0; i4 < L; i4++) {
            jArr[i4] = c2 == 1 ? b0Var.M() : b0Var.J();
            jArr2[i4] = c2 == 1 ? b0Var.A() : b0Var.q();
            if (b0Var.D() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            b0Var.V(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static C0116b k(b0 b0Var, int i4) {
        b0Var.U(i4 + 12);
        b0Var.V(1);
        l(b0Var);
        b0Var.V(2);
        int H = b0Var.H();
        if ((H & 128) != 0) {
            b0Var.V(2);
        }
        if ((H & 64) != 0) {
            b0Var.V(b0Var.H());
        }
        if ((H & 32) != 0) {
            b0Var.V(2);
        }
        b0Var.V(1);
        l(b0Var);
        String f4 = v0.u.f(b0Var.H());
        if ("audio/mpeg".equals(f4) || "audio/vnd.dts".equals(f4) || "audio/vnd.dts.hd".equals(f4)) {
            return new C0116b(f4, null, -1L, -1L);
        }
        b0Var.V(4);
        long J = b0Var.J();
        long J2 = b0Var.J();
        b0Var.V(1);
        int l4 = l(b0Var);
        byte[] bArr = new byte[l4];
        b0Var.l(bArr, 0, l4);
        return new C0116b(f4, bArr, J2 > 0 ? J2 : -1L, J > 0 ? J : -1L);
    }

    private static int l(b0 b0Var) {
        int H = b0Var.H();
        int i4 = H & 127;
        while ((H & 128) == 128) {
            H = b0Var.H();
            i4 = (i4 << 7) | (H & 127);
        }
        return i4;
    }

    private static int m(b0 b0Var) {
        b0Var.U(16);
        return b0Var.q();
    }

    private static Metadata n(b0 b0Var, int i4) {
        b0Var.V(8);
        ArrayList arrayList = new ArrayList();
        while (b0Var.f() < i4) {
            Metadata.Entry c2 = j.c(b0Var);
            if (c2 != null) {
                arrayList.add(c2);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair o(b0 b0Var) {
        b0Var.U(8);
        int c2 = m2.a.c(b0Var.q());
        b0Var.V(c2 == 0 ? 8 : 16);
        long J = b0Var.J();
        b0Var.V(c2 == 0 ? 4 : 8);
        int N = b0Var.N();
        return Pair.create(Long.valueOf(J), "" + ((char) (((N >> 10) & 31) + 96)) + ((char) (((N >> 5) & 31) + 96)) + ((char) ((N & 31) + 96)));
    }

    public static Metadata p(a.C0115a c0115a) {
        a.b g4 = c0115a.g(1751411826);
        a.b g5 = c0115a.g(1801812339);
        a.b g6 = c0115a.g(1768715124);
        if (g4 == null || g5 == null || g6 == null || m(g4.f12693b) != 1835299937) {
            return null;
        }
        b0 b0Var = g5.f12693b;
        b0Var.U(12);
        int q4 = b0Var.q();
        String[] strArr = new String[q4];
        for (int i4 = 0; i4 < q4; i4++) {
            int q5 = b0Var.q();
            b0Var.V(4);
            strArr[i4] = b0Var.E(q5 - 8);
        }
        b0 b0Var2 = g6.f12693b;
        b0Var2.U(8);
        ArrayList arrayList = new ArrayList();
        while (b0Var2.a() > 8) {
            int f4 = b0Var2.f();
            int q6 = b0Var2.q();
            int q7 = b0Var2.q() - 1;
            if (q7 < 0 || q7 >= q4) {
                y0.n.h("AtomParsers", "Skipped metadata with unknown key index: " + q7);
            } else {
                MdtaMetadataEntry h4 = j.h(b0Var2, f4 + q6, strArr[q7]);
                if (h4 != null) {
                    arrayList.add(h4);
                }
            }
            b0Var2.U(f4 + q6);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static void q(b0 b0Var, int i4, int i5, int i6, d dVar) {
        b0Var.U(i5 + 16);
        if (i4 == 1835365492) {
            b0Var.B();
            String B = b0Var.B();
            if (B != null) {
                dVar.f12705b = new a.b().Z(i6).o0(B).K();
            }
        }
    }

    public static Mp4TimestampData r(b0 b0Var) {
        long A;
        long A2;
        b0Var.U(8);
        if (m2.a.c(b0Var.q()) == 0) {
            A = b0Var.J();
            A2 = b0Var.J();
        } else {
            A = b0Var.A();
            A2 = b0Var.A();
        }
        return new Mp4TimestampData(A, A2, b0Var.J());
    }

    private static float s(b0 b0Var, int i4) {
        b0Var.U(i4 + 8);
        return b0Var.L() / b0Var.L();
    }

    private static byte[] t(b0 b0Var, int i4, int i5) {
        int i6 = i4 + 8;
        while (i6 - i4 < i5) {
            b0Var.U(i6);
            int q4 = b0Var.q();
            if (b0Var.q() == 1886547818) {
                return Arrays.copyOfRange(b0Var.e(), i6, q4 + i6);
            }
            i6 += q4;
        }
        return null;
    }

    private static Pair u(b0 b0Var, int i4, int i5) {
        Pair i6;
        int f4 = b0Var.f();
        while (f4 - i4 < i5) {
            b0Var.U(f4);
            int q4 = b0Var.q();
            v1.u.a(q4 > 0, "childAtomSize must be positive");
            if (b0Var.q() == 1936289382 && (i6 = i(b0Var, f4, q4)) != null) {
                return i6;
            }
            f4 += q4;
        }
        return null;
    }

    private static t v(b0 b0Var, int i4, int i5, String str) {
        int i6;
        int i7;
        int i8 = i4 + 8;
        while (true) {
            byte[] bArr = null;
            if (i8 - i4 >= i5) {
                return null;
            }
            b0Var.U(i8);
            int q4 = b0Var.q();
            if (b0Var.q() == 1952804451) {
                int c2 = m2.a.c(b0Var.q());
                b0Var.V(1);
                if (c2 == 0) {
                    b0Var.V(1);
                    i7 = 0;
                    i6 = 0;
                } else {
                    int H = b0Var.H();
                    i6 = H & 15;
                    i7 = (H & 240) >> 4;
                }
                boolean z4 = b0Var.H() == 1;
                int H2 = b0Var.H();
                byte[] bArr2 = new byte[16];
                b0Var.l(bArr2, 0, 16);
                if (z4 && H2 == 0) {
                    int H3 = b0Var.H();
                    bArr = new byte[H3];
                    b0Var.l(bArr, 0, H3);
                }
                return new t(z4, str, H2, bArr2, i7, i6, bArr);
            }
            i8 += q4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0429 A[EDGE_INSN: B:97:0x0429->B:98:0x0429 BREAK  A[LOOP:2: B:76:0x03c8->B:92:0x0422], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static m2.v w(m2.s r37, m2.a.C0115a r38, v1.e0 r39) {
        /*
            Method dump skipped, instructions count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m2.b.w(m2.s, m2.a$a, v1.e0):m2.v");
    }

    private static d x(b0 b0Var, int i4, int i5, String str, DrmInitData drmInitData, boolean z4) {
        int i6;
        b0Var.U(12);
        int q4 = b0Var.q();
        d dVar = new d(q4);
        for (int i7 = 0; i7 < q4; i7++) {
            int f4 = b0Var.f();
            int q5 = b0Var.q();
            v1.u.a(q5 > 0, "childAtomSize must be positive");
            int q6 = b0Var.q();
            if (q6 == 1635148593 || q6 == 1635148595 || q6 == 1701733238 || q6 == 1831958048 || q6 == 1836070006 || q6 == 1752589105 || q6 == 1751479857 || q6 == 1932670515 || q6 == 1211250227 || q6 == 1987063864 || q6 == 1987063865 || q6 == 1635135537 || q6 == 1685479798 || q6 == 1685479729 || q6 == 1685481573 || q6 == 1685481521) {
                i6 = f4;
                E(b0Var, q6, i6, q5, i4, i5, drmInitData, dVar, i7);
            } else if (q6 == 1836069985 || q6 == 1701733217 || q6 == 1633889587 || q6 == 1700998451 || q6 == 1633889588 || q6 == 1835823201 || q6 == 1685353315 || q6 == 1685353317 || q6 == 1685353320 || q6 == 1685353324 || q6 == 1685353336 || q6 == 1935764850 || q6 == 1935767394 || q6 == 1819304813 || q6 == 1936684916 || q6 == 1953984371 || q6 == 778924082 || q6 == 778924083 || q6 == 1835557169 || q6 == 1835560241 || q6 == 1634492771 || q6 == 1634492791 || q6 == 1970037111 || q6 == 1332770163 || q6 == 1716281667) {
                i6 = f4;
                g(b0Var, q6, f4, q5, i4, str, z4, drmInitData, dVar, i7);
            } else {
                if (q6 == 1414810956 || q6 == 1954034535 || q6 == 2004251764 || q6 == 1937010800 || q6 == 1664495672) {
                    y(b0Var, q6, f4, q5, i4, str, dVar);
                } else if (q6 == 1835365492) {
                    q(b0Var, q6, f4, i4, dVar);
                } else if (q6 == 1667329389) {
                    dVar.f12705b = new a.b().Z(i4).o0("application/x-camera-motion").K();
                }
                i6 = f4;
            }
            b0Var.U(i6 + q5);
        }
        return dVar;
    }

    private static void y(b0 b0Var, int i4, int i5, int i6, int i7, String str, d dVar) {
        b0Var.U(i5 + 16);
        String str2 = "application/ttml+xml";
        ImmutableList immutableList = null;
        long j2 = Long.MAX_VALUE;
        if (i4 != 1414810956) {
            if (i4 == 1954034535) {
                int i8 = i6 - 16;
                byte[] bArr = new byte[i8];
                b0Var.l(bArr, 0, i8);
                immutableList = ImmutableList.of(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i4 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i4 == 1937010800) {
                j2 = 0;
            } else {
                if (i4 != 1664495672) {
                    throw new IllegalStateException();
                }
                dVar.f12707d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        dVar.f12705b = new a.b().Z(i7).o0(str2).e0(str).s0(j2).b0(immutableList).K();
    }

    private static g z(b0 b0Var) {
        long j2;
        b0Var.U(8);
        int c2 = m2.a.c(b0Var.q());
        b0Var.V(c2 == 0 ? 8 : 16);
        int q4 = b0Var.q();
        b0Var.V(4);
        int f4 = b0Var.f();
        int i4 = c2 == 0 ? 4 : 8;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            j2 = -9223372036854775807L;
            if (i6 >= i4) {
                b0Var.V(i4);
                break;
            }
            if (b0Var.e()[f4 + i6] != -1) {
                long J = c2 == 0 ? b0Var.J() : b0Var.M();
                if (J != 0) {
                    j2 = J;
                }
            } else {
                i6++;
            }
        }
        b0Var.V(16);
        int q5 = b0Var.q();
        int q6 = b0Var.q();
        b0Var.V(4);
        int q7 = b0Var.q();
        int q8 = b0Var.q();
        if (q5 == 0 && q6 == 65536 && q7 == -65536 && q8 == 0) {
            i5 = 90;
        } else if (q5 == 0 && q6 == -65536 && q7 == 65536 && q8 == 0) {
            i5 = 270;
        } else if (q5 == -65536 && q6 == 0 && q7 == 0 && q8 == -65536) {
            i5 = 180;
        }
        return new g(q4, j2, i5);
    }
}
