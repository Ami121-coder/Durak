package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public final class CompositeGeneratedAdaptersObserver implements j {

    /* renamed from: b, reason: collision with root package name */
    private final f[] f5527b;

    public CompositeGeneratedAdaptersObserver(f[] fVarArr) {
        kotlin.jvm.internal.p.i(fVarArr, "generatedAdapters");
        this.f5527b = fVarArr;
    }

    @Override // androidx.lifecycle.j
    public void onStateChanged(n nVar, Lifecycle.Event event) {
        kotlin.jvm.internal.p.i(nVar, "source");
        kotlin.jvm.internal.p.i(event, "event");
        new r();
        f[] fVarArr = this.f5527b;
        if (fVarArr.length > 0) {
            f fVar = fVarArr[0];
            throw null;
        }
        if (fVarArr.length <= 0) {
            return;
        }
        f fVar2 = fVarArr[0];
        throw null;
    }
}
