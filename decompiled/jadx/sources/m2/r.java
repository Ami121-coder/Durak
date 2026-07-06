package m2;

import v1.q0;
import y0.b0;

/* loaded from: classes.dex */
abstract class r {
    private static final int[] a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    private static boolean a(int i4, boolean z4) {
        if ((i4 >>> 8) == 3368816) {
            return true;
        }
        if (i4 == 1751476579 && z4) {
            return true;
        }
        for (int i5 : a) {
            if (i5 == i4) {
                return true;
            }
        }
        return false;
    }

    public static q0 b(v1.s sVar) {
        return c(sVar, true, false);
    }

    private static q0 c(v1.s sVar, boolean z4, boolean z5) {
        int i4;
        int i5;
        int i6;
        boolean z6;
        int[] iArr;
        long length = sVar.getLength();
        long j2 = -1;
        long j4 = 4096;
        if (length != -1 && length <= 4096) {
            j4 = length;
        }
        int i7 = (int) j4;
        b0 b0Var = new b0(64);
        int i8 = 0;
        int i9 = 0;
        boolean z7 = false;
        while (i9 < i7) {
            b0Var.Q(8);
            if (!sVar.b(b0Var.e(), i8, 8, true)) {
                break;
            }
            long J = b0Var.J();
            int q4 = b0Var.q();
            if (J == 1) {
                sVar.j(b0Var.e(), 8, 8);
                i5 = 16;
                b0Var.T(16);
                J = b0Var.A();
            } else {
                if (J == 0) {
                    long length2 = sVar.getLength();
                    if (length2 != j2) {
                        J = (length2 - sVar.e()) + 8;
                    }
                }
                i5 = 8;
            }
            long j5 = J;
            long j6 = i5;
            if (j5 < j6) {
                return new c(q4, j5, i5);
            }
            i9 += i5;
            if (q4 == 1836019574) {
                i7 += (int) j5;
                if (length != -1 && i7 > length) {
                    i7 = (int) length;
                }
            } else {
                if (q4 == 1836019558 || q4 == 1836475768) {
                    i4 = 1;
                    break;
                }
                long j7 = length;
                if (q4 == 1835295092) {
                    z7 = true;
                }
                if ((i9 + j5) - j6 >= i7) {
                    i4 = 0;
                    break;
                }
                int i10 = (int) (j5 - j6);
                i9 += i10;
                if (q4 != 1718909296) {
                    i6 = 0;
                    if (i10 != 0) {
                        sVar.f(i10);
                    }
                } else {
                    if (i10 < 8) {
                        return new c(q4, i10, 8);
                    }
                    b0Var.Q(i10);
                    i6 = 0;
                    sVar.j(b0Var.e(), 0, i10);
                    int q5 = b0Var.q();
                    if (a(q5, z5)) {
                        z7 = true;
                    }
                    b0Var.V(4);
                    int a3 = b0Var.a() / 4;
                    if (!z7 && a3 > 0) {
                        iArr = new int[a3];
                        int i11 = 0;
                        while (true) {
                            if (i11 >= a3) {
                                z6 = z7;
                                break;
                            }
                            int q6 = b0Var.q();
                            iArr[i11] = q6;
                            if (a(q6, z5)) {
                                z6 = true;
                                break;
                            }
                            i11++;
                        }
                    } else {
                        z6 = z7;
                        iArr = null;
                    }
                    if (!z6) {
                        return new w(q5, iArr);
                    }
                    z7 = z6;
                }
                i8 = i6;
                length = j7;
            }
            j2 = -1;
        }
        i4 = i8;
        if (!z7) {
            return n.a;
        }
        if (z4 != i4) {
            return i4 != 0 ? i.f12739b : i.f12740c;
        }
        return null;
    }

    public static q0 d(v1.s sVar, boolean z4) {
        return c(sVar, false, z4);
    }
}
