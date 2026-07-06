package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.view.k0;

/* loaded from: classes.dex */
abstract class h {

    /* loaded from: classes.dex */
    static class a {
        public final Animation a;

        /* renamed from: b, reason: collision with root package name */
        public final Animator f5455b;

        a(Animator animator) {
            this.a = null;
            this.f5455b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }

        a(Animation animation) {
            this.a = animation;
            this.f5455b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }
    }

    /* loaded from: classes.dex */
    static class b extends AnimationSet implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final ViewGroup f5456b;

        /* renamed from: c, reason: collision with root package name */
        private final View f5457c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f5458d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f5459e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f5460f;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f5460f = true;
            this.f5456b = viewGroup;
            this.f5457c = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j2, Transformation transformation) {
            this.f5460f = true;
            if (this.f5458d) {
                return !this.f5459e;
            }
            if (!super.getTransformation(j2, transformation)) {
                this.f5458d = true;
                k0.a(this.f5456b, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j2, Transformation transformation, float f4) {
            this.f5460f = true;
            if (this.f5458d) {
                return !this.f5459e;
            }
            if (!super.getTransformation(j2, transformation, f4)) {
                this.f5458d = true;
                k0.a(this.f5456b, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5458d || !this.f5460f) {
                this.f5456b.endViewTransition(this.f5457c);
                this.f5459e = true;
            } else {
                this.f5460f = false;
                this.f5456b.post(this);
            }
        }
    }

    private static int a(Fragment fragment, boolean z4, boolean z5) {
        return z5 ? z4 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim() : z4 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a b(Context context, Fragment fragment, boolean z4, boolean z5) {
        int nextTransition = fragment.getNextTransition();
        int a3 = a(fragment, z4, z5);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            int i4 = q0.b.f13122c;
            if (viewGroup.getTag(i4) != null) {
                fragment.mContainer.setTag(i4, null);
            }
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation onCreateAnimation = fragment.onCreateAnimation(nextTransition, z4, a3);
        if (onCreateAnimation != null) {
            return new a(onCreateAnimation);
        }
        Animator onCreateAnimator = fragment.onCreateAnimator(nextTransition, z4, a3);
        if (onCreateAnimator != null) {
            return new a(onCreateAnimator);
        }
        if (a3 == 0 && nextTransition != 0) {
            a3 = d(context, nextTransition, z4);
        }
        if (a3 != 0) {
            boolean equals = "anim".equals(context.getResources().getResourceTypeName(a3));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, a3);
                    if (loadAnimation != null) {
                        return new a(loadAnimation);
                    }
                } catch (Resources.NotFoundException e4) {
                    throw e4;
                } catch (RuntimeException unused) {
                }
            }
            try {
                Animator loadAnimator = AnimatorInflater.loadAnimator(context, a3);
                if (loadAnimator != null) {
                    return new a(loadAnimator);
                }
            } catch (RuntimeException e5) {
                if (equals) {
                    throw e5;
                }
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, a3);
                if (loadAnimation2 != null) {
                    return new a(loadAnimation2);
                }
            }
        }
        return null;
    }

    private static int c(Context context, int i4) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i4});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i4, boolean z4) {
        if (i4 == 4097) {
            return z4 ? q0.a.f13119e : q0.a.f13120f;
        }
        if (i4 == 8194) {
            return z4 ? q0.a.a : q0.a.f13116b;
        }
        if (i4 == 8197) {
            return z4 ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i4 == 4099) {
            return z4 ? q0.a.f13117c : q0.a.f13118d;
        }
        if (i4 != 4100) {
            return -1;
        }
        return z4 ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }
}
