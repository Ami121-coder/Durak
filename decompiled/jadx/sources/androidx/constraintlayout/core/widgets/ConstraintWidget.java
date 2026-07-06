package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.j;
import androidx.constraintlayout.core.widgets.analyzer.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ConstraintWidget {
    public static float U0 = 0.5f;
    int A0;
    int B0;
    boolean C0;
    boolean D0;
    boolean E0;
    public boolean F;
    boolean F0;
    public boolean G;
    boolean G0;
    boolean H0;
    boolean I0;
    int J0;
    int K0;
    boolean L0;
    private boolean M;
    boolean M0;
    public float[] N0;
    protected ConstraintWidget[] O0;
    protected ConstraintWidget[] P0;
    ConstraintWidget Q0;
    ConstraintWidget R0;
    public int S0;
    public int T0;
    public ConstraintAnchor X;
    public ConstraintAnchor[] Y;
    protected ArrayList Z;

    /* renamed from: a0, reason: collision with root package name */
    private boolean[] f3298a0;

    /* renamed from: b0, reason: collision with root package name */
    public DimensionBehaviour[] f3300b0;

    /* renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.c f3301c;

    /* renamed from: c0, reason: collision with root package name */
    public ConstraintWidget f3302c0;

    /* renamed from: d, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.c f3303d;

    /* renamed from: d0, reason: collision with root package name */
    int f3304d0;

    /* renamed from: e0, reason: collision with root package name */
    int f3306e0;

    /* renamed from: f0, reason: collision with root package name */
    public float f3308f0;

    /* renamed from: g0, reason: collision with root package name */
    protected int f3310g0;

    /* renamed from: h0, reason: collision with root package name */
    protected int f3312h0;

    /* renamed from: i0, reason: collision with root package name */
    protected int f3314i0;

    /* renamed from: j0, reason: collision with root package name */
    int f3316j0;

    /* renamed from: k0, reason: collision with root package name */
    int f3318k0;

    /* renamed from: l0, reason: collision with root package name */
    protected int f3320l0;

    /* renamed from: m0, reason: collision with root package name */
    protected int f3322m0;

    /* renamed from: n0, reason: collision with root package name */
    int f3324n0;

    /* renamed from: o, reason: collision with root package name */
    public String f3325o;

    /* renamed from: o0, reason: collision with root package name */
    protected int f3326o0;

    /* renamed from: p0, reason: collision with root package name */
    protected int f3328p0;

    /* renamed from: q0, reason: collision with root package name */
    float f3330q0;
    float r0;

    /* renamed from: s0, reason: collision with root package name */
    private Object f3333s0;

    /* renamed from: t0, reason: collision with root package name */
    private int f3335t0;

    /* renamed from: u0, reason: collision with root package name */
    private int f3337u0;

    /* renamed from: v0, reason: collision with root package name */
    private boolean f3339v0;

    /* renamed from: w0, reason: collision with root package name */
    private String f3341w0;

    /* renamed from: x0, reason: collision with root package name */
    private String f3343x0;

    /* renamed from: y0, reason: collision with root package name */
    int f3345y0;

    /* renamed from: z0, reason: collision with root package name */
    int f3347z0;
    public boolean a = false;

    /* renamed from: b, reason: collision with root package name */
    public WidgetRun[] f3299b = new WidgetRun[2];

    /* renamed from: e, reason: collision with root package name */
    public j f3305e = null;

    /* renamed from: f, reason: collision with root package name */
    public l f3307f = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean[] f3309g = {true, true};

    /* renamed from: h, reason: collision with root package name */
    boolean f3311h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3313i = true;

    /* renamed from: j, reason: collision with root package name */
    private boolean f3315j = false;

    /* renamed from: k, reason: collision with root package name */
    private boolean f3317k = true;

    /* renamed from: l, reason: collision with root package name */
    private int f3319l = -1;

    /* renamed from: m, reason: collision with root package name */
    private int f3321m = -1;

    /* renamed from: n, reason: collision with root package name */
    public t.a f3323n = new t.a(this);

    /* renamed from: p, reason: collision with root package name */
    private boolean f3327p = false;

    /* renamed from: q, reason: collision with root package name */
    private boolean f3329q = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f3331r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f3332s = false;

    /* renamed from: t, reason: collision with root package name */
    public int f3334t = -1;

    /* renamed from: u, reason: collision with root package name */
    public int f3336u = -1;

    /* renamed from: v, reason: collision with root package name */
    private int f3338v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f3340w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f3342x = 0;

    /* renamed from: y, reason: collision with root package name */
    public int[] f3344y = new int[2];

    /* renamed from: z, reason: collision with root package name */
    public int f3346z = 0;
    public int A = 0;
    public float B = 1.0f;
    public int C = 0;
    public int D = 0;
    public float E = 1.0f;
    int H = -1;
    float I = 1.0f;
    private int[] J = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float K = Float.NaN;
    private boolean L = false;
    private boolean N = false;
    private int O = 0;
    private int P = 0;
    public ConstraintAnchor Q = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
    public ConstraintAnchor R = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
    public ConstraintAnchor S = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
    public ConstraintAnchor T = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
    public ConstraintAnchor U = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
    ConstraintAnchor V = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
    ConstraintAnchor W = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);

    /* loaded from: classes.dex */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ConstraintWidget() {
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.X = constraintAnchor;
        this.Y = new ConstraintAnchor[]{this.Q, this.S, this.R, this.T, this.U, constraintAnchor};
        this.Z = new ArrayList();
        this.f3298a0 = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f3300b0 = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f3302c0 = null;
        this.f3304d0 = 0;
        this.f3306e0 = 0;
        this.f3308f0 = 0.0f;
        this.f3310g0 = -1;
        this.f3312h0 = 0;
        this.f3314i0 = 0;
        this.f3316j0 = 0;
        this.f3318k0 = 0;
        this.f3320l0 = 0;
        this.f3322m0 = 0;
        this.f3324n0 = 0;
        float f4 = U0;
        this.f3330q0 = f4;
        this.r0 = f4;
        this.f3335t0 = 0;
        this.f3337u0 = 0;
        this.f3339v0 = false;
        this.f3341w0 = null;
        this.f3343x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new ConstraintWidget[]{null, null};
        this.P0 = new ConstraintWidget[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        d();
    }

    private void A0(StringBuilder sb, String str, float f4, float f5) {
        if (f4 == f5) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f4);
        sb.append(",\n");
    }

    private void B0(StringBuilder sb, String str, int i4, int i5) {
        if (i4 == i5) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i4);
        sb.append(",\n");
    }

    private void C0(StringBuilder sb, String str, String str2, String str3) {
        if (str3.equals(str2)) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(str2);
        sb.append(",\n");
    }

    private void D0(StringBuilder sb, String str, float f4, int i4) {
        if (f4 == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f4);
        sb.append(",");
        sb.append(i4);
        sb.append("");
        sb.append("],\n");
    }

    private void R(StringBuilder sb, String str, int i4, int i5, int i6, int i7, int i8, int i9, float f4, DimensionBehaviour dimensionBehaviour, float f5) {
        sb.append(str);
        sb.append(" :  {\n");
        C0(sb, "      behavior", dimensionBehaviour.toString(), DimensionBehaviour.FIXED.toString());
        B0(sb, "      size", i4, 0);
        B0(sb, "      min", i5, 0);
        B0(sb, "      max", i6, Integer.MAX_VALUE);
        B0(sb, "      matchMin", i8, 0);
        B0(sb, "      matchDef", i9, 0);
        A0(sb, "      matchPercent", f4, 1.0f);
        sb.append("    },\n");
    }

    private void S(StringBuilder sb, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.f3284f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(constraintAnchor.f3284f);
        sb.append("'");
        if (constraintAnchor.f3286h != Integer.MIN_VALUE || constraintAnchor.f3285g != 0) {
            sb.append(",");
            sb.append(constraintAnchor.f3285g);
            if (constraintAnchor.f3286h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(constraintAnchor.f3286h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    private void d() {
        this.Z.add(this.Q);
        this.Z.add(this.R);
        this.Z.add(this.S);
        this.Z.add(this.T);
        this.Z.add(this.V);
        this.Z.add(this.W);
        this.Z.add(this.X);
        this.Z.add(this.U);
    }

    private boolean h0(int i4) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i5 = i4 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.Y;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i5];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3284f;
        return (constraintAnchor4 == null || constraintAnchor4.f3284f == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i5 + 1]).f3284f) == null || constraintAnchor2.f3284f != constraintAnchor) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x0479, code lost:
    
        if ((r3 instanceof androidx.constraintlayout.core.widgets.a) != false) goto L261;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x051e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x056c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:313:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x053d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void i(androidx.constraintlayout.core.d r38, boolean r39, boolean r40, boolean r41, boolean r42, androidx.constraintlayout.core.SolverVariable r43, androidx.constraintlayout.core.SolverVariable r44, androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour r45, boolean r46, androidx.constraintlayout.core.widgets.ConstraintAnchor r47, androidx.constraintlayout.core.widgets.ConstraintAnchor r48, int r49, int r50, int r51, int r52, float r53, boolean r54, boolean r55, boolean r56, boolean r57, boolean r58, int r59, int r60, int r61, int r62, float r63, boolean r64) {
        /*
            Method dump skipped, instructions count: 1447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.i(androidx.constraintlayout.core.d, boolean, boolean, boolean, boolean, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.core.widgets.ConstraintAnchor, androidx.constraintlayout.core.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public float A() {
        return this.f3330q0;
    }

    public int B() {
        return this.J0;
    }

    public DimensionBehaviour C() {
        return this.f3300b0[0];
    }

    public int D() {
        ConstraintAnchor constraintAnchor = this.Q;
        int i4 = constraintAnchor != null ? constraintAnchor.f3285g : 0;
        ConstraintAnchor constraintAnchor2 = this.S;
        return constraintAnchor2 != null ? i4 + constraintAnchor2.f3285g : i4;
    }

    public int E() {
        return this.O;
    }

    public void E0(boolean z4) {
        this.f3339v0 = z4;
    }

    public int F() {
        return this.P;
    }

    public void F0(int i4) {
        this.f3324n0 = i4;
        this.L = i4 > 0;
    }

    public int G(int i4) {
        if (i4 == 0) {
            return Y();
        }
        if (i4 == 1) {
            return z();
        }
        return 0;
    }

    public void G0(Object obj) {
        this.f3333s0 = obj;
    }

    public int H() {
        return this.J[1];
    }

    public void H0(String str) {
        this.f3341w0 = str;
    }

    public int I() {
        return this.J[0];
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0086 -> B:31:0x0087). Please report as a decompilation issue!!! */
    public void I0(String str) {
        float f4;
        int i4 = 0;
        if (str == null || str.length() == 0) {
            this.f3308f0 = 0.0f;
            return;
        }
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i5 = -1;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            i5 = substring.equalsIgnoreCase("W") ? 0 : substring.equalsIgnoreCase("H") ? 1 : -1;
            r3 = indexOf + 1;
        }
        int indexOf2 = str.indexOf(58);
        if (indexOf2 < 0 || indexOf2 >= length - 1) {
            String substring2 = str.substring(r3);
            if (substring2.length() > 0) {
                f4 = Float.parseFloat(substring2);
            }
            f4 = i4;
        } else {
            String substring3 = str.substring(r3, indexOf2);
            String substring4 = str.substring(indexOf2 + 1);
            if (substring3.length() > 0 && substring4.length() > 0) {
                float parseFloat = Float.parseFloat(substring3);
                float parseFloat2 = Float.parseFloat(substring4);
                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                    f4 = i5 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                }
            }
            f4 = i4;
        }
        i4 = (f4 > i4 ? 1 : (f4 == i4 ? 0 : -1));
        if (i4 > 0) {
            this.f3308f0 = f4;
            this.f3310g0 = i5;
        }
    }

    public int J() {
        return this.f3328p0;
    }

    public void J0(int i4) {
        if (this.L) {
            int i5 = i4 - this.f3324n0;
            int i6 = this.f3306e0 + i5;
            this.f3314i0 = i5;
            this.R.t(i5);
            this.T.t(i6);
            this.U.t(i4);
            this.f3329q = true;
        }
    }

    public int K() {
        return this.f3326o0;
    }

    public void K0(int i4, int i5) {
        if (this.f3327p) {
            return;
        }
        this.Q.t(i4);
        this.S.t(i5);
        this.f3312h0 = i4;
        this.f3304d0 = i5 - i4;
        this.f3327p = true;
    }

    public ConstraintWidget L(int i4) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i4 != 0) {
            if (i4 == 1 && (constraintAnchor2 = (constraintAnchor = this.T).f3284f) != null && constraintAnchor2.f3284f == constraintAnchor) {
                return constraintAnchor2.f3282d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.S;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3284f;
        if (constraintAnchor4 == null || constraintAnchor4.f3284f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f3282d;
    }

    public void L0(int i4) {
        this.Q.t(i4);
        this.f3312h0 = i4;
    }

    public ConstraintWidget M() {
        return this.f3302c0;
    }

    public void M0(int i4) {
        this.R.t(i4);
        this.f3314i0 = i4;
    }

    public ConstraintWidget N(int i4) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i4 != 0) {
            if (i4 == 1 && (constraintAnchor2 = (constraintAnchor = this.R).f3284f) != null && constraintAnchor2.f3284f == constraintAnchor) {
                return constraintAnchor2.f3282d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.Q;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3284f;
        if (constraintAnchor4 == null || constraintAnchor4.f3284f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f3282d;
    }

    public void N0(int i4, int i5) {
        if (this.f3329q) {
            return;
        }
        this.R.t(i4);
        this.T.t(i5);
        this.f3314i0 = i4;
        this.f3306e0 = i5 - i4;
        if (this.L) {
            this.U.t(i4 + this.f3324n0);
        }
        this.f3329q = true;
    }

    public int O() {
        return Z() + this.f3304d0;
    }

    public void O0(int i4, int i5, int i6, int i7) {
        int i8;
        int i9;
        int i10 = i6 - i4;
        int i11 = i7 - i5;
        this.f3312h0 = i4;
        this.f3314i0 = i5;
        if (this.f3337u0 == 8) {
            this.f3304d0 = 0;
            this.f3306e0 = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.f3300b0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i10 < (i9 = this.f3304d0)) {
            i10 = i9;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i11 < (i8 = this.f3306e0)) {
            i11 = i8;
        }
        this.f3304d0 = i10;
        this.f3306e0 = i11;
        int i12 = this.f3328p0;
        if (i11 < i12) {
            this.f3306e0 = i12;
        }
        int i13 = this.f3326o0;
        if (i10 < i13) {
            this.f3304d0 = i13;
        }
        int i14 = this.A;
        if (i14 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f3304d0 = Math.min(this.f3304d0, i14);
        }
        int i15 = this.D;
        if (i15 > 0 && this.f3300b0[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f3306e0 = Math.min(this.f3306e0, i15);
        }
        int i16 = this.f3304d0;
        if (i10 != i16) {
            this.f3319l = i16;
        }
        int i17 = this.f3306e0;
        if (i11 != i17) {
            this.f3321m = i17;
        }
    }

    public WidgetRun P(int i4) {
        if (i4 == 0) {
            return this.f3305e;
        }
        if (i4 == 1) {
            return this.f3307f;
        }
        return null;
    }

    public void P0(boolean z4) {
        this.L = z4;
    }

    public void Q(StringBuilder sb) {
        sb.append("  " + this.f3325o + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.f3304d0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.f3306e0);
        sb.append("\n");
        sb.append("    actualLeft:" + this.f3312h0);
        sb.append("\n");
        sb.append("    actualTop:" + this.f3314i0);
        sb.append("\n");
        S(sb, "left", this.Q);
        S(sb, "top", this.R);
        S(sb, "right", this.S);
        S(sb, "bottom", this.T);
        S(sb, "baseline", this.U);
        S(sb, "centerX", this.V);
        S(sb, "centerY", this.W);
        R(sb, "    width", this.f3304d0, this.f3326o0, this.J[0], this.f3319l, this.f3346z, this.f3340w, this.B, this.f3300b0[0], this.N0[0]);
        R(sb, "    height", this.f3306e0, this.f3328p0, this.J[1], this.f3321m, this.C, this.f3342x, this.E, this.f3300b0[1], this.N0[1]);
        D0(sb, "    dimensionRatio", this.f3308f0, this.f3310g0);
        A0(sb, "    horizontalBias", this.f3330q0, U0);
        A0(sb, "    verticalBias", this.r0, U0);
        B0(sb, "    horizontalChainStyle", this.J0, 0);
        B0(sb, "    verticalChainStyle", this.K0, 0);
        sb.append("  }");
    }

    public void Q0(int i4) {
        this.f3306e0 = i4;
        int i5 = this.f3328p0;
        if (i4 < i5) {
            this.f3306e0 = i5;
        }
    }

    public void R0(float f4) {
        this.f3330q0 = f4;
    }

    public void S0(int i4) {
        this.J0 = i4;
    }

    public float T() {
        return this.r0;
    }

    public void T0(int i4, int i5) {
        this.f3312h0 = i4;
        int i6 = i5 - i4;
        this.f3304d0 = i6;
        int i7 = this.f3326o0;
        if (i6 < i7) {
            this.f3304d0 = i7;
        }
    }

    public int U() {
        return this.K0;
    }

    public void U0(DimensionBehaviour dimensionBehaviour) {
        this.f3300b0[0] = dimensionBehaviour;
    }

    public DimensionBehaviour V() {
        return this.f3300b0[1];
    }

    public void V0(int i4, int i5, int i6, float f4) {
        this.f3340w = i4;
        this.f3346z = i5;
        if (i6 == Integer.MAX_VALUE) {
            i6 = 0;
        }
        this.A = i6;
        this.B = f4;
        if (f4 <= 0.0f || f4 >= 1.0f || i4 != 0) {
            return;
        }
        this.f3340w = 2;
    }

    public int W() {
        int i4 = this.Q != null ? this.R.f3285g : 0;
        return this.S != null ? i4 + this.T.f3285g : i4;
    }

    public void W0(float f4) {
        this.N0[0] = f4;
    }

    public int X() {
        return this.f3337u0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void X0(int i4, boolean z4) {
        this.f3298a0[i4] = z4;
    }

    public int Y() {
        if (this.f3337u0 == 8) {
            return 0;
        }
        return this.f3304d0;
    }

    public void Y0(boolean z4) {
        this.M = z4;
    }

    public int Z() {
        ConstraintWidget constraintWidget = this.f3302c0;
        return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.f3312h0 : ((d) constraintWidget).f3448c1 + this.f3312h0;
    }

    public void Z0(boolean z4) {
        this.N = z4;
    }

    public int a0() {
        ConstraintWidget constraintWidget = this.f3302c0;
        return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.f3314i0 : ((d) constraintWidget).f3449d1 + this.f3314i0;
    }

    public void a1(int i4, int i5) {
        this.O = i4;
        this.P = i5;
        d1(false);
    }

    public boolean b0() {
        return this.L;
    }

    public void b1(int i4) {
        this.J[1] = i4;
    }

    public boolean c0(int i4) {
        if (i4 == 0) {
            return (this.Q.f3284f != null ? 1 : 0) + (this.S.f3284f != null ? 1 : 0) < 2;
        }
        return ((this.R.f3284f != null ? 1 : 0) + (this.T.f3284f != null ? 1 : 0)) + (this.U.f3284f != null ? 1 : 0) < 2;
    }

    public void c1(int i4) {
        this.J[0] = i4;
    }

    public boolean d0() {
        int size = this.Z.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((ConstraintAnchor) this.Z.get(i4)).m()) {
                return true;
            }
        }
        return false;
    }

    public void d1(boolean z4) {
        this.f3313i = z4;
    }

    public void e(d dVar, androidx.constraintlayout.core.d dVar2, HashSet hashSet, int i4, boolean z4) {
        if (z4) {
            if (!hashSet.contains(this)) {
                return;
            }
            g.a(dVar, dVar2, this);
            hashSet.remove(this);
            g(dVar2, dVar.Z1(64));
        }
        if (i4 == 0) {
            HashSet d3 = this.Q.d();
            if (d3 != null) {
                Iterator it = d3.iterator();
                while (it.hasNext()) {
                    ((ConstraintAnchor) it.next()).f3282d.e(dVar, dVar2, hashSet, i4, true);
                }
            }
            HashSet d4 = this.S.d();
            if (d4 != null) {
                Iterator it2 = d4.iterator();
                while (it2.hasNext()) {
                    ((ConstraintAnchor) it2.next()).f3282d.e(dVar, dVar2, hashSet, i4, true);
                }
                return;
            }
            return;
        }
        HashSet d5 = this.R.d();
        if (d5 != null) {
            Iterator it3 = d5.iterator();
            while (it3.hasNext()) {
                ((ConstraintAnchor) it3.next()).f3282d.e(dVar, dVar2, hashSet, i4, true);
            }
        }
        HashSet d6 = this.T.d();
        if (d6 != null) {
            Iterator it4 = d6.iterator();
            while (it4.hasNext()) {
                ((ConstraintAnchor) it4.next()).f3282d.e(dVar, dVar2, hashSet, i4, true);
            }
        }
        HashSet d7 = this.U.d();
        if (d7 != null) {
            Iterator it5 = d7.iterator();
            while (it5.hasNext()) {
                ((ConstraintAnchor) it5.next()).f3282d.e(dVar, dVar2, hashSet, i4, true);
            }
        }
    }

    public boolean e0() {
        return (this.f3319l == -1 && this.f3321m == -1) ? false : true;
    }

    public void e1(int i4) {
        if (i4 < 0) {
            this.f3328p0 = 0;
        } else {
            this.f3328p0 = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return (this instanceof i) || (this instanceof f);
    }

    public boolean f0(int i4, int i5) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i4 == 0) {
            ConstraintAnchor constraintAnchor3 = this.Q.f3284f;
            return constraintAnchor3 != null && constraintAnchor3.n() && (constraintAnchor2 = this.S.f3284f) != null && constraintAnchor2.n() && (this.S.f3284f.e() - this.S.f()) - (this.Q.f3284f.e() + this.Q.f()) >= i5;
        }
        ConstraintAnchor constraintAnchor4 = this.R.f3284f;
        return constraintAnchor4 != null && constraintAnchor4.n() && (constraintAnchor = this.T.f3284f) != null && constraintAnchor.n() && (this.T.f3284f.e() - this.T.f()) - (this.R.f3284f.e() + this.R.f()) >= i5;
        return false;
    }

    public void f1(int i4) {
        if (i4 < 0) {
            this.f3326o0 = 0;
        } else {
            this.f3326o0 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(androidx.constraintlayout.core.d r54, boolean r55) {
        /*
            Method dump skipped, instructions count: 1508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.g(androidx.constraintlayout.core.d, boolean):void");
    }

    public void g0(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i4, int i5) {
        q(type).b(constraintWidget.q(type2), i4, i5, true);
    }

    public void g1(int i4, int i5) {
        this.f3312h0 = i4;
        this.f3314i0 = i5;
    }

    public boolean h() {
        return this.f3337u0 != 8;
    }

    public void h1(ConstraintWidget constraintWidget) {
        this.f3302c0 = constraintWidget;
    }

    public boolean i0() {
        return this.f3331r;
    }

    public void i1(float f4) {
        this.r0 = f4;
    }

    public void j(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        k(type, constraintWidget, type2, 0);
    }

    public boolean j0(int i4) {
        return this.f3298a0[i4];
    }

    public void j1(int i4) {
        this.K0 = i4;
    }

    public void k(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i4) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z4;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 != type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                if (type2 == type6 || type2 == ConstraintAnchor.Type.RIGHT) {
                    k(type6, constraintWidget, type2, 0);
                    k(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                    q(type5).a(constraintWidget.q(type2), 0);
                    return;
                }
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.TOP;
                if (type2 == type7 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    k(type7, constraintWidget, type2, 0);
                    k(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    q(type5).a(constraintWidget.q(type2), 0);
                    return;
                }
                return;
            }
            ConstraintAnchor.Type type8 = ConstraintAnchor.Type.LEFT;
            ConstraintAnchor q4 = q(type8);
            ConstraintAnchor.Type type9 = ConstraintAnchor.Type.RIGHT;
            ConstraintAnchor q5 = q(type9);
            ConstraintAnchor.Type type10 = ConstraintAnchor.Type.TOP;
            ConstraintAnchor q6 = q(type10);
            ConstraintAnchor.Type type11 = ConstraintAnchor.Type.BOTTOM;
            ConstraintAnchor q7 = q(type11);
            boolean z5 = true;
            if ((q4 == null || !q4.o()) && (q5 == null || !q5.o())) {
                k(type8, constraintWidget, type8, 0);
                k(type9, constraintWidget, type9, 0);
                z4 = true;
            } else {
                z4 = false;
            }
            if ((q6 == null || !q6.o()) && (q7 == null || !q7.o())) {
                k(type10, constraintWidget, type10, 0);
                k(type11, constraintWidget, type11, 0);
            } else {
                z5 = false;
            }
            if (z4 && z5) {
                q(type5).a(constraintWidget.q(type5), 0);
                return;
            }
            if (z4) {
                ConstraintAnchor.Type type12 = ConstraintAnchor.Type.CENTER_X;
                q(type12).a(constraintWidget.q(type12), 0);
                return;
            } else {
                if (z5) {
                    ConstraintAnchor.Type type13 = ConstraintAnchor.Type.CENTER_Y;
                    q(type13).a(constraintWidget.q(type13), 0);
                    return;
                }
                return;
            }
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor q8 = q(type4);
            ConstraintAnchor q9 = constraintWidget.q(type2);
            ConstraintAnchor q10 = q(ConstraintAnchor.Type.RIGHT);
            q8.a(q9, 0);
            q10.a(q9, 0);
            q(type14).a(q9, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor q11 = constraintWidget.q(type2);
            q(type3).a(q11, 0);
            q(ConstraintAnchor.Type.BOTTOM).a(q11, 0);
            q(type15).a(q11, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            q(type16).a(constraintWidget.q(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            q(type17).a(constraintWidget.q(type17), 0);
            q(type14).a(constraintWidget.q(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            q(type18).a(constraintWidget.q(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            q(type19).a(constraintWidget.q(type19), 0);
            q(type15).a(constraintWidget.q(type2), 0);
            return;
        }
        ConstraintAnchor q12 = q(type);
        ConstraintAnchor q13 = constraintWidget.q(type2);
        if (q12.p(q13)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor q14 = q(ConstraintAnchor.Type.TOP);
                ConstraintAnchor q15 = q(ConstraintAnchor.Type.BOTTOM);
                if (q14 != null) {
                    q14.q();
                }
                if (q15 != null) {
                    q15.q();
                }
            } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                ConstraintAnchor q16 = q(type20);
                if (q16 != null) {
                    q16.q();
                }
                ConstraintAnchor q17 = q(type5);
                if (q17.j() != q13) {
                    q17.q();
                }
                ConstraintAnchor g4 = q(type).g();
                ConstraintAnchor q18 = q(type15);
                if (q18.o()) {
                    g4.q();
                    q18.q();
                }
            } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor q19 = q(type5);
                if (q19.j() != q13) {
                    q19.q();
                }
                ConstraintAnchor g5 = q(type).g();
                ConstraintAnchor q20 = q(type14);
                if (q20.o()) {
                    g5.q();
                    q20.q();
                }
            }
            q12.a(q13, i4);
        }
    }

    public boolean k0() {
        ConstraintAnchor constraintAnchor = this.Q;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3284f;
        if (constraintAnchor2 != null && constraintAnchor2.f3284f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.S;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3284f;
        return constraintAnchor4 != null && constraintAnchor4.f3284f == constraintAnchor3;
    }

    public void k1(int i4, int i5) {
        this.f3314i0 = i4;
        int i6 = i5 - i4;
        this.f3306e0 = i6;
        int i7 = this.f3328p0;
        if (i6 < i7) {
            this.f3306e0 = i7;
        }
    }

    public void l(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i4) {
        if (constraintAnchor.h() == this) {
            k(constraintAnchor.k(), constraintAnchor2.h(), constraintAnchor2.k(), i4);
        }
    }

    public boolean l0() {
        return this.M;
    }

    public void l1(DimensionBehaviour dimensionBehaviour) {
        this.f3300b0[1] = dimensionBehaviour;
    }

    public void m(ConstraintWidget constraintWidget, float f4, int i4) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        g0(type, constraintWidget, type, i4, 0);
        this.K = f4;
    }

    public boolean m0() {
        ConstraintAnchor constraintAnchor = this.R;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3284f;
        if (constraintAnchor2 != null && constraintAnchor2.f3284f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.T;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3284f;
        return constraintAnchor4 != null && constraintAnchor4.f3284f == constraintAnchor3;
    }

    public void m1(int i4, int i5, int i6, float f4) {
        this.f3342x = i4;
        this.C = i5;
        if (i6 == Integer.MAX_VALUE) {
            i6 = 0;
        }
        this.D = i6;
        this.E = f4;
        if (f4 <= 0.0f || f4 >= 1.0f || i4 != 0) {
            return;
        }
        this.f3342x = 2;
    }

    public void n(ConstraintWidget constraintWidget, HashMap hashMap) {
        this.f3334t = constraintWidget.f3334t;
        this.f3336u = constraintWidget.f3336u;
        this.f3340w = constraintWidget.f3340w;
        this.f3342x = constraintWidget.f3342x;
        int[] iArr = this.f3344y;
        int[] iArr2 = constraintWidget.f3344y;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f3346z = constraintWidget.f3346z;
        this.A = constraintWidget.A;
        this.C = constraintWidget.C;
        this.D = constraintWidget.D;
        this.E = constraintWidget.E;
        this.F = constraintWidget.F;
        this.G = constraintWidget.G;
        this.H = constraintWidget.H;
        this.I = constraintWidget.I;
        int[] iArr3 = constraintWidget.J;
        this.J = Arrays.copyOf(iArr3, iArr3.length);
        this.K = constraintWidget.K;
        this.L = constraintWidget.L;
        this.M = constraintWidget.M;
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.X.q();
        this.f3300b0 = (DimensionBehaviour[]) Arrays.copyOf(this.f3300b0, 2);
        this.f3302c0 = this.f3302c0 == null ? null : (ConstraintWidget) hashMap.get(constraintWidget.f3302c0);
        this.f3304d0 = constraintWidget.f3304d0;
        this.f3306e0 = constraintWidget.f3306e0;
        this.f3308f0 = constraintWidget.f3308f0;
        this.f3310g0 = constraintWidget.f3310g0;
        this.f3312h0 = constraintWidget.f3312h0;
        this.f3314i0 = constraintWidget.f3314i0;
        this.f3316j0 = constraintWidget.f3316j0;
        this.f3318k0 = constraintWidget.f3318k0;
        this.f3320l0 = constraintWidget.f3320l0;
        this.f3322m0 = constraintWidget.f3322m0;
        this.f3324n0 = constraintWidget.f3324n0;
        this.f3326o0 = constraintWidget.f3326o0;
        this.f3328p0 = constraintWidget.f3328p0;
        this.f3330q0 = constraintWidget.f3330q0;
        this.r0 = constraintWidget.r0;
        this.f3333s0 = constraintWidget.f3333s0;
        this.f3335t0 = constraintWidget.f3335t0;
        this.f3337u0 = constraintWidget.f3337u0;
        this.f3339v0 = constraintWidget.f3339v0;
        this.f3341w0 = constraintWidget.f3341w0;
        this.f3343x0 = constraintWidget.f3343x0;
        this.f3345y0 = constraintWidget.f3345y0;
        this.f3347z0 = constraintWidget.f3347z0;
        this.A0 = constraintWidget.A0;
        this.B0 = constraintWidget.B0;
        this.C0 = constraintWidget.C0;
        this.D0 = constraintWidget.D0;
        this.E0 = constraintWidget.E0;
        this.F0 = constraintWidget.F0;
        this.G0 = constraintWidget.G0;
        this.H0 = constraintWidget.H0;
        this.J0 = constraintWidget.J0;
        this.K0 = constraintWidget.K0;
        this.L0 = constraintWidget.L0;
        this.M0 = constraintWidget.M0;
        float[] fArr = this.N0;
        float[] fArr2 = constraintWidget.N0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.O0;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.O0;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.P0;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.P0;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.Q0;
        this.Q0 = constraintWidget2 == null ? null : (ConstraintWidget) hashMap.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.R0;
        this.R0 = constraintWidget3 != null ? (ConstraintWidget) hashMap.get(constraintWidget3) : null;
    }

    public boolean n0() {
        return this.N;
    }

    public void n1(float f4) {
        this.N0[1] = f4;
    }

    public void o(androidx.constraintlayout.core.d dVar) {
        dVar.q(this.Q);
        dVar.q(this.R);
        dVar.q(this.S);
        dVar.q(this.T);
        if (this.f3324n0 > 0) {
            dVar.q(this.U);
        }
    }

    public boolean o0() {
        return this.f3313i && this.f3337u0 != 8;
    }

    public void o1(int i4) {
        this.f3337u0 = i4;
    }

    public void p() {
        if (this.f3305e == null) {
            this.f3305e = new j(this);
        }
        if (this.f3307f == null) {
            this.f3307f = new l(this);
        }
    }

    public boolean p0() {
        return this.f3327p || (this.Q.n() && this.S.n());
    }

    public void p1(int i4) {
        this.f3304d0 = i4;
        int i5 = this.f3326o0;
        if (i4 < i5) {
            this.f3304d0 = i5;
        }
    }

    public ConstraintAnchor q(ConstraintAnchor.Type type) {
        switch (a.a[type.ordinal()]) {
            case 1:
                return this.Q;
            case 2:
                return this.R;
            case 3:
                return this.S;
            case 4:
                return this.T;
            case 5:
                return this.U;
            case 6:
                return this.X;
            case 7:
                return this.V;
            case 8:
                return this.W;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public boolean q0() {
        return this.f3329q || (this.R.n() && this.T.n());
    }

    public void q1(int i4) {
        if (i4 < 0 || i4 > 3) {
            return;
        }
        this.f3338v = i4;
    }

    public int r() {
        return this.f3324n0;
    }

    public boolean r0() {
        return this.f3332s;
    }

    public void r1(int i4) {
        this.f3312h0 = i4;
    }

    public float s(int i4) {
        if (i4 == 0) {
            return this.f3330q0;
        }
        if (i4 == 1) {
            return this.r0;
        }
        return -1.0f;
    }

    public void s0() {
        this.f3331r = true;
    }

    public void s1(int i4) {
        this.f3314i0 = i4;
    }

    public int t() {
        return a0() + this.f3306e0;
    }

    public void t0() {
        this.f3332s = true;
    }

    public void t1(boolean z4, boolean z5, boolean z6, boolean z7) {
        if (this.H == -1) {
            if (z6 && !z7) {
                this.H = 0;
            } else if (!z6 && z7) {
                this.H = 1;
                if (this.f3310g0 == -1) {
                    this.I = 1.0f / this.I;
                }
            }
        }
        if (this.H == 0 && (!this.R.o() || !this.T.o())) {
            this.H = 1;
        } else if (this.H == 1 && (!this.Q.o() || !this.S.o())) {
            this.H = 0;
        }
        if (this.H == -1 && (!this.R.o() || !this.T.o() || !this.Q.o() || !this.S.o())) {
            if (this.R.o() && this.T.o()) {
                this.H = 0;
            } else if (this.Q.o() && this.S.o()) {
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
        if (this.H == -1) {
            int i4 = this.f3346z;
            if (i4 > 0 && this.C == 0) {
                this.H = 0;
            } else {
                if (i4 != 0 || this.C <= 0) {
                    return;
                }
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f3343x0 != null) {
            str = "type: " + this.f3343x0 + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f3341w0 != null) {
            str2 = "id: " + this.f3341w0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f3312h0);
        sb.append(", ");
        sb.append(this.f3314i0);
        sb.append(") - (");
        sb.append(this.f3304d0);
        sb.append(" x ");
        sb.append(this.f3306e0);
        sb.append(")");
        return sb.toString();
    }

    public Object u() {
        return this.f3333s0;
    }

    public boolean u0() {
        DimensionBehaviour[] dimensionBehaviourArr = this.f3300b0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    public void u1(boolean z4, boolean z5) {
        int i4;
        int i5;
        boolean k4 = z4 & this.f3305e.k();
        boolean k5 = z5 & this.f3307f.k();
        j jVar = this.f3305e;
        int i6 = jVar.f3380h.f3359g;
        l lVar = this.f3307f;
        int i7 = lVar.f3380h.f3359g;
        int i8 = jVar.f3381i.f3359g;
        int i9 = lVar.f3381i.f3359g;
        int i10 = i9 - i7;
        if (i8 - i6 < 0 || i10 < 0 || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE || i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE) {
            i8 = 0;
            i6 = 0;
            i9 = 0;
            i7 = 0;
        }
        int i11 = i8 - i6;
        int i12 = i9 - i7;
        if (k4) {
            this.f3312h0 = i6;
        }
        if (k5) {
            this.f3314i0 = i7;
        }
        if (this.f3337u0 == 8) {
            this.f3304d0 = 0;
            this.f3306e0 = 0;
            return;
        }
        if (k4) {
            if (this.f3300b0[0] == DimensionBehaviour.FIXED && i11 < (i5 = this.f3304d0)) {
                i11 = i5;
            }
            this.f3304d0 = i11;
            int i13 = this.f3326o0;
            if (i11 < i13) {
                this.f3304d0 = i13;
            }
        }
        if (k5) {
            if (this.f3300b0[1] == DimensionBehaviour.FIXED && i12 < (i4 = this.f3306e0)) {
                i12 = i4;
            }
            this.f3306e0 = i12;
            int i14 = this.f3328p0;
            if (i12 < i14) {
                this.f3306e0 = i14;
            }
        }
    }

    public String v() {
        return this.f3341w0;
    }

    public void v0() {
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.X.q();
        this.f3302c0 = null;
        this.K = Float.NaN;
        this.f3304d0 = 0;
        this.f3306e0 = 0;
        this.f3308f0 = 0.0f;
        this.f3310g0 = -1;
        this.f3312h0 = 0;
        this.f3314i0 = 0;
        this.f3320l0 = 0;
        this.f3322m0 = 0;
        this.f3324n0 = 0;
        this.f3326o0 = 0;
        this.f3328p0 = 0;
        float f4 = U0;
        this.f3330q0 = f4;
        this.r0 = f4;
        DimensionBehaviour[] dimensionBehaviourArr = this.f3300b0;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.f3333s0 = null;
        this.f3335t0 = 0;
        this.f3337u0 = 0;
        this.f3343x0 = null;
        this.G0 = false;
        this.H0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.L0 = false;
        this.M0 = false;
        float[] fArr = this.N0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f3334t = -1;
        this.f3336u = -1;
        int[] iArr = this.J;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f3340w = 0;
        this.f3342x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.f3346z = 0;
        this.C = 0;
        this.f3311h = false;
        this.H = -1;
        this.I = 1.0f;
        this.I0 = false;
        boolean[] zArr = this.f3309g;
        zArr[0] = true;
        zArr[1] = true;
        this.N = false;
        boolean[] zArr2 = this.f3298a0;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f3313i = true;
        int[] iArr2 = this.f3344y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f3319l = -1;
        this.f3321m = -1;
    }

    public void v1(androidx.constraintlayout.core.d dVar, boolean z4) {
        l lVar;
        j jVar;
        int y4 = dVar.y(this.Q);
        int y5 = dVar.y(this.R);
        int y7 = dVar.y(this.S);
        int y8 = dVar.y(this.T);
        if (z4 && (jVar = this.f3305e) != null) {
            DependencyNode dependencyNode = jVar.f3380h;
            if (dependencyNode.f3362j) {
                DependencyNode dependencyNode2 = jVar.f3381i;
                if (dependencyNode2.f3362j) {
                    y4 = dependencyNode.f3359g;
                    y7 = dependencyNode2.f3359g;
                }
            }
        }
        if (z4 && (lVar = this.f3307f) != null) {
            DependencyNode dependencyNode3 = lVar.f3380h;
            if (dependencyNode3.f3362j) {
                DependencyNode dependencyNode4 = lVar.f3381i;
                if (dependencyNode4.f3362j) {
                    y5 = dependencyNode3.f3359g;
                    y8 = dependencyNode4.f3359g;
                }
            }
        }
        int i4 = y8 - y5;
        if (y7 - y4 < 0 || i4 < 0 || y4 == Integer.MIN_VALUE || y4 == Integer.MAX_VALUE || y5 == Integer.MIN_VALUE || y5 == Integer.MAX_VALUE || y7 == Integer.MIN_VALUE || y7 == Integer.MAX_VALUE || y8 == Integer.MIN_VALUE || y8 == Integer.MAX_VALUE) {
            y4 = 0;
            y8 = 0;
            y5 = 0;
            y7 = 0;
        }
        O0(y4, y5, y7, y8);
    }

    public DimensionBehaviour w(int i4) {
        if (i4 == 0) {
            return C();
        }
        if (i4 == 1) {
            return V();
        }
        return null;
    }

    public void w0() {
        x0();
        i1(U0);
        R0(U0);
    }

    public float x() {
        return this.f3308f0;
    }

    public void x0() {
        ConstraintWidget M = M();
        if (M != null && (M instanceof d) && ((d) M()).R1()) {
            return;
        }
        int size = this.Z.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((ConstraintAnchor) this.Z.get(i4)).q();
        }
    }

    public int y() {
        return this.f3310g0;
    }

    public void y0() {
        this.f3327p = false;
        this.f3329q = false;
        this.f3331r = false;
        this.f3332s = false;
        int size = this.Z.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((ConstraintAnchor) this.Z.get(i4)).r();
        }
    }

    public int z() {
        if (this.f3337u0 == 8) {
            return 0;
        }
        return this.f3306e0;
    }

    public void z0(androidx.constraintlayout.core.c cVar) {
        this.Q.s(cVar);
        this.R.s(cVar);
        this.S.s(cVar);
        this.T.s(cVar);
        this.U.s(cVar);
        this.X.s(cVar);
        this.V.s(cVar);
        this.W.s(cVar);
    }
}
