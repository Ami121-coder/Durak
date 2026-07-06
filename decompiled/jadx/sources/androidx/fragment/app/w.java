package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.x0;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.k0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class w {
    private final n a;

    /* renamed from: b, reason: collision with root package name */
    private final x f5491b;

    /* renamed from: c, reason: collision with root package name */
    private final Fragment f5492c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5493d = false;

    /* renamed from: e, reason: collision with root package name */
    private int f5494e = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f5495b;

        a(View view) {
            this.f5495b = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f5495b.removeOnAttachStateChangeListener(this);
            x0.f0(this.f5495b);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(n nVar, x xVar, Fragment fragment) {
        this.a = nVar;
        this.f5491b = xVar;
        this.f5492c = fragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(n nVar, x xVar, Fragment fragment, FragmentState fragmentState) {
        this.a = nVar;
        this.f5491b = xVar;
        this.f5492c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = fragmentState.f5351n;
        if (bundle != null) {
            fragment.mSavedFragmentState = bundle;
        } else {
            fragment.mSavedFragmentState = new Bundle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(n nVar, x xVar, ClassLoader classLoader, k kVar, FragmentState fragmentState) {
        this.a = nVar;
        this.f5491b = xVar;
        Fragment a3 = fragmentState.a(kVar, classLoader);
        this.f5492c = a3;
        if (FragmentManager.I0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a3);
        }
    }

    private boolean l(View view) {
        if (view == this.f5492c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f5492c.mView) {
                return true;
            }
        }
        return false;
    }

    private Bundle q() {
        Bundle bundle = new Bundle();
        this.f5492c.performSaveInstanceState(bundle);
        this.a.j(this.f5492c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f5492c.mView != null) {
            s();
        }
        if (this.f5492c.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f5492c.mSavedViewState);
        }
        if (this.f5492c.mSavedViewRegistryState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f5492c.mSavedViewRegistryState);
        }
        if (!this.f5492c.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f5492c.mUserVisibleHint);
        }
        return bundle;
    }

    void a() {
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f5492c);
        }
        Fragment fragment = this.f5492c;
        fragment.performActivityCreated(fragment.mSavedFragmentState);
        n nVar = this.a;
        Fragment fragment2 = this.f5492c;
        nVar.a(fragment2, fragment2.mSavedFragmentState, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        int j2 = this.f5491b.j(this.f5492c);
        Fragment fragment = this.f5492c;
        fragment.mContainer.addView(fragment.mView, j2);
    }

    void c() {
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f5492c);
        }
        Fragment fragment = this.f5492c;
        Fragment fragment2 = fragment.mTarget;
        w wVar = null;
        if (fragment2 != null) {
            w n4 = this.f5491b.n(fragment2.mWho);
            if (n4 == null) {
                throw new IllegalStateException("Fragment " + this.f5492c + " declared target fragment " + this.f5492c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f5492c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            wVar = n4;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (wVar = this.f5491b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f5492c + " declared target fragment " + this.f5492c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (wVar != null) {
            wVar.m();
        }
        Fragment fragment4 = this.f5492c;
        fragment4.mHost = fragment4.mFragmentManager.v0();
        Fragment fragment5 = this.f5492c;
        fragment5.mParentFragment = fragment5.mFragmentManager.y0();
        this.a.g(this.f5492c, false);
        this.f5492c.performAttach();
        this.a.b(this.f5492c, false);
    }

    int d() {
        Fragment fragment = this.f5492c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int i4 = this.f5494e;
        int i5 = b.a[fragment.mMaxState.ordinal()];
        if (i5 != 1) {
            i4 = i5 != 2 ? i5 != 3 ? i5 != 4 ? Math.min(i4, -1) : Math.min(i4, 0) : Math.min(i4, 1) : Math.min(i4, 5);
        }
        Fragment fragment2 = this.f5492c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                i4 = Math.max(this.f5494e, 2);
                View view = this.f5492c.mView;
                if (view != null && view.getParent() == null) {
                    i4 = Math.min(i4, 2);
                }
            } else {
                i4 = this.f5494e < 4 ? Math.min(i4, fragment2.mState) : Math.min(i4, 1);
            }
        }
        if (!this.f5492c.mAdded) {
            i4 = Math.min(i4, 1);
        }
        Fragment fragment3 = this.f5492c;
        ViewGroup viewGroup = fragment3.mContainer;
        SpecialEffectsController.Operation.LifecycleImpact l4 = viewGroup != null ? SpecialEffectsController.n(viewGroup, fragment3.getParentFragmentManager()).l(this) : null;
        if (l4 == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            i4 = Math.min(i4, 6);
        } else if (l4 == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            i4 = Math.max(i4, 3);
        } else {
            Fragment fragment4 = this.f5492c;
            if (fragment4.mRemoving) {
                i4 = fragment4.isInBackStack() ? Math.min(i4, 1) : Math.min(i4, -1);
            }
        }
        Fragment fragment5 = this.f5492c;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            i4 = Math.min(i4, 4);
        }
        if (FragmentManager.I0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i4 + " for " + this.f5492c);
        }
        return i4;
    }

    void e() {
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f5492c);
        }
        Fragment fragment = this.f5492c;
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            this.f5492c.mState = 1;
            return;
        }
        this.a.h(fragment, fragment.mSavedFragmentState, false);
        Fragment fragment2 = this.f5492c;
        fragment2.performCreate(fragment2.mSavedFragmentState);
        n nVar = this.a;
        Fragment fragment3 = this.f5492c;
        nVar.c(fragment3, fragment3.mSavedFragmentState, false);
    }

    void f() {
        String str;
        if (this.f5492c.mFromLayout) {
            return;
        }
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f5492c);
        }
        Fragment fragment = this.f5492c;
        LayoutInflater performGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        Fragment fragment2 = this.f5492c;
        ViewGroup viewGroup = fragment2.mContainer;
        if (viewGroup == null) {
            int i4 = fragment2.mContainerId;
            if (i4 == 0) {
                viewGroup = null;
            } else {
                if (i4 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f5492c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment2.mFragmentManager.r0().c(this.f5492c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment3 = this.f5492c;
                    if (!fragment3.mRestored) {
                        try {
                            str = fragment3.getResources().getResourceName(this.f5492c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f5492c.mContainerId) + " (" + str + ") for fragment " + this.f5492c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    FragmentStrictMode.n(this.f5492c, viewGroup);
                }
            }
        }
        Fragment fragment4 = this.f5492c;
        fragment4.mContainer = viewGroup;
        fragment4.performCreateView(performGetLayoutInflater, viewGroup, fragment4.mSavedFragmentState);
        View view = this.f5492c.mView;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.f5492c;
            fragment5.mView.setTag(q0.b.a, fragment5);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment6 = this.f5492c;
            if (fragment6.mHidden) {
                fragment6.mView.setVisibility(8);
            }
            if (x0.N(this.f5492c.mView)) {
                x0.f0(this.f5492c.mView);
            } else {
                View view2 = this.f5492c.mView;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            this.f5492c.performViewCreated();
            n nVar = this.a;
            Fragment fragment7 = this.f5492c;
            nVar.m(fragment7, fragment7.mView, fragment7.mSavedFragmentState, false);
            int visibility = this.f5492c.mView.getVisibility();
            this.f5492c.setPostOnViewCreatedAlpha(this.f5492c.mView.getAlpha());
            Fragment fragment8 = this.f5492c;
            if (fragment8.mContainer != null && visibility == 0) {
                View findFocus = fragment8.mView.findFocus();
                if (findFocus != null) {
                    this.f5492c.setFocusedView(findFocus);
                    if (FragmentManager.I0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.f5492c);
                    }
                }
                this.f5492c.mView.setAlpha(0.0f);
            }
        }
        this.f5492c.mState = 2;
    }

    void g() {
        Fragment f4;
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f5492c);
        }
        Fragment fragment = this.f5492c;
        boolean z4 = true;
        boolean z5 = fragment.mRemoving && !fragment.isInBackStack();
        if (z5) {
            Fragment fragment2 = this.f5492c;
            if (!fragment2.mBeingSaved) {
                this.f5491b.B(fragment2.mWho, null);
            }
        }
        if (!z5 && !this.f5491b.p().r(this.f5492c)) {
            String str = this.f5492c.mTargetWho;
            if (str != null && (f4 = this.f5491b.f(str)) != null && f4.mRetainInstance) {
                this.f5492c.mTarget = f4;
            }
            this.f5492c.mState = 0;
            return;
        }
        l lVar = this.f5492c.mHost;
        if (lVar instanceof k0) {
            z4 = this.f5491b.p().o();
        } else if (lVar.f() instanceof Activity) {
            z4 = true ^ ((Activity) lVar.f()).isChangingConfigurations();
        }
        if ((z5 && !this.f5492c.mBeingSaved) || z4) {
            this.f5491b.p().g(this.f5492c);
        }
        this.f5492c.performDestroy();
        this.a.d(this.f5492c, false);
        for (w wVar : this.f5491b.k()) {
            if (wVar != null) {
                Fragment k4 = wVar.k();
                if (this.f5492c.mWho.equals(k4.mTargetWho)) {
                    k4.mTarget = this.f5492c;
                    k4.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f5492c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f5491b.f(str2);
        }
        this.f5491b.s(this);
    }

    void h() {
        View view;
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f5492c);
        }
        Fragment fragment = this.f5492c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f5492c.performDestroyView();
        this.a.n(this.f5492c, false);
        Fragment fragment2 = this.f5492c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.n(null);
        this.f5492c.mInLayout = false;
    }

    void i() {
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f5492c);
        }
        this.f5492c.performDetach();
        this.a.e(this.f5492c, false);
        Fragment fragment = this.f5492c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f5491b.p().r(this.f5492c)) {
            return;
        }
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f5492c);
        }
        this.f5492c.initState();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        Fragment fragment = this.f5492c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.I0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f5492c);
            }
            Fragment fragment2 = this.f5492c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(fragment2.mSavedFragmentState), null, this.f5492c.mSavedFragmentState);
            View view = this.f5492c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f5492c;
                fragment3.mView.setTag(q0.b.a, fragment3);
                Fragment fragment4 = this.f5492c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f5492c.performViewCreated();
                n nVar = this.a;
                Fragment fragment5 = this.f5492c;
                nVar.m(fragment5, fragment5.mView, fragment5.mSavedFragmentState, false);
                this.f5492c.mState = 2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment k() {
        return this.f5492c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f5493d) {
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f5493d = true;
            boolean z4 = false;
            while (true) {
                int d3 = d();
                Fragment fragment = this.f5492c;
                int i4 = fragment.mState;
                if (d3 == i4) {
                    if (!z4 && i4 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f5492c.mBeingSaved) {
                        if (FragmentManager.I0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f5492c);
                        }
                        this.f5491b.p().g(this.f5492c);
                        this.f5491b.s(this);
                        if (FragmentManager.I0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f5492c);
                        }
                        this.f5492c.initState();
                    }
                    Fragment fragment2 = this.f5492c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            SpecialEffectsController n4 = SpecialEffectsController.n(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f5492c.mHidden) {
                                n4.c(this);
                            } else {
                                n4.e(this);
                            }
                        }
                        Fragment fragment3 = this.f5492c;
                        FragmentManager fragmentManager = fragment3.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.G0(fragment3);
                        }
                        Fragment fragment4 = this.f5492c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f5492c.mChildFragmentManager.J();
                    }
                    this.f5493d = false;
                    return;
                }
                if (d3 <= i4) {
                    switch (i4 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f5491b.q(fragment.mWho) == null) {
                                r();
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f5492c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.I0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f5492c);
                            }
                            Fragment fragment5 = this.f5492c;
                            if (fragment5.mBeingSaved) {
                                r();
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                s();
                            }
                            Fragment fragment6 = this.f5492c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                SpecialEffectsController.n(viewGroup2, fragment6.getParentFragmentManager()).d(this);
                            }
                            this.f5492c.mState = 3;
                            break;
                        case 4:
                            v();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i4 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                SpecialEffectsController.n(viewGroup3, fragment.getParentFragmentManager()).b(SpecialEffectsController.Operation.State.b(this.f5492c.mView.getVisibility()), this);
                            }
                            this.f5492c.mState = 4;
                            break;
                        case 5:
                            u();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z4 = true;
            }
        } catch (Throwable th) {
            this.f5493d = false;
            throw th;
        }
    }

    void n() {
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f5492c);
        }
        this.f5492c.performPause();
        this.a.f(this.f5492c, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(ClassLoader classLoader) {
        Bundle bundle = this.f5492c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f5492c;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f5492c;
        fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("android:view_registry_state");
        Fragment fragment3 = this.f5492c;
        fragment3.mTargetWho = fragment3.mSavedFragmentState.getString("android:target_state");
        Fragment fragment4 = this.f5492c;
        if (fragment4.mTargetWho != null) {
            fragment4.mTargetRequestCode = fragment4.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.f5492c;
        Boolean bool = fragment5.mSavedUserVisibleHint;
        if (bool != null) {
            fragment5.mUserVisibleHint = bool.booleanValue();
            this.f5492c.mSavedUserVisibleHint = null;
        } else {
            fragment5.mUserVisibleHint = fragment5.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.f5492c;
        if (fragment6.mUserVisibleHint) {
            return;
        }
        fragment6.mDeferStart = true;
    }

    void p() {
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f5492c);
        }
        View focusedView = this.f5492c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            boolean requestFocus = focusedView.requestFocus();
            if (FragmentManager.I0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(focusedView);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f5492c);
                sb.append(" resulting in focused view ");
                sb.append(this.f5492c.mView.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f5492c.setFocusedView(null);
        this.f5492c.performResume();
        this.a.i(this.f5492c, false);
        Fragment fragment = this.f5492c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        FragmentState fragmentState = new FragmentState(this.f5492c);
        Fragment fragment = this.f5492c;
        if (fragment.mState <= -1 || fragmentState.f5351n != null) {
            fragmentState.f5351n = fragment.mSavedFragmentState;
        } else {
            Bundle q4 = q();
            fragmentState.f5351n = q4;
            if (this.f5492c.mTargetWho != null) {
                if (q4 == null) {
                    fragmentState.f5351n = new Bundle();
                }
                fragmentState.f5351n.putString("android:target_state", this.f5492c.mTargetWho);
                int i4 = this.f5492c.mTargetRequestCode;
                if (i4 != 0) {
                    fragmentState.f5351n.putInt("android:target_req_state", i4);
                }
            }
        }
        this.f5491b.B(this.f5492c.mWho, fragmentState);
    }

    void s() {
        if (this.f5492c.mView == null) {
            return;
        }
        if (FragmentManager.I0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f5492c + " with view " + this.f5492c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f5492c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f5492c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f5492c.mViewLifecycleOwner.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f5492c.mSavedViewRegistryState = bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(int i4) {
        this.f5494e = i4;
    }

    void u() {
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f5492c);
        }
        this.f5492c.performStart();
        this.a.k(this.f5492c, false);
    }

    void v() {
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f5492c);
        }
        this.f5492c.performStop();
        this.a.l(this.f5492c, false);
    }
}
