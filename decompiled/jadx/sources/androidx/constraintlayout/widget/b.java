package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class b {

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f4161i = {0, 4, 8};

    /* renamed from: j, reason: collision with root package name */
    private static SparseIntArray f4162j = new SparseIntArray();

    /* renamed from: k, reason: collision with root package name */
    private static SparseIntArray f4163k = new SparseIntArray();
    private boolean a;

    /* renamed from: b, reason: collision with root package name */
    public String f4164b;

    /* renamed from: c, reason: collision with root package name */
    public String f4165c = "";

    /* renamed from: d, reason: collision with root package name */
    private String[] f4166d = new String[0];

    /* renamed from: e, reason: collision with root package name */
    public int f4167e = 0;

    /* renamed from: f, reason: collision with root package name */
    private HashMap f4168f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private boolean f4169g = true;

    /* renamed from: h, reason: collision with root package name */
    private HashMap f4170h = new HashMap();

    /* loaded from: classes.dex */
    public static class a {
        int a;

        /* renamed from: b, reason: collision with root package name */
        String f4171b;

        /* renamed from: c, reason: collision with root package name */
        public final d f4172c = new d();

        /* renamed from: d, reason: collision with root package name */
        public final c f4173d = new c();

        /* renamed from: e, reason: collision with root package name */
        public final C0015b f4174e = new C0015b();

        /* renamed from: f, reason: collision with root package name */
        public final e f4175f = new e();

        /* renamed from: g, reason: collision with root package name */
        public HashMap f4176g = new HashMap();

        /* renamed from: h, reason: collision with root package name */
        C0014a f4177h;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.constraintlayout.widget.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0014a {
            int[] a = new int[10];

            /* renamed from: b, reason: collision with root package name */
            int[] f4178b = new int[10];

            /* renamed from: c, reason: collision with root package name */
            int f4179c = 0;

            /* renamed from: d, reason: collision with root package name */
            int[] f4180d = new int[10];

            /* renamed from: e, reason: collision with root package name */
            float[] f4181e = new float[10];

            /* renamed from: f, reason: collision with root package name */
            int f4182f = 0;

            /* renamed from: g, reason: collision with root package name */
            int[] f4183g = new int[5];

            /* renamed from: h, reason: collision with root package name */
            String[] f4184h = new String[5];

            /* renamed from: i, reason: collision with root package name */
            int f4185i = 0;

            /* renamed from: j, reason: collision with root package name */
            int[] f4186j = new int[4];

            /* renamed from: k, reason: collision with root package name */
            boolean[] f4187k = new boolean[4];

            /* renamed from: l, reason: collision with root package name */
            int f4188l = 0;

            C0014a() {
            }

            void a(int i4, float f4) {
                int i5 = this.f4182f;
                int[] iArr = this.f4180d;
                if (i5 >= iArr.length) {
                    this.f4180d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f4181e;
                    this.f4181e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f4180d;
                int i6 = this.f4182f;
                iArr2[i6] = i4;
                float[] fArr2 = this.f4181e;
                this.f4182f = i6 + 1;
                fArr2[i6] = f4;
            }

            void b(int i4, int i5) {
                int i6 = this.f4179c;
                int[] iArr = this.a;
                if (i6 >= iArr.length) {
                    this.a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f4178b;
                    this.f4178b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.a;
                int i7 = this.f4179c;
                iArr3[i7] = i4;
                int[] iArr4 = this.f4178b;
                this.f4179c = i7 + 1;
                iArr4[i7] = i5;
            }

            void c(int i4, String str) {
                int i5 = this.f4185i;
                int[] iArr = this.f4183g;
                if (i5 >= iArr.length) {
                    this.f4183g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f4184h;
                    this.f4184h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f4183g;
                int i6 = this.f4185i;
                iArr2[i6] = i4;
                String[] strArr2 = this.f4184h;
                this.f4185i = i6 + 1;
                strArr2[i6] = str;
            }

            void d(int i4, boolean z4) {
                int i5 = this.f4188l;
                int[] iArr = this.f4186j;
                if (i5 >= iArr.length) {
                    this.f4186j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f4187k;
                    this.f4187k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f4186j;
                int i6 = this.f4188l;
                iArr2[i6] = i4;
                boolean[] zArr2 = this.f4187k;
                this.f4188l = i6 + 1;
                zArr2[i6] = z4;
            }

            void e(a aVar) {
                for (int i4 = 0; i4 < this.f4179c; i4++) {
                    b.M(aVar, this.a[i4], this.f4178b[i4]);
                }
                for (int i5 = 0; i5 < this.f4182f; i5++) {
                    b.L(aVar, this.f4180d[i5], this.f4181e[i5]);
                }
                for (int i6 = 0; i6 < this.f4185i; i6++) {
                    b.N(aVar, this.f4183g[i6], this.f4184h[i6]);
                }
                for (int i7 = 0; i7 < this.f4188l; i7++) {
                    b.O(aVar, this.f4186j[i7], this.f4187k[i7]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i4, ConstraintLayout.LayoutParams layoutParams) {
            this.a = i4;
            C0015b c0015b = this.f4174e;
            c0015b.f4206j = layoutParams.f4087e;
            c0015b.f4208k = layoutParams.f4089f;
            c0015b.f4210l = layoutParams.f4091g;
            c0015b.f4212m = layoutParams.f4093h;
            c0015b.f4214n = layoutParams.f4095i;
            c0015b.f4216o = layoutParams.f4097j;
            c0015b.f4218p = layoutParams.f4099k;
            c0015b.f4220q = layoutParams.f4101l;
            c0015b.f4222r = layoutParams.f4103m;
            c0015b.f4223s = layoutParams.f4105n;
            c0015b.f4224t = layoutParams.f4107o;
            c0015b.f4225u = layoutParams.f4114s;
            c0015b.f4226v = layoutParams.f4116t;
            c0015b.f4227w = layoutParams.f4118u;
            c0015b.f4228x = layoutParams.f4120v;
            c0015b.f4229y = layoutParams.G;
            c0015b.f4230z = layoutParams.H;
            c0015b.A = layoutParams.I;
            c0015b.B = layoutParams.f4109p;
            c0015b.C = layoutParams.f4111q;
            c0015b.D = layoutParams.f4113r;
            c0015b.E = layoutParams.X;
            c0015b.F = layoutParams.Y;
            c0015b.G = layoutParams.Z;
            c0015b.f4202h = layoutParams.f4083c;
            c0015b.f4198f = layoutParams.a;
            c0015b.f4200g = layoutParams.f4081b;
            c0015b.f4194d = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            c0015b.f4196e = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            c0015b.H = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            c0015b.I = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            c0015b.J = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            c0015b.K = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            c0015b.N = layoutParams.D;
            c0015b.V = layoutParams.M;
            c0015b.W = layoutParams.L;
            c0015b.Y = layoutParams.O;
            c0015b.X = layoutParams.N;
            c0015b.f4215n0 = layoutParams.f4080a0;
            c0015b.f4217o0 = layoutParams.f4082b0;
            c0015b.Z = layoutParams.P;
            c0015b.f4189a0 = layoutParams.Q;
            c0015b.f4191b0 = layoutParams.T;
            c0015b.f4193c0 = layoutParams.U;
            c0015b.f4195d0 = layoutParams.R;
            c0015b.f4197e0 = layoutParams.S;
            c0015b.f4199f0 = layoutParams.V;
            c0015b.f4201g0 = layoutParams.W;
            c0015b.f4213m0 = layoutParams.f4084c0;
            c0015b.P = layoutParams.f4124x;
            c0015b.R = layoutParams.f4126z;
            c0015b.O = layoutParams.f4122w;
            c0015b.Q = layoutParams.f4125y;
            c0015b.T = layoutParams.A;
            c0015b.S = layoutParams.B;
            c0015b.U = layoutParams.C;
            c0015b.f4221q0 = layoutParams.f4086d0;
            c0015b.L = layoutParams.getMarginEnd();
            this.f4174e.M = layoutParams.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(int i4, Constraints.LayoutParams layoutParams) {
            g(i4, layoutParams);
            this.f4172c.f4247d = layoutParams.f4135x0;
            e eVar = this.f4175f;
            eVar.f4250b = layoutParams.A0;
            eVar.f4251c = layoutParams.B0;
            eVar.f4252d = layoutParams.C0;
            eVar.f4253e = layoutParams.D0;
            eVar.f4254f = layoutParams.E0;
            eVar.f4255g = layoutParams.F0;
            eVar.f4256h = layoutParams.G0;
            eVar.f4258j = layoutParams.H0;
            eVar.f4259k = layoutParams.I0;
            eVar.f4260l = layoutParams.J0;
            eVar.f4262n = layoutParams.f4137z0;
            eVar.f4261m = layoutParams.f4136y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(ConstraintHelper constraintHelper, int i4, Constraints.LayoutParams layoutParams) {
            h(i4, layoutParams);
            if (constraintHelper instanceof Barrier) {
                C0015b c0015b = this.f4174e;
                c0015b.f4207j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                c0015b.f4203h0 = barrier.getType();
                this.f4174e.f4209k0 = barrier.getReferencedIds();
                this.f4174e.f4205i0 = barrier.getMargin();
            }
        }

        public void d(a aVar) {
            C0014a c0014a = this.f4177h;
            if (c0014a != null) {
                c0014a.e(aVar);
            }
        }

        public void e(ConstraintLayout.LayoutParams layoutParams) {
            C0015b c0015b = this.f4174e;
            layoutParams.f4087e = c0015b.f4206j;
            layoutParams.f4089f = c0015b.f4208k;
            layoutParams.f4091g = c0015b.f4210l;
            layoutParams.f4093h = c0015b.f4212m;
            layoutParams.f4095i = c0015b.f4214n;
            layoutParams.f4097j = c0015b.f4216o;
            layoutParams.f4099k = c0015b.f4218p;
            layoutParams.f4101l = c0015b.f4220q;
            layoutParams.f4103m = c0015b.f4222r;
            layoutParams.f4105n = c0015b.f4223s;
            layoutParams.f4107o = c0015b.f4224t;
            layoutParams.f4114s = c0015b.f4225u;
            layoutParams.f4116t = c0015b.f4226v;
            layoutParams.f4118u = c0015b.f4227w;
            layoutParams.f4120v = c0015b.f4228x;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = c0015b.H;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = c0015b.I;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = c0015b.J;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = c0015b.K;
            layoutParams.A = c0015b.T;
            layoutParams.B = c0015b.S;
            layoutParams.f4124x = c0015b.P;
            layoutParams.f4126z = c0015b.R;
            layoutParams.G = c0015b.f4229y;
            layoutParams.H = c0015b.f4230z;
            layoutParams.f4109p = c0015b.B;
            layoutParams.f4111q = c0015b.C;
            layoutParams.f4113r = c0015b.D;
            layoutParams.I = c0015b.A;
            layoutParams.X = c0015b.E;
            layoutParams.Y = c0015b.F;
            layoutParams.M = c0015b.V;
            layoutParams.L = c0015b.W;
            layoutParams.O = c0015b.Y;
            layoutParams.N = c0015b.X;
            layoutParams.f4080a0 = c0015b.f4215n0;
            layoutParams.f4082b0 = c0015b.f4217o0;
            layoutParams.P = c0015b.Z;
            layoutParams.Q = c0015b.f4189a0;
            layoutParams.T = c0015b.f4191b0;
            layoutParams.U = c0015b.f4193c0;
            layoutParams.R = c0015b.f4195d0;
            layoutParams.S = c0015b.f4197e0;
            layoutParams.V = c0015b.f4199f0;
            layoutParams.W = c0015b.f4201g0;
            layoutParams.Z = c0015b.G;
            layoutParams.f4083c = c0015b.f4202h;
            layoutParams.a = c0015b.f4198f;
            layoutParams.f4081b = c0015b.f4200g;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = c0015b.f4194d;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = c0015b.f4196e;
            String str = c0015b.f4213m0;
            if (str != null) {
                layoutParams.f4084c0 = str;
            }
            layoutParams.f4086d0 = c0015b.f4221q0;
            layoutParams.setMarginStart(c0015b.M);
            layoutParams.setMarginEnd(this.f4174e.L);
            layoutParams.c();
        }

        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f4174e.a(this.f4174e);
            aVar.f4173d.a(this.f4173d);
            aVar.f4172c.a(this.f4172c);
            aVar.f4175f.a(this.f4175f);
            aVar.a = this.a;
            aVar.f4177h = this.f4177h;
            return aVar;
        }
    }

    /* renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0015b {
        private static SparseIntArray r0;

        /* renamed from: d, reason: collision with root package name */
        public int f4194d;

        /* renamed from: e, reason: collision with root package name */
        public int f4196e;

        /* renamed from: k0, reason: collision with root package name */
        public int[] f4209k0;

        /* renamed from: l0, reason: collision with root package name */
        public String f4211l0;

        /* renamed from: m0, reason: collision with root package name */
        public String f4213m0;
        public boolean a = false;

        /* renamed from: b, reason: collision with root package name */
        public boolean f4190b = false;

        /* renamed from: c, reason: collision with root package name */
        public boolean f4192c = false;

        /* renamed from: f, reason: collision with root package name */
        public int f4198f = -1;

        /* renamed from: g, reason: collision with root package name */
        public int f4200g = -1;

        /* renamed from: h, reason: collision with root package name */
        public float f4202h = -1.0f;

        /* renamed from: i, reason: collision with root package name */
        public boolean f4204i = true;

        /* renamed from: j, reason: collision with root package name */
        public int f4206j = -1;

        /* renamed from: k, reason: collision with root package name */
        public int f4208k = -1;

        /* renamed from: l, reason: collision with root package name */
        public int f4210l = -1;

        /* renamed from: m, reason: collision with root package name */
        public int f4212m = -1;

        /* renamed from: n, reason: collision with root package name */
        public int f4214n = -1;

        /* renamed from: o, reason: collision with root package name */
        public int f4216o = -1;

        /* renamed from: p, reason: collision with root package name */
        public int f4218p = -1;

        /* renamed from: q, reason: collision with root package name */
        public int f4220q = -1;

        /* renamed from: r, reason: collision with root package name */
        public int f4222r = -1;

        /* renamed from: s, reason: collision with root package name */
        public int f4223s = -1;

        /* renamed from: t, reason: collision with root package name */
        public int f4224t = -1;

        /* renamed from: u, reason: collision with root package name */
        public int f4225u = -1;

        /* renamed from: v, reason: collision with root package name */
        public int f4226v = -1;

        /* renamed from: w, reason: collision with root package name */
        public int f4227w = -1;

        /* renamed from: x, reason: collision with root package name */
        public int f4228x = -1;

        /* renamed from: y, reason: collision with root package name */
        public float f4229y = 0.5f;

        /* renamed from: z, reason: collision with root package name */
        public float f4230z = 0.5f;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = RecyclerView.UNDEFINED_DURATION;
        public int P = RecyclerView.UNDEFINED_DURATION;
        public int Q = RecyclerView.UNDEFINED_DURATION;
        public int R = RecyclerView.UNDEFINED_DURATION;
        public int S = RecyclerView.UNDEFINED_DURATION;
        public int T = RecyclerView.UNDEFINED_DURATION;
        public int U = RecyclerView.UNDEFINED_DURATION;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* renamed from: a0, reason: collision with root package name */
        public int f4189a0 = 0;

        /* renamed from: b0, reason: collision with root package name */
        public int f4191b0 = 0;

        /* renamed from: c0, reason: collision with root package name */
        public int f4193c0 = 0;

        /* renamed from: d0, reason: collision with root package name */
        public int f4195d0 = 0;

        /* renamed from: e0, reason: collision with root package name */
        public int f4197e0 = 0;

        /* renamed from: f0, reason: collision with root package name */
        public float f4199f0 = 1.0f;

        /* renamed from: g0, reason: collision with root package name */
        public float f4201g0 = 1.0f;

        /* renamed from: h0, reason: collision with root package name */
        public int f4203h0 = -1;

        /* renamed from: i0, reason: collision with root package name */
        public int f4205i0 = 0;

        /* renamed from: j0, reason: collision with root package name */
        public int f4207j0 = -1;

        /* renamed from: n0, reason: collision with root package name */
        public boolean f4215n0 = false;

        /* renamed from: o0, reason: collision with root package name */
        public boolean f4217o0 = false;

        /* renamed from: p0, reason: collision with root package name */
        public boolean f4219p0 = true;

        /* renamed from: q0, reason: collision with root package name */
        public int f4221q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            r0 = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.m8, 24);
            r0.append(androidx.constraintlayout.widget.e.n8, 25);
            r0.append(androidx.constraintlayout.widget.e.p8, 28);
            r0.append(androidx.constraintlayout.widget.e.q8, 29);
            r0.append(androidx.constraintlayout.widget.e.v8, 35);
            r0.append(androidx.constraintlayout.widget.e.u8, 34);
            r0.append(androidx.constraintlayout.widget.e.V7, 4);
            r0.append(androidx.constraintlayout.widget.e.U7, 3);
            r0.append(androidx.constraintlayout.widget.e.S7, 1);
            r0.append(androidx.constraintlayout.widget.e.D8, 6);
            r0.append(androidx.constraintlayout.widget.e.E8, 7);
            r0.append(androidx.constraintlayout.widget.e.c8, 17);
            r0.append(androidx.constraintlayout.widget.e.d8, 18);
            r0.append(androidx.constraintlayout.widget.e.e8, 19);
            SparseIntArray sparseIntArray2 = r0;
            int i4 = androidx.constraintlayout.widget.e.O7;
            sparseIntArray2.append(i4, 90);
            r0.append(androidx.constraintlayout.widget.e.A7, 26);
            r0.append(androidx.constraintlayout.widget.e.f4348r8, 31);
            r0.append(androidx.constraintlayout.widget.e.s8, 32);
            r0.append(androidx.constraintlayout.widget.e.b8, 10);
            r0.append(androidx.constraintlayout.widget.e.a8, 9);
            r0.append(androidx.constraintlayout.widget.e.H8, 13);
            r0.append(androidx.constraintlayout.widget.e.K8, 16);
            r0.append(androidx.constraintlayout.widget.e.I8, 14);
            r0.append(androidx.constraintlayout.widget.e.F8, 11);
            r0.append(androidx.constraintlayout.widget.e.J8, 15);
            r0.append(androidx.constraintlayout.widget.e.G8, 12);
            r0.append(androidx.constraintlayout.widget.e.y8, 38);
            r0.append(androidx.constraintlayout.widget.e.k8, 37);
            r0.append(androidx.constraintlayout.widget.e.j8, 39);
            r0.append(androidx.constraintlayout.widget.e.x8, 40);
            r0.append(androidx.constraintlayout.widget.e.i8, 20);
            r0.append(androidx.constraintlayout.widget.e.w8, 36);
            r0.append(androidx.constraintlayout.widget.e.Z7, 5);
            r0.append(androidx.constraintlayout.widget.e.l8, 91);
            r0.append(androidx.constraintlayout.widget.e.t8, 91);
            r0.append(androidx.constraintlayout.widget.e.o8, 91);
            r0.append(androidx.constraintlayout.widget.e.T7, 91);
            r0.append(androidx.constraintlayout.widget.e.R7, 91);
            r0.append(androidx.constraintlayout.widget.e.D7, 23);
            r0.append(androidx.constraintlayout.widget.e.F7, 27);
            r0.append(androidx.constraintlayout.widget.e.H7, 30);
            r0.append(androidx.constraintlayout.widget.e.I7, 8);
            r0.append(androidx.constraintlayout.widget.e.E7, 33);
            r0.append(androidx.constraintlayout.widget.e.G7, 2);
            r0.append(androidx.constraintlayout.widget.e.B7, 22);
            r0.append(androidx.constraintlayout.widget.e.C7, 21);
            SparseIntArray sparseIntArray3 = r0;
            int i5 = androidx.constraintlayout.widget.e.z8;
            sparseIntArray3.append(i5, 41);
            SparseIntArray sparseIntArray4 = r0;
            int i6 = androidx.constraintlayout.widget.e.f8;
            sparseIntArray4.append(i6, 42);
            r0.append(androidx.constraintlayout.widget.e.Q7, 87);
            r0.append(androidx.constraintlayout.widget.e.P7, 88);
            r0.append(androidx.constraintlayout.widget.e.L8, 76);
            r0.append(androidx.constraintlayout.widget.e.W7, 61);
            r0.append(androidx.constraintlayout.widget.e.Y7, 62);
            r0.append(androidx.constraintlayout.widget.e.X7, 63);
            r0.append(androidx.constraintlayout.widget.e.C8, 69);
            r0.append(androidx.constraintlayout.widget.e.h8, 70);
            r0.append(androidx.constraintlayout.widget.e.M7, 71);
            r0.append(androidx.constraintlayout.widget.e.K7, 72);
            r0.append(androidx.constraintlayout.widget.e.L7, 73);
            r0.append(androidx.constraintlayout.widget.e.N7, 74);
            r0.append(androidx.constraintlayout.widget.e.J7, 75);
            SparseIntArray sparseIntArray5 = r0;
            int i7 = androidx.constraintlayout.widget.e.A8;
            sparseIntArray5.append(i7, 84);
            r0.append(androidx.constraintlayout.widget.e.B8, 86);
            r0.append(i7, 83);
            r0.append(androidx.constraintlayout.widget.e.g8, 85);
            r0.append(i5, 87);
            r0.append(i6, 88);
            r0.append(androidx.constraintlayout.widget.e.H2, 89);
            r0.append(i4, 90);
        }

        public void a(C0015b c0015b) {
            this.a = c0015b.a;
            this.f4194d = c0015b.f4194d;
            this.f4190b = c0015b.f4190b;
            this.f4196e = c0015b.f4196e;
            this.f4198f = c0015b.f4198f;
            this.f4200g = c0015b.f4200g;
            this.f4202h = c0015b.f4202h;
            this.f4204i = c0015b.f4204i;
            this.f4206j = c0015b.f4206j;
            this.f4208k = c0015b.f4208k;
            this.f4210l = c0015b.f4210l;
            this.f4212m = c0015b.f4212m;
            this.f4214n = c0015b.f4214n;
            this.f4216o = c0015b.f4216o;
            this.f4218p = c0015b.f4218p;
            this.f4220q = c0015b.f4220q;
            this.f4222r = c0015b.f4222r;
            this.f4223s = c0015b.f4223s;
            this.f4224t = c0015b.f4224t;
            this.f4225u = c0015b.f4225u;
            this.f4226v = c0015b.f4226v;
            this.f4227w = c0015b.f4227w;
            this.f4228x = c0015b.f4228x;
            this.f4229y = c0015b.f4229y;
            this.f4230z = c0015b.f4230z;
            this.A = c0015b.A;
            this.B = c0015b.B;
            this.C = c0015b.C;
            this.D = c0015b.D;
            this.E = c0015b.E;
            this.F = c0015b.F;
            this.G = c0015b.G;
            this.H = c0015b.H;
            this.I = c0015b.I;
            this.J = c0015b.J;
            this.K = c0015b.K;
            this.L = c0015b.L;
            this.M = c0015b.M;
            this.N = c0015b.N;
            this.O = c0015b.O;
            this.P = c0015b.P;
            this.Q = c0015b.Q;
            this.R = c0015b.R;
            this.S = c0015b.S;
            this.T = c0015b.T;
            this.U = c0015b.U;
            this.V = c0015b.V;
            this.W = c0015b.W;
            this.X = c0015b.X;
            this.Y = c0015b.Y;
            this.Z = c0015b.Z;
            this.f4189a0 = c0015b.f4189a0;
            this.f4191b0 = c0015b.f4191b0;
            this.f4193c0 = c0015b.f4193c0;
            this.f4195d0 = c0015b.f4195d0;
            this.f4197e0 = c0015b.f4197e0;
            this.f4199f0 = c0015b.f4199f0;
            this.f4201g0 = c0015b.f4201g0;
            this.f4203h0 = c0015b.f4203h0;
            this.f4205i0 = c0015b.f4205i0;
            this.f4207j0 = c0015b.f4207j0;
            this.f4213m0 = c0015b.f4213m0;
            int[] iArr = c0015b.f4209k0;
            if (iArr == null || c0015b.f4211l0 != null) {
                this.f4209k0 = null;
            } else {
                this.f4209k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f4211l0 = c0015b.f4211l0;
            this.f4215n0 = c0015b.f4215n0;
            this.f4217o0 = c0015b.f4217o0;
            this.f4219p0 = c0015b.f4219p0;
            this.f4221q0 = c0015b.f4221q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.z7);
            this.f4190b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                int i5 = r0.get(index);
                switch (i5) {
                    case 1:
                        this.f4222r = b.D(obtainStyledAttributes, index, this.f4222r);
                        break;
                    case 2:
                        this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f4220q = b.D(obtainStyledAttributes, index, this.f4220q);
                        break;
                    case 4:
                        this.f4218p = b.D(obtainStyledAttributes, index, this.f4218p);
                        break;
                    case 5:
                        this.A = obtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = obtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = obtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 9:
                        this.f4228x = b.D(obtainStyledAttributes, index, this.f4228x);
                        break;
                    case 10:
                        this.f4227w = b.D(obtainStyledAttributes, index, this.f4227w);
                        break;
                    case 11:
                        this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = obtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = obtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f4198f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4198f);
                        break;
                    case 18:
                        this.f4200g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4200g);
                        break;
                    case 19:
                        this.f4202h = obtainStyledAttributes.getFloat(index, this.f4202h);
                        break;
                    case 20:
                        this.f4229y = obtainStyledAttributes.getFloat(index, this.f4229y);
                        break;
                    case 21:
                        this.f4196e = obtainStyledAttributes.getLayoutDimension(index, this.f4196e);
                        break;
                    case 22:
                        this.f4194d = obtainStyledAttributes.getLayoutDimension(index, this.f4194d);
                        break;
                    case 23:
                        this.H = obtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f4206j = b.D(obtainStyledAttributes, index, this.f4206j);
                        break;
                    case 25:
                        this.f4208k = b.D(obtainStyledAttributes, index, this.f4208k);
                        break;
                    case 26:
                        this.G = obtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = obtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f4210l = b.D(obtainStyledAttributes, index, this.f4210l);
                        break;
                    case 29:
                        this.f4212m = b.D(obtainStyledAttributes, index, this.f4212m);
                        break;
                    case 30:
                        this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f4225u = b.D(obtainStyledAttributes, index, this.f4225u);
                        break;
                    case 32:
                        this.f4226v = b.D(obtainStyledAttributes, index, this.f4226v);
                        break;
                    case 33:
                        this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.f4216o = b.D(obtainStyledAttributes, index, this.f4216o);
                        break;
                    case 35:
                        this.f4214n = b.D(obtainStyledAttributes, index, this.f4214n);
                        break;
                    case 36:
                        this.f4230z = obtainStyledAttributes.getFloat(index, this.f4230z);
                        break;
                    case 37:
                        this.W = obtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = obtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = obtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = obtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        b.E(this, obtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        b.E(this, obtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i5) {
                            case 61:
                                this.B = b.D(obtainStyledAttributes, index, this.B);
                                break;
                            case 62:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case 63:
                                this.D = obtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i5) {
                                    case 69:
                                        this.f4199f0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f4201g0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f4203h0 = obtainStyledAttributes.getInt(index, this.f4203h0);
                                        break;
                                    case 73:
                                        this.f4205i0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f4205i0);
                                        break;
                                    case 74:
                                        this.f4211l0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f4219p0 = obtainStyledAttributes.getBoolean(index, this.f4219p0);
                                        break;
                                    case 76:
                                        this.f4221q0 = obtainStyledAttributes.getInt(index, this.f4221q0);
                                        break;
                                    case 77:
                                        this.f4223s = b.D(obtainStyledAttributes, index, this.f4223s);
                                        break;
                                    case 78:
                                        this.f4224t = b.D(obtainStyledAttributes, index, this.f4224t);
                                        break;
                                    case 79:
                                        this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        break;
                                    case 80:
                                        this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        break;
                                    case 81:
                                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case 82:
                                        this.f4189a0 = obtainStyledAttributes.getInt(index, this.f4189a0);
                                        break;
                                    case 83:
                                        this.f4193c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f4193c0);
                                        break;
                                    case 84:
                                        this.f4191b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f4191b0);
                                        break;
                                    case 85:
                                        this.f4197e0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f4197e0);
                                        break;
                                    case 86:
                                        this.f4195d0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f4195d0);
                                        break;
                                    case 87:
                                        this.f4215n0 = obtainStyledAttributes.getBoolean(index, this.f4215n0);
                                        break;
                                    case 88:
                                        this.f4217o0 = obtainStyledAttributes.getBoolean(index, this.f4217o0);
                                        break;
                                    case 89:
                                        this.f4213m0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f4204i = obtainStyledAttributes.getBoolean(index, this.f4204i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + r0.get(index));
                                        break;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: o, reason: collision with root package name */
        private static SparseIntArray f4231o;
        public boolean a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f4232b = -1;

        /* renamed from: c, reason: collision with root package name */
        public int f4233c = 0;

        /* renamed from: d, reason: collision with root package name */
        public String f4234d = null;

        /* renamed from: e, reason: collision with root package name */
        public int f4235e = -1;

        /* renamed from: f, reason: collision with root package name */
        public int f4236f = 0;

        /* renamed from: g, reason: collision with root package name */
        public float f4237g = Float.NaN;

        /* renamed from: h, reason: collision with root package name */
        public int f4238h = -1;

        /* renamed from: i, reason: collision with root package name */
        public float f4239i = Float.NaN;

        /* renamed from: j, reason: collision with root package name */
        public float f4240j = Float.NaN;

        /* renamed from: k, reason: collision with root package name */
        public int f4241k = -1;

        /* renamed from: l, reason: collision with root package name */
        public String f4242l = null;

        /* renamed from: m, reason: collision with root package name */
        public int f4243m = -3;

        /* renamed from: n, reason: collision with root package name */
        public int f4244n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f4231o = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.X8, 1);
            f4231o.append(androidx.constraintlayout.widget.e.Z8, 2);
            f4231o.append(androidx.constraintlayout.widget.e.d9, 3);
            f4231o.append(androidx.constraintlayout.widget.e.W8, 4);
            f4231o.append(androidx.constraintlayout.widget.e.V8, 5);
            f4231o.append(androidx.constraintlayout.widget.e.U8, 6);
            f4231o.append(androidx.constraintlayout.widget.e.Y8, 7);
            f4231o.append(androidx.constraintlayout.widget.e.c9, 8);
            f4231o.append(androidx.constraintlayout.widget.e.b9, 9);
            f4231o.append(androidx.constraintlayout.widget.e.a9, 10);
        }

        public void a(c cVar) {
            this.a = cVar.a;
            this.f4232b = cVar.f4232b;
            this.f4234d = cVar.f4234d;
            this.f4235e = cVar.f4235e;
            this.f4236f = cVar.f4236f;
            this.f4239i = cVar.f4239i;
            this.f4237g = cVar.f4237g;
            this.f4238h = cVar.f4238h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.T8);
            this.a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                switch (f4231o.get(index)) {
                    case 1:
                        this.f4239i = obtainStyledAttributes.getFloat(index, this.f4239i);
                        break;
                    case 2:
                        this.f4235e = obtainStyledAttributes.getInt(index, this.f4235e);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            this.f4234d = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.f4234d = s.c.f13454c[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        this.f4236f = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f4232b = b.D(obtainStyledAttributes, index, this.f4232b);
                        break;
                    case 6:
                        this.f4233c = obtainStyledAttributes.getInteger(index, this.f4233c);
                        break;
                    case 7:
                        this.f4237g = obtainStyledAttributes.getFloat(index, this.f4237g);
                        break;
                    case 8:
                        this.f4241k = obtainStyledAttributes.getInteger(index, this.f4241k);
                        break;
                    case 9:
                        this.f4240j = obtainStyledAttributes.getFloat(index, this.f4240j);
                        break;
                    case 10:
                        int i5 = obtainStyledAttributes.peekValue(index).type;
                        if (i5 == 1) {
                            int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                            this.f4244n = resourceId;
                            if (resourceId != -1) {
                                this.f4243m = -2;
                                break;
                            } else {
                                break;
                            }
                        } else if (i5 == 3) {
                            String string = obtainStyledAttributes.getString(index);
                            this.f4242l = string;
                            if (string.indexOf("/") > 0) {
                                this.f4244n = obtainStyledAttributes.getResourceId(index, -1);
                                this.f4243m = -2;
                                break;
                            } else {
                                this.f4243m = -1;
                                break;
                            }
                        } else {
                            this.f4243m = obtainStyledAttributes.getInteger(index, this.f4244n);
                            break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        public boolean a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f4245b = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f4246c = 0;

        /* renamed from: d, reason: collision with root package name */
        public float f4247d = 1.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f4248e = Float.NaN;

        public void a(d dVar) {
            this.a = dVar.a;
            this.f4245b = dVar.f4245b;
            this.f4247d = dVar.f4247d;
            this.f4248e = dVar.f4248e;
            this.f4246c = dVar.f4246c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.za);
            this.a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == androidx.constraintlayout.widget.e.Ba) {
                    this.f4247d = obtainStyledAttributes.getFloat(index, this.f4247d);
                } else if (index == androidx.constraintlayout.widget.e.Aa) {
                    this.f4245b = obtainStyledAttributes.getInt(index, this.f4245b);
                    this.f4245b = b.f4161i[this.f4245b];
                } else if (index == androidx.constraintlayout.widget.e.Da) {
                    this.f4246c = obtainStyledAttributes.getInt(index, this.f4246c);
                } else if (index == androidx.constraintlayout.widget.e.Ca) {
                    this.f4248e = obtainStyledAttributes.getFloat(index, this.f4248e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: o, reason: collision with root package name */
        private static SparseIntArray f4249o;
        public boolean a = false;

        /* renamed from: b, reason: collision with root package name */
        public float f4250b = 0.0f;

        /* renamed from: c, reason: collision with root package name */
        public float f4251c = 0.0f;

        /* renamed from: d, reason: collision with root package name */
        public float f4252d = 0.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f4253e = 1.0f;

        /* renamed from: f, reason: collision with root package name */
        public float f4254f = 1.0f;

        /* renamed from: g, reason: collision with root package name */
        public float f4255g = Float.NaN;

        /* renamed from: h, reason: collision with root package name */
        public float f4256h = Float.NaN;

        /* renamed from: i, reason: collision with root package name */
        public int f4257i = -1;

        /* renamed from: j, reason: collision with root package name */
        public float f4258j = 0.0f;

        /* renamed from: k, reason: collision with root package name */
        public float f4259k = 0.0f;

        /* renamed from: l, reason: collision with root package name */
        public float f4260l = 0.0f;

        /* renamed from: m, reason: collision with root package name */
        public boolean f4261m = false;

        /* renamed from: n, reason: collision with root package name */
        public float f4262n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f4249o = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.Ra, 1);
            f4249o.append(androidx.constraintlayout.widget.e.Sa, 2);
            f4249o.append(androidx.constraintlayout.widget.e.Ta, 3);
            f4249o.append(androidx.constraintlayout.widget.e.Pa, 4);
            f4249o.append(androidx.constraintlayout.widget.e.Qa, 5);
            f4249o.append(androidx.constraintlayout.widget.e.La, 6);
            f4249o.append(androidx.constraintlayout.widget.e.Ma, 7);
            f4249o.append(androidx.constraintlayout.widget.e.Na, 8);
            f4249o.append(androidx.constraintlayout.widget.e.Oa, 9);
            f4249o.append(androidx.constraintlayout.widget.e.Ua, 10);
            f4249o.append(androidx.constraintlayout.widget.e.Va, 11);
            f4249o.append(androidx.constraintlayout.widget.e.Wa, 12);
        }

        public void a(e eVar) {
            this.a = eVar.a;
            this.f4250b = eVar.f4250b;
            this.f4251c = eVar.f4251c;
            this.f4252d = eVar.f4252d;
            this.f4253e = eVar.f4253e;
            this.f4254f = eVar.f4254f;
            this.f4255g = eVar.f4255g;
            this.f4256h = eVar.f4256h;
            this.f4257i = eVar.f4257i;
            this.f4258j = eVar.f4258j;
            this.f4259k = eVar.f4259k;
            this.f4260l = eVar.f4260l;
            this.f4261m = eVar.f4261m;
            this.f4262n = eVar.f4262n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.Ka);
            this.a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                switch (f4249o.get(index)) {
                    case 1:
                        this.f4250b = obtainStyledAttributes.getFloat(index, this.f4250b);
                        break;
                    case 2:
                        this.f4251c = obtainStyledAttributes.getFloat(index, this.f4251c);
                        break;
                    case 3:
                        this.f4252d = obtainStyledAttributes.getFloat(index, this.f4252d);
                        break;
                    case 4:
                        this.f4253e = obtainStyledAttributes.getFloat(index, this.f4253e);
                        break;
                    case 5:
                        this.f4254f = obtainStyledAttributes.getFloat(index, this.f4254f);
                        break;
                    case 6:
                        this.f4255g = obtainStyledAttributes.getDimension(index, this.f4255g);
                        break;
                    case 7:
                        this.f4256h = obtainStyledAttributes.getDimension(index, this.f4256h);
                        break;
                    case 8:
                        this.f4258j = obtainStyledAttributes.getDimension(index, this.f4258j);
                        break;
                    case 9:
                        this.f4259k = obtainStyledAttributes.getDimension(index, this.f4259k);
                        break;
                    case 10:
                        this.f4260l = obtainStyledAttributes.getDimension(index, this.f4260l);
                        break;
                    case 11:
                        this.f4261m = true;
                        this.f4262n = obtainStyledAttributes.getDimension(index, this.f4262n);
                        break;
                    case 12:
                        this.f4257i = b.D(obtainStyledAttributes, index, this.f4257i);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        f4162j.append(androidx.constraintlayout.widget.e.f4350s0, 25);
        f4162j.append(androidx.constraintlayout.widget.e.f4355t0, 26);
        f4162j.append(androidx.constraintlayout.widget.e.f4365v0, 29);
        f4162j.append(androidx.constraintlayout.widget.e.f4370w0, 30);
        f4162j.append(androidx.constraintlayout.widget.e.C0, 36);
        f4162j.append(androidx.constraintlayout.widget.e.B0, 35);
        f4162j.append(androidx.constraintlayout.widget.e.Z, 4);
        f4162j.append(androidx.constraintlayout.widget.e.Y, 3);
        f4162j.append(androidx.constraintlayout.widget.e.U, 1);
        f4162j.append(androidx.constraintlayout.widget.e.W, 91);
        f4162j.append(androidx.constraintlayout.widget.e.V, 92);
        f4162j.append(androidx.constraintlayout.widget.e.L0, 6);
        f4162j.append(androidx.constraintlayout.widget.e.M0, 7);
        f4162j.append(androidx.constraintlayout.widget.e.f4292g0, 17);
        f4162j.append(androidx.constraintlayout.widget.e.f4297h0, 18);
        f4162j.append(androidx.constraintlayout.widget.e.f4302i0, 19);
        f4162j.append(androidx.constraintlayout.widget.e.Q, 99);
        f4162j.append(androidx.constraintlayout.widget.e.f4320m, 27);
        f4162j.append(androidx.constraintlayout.widget.e.f4373x0, 32);
        f4162j.append(androidx.constraintlayout.widget.e.f4378y0, 33);
        f4162j.append(androidx.constraintlayout.widget.e.f4287f0, 10);
        f4162j.append(androidx.constraintlayout.widget.e.f4282e0, 9);
        f4162j.append(androidx.constraintlayout.widget.e.P0, 13);
        f4162j.append(androidx.constraintlayout.widget.e.S0, 16);
        f4162j.append(androidx.constraintlayout.widget.e.Q0, 14);
        f4162j.append(androidx.constraintlayout.widget.e.N0, 11);
        f4162j.append(androidx.constraintlayout.widget.e.R0, 15);
        f4162j.append(androidx.constraintlayout.widget.e.O0, 12);
        f4162j.append(androidx.constraintlayout.widget.e.F0, 40);
        f4162j.append(androidx.constraintlayout.widget.e.f4340q0, 39);
        f4162j.append(androidx.constraintlayout.widget.e.f4335p0, 41);
        f4162j.append(androidx.constraintlayout.widget.e.E0, 42);
        f4162j.append(androidx.constraintlayout.widget.e.f4331o0, 20);
        f4162j.append(androidx.constraintlayout.widget.e.D0, 37);
        f4162j.append(androidx.constraintlayout.widget.e.f4278d0, 5);
        f4162j.append(androidx.constraintlayout.widget.e.r0, 87);
        f4162j.append(androidx.constraintlayout.widget.e.A0, 87);
        f4162j.append(androidx.constraintlayout.widget.e.f4361u0, 87);
        f4162j.append(androidx.constraintlayout.widget.e.X, 87);
        f4162j.append(androidx.constraintlayout.widget.e.T, 87);
        f4162j.append(androidx.constraintlayout.widget.e.f4344r, 24);
        f4162j.append(androidx.constraintlayout.widget.e.f4354t, 28);
        f4162j.append(androidx.constraintlayout.widget.e.F, 31);
        f4162j.append(androidx.constraintlayout.widget.e.G, 8);
        f4162j.append(androidx.constraintlayout.widget.e.f4349s, 34);
        f4162j.append(androidx.constraintlayout.widget.e.f4360u, 2);
        f4162j.append(androidx.constraintlayout.widget.e.f4334p, 23);
        f4162j.append(androidx.constraintlayout.widget.e.f4339q, 21);
        f4162j.append(androidx.constraintlayout.widget.e.G0, 95);
        f4162j.append(androidx.constraintlayout.widget.e.f4307j0, 96);
        f4162j.append(androidx.constraintlayout.widget.e.f4330o, 22);
        f4162j.append(androidx.constraintlayout.widget.e.f4364v, 43);
        f4162j.append(androidx.constraintlayout.widget.e.I, 44);
        f4162j.append(androidx.constraintlayout.widget.e.D, 45);
        f4162j.append(androidx.constraintlayout.widget.e.E, 46);
        f4162j.append(androidx.constraintlayout.widget.e.C, 60);
        f4162j.append(androidx.constraintlayout.widget.e.A, 47);
        f4162j.append(androidx.constraintlayout.widget.e.B, 48);
        f4162j.append(androidx.constraintlayout.widget.e.f4369w, 49);
        f4162j.append(androidx.constraintlayout.widget.e.f4372x, 50);
        f4162j.append(androidx.constraintlayout.widget.e.f4377y, 51);
        f4162j.append(androidx.constraintlayout.widget.e.f4382z, 52);
        f4162j.append(androidx.constraintlayout.widget.e.H, 53);
        f4162j.append(androidx.constraintlayout.widget.e.H0, 54);
        f4162j.append(androidx.constraintlayout.widget.e.f4311k0, 55);
        f4162j.append(androidx.constraintlayout.widget.e.I0, 56);
        f4162j.append(androidx.constraintlayout.widget.e.f4316l0, 57);
        f4162j.append(androidx.constraintlayout.widget.e.J0, 58);
        f4162j.append(androidx.constraintlayout.widget.e.f4321m0, 59);
        f4162j.append(androidx.constraintlayout.widget.e.f4264a0, 61);
        f4162j.append(androidx.constraintlayout.widget.e.f4274c0, 62);
        f4162j.append(androidx.constraintlayout.widget.e.f4269b0, 63);
        f4162j.append(androidx.constraintlayout.widget.e.J, 64);
        f4162j.append(androidx.constraintlayout.widget.e.f4275c1, 65);
        f4162j.append(androidx.constraintlayout.widget.e.P, 66);
        f4162j.append(androidx.constraintlayout.widget.e.f4279d1, 67);
        f4162j.append(androidx.constraintlayout.widget.e.V0, 79);
        f4162j.append(androidx.constraintlayout.widget.e.f4325n, 38);
        f4162j.append(androidx.constraintlayout.widget.e.U0, 68);
        f4162j.append(androidx.constraintlayout.widget.e.K0, 69);
        f4162j.append(androidx.constraintlayout.widget.e.f4326n0, 70);
        f4162j.append(androidx.constraintlayout.widget.e.T0, 97);
        f4162j.append(androidx.constraintlayout.widget.e.N, 71);
        f4162j.append(androidx.constraintlayout.widget.e.L, 72);
        f4162j.append(androidx.constraintlayout.widget.e.M, 73);
        f4162j.append(androidx.constraintlayout.widget.e.O, 74);
        f4162j.append(androidx.constraintlayout.widget.e.K, 75);
        f4162j.append(androidx.constraintlayout.widget.e.W0, 76);
        f4162j.append(androidx.constraintlayout.widget.e.f4383z0, 77);
        f4162j.append(androidx.constraintlayout.widget.e.f4283e1, 78);
        f4162j.append(androidx.constraintlayout.widget.e.S, 80);
        f4162j.append(androidx.constraintlayout.widget.e.R, 81);
        f4162j.append(androidx.constraintlayout.widget.e.X0, 82);
        f4162j.append(androidx.constraintlayout.widget.e.f4270b1, 83);
        f4162j.append(androidx.constraintlayout.widget.e.f4265a1, 84);
        f4162j.append(androidx.constraintlayout.widget.e.Z0, 85);
        f4162j.append(androidx.constraintlayout.widget.e.Y0, 86);
        SparseIntArray sparseIntArray = f4163k;
        int i4 = androidx.constraintlayout.widget.e.t4;
        sparseIntArray.append(i4, 6);
        f4163k.append(i4, 7);
        f4163k.append(androidx.constraintlayout.widget.e.f4333o3, 27);
        f4163k.append(androidx.constraintlayout.widget.e.w4, 13);
        f4163k.append(androidx.constraintlayout.widget.e.z4, 16);
        f4163k.append(androidx.constraintlayout.widget.e.x4, 14);
        f4163k.append(androidx.constraintlayout.widget.e.u4, 11);
        f4163k.append(androidx.constraintlayout.widget.e.y4, 15);
        f4163k.append(androidx.constraintlayout.widget.e.v4, 12);
        f4163k.append(androidx.constraintlayout.widget.e.n4, 40);
        f4163k.append(androidx.constraintlayout.widget.e.g4, 39);
        f4163k.append(androidx.constraintlayout.widget.e.f4, 41);
        f4163k.append(androidx.constraintlayout.widget.e.m4, 42);
        f4163k.append(androidx.constraintlayout.widget.e.e4, 20);
        f4163k.append(androidx.constraintlayout.widget.e.l4, 37);
        f4163k.append(androidx.constraintlayout.widget.e.Y3, 5);
        f4163k.append(androidx.constraintlayout.widget.e.h4, 87);
        f4163k.append(androidx.constraintlayout.widget.e.k4, 87);
        f4163k.append(androidx.constraintlayout.widget.e.i4, 87);
        f4163k.append(androidx.constraintlayout.widget.e.V3, 87);
        f4163k.append(androidx.constraintlayout.widget.e.U3, 87);
        f4163k.append(androidx.constraintlayout.widget.e.f4358t3, 24);
        f4163k.append(androidx.constraintlayout.widget.e.f4368v3, 28);
        f4163k.append(androidx.constraintlayout.widget.e.H3, 31);
        f4163k.append(androidx.constraintlayout.widget.e.I3, 8);
        f4163k.append(androidx.constraintlayout.widget.e.f4363u3, 34);
        f4163k.append(androidx.constraintlayout.widget.e.f4371w3, 2);
        f4163k.append(androidx.constraintlayout.widget.e.f4347r3, 23);
        f4163k.append(androidx.constraintlayout.widget.e.f4353s3, 21);
        f4163k.append(androidx.constraintlayout.widget.e.o4, 95);
        f4163k.append(androidx.constraintlayout.widget.e.Z3, 96);
        f4163k.append(androidx.constraintlayout.widget.e.f4343q3, 22);
        f4163k.append(androidx.constraintlayout.widget.e.f4376x3, 43);
        f4163k.append(androidx.constraintlayout.widget.e.K3, 44);
        f4163k.append(androidx.constraintlayout.widget.e.F3, 45);
        f4163k.append(androidx.constraintlayout.widget.e.G3, 46);
        f4163k.append(androidx.constraintlayout.widget.e.E3, 60);
        f4163k.append(androidx.constraintlayout.widget.e.C3, 47);
        f4163k.append(androidx.constraintlayout.widget.e.D3, 48);
        f4163k.append(androidx.constraintlayout.widget.e.f4380y3, 49);
        f4163k.append(androidx.constraintlayout.widget.e.f4385z3, 50);
        f4163k.append(androidx.constraintlayout.widget.e.A3, 51);
        f4163k.append(androidx.constraintlayout.widget.e.B3, 52);
        f4163k.append(androidx.constraintlayout.widget.e.J3, 53);
        f4163k.append(androidx.constraintlayout.widget.e.p4, 54);
        f4163k.append(androidx.constraintlayout.widget.e.f4267a4, 55);
        f4163k.append(androidx.constraintlayout.widget.e.q4, 56);
        f4163k.append(androidx.constraintlayout.widget.e.f4272b4, 57);
        f4163k.append(androidx.constraintlayout.widget.e.r4, 58);
        f4163k.append(androidx.constraintlayout.widget.e.c4, 59);
        f4163k.append(androidx.constraintlayout.widget.e.X3, 62);
        f4163k.append(androidx.constraintlayout.widget.e.W3, 63);
        f4163k.append(androidx.constraintlayout.widget.e.L3, 64);
        f4163k.append(androidx.constraintlayout.widget.e.K4, 65);
        f4163k.append(androidx.constraintlayout.widget.e.R3, 66);
        f4163k.append(androidx.constraintlayout.widget.e.L4, 67);
        f4163k.append(androidx.constraintlayout.widget.e.C4, 79);
        f4163k.append(androidx.constraintlayout.widget.e.f4338p3, 38);
        f4163k.append(androidx.constraintlayout.widget.e.D4, 98);
        f4163k.append(androidx.constraintlayout.widget.e.B4, 68);
        f4163k.append(androidx.constraintlayout.widget.e.s4, 69);
        f4163k.append(androidx.constraintlayout.widget.e.d4, 70);
        f4163k.append(androidx.constraintlayout.widget.e.P3, 71);
        f4163k.append(androidx.constraintlayout.widget.e.N3, 72);
        f4163k.append(androidx.constraintlayout.widget.e.O3, 73);
        f4163k.append(androidx.constraintlayout.widget.e.Q3, 74);
        f4163k.append(androidx.constraintlayout.widget.e.M3, 75);
        f4163k.append(androidx.constraintlayout.widget.e.E4, 76);
        f4163k.append(androidx.constraintlayout.widget.e.j4, 77);
        f4163k.append(androidx.constraintlayout.widget.e.M4, 78);
        f4163k.append(androidx.constraintlayout.widget.e.T3, 80);
        f4163k.append(androidx.constraintlayout.widget.e.S3, 81);
        f4163k.append(androidx.constraintlayout.widget.e.F4, 82);
        f4163k.append(androidx.constraintlayout.widget.e.J4, 83);
        f4163k.append(androidx.constraintlayout.widget.e.I4, 84);
        f4163k.append(androidx.constraintlayout.widget.e.H4, 85);
        f4163k.append(androidx.constraintlayout.widget.e.G4, 86);
        f4163k.append(androidx.constraintlayout.widget.e.A4, 97);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int D(TypedArray typedArray, int i4, int i5) {
        int resourceId = typedArray.getResourceId(i4, i5);
        return resourceId == -1 ? typedArray.getInt(i4, -1) : resourceId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void E(java.lang.Object r4, android.content.res.TypedArray r5, int r6, int r7) {
        /*
            if (r4 != 0) goto L3
            return
        L3:
            android.util.TypedValue r0 = r5.peekValue(r6)
            int r0 = r0.type
            r1 = 3
            if (r0 == r1) goto L71
            r1 = 5
            r2 = 0
            if (r0 == r1) goto L2a
            int r5 = r5.getInt(r6, r2)
            r6 = -4
            r0 = -2
            if (r5 == r6) goto L26
            r6 = -3
            if (r5 == r6) goto L20
            if (r5 == r0) goto L22
            r6 = -1
            if (r5 == r6) goto L22
        L20:
            r5 = r2
            goto L2f
        L22:
            r3 = r2
            r2 = r5
            r5 = r3
            goto L2f
        L26:
            r2 = 1
            r5 = r2
            r2 = r0
            goto L2f
        L2a:
            int r5 = r5.getDimensionPixelSize(r6, r2)
            goto L22
        L2f:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r6 == 0) goto L41
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r4 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r4
            if (r7 != 0) goto L3c
            r4.width = r2
            r4.f4080a0 = r5
            goto L70
        L3c:
            r4.height = r2
            r4.f4082b0 = r5
            goto L70
        L41:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.b.C0015b
            if (r6 == 0) goto L53
            androidx.constraintlayout.widget.b$b r4 = (androidx.constraintlayout.widget.b.C0015b) r4
            if (r7 != 0) goto L4e
            r4.f4194d = r2
            r4.f4215n0 = r5
            goto L70
        L4e:
            r4.f4196e = r2
            r4.f4217o0 = r5
            goto L70
        L53:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.b.a.C0014a
            if (r6 == 0) goto L70
            androidx.constraintlayout.widget.b$a$a r4 = (androidx.constraintlayout.widget.b.a.C0014a) r4
            if (r7 != 0) goto L66
            r6 = 23
            r4.b(r6, r2)
            r6 = 80
            r4.d(r6, r5)
            goto L70
        L66:
            r6 = 21
            r4.b(r6, r2)
            r6 = 81
            r4.d(r6, r5)
        L70:
            return
        L71:
            java.lang.String r5 = r5.getString(r6)
            F(r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.b.E(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    static void F(Object obj, String str, int i4) {
        if (str == null) {
            return;
        }
        int indexOf = str.indexOf(61);
        int length = str.length();
        if (indexOf <= 0 || indexOf >= length - 1) {
            return;
        }
        String substring = str.substring(0, indexOf);
        String substring2 = str.substring(indexOf + 1);
        if (substring2.length() > 0) {
            String trim = substring.trim();
            String trim2 = substring2.trim();
            if ("ratio".equalsIgnoreCase(trim)) {
                if (obj instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) obj;
                    if (i4 == 0) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                    }
                    G(layoutParams, trim2);
                    return;
                }
                if (obj instanceof C0015b) {
                    ((C0015b) obj).A = trim2;
                    return;
                } else {
                    if (obj instanceof a.C0014a) {
                        ((a.C0014a) obj).c(5, trim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(trim)) {
                    float parseFloat = Float.parseFloat(trim2);
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) obj;
                        if (i4 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                            layoutParams2.L = parseFloat;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                            layoutParams2.M = parseFloat;
                        }
                    } else if (obj instanceof C0015b) {
                        C0015b c0015b = (C0015b) obj;
                        if (i4 == 0) {
                            c0015b.f4194d = 0;
                            c0015b.W = parseFloat;
                        } else {
                            c0015b.f4196e = 0;
                            c0015b.V = parseFloat;
                        }
                    } else if (obj instanceof a.C0014a) {
                        a.C0014a c0014a = (a.C0014a) obj;
                        if (i4 == 0) {
                            c0014a.b(23, 0);
                            c0014a.a(39, parseFloat);
                        } else {
                            c0014a.b(21, 0);
                            c0014a.a(40, parseFloat);
                        }
                    }
                } else {
                    if (!"parent".equalsIgnoreCase(trim)) {
                        return;
                    }
                    float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) obj;
                        if (i4 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
                            layoutParams3.V = max;
                            layoutParams3.P = 2;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
                            layoutParams3.W = max;
                            layoutParams3.Q = 2;
                        }
                    } else if (obj instanceof C0015b) {
                        C0015b c0015b2 = (C0015b) obj;
                        if (i4 == 0) {
                            c0015b2.f4194d = 0;
                            c0015b2.f4199f0 = max;
                            c0015b2.Z = 2;
                        } else {
                            c0015b2.f4196e = 0;
                            c0015b2.f4201g0 = max;
                            c0015b2.f4189a0 = 2;
                        }
                    } else if (obj instanceof a.C0014a) {
                        a.C0014a c0014a2 = (a.C0014a) obj;
                        if (i4 == 0) {
                            c0014a2.b(23, 0);
                            c0014a2.b(54, 2);
                        } else {
                            c0014a2.b(21, 0);
                            c0014a2.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void G(ConstraintLayout.LayoutParams layoutParams, String str) {
        float f4 = Float.NaN;
        int i4 = -1;
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i5 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    i4 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    i4 = 1;
                }
                i5 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 < 0 || indexOf2 >= length - 1) {
                    String substring2 = str.substring(i5);
                    if (substring2.length() > 0) {
                        f4 = Float.parseFloat(substring2);
                    }
                } else {
                    String substring3 = str.substring(i5, indexOf2);
                    String substring4 = str.substring(indexOf2 + 1);
                    if (substring3.length() > 0 && substring4.length() > 0) {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            f4 = i4 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        layoutParams.I = str;
        layoutParams.J = f4;
        layoutParams.K = i4;
    }

    private void H(a aVar, TypedArray typedArray, boolean z4) {
        if (z4) {
            I(aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = typedArray.getIndex(i4);
            if (index != androidx.constraintlayout.widget.e.f4325n && androidx.constraintlayout.widget.e.F != index && androidx.constraintlayout.widget.e.G != index) {
                aVar.f4173d.a = true;
                aVar.f4174e.f4190b = true;
                aVar.f4172c.a = true;
                aVar.f4175f.a = true;
            }
            switch (f4162j.get(index)) {
                case 1:
                    C0015b c0015b = aVar.f4174e;
                    c0015b.f4222r = D(typedArray, index, c0015b.f4222r);
                    break;
                case 2:
                    C0015b c0015b2 = aVar.f4174e;
                    c0015b2.K = typedArray.getDimensionPixelSize(index, c0015b2.K);
                    break;
                case 3:
                    C0015b c0015b3 = aVar.f4174e;
                    c0015b3.f4220q = D(typedArray, index, c0015b3.f4220q);
                    break;
                case 4:
                    C0015b c0015b4 = aVar.f4174e;
                    c0015b4.f4218p = D(typedArray, index, c0015b4.f4218p);
                    break;
                case 5:
                    aVar.f4174e.A = typedArray.getString(index);
                    break;
                case 6:
                    C0015b c0015b5 = aVar.f4174e;
                    c0015b5.E = typedArray.getDimensionPixelOffset(index, c0015b5.E);
                    break;
                case 7:
                    C0015b c0015b6 = aVar.f4174e;
                    c0015b6.F = typedArray.getDimensionPixelOffset(index, c0015b6.F);
                    break;
                case 8:
                    C0015b c0015b7 = aVar.f4174e;
                    c0015b7.L = typedArray.getDimensionPixelSize(index, c0015b7.L);
                    break;
                case 9:
                    C0015b c0015b8 = aVar.f4174e;
                    c0015b8.f4228x = D(typedArray, index, c0015b8.f4228x);
                    break;
                case 10:
                    C0015b c0015b9 = aVar.f4174e;
                    c0015b9.f4227w = D(typedArray, index, c0015b9.f4227w);
                    break;
                case 11:
                    C0015b c0015b10 = aVar.f4174e;
                    c0015b10.R = typedArray.getDimensionPixelSize(index, c0015b10.R);
                    break;
                case 12:
                    C0015b c0015b11 = aVar.f4174e;
                    c0015b11.S = typedArray.getDimensionPixelSize(index, c0015b11.S);
                    break;
                case 13:
                    C0015b c0015b12 = aVar.f4174e;
                    c0015b12.O = typedArray.getDimensionPixelSize(index, c0015b12.O);
                    break;
                case 14:
                    C0015b c0015b13 = aVar.f4174e;
                    c0015b13.Q = typedArray.getDimensionPixelSize(index, c0015b13.Q);
                    break;
                case 15:
                    C0015b c0015b14 = aVar.f4174e;
                    c0015b14.T = typedArray.getDimensionPixelSize(index, c0015b14.T);
                    break;
                case 16:
                    C0015b c0015b15 = aVar.f4174e;
                    c0015b15.P = typedArray.getDimensionPixelSize(index, c0015b15.P);
                    break;
                case 17:
                    C0015b c0015b16 = aVar.f4174e;
                    c0015b16.f4198f = typedArray.getDimensionPixelOffset(index, c0015b16.f4198f);
                    break;
                case 18:
                    C0015b c0015b17 = aVar.f4174e;
                    c0015b17.f4200g = typedArray.getDimensionPixelOffset(index, c0015b17.f4200g);
                    break;
                case 19:
                    C0015b c0015b18 = aVar.f4174e;
                    c0015b18.f4202h = typedArray.getFloat(index, c0015b18.f4202h);
                    break;
                case 20:
                    C0015b c0015b19 = aVar.f4174e;
                    c0015b19.f4229y = typedArray.getFloat(index, c0015b19.f4229y);
                    break;
                case 21:
                    C0015b c0015b20 = aVar.f4174e;
                    c0015b20.f4196e = typedArray.getLayoutDimension(index, c0015b20.f4196e);
                    break;
                case 22:
                    d dVar = aVar.f4172c;
                    dVar.f4245b = typedArray.getInt(index, dVar.f4245b);
                    d dVar2 = aVar.f4172c;
                    dVar2.f4245b = f4161i[dVar2.f4245b];
                    break;
                case 23:
                    C0015b c0015b21 = aVar.f4174e;
                    c0015b21.f4194d = typedArray.getLayoutDimension(index, c0015b21.f4194d);
                    break;
                case 24:
                    C0015b c0015b22 = aVar.f4174e;
                    c0015b22.H = typedArray.getDimensionPixelSize(index, c0015b22.H);
                    break;
                case 25:
                    C0015b c0015b23 = aVar.f4174e;
                    c0015b23.f4206j = D(typedArray, index, c0015b23.f4206j);
                    break;
                case 26:
                    C0015b c0015b24 = aVar.f4174e;
                    c0015b24.f4208k = D(typedArray, index, c0015b24.f4208k);
                    break;
                case 27:
                    C0015b c0015b25 = aVar.f4174e;
                    c0015b25.G = typedArray.getInt(index, c0015b25.G);
                    break;
                case 28:
                    C0015b c0015b26 = aVar.f4174e;
                    c0015b26.I = typedArray.getDimensionPixelSize(index, c0015b26.I);
                    break;
                case 29:
                    C0015b c0015b27 = aVar.f4174e;
                    c0015b27.f4210l = D(typedArray, index, c0015b27.f4210l);
                    break;
                case 30:
                    C0015b c0015b28 = aVar.f4174e;
                    c0015b28.f4212m = D(typedArray, index, c0015b28.f4212m);
                    break;
                case 31:
                    C0015b c0015b29 = aVar.f4174e;
                    c0015b29.M = typedArray.getDimensionPixelSize(index, c0015b29.M);
                    break;
                case 32:
                    C0015b c0015b30 = aVar.f4174e;
                    c0015b30.f4225u = D(typedArray, index, c0015b30.f4225u);
                    break;
                case 33:
                    C0015b c0015b31 = aVar.f4174e;
                    c0015b31.f4226v = D(typedArray, index, c0015b31.f4226v);
                    break;
                case 34:
                    C0015b c0015b32 = aVar.f4174e;
                    c0015b32.J = typedArray.getDimensionPixelSize(index, c0015b32.J);
                    break;
                case 35:
                    C0015b c0015b33 = aVar.f4174e;
                    c0015b33.f4216o = D(typedArray, index, c0015b33.f4216o);
                    break;
                case 36:
                    C0015b c0015b34 = aVar.f4174e;
                    c0015b34.f4214n = D(typedArray, index, c0015b34.f4214n);
                    break;
                case 37:
                    C0015b c0015b35 = aVar.f4174e;
                    c0015b35.f4230z = typedArray.getFloat(index, c0015b35.f4230z);
                    break;
                case 38:
                    aVar.a = typedArray.getResourceId(index, aVar.a);
                    break;
                case 39:
                    C0015b c0015b36 = aVar.f4174e;
                    c0015b36.W = typedArray.getFloat(index, c0015b36.W);
                    break;
                case 40:
                    C0015b c0015b37 = aVar.f4174e;
                    c0015b37.V = typedArray.getFloat(index, c0015b37.V);
                    break;
                case 41:
                    C0015b c0015b38 = aVar.f4174e;
                    c0015b38.X = typedArray.getInt(index, c0015b38.X);
                    break;
                case 42:
                    C0015b c0015b39 = aVar.f4174e;
                    c0015b39.Y = typedArray.getInt(index, c0015b39.Y);
                    break;
                case 43:
                    d dVar3 = aVar.f4172c;
                    dVar3.f4247d = typedArray.getFloat(index, dVar3.f4247d);
                    break;
                case 44:
                    e eVar = aVar.f4175f;
                    eVar.f4261m = true;
                    eVar.f4262n = typedArray.getDimension(index, eVar.f4262n);
                    break;
                case 45:
                    e eVar2 = aVar.f4175f;
                    eVar2.f4251c = typedArray.getFloat(index, eVar2.f4251c);
                    break;
                case 46:
                    e eVar3 = aVar.f4175f;
                    eVar3.f4252d = typedArray.getFloat(index, eVar3.f4252d);
                    break;
                case 47:
                    e eVar4 = aVar.f4175f;
                    eVar4.f4253e = typedArray.getFloat(index, eVar4.f4253e);
                    break;
                case 48:
                    e eVar5 = aVar.f4175f;
                    eVar5.f4254f = typedArray.getFloat(index, eVar5.f4254f);
                    break;
                case 49:
                    e eVar6 = aVar.f4175f;
                    eVar6.f4255g = typedArray.getDimension(index, eVar6.f4255g);
                    break;
                case 50:
                    e eVar7 = aVar.f4175f;
                    eVar7.f4256h = typedArray.getDimension(index, eVar7.f4256h);
                    break;
                case 51:
                    e eVar8 = aVar.f4175f;
                    eVar8.f4258j = typedArray.getDimension(index, eVar8.f4258j);
                    break;
                case 52:
                    e eVar9 = aVar.f4175f;
                    eVar9.f4259k = typedArray.getDimension(index, eVar9.f4259k);
                    break;
                case 53:
                    e eVar10 = aVar.f4175f;
                    eVar10.f4260l = typedArray.getDimension(index, eVar10.f4260l);
                    break;
                case 54:
                    C0015b c0015b40 = aVar.f4174e;
                    c0015b40.Z = typedArray.getInt(index, c0015b40.Z);
                    break;
                case 55:
                    C0015b c0015b41 = aVar.f4174e;
                    c0015b41.f4189a0 = typedArray.getInt(index, c0015b41.f4189a0);
                    break;
                case 56:
                    C0015b c0015b42 = aVar.f4174e;
                    c0015b42.f4191b0 = typedArray.getDimensionPixelSize(index, c0015b42.f4191b0);
                    break;
                case 57:
                    C0015b c0015b43 = aVar.f4174e;
                    c0015b43.f4193c0 = typedArray.getDimensionPixelSize(index, c0015b43.f4193c0);
                    break;
                case 58:
                    C0015b c0015b44 = aVar.f4174e;
                    c0015b44.f4195d0 = typedArray.getDimensionPixelSize(index, c0015b44.f4195d0);
                    break;
                case 59:
                    C0015b c0015b45 = aVar.f4174e;
                    c0015b45.f4197e0 = typedArray.getDimensionPixelSize(index, c0015b45.f4197e0);
                    break;
                case 60:
                    e eVar11 = aVar.f4175f;
                    eVar11.f4250b = typedArray.getFloat(index, eVar11.f4250b);
                    break;
                case 61:
                    C0015b c0015b46 = aVar.f4174e;
                    c0015b46.B = D(typedArray, index, c0015b46.B);
                    break;
                case 62:
                    C0015b c0015b47 = aVar.f4174e;
                    c0015b47.C = typedArray.getDimensionPixelSize(index, c0015b47.C);
                    break;
                case 63:
                    C0015b c0015b48 = aVar.f4174e;
                    c0015b48.D = typedArray.getFloat(index, c0015b48.D);
                    break;
                case 64:
                    c cVar = aVar.f4173d;
                    cVar.f4232b = D(typedArray, index, cVar.f4232b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f4173d.f4234d = typedArray.getString(index);
                        break;
                    } else {
                        aVar.f4173d.f4234d = s.c.f13454c[typedArray.getInteger(index, 0)];
                        break;
                    }
                case 66:
                    aVar.f4173d.f4236f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f4173d;
                    cVar2.f4239i = typedArray.getFloat(index, cVar2.f4239i);
                    break;
                case 68:
                    d dVar4 = aVar.f4172c;
                    dVar4.f4248e = typedArray.getFloat(index, dVar4.f4248e);
                    break;
                case 69:
                    aVar.f4174e.f4199f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f4174e.f4201g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    C0015b c0015b49 = aVar.f4174e;
                    c0015b49.f4203h0 = typedArray.getInt(index, c0015b49.f4203h0);
                    break;
                case 73:
                    C0015b c0015b50 = aVar.f4174e;
                    c0015b50.f4205i0 = typedArray.getDimensionPixelSize(index, c0015b50.f4205i0);
                    break;
                case 74:
                    aVar.f4174e.f4211l0 = typedArray.getString(index);
                    break;
                case 75:
                    C0015b c0015b51 = aVar.f4174e;
                    c0015b51.f4219p0 = typedArray.getBoolean(index, c0015b51.f4219p0);
                    break;
                case 76:
                    c cVar3 = aVar.f4173d;
                    cVar3.f4235e = typedArray.getInt(index, cVar3.f4235e);
                    break;
                case 77:
                    aVar.f4174e.f4213m0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f4172c;
                    dVar5.f4246c = typedArray.getInt(index, dVar5.f4246c);
                    break;
                case 79:
                    c cVar4 = aVar.f4173d;
                    cVar4.f4237g = typedArray.getFloat(index, cVar4.f4237g);
                    break;
                case 80:
                    C0015b c0015b52 = aVar.f4174e;
                    c0015b52.f4215n0 = typedArray.getBoolean(index, c0015b52.f4215n0);
                    break;
                case 81:
                    C0015b c0015b53 = aVar.f4174e;
                    c0015b53.f4217o0 = typedArray.getBoolean(index, c0015b53.f4217o0);
                    break;
                case 82:
                    c cVar5 = aVar.f4173d;
                    cVar5.f4233c = typedArray.getInteger(index, cVar5.f4233c);
                    break;
                case 83:
                    e eVar12 = aVar.f4175f;
                    eVar12.f4257i = D(typedArray, index, eVar12.f4257i);
                    break;
                case 84:
                    c cVar6 = aVar.f4173d;
                    cVar6.f4241k = typedArray.getInteger(index, cVar6.f4241k);
                    break;
                case 85:
                    c cVar7 = aVar.f4173d;
                    cVar7.f4240j = typedArray.getFloat(index, cVar7.f4240j);
                    break;
                case 86:
                    int i5 = typedArray.peekValue(index).type;
                    if (i5 == 1) {
                        aVar.f4173d.f4244n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f4173d;
                        if (cVar8.f4244n != -1) {
                            cVar8.f4243m = -2;
                            break;
                        } else {
                            break;
                        }
                    } else if (i5 == 3) {
                        aVar.f4173d.f4242l = typedArray.getString(index);
                        if (aVar.f4173d.f4242l.indexOf("/") > 0) {
                            aVar.f4173d.f4244n = typedArray.getResourceId(index, -1);
                            aVar.f4173d.f4243m = -2;
                            break;
                        } else {
                            aVar.f4173d.f4243m = -1;
                            break;
                        }
                    } else {
                        c cVar9 = aVar.f4173d;
                        cVar9.f4243m = typedArray.getInteger(index, cVar9.f4244n);
                        break;
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f4162j.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f4162j.get(index));
                    break;
                case 91:
                    C0015b c0015b54 = aVar.f4174e;
                    c0015b54.f4223s = D(typedArray, index, c0015b54.f4223s);
                    break;
                case 92:
                    C0015b c0015b55 = aVar.f4174e;
                    c0015b55.f4224t = D(typedArray, index, c0015b55.f4224t);
                    break;
                case 93:
                    C0015b c0015b56 = aVar.f4174e;
                    c0015b56.N = typedArray.getDimensionPixelSize(index, c0015b56.N);
                    break;
                case 94:
                    C0015b c0015b57 = aVar.f4174e;
                    c0015b57.U = typedArray.getDimensionPixelSize(index, c0015b57.U);
                    break;
                case 95:
                    E(aVar.f4174e, typedArray, index, 0);
                    break;
                case 96:
                    E(aVar.f4174e, typedArray, index, 1);
                    break;
                case 97:
                    C0015b c0015b58 = aVar.f4174e;
                    c0015b58.f4221q0 = typedArray.getInt(index, c0015b58.f4221q0);
                    break;
            }
        }
        C0015b c0015b59 = aVar.f4174e;
        if (c0015b59.f4211l0 != null) {
            c0015b59.f4209k0 = null;
        }
    }

    private static void I(a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0014a c0014a = new a.C0014a();
        aVar.f4177h = c0014a;
        aVar.f4173d.a = false;
        aVar.f4174e.f4190b = false;
        aVar.f4172c.a = false;
        aVar.f4175f.a = false;
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = typedArray.getIndex(i4);
            switch (f4163k.get(index)) {
                case 2:
                    c0014a.b(2, typedArray.getDimensionPixelSize(index, aVar.f4174e.K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f4162j.get(index));
                    break;
                case 5:
                    c0014a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0014a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f4174e.E));
                    break;
                case 7:
                    c0014a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f4174e.F));
                    break;
                case 8:
                    c0014a.b(8, typedArray.getDimensionPixelSize(index, aVar.f4174e.L));
                    break;
                case 11:
                    c0014a.b(11, typedArray.getDimensionPixelSize(index, aVar.f4174e.R));
                    break;
                case 12:
                    c0014a.b(12, typedArray.getDimensionPixelSize(index, aVar.f4174e.S));
                    break;
                case 13:
                    c0014a.b(13, typedArray.getDimensionPixelSize(index, aVar.f4174e.O));
                    break;
                case 14:
                    c0014a.b(14, typedArray.getDimensionPixelSize(index, aVar.f4174e.Q));
                    break;
                case 15:
                    c0014a.b(15, typedArray.getDimensionPixelSize(index, aVar.f4174e.T));
                    break;
                case 16:
                    c0014a.b(16, typedArray.getDimensionPixelSize(index, aVar.f4174e.P));
                    break;
                case 17:
                    c0014a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f4174e.f4198f));
                    break;
                case 18:
                    c0014a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f4174e.f4200g));
                    break;
                case 19:
                    c0014a.a(19, typedArray.getFloat(index, aVar.f4174e.f4202h));
                    break;
                case 20:
                    c0014a.a(20, typedArray.getFloat(index, aVar.f4174e.f4229y));
                    break;
                case 21:
                    c0014a.b(21, typedArray.getLayoutDimension(index, aVar.f4174e.f4196e));
                    break;
                case 22:
                    c0014a.b(22, f4161i[typedArray.getInt(index, aVar.f4172c.f4245b)]);
                    break;
                case 23:
                    c0014a.b(23, typedArray.getLayoutDimension(index, aVar.f4174e.f4194d));
                    break;
                case 24:
                    c0014a.b(24, typedArray.getDimensionPixelSize(index, aVar.f4174e.H));
                    break;
                case 27:
                    c0014a.b(27, typedArray.getInt(index, aVar.f4174e.G));
                    break;
                case 28:
                    c0014a.b(28, typedArray.getDimensionPixelSize(index, aVar.f4174e.I));
                    break;
                case 31:
                    c0014a.b(31, typedArray.getDimensionPixelSize(index, aVar.f4174e.M));
                    break;
                case 34:
                    c0014a.b(34, typedArray.getDimensionPixelSize(index, aVar.f4174e.J));
                    break;
                case 37:
                    c0014a.a(37, typedArray.getFloat(index, aVar.f4174e.f4230z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.a);
                    aVar.a = resourceId;
                    c0014a.b(38, resourceId);
                    break;
                case 39:
                    c0014a.a(39, typedArray.getFloat(index, aVar.f4174e.W));
                    break;
                case 40:
                    c0014a.a(40, typedArray.getFloat(index, aVar.f4174e.V));
                    break;
                case 41:
                    c0014a.b(41, typedArray.getInt(index, aVar.f4174e.X));
                    break;
                case 42:
                    c0014a.b(42, typedArray.getInt(index, aVar.f4174e.Y));
                    break;
                case 43:
                    c0014a.a(43, typedArray.getFloat(index, aVar.f4172c.f4247d));
                    break;
                case 44:
                    c0014a.d(44, true);
                    c0014a.a(44, typedArray.getDimension(index, aVar.f4175f.f4262n));
                    break;
                case 45:
                    c0014a.a(45, typedArray.getFloat(index, aVar.f4175f.f4251c));
                    break;
                case 46:
                    c0014a.a(46, typedArray.getFloat(index, aVar.f4175f.f4252d));
                    break;
                case 47:
                    c0014a.a(47, typedArray.getFloat(index, aVar.f4175f.f4253e));
                    break;
                case 48:
                    c0014a.a(48, typedArray.getFloat(index, aVar.f4175f.f4254f));
                    break;
                case 49:
                    c0014a.a(49, typedArray.getDimension(index, aVar.f4175f.f4255g));
                    break;
                case 50:
                    c0014a.a(50, typedArray.getDimension(index, aVar.f4175f.f4256h));
                    break;
                case 51:
                    c0014a.a(51, typedArray.getDimension(index, aVar.f4175f.f4258j));
                    break;
                case 52:
                    c0014a.a(52, typedArray.getDimension(index, aVar.f4175f.f4259k));
                    break;
                case 53:
                    c0014a.a(53, typedArray.getDimension(index, aVar.f4175f.f4260l));
                    break;
                case 54:
                    c0014a.b(54, typedArray.getInt(index, aVar.f4174e.Z));
                    break;
                case 55:
                    c0014a.b(55, typedArray.getInt(index, aVar.f4174e.f4189a0));
                    break;
                case 56:
                    c0014a.b(56, typedArray.getDimensionPixelSize(index, aVar.f4174e.f4191b0));
                    break;
                case 57:
                    c0014a.b(57, typedArray.getDimensionPixelSize(index, aVar.f4174e.f4193c0));
                    break;
                case 58:
                    c0014a.b(58, typedArray.getDimensionPixelSize(index, aVar.f4174e.f4195d0));
                    break;
                case 59:
                    c0014a.b(59, typedArray.getDimensionPixelSize(index, aVar.f4174e.f4197e0));
                    break;
                case 60:
                    c0014a.a(60, typedArray.getFloat(index, aVar.f4175f.f4250b));
                    break;
                case 62:
                    c0014a.b(62, typedArray.getDimensionPixelSize(index, aVar.f4174e.C));
                    break;
                case 63:
                    c0014a.a(63, typedArray.getFloat(index, aVar.f4174e.D));
                    break;
                case 64:
                    c0014a.b(64, D(typedArray, index, aVar.f4173d.f4232b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0014a.c(65, typedArray.getString(index));
                        break;
                    } else {
                        c0014a.c(65, s.c.f13454c[typedArray.getInteger(index, 0)]);
                        break;
                    }
                case 66:
                    c0014a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0014a.a(67, typedArray.getFloat(index, aVar.f4173d.f4239i));
                    break;
                case 68:
                    c0014a.a(68, typedArray.getFloat(index, aVar.f4172c.f4248e));
                    break;
                case 69:
                    c0014a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0014a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0014a.b(72, typedArray.getInt(index, aVar.f4174e.f4203h0));
                    break;
                case 73:
                    c0014a.b(73, typedArray.getDimensionPixelSize(index, aVar.f4174e.f4205i0));
                    break;
                case 74:
                    c0014a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0014a.d(75, typedArray.getBoolean(index, aVar.f4174e.f4219p0));
                    break;
                case 76:
                    c0014a.b(76, typedArray.getInt(index, aVar.f4173d.f4235e));
                    break;
                case 77:
                    c0014a.c(77, typedArray.getString(index));
                    break;
                case 78:
                    c0014a.b(78, typedArray.getInt(index, aVar.f4172c.f4246c));
                    break;
                case 79:
                    c0014a.a(79, typedArray.getFloat(index, aVar.f4173d.f4237g));
                    break;
                case 80:
                    c0014a.d(80, typedArray.getBoolean(index, aVar.f4174e.f4215n0));
                    break;
                case 81:
                    c0014a.d(81, typedArray.getBoolean(index, aVar.f4174e.f4217o0));
                    break;
                case 82:
                    c0014a.b(82, typedArray.getInteger(index, aVar.f4173d.f4233c));
                    break;
                case 83:
                    c0014a.b(83, D(typedArray, index, aVar.f4175f.f4257i));
                    break;
                case 84:
                    c0014a.b(84, typedArray.getInteger(index, aVar.f4173d.f4241k));
                    break;
                case 85:
                    c0014a.a(85, typedArray.getFloat(index, aVar.f4173d.f4240j));
                    break;
                case 86:
                    int i5 = typedArray.peekValue(index).type;
                    if (i5 == 1) {
                        aVar.f4173d.f4244n = typedArray.getResourceId(index, -1);
                        c0014a.b(89, aVar.f4173d.f4244n);
                        c cVar = aVar.f4173d;
                        if (cVar.f4244n != -1) {
                            cVar.f4243m = -2;
                            c0014a.b(88, -2);
                            break;
                        } else {
                            break;
                        }
                    } else if (i5 == 3) {
                        aVar.f4173d.f4242l = typedArray.getString(index);
                        c0014a.c(90, aVar.f4173d.f4242l);
                        if (aVar.f4173d.f4242l.indexOf("/") > 0) {
                            aVar.f4173d.f4244n = typedArray.getResourceId(index, -1);
                            c0014a.b(89, aVar.f4173d.f4244n);
                            aVar.f4173d.f4243m = -2;
                            c0014a.b(88, -2);
                            break;
                        } else {
                            aVar.f4173d.f4243m = -1;
                            c0014a.b(88, -1);
                            break;
                        }
                    } else {
                        c cVar2 = aVar.f4173d;
                        cVar2.f4243m = typedArray.getInteger(index, cVar2.f4244n);
                        c0014a.b(88, aVar.f4173d.f4243m);
                        break;
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f4162j.get(index));
                    break;
                case 93:
                    c0014a.b(93, typedArray.getDimensionPixelSize(index, aVar.f4174e.N));
                    break;
                case 94:
                    c0014a.b(94, typedArray.getDimensionPixelSize(index, aVar.f4174e.U));
                    break;
                case 95:
                    E(c0014a, typedArray, index, 0);
                    break;
                case 96:
                    E(c0014a, typedArray, index, 1);
                    break;
                case 97:
                    c0014a.b(97, typedArray.getInt(index, aVar.f4174e.f4221q0));
                    break;
                case 98:
                    if (MotionLayout.f3581e1) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.a);
                        aVar.a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f4171b = typedArray.getString(index);
                            break;
                        } else {
                            break;
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f4171b = typedArray.getString(index);
                        break;
                    } else {
                        aVar.a = typedArray.getResourceId(index, aVar.a);
                        break;
                    }
                case 99:
                    c0014a.d(99, typedArray.getBoolean(index, aVar.f4174e.f4204i));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void L(a aVar, int i4, float f4) {
        if (i4 == 19) {
            aVar.f4174e.f4202h = f4;
            return;
        }
        if (i4 == 20) {
            aVar.f4174e.f4229y = f4;
            return;
        }
        if (i4 == 37) {
            aVar.f4174e.f4230z = f4;
            return;
        }
        if (i4 == 60) {
            aVar.f4175f.f4250b = f4;
            return;
        }
        if (i4 == 63) {
            aVar.f4174e.D = f4;
            return;
        }
        if (i4 == 79) {
            aVar.f4173d.f4237g = f4;
            return;
        }
        if (i4 == 85) {
            aVar.f4173d.f4240j = f4;
            return;
        }
        if (i4 != 87) {
            if (i4 == 39) {
                aVar.f4174e.W = f4;
                return;
            }
            if (i4 == 40) {
                aVar.f4174e.V = f4;
                return;
            }
            switch (i4) {
                case 43:
                    aVar.f4172c.f4247d = f4;
                    return;
                case 44:
                    e eVar = aVar.f4175f;
                    eVar.f4262n = f4;
                    eVar.f4261m = true;
                    return;
                case 45:
                    aVar.f4175f.f4251c = f4;
                    return;
                case 46:
                    aVar.f4175f.f4252d = f4;
                    return;
                case 47:
                    aVar.f4175f.f4253e = f4;
                    return;
                case 48:
                    aVar.f4175f.f4254f = f4;
                    return;
                case 49:
                    aVar.f4175f.f4255g = f4;
                    return;
                case 50:
                    aVar.f4175f.f4256h = f4;
                    return;
                case 51:
                    aVar.f4175f.f4258j = f4;
                    return;
                case 52:
                    aVar.f4175f.f4259k = f4;
                    return;
                case 53:
                    aVar.f4175f.f4260l = f4;
                    return;
                default:
                    switch (i4) {
                        case 67:
                            aVar.f4173d.f4239i = f4;
                            return;
                        case 68:
                            aVar.f4172c.f4248e = f4;
                            return;
                        case 69:
                            aVar.f4174e.f4199f0 = f4;
                            return;
                        case 70:
                            aVar.f4174e.f4201g0 = f4;
                            return;
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x");
                            return;
                    }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void M(a aVar, int i4, int i5) {
        if (i4 == 6) {
            aVar.f4174e.E = i5;
            return;
        }
        if (i4 == 7) {
            aVar.f4174e.F = i5;
            return;
        }
        if (i4 == 8) {
            aVar.f4174e.L = i5;
            return;
        }
        if (i4 == 27) {
            aVar.f4174e.G = i5;
            return;
        }
        if (i4 == 28) {
            aVar.f4174e.I = i5;
            return;
        }
        if (i4 == 41) {
            aVar.f4174e.X = i5;
            return;
        }
        if (i4 == 42) {
            aVar.f4174e.Y = i5;
            return;
        }
        if (i4 == 61) {
            aVar.f4174e.B = i5;
            return;
        }
        if (i4 == 62) {
            aVar.f4174e.C = i5;
            return;
        }
        if (i4 == 72) {
            aVar.f4174e.f4203h0 = i5;
            return;
        }
        if (i4 == 73) {
            aVar.f4174e.f4205i0 = i5;
            return;
        }
        switch (i4) {
            case 2:
                aVar.f4174e.K = i5;
                return;
            case 11:
                aVar.f4174e.R = i5;
                return;
            case 12:
                aVar.f4174e.S = i5;
                return;
            case 13:
                aVar.f4174e.O = i5;
                return;
            case 14:
                aVar.f4174e.Q = i5;
                return;
            case 15:
                aVar.f4174e.T = i5;
                return;
            case 16:
                aVar.f4174e.P = i5;
                return;
            case 17:
                aVar.f4174e.f4198f = i5;
                return;
            case 18:
                aVar.f4174e.f4200g = i5;
                return;
            case 31:
                aVar.f4174e.M = i5;
                return;
            case 34:
                aVar.f4174e.J = i5;
                return;
            case 38:
                aVar.a = i5;
                return;
            case 64:
                aVar.f4173d.f4232b = i5;
                return;
            case 66:
                aVar.f4173d.f4236f = i5;
                return;
            case 76:
                aVar.f4173d.f4235e = i5;
                return;
            case 78:
                aVar.f4172c.f4246c = i5;
                return;
            case 93:
                aVar.f4174e.N = i5;
                return;
            case 94:
                aVar.f4174e.U = i5;
                return;
            case 97:
                aVar.f4174e.f4221q0 = i5;
                return;
            default:
                switch (i4) {
                    case 21:
                        aVar.f4174e.f4196e = i5;
                        return;
                    case 22:
                        aVar.f4172c.f4245b = i5;
                        return;
                    case 23:
                        aVar.f4174e.f4194d = i5;
                        return;
                    case 24:
                        aVar.f4174e.H = i5;
                        return;
                    default:
                        switch (i4) {
                            case 54:
                                aVar.f4174e.Z = i5;
                                return;
                            case 55:
                                aVar.f4174e.f4189a0 = i5;
                                return;
                            case 56:
                                aVar.f4174e.f4191b0 = i5;
                                return;
                            case 57:
                                aVar.f4174e.f4193c0 = i5;
                                return;
                            case 58:
                                aVar.f4174e.f4195d0 = i5;
                                return;
                            case 59:
                                aVar.f4174e.f4197e0 = i5;
                                return;
                            default:
                                switch (i4) {
                                    case 82:
                                        aVar.f4173d.f4233c = i5;
                                        return;
                                    case 83:
                                        aVar.f4175f.f4257i = i5;
                                        return;
                                    case 84:
                                        aVar.f4173d.f4241k = i5;
                                        return;
                                    default:
                                        switch (i4) {
                                            case 87:
                                                return;
                                            case 88:
                                                aVar.f4173d.f4243m = i5;
                                                return;
                                            case 89:
                                                aVar.f4173d.f4244n = i5;
                                                return;
                                            default:
                                                Log.w("ConstraintSet", "Unknown attribute 0x");
                                                return;
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void N(a aVar, int i4, String str) {
        if (i4 == 5) {
            aVar.f4174e.A = str;
            return;
        }
        if (i4 == 65) {
            aVar.f4173d.f4234d = str;
            return;
        }
        if (i4 == 74) {
            C0015b c0015b = aVar.f4174e;
            c0015b.f4211l0 = str;
            c0015b.f4209k0 = null;
        } else if (i4 == 77) {
            aVar.f4174e.f4213m0 = str;
        } else if (i4 != 87) {
            if (i4 != 90) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f4173d.f4242l = str;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void O(a aVar, int i4, boolean z4) {
        if (i4 == 44) {
            aVar.f4175f.f4261m = z4;
            return;
        }
        if (i4 == 75) {
            aVar.f4174e.f4219p0 = z4;
            return;
        }
        if (i4 != 87) {
            if (i4 == 80) {
                aVar.f4174e.f4215n0 = z4;
            } else if (i4 != 81) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f4174e.f4217o0 = z4;
            }
        }
    }

    public static a m(Context context, XmlPullParser xmlPullParser) {
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(asAttributeSet, androidx.constraintlayout.widget.e.f4329n3);
        I(aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private int[] r(View view, String str) {
        int i4;
        Object h4;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i5 = 0;
        int i6 = 0;
        while (i5 < split.length) {
            String trim = split[i5].trim();
            try {
                i4 = androidx.constraintlayout.widget.d.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i4 = 0;
            }
            if (i4 == 0) {
                i4 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i4 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (h4 = ((ConstraintLayout) view.getParent()).h(0, trim)) != null && (h4 instanceof Integer)) {
                i4 = ((Integer) h4).intValue();
            }
            iArr[i6] = i4;
            i5++;
            i6++;
        }
        return i6 != split.length ? Arrays.copyOf(iArr, i6) : iArr;
    }

    private a s(Context context, AttributeSet attributeSet, boolean z4) {
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z4 ? androidx.constraintlayout.widget.e.f4329n3 : androidx.constraintlayout.widget.e.f4315l);
        H(aVar, obtainStyledAttributes, z4);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private a t(int i4) {
        if (!this.f4170h.containsKey(Integer.valueOf(i4))) {
            this.f4170h.put(Integer.valueOf(i4), new a());
        }
        return (a) this.f4170h.get(Integer.valueOf(i4));
    }

    public int A(int i4) {
        return t(i4).f4174e.f4194d;
    }

    public void B(Context context, int i4) {
        XmlResourceParser xml = context.getResources().getXml(i4);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    a s4 = s(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        s4.f4174e.a = true;
                    }
                    this.f4170h.put(Integer.valueOf(s4.a), s4);
                }
            }
        } catch (IOException e4) {
            Log.e("ConstraintSet", "Error parsing resource: " + i4, e4);
        } catch (XmlPullParserException e5) {
            Log.e("ConstraintSet", "Error parsing resource: " + i4, e5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x01d3, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void C(android.content.Context r12, org.xmlpull.v1.XmlPullParser r13) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.b.C(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public void J(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = constraintLayout.getChildAt(i4);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f4169g && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f4170h.containsKey(Integer.valueOf(id))) {
                this.f4170h.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f4170h.get(Integer.valueOf(id));
            if (aVar != null) {
                if (!aVar.f4174e.f4190b) {
                    aVar.g(id, layoutParams);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.f4174e.f4209k0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f4174e.f4219p0 = barrier.getAllowsGoneWidget();
                            aVar.f4174e.f4203h0 = barrier.getType();
                            aVar.f4174e.f4205i0 = barrier.getMargin();
                        }
                    }
                    aVar.f4174e.f4190b = true;
                }
                d dVar = aVar.f4172c;
                if (!dVar.a) {
                    dVar.f4245b = childAt.getVisibility();
                    aVar.f4172c.f4247d = childAt.getAlpha();
                    aVar.f4172c.a = true;
                }
                e eVar = aVar.f4175f;
                if (!eVar.a) {
                    eVar.a = true;
                    eVar.f4250b = childAt.getRotation();
                    aVar.f4175f.f4251c = childAt.getRotationX();
                    aVar.f4175f.f4252d = childAt.getRotationY();
                    aVar.f4175f.f4253e = childAt.getScaleX();
                    aVar.f4175f.f4254f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        e eVar2 = aVar.f4175f;
                        eVar2.f4255g = pivotX;
                        eVar2.f4256h = pivotY;
                    }
                    aVar.f4175f.f4258j = childAt.getTranslationX();
                    aVar.f4175f.f4259k = childAt.getTranslationY();
                    aVar.f4175f.f4260l = childAt.getTranslationZ();
                    e eVar3 = aVar.f4175f;
                    if (eVar3.f4261m) {
                        eVar3.f4262n = childAt.getElevation();
                    }
                }
            }
        }
    }

    public void K(b bVar) {
        for (Integer num : bVar.f4170h.keySet()) {
            num.intValue();
            a aVar = (a) bVar.f4170h.get(num);
            if (!this.f4170h.containsKey(num)) {
                this.f4170h.put(num, new a());
            }
            a aVar2 = (a) this.f4170h.get(num);
            if (aVar2 != null) {
                C0015b c0015b = aVar2.f4174e;
                if (!c0015b.f4190b) {
                    c0015b.a(aVar.f4174e);
                }
                d dVar = aVar2.f4172c;
                if (!dVar.a) {
                    dVar.a(aVar.f4172c);
                }
                e eVar = aVar2.f4175f;
                if (!eVar.a) {
                    eVar.a(aVar.f4175f);
                }
                c cVar = aVar2.f4173d;
                if (!cVar.a) {
                    cVar.a(aVar.f4173d);
                }
                for (String str : aVar.f4176g.keySet()) {
                    if (!aVar2.f4176g.containsKey(str)) {
                        aVar2.f4176g.put(str, (ConstraintAttribute) aVar.f4176g.get(str));
                    }
                }
            }
        }
    }

    public void P(boolean z4) {
        this.f4169g = z4;
    }

    public void Q(String str) {
        this.f4166d = str.split(",");
        int i4 = 0;
        while (true) {
            String[] strArr = this.f4166d;
            if (i4 >= strArr.length) {
                return;
            }
            strArr[i4] = strArr[i4].trim();
            i4++;
        }
    }

    public void R(boolean z4) {
        this.a = z4;
    }

    public void g(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = constraintLayout.getChildAt(i4);
            int id = childAt.getId();
            if (!this.f4170h.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.d(childAt));
            } else {
                if (this.f4169g && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f4170h.containsKey(Integer.valueOf(id)) && (aVar = (a) this.f4170h.get(Integer.valueOf(id))) != null) {
                    ConstraintAttribute.j(childAt, aVar.f4176g);
                }
            }
        }
    }

    public void h(b bVar) {
        for (a aVar : bVar.f4170h.values()) {
            if (aVar.f4177h != null) {
                if (aVar.f4171b == null) {
                    aVar.f4177h.e(u(aVar.a));
                } else {
                    Iterator it = this.f4170h.keySet().iterator();
                    while (it.hasNext()) {
                        a u2 = u(((Integer) it.next()).intValue());
                        String str = u2.f4174e.f4213m0;
                        if (str != null && aVar.f4171b.matches(str)) {
                            aVar.f4177h.e(u2);
                            u2.f4176g.putAll((HashMap) aVar.f4176g.clone());
                        }
                    }
                }
            }
        }
    }

    public void i(ConstraintLayout constraintLayout) {
        k(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void j(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        a aVar;
        int id = constraintHelper.getId();
        if (this.f4170h.containsKey(Integer.valueOf(id)) && (aVar = (a) this.f4170h.get(Integer.valueOf(id))) != null && (constraintWidget instanceof u.b)) {
            constraintHelper.p(aVar, (u.b) constraintWidget, layoutParams, sparseArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(ConstraintLayout constraintLayout, boolean z4) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f4170h.keySet());
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = constraintLayout.getChildAt(i4);
            int id = childAt.getId();
            if (!this.f4170h.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.d(childAt));
            } else {
                if (this.f4169g && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f4170h.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = (a) this.f4170h.get(Integer.valueOf(id));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.f4174e.f4207j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(aVar.f4174e.f4203h0);
                                barrier.setMargin(aVar.f4174e.f4205i0);
                                barrier.setAllowsGoneWidget(aVar.f4174e.f4219p0);
                                C0015b c0015b = aVar.f4174e;
                                int[] iArr = c0015b.f4209k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = c0015b.f4211l0;
                                    if (str != null) {
                                        c0015b.f4209k0 = r(barrier, str);
                                        barrier.setReferencedIds(aVar.f4174e.f4209k0);
                                    }
                                }
                            }
                            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                            layoutParams.c();
                            aVar.e(layoutParams);
                            if (z4) {
                                ConstraintAttribute.j(childAt, aVar.f4176g);
                            }
                            childAt.setLayoutParams(layoutParams);
                            d dVar = aVar.f4172c;
                            if (dVar.f4246c == 0) {
                                childAt.setVisibility(dVar.f4245b);
                            }
                            childAt.setAlpha(aVar.f4172c.f4247d);
                            childAt.setRotation(aVar.f4175f.f4250b);
                            childAt.setRotationX(aVar.f4175f.f4251c);
                            childAt.setRotationY(aVar.f4175f.f4252d);
                            childAt.setScaleX(aVar.f4175f.f4253e);
                            childAt.setScaleY(aVar.f4175f.f4254f);
                            e eVar = aVar.f4175f;
                            if (eVar.f4257i != -1) {
                                if (((View) childAt.getParent()).findViewById(aVar.f4175f.f4257i) != null) {
                                    float top = (r4.getTop() + r4.getBottom()) / 2.0f;
                                    float left = (r4.getLeft() + r4.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(left - childAt.getLeft());
                                        childAt.setPivotY(top - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f4255g)) {
                                    childAt.setPivotX(aVar.f4175f.f4255g);
                                }
                                if (!Float.isNaN(aVar.f4175f.f4256h)) {
                                    childAt.setPivotY(aVar.f4175f.f4256h);
                                }
                            }
                            childAt.setTranslationX(aVar.f4175f.f4258j);
                            childAt.setTranslationY(aVar.f4175f.f4259k);
                            childAt.setTranslationZ(aVar.f4175f.f4260l);
                            e eVar2 = aVar.f4175f;
                            if (eVar2.f4261m) {
                                childAt.setElevation(eVar2.f4262n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar2 = (a) this.f4170h.get(num);
            if (aVar2 != null) {
                if (aVar2.f4174e.f4207j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    C0015b c0015b2 = aVar2.f4174e;
                    int[] iArr2 = c0015b2.f4209k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = c0015b2.f4211l0;
                        if (str2 != null) {
                            c0015b2.f4209k0 = r(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f4174e.f4209k0);
                        }
                    }
                    barrier2.setType(aVar2.f4174e.f4203h0);
                    barrier2.setMargin(aVar2.f4174e.f4205i0);
                    ConstraintLayout.LayoutParams generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.w();
                    aVar2.e(generateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, generateDefaultLayoutParams);
                }
                if (aVar2.f4174e.a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.LayoutParams generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.e(generateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, generateDefaultLayoutParams2);
                }
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt2 = constraintLayout.getChildAt(i5);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).j(constraintLayout);
            }
        }
    }

    public void l(int i4, ConstraintLayout.LayoutParams layoutParams) {
        a aVar;
        if (!this.f4170h.containsKey(Integer.valueOf(i4)) || (aVar = (a) this.f4170h.get(Integer.valueOf(i4))) == null) {
            return;
        }
        aVar.e(layoutParams);
    }

    public void n(Context context, int i4) {
        o((ConstraintLayout) LayoutInflater.from(context).inflate(i4, (ViewGroup) null));
    }

    public void o(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f4170h.clear();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = constraintLayout.getChildAt(i4);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f4169g && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f4170h.containsKey(Integer.valueOf(id))) {
                this.f4170h.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f4170h.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f4176g = ConstraintAttribute.b(this.f4168f, childAt);
                aVar.g(id, layoutParams);
                aVar.f4172c.f4245b = childAt.getVisibility();
                aVar.f4172c.f4247d = childAt.getAlpha();
                aVar.f4175f.f4250b = childAt.getRotation();
                aVar.f4175f.f4251c = childAt.getRotationX();
                aVar.f4175f.f4252d = childAt.getRotationY();
                aVar.f4175f.f4253e = childAt.getScaleX();
                aVar.f4175f.f4254f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f4175f;
                    eVar.f4255g = pivotX;
                    eVar.f4256h = pivotY;
                }
                aVar.f4175f.f4258j = childAt.getTranslationX();
                aVar.f4175f.f4259k = childAt.getTranslationY();
                aVar.f4175f.f4260l = childAt.getTranslationZ();
                e eVar2 = aVar.f4175f;
                if (eVar2.f4261m) {
                    eVar2.f4262n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f4174e.f4219p0 = barrier.getAllowsGoneWidget();
                    aVar.f4174e.f4209k0 = barrier.getReferencedIds();
                    aVar.f4174e.f4203h0 = barrier.getType();
                    aVar.f4174e.f4205i0 = barrier.getMargin();
                }
            }
        }
    }

    public void p(b bVar) {
        this.f4170h.clear();
        for (Integer num : bVar.f4170h.keySet()) {
            a aVar = (a) bVar.f4170h.get(num);
            if (aVar != null) {
                this.f4170h.put(num, aVar.clone());
            }
        }
    }

    public void q(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f4170h.clear();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = constraints.getChildAt(i4);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f4169g && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f4170h.containsKey(Integer.valueOf(id))) {
                this.f4170h.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f4170h.get(Integer.valueOf(id));
            if (aVar != null) {
                if (childAt instanceof ConstraintHelper) {
                    aVar.i((ConstraintHelper) childAt, id, layoutParams);
                }
                aVar.h(id, layoutParams);
            }
        }
    }

    public a u(int i4) {
        if (this.f4170h.containsKey(Integer.valueOf(i4))) {
            return (a) this.f4170h.get(Integer.valueOf(i4));
        }
        return null;
    }

    public int v(int i4) {
        return t(i4).f4174e.f4196e;
    }

    public int[] w() {
        Integer[] numArr = (Integer[]) this.f4170h.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            iArr[i4] = numArr[i4].intValue();
        }
        return iArr;
    }

    public a x(int i4) {
        return t(i4);
    }

    public int y(int i4) {
        return t(i4).f4172c.f4245b;
    }

    public int z(int i4) {
        return t(i4).f4172c.f4246c;
    }
}
