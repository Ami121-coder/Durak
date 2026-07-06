package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import com.badlogic.gdx.Input;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {
        int a;

        /* renamed from: b, reason: collision with root package name */
        boolean f4578b;

        a() {
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        private char a;

        /* renamed from: b, reason: collision with root package name */
        private final float[] f4579b;

        b(char c2, float[] fArr) {
            this.a = c2;
            this.f4579b = fArr;
        }

        b(b bVar) {
            this.a = bVar.a;
            float[] fArr = bVar.f4579b;
            this.f4579b = d.c(fArr, 0, fArr.length);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void e(Path path, float[] fArr, char c2, char c4, float[] fArr2) {
            int i4;
            int i5;
            int i6;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            char c5 = c4;
            boolean z4 = false;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[2];
            float f15 = fArr[3];
            float f16 = fArr[4];
            float f17 = fArr[5];
            switch (c5) {
                case 'A':
                case 'a':
                    i4 = 7;
                    i5 = i4;
                    break;
                case 'C':
                case 'c':
                    i4 = 6;
                    i5 = i4;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i5 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i5 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case Input.Keys.CAPS_LOCK /* 115 */:
                    i5 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f16, f17);
                    f12 = f16;
                    f14 = f12;
                    f13 = f17;
                    f15 = f13;
                    i5 = 2;
                    break;
            }
            float f18 = f12;
            float f19 = f13;
            float f20 = f16;
            float f21 = f17;
            int i7 = 0;
            char c6 = c2;
            while (i7 < fArr2.length) {
                if (c5 != 'A') {
                    if (c5 == 'C') {
                        i6 = i7;
                        int i8 = i6 + 2;
                        int i9 = i6 + 3;
                        int i10 = i6 + 4;
                        int i11 = i6 + 5;
                        path.cubicTo(fArr2[i6], fArr2[i6 + 1], fArr2[i8], fArr2[i9], fArr2[i10], fArr2[i11]);
                        f18 = fArr2[i10];
                        float f22 = fArr2[i11];
                        float f23 = fArr2[i8];
                        float f24 = fArr2[i9];
                        f19 = f22;
                        f15 = f24;
                        f14 = f23;
                    } else if (c5 == 'H') {
                        i6 = i7;
                        path.lineTo(fArr2[i6], f19);
                        f18 = fArr2[i6];
                    } else if (c5 == 'Q') {
                        i6 = i7;
                        int i12 = i6 + 1;
                        int i13 = i6 + 2;
                        int i14 = i6 + 3;
                        path.quadTo(fArr2[i6], fArr2[i12], fArr2[i13], fArr2[i14]);
                        float f25 = fArr2[i6];
                        float f26 = fArr2[i12];
                        f18 = fArr2[i13];
                        f19 = fArr2[i14];
                        f14 = f25;
                        f15 = f26;
                    } else if (c5 == 'V') {
                        i6 = i7;
                        path.lineTo(f18, fArr2[i6]);
                        f19 = fArr2[i6];
                    } else if (c5 != 'a') {
                        if (c5 != 'c') {
                            if (c5 == 'h') {
                                path.rLineTo(fArr2[i7], 0.0f);
                                f18 += fArr2[i7];
                            } else if (c5 != 'q') {
                                if (c5 == 'v') {
                                    path.rLineTo(0.0f, fArr2[i7]);
                                    f7 = fArr2[i7];
                                } else if (c5 == 'L') {
                                    int i15 = i7 + 1;
                                    path.lineTo(fArr2[i7], fArr2[i15]);
                                    f18 = fArr2[i7];
                                    f19 = fArr2[i15];
                                } else if (c5 == 'M') {
                                    f18 = fArr2[i7];
                                    f19 = fArr2[i7 + 1];
                                    if (i7 > 0) {
                                        path.lineTo(f18, f19);
                                    } else {
                                        path.moveTo(f18, f19);
                                        i6 = i7;
                                        f21 = f19;
                                        f20 = f18;
                                    }
                                } else if (c5 == 'S') {
                                    if (c6 == 'c' || c6 == 's' || c6 == 'C' || c6 == 'S') {
                                        f18 = (f18 * 2.0f) - f14;
                                        f19 = (f19 * 2.0f) - f15;
                                    }
                                    float f27 = f19;
                                    float f28 = f18;
                                    int i16 = i7 + 1;
                                    int i17 = i7 + 2;
                                    int i18 = i7 + 3;
                                    path.cubicTo(f28, f27, fArr2[i7], fArr2[i16], fArr2[i17], fArr2[i18]);
                                    f4 = fArr2[i7];
                                    f5 = fArr2[i16];
                                    f18 = fArr2[i17];
                                    f19 = fArr2[i18];
                                    f14 = f4;
                                    f15 = f5;
                                } else if (c5 == 'T') {
                                    if (c6 == 'q' || c6 == 't' || c6 == 'Q' || c6 == 'T') {
                                        f18 = (f18 * 2.0f) - f14;
                                        f19 = (f19 * 2.0f) - f15;
                                    }
                                    int i19 = i7 + 1;
                                    path.quadTo(f18, f19, fArr2[i7], fArr2[i19]);
                                    i6 = i7;
                                    f15 = f19;
                                    f14 = f18;
                                    f18 = fArr2[i7];
                                    f19 = fArr2[i19];
                                } else if (c5 == 'l') {
                                    int i20 = i7 + 1;
                                    path.rLineTo(fArr2[i7], fArr2[i20]);
                                    f18 += fArr2[i7];
                                    f7 = fArr2[i20];
                                } else if (c5 == 'm') {
                                    float f29 = fArr2[i7];
                                    f18 += f29;
                                    float f30 = fArr2[i7 + 1];
                                    f19 += f30;
                                    if (i7 > 0) {
                                        path.rLineTo(f29, f30);
                                    } else {
                                        path.rMoveTo(f29, f30);
                                        i6 = i7;
                                        f21 = f19;
                                        f20 = f18;
                                    }
                                } else if (c5 == 's') {
                                    if (c6 == 'c' || c6 == 's' || c6 == 'C' || c6 == 'S') {
                                        float f31 = f18 - f14;
                                        f8 = f19 - f15;
                                        f9 = f31;
                                    } else {
                                        f9 = 0.0f;
                                        f8 = 0.0f;
                                    }
                                    int i21 = i7 + 1;
                                    int i22 = i7 + 2;
                                    int i23 = i7 + 3;
                                    path.rCubicTo(f9, f8, fArr2[i7], fArr2[i21], fArr2[i22], fArr2[i23]);
                                    f4 = fArr2[i7] + f18;
                                    f5 = fArr2[i21] + f19;
                                    f18 += fArr2[i22];
                                    f6 = fArr2[i23];
                                } else if (c5 == 't') {
                                    if (c6 == 'q' || c6 == 't' || c6 == 'Q' || c6 == 'T') {
                                        f10 = f18 - f14;
                                        f11 = f19 - f15;
                                    } else {
                                        f11 = 0.0f;
                                        f10 = 0.0f;
                                    }
                                    int i24 = i7 + 1;
                                    path.rQuadTo(f10, f11, fArr2[i7], fArr2[i24]);
                                    float f32 = f10 + f18;
                                    float f33 = f11 + f19;
                                    f18 += fArr2[i7];
                                    f19 += fArr2[i24];
                                    f15 = f33;
                                    f14 = f32;
                                }
                                f19 += f7;
                            } else {
                                int i25 = i7 + 1;
                                int i26 = i7 + 2;
                                int i27 = i7 + 3;
                                path.rQuadTo(fArr2[i7], fArr2[i25], fArr2[i26], fArr2[i27]);
                                f4 = fArr2[i7] + f18;
                                f5 = fArr2[i25] + f19;
                                f18 += fArr2[i26];
                                f6 = fArr2[i27];
                            }
                            i6 = i7;
                        } else {
                            int i28 = i7 + 2;
                            int i29 = i7 + 3;
                            int i30 = i7 + 4;
                            int i31 = i7 + 5;
                            path.rCubicTo(fArr2[i7], fArr2[i7 + 1], fArr2[i28], fArr2[i29], fArr2[i30], fArr2[i31]);
                            f4 = fArr2[i28] + f18;
                            f5 = fArr2[i29] + f19;
                            f18 += fArr2[i30];
                            f6 = fArr2[i31];
                        }
                        f19 += f6;
                        f14 = f4;
                        f15 = f5;
                        i6 = i7;
                    } else {
                        int i32 = i7 + 5;
                        int i33 = i7 + 6;
                        i6 = i7;
                        g(path, f18, f19, fArr2[i32] + f18, fArr2[i33] + f19, fArr2[i7], fArr2[i7 + 1], fArr2[i7 + 2], fArr2[i7 + 3] != 0.0f, fArr2[i7 + 4] != 0.0f);
                        f18 += fArr2[i32];
                        f19 += fArr2[i33];
                    }
                    i7 = i6 + i5;
                    c6 = c4;
                    c5 = c6;
                    z4 = false;
                } else {
                    i6 = i7;
                    int i34 = i6 + 5;
                    int i35 = i6 + 6;
                    g(path, f18, f19, fArr2[i34], fArr2[i35], fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3] != 0.0f, fArr2[i6 + 4] != 0.0f);
                    f18 = fArr2[i34];
                    f19 = fArr2[i35];
                }
                f15 = f19;
                f14 = f18;
                i7 = i6 + i5;
                c6 = c4;
                c5 = c6;
                z4 = false;
            }
            fArr[z4 ? 1 : 0] = f18;
            fArr[1] = f19;
            fArr[2] = f14;
            fArr[3] = f15;
            fArr[4] = f20;
            fArr[5] = f21;
        }

        private static void f(Path path, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11) {
            double d12 = d5;
            int ceil = (int) Math.ceil(Math.abs((d11 * 4.0d) / 3.141592653589793d));
            double cos = Math.cos(d9);
            double sin = Math.sin(d9);
            double cos2 = Math.cos(d10);
            double sin2 = Math.sin(d10);
            double d13 = -d12;
            double d14 = d13 * cos;
            double d15 = d6 * sin;
            double d16 = (d14 * sin2) - (d15 * cos2);
            double d17 = d13 * sin;
            double d18 = d6 * cos;
            double d19 = (sin2 * d17) + (cos2 * d18);
            double d20 = d11 / ceil;
            double d21 = d19;
            double d22 = d16;
            int i4 = 0;
            double d23 = d7;
            double d24 = d8;
            double d25 = d10;
            while (i4 < ceil) {
                double d26 = d25 + d20;
                double sin3 = Math.sin(d26);
                double cos3 = Math.cos(d26);
                double d27 = (d3 + ((d12 * cos) * cos3)) - (d15 * sin3);
                double d28 = d4 + (d12 * sin * cos3) + (d18 * sin3);
                double d29 = (d14 * sin3) - (d15 * cos3);
                double d30 = (sin3 * d17) + (cos3 * d18);
                double d31 = d26 - d25;
                double tan = Math.tan(d31 / 2.0d);
                double sin4 = (Math.sin(d31) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                double d32 = d23 + (d22 * sin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d32, (float) (d24 + (d21 * sin4)), (float) (d27 - (sin4 * d29)), (float) (d28 - (sin4 * d30)), (float) d27, (float) d28);
                i4++;
                d20 = d20;
                sin = sin;
                d23 = d27;
                d17 = d17;
                cos = cos;
                d25 = d26;
                d21 = d30;
                d22 = d29;
                ceil = ceil;
                d24 = d28;
                d12 = d5;
            }
        }

        private static void g(Path path, float f4, float f5, float f6, float f7, float f8, float f9, float f10, boolean z4, boolean z5) {
            double d3;
            double d4;
            double radians = Math.toRadians(f10);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d5 = f4;
            double d6 = d5 * cos;
            double d7 = f5;
            double d8 = f8;
            double d9 = (d6 + (d7 * sin)) / d8;
            double d10 = ((-f4) * sin) + (d7 * cos);
            double d11 = f9;
            double d12 = d10 / d11;
            double d13 = f7;
            double d14 = ((f6 * cos) + (d13 * sin)) / d8;
            double d15 = (((-f6) * sin) + (d13 * cos)) / d11;
            double d16 = d9 - d14;
            double d17 = d12 - d15;
            double d18 = (d9 + d14) / 2.0d;
            double d19 = (d12 + d15) / 2.0d;
            double d20 = (d16 * d16) + (d17 * d17);
            if (d20 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d21 = (1.0d / d20) - 0.25d;
            if (d21 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d20);
                float sqrt = (float) (Math.sqrt(d20) / 1.99999d);
                g(path, f4, f5, f6, f7, f8 * sqrt, f9 * sqrt, f10, z4, z5);
                return;
            }
            double sqrt2 = Math.sqrt(d21);
            double d22 = d16 * sqrt2;
            double d23 = sqrt2 * d17;
            if (z4 == z5) {
                d3 = d18 - d23;
                d4 = d19 + d22;
            } else {
                d3 = d18 + d23;
                d4 = d19 - d22;
            }
            double atan2 = Math.atan2(d12 - d4, d9 - d3);
            double atan22 = Math.atan2(d15 - d4, d14 - d3) - atan2;
            if (z5 != (atan22 >= 0.0d)) {
                atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            double d24 = d3 * d8;
            double d25 = d4 * d11;
            f(path, (d24 * cos) - (d25 * sin), (d24 * sin) + (d25 * cos), d8, d11, d5, d7, radians, atan2, atan22);
        }

        public static void i(b[] bVarArr, Path path) {
            d.j(bVarArr, path);
        }

        public void h(b bVar, b bVar2, float f4) {
            this.a = bVar.a;
            int i4 = 0;
            while (true) {
                float[] fArr = bVar.f4579b;
                if (i4 >= fArr.length) {
                    return;
                }
                this.f4579b[i4] = (fArr[i4] * (1.0f - f4)) + (bVar2.f4579b[i4] * f4);
                i4++;
            }
        }
    }

    private static void a(ArrayList arrayList, char c2, float[] fArr) {
        arrayList.add(new b(c2, fArr));
    }

    public static boolean b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i4 = 0; i4 < bVarArr.length; i4++) {
            if (bVarArr[i4].a != bVarArr2[i4].a || bVarArr[i4].f4579b.length != bVarArr2[i4].f4579b.length) {
                return false;
            }
        }
        return true;
    }

    static float[] c(float[] fArr, int i4, int i5) {
        if (i4 > i5) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i4 < 0 || i4 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i6 = i5 - i4;
        int min = Math.min(i6, length - i4);
        float[] fArr2 = new float[i6];
        System.arraycopy(fArr, i4, fArr2, 0, min);
        return fArr2;
    }

    public static b[] d(String str) {
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        int i5 = 1;
        while (i5 < str.length()) {
            int i6 = i(str, i5);
            String trim = str.substring(i4, i6).trim();
            if (!trim.isEmpty()) {
                a(arrayList, trim.charAt(0), h(trim));
            }
            i4 = i6;
            i5 = i6 + 1;
        }
        if (i5 - i4 == 1 && i4 < str.length()) {
            a(arrayList, str.charAt(i4), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[0]);
    }

    public static Path e(String str) {
        Path path = new Path();
        try {
            b.i(d(str), path);
            return path;
        } catch (RuntimeException e4) {
            throw new RuntimeException("Error in parsing " + str, e4);
        }
    }

    public static b[] f(b[] bVarArr) {
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i4 = 0; i4 < bVarArr.length; i4++) {
            bVarArr2[i4] = new b(bVarArr[i4]);
        }
        return bVarArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039 A[LOOP:0: B:2:0x0007->B:14:0x0039, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void g(java.lang.String r8, int r9, androidx.core.graphics.d.a r10) {
        /*
            r0 = 0
            r10.f4578b = r0
            r1 = r9
            r2 = r0
            r3 = r2
            r4 = r3
        L7:
            int r5 = r8.length()
            if (r1 >= r5) goto L3c
            char r5 = r8.charAt(r1)
            r6 = 32
            r7 = 1
            if (r5 == r6) goto L29
            r6 = 69
            if (r5 == r6) goto L35
            r6 = 101(0x65, float:1.42E-43)
            if (r5 == r6) goto L35
            switch(r5) {
                case 44: goto L29;
                case 45: goto L2c;
                case 46: goto L22;
                default: goto L21;
            }
        L21:
            goto L33
        L22:
            if (r3 != 0) goto L27
            r2 = r0
            r3 = r7
            goto L36
        L27:
            r10.f4578b = r7
        L29:
            r2 = r0
            r4 = r7
            goto L36
        L2c:
            if (r1 == r9) goto L33
            if (r2 != 0) goto L33
            r10.f4578b = r7
            goto L29
        L33:
            r2 = r0
            goto L36
        L35:
            r2 = r7
        L36:
            if (r4 == 0) goto L39
            goto L3c
        L39:
            int r1 = r1 + 1
            goto L7
        L3c:
            r10.a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.d.g(java.lang.String, int, androidx.core.graphics.d$a):void");
    }

    private static float[] h(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            a aVar = new a();
            int length = str.length();
            int i4 = 1;
            int i5 = 0;
            while (i4 < length) {
                g(str, i4, aVar);
                int i6 = aVar.a;
                if (i4 < i6) {
                    fArr[i5] = Float.parseFloat(str.substring(i4, i6));
                    i5++;
                }
                i4 = aVar.f4578b ? i6 : i6 + 1;
            }
            return c(fArr, 0, i5);
        } catch (NumberFormatException e4) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e4);
        }
    }

    private static int i(String str, int i4) {
        while (i4 < str.length()) {
            char charAt = str.charAt(i4);
            if (((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) && charAt != 'e' && charAt != 'E') {
                return i4;
            }
            i4++;
        }
        return i4;
    }

    public static void j(b[] bVarArr, Path path) {
        float[] fArr = new float[6];
        char c2 = 'm';
        for (b bVar : bVarArr) {
            b.e(path, fArr, c2, bVar.a, bVar.f4579b);
            c2 = bVar.a;
        }
    }

    public static void k(b[] bVarArr, b[] bVarArr2) {
        for (int i4 = 0; i4 < bVarArr2.length; i4++) {
            bVarArr[i4].a = bVarArr2[i4].a;
            for (int i5 = 0; i5 < bVarArr2[i4].f4579b.length; i5++) {
                bVarArr[i4].f4579b[i5] = bVarArr2[i4].f4579b[i5];
            }
        }
    }
}
