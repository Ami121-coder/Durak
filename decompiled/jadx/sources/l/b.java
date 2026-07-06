package l;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class b {
    final Context a;

    /* renamed from: b, reason: collision with root package name */
    private h f12644b;

    /* renamed from: c, reason: collision with root package name */
    private h f12645c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context) {
        this.a = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof z.b)) {
            return menuItem;
        }
        z.b bVar = (z.b) menuItem;
        if (this.f12644b == null) {
            this.f12644b = new h();
        }
        MenuItem menuItem2 = (MenuItem) this.f12644b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c(this.a, bVar);
        this.f12644b.put(bVar, cVar);
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e() {
        h hVar = this.f12644b;
        if (hVar != null) {
            hVar.clear();
        }
        h hVar2 = this.f12645c;
        if (hVar2 != null) {
            hVar2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(int i4) {
        if (this.f12644b == null) {
            return;
        }
        int i5 = 0;
        while (i5 < this.f12644b.size()) {
            if (((z.b) this.f12644b.i(i5)).getGroupId() == i4) {
                this.f12644b.l(i5);
                i5--;
            }
            i5++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(int i4) {
        if (this.f12644b == null) {
            return;
        }
        for (int i5 = 0; i5 < this.f12644b.size(); i5++) {
            if (((z.b) this.f12644b.i(i5)).getItemId() == i4) {
                this.f12644b.l(i5);
                return;
            }
        }
    }
}
