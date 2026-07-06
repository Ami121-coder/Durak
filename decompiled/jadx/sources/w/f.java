package w;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import s.o;

/* loaded from: classes.dex */
public abstract class f extends o {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends f {
        a() {
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            view.setAlpha(f(f4, j2, view, dVar));
            return this.f13541h;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends f {

        /* renamed from: l, reason: collision with root package name */
        String f14356l;

        /* renamed from: m, reason: collision with root package name */
        SparseArray f14357m;

        /* renamed from: n, reason: collision with root package name */
        SparseArray f14358n = new SparseArray();

        /* renamed from: o, reason: collision with root package name */
        float[] f14359o;

        public b(String str, SparseArray sparseArray) {
            this.f14356l = str.split(",")[1];
            this.f14357m = sparseArray;
        }

        @Override // s.o
        public void b(int i4, float f4, float f5, int i5, float f6) {
            throw new RuntimeException("Wrong call for custom attribute");
        }

        @Override // s.o
        public void e(int i4) {
            int size = this.f14357m.size();
            int h4 = ((ConstraintAttribute) this.f14357m.valueAt(0)).h();
            double[] dArr = new double[size];
            int i5 = h4 + 2;
            this.f14359o = new float[i5];
            this.f13540g = new float[h4];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i5);
            for (int i6 = 0; i6 < size; i6++) {
                int keyAt = this.f14357m.keyAt(i6);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f14357m.valueAt(i6);
                float[] fArr = (float[]) this.f14358n.valueAt(i6);
                dArr[i6] = keyAt * 0.01d;
                constraintAttribute.f(this.f14359o);
                int i7 = 0;
                while (true) {
                    if (i7 < this.f14359o.length) {
                        dArr2[i6][i7] = r8[i7];
                        i7++;
                    }
                }
                double[] dArr3 = dArr2[i6];
                dArr3[h4] = fArr[0];
                dArr3[h4 + 1] = fArr[1];
            }
            this.a = s.b.a(i4, dArr, dArr2);
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            this.a.e(f4, this.f14359o);
            float[] fArr = this.f14359o;
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            long j4 = j2 - this.f13542i;
            if (Float.isNaN(this.f13543j)) {
                float a = dVar.a(view, this.f14356l, 0);
                this.f13543j = a;
                if (Float.isNaN(a)) {
                    this.f13543j = 0.0f;
                }
            }
            float f7 = (float) ((this.f13543j + ((j4 * 1.0E-9d) * f5)) % 1.0d);
            this.f13543j = f7;
            this.f13542i = j2;
            float a3 = a(f7);
            this.f13541h = false;
            int i4 = 0;
            while (true) {
                float[] fArr2 = this.f13540g;
                if (i4 >= fArr2.length) {
                    break;
                }
                boolean z4 = this.f13541h;
                float f8 = this.f14359o[i4];
                this.f13541h = z4 | (((double) f8) != 0.0d);
                fArr2[i4] = (f8 * a3) + f6;
                i4++;
            }
            w.a.b((ConstraintAttribute) this.f14357m.valueAt(0), view, this.f13540g);
            if (f5 != 0.0f) {
                this.f13541h = true;
            }
            return this.f13541h;
        }

        public void j(int i4, ConstraintAttribute constraintAttribute, float f4, int i5, float f5) {
            this.f14357m.append(i4, constraintAttribute);
            this.f14358n.append(i4, new float[]{f4, f5});
            this.f13535b = Math.max(this.f13535b, i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c extends f {
        c() {
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            view.setElevation(f(f4, j2, view, dVar));
            return this.f13541h;
        }
    }

    /* loaded from: classes.dex */
    public static class d extends f {
        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            return this.f13541h;
        }

        public boolean j(View view, s.d dVar, float f4, long j2, double d3, double d4) {
            view.setRotation(f(f4, j2, view, dVar) + ((float) Math.toDegrees(Math.atan2(d4, d3))));
            return this.f13541h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e extends f {

        /* renamed from: l, reason: collision with root package name */
        boolean f14360l = false;

        e() {
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(f(f4, j2, view, dVar));
            } else {
                if (this.f14360l) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f14360l = true;
                    method = null;
                }
                Method method2 = method;
                if (method2 != null) {
                    try {
                        method2.invoke(view, Float.valueOf(f(f4, j2, view, dVar)));
                    } catch (IllegalAccessException e4) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e4);
                    } catch (InvocationTargetException e5) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e5);
                    }
                }
            }
            return this.f13541h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w.f$f, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0142f extends f {
        C0142f() {
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            view.setRotation(f(f4, j2, view, dVar));
            return this.f13541h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class g extends f {
        g() {
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            view.setRotationX(f(f4, j2, view, dVar));
            return this.f13541h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h extends f {
        h() {
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            view.setRotationY(f(f4, j2, view, dVar));
            return this.f13541h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class i extends f {
        i() {
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            view.setScaleX(f(f4, j2, view, dVar));
            return this.f13541h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class j extends f {
        j() {
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            view.setScaleY(f(f4, j2, view, dVar));
            return this.f13541h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k extends f {
        k() {
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            view.setTranslationX(f(f4, j2, view, dVar));
            return this.f13541h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class l extends f {
        l() {
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            view.setTranslationY(f(f4, j2, view, dVar));
            return this.f13541h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class m extends f {
        m() {
        }

        @Override // w.f
        public boolean i(View view, float f4, long j2, s.d dVar) {
            view.setTranslationZ(f(f4, j2, view, dVar));
            return this.f13541h;
        }
    }

    public static f g(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:39:0x009c. Please report as an issue. */
    public static f h(String str, long j2) {
        f gVar;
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
            case -40300674:
                if (str.equals("rotation")) {
                    c2 = '\b';
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c2 = 11;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                gVar = new g();
                gVar.c(j2);
                return gVar;
            case 1:
                gVar = new h();
                gVar.c(j2);
                return gVar;
            case 2:
                gVar = new k();
                gVar.c(j2);
                return gVar;
            case 3:
                gVar = new l();
                gVar.c(j2);
                return gVar;
            case 4:
                gVar = new m();
                gVar.c(j2);
                return gVar;
            case 5:
                gVar = new e();
                gVar.c(j2);
                return gVar;
            case 6:
                gVar = new i();
                gVar.c(j2);
                return gVar;
            case 7:
                gVar = new j();
                gVar.c(j2);
                return gVar;
            case '\b':
                gVar = new C0142f();
                gVar.c(j2);
                return gVar;
            case '\t':
                gVar = new c();
                gVar.c(j2);
                return gVar;
            case '\n':
                gVar = new d();
                gVar.c(j2);
                return gVar;
            case 11:
                gVar = new a();
                gVar.c(j2);
                return gVar;
            default:
                return null;
        }
    }

    public float f(float f4, long j2, View view, s.d dVar) {
        this.a.e(f4, this.f13540g);
        float[] fArr = this.f13540g;
        float f5 = fArr[1];
        if (f5 == 0.0f) {
            this.f13541h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f13543j)) {
            float a3 = dVar.a(view, this.f13539f, 0);
            this.f13543j = a3;
            if (Float.isNaN(a3)) {
                this.f13543j = 0.0f;
            }
        }
        float f6 = (float) ((this.f13543j + (((j2 - this.f13542i) * 1.0E-9d) * f5)) % 1.0d);
        this.f13543j = f6;
        dVar.b(view, this.f13539f, 0, f6);
        this.f13542i = j2;
        float f7 = this.f13540g[0];
        float a5 = (a(this.f13543j) * f7) + this.f13540g[2];
        this.f13541h = (f7 == 0.0f && f5 == 0.0f) ? false : true;
        return a5;
    }

    public abstract boolean i(View view, float f4, long j2, s.d dVar);
}
