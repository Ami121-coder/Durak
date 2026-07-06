package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.b0;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.i;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: z, reason: collision with root package name */
    private static f f4055z;

    /* renamed from: b, reason: collision with root package name */
    SparseArray f4056b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList f4057c;

    /* renamed from: d, reason: collision with root package name */
    protected androidx.constraintlayout.core.widgets.d f4058d;

    /* renamed from: e, reason: collision with root package name */
    private int f4059e;

    /* renamed from: f, reason: collision with root package name */
    private int f4060f;

    /* renamed from: g, reason: collision with root package name */
    private int f4061g;

    /* renamed from: h, reason: collision with root package name */
    private int f4062h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f4063i;

    /* renamed from: j, reason: collision with root package name */
    private int f4064j;

    /* renamed from: k, reason: collision with root package name */
    private androidx.constraintlayout.widget.b f4065k;

    /* renamed from: l, reason: collision with root package name */
    protected androidx.constraintlayout.widget.a f4066l;

    /* renamed from: m, reason: collision with root package name */
    private int f4067m;

    /* renamed from: n, reason: collision with root package name */
    private HashMap f4068n;

    /* renamed from: o, reason: collision with root package name */
    private int f4069o;

    /* renamed from: p, reason: collision with root package name */
    private int f4070p;

    /* renamed from: q, reason: collision with root package name */
    int f4071q;

    /* renamed from: r, reason: collision with root package name */
    int f4072r;

    /* renamed from: s, reason: collision with root package name */
    int f4073s;

    /* renamed from: t, reason: collision with root package name */
    int f4074t;

    /* renamed from: u, reason: collision with root package name */
    private SparseArray f4075u;

    /* renamed from: v, reason: collision with root package name */
    b f4076v;

    /* renamed from: w, reason: collision with root package name */
    private int f4077w;

    /* renamed from: x, reason: collision with root package name */
    private int f4078x;

    /* renamed from: y, reason: collision with root package name */
    private ArrayList f4079y;

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int A;
        public int B;
        public int C;
        public int D;
        boolean E;
        boolean F;
        public float G;
        public float H;
        public String I;
        float J;
        int K;
        public float L;
        public float M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public float V;
        public float W;
        public int X;
        public int Y;
        public int Z;
        public int a;

        /* renamed from: a0, reason: collision with root package name */
        public boolean f4080a0;

        /* renamed from: b, reason: collision with root package name */
        public int f4081b;

        /* renamed from: b0, reason: collision with root package name */
        public boolean f4082b0;

        /* renamed from: c, reason: collision with root package name */
        public float f4083c;

        /* renamed from: c0, reason: collision with root package name */
        public String f4084c0;

        /* renamed from: d, reason: collision with root package name */
        public boolean f4085d;

        /* renamed from: d0, reason: collision with root package name */
        public int f4086d0;

        /* renamed from: e, reason: collision with root package name */
        public int f4087e;

        /* renamed from: e0, reason: collision with root package name */
        boolean f4088e0;

        /* renamed from: f, reason: collision with root package name */
        public int f4089f;

        /* renamed from: f0, reason: collision with root package name */
        boolean f4090f0;

        /* renamed from: g, reason: collision with root package name */
        public int f4091g;

        /* renamed from: g0, reason: collision with root package name */
        boolean f4092g0;

        /* renamed from: h, reason: collision with root package name */
        public int f4093h;

        /* renamed from: h0, reason: collision with root package name */
        boolean f4094h0;

        /* renamed from: i, reason: collision with root package name */
        public int f4095i;

        /* renamed from: i0, reason: collision with root package name */
        boolean f4096i0;

        /* renamed from: j, reason: collision with root package name */
        public int f4097j;

        /* renamed from: j0, reason: collision with root package name */
        boolean f4098j0;

        /* renamed from: k, reason: collision with root package name */
        public int f4099k;

        /* renamed from: k0, reason: collision with root package name */
        boolean f4100k0;

        /* renamed from: l, reason: collision with root package name */
        public int f4101l;

        /* renamed from: l0, reason: collision with root package name */
        int f4102l0;

        /* renamed from: m, reason: collision with root package name */
        public int f4103m;

        /* renamed from: m0, reason: collision with root package name */
        int f4104m0;

        /* renamed from: n, reason: collision with root package name */
        public int f4105n;

        /* renamed from: n0, reason: collision with root package name */
        int f4106n0;

        /* renamed from: o, reason: collision with root package name */
        public int f4107o;

        /* renamed from: o0, reason: collision with root package name */
        int f4108o0;

        /* renamed from: p, reason: collision with root package name */
        public int f4109p;

        /* renamed from: p0, reason: collision with root package name */
        int f4110p0;

        /* renamed from: q, reason: collision with root package name */
        public int f4111q;

        /* renamed from: q0, reason: collision with root package name */
        int f4112q0;

        /* renamed from: r, reason: collision with root package name */
        public float f4113r;
        float r0;

        /* renamed from: s, reason: collision with root package name */
        public int f4114s;

        /* renamed from: s0, reason: collision with root package name */
        int f4115s0;

        /* renamed from: t, reason: collision with root package name */
        public int f4116t;

        /* renamed from: t0, reason: collision with root package name */
        int f4117t0;

        /* renamed from: u, reason: collision with root package name */
        public int f4118u;

        /* renamed from: u0, reason: collision with root package name */
        float f4119u0;

        /* renamed from: v, reason: collision with root package name */
        public int f4120v;

        /* renamed from: v0, reason: collision with root package name */
        ConstraintWidget f4121v0;

        /* renamed from: w, reason: collision with root package name */
        public int f4122w;

        /* renamed from: w0, reason: collision with root package name */
        public boolean f4123w0;

        /* renamed from: x, reason: collision with root package name */
        public int f4124x;

        /* renamed from: y, reason: collision with root package name */
        public int f4125y;

        /* renamed from: z, reason: collision with root package name */
        public int f4126z;

        /* loaded from: classes.dex */
        private static class a {
            public static final SparseIntArray a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                a = sparseIntArray;
                sparseIntArray.append(e.O2, 64);
                sparseIntArray.append(e.f4346r2, 65);
                sparseIntArray.append(e.A2, 8);
                sparseIntArray.append(e.B2, 9);
                sparseIntArray.append(e.D2, 10);
                sparseIntArray.append(e.E2, 11);
                sparseIntArray.append(e.K2, 12);
                sparseIntArray.append(e.J2, 13);
                sparseIntArray.append(e.f4299h2, 14);
                sparseIntArray.append(e.f4294g2, 15);
                sparseIntArray.append(e.c2, 16);
                sparseIntArray.append(e.f4284e2, 52);
                sparseIntArray.append(e.f4280d2, 53);
                sparseIntArray.append(e.f4304i2, 2);
                sparseIntArray.append(e.f4313k2, 3);
                sparseIntArray.append(e.j2, 4);
                sparseIntArray.append(e.T2, 49);
                sparseIntArray.append(e.U2, 50);
                sparseIntArray.append(e.o2, 5);
                sparseIntArray.append(e.f4337p2, 6);
                sparseIntArray.append(e.f4342q2, 7);
                sparseIntArray.append(e.X1, 67);
                sparseIntArray.append(e.f4293g1, 1);
                sparseIntArray.append(e.F2, 17);
                sparseIntArray.append(e.G2, 18);
                sparseIntArray.append(e.f4328n2, 19);
                sparseIntArray.append(e.f4323m2, 20);
                sparseIntArray.append(e.Y2, 21);
                sparseIntArray.append(e.f4271b3, 22);
                sparseIntArray.append(e.Z2, 23);
                sparseIntArray.append(e.W2, 24);
                sparseIntArray.append(e.a3, 25);
                sparseIntArray.append(e.X2, 26);
                sparseIntArray.append(e.V2, 55);
                sparseIntArray.append(e.f4276c3, 54);
                sparseIntArray.append(e.w2, 29);
                sparseIntArray.append(e.L2, 30);
                sparseIntArray.append(e.f4318l2, 44);
                sparseIntArray.append(e.f4379y2, 45);
                sparseIntArray.append(e.N2, 46);
                sparseIntArray.append(e.f4375x2, 47);
                sparseIntArray.append(e.M2, 48);
                sparseIntArray.append(e.f4266a2, 27);
                sparseIntArray.append(e.Z1, 28);
                sparseIntArray.append(e.P2, 31);
                sparseIntArray.append(e.f4352s2, 32);
                sparseIntArray.append(e.R2, 33);
                sparseIntArray.append(e.Q2, 34);
                sparseIntArray.append(e.S2, 35);
                sparseIntArray.append(e.u2, 36);
                sparseIntArray.append(e.f4357t2, 37);
                sparseIntArray.append(e.f4367v2, 38);
                sparseIntArray.append(e.f4384z2, 39);
                sparseIntArray.append(e.I2, 40);
                sparseIntArray.append(e.C2, 41);
                sparseIntArray.append(e.f4289f2, 42);
                sparseIntArray.append(e.b2, 43);
                sparseIntArray.append(e.H2, 51);
                sparseIntArray.append(e.f4285e3, 66);
            }
        }

        public LayoutParams(int i4, int i5) {
            super(i4, i5);
            this.a = -1;
            this.f4081b = -1;
            this.f4083c = -1.0f;
            this.f4085d = true;
            this.f4087e = -1;
            this.f4089f = -1;
            this.f4091g = -1;
            this.f4093h = -1;
            this.f4095i = -1;
            this.f4097j = -1;
            this.f4099k = -1;
            this.f4101l = -1;
            this.f4103m = -1;
            this.f4105n = -1;
            this.f4107o = -1;
            this.f4109p = -1;
            this.f4111q = 0;
            this.f4113r = 0.0f;
            this.f4114s = -1;
            this.f4116t = -1;
            this.f4118u = -1;
            this.f4120v = -1;
            this.f4122w = RecyclerView.UNDEFINED_DURATION;
            this.f4124x = RecyclerView.UNDEFINED_DURATION;
            this.f4125y = RecyclerView.UNDEFINED_DURATION;
            this.f4126z = RecyclerView.UNDEFINED_DURATION;
            this.A = RecyclerView.UNDEFINED_DURATION;
            this.B = RecyclerView.UNDEFINED_DURATION;
            this.C = RecyclerView.UNDEFINED_DURATION;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f4080a0 = false;
            this.f4082b0 = false;
            this.f4084c0 = null;
            this.f4086d0 = 0;
            this.f4088e0 = true;
            this.f4090f0 = true;
            this.f4092g0 = false;
            this.f4094h0 = false;
            this.f4096i0 = false;
            this.f4098j0 = false;
            this.f4100k0 = false;
            this.f4102l0 = -1;
            this.f4104m0 = -1;
            this.f4106n0 = -1;
            this.f4108o0 = -1;
            this.f4110p0 = RecyclerView.UNDEFINED_DURATION;
            this.f4112q0 = RecyclerView.UNDEFINED_DURATION;
            this.r0 = 0.5f;
            this.f4121v0 = new ConstraintWidget();
            this.f4123w0 = false;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = -1;
            this.f4081b = -1;
            this.f4083c = -1.0f;
            this.f4085d = true;
            this.f4087e = -1;
            this.f4089f = -1;
            this.f4091g = -1;
            this.f4093h = -1;
            this.f4095i = -1;
            this.f4097j = -1;
            this.f4099k = -1;
            this.f4101l = -1;
            this.f4103m = -1;
            this.f4105n = -1;
            this.f4107o = -1;
            this.f4109p = -1;
            this.f4111q = 0;
            this.f4113r = 0.0f;
            this.f4114s = -1;
            this.f4116t = -1;
            this.f4118u = -1;
            this.f4120v = -1;
            this.f4122w = RecyclerView.UNDEFINED_DURATION;
            this.f4124x = RecyclerView.UNDEFINED_DURATION;
            this.f4125y = RecyclerView.UNDEFINED_DURATION;
            this.f4126z = RecyclerView.UNDEFINED_DURATION;
            this.A = RecyclerView.UNDEFINED_DURATION;
            this.B = RecyclerView.UNDEFINED_DURATION;
            this.C = RecyclerView.UNDEFINED_DURATION;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f4080a0 = false;
            this.f4082b0 = false;
            this.f4084c0 = null;
            this.f4086d0 = 0;
            this.f4088e0 = true;
            this.f4090f0 = true;
            this.f4092g0 = false;
            this.f4094h0 = false;
            this.f4096i0 = false;
            this.f4098j0 = false;
            this.f4100k0 = false;
            this.f4102l0 = -1;
            this.f4104m0 = -1;
            this.f4106n0 = -1;
            this.f4108o0 = -1;
            this.f4110p0 = RecyclerView.UNDEFINED_DURATION;
            this.f4112q0 = RecyclerView.UNDEFINED_DURATION;
            this.r0 = 0.5f;
            this.f4121v0 = new ConstraintWidget();
            this.f4123w0 = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.f4288f1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                int i5 = a.a.get(index);
                switch (i5) {
                    case 1:
                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                        break;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f4109p);
                        this.f4109p = resourceId;
                        if (resourceId == -1) {
                            this.f4109p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f4111q = obtainStyledAttributes.getDimensionPixelSize(index, this.f4111q);
                        break;
                    case 4:
                        float f4 = obtainStyledAttributes.getFloat(index, this.f4113r) % 360.0f;
                        this.f4113r = f4;
                        if (f4 < 0.0f) {
                            this.f4113r = (360.0f - f4) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.a = obtainStyledAttributes.getDimensionPixelOffset(index, this.a);
                        break;
                    case 6:
                        this.f4081b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4081b);
                        break;
                    case 7:
                        this.f4083c = obtainStyledAttributes.getFloat(index, this.f4083c);
                        break;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f4087e);
                        this.f4087e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f4087e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f4089f);
                        this.f4089f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f4089f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f4091g);
                        this.f4091g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f4091g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f4093h);
                        this.f4093h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f4093h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f4095i);
                        this.f4095i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f4095i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f4097j);
                        this.f4097j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f4097j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f4099k);
                        this.f4099k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f4099k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f4101l);
                        this.f4101l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f4101l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f4103m);
                        this.f4103m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f4103m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f4114s);
                        this.f4114s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f4114s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f4116t);
                        this.f4116t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f4116t = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f4118u);
                        this.f4118u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f4118u = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f4120v);
                        this.f4120v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f4120v = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f4122w = obtainStyledAttributes.getDimensionPixelSize(index, this.f4122w);
                        break;
                    case 22:
                        this.f4124x = obtainStyledAttributes.getDimensionPixelSize(index, this.f4124x);
                        break;
                    case 23:
                        this.f4125y = obtainStyledAttributes.getDimensionPixelSize(index, this.f4125y);
                        break;
                    case 24:
                        this.f4126z = obtainStyledAttributes.getDimensionPixelSize(index, this.f4126z);
                        break;
                    case 25:
                        this.A = obtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = obtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.f4080a0 = obtainStyledAttributes.getBoolean(index, this.f4080a0);
                        break;
                    case 28:
                        this.f4082b0 = obtainStyledAttributes.getBoolean(index, this.f4082b0);
                        break;
                    case 29:
                        this.G = obtainStyledAttributes.getFloat(index, this.G);
                        break;
                    case 30:
                        this.H = obtainStyledAttributes.getFloat(index, this.H);
                        break;
                    case 31:
                        int i6 = obtainStyledAttributes.getInt(index, 0);
                        this.P = i6;
                        if (i6 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i7 = obtainStyledAttributes.getInt(index, 0);
                        this.Q = i7;
                        if (i7 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.R) == -2) {
                                this.R = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.T) == -2) {
                                this.T = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.V = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.V));
                        this.P = 2;
                        break;
                    case 36:
                        try {
                            this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.S) == -2) {
                                this.S = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.U) == -2) {
                                this.U = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.W = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.W));
                        this.Q = 2;
                        break;
                    default:
                        switch (i5) {
                            case 44:
                                androidx.constraintlayout.widget.b.G(this, obtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.L = obtainStyledAttributes.getFloat(index, this.L);
                                break;
                            case 46:
                                this.M = obtainStyledAttributes.getFloat(index, this.M);
                                break;
                            case 47:
                                this.N = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.O = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.X = obtainStyledAttributes.getDimensionPixelOffset(index, this.X);
                                break;
                            case 50:
                                this.Y = obtainStyledAttributes.getDimensionPixelOffset(index, this.Y);
                                break;
                            case 51:
                                this.f4084c0 = obtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = obtainStyledAttributes.getResourceId(index, this.f4105n);
                                this.f4105n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f4105n = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                int resourceId16 = obtainStyledAttributes.getResourceId(index, this.f4107o);
                                this.f4107o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f4107o = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                this.D = obtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                break;
                            case 55:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            default:
                                switch (i5) {
                                    case 64:
                                        androidx.constraintlayout.widget.b.E(this, obtainStyledAttributes, index, 0);
                                        this.E = true;
                                        break;
                                    case 65:
                                        androidx.constraintlayout.widget.b.E(this, obtainStyledAttributes, index, 1);
                                        this.F = true;
                                        break;
                                    case 66:
                                        this.f4086d0 = obtainStyledAttributes.getInt(index, this.f4086d0);
                                        break;
                                    case 67:
                                        this.f4085d = obtainStyledAttributes.getBoolean(index, this.f4085d);
                                        break;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
            c();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = -1;
            this.f4081b = -1;
            this.f4083c = -1.0f;
            this.f4085d = true;
            this.f4087e = -1;
            this.f4089f = -1;
            this.f4091g = -1;
            this.f4093h = -1;
            this.f4095i = -1;
            this.f4097j = -1;
            this.f4099k = -1;
            this.f4101l = -1;
            this.f4103m = -1;
            this.f4105n = -1;
            this.f4107o = -1;
            this.f4109p = -1;
            this.f4111q = 0;
            this.f4113r = 0.0f;
            this.f4114s = -1;
            this.f4116t = -1;
            this.f4118u = -1;
            this.f4120v = -1;
            this.f4122w = RecyclerView.UNDEFINED_DURATION;
            this.f4124x = RecyclerView.UNDEFINED_DURATION;
            this.f4125y = RecyclerView.UNDEFINED_DURATION;
            this.f4126z = RecyclerView.UNDEFINED_DURATION;
            this.A = RecyclerView.UNDEFINED_DURATION;
            this.B = RecyclerView.UNDEFINED_DURATION;
            this.C = RecyclerView.UNDEFINED_DURATION;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f4080a0 = false;
            this.f4082b0 = false;
            this.f4084c0 = null;
            this.f4086d0 = 0;
            this.f4088e0 = true;
            this.f4090f0 = true;
            this.f4092g0 = false;
            this.f4094h0 = false;
            this.f4096i0 = false;
            this.f4098j0 = false;
            this.f4100k0 = false;
            this.f4102l0 = -1;
            this.f4104m0 = -1;
            this.f4106n0 = -1;
            this.f4108o0 = -1;
            this.f4110p0 = RecyclerView.UNDEFINED_DURATION;
            this.f4112q0 = RecyclerView.UNDEFINED_DURATION;
            this.r0 = 0.5f;
            this.f4121v0 = new ConstraintWidget();
            this.f4123w0 = false;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
                ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
                ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
                setMarginStart(marginLayoutParams.getMarginStart());
                setMarginEnd(marginLayoutParams.getMarginEnd());
            }
            if (layoutParams instanceof LayoutParams) {
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                this.a = layoutParams2.a;
                this.f4081b = layoutParams2.f4081b;
                this.f4083c = layoutParams2.f4083c;
                this.f4085d = layoutParams2.f4085d;
                this.f4087e = layoutParams2.f4087e;
                this.f4089f = layoutParams2.f4089f;
                this.f4091g = layoutParams2.f4091g;
                this.f4093h = layoutParams2.f4093h;
                this.f4095i = layoutParams2.f4095i;
                this.f4097j = layoutParams2.f4097j;
                this.f4099k = layoutParams2.f4099k;
                this.f4101l = layoutParams2.f4101l;
                this.f4103m = layoutParams2.f4103m;
                this.f4105n = layoutParams2.f4105n;
                this.f4107o = layoutParams2.f4107o;
                this.f4109p = layoutParams2.f4109p;
                this.f4111q = layoutParams2.f4111q;
                this.f4113r = layoutParams2.f4113r;
                this.f4114s = layoutParams2.f4114s;
                this.f4116t = layoutParams2.f4116t;
                this.f4118u = layoutParams2.f4118u;
                this.f4120v = layoutParams2.f4120v;
                this.f4122w = layoutParams2.f4122w;
                this.f4124x = layoutParams2.f4124x;
                this.f4125y = layoutParams2.f4125y;
                this.f4126z = layoutParams2.f4126z;
                this.A = layoutParams2.A;
                this.B = layoutParams2.B;
                this.C = layoutParams2.C;
                this.D = layoutParams2.D;
                this.G = layoutParams2.G;
                this.H = layoutParams2.H;
                this.I = layoutParams2.I;
                this.J = layoutParams2.J;
                this.K = layoutParams2.K;
                this.L = layoutParams2.L;
                this.M = layoutParams2.M;
                this.N = layoutParams2.N;
                this.O = layoutParams2.O;
                this.f4080a0 = layoutParams2.f4080a0;
                this.f4082b0 = layoutParams2.f4082b0;
                this.P = layoutParams2.P;
                this.Q = layoutParams2.Q;
                this.R = layoutParams2.R;
                this.T = layoutParams2.T;
                this.S = layoutParams2.S;
                this.U = layoutParams2.U;
                this.V = layoutParams2.V;
                this.W = layoutParams2.W;
                this.X = layoutParams2.X;
                this.Y = layoutParams2.Y;
                this.Z = layoutParams2.Z;
                this.f4088e0 = layoutParams2.f4088e0;
                this.f4090f0 = layoutParams2.f4090f0;
                this.f4092g0 = layoutParams2.f4092g0;
                this.f4094h0 = layoutParams2.f4094h0;
                this.f4102l0 = layoutParams2.f4102l0;
                this.f4104m0 = layoutParams2.f4104m0;
                this.f4106n0 = layoutParams2.f4106n0;
                this.f4108o0 = layoutParams2.f4108o0;
                this.f4110p0 = layoutParams2.f4110p0;
                this.f4112q0 = layoutParams2.f4112q0;
                this.r0 = layoutParams2.r0;
                this.f4084c0 = layoutParams2.f4084c0;
                this.f4086d0 = layoutParams2.f4086d0;
                this.f4121v0 = layoutParams2.f4121v0;
                this.E = layoutParams2.E;
                this.F = layoutParams2.F;
            }
        }

        public String a() {
            return this.f4084c0;
        }

        public ConstraintWidget b() {
            return this.f4121v0;
        }

        public void c() {
            this.f4094h0 = false;
            this.f4088e0 = true;
            this.f4090f0 = true;
            int i4 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i4 == -2 && this.f4080a0) {
                this.f4088e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i5 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i5 == -2 && this.f4082b0) {
                this.f4090f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i4 == 0 || i4 == -1) {
                this.f4088e0 = false;
                if (i4 == 0 && this.P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f4080a0 = true;
                }
            }
            if (i5 == 0 || i5 == -1) {
                this.f4090f0 = false;
                if (i5 == 0 && this.Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f4082b0 = true;
                }
            }
            if (this.f4083c == -1.0f && this.a == -1 && this.f4081b == -1) {
                return;
            }
            this.f4094h0 = true;
            this.f4088e0 = true;
            this.f4090f0 = true;
            if (!(this.f4121v0 instanceof androidx.constraintlayout.core.widgets.f)) {
                this.f4121v0 = new androidx.constraintlayout.core.widgets.f();
            }
            ((androidx.constraintlayout.core.widgets.f) this.f4121v0).F1(this.Z);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void resolveLayoutDirection(int r11) {
            /*
                Method dump skipped, instructions count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.resolveLayoutDirection(int):void");
        }
    }

    /* loaded from: classes.dex */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            a = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements b.InterfaceC0012b {
        ConstraintLayout a;

        /* renamed from: b, reason: collision with root package name */
        int f4127b;

        /* renamed from: c, reason: collision with root package name */
        int f4128c;

        /* renamed from: d, reason: collision with root package name */
        int f4129d;

        /* renamed from: e, reason: collision with root package name */
        int f4130e;

        /* renamed from: f, reason: collision with root package name */
        int f4131f;

        /* renamed from: g, reason: collision with root package name */
        int f4132g;

        b(ConstraintLayout constraintLayout) {
            this.a = constraintLayout;
        }

        private boolean d(int i4, int i5, int i6) {
            if (i4 == i5) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i4);
            return View.MeasureSpec.getMode(i5) == 1073741824 && (mode == Integer.MIN_VALUE || mode == 0) && i6 == View.MeasureSpec.getSize(i5);
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0012b
        public final void a() {
            int childCount = this.a.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.a.getChildAt(i4);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).b(this.a);
                }
            }
            int size = this.a.f4057c.size();
            if (size > 0) {
                for (int i5 = 0; i5 < size; i5++) {
                    ((ConstraintHelper) this.a.f4057c.get(i5)).s(this.a);
                }
            }
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0012b
        public final void b(ConstraintWidget constraintWidget, b.a aVar) {
            int makeMeasureSpec;
            int makeMeasureSpec2;
            int baseline;
            int max;
            int i4;
            int i5;
            int i6;
            if (constraintWidget == null) {
                return;
            }
            if (constraintWidget.X() == 8 && !constraintWidget.l0()) {
                aVar.f3396e = 0;
                aVar.f3397f = 0;
                aVar.f3398g = 0;
                return;
            }
            if (constraintWidget.M() == null) {
                return;
            }
            ConstraintLayout.a(ConstraintLayout.this);
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = aVar.f3393b;
            int i7 = aVar.f3394c;
            int i8 = aVar.f3395d;
            int i9 = this.f4127b + this.f4128c;
            int i10 = this.f4129d;
            View view = (View) constraintWidget.u();
            int[] iArr = a.a;
            int i11 = iArr[dimensionBehaviour.ordinal()];
            if (i11 == 1) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
            } else if (i11 == 2) {
                makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4131f, i10, -2);
            } else if (i11 == 3) {
                makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4131f, i10 + constraintWidget.D(), -1);
            } else if (i11 != 4) {
                makeMeasureSpec = 0;
            } else {
                makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4131f, i10, -2);
                boolean z4 = constraintWidget.f3340w == 1;
                int i12 = aVar.f3401j;
                if (i12 == b.a.f3391l || i12 == b.a.f3392m) {
                    boolean z5 = view.getMeasuredHeight() == constraintWidget.z();
                    if (aVar.f3401j == b.a.f3392m || !z4 || ((z4 && z5) || (view instanceof Placeholder) || constraintWidget.p0())) {
                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.Y(), 1073741824);
                    }
                }
            }
            int i13 = iArr[dimensionBehaviour2.ordinal()];
            if (i13 == 1) {
                makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
            } else if (i13 == 2) {
                makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4132g, i9, -2);
            } else if (i13 == 3) {
                makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4132g, i9 + constraintWidget.W(), -1);
            } else if (i13 != 4) {
                makeMeasureSpec2 = 0;
            } else {
                makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4132g, i9, -2);
                boolean z6 = constraintWidget.f3342x == 1;
                int i14 = aVar.f3401j;
                if (i14 == b.a.f3391l || i14 == b.a.f3392m) {
                    boolean z7 = view.getMeasuredWidth() == constraintWidget.Y();
                    if (aVar.f3401j == b.a.f3392m || !z6 || ((z6 && z7) || (view instanceof Placeholder) || constraintWidget.q0())) {
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.z(), 1073741824);
                    }
                }
            }
            androidx.constraintlayout.core.widgets.d dVar = (androidx.constraintlayout.core.widgets.d) constraintWidget.M();
            if (dVar != null && androidx.constraintlayout.core.widgets.g.b(ConstraintLayout.this.f4064j, 256) && view.getMeasuredWidth() == constraintWidget.Y() && view.getMeasuredWidth() < dVar.Y() && view.getMeasuredHeight() == constraintWidget.z() && view.getMeasuredHeight() < dVar.z() && view.getBaseline() == constraintWidget.r() && !constraintWidget.o0() && d(constraintWidget.E(), makeMeasureSpec, constraintWidget.Y()) && d(constraintWidget.F(), makeMeasureSpec2, constraintWidget.z())) {
                aVar.f3396e = constraintWidget.Y();
                aVar.f3397f = constraintWidget.z();
                aVar.f3398g = constraintWidget.r();
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z8 = dimensionBehaviour == dimensionBehaviour3;
            boolean z9 = dimensionBehaviour2 == dimensionBehaviour3;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            boolean z10 = dimensionBehaviour2 == dimensionBehaviour4 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z11 = dimensionBehaviour == dimensionBehaviour4 || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z12 = z8 && constraintWidget.f3308f0 > 0.0f;
            boolean z13 = z9 && constraintWidget.f3308f0 > 0.0f;
            if (view == null) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i15 = aVar.f3401j;
            if (i15 != b.a.f3391l && i15 != b.a.f3392m && z8 && constraintWidget.f3340w == 0 && z9 && constraintWidget.f3342x == 0) {
                i6 = -1;
                i5 = 0;
                baseline = 0;
                max = 0;
            } else {
                if ((view instanceof VirtualLayout) && (constraintWidget instanceof i)) {
                    ((VirtualLayout) view).x((i) constraintWidget, makeMeasureSpec, makeMeasureSpec2);
                } else {
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                }
                constraintWidget.a1(makeMeasureSpec, makeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i16 = constraintWidget.f3346z;
                max = i16 > 0 ? Math.max(i16, measuredWidth) : measuredWidth;
                int i17 = constraintWidget.A;
                if (i17 > 0) {
                    max = Math.min(i17, max);
                }
                int i18 = constraintWidget.C;
                if (i18 > 0) {
                    i5 = Math.max(i18, measuredHeight);
                    i4 = makeMeasureSpec;
                } else {
                    i4 = makeMeasureSpec;
                    i5 = measuredHeight;
                }
                int i19 = constraintWidget.D;
                if (i19 > 0) {
                    i5 = Math.min(i19, i5);
                }
                int i20 = makeMeasureSpec2;
                if (!androidx.constraintlayout.core.widgets.g.b(ConstraintLayout.this.f4064j, 1)) {
                    if (z12 && z10) {
                        max = (int) ((i5 * constraintWidget.f3308f0) + 0.5f);
                    } else if (z13 && z11) {
                        i5 = (int) ((max / constraintWidget.f3308f0) + 0.5f);
                    }
                }
                if (measuredWidth != max || measuredHeight != i5) {
                    int makeMeasureSpec3 = measuredWidth != max ? View.MeasureSpec.makeMeasureSpec(max, 1073741824) : i4;
                    int makeMeasureSpec4 = measuredHeight != i5 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : i20;
                    view.measure(makeMeasureSpec3, makeMeasureSpec4);
                    constraintWidget.a1(makeMeasureSpec3, makeMeasureSpec4);
                    max = view.getMeasuredWidth();
                    i5 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i6 = -1;
            }
            boolean z14 = baseline != i6;
            aVar.f3400i = (max == aVar.f3394c && i5 == aVar.f3395d) ? false : true;
            if (layoutParams.f4092g0) {
                z14 = true;
            }
            if (z14 && baseline != -1 && constraintWidget.r() != baseline) {
                aVar.f3400i = true;
            }
            aVar.f3396e = max;
            aVar.f3397f = i5;
            aVar.f3399h = z14;
            aVar.f3398g = baseline;
            ConstraintLayout.a(ConstraintLayout.this);
        }

        public void c(int i4, int i5, int i6, int i7, int i8, int i9) {
            this.f4127b = i6;
            this.f4128c = i7;
            this.f4129d = i8;
            this.f4130e = i9;
            this.f4131f = i4;
            this.f4132g = i5;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4056b = new SparseArray();
        this.f4057c = new ArrayList(4);
        this.f4058d = new androidx.constraintlayout.core.widgets.d();
        this.f4059e = 0;
        this.f4060f = 0;
        this.f4061g = Integer.MAX_VALUE;
        this.f4062h = Integer.MAX_VALUE;
        this.f4063i = true;
        this.f4064j = 257;
        this.f4065k = null;
        this.f4066l = null;
        this.f4067m = -1;
        this.f4068n = new HashMap();
        this.f4069o = -1;
        this.f4070p = -1;
        this.f4071q = -1;
        this.f4072r = -1;
        this.f4073s = 0;
        this.f4074t = 0;
        this.f4075u = new SparseArray();
        this.f4076v = new b(this);
        this.f4077w = 0;
        this.f4078x = 0;
        r(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f4056b = new SparseArray();
        this.f4057c = new ArrayList(4);
        this.f4058d = new androidx.constraintlayout.core.widgets.d();
        this.f4059e = 0;
        this.f4060f = 0;
        this.f4061g = Integer.MAX_VALUE;
        this.f4062h = Integer.MAX_VALUE;
        this.f4063i = true;
        this.f4064j = 257;
        this.f4065k = null;
        this.f4066l = null;
        this.f4067m = -1;
        this.f4068n = new HashMap();
        this.f4069o = -1;
        this.f4070p = -1;
        this.f4071q = -1;
        this.f4072r = -1;
        this.f4073s = 0;
        this.f4074t = 0;
        this.f4075u = new SparseArray();
        this.f4076v = new b(this);
        this.f4077w = 0;
        this.f4078x = 0;
        r(attributeSet, i4, 0);
    }

    private void A(ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray sparseArray, int i4, ConstraintAnchor.Type type) {
        View view = (View) this.f4056b.get(i4);
        ConstraintWidget constraintWidget2 = (ConstraintWidget) sparseArray.get(i4);
        if (constraintWidget2 == null || view == null || !(view.getLayoutParams() instanceof LayoutParams)) {
            return;
        }
        layoutParams.f4092g0 = true;
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.BASELINE;
        if (type == type2) {
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.f4092g0 = true;
            layoutParams2.f4121v0.P0(true);
        }
        constraintWidget.q(type2).b(constraintWidget2.q(type), layoutParams.D, layoutParams.C, true);
        constraintWidget.P0(true);
        constraintWidget.q(ConstraintAnchor.Type.TOP).q();
        constraintWidget.q(ConstraintAnchor.Type.BOTTOM).q();
    }

    private boolean B() {
        int childCount = getChildCount();
        boolean z4 = false;
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            if (getChildAt(i4).isLayoutRequested()) {
                z4 = true;
                break;
            }
            i4++;
        }
        if (z4) {
            x();
        }
        return z4;
    }

    static /* synthetic */ r.a a(ConstraintLayout constraintLayout) {
        constraintLayout.getClass();
        return null;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int max2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return max2 > 0 ? max2 : max;
    }

    public static f getSharedValues() {
        if (f4055z == null) {
            f4055z = new f();
        }
        return f4055z;
    }

    private ConstraintWidget l(int i4) {
        if (i4 == 0) {
            return this.f4058d;
        }
        View view = (View) this.f4056b.get(i4);
        if (view == null && (view = findViewById(i4)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f4058d;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f4121v0;
    }

    private void r(AttributeSet attributeSet, int i4, int i5) {
        this.f4058d.G0(this);
        this.f4058d.b2(this.f4076v);
        this.f4056b.put(getId(), this);
        this.f4065k = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f4288f1, i4, i5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == e.f4336p1) {
                    this.f4059e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4059e);
                } else if (index == e.f4341q1) {
                    this.f4060f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4060f);
                } else if (index == e.f4327n1) {
                    this.f4061g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4061g);
                } else if (index == e.f4332o1) {
                    this.f4062h = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4062h);
                } else if (index == e.d3) {
                    this.f4064j = obtainStyledAttributes.getInt(index, this.f4064j);
                } else if (index == e.Y1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            u(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f4066l = null;
                        }
                    }
                } else if (index == e.C1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.f4065k = bVar;
                        bVar.B(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f4065k = null;
                    }
                    this.f4067m = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f4058d.c2(this.f4064j);
    }

    private void t() {
        this.f4063i = true;
        this.f4069o = -1;
        this.f4070p = -1;
        this.f4071q = -1;
        this.f4072r = -1;
        this.f4073s = 0;
        this.f4074t = 0;
    }

    private void x() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            ConstraintWidget q4 = q(getChildAt(i4));
            if (q4 != null) {
                q4.v0();
            }
        }
        if (isInEditMode) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    y(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    l(childAt.getId()).H0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f4067m != -1) {
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt2 = getChildAt(i6);
                if (childAt2.getId() == this.f4067m && (childAt2 instanceof Constraints)) {
                    this.f4065k = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        androidx.constraintlayout.widget.b bVar = this.f4065k;
        if (bVar != null) {
            bVar.k(this, true);
        }
        this.f4058d.z1();
        int size = this.f4057c.size();
        if (size > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                ((ConstraintHelper) this.f4057c.get(i7)).v(this);
            }
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt3 = getChildAt(i8);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).c(this);
            }
        }
        this.f4075u.clear();
        this.f4075u.put(0, this.f4058d);
        this.f4075u.put(getId(), this.f4058d);
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt4 = getChildAt(i9);
            this.f4075u.put(childAt4.getId(), q(childAt4));
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt5 = getChildAt(i10);
            ConstraintWidget q5 = q(childAt5);
            if (q5 != null) {
                LayoutParams layoutParams = (LayoutParams) childAt5.getLayoutParams();
                this.f4058d.a(q5);
                d(isInEditMode, childAt5, q5, layoutParams, this.f4075u);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d(boolean z4, View view, ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray sparseArray) {
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5;
        int i4;
        layoutParams.c();
        layoutParams.f4123w0 = false;
        constraintWidget.o1(view.getVisibility());
        if (layoutParams.f4098j0) {
            constraintWidget.Y0(true);
            constraintWidget.o1(8);
        }
        constraintWidget.G0(view);
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).q(constraintWidget, this.f4058d.V1());
        }
        if (layoutParams.f4094h0) {
            androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
            int i5 = layoutParams.f4115s0;
            int i6 = layoutParams.f4117t0;
            float f4 = layoutParams.f4119u0;
            if (f4 != -1.0f) {
                fVar.E1(f4);
                return;
            } else if (i5 != -1) {
                fVar.C1(i5);
                return;
            } else {
                if (i6 != -1) {
                    fVar.D1(i6);
                    return;
                }
                return;
            }
        }
        int i7 = layoutParams.f4102l0;
        int i8 = layoutParams.f4104m0;
        int i9 = layoutParams.f4106n0;
        int i10 = layoutParams.f4108o0;
        int i11 = layoutParams.f4110p0;
        int i12 = layoutParams.f4112q0;
        float f5 = layoutParams.r0;
        int i13 = layoutParams.f4109p;
        if (i13 != -1) {
            ConstraintWidget constraintWidget6 = (ConstraintWidget) sparseArray.get(i13);
            if (constraintWidget6 != null) {
                constraintWidget.m(constraintWidget6, layoutParams.f4113r, layoutParams.f4111q);
            }
        } else {
            if (i7 != -1) {
                ConstraintWidget constraintWidget7 = (ConstraintWidget) sparseArray.get(i7);
                if (constraintWidget7 != null) {
                    ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
                    constraintWidget.g0(type, constraintWidget7, type, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i11);
                }
            } else if (i8 != -1 && (constraintWidget2 = (ConstraintWidget) sparseArray.get(i8)) != null) {
                constraintWidget.g0(ConstraintAnchor.Type.LEFT, constraintWidget2, ConstraintAnchor.Type.RIGHT, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i11);
            }
            if (i9 != -1) {
                ConstraintWidget constraintWidget8 = (ConstraintWidget) sparseArray.get(i9);
                if (constraintWidget8 != null) {
                    constraintWidget.g0(ConstraintAnchor.Type.RIGHT, constraintWidget8, ConstraintAnchor.Type.LEFT, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i12);
                }
            } else if (i10 != -1 && (constraintWidget3 = (ConstraintWidget) sparseArray.get(i10)) != null) {
                ConstraintAnchor.Type type2 = ConstraintAnchor.Type.RIGHT;
                constraintWidget.g0(type2, constraintWidget3, type2, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i12);
            }
            int i14 = layoutParams.f4095i;
            if (i14 != -1) {
                ConstraintWidget constraintWidget9 = (ConstraintWidget) sparseArray.get(i14);
                if (constraintWidget9 != null) {
                    ConstraintAnchor.Type type3 = ConstraintAnchor.Type.TOP;
                    constraintWidget.g0(type3, constraintWidget9, type3, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f4124x);
                }
            } else {
                int i15 = layoutParams.f4097j;
                if (i15 != -1 && (constraintWidget4 = (ConstraintWidget) sparseArray.get(i15)) != null) {
                    constraintWidget.g0(ConstraintAnchor.Type.TOP, constraintWidget4, ConstraintAnchor.Type.BOTTOM, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f4124x);
                }
            }
            int i16 = layoutParams.f4099k;
            if (i16 != -1) {
                ConstraintWidget constraintWidget10 = (ConstraintWidget) sparseArray.get(i16);
                if (constraintWidget10 != null) {
                    constraintWidget.g0(ConstraintAnchor.Type.BOTTOM, constraintWidget10, ConstraintAnchor.Type.TOP, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f4126z);
                }
            } else {
                int i17 = layoutParams.f4101l;
                if (i17 != -1 && (constraintWidget5 = (ConstraintWidget) sparseArray.get(i17)) != null) {
                    ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
                    constraintWidget.g0(type4, constraintWidget5, type4, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f4126z);
                }
            }
            int i18 = layoutParams.f4103m;
            if (i18 != -1) {
                A(constraintWidget, layoutParams, sparseArray, i18, ConstraintAnchor.Type.BASELINE);
            } else {
                int i19 = layoutParams.f4105n;
                if (i19 != -1) {
                    A(constraintWidget, layoutParams, sparseArray, i19, ConstraintAnchor.Type.TOP);
                } else {
                    int i20 = layoutParams.f4107o;
                    if (i20 != -1) {
                        A(constraintWidget, layoutParams, sparseArray, i20, ConstraintAnchor.Type.BOTTOM);
                    }
                }
            }
            if (f5 >= 0.0f) {
                constraintWidget.R0(f5);
            }
            float f6 = layoutParams.H;
            if (f6 >= 0.0f) {
                constraintWidget.i1(f6);
            }
        }
        if (z4 && ((i4 = layoutParams.X) != -1 || layoutParams.Y != -1)) {
            constraintWidget.g1(i4, layoutParams.Y);
        }
        if (layoutParams.f4088e0) {
            constraintWidget.U0(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget.p1(((ViewGroup.MarginLayoutParams) layoutParams).width);
            if (((ViewGroup.MarginLayoutParams) layoutParams).width == -2) {
                constraintWidget.U0(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams).width == -1) {
            if (layoutParams.f4080a0) {
                constraintWidget.U0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget.U0(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget.q(ConstraintAnchor.Type.LEFT).f3285g = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            constraintWidget.q(ConstraintAnchor.Type.RIGHT).f3285g = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            constraintWidget.U0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget.p1(0);
        }
        if (layoutParams.f4090f0) {
            constraintWidget.l1(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget.Q0(((ViewGroup.MarginLayoutParams) layoutParams).height);
            if (((ViewGroup.MarginLayoutParams) layoutParams).height == -2) {
                constraintWidget.l1(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
            if (layoutParams.f4082b0) {
                constraintWidget.l1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget.l1(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget.q(ConstraintAnchor.Type.TOP).f3285g = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            constraintWidget.q(ConstraintAnchor.Type.BOTTOM).f3285g = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        } else {
            constraintWidget.l1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget.Q0(0);
        }
        constraintWidget.I0(layoutParams.I);
        constraintWidget.W0(layoutParams.L);
        constraintWidget.n1(layoutParams.M);
        constraintWidget.S0(layoutParams.N);
        constraintWidget.j1(layoutParams.O);
        constraintWidget.q1(layoutParams.f4086d0);
        constraintWidget.V0(layoutParams.P, layoutParams.R, layoutParams.T, layoutParams.V);
        constraintWidget.m1(layoutParams.Q, layoutParams.S, layoutParams.U, layoutParams.W);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f4057c;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                ((ConstraintHelper) this.f4057c.get(i4)).t(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i6 = (int) ((parseInt / 1080.0f) * width);
                        int i7 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f4 = i6;
                        float f5 = i7;
                        float f6 = i6 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f4, f5, f6, f5, paint);
                        float parseInt4 = i7 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f6, f5, f6, parseInt4, paint);
                        canvas.drawLine(f6, parseInt4, f4, parseInt4, paint);
                        canvas.drawLine(f4, parseInt4, f4, f5, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f4, f5, f6, parseInt4, paint);
                        canvas.drawLine(f4, parseInt4, f6, f5, paint);
                    }
                }
            }
        }
    }

    protected boolean e(int i4, int i5) {
        if (this.f4079y == null) {
            return false;
        }
        View.MeasureSpec.getSize(i4);
        View.MeasureSpec.getSize(i5);
        Iterator it = this.f4079y.iterator();
        while (it.hasNext()) {
            b0.a(it.next());
            Iterator it2 = this.f4058d.w1().iterator();
            if (it2.hasNext()) {
                View view = (View) ((ConstraintWidget) it2.next()).u();
                view.getId();
                throw null;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.View
    public void forceLayout() {
        t();
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public int getMaxHeight() {
        return this.f4062h;
    }

    public int getMaxWidth() {
        return this.f4061g;
    }

    public int getMinHeight() {
        return this.f4060f;
    }

    public int getMinWidth() {
        return this.f4059e;
    }

    public int getOptimizationLevel() {
        return this.f4058d.P1();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.f4058d.f3325o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.f4058d.f3325o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.f4058d.f3325o = "parent";
            }
        }
        if (this.f4058d.v() == null) {
            androidx.constraintlayout.core.widgets.d dVar = this.f4058d;
            dVar.H0(dVar.f3325o);
            Log.v("ConstraintLayout", " setDebugName " + this.f4058d.v());
        }
        Iterator it = this.f4058d.w1().iterator();
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            View view = (View) constraintWidget.u();
            if (view != null) {
                if (constraintWidget.f3325o == null && (id = view.getId()) != -1) {
                    constraintWidget.f3325o = getContext().getResources().getResourceEntryName(id);
                }
                if (constraintWidget.v() == null) {
                    constraintWidget.H0(constraintWidget.f3325o);
                    Log.v("ConstraintLayout", " setDebugName " + constraintWidget.v());
                }
            }
        }
        this.f4058d.Q(sb);
        return sb.toString();
    }

    public Object h(int i4, Object obj) {
        if (i4 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap hashMap = this.f4068n;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.f4068n.get(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.f4121v0;
            if ((childAt.getVisibility() != 8 || layoutParams.f4094h0 || layoutParams.f4096i0 || layoutParams.f4100k0 || isInEditMode) && !layoutParams.f4098j0) {
                int Z = constraintWidget.Z();
                int a02 = constraintWidget.a0();
                int Y = constraintWidget.Y() + Z;
                int z5 = constraintWidget.z() + a02;
                childAt.layout(Z, a02, Y, z5);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(Z, a02, Y, z5);
                }
            }
        }
        int size = this.f4057c.size();
        if (size > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                ((ConstraintHelper) this.f4057c.get(i9)).r(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i4, int i5) {
        boolean e4 = this.f4063i | e(i4, i5);
        this.f4063i = e4;
        if (!e4) {
            int childCount = getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount) {
                    break;
                }
                if (getChildAt(i6).isLayoutRequested()) {
                    this.f4063i = true;
                    break;
                }
                i6++;
            }
        }
        this.f4077w = i4;
        this.f4078x = i5;
        this.f4058d.e2(s());
        if (this.f4063i) {
            this.f4063i = false;
            if (B()) {
                this.f4058d.g2();
            }
        }
        this.f4058d.N1(null);
        w(this.f4058d, this.f4064j, i4, i5);
        v(i4, i5, this.f4058d.Y(), this.f4058d.z(), this.f4058d.W1(), this.f4058d.U1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget q4 = q(view);
        if ((view instanceof Guideline) && !(q4 instanceof androidx.constraintlayout.core.widgets.f)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            androidx.constraintlayout.core.widgets.f fVar = new androidx.constraintlayout.core.widgets.f();
            layoutParams.f4121v0 = fVar;
            layoutParams.f4094h0 = true;
            fVar.F1(layoutParams.Z);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.w();
            ((LayoutParams) view.getLayoutParams()).f4096i0 = true;
            if (!this.f4057c.contains(constraintHelper)) {
                this.f4057c.add(constraintHelper);
            }
        }
        this.f4056b.put(view.getId(), view);
        this.f4063i = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f4056b.remove(view.getId());
        this.f4058d.y1(q(view));
        this.f4057c.remove(view);
        this.f4063i = true;
    }

    public View p(int i4) {
        return (View) this.f4056b.get(i4);
    }

    public final ConstraintWidget q(View view) {
        if (view == this) {
            return this.f4058d;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).f4121v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).f4121v0;
        }
        return null;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        t();
        super.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean s() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.b bVar) {
        this.f4065k = bVar;
    }

    @Override // android.view.View
    public void setId(int i4) {
        this.f4056b.remove(getId());
        super.setId(i4);
        this.f4056b.put(getId(), this);
    }

    public void setMaxHeight(int i4) {
        if (i4 == this.f4062h) {
            return;
        }
        this.f4062h = i4;
        requestLayout();
    }

    public void setMaxWidth(int i4) {
        if (i4 == this.f4061g) {
            return;
        }
        this.f4061g = i4;
        requestLayout();
    }

    public void setMinHeight(int i4) {
        if (i4 == this.f4060f) {
            return;
        }
        this.f4060f = i4;
        requestLayout();
    }

    public void setMinWidth(int i4) {
        if (i4 == this.f4059e) {
            return;
        }
        this.f4059e = i4;
        requestLayout();
    }

    public void setOnConstraintsChanged(c cVar) {
        androidx.constraintlayout.widget.a aVar = this.f4066l;
        if (aVar != null) {
            aVar.c(cVar);
        }
    }

    public void setOptimizationLevel(int i4) {
        this.f4064j = i4;
        this.f4058d.c2(i4);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    protected void u(int i4) {
        this.f4066l = new androidx.constraintlayout.widget.a(getContext(), this, i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v(int i4, int i5, int i6, int i7, boolean z4, boolean z5) {
        b bVar = this.f4076v;
        int i8 = bVar.f4130e;
        int resolveSizeAndState = View.resolveSizeAndState(i6 + bVar.f4129d, i4, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(i7 + i8, i5, 0) & 16777215;
        int min = Math.min(this.f4061g, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f4062h, resolveSizeAndState2);
        if (z4) {
            min |= 16777216;
        }
        if (z5) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.f4069o = min;
        this.f4070p = min2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void w(androidx.constraintlayout.core.widgets.d dVar, int i4, int i5, int i6) {
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        int mode2 = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i6);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i7 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.f4076v.c(i5, i6, max, max2, paddingWidth, i7);
        int max3 = Math.max(0, getPaddingStart());
        int max4 = Math.max(0, getPaddingEnd());
        int max5 = (max3 > 0 || max4 > 0) ? s() ? max4 : max3 : Math.max(0, getPaddingLeft());
        int i8 = size - paddingWidth;
        int i9 = size2 - i7;
        z(dVar, mode, i8, mode2, i9);
        dVar.X1(i4, mode, i8, mode2, i9, this.f4069o, this.f4070p, max5, max);
    }

    public void y(int i4, Object obj, Object obj2) {
        if (i4 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f4068n == null) {
                this.f4068n = new HashMap();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f4068n.put(str, num);
        }
    }

    protected void z(androidx.constraintlayout.core.widgets.d dVar, int i4, int i5, int i6, int i7) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        b bVar = this.f4076v;
        int i8 = bVar.f4130e;
        int i9 = bVar.f4129d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (i4 == Integer.MIN_VALUE) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i5 = Math.max(0, this.f4059e);
            }
        } else if (i4 == 0) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i5 = Math.max(0, this.f4059e);
            }
            i5 = 0;
        } else if (i4 != 1073741824) {
            dimensionBehaviour = dimensionBehaviour2;
            i5 = 0;
        } else {
            i5 = Math.min(this.f4061g - i9, i5);
            dimensionBehaviour = dimensionBehaviour2;
        }
        if (i6 == Integer.MIN_VALUE) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i7 = Math.max(0, this.f4060f);
            }
        } else if (i6 != 0) {
            if (i6 == 1073741824) {
                i7 = Math.min(this.f4062h - i8, i7);
            }
            i7 = 0;
        } else {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i7 = Math.max(0, this.f4060f);
            }
            i7 = 0;
        }
        if (i5 != dVar.Y() || i7 != dVar.z()) {
            dVar.T1();
        }
        dVar.r1(0);
        dVar.s1(0);
        dVar.c1(this.f4061g - i9);
        dVar.b1(this.f4062h - i8);
        dVar.f1(0);
        dVar.e1(0);
        dVar.U0(dimensionBehaviour);
        dVar.p1(i5);
        dVar.l1(dimensionBehaviour2);
        dVar.Q0(i7);
        dVar.f1(this.f4059e - i9);
        dVar.e1(this.f4060f - i8);
    }
}
