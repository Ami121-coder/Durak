package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* loaded from: classes.dex */
public class j {
    private final l a;

    private j(l lVar) {
        this.a = lVar;
    }

    public static j b(l lVar) {
        return new j((l) d0.g.g(lVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        l lVar = this.a;
        lVar.f5465f.n(lVar, lVar, fragment);
    }

    public void c() {
        this.a.f5465f.y();
    }

    public boolean d(MenuItem menuItem) {
        return this.a.f5465f.B(menuItem);
    }

    public void e() {
        this.a.f5465f.C();
    }

    public void f() {
        this.a.f5465f.E();
    }

    public void g() {
        this.a.f5465f.N();
    }

    public void h() {
        this.a.f5465f.R();
    }

    public void i() {
        this.a.f5465f.S();
    }

    public void j() {
        this.a.f5465f.U();
    }

    public boolean k() {
        return this.a.f5465f.b0(true);
    }

    public FragmentManager l() {
        return this.a.f5465f;
    }

    public void m() {
        this.a.f5465f.Z0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.a.f5465f.w0().onCreateView(view, str, context, attributeSet);
    }
}
