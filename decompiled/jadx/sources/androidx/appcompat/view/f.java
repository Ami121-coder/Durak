package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f extends ActionMode {
    final Context a;

    /* renamed from: b, reason: collision with root package name */
    final b f2270b;

    /* loaded from: classes.dex */
    public static class a implements b.a {
        final ActionMode.Callback a;

        /* renamed from: b, reason: collision with root package name */
        final Context f2271b;

        /* renamed from: c, reason: collision with root package name */
        final ArrayList f2272c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        final androidx.collection.h f2273d = new androidx.collection.h();

        public a(Context context, ActionMode.Callback callback) {
            this.f2271b = context;
            this.a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.f2273d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            l.d dVar = new l.d(this.f2271b, (z.a) menu);
            this.f2273d.put(menu, dVar);
            return dVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(b bVar) {
            this.a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, MenuItem menuItem) {
            return this.a.onActionItemClicked(e(bVar), new l.c(this.f2271b, (z.b) menuItem));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(b bVar, Menu menu) {
            return this.a.onPrepareActionMode(e(bVar), f(menu));
        }

        public ActionMode e(b bVar) {
            int size = this.f2272c.size();
            for (int i4 = 0; i4 < size; i4++) {
                f fVar = (f) this.f2272c.get(i4);
                if (fVar != null && fVar.f2270b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f2271b, bVar);
            this.f2272c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.a = context;
        this.f2270b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f2270b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f2270b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new l.d(this.a, (z.a) this.f2270b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f2270b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f2270b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f2270b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f2270b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f2270b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f2270b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f2270b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f2270b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i4) {
        this.f2270b.n(i4);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f2270b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f2270b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i4) {
        this.f2270b.q(i4);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f2270b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z4) {
        this.f2270b.s(z4);
    }
}
