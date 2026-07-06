package androidx.transition;

import android.view.View;
import android.view.WindowId;

/* loaded from: classes.dex */
class i0 implements j0 {
    private final WindowId a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(View view) {
        this.a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof i0) && ((i0) obj).a.equals(this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
