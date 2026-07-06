package w;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class d extends s.j {

    /* loaded from: classes.dex */
    static class a extends d {
        a() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setAlpha(a(f4));
        }
    }

    /* loaded from: classes.dex */
    public static class b extends d {

        /* renamed from: f, reason: collision with root package name */
        String f14352f;

        /* renamed from: g, reason: collision with root package name */
        SparseArray f14353g;

        /* renamed from: h, reason: collision with root package name */
        float[] f14354h;

        public b(String str, SparseArray sparseArray) {
            this.f14352f = str.split(",")[1];
            this.f14353g = sparseArray;
        }

        @Override // s.j
        public void c(int i4, float f4) {
            throw new RuntimeException("call of custom attribute setPoint");
        }

        @Override // s.j
        public void e(int i4) {
            int size = this.f14353g.size();
            int h4 = ((ConstraintAttribute) this.f14353g.valueAt(0)).h();
            double[] dArr = new double[size];
            this.f14354h = new float[h4];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, h4);
            for (int i5 = 0; i5 < size; i5++) {
                int keyAt = this.f14353g.keyAt(i5);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f14353g.valueAt(i5);
                dArr[i5] = keyAt * 0.01d;
                constraintAttribute.f(this.f14354h);
                int i6 = 0;
                while (true) {
                    if (i6 < this.f14354h.length) {
                        dArr2[i5][i6] = r6[i6];
                        i6++;
                    }
                }
            }
            this.a = s.b.a(i4, dArr, dArr2);
        }

        @Override // w.d
        public void h(View view, float f4) {
            this.a.e(f4, this.f14354h);
            w.a.b((ConstraintAttribute) this.f14353g.valueAt(0), view, this.f14354h);
        }

        public void i(int i4, ConstraintAttribute constraintAttribute) {
            this.f14353g.append(i4, constraintAttribute);
        }
    }

    /* loaded from: classes.dex */
    static class c extends d {
        c() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setElevation(a(f4));
        }
    }

    /* renamed from: w.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0141d extends d {
        @Override // w.d
        public void h(View view, float f4) {
        }

        public void i(View view, float f4, double d3, double d4) {
            view.setRotation(a(f4) + ((float) Math.toDegrees(Math.atan2(d4, d3))));
        }
    }

    /* loaded from: classes.dex */
    static class e extends d {
        e() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setPivotX(a(f4));
        }
    }

    /* loaded from: classes.dex */
    static class f extends d {
        f() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setPivotY(a(f4));
        }
    }

    /* loaded from: classes.dex */
    static class g extends d {

        /* renamed from: f, reason: collision with root package name */
        boolean f14355f = false;

        g() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f4));
                return;
            }
            if (this.f14355f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f14355f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f4)));
                } catch (IllegalAccessException e4) {
                    Log.e("ViewSpline", "unable to setProgress", e4);
                } catch (InvocationTargetException e5) {
                    Log.e("ViewSpline", "unable to setProgress", e5);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    static class h extends d {
        h() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setRotation(a(f4));
        }
    }

    /* loaded from: classes.dex */
    static class i extends d {
        i() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setRotationX(a(f4));
        }
    }

    /* loaded from: classes.dex */
    static class j extends d {
        j() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setRotationY(a(f4));
        }
    }

    /* loaded from: classes.dex */
    static class k extends d {
        k() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setScaleX(a(f4));
        }
    }

    /* loaded from: classes.dex */
    static class l extends d {
        l() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setScaleY(a(f4));
        }
    }

    /* loaded from: classes.dex */
    static class m extends d {
        m() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setTranslationX(a(f4));
        }
    }

    /* loaded from: classes.dex */
    static class n extends d {
        n() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setTranslationY(a(f4));
        }
    }

    /* loaded from: classes.dex */
    static class o extends d {
        o() {
        }

        @Override // w.d
        public void h(View view, float f4) {
            view.setTranslationZ(a(f4));
        }
    }

    public static d f(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    public static d g(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c2 = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c2 = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c2 = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c2 = 7;
                    break;
                }
                break;
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    c2 = '\b';
                    break;
                }
                break;
            case -760884510:
                if (str.equals("transformPivotX")) {
                    c2 = '\t';
                    break;
                }
                break;
            case -760884509:
                if (str.equals("transformPivotY")) {
                    c2 = '\n';
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c2 = 11;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c2 = 14;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c2 = 15;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return new i();
            case 1:
                return new j();
            case 2:
                return new m();
            case 3:
                return new n();
            case 4:
                return new o();
            case 5:
                return new g();
            case 6:
                return new k();
            case 7:
                return new l();
            case '\b':
                return new a();
            case '\t':
                return new e();
            case '\n':
                return new f();
            case 11:
                return new h();
            case '\f':
                return new c();
            case '\r':
                return new C0141d();
            case 14:
                return new a();
            case 15:
                return new a();
            default:
                return null;
        }
    }

    public abstract void h(View view, float f4);
}
