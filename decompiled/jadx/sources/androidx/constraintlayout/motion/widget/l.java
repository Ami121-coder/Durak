package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import w.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class l implements Comparable {
    static String[] E = {"position", "x", "y", "width", "height", "pathRotate"};
    private float A;

    /* renamed from: d, reason: collision with root package name */
    int f3759d;

    /* renamed from: u, reason: collision with root package name */
    private s.c f3776u;

    /* renamed from: w, reason: collision with root package name */
    private float f3778w;

    /* renamed from: x, reason: collision with root package name */
    private float f3779x;

    /* renamed from: y, reason: collision with root package name */
    private float f3780y;

    /* renamed from: z, reason: collision with root package name */
    private float f3781z;

    /* renamed from: b, reason: collision with root package name */
    public float f3757b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    int f3758c = 0;

    /* renamed from: e, reason: collision with root package name */
    LinkedHashMap f3760e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    int f3761f = 0;

    /* renamed from: g, reason: collision with root package name */
    double[] f3762g = new double[18];

    /* renamed from: h, reason: collision with root package name */
    double[] f3763h = new double[18];

    /* renamed from: i, reason: collision with root package name */
    private float f3764i = 1.0f;

    /* renamed from: j, reason: collision with root package name */
    private boolean f3765j = false;

    /* renamed from: k, reason: collision with root package name */
    private float f3766k = 0.0f;

    /* renamed from: l, reason: collision with root package name */
    private float f3767l = 0.0f;

    /* renamed from: m, reason: collision with root package name */
    private float f3768m = 0.0f;

    /* renamed from: n, reason: collision with root package name */
    private float f3769n = 1.0f;

    /* renamed from: o, reason: collision with root package name */
    private float f3770o = 1.0f;

    /* renamed from: p, reason: collision with root package name */
    private float f3771p = Float.NaN;

    /* renamed from: q, reason: collision with root package name */
    private float f3772q = Float.NaN;

    /* renamed from: r, reason: collision with root package name */
    private float f3773r = 0.0f;

    /* renamed from: s, reason: collision with root package name */
    private float f3774s = 0.0f;

    /* renamed from: t, reason: collision with root package name */
    private float f3775t = 0.0f;

    /* renamed from: v, reason: collision with root package name */
    private int f3777v = 0;
    private float B = Float.NaN;
    private float C = Float.NaN;
    private int D = -1;

    private boolean f(float f4, float f5) {
        return (Float.isNaN(f4) || Float.isNaN(f5)) ? Float.isNaN(f4) != Float.isNaN(f5) : Math.abs(f4 - f5) > 1.0E-6f;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0029. Please report as an issue. */
    public void a(HashMap hashMap, int i4) {
        for (String str : hashMap.keySet()) {
            w.d dVar = (w.d) hashMap.get(str);
            if (dVar != null) {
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
                    case -760884510:
                        if (str.equals("transformPivotX")) {
                            c2 = '\b';
                            break;
                        }
                        break;
                    case -760884509:
                        if (str.equals("transformPivotY")) {
                            c2 = '\t';
                            break;
                        }
                        break;
                    case -40300674:
                        if (str.equals("rotation")) {
                            c2 = '\n';
                            break;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            c2 = 11;
                            break;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            c2 = '\f';
                            break;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            c2 = '\r';
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                        dVar.c(i4, Float.isNaN(this.f3768m) ? 0.0f : this.f3768m);
                        break;
                    case 1:
                        dVar.c(i4, Float.isNaN(this.f3757b) ? 0.0f : this.f3757b);
                        break;
                    case 2:
                        dVar.c(i4, Float.isNaN(this.f3773r) ? 0.0f : this.f3773r);
                        break;
                    case 3:
                        dVar.c(i4, Float.isNaN(this.f3774s) ? 0.0f : this.f3774s);
                        break;
                    case 4:
                        dVar.c(i4, Float.isNaN(this.f3775t) ? 0.0f : this.f3775t);
                        break;
                    case 5:
                        dVar.c(i4, Float.isNaN(this.C) ? 0.0f : this.C);
                        break;
                    case 6:
                        dVar.c(i4, Float.isNaN(this.f3769n) ? 1.0f : this.f3769n);
                        break;
                    case 7:
                        dVar.c(i4, Float.isNaN(this.f3770o) ? 1.0f : this.f3770o);
                        break;
                    case '\b':
                        dVar.c(i4, Float.isNaN(this.f3771p) ? 0.0f : this.f3771p);
                        break;
                    case '\t':
                        dVar.c(i4, Float.isNaN(this.f3772q) ? 0.0f : this.f3772q);
                        break;
                    case '\n':
                        dVar.c(i4, Float.isNaN(this.f3767l) ? 0.0f : this.f3767l);
                        break;
                    case 11:
                        dVar.c(i4, Float.isNaN(this.f3766k) ? 0.0f : this.f3766k);
                        break;
                    case '\f':
                        dVar.c(i4, Float.isNaN(this.B) ? 0.0f : this.B);
                        break;
                    case '\r':
                        dVar.c(i4, Float.isNaN(this.f3764i) ? 1.0f : this.f3764i);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            String str2 = str.split(",")[1];
                            if (this.f3760e.containsKey(str2)) {
                                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3760e.get(str2);
                                if (dVar instanceof d.b) {
                                    ((d.b) dVar).i(i4, constraintAttribute);
                                    break;
                                } else {
                                    Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i4 + ", value" + constraintAttribute.e() + dVar);
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            Log.e("MotionPaths", "UNKNOWN spline " + str);
                            break;
                        }
                }
            }
        }
    }

    public void b(View view) {
        this.f3759d = view.getVisibility();
        this.f3764i = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f3765j = false;
        this.f3766k = view.getElevation();
        this.f3767l = view.getRotation();
        this.f3768m = view.getRotationX();
        this.f3757b = view.getRotationY();
        this.f3769n = view.getScaleX();
        this.f3770o = view.getScaleY();
        this.f3771p = view.getPivotX();
        this.f3772q = view.getPivotY();
        this.f3773r = view.getTranslationX();
        this.f3774s = view.getTranslationY();
        this.f3775t = view.getTranslationZ();
    }

    public void c(b.a aVar) {
        b.d dVar = aVar.f4172c;
        int i4 = dVar.f4246c;
        this.f3758c = i4;
        int i5 = dVar.f4245b;
        this.f3759d = i5;
        this.f3764i = (i5 == 0 || i4 != 0) ? dVar.f4247d : 0.0f;
        b.e eVar = aVar.f4175f;
        this.f3765j = eVar.f4261m;
        this.f3766k = eVar.f4262n;
        this.f3767l = eVar.f4250b;
        this.f3768m = eVar.f4251c;
        this.f3757b = eVar.f4252d;
        this.f3769n = eVar.f4253e;
        this.f3770o = eVar.f4254f;
        this.f3771p = eVar.f4255g;
        this.f3772q = eVar.f4256h;
        this.f3773r = eVar.f4258j;
        this.f3774s = eVar.f4259k;
        this.f3775t = eVar.f4260l;
        this.f3776u = s.c.c(aVar.f4173d.f4234d);
        b.c cVar = aVar.f4173d;
        this.B = cVar.f4239i;
        this.f3777v = cVar.f4236f;
        this.D = cVar.f4232b;
        this.C = aVar.f4172c.f4248e;
        for (String str : aVar.f4176g.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) aVar.f4176g.get(str);
            if (constraintAttribute.g()) {
                this.f3760e.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        return Float.compare(this.f3778w, lVar.f3778w);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(l lVar, HashSet hashSet) {
        if (f(this.f3764i, lVar.f3764i)) {
            hashSet.add("alpha");
        }
        if (f(this.f3766k, lVar.f3766k)) {
            hashSet.add("elevation");
        }
        int i4 = this.f3759d;
        int i5 = lVar.f3759d;
        if (i4 != i5 && this.f3758c == 0 && (i4 == 0 || i5 == 0)) {
            hashSet.add("alpha");
        }
        if (f(this.f3767l, lVar.f3767l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.B) || !Float.isNaN(lVar.B)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.C) || !Float.isNaN(lVar.C)) {
            hashSet.add("progress");
        }
        if (f(this.f3768m, lVar.f3768m)) {
            hashSet.add("rotationX");
        }
        if (f(this.f3757b, lVar.f3757b)) {
            hashSet.add("rotationY");
        }
        if (f(this.f3771p, lVar.f3771p)) {
            hashSet.add("transformPivotX");
        }
        if (f(this.f3772q, lVar.f3772q)) {
            hashSet.add("transformPivotY");
        }
        if (f(this.f3769n, lVar.f3769n)) {
            hashSet.add("scaleX");
        }
        if (f(this.f3770o, lVar.f3770o)) {
            hashSet.add("scaleY");
        }
        if (f(this.f3773r, lVar.f3773r)) {
            hashSet.add("translationX");
        }
        if (f(this.f3774s, lVar.f3774s)) {
            hashSet.add("translationY");
        }
        if (f(this.f3775t, lVar.f3775t)) {
            hashSet.add("translationZ");
        }
    }

    void h(float f4, float f5, float f6, float f7) {
        this.f3779x = f4;
        this.f3780y = f5;
        this.f3781z = f6;
        this.A = f7;
    }

    public void i(Rect rect, androidx.constraintlayout.widget.b bVar, int i4, int i5) {
        h(rect.left, rect.top, rect.width(), rect.height());
        c(bVar.x(i5));
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                }
            }
            float f4 = this.f3767l + 90.0f;
            this.f3767l = f4;
            if (f4 > 180.0f) {
                this.f3767l = f4 - 360.0f;
                return;
            }
            return;
        }
        this.f3767l -= 90.0f;
    }

    public void j(View view) {
        h(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        b(view);
    }
}
