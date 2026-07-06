package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* loaded from: classes.dex */
class w implements x {
    private final ViewGroupOverlay a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(ViewGroup viewGroup) {
        this.a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.a0
    public void a(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // androidx.transition.a0
    public void b(Drawable drawable) {
        this.a.remove(drawable);
    }

    @Override // androidx.transition.x
    public void c(View view) {
        this.a.add(view);
    }

    @Override // androidx.transition.x
    public void d(View view) {
        this.a.remove(view);
    }
}
