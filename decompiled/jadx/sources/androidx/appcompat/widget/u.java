package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.view.menu.j;
import androidx.core.view.f1;

/* loaded from: classes.dex */
public interface u {
    boolean a();

    boolean b();

    boolean c();

    void collapseActionView();

    void d(Menu menu, j.a aVar);

    boolean e();

    void f();

    boolean g();

    Context getContext();

    CharSequence getTitle();

    boolean h();

    void i(int i4);

    int j();

    f1 k(int i4, long j2);

    void l(boolean z4);

    void m();

    void n(boolean z4);

    void o();

    void p(j0 j0Var);

    void q(int i4);

    int r();

    void s();

    void setIcon(int i4);

    void setIcon(Drawable drawable);

    void setVisibility(int i4);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
