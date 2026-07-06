package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.x0;
import java.util.Map;

/* loaded from: classes.dex */
public class ChangeBounds extends Transition {
    private boolean mReparent;
    private boolean mResizeClip;
    private int[] mTempLocation;
    private static final String[] sTransitionProperties = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property<Drawable, PointF> DRAWABLE_ORIGIN_PROPERTY = new b(PointF.class, "boundsOrigin");
    private static final Property<k, PointF> TOP_LEFT_PROPERTY = new c(PointF.class, "topLeft");
    private static final Property<k, PointF> BOTTOM_RIGHT_PROPERTY = new d(PointF.class, "bottomRight");
    private static final Property<View, PointF> BOTTOM_RIGHT_ONLY_PROPERTY = new e(PointF.class, "bottomRight");
    private static final Property<View, PointF> TOP_LEFT_ONLY_PROPERTY = new f(PointF.class, "topLeft");
    private static final Property<View, PointF> POSITION_PROPERTY = new g(PointF.class, "position");
    private static n sRectEvaluator = new n();

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f8091b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f8092c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f8093d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f4) {
            this.a = viewGroup;
            this.f8091b = bitmapDrawable;
            this.f8092c = view;
            this.f8093d = f4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b0.b(this.a).b(this.f8091b);
            b0.h(this.f8092c, this.f8093d);
        }
    }

    /* loaded from: classes.dex */
    class b extends Property {
        private Rect a;

        b(Class cls, String str) {
            super(cls, str);
            this.a = new Rect();
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.a);
            Rect rect = this.a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.a);
            this.a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.a);
        }
    }

    /* loaded from: classes.dex */
    class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    /* loaded from: classes.dex */
    class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    /* loaded from: classes.dex */
    class e extends Property {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            b0.g(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* loaded from: classes.dex */
    class f extends Property {
        f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            b0.g(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* loaded from: classes.dex */
    class g extends Property {
        g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            b0.g(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* loaded from: classes.dex */
    class h extends AnimatorListenerAdapter {
        final /* synthetic */ k a;
        private k mViewBounds;

        h(k kVar) {
            this.a = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* loaded from: classes.dex */
    class i extends AnimatorListenerAdapter {
        private boolean a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f8096b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f8097c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8098d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f8099e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f8100f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f8101g;

        i(View view, Rect rect, int i4, int i5, int i6, int i7) {
            this.f8096b = view;
            this.f8097c = rect;
            this.f8098d = i4;
            this.f8099e = i5;
            this.f8100f = i6;
            this.f8101g = i7;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            x0.o0(this.f8096b, this.f8097c);
            b0.g(this.f8096b, this.f8098d, this.f8099e, this.f8100f, this.f8101g);
        }
    }

    /* loaded from: classes.dex */
    class j extends q {
        boolean a = false;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f8103b;

        j(ViewGroup viewGroup) {
            this.f8103b = viewGroup;
        }

        @Override // androidx.transition.q, androidx.transition.Transition.f
        public void onTransitionCancel(Transition transition) {
            y.d(this.f8103b, false);
            this.a = true;
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionEnd(Transition transition) {
            if (!this.a) {
                y.d(this.f8103b, false);
            }
            transition.removeListener(this);
        }

        @Override // androidx.transition.q, androidx.transition.Transition.f
        public void onTransitionPause(Transition transition) {
            y.d(this.f8103b, false);
        }

        @Override // androidx.transition.q, androidx.transition.Transition.f
        public void onTransitionResume(Transition transition) {
            y.d(this.f8103b, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class k {
        private int a;

        /* renamed from: b, reason: collision with root package name */
        private int f8105b;

        /* renamed from: c, reason: collision with root package name */
        private int f8106c;

        /* renamed from: d, reason: collision with root package name */
        private int f8107d;

        /* renamed from: e, reason: collision with root package name */
        private View f8108e;

        /* renamed from: f, reason: collision with root package name */
        private int f8109f;

        /* renamed from: g, reason: collision with root package name */
        private int f8110g;

        k(View view) {
            this.f8108e = view;
        }

        private void b() {
            b0.g(this.f8108e, this.a, this.f8105b, this.f8106c, this.f8107d);
            this.f8109f = 0;
            this.f8110g = 0;
        }

        void a(PointF pointF) {
            this.f8106c = Math.round(pointF.x);
            this.f8107d = Math.round(pointF.y);
            int i4 = this.f8110g + 1;
            this.f8110g = i4;
            if (this.f8109f == i4) {
                b();
            }
        }

        void c(PointF pointF) {
            this.a = Math.round(pointF.x);
            this.f8105b = Math.round(pointF.y);
            int i4 = this.f8109f + 1;
            this.f8109f = i4;
            if (i4 == this.f8110g) {
                b();
            }
        }
    }

    public ChangeBounds() {
        this.mTempLocation = new int[2];
        this.mResizeClip = false;
        this.mReparent = false;
    }

    @SuppressLint({"RestrictedApi"})
    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTempLocation = new int[2];
        this.mResizeClip = false;
        this.mReparent = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.f8230d);
        boolean a3 = androidx.core.content.res.k.a(obtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        obtainStyledAttributes.recycle();
        setResizeClip(a3);
    }

    private void p(t tVar) {
        View view = tVar.f8247b;
        if (!x0.O(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        tVar.a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        tVar.a.put("android:changeBounds:parent", tVar.f8247b.getParent());
        if (this.mReparent) {
            tVar.f8247b.getLocationInWindow(this.mTempLocation);
            tVar.a.put("android:changeBounds:windowX", Integer.valueOf(this.mTempLocation[0]));
            tVar.a.put("android:changeBounds:windowY", Integer.valueOf(this.mTempLocation[1]));
        }
        if (this.mResizeClip) {
            tVar.a.put("android:changeBounds:clip", x0.t(view));
        }
    }

    private boolean q(View view, View view2) {
        if (!this.mReparent) {
            return true;
        }
        t matchedTransitionValues = getMatchedTransitionValues(view, true);
        if (matchedTransitionValues == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == matchedTransitionValues.f8247b) {
            return true;
        }
        return false;
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(t tVar) {
        p(tVar);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(t tVar) {
        p(tVar);
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, t tVar, t tVar2) {
        int i4;
        View view;
        int i5;
        ObjectAnimator objectAnimator;
        Animator c2;
        if (tVar == null || tVar2 == null) {
            return null;
        }
        Map map = tVar.a;
        Map map2 = tVar2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = tVar2.f8247b;
        if (!q(viewGroup2, viewGroup3)) {
            int intValue = ((Integer) tVar.a.get("android:changeBounds:windowX")).intValue();
            int intValue2 = ((Integer) tVar.a.get("android:changeBounds:windowY")).intValue();
            int intValue3 = ((Integer) tVar2.a.get("android:changeBounds:windowX")).intValue();
            int intValue4 = ((Integer) tVar2.a.get("android:changeBounds:windowY")).intValue();
            if (intValue == intValue3 && intValue2 == intValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.mTempLocation);
            Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(createBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
            float c4 = b0.c(view2);
            b0.h(view2, 0.0f);
            b0.b(viewGroup).a(bitmapDrawable);
            PathMotion pathMotion = getPathMotion();
            int[] iArr = this.mTempLocation;
            int i6 = iArr[0];
            int i7 = iArr[1];
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, m.a(DRAWABLE_ORIGIN_PROPERTY, pathMotion.a(intValue - i6, intValue2 - i7, intValue3 - i6, intValue4 - i7)));
            ofPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, c4));
            return ofPropertyValuesHolder;
        }
        Rect rect = (Rect) tVar.a.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) tVar2.a.get("android:changeBounds:bounds");
        int i8 = rect.left;
        int i9 = rect2.left;
        int i10 = rect.top;
        int i11 = rect2.top;
        int i12 = rect.right;
        int i13 = rect2.right;
        int i14 = rect.bottom;
        int i15 = rect2.bottom;
        int i16 = i12 - i8;
        int i17 = i14 - i10;
        int i18 = i13 - i9;
        int i19 = i15 - i11;
        Rect rect3 = (Rect) tVar.a.get("android:changeBounds:clip");
        Rect rect4 = (Rect) tVar2.a.get("android:changeBounds:clip");
        if ((i16 == 0 || i17 == 0) && (i18 == 0 || i19 == 0)) {
            i4 = 0;
        } else {
            i4 = (i8 == i9 && i10 == i11) ? 0 : 1;
            if (i12 != i13 || i14 != i15) {
                i4++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i4++;
        }
        if (i4 <= 0) {
            return null;
        }
        if (this.mResizeClip) {
            view = view2;
            b0.g(view, i8, i10, Math.max(i16, i18) + i8, Math.max(i17, i19) + i10);
            ObjectAnimator a3 = (i8 == i9 && i10 == i11) ? null : l.a(view, POSITION_PROPERTY, getPathMotion().a(i8, i10, i9, i11));
            if (rect3 == null) {
                i5 = 0;
                rect3 = new Rect(0, 0, i16, i17);
            } else {
                i5 = 0;
            }
            Rect rect5 = rect4 == null ? new Rect(i5, i5, i18, i19) : rect4;
            if (rect3.equals(rect5)) {
                objectAnimator = null;
            } else {
                x0.o0(view, rect3);
                n nVar = sRectEvaluator;
                Object[] objArr = new Object[2];
                objArr[i5] = rect3;
                objArr[1] = rect5;
                ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", nVar, objArr);
                ofObject.addListener(new i(view, rect4, i9, i11, i13, i15));
                objectAnimator = ofObject;
            }
            c2 = s.c(a3, objectAnimator);
        } else {
            view = view2;
            b0.g(view, i8, i10, i12, i14);
            if (i4 != 2) {
                c2 = (i8 == i9 && i10 == i11) ? l.a(view, BOTTOM_RIGHT_ONLY_PROPERTY, getPathMotion().a(i12, i14, i13, i15)) : l.a(view, TOP_LEFT_ONLY_PROPERTY, getPathMotion().a(i8, i10, i9, i11));
            } else if (i16 == i18 && i17 == i19) {
                c2 = l.a(view, POSITION_PROPERTY, getPathMotion().a(i8, i10, i9, i11));
            } else {
                k kVar = new k(view);
                ObjectAnimator a5 = l.a(kVar, TOP_LEFT_PROPERTY, getPathMotion().a(i8, i10, i9, i11));
                ObjectAnimator a6 = l.a(kVar, BOTTOM_RIGHT_PROPERTY, getPathMotion().a(i12, i14, i13, i15));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(a5, a6);
                animatorSet.addListener(new h(kVar));
                c2 = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            y.d(viewGroup4, true);
            addListener(new j(viewGroup4));
        }
        return c2;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public void setResizeClip(boolean z4) {
        this.mResizeClip = z4;
    }
}
