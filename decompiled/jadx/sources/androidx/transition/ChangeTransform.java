package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.x0;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ChangeTransform extends Transition {

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f8117e = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};

    /* renamed from: f, reason: collision with root package name */
    private static final Property f8118f = new a(float[].class, "nonTranslations");

    /* renamed from: g, reason: collision with root package name */
    private static final Property f8119g = new b(PointF.class, "translations");

    /* renamed from: h, reason: collision with root package name */
    private static final boolean f8120h = true;

    /* renamed from: b, reason: collision with root package name */
    boolean f8121b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8122c;

    /* renamed from: d, reason: collision with root package name */
    private Matrix f8123d;

    /* loaded from: classes.dex */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] get(e eVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, float[] fArr) {
            eVar.d(fArr);
        }
    }

    /* loaded from: classes.dex */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(e eVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, PointF pointF) {
            eVar.c(pointF);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        private boolean a;

        /* renamed from: b, reason: collision with root package name */
        private Matrix f8124b = new Matrix();

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f8125c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Matrix f8126d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ View f8127e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ f f8128f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ e f8129g;

        c(boolean z4, Matrix matrix, View view, f fVar, e eVar) {
            this.f8125c = z4;
            this.f8126d = matrix;
            this.f8127e = view;
            this.f8128f = fVar;
            this.f8129g = eVar;
        }

        private void a(Matrix matrix) {
            this.f8124b.set(matrix);
            this.f8127e.setTag(n3.e.f12914g, this.f8124b);
            this.f8128f.a(this.f8127e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.a) {
                if (this.f8125c && ChangeTransform.this.f8121b) {
                    a(this.f8126d);
                } else {
                    this.f8127e.setTag(n3.e.f12914g, null);
                    this.f8127e.setTag(n3.e.f12910c, null);
                }
            }
            b0.f(this.f8127e, null);
            this.f8128f.a(this.f8127e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            a(this.f8129g.a());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            ChangeTransform.t(this.f8127e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends q {
        private View a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.transition.e f8131b;

        d(View view, androidx.transition.e eVar) {
            this.a = view;
            this.f8131b = eVar;
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            i.b(this.a);
            this.a.setTag(n3.e.f12914g, null);
            this.a.setTag(n3.e.f12910c, null);
        }

        @Override // androidx.transition.q, androidx.transition.Transition.f
        public void onTransitionPause(Transition transition) {
            this.f8131b.setVisibility(4);
        }

        @Override // androidx.transition.q, androidx.transition.Transition.f
        public void onTransitionResume(Transition transition) {
            this.f8131b.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class e {
        private final Matrix a = new Matrix();

        /* renamed from: b, reason: collision with root package name */
        private final View f8132b;

        /* renamed from: c, reason: collision with root package name */
        private final float[] f8133c;

        /* renamed from: d, reason: collision with root package name */
        private float f8134d;

        /* renamed from: e, reason: collision with root package name */
        private float f8135e;

        e(View view, float[] fArr) {
            this.f8132b = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.f8133c = fArr2;
            this.f8134d = fArr2[2];
            this.f8135e = fArr2[5];
            b();
        }

        private void b() {
            float[] fArr = this.f8133c;
            fArr[2] = this.f8134d;
            fArr[5] = this.f8135e;
            this.a.setValues(fArr);
            b0.f(this.f8132b, this.a);
        }

        Matrix a() {
            return this.a;
        }

        void c(PointF pointF) {
            this.f8134d = pointF.x;
            this.f8135e = pointF.y;
            b();
        }

        void d(float[] fArr) {
            System.arraycopy(fArr, 0, this.f8133c, 0, fArr.length);
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f {
        final float a;

        /* renamed from: b, reason: collision with root package name */
        final float f8136b;

        /* renamed from: c, reason: collision with root package name */
        final float f8137c;

        /* renamed from: d, reason: collision with root package name */
        final float f8138d;

        /* renamed from: e, reason: collision with root package name */
        final float f8139e;

        /* renamed from: f, reason: collision with root package name */
        final float f8140f;

        /* renamed from: g, reason: collision with root package name */
        final float f8141g;

        /* renamed from: h, reason: collision with root package name */
        final float f8142h;

        f(View view) {
            this.a = view.getTranslationX();
            this.f8136b = view.getTranslationY();
            this.f8137c = x0.I(view);
            this.f8138d = view.getScaleX();
            this.f8139e = view.getScaleY();
            this.f8140f = view.getRotationX();
            this.f8141g = view.getRotationY();
            this.f8142h = view.getRotation();
        }

        public void a(View view) {
            ChangeTransform.v(view, this.a, this.f8136b, this.f8137c, this.f8138d, this.f8139e, this.f8140f, this.f8141g, this.f8142h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return fVar.a == this.a && fVar.f8136b == this.f8136b && fVar.f8137c == this.f8137c && fVar.f8138d == this.f8138d && fVar.f8139e == this.f8139e && fVar.f8140f == this.f8140f && fVar.f8141g == this.f8141g && fVar.f8142h == this.f8142h;
        }

        public int hashCode() {
            float f4 = this.a;
            int floatToIntBits = (f4 != 0.0f ? Float.floatToIntBits(f4) : 0) * 31;
            float f5 = this.f8136b;
            int floatToIntBits2 = (floatToIntBits + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f8137c;
            int floatToIntBits3 = (floatToIntBits2 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.f8138d;
            int floatToIntBits4 = (floatToIntBits3 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.f8139e;
            int floatToIntBits5 = (floatToIntBits4 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0)) * 31;
            float f9 = this.f8140f;
            int floatToIntBits6 = (floatToIntBits5 + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0)) * 31;
            float f10 = this.f8141g;
            int floatToIntBits7 = (floatToIntBits6 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f8142h;
            return floatToIntBits7 + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8121b = true;
        this.f8122c = true;
        this.f8123d = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.f8233g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.f8121b = androidx.core.content.res.k.a(obtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.f8122c = androidx.core.content.res.k.a(obtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        obtainStyledAttributes.recycle();
    }

    private void p(t tVar) {
        View view = tVar.f8247b;
        if (view.getVisibility() == 8) {
            return;
        }
        tVar.a.put("android:changeTransform:parent", view.getParent());
        tVar.a.put("android:changeTransform:transforms", new f(view));
        Matrix matrix = view.getMatrix();
        tVar.a.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.f8122c) {
            Matrix matrix2 = new Matrix();
            b0.j((ViewGroup) view.getParent(), matrix2);
            matrix2.preTranslate(-r2.getScrollX(), -r2.getScrollY());
            tVar.a.put("android:changeTransform:parentMatrix", matrix2);
            tVar.a.put("android:changeTransform:intermediateMatrix", view.getTag(n3.e.f12914g));
            tVar.a.put("android:changeTransform:intermediateParentMatrix", view.getTag(n3.e.f12910c));
        }
    }

    private void q(ViewGroup viewGroup, t tVar, t tVar2) {
        View view = tVar2.f8247b;
        Matrix matrix = new Matrix((Matrix) tVar2.a.get("android:changeTransform:parentMatrix"));
        b0.k(viewGroup, matrix);
        androidx.transition.e a3 = i.a(view, viewGroup, matrix);
        if (a3 == null) {
            return;
        }
        a3.a((ViewGroup) tVar.a.get("android:changeTransform:parent"), tVar.f8247b);
        Transition transition = this;
        while (true) {
            Transition transition2 = transition.mParent;
            if (transition2 == null) {
                break;
            } else {
                transition = transition2;
            }
        }
        transition.addListener(new d(view, a3));
        if (f8120h) {
            View view2 = tVar.f8247b;
            if (view2 != tVar2.f8247b) {
                b0.h(view2, 0.0f);
            }
            b0.h(view, 1.0f);
        }
    }

    private ObjectAnimator r(t tVar, t tVar2, boolean z4) {
        Matrix matrix = (Matrix) tVar.a.get("android:changeTransform:matrix");
        Matrix matrix2 = (Matrix) tVar2.a.get("android:changeTransform:matrix");
        if (matrix == null) {
            matrix = k.a;
        }
        if (matrix2 == null) {
            matrix2 = k.a;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        f fVar = (f) tVar2.a.get("android:changeTransform:transforms");
        View view = tVar2.f8247b;
        t(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        e eVar = new e(view, fArr);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(eVar, PropertyValuesHolder.ofObject(f8118f, new androidx.transition.c(new float[9]), fArr, fArr2), m.a(f8119g, getPathMotion().a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        c cVar = new c(z4, matrix3, view, fVar, eVar);
        ofPropertyValuesHolder.addListener(cVar);
        androidx.transition.a.a(ofPropertyValuesHolder, cVar);
        return ofPropertyValuesHolder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001d, code lost:
    
        if (r4 == r5) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (r5 == r4.f8247b) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean s(android.view.ViewGroup r4, android.view.ViewGroup r5) {
        /*
            r3 = this;
            boolean r0 = r3.isValidTarget(r4)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1d
            boolean r0 = r3.isValidTarget(r5)
            if (r0 != 0) goto Lf
            goto L1d
        Lf:
            androidx.transition.t r4 = r3.getMatchedTransitionValues(r4, r1)
            if (r4 == 0) goto L20
            android.view.View r4 = r4.f8247b
            if (r5 != r4) goto L1a
            goto L1b
        L1a:
            r1 = r2
        L1b:
            r2 = r1
            goto L20
        L1d:
            if (r4 != r5) goto L1a
            goto L1b
        L20:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.s(android.view.ViewGroup, android.view.ViewGroup):boolean");
    }

    static void t(View view) {
        v(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    private void u(t tVar, t tVar2) {
        Matrix matrix = (Matrix) tVar2.a.get("android:changeTransform:parentMatrix");
        tVar2.f8247b.setTag(n3.e.f12910c, matrix);
        Matrix matrix2 = this.f8123d;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) tVar.a.get("android:changeTransform:matrix");
        if (matrix3 == null) {
            matrix3 = new Matrix();
            tVar.a.put("android:changeTransform:matrix", matrix3);
        }
        matrix3.postConcat((Matrix) tVar.a.get("android:changeTransform:parentMatrix"));
        matrix3.postConcat(matrix2);
    }

    static void v(View view, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        view.setTranslationX(f4);
        view.setTranslationY(f5);
        x0.C0(view, f6);
        view.setScaleX(f7);
        view.setScaleY(f8);
        view.setRotationX(f9);
        view.setRotationY(f10);
        view.setRotation(f11);
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(t tVar) {
        p(tVar);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(t tVar) {
        p(tVar);
        if (f8120h) {
            return;
        }
        ((ViewGroup) tVar.f8247b.getParent()).startViewTransition(tVar.f8247b);
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, t tVar, t tVar2) {
        if (tVar == null || tVar2 == null || !tVar.a.containsKey("android:changeTransform:parent") || !tVar2.a.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) tVar.a.get("android:changeTransform:parent");
        boolean z4 = this.f8122c && !s(viewGroup2, (ViewGroup) tVar2.a.get("android:changeTransform:parent"));
        Matrix matrix = (Matrix) tVar.a.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            tVar.a.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) tVar.a.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            tVar.a.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z4) {
            u(tVar, tVar2);
        }
        ObjectAnimator r4 = r(tVar, tVar2, z4);
        if (z4 && r4 != null && this.f8121b) {
            q(viewGroup, tVar, tVar2);
        } else if (!f8120h) {
            viewGroup2.endViewTransition(tVar.f8247b);
        }
        return r4;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return f8117e;
    }
}
