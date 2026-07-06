package androidx.core.view;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public abstract class b {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private a f4635b;

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC0027b f4636c;

    /* loaded from: classes.dex */
    public interface a {
        void e(boolean z4);
    }

    /* renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0027b {
        void onActionProviderVisibilityChanged(boolean z4);
    }

    public b(Context context) {
        this.a = context;
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract View c(MenuItem menuItem);

    public abstract boolean d();

    public abstract void e(SubMenu subMenu);

    public abstract boolean f();

    public void g() {
        this.f4636c = null;
        this.f4635b = null;
    }

    public void h(a aVar) {
        this.f4635b = aVar;
    }

    public abstract void i(InterfaceC0027b interfaceC0027b);

    public void j(boolean z4) {
        a aVar = this.f4635b;
        if (aVar != null) {
            aVar.e(z4);
        }
    }
}
