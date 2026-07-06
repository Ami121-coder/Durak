package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;

/* loaded from: classes.dex */
public abstract class Visibility extends Transition {
    private static final String[] sTransitionProperties = {"android:visibility:visibility", "android:visibility:parent"};
    private int mMode;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends q {
        final /* synthetic */ ViewGroup a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f8171b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f8172c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.a = viewGroup;
            this.f8171b = view;
            this.f8172c = view2;
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionEnd(Transition transition) {
            this.f8172c.setTag(n3.e.f12911d, null);
            y.b(this.a).d(this.f8171b);
            transition.removeListener(this);
        }

        @Override // androidx.transition.q, androidx.transition.Transition.f
        public void onTransitionPause(Transition transition) {
            y.b(this.a).d(this.f8171b);
        }

        @Override // androidx.transition.q, androidx.transition.Transition.f
        public void onTransitionResume(Transition transition) {
            if (this.f8171b.getParent() == null) {
                y.b(this.a).c(this.f8171b);
            } else {
                Visibility.this.cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter implements Transition.f {
        private final View a;

        /* renamed from: b, reason: collision with root package name */
        private final int f8174b;

        /* renamed from: c, reason: collision with root package name */
        private final ViewGroup f8175c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f8176d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f8177e;

        /* renamed from: f, reason: collision with root package name */
        boolean f8178f = false;

        b(View view, int i4, boolean z4) {
            this.a = view;
            this.f8174b = i4;
            this.f8175c = (ViewGroup) view.getParent();
            this.f8176d = z4;
            b(true);
        }

        private void a() {
            if (!this.f8178f) {
                b0.i(this.a, this.f8174b);
                ViewGroup viewGroup = this.f8175c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            b(false);
        }

        private void b(boolean z4) {
            ViewGroup viewGroup;
            if (!this.f8176d || this.f8177e == z4 || (viewGroup = this.f8175c) == null) {
                return;
            }
            this.f8177e = z4;
            y.d(viewGroup, z4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f8178f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f8178f) {
                return;
            }
            b0.i(this.a, this.f8174b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f8178f) {
                return;
            }
            b0.i(this.a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionCancel(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionEnd(Transition transition) {
            a();
            transition.removeListener(this);
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionPause(Transition transition) {
            b(false);
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionResume(Transition transition) {
            b(true);
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionStart(Transition transition) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {
        boolean a;

        /* renamed from: b, reason: collision with root package name */
        boolean f8179b;

        /* renamed from: c, reason: collision with root package name */
        int f8180c;

        /* renamed from: d, reason: collision with root package name */
        int f8181d;

        /* renamed from: e, reason: collision with root package name */
        ViewGroup f8182e;

        /* renamed from: f, reason: collision with root package name */
        ViewGroup f8183f;

        c() {
        }
    }

    public Visibility() {
        this.mMode = 3;
    }

    @SuppressLint({"RestrictedApi"})
    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMode = 3;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.f8231e);
        int g4 = androidx.core.content.res.k.g(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        obtainStyledAttributes.recycle();
        if (g4 != 0) {
            setMode(g4);
        }
    }

    private void p(t tVar) {
        tVar.a.put("android:visibility:visibility", Integer.valueOf(tVar.f8247b.getVisibility()));
        tVar.a.put("android:visibility:parent", tVar.f8247b.getParent());
        int[] iArr = new int[2];
        tVar.f8247b.getLocationOnScreen(iArr);
        tVar.a.put("android:visibility:screenLocation", iArr);
    }

    private c q(t tVar, t tVar2) {
        c cVar = new c();
        cVar.a = false;
        cVar.f8179b = false;
        if (tVar == null || !tVar.a.containsKey("android:visibility:visibility")) {
            cVar.f8180c = -1;
            cVar.f8182e = null;
        } else {
            cVar.f8180c = ((Integer) tVar.a.get("android:visibility:visibility")).intValue();
            cVar.f8182e = (ViewGroup) tVar.a.get("android:visibility:parent");
        }
        if (tVar2 == null || !tVar2.a.containsKey("android:visibility:visibility")) {
            cVar.f8181d = -1;
            cVar.f8183f = null;
        } else {
            cVar.f8181d = ((Integer) tVar2.a.get("android:visibility:visibility")).intValue();
            cVar.f8183f = (ViewGroup) tVar2.a.get("android:visibility:parent");
        }
        if (tVar != null && tVar2 != null) {
            int i4 = cVar.f8180c;
            int i5 = cVar.f8181d;
            if (i4 == i5 && cVar.f8182e == cVar.f8183f) {
                return cVar;
            }
            if (i4 != i5) {
                if (i4 == 0) {
                    cVar.f8179b = false;
                    cVar.a = true;
                } else if (i5 == 0) {
                    cVar.f8179b = true;
                    cVar.a = true;
                }
            } else if (cVar.f8183f == null) {
                cVar.f8179b = false;
                cVar.a = true;
            } else if (cVar.f8182e == null) {
                cVar.f8179b = true;
                cVar.a = true;
            }
        } else if (tVar == null && cVar.f8181d == 0) {
            cVar.f8179b = true;
            cVar.a = true;
        } else if (tVar2 == null && cVar.f8180c == 0) {
            cVar.f8179b = false;
            cVar.a = true;
        }
        return cVar;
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
        c q4 = q(tVar, tVar2);
        if (!q4.a) {
            return null;
        }
        if (q4.f8182e == null && q4.f8183f == null) {
            return null;
        }
        return q4.f8179b ? onAppear(viewGroup, tVar, q4.f8180c, tVar2, q4.f8181d) : onDisappear(viewGroup, tVar, q4.f8180c, tVar2, q4.f8181d);
    }

    public int getMode() {
        return this.mMode;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    @Override // androidx.transition.Transition
    public boolean isTransitionRequired(t tVar, t tVar2) {
        if (tVar == null && tVar2 == null) {
            return false;
        }
        if (tVar != null && tVar2 != null && tVar2.a.containsKey("android:visibility:visibility") != tVar.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c q4 = q(tVar, tVar2);
        if (q4.a) {
            return q4.f8180c == 0 || q4.f8181d == 0;
        }
        return false;
    }

    public Animator onAppear(ViewGroup viewGroup, View view, t tVar, t tVar2) {
        return null;
    }

    public Animator onAppear(ViewGroup viewGroup, t tVar, int i4, t tVar2, int i5) {
        if ((this.mMode & 1) != 1 || tVar2 == null) {
            return null;
        }
        if (tVar == null) {
            View view = (View) tVar2.f8247b.getParent();
            if (q(getMatchedTransitionValues(view, false), getTransitionValues(view, false)).a) {
                return null;
            }
        }
        return onAppear(viewGroup, tVar2.f8247b, tVar, tVar2);
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, t tVar, t tVar2) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x008f, code lost:
    
        if (r17.mCanRemoveViews != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.animation.Animator onDisappear(android.view.ViewGroup r18, androidx.transition.t r19, int r20, androidx.transition.t r21, int r22) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.onDisappear(android.view.ViewGroup, androidx.transition.t, int, androidx.transition.t, int):android.animation.Animator");
    }

    public void setMode(int i4) {
        if ((i4 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.mMode = i4;
    }
}
