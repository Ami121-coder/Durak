package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m implements LayoutInflater.Factory2 {

    /* renamed from: b, reason: collision with root package name */
    final FragmentManager f5466b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ w f5467b;

        a(w wVar) {
            this.f5467b = wVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment k4 = this.f5467b.k();
            this.f5467b.m();
            SpecialEffectsController.n((ViewGroup) k4.mView.getParent(), m.this.f5466b).j();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(FragmentManager fragmentManager) {
        this.f5466b = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        w w2;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f5466b);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q0.c.a);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(q0.c.f13123b);
        }
        int resourceId = obtainStyledAttributes.getResourceId(q0.c.f13124c, -1);
        String string = obtainStyledAttributes.getString(q0.c.f13125d);
        obtainStyledAttributes.recycle();
        if (attributeValue == null || !k.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment i02 = resourceId != -1 ? this.f5466b.i0(resourceId) : null;
        if (i02 == null && string != null) {
            i02 = this.f5466b.j0(string);
        }
        if (i02 == null && id != -1) {
            i02 = this.f5466b.i0(id);
        }
        if (i02 == null) {
            i02 = this.f5466b.t0().a(context.getClassLoader(), attributeValue);
            i02.mFromLayout = true;
            i02.mFragmentId = resourceId != 0 ? resourceId : id;
            i02.mContainerId = id;
            i02.mTag = string;
            i02.mInLayout = true;
            FragmentManager fragmentManager = this.f5466b;
            i02.mFragmentManager = fragmentManager;
            i02.mHost = fragmentManager.v0();
            i02.onInflate(this.f5466b.v0().f(), attributeSet, i02.mSavedFragmentState);
            w2 = this.f5466b.j(i02);
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Fragment " + i02 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (i02.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            i02.mInLayout = true;
            FragmentManager fragmentManager2 = this.f5466b;
            i02.mFragmentManager = fragmentManager2;
            i02.mHost = fragmentManager2.v0();
            i02.onInflate(this.f5466b.v0().f(), attributeSet, i02.mSavedFragmentState);
            w2 = this.f5466b.w(i02);
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + i02 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        FragmentStrictMode.g(i02, viewGroup);
        i02.mContainer = viewGroup;
        w2.m();
        w2.j();
        View view2 = i02.mView;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (i02.mView.getTag() == null) {
            i02.mView.setTag(string);
        }
        i02.mView.addOnAttachStateChangeListener(new a(w2));
        return i02.mView;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
