package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.e;

/* loaded from: classes.dex */
public class f0 {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.view.menu.e f2881b;

    /* renamed from: c, reason: collision with root package name */
    private final View f2882c;

    /* renamed from: d, reason: collision with root package name */
    final androidx.appcompat.view.menu.i f2883d;

    /* loaded from: classes.dex */
    class a implements e.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            f0.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
        }
    }

    /* loaded from: classes.dex */
    class b implements PopupWindow.OnDismissListener {
        b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            f0.this.getClass();
        }
    }

    public f0(Context context, View view, int i4) {
        this(context, view, i4, g.a.E, 0);
    }

    public f0(Context context, View view, int i4, int i5, int i6) {
        this.a = context;
        this.f2882c = view;
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        this.f2881b = eVar;
        eVar.S(new a());
        androidx.appcompat.view.menu.i iVar = new androidx.appcompat.view.menu.i(context, eVar, view, false, i5, i6);
        this.f2883d = iVar;
        iVar.h(i4);
        iVar.i(new b());
    }

    public Menu a() {
        return this.f2881b;
    }

    public void b() {
        this.f2883d.k();
    }
}
