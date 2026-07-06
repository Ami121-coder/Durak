package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.j;

/* loaded from: classes.dex */
class f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, j.a {

    /* renamed from: b, reason: collision with root package name */
    private e f2431b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.appcompat.app.a f2432c;

    /* renamed from: d, reason: collision with root package name */
    c f2433d;

    /* renamed from: e, reason: collision with root package name */
    private j.a f2434e;

    public f(e eVar) {
        this.f2431b = eVar;
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void a(e eVar, boolean z4) {
        if (z4 || eVar == this.f2431b) {
            c();
        }
        j.a aVar = this.f2434e;
        if (aVar != null) {
            aVar.a(eVar, z4);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public boolean b(e eVar) {
        j.a aVar = this.f2434e;
        if (aVar != null) {
            return aVar.b(eVar);
        }
        return false;
    }

    public void c() {
        androidx.appcompat.app.a aVar = this.f2432c;
        if (aVar != null) {
            aVar.dismiss();
        }
    }

    public void d(IBinder iBinder) {
        e eVar = this.f2431b;
        a.C0004a c0004a = new a.C0004a(eVar.u());
        c cVar = new c(c0004a.b(), g.g.f9153l);
        this.f2433d = cVar;
        cVar.c(this);
        this.f2431b.b(this.f2433d);
        c0004a.c(this.f2433d.e(), this);
        View y4 = eVar.y();
        if (y4 != null) {
            c0004a.d(y4);
        } else {
            c0004a.e(eVar.w()).h(eVar.x());
        }
        c0004a.f(this);
        androidx.appcompat.app.a a = c0004a.a();
        this.f2432c = a;
        a.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f2432c.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f2432c.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i4) {
        this.f2431b.M((g) this.f2433d.e().getItem(i4), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f2433d.a(this.f2431b, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i4, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i4 == 82 || i4 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f2432c.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f2432c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f2431b.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f2431b.performShortcut(i4, keyEvent, 0);
    }
}
