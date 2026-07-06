package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.j;
import androidx.lifecycle.n;

/* loaded from: classes.dex */
class FragmentStateAdapter$4 implements j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Handler f8402b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Runnable f8403c;

    @Override // androidx.lifecycle.j
    public void onStateChanged(n nVar, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f8402b.removeCallbacks(this.f8403c);
            nVar.getLifecycle().removeObserver(this);
        }
    }
}
