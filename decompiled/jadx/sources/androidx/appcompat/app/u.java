package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.b;
import androidx.core.view.u;

/* loaded from: classes.dex */
public abstract class u extends androidx.activity.q implements b {

    /* renamed from: e, reason: collision with root package name */
    private d f2238e;

    /* renamed from: f, reason: collision with root package name */
    private final u.a f2239f;

    public u(Context context, int i4) {
        super(context, i(context, i4));
        this.f2239f = new u.a() { // from class: androidx.appcompat.app.t
            @Override // androidx.core.view.u.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return u.this.j(keyEvent);
            }
        };
        d h4 = h();
        h4.L(i(context, i4));
        h4.x(null);
    }

    private static int i(Context context, int i4) {
        if (i4 != 0) {
            return i4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(g.a.f9071x, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.activity.q, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        h().e(view, layoutParams);
    }

    @Override // androidx.appcompat.app.b
    public void b(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.b
    public void c(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.b
    public androidx.appcompat.view.b d(b.a aVar) {
        return null;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        h().y();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return androidx.core.view.u.e(this.f2239f, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public View findViewById(int i4) {
        return h().j(i4);
    }

    public d h() {
        if (this.f2238e == null) {
            this.f2238e = d.i(this, this);
        }
        return this.f2238e;
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        h().t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean k(int i4) {
        return h().G(i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.q, android.app.Dialog
    public void onCreate(Bundle bundle) {
        h().s();
        super.onCreate(bundle);
        h().x(bundle);
    }

    @Override // androidx.activity.q, android.app.Dialog
    protected void onStop() {
        super.onStop();
        h().D();
    }

    @Override // androidx.activity.q, android.app.Dialog
    public void setContentView(int i4) {
        f();
        h().H(i4);
    }

    @Override // androidx.activity.q, android.app.Dialog
    public void setContentView(View view) {
        f();
        h().I(view);
    }

    @Override // androidx.activity.q, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        h().J(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i4) {
        super.setTitle(i4);
        h().M(getContext().getString(i4));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        h().M(charSequence);
    }
}
