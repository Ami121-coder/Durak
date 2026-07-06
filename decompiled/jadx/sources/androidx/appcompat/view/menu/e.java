package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class e implements z.a {
    private static final int[] A = {1, 4, 5, 3, 2, 0};
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources f2406b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2407c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2408d;

    /* renamed from: e, reason: collision with root package name */
    private a f2409e;

    /* renamed from: m, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f2417m;

    /* renamed from: n, reason: collision with root package name */
    CharSequence f2418n;

    /* renamed from: o, reason: collision with root package name */
    Drawable f2419o;

    /* renamed from: p, reason: collision with root package name */
    View f2420p;

    /* renamed from: x, reason: collision with root package name */
    private g f2428x;

    /* renamed from: z, reason: collision with root package name */
    private boolean f2430z;

    /* renamed from: l, reason: collision with root package name */
    private int f2416l = 0;

    /* renamed from: q, reason: collision with root package name */
    private boolean f2421q = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f2422r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f2423s = false;

    /* renamed from: t, reason: collision with root package name */
    private boolean f2424t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f2425u = false;

    /* renamed from: v, reason: collision with root package name */
    private ArrayList f2426v = new ArrayList();

    /* renamed from: w, reason: collision with root package name */
    private CopyOnWriteArrayList f2427w = new CopyOnWriteArrayList();

    /* renamed from: y, reason: collision with root package name */
    private boolean f2429y = false;

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f2410f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f2411g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private boolean f2412h = true;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f2413i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f2414j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private boolean f2415k = true;

    /* loaded from: classes.dex */
    public interface a {
        boolean a(e eVar, MenuItem menuItem);

        void b(e eVar);
    }

    /* loaded from: classes.dex */
    public interface b {
        boolean c(g gVar);
    }

    public e(Context context) {
        this.a = context;
        this.f2406b = context.getResources();
        c0(true);
    }

    private static int B(int i4) {
        int i5 = ((-65536) & i4) >> 16;
        if (i5 >= 0) {
            int[] iArr = A;
            if (i5 < iArr.length) {
                return (i4 & MeshBuilder.MAX_INDEX) | (iArr[i5] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void O(int i4, boolean z4) {
        if (i4 < 0 || i4 >= this.f2410f.size()) {
            return;
        }
        this.f2410f.remove(i4);
        if (z4) {
            L(true);
        }
    }

    private void X(int i4, CharSequence charSequence, int i5, Drawable drawable, View view) {
        Resources C = C();
        if (view != null) {
            this.f2420p = view;
            this.f2418n = null;
            this.f2419o = null;
        } else {
            if (i4 > 0) {
                this.f2418n = C.getText(i4);
            } else if (charSequence != null) {
                this.f2418n = charSequence;
            }
            if (i5 > 0) {
                this.f2419o = androidx.core.content.a.getDrawable(u(), i5);
            } else if (drawable != null) {
                this.f2419o = drawable;
            }
            this.f2420p = null;
        }
        L(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (androidx.core.view.b1.l(android.view.ViewConfiguration.get(r2.a), r2.a) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c0(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1c
            android.content.res.Resources r3 = r2.f2406b
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L1c
            android.content.Context r3 = r2.a
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.a
            boolean r3 = androidx.core.view.b1.l(r3, r1)
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r2.f2408d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.e.c0(boolean):void");
    }

    private g g(int i4, int i5, int i6, int i7, CharSequence charSequence, int i8) {
        return new g(this, i4, i5, i6, i7, charSequence, i8);
    }

    private void i(boolean z4) {
        if (this.f2427w.isEmpty()) {
            return;
        }
        e0();
        Iterator it = this.f2427w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.f2427w.remove(weakReference);
            } else {
                jVar.f(z4);
            }
        }
        d0();
    }

    private boolean j(m mVar, j jVar) {
        if (this.f2427w.isEmpty()) {
            return false;
        }
        boolean d3 = jVar != null ? jVar.d(mVar) : false;
        Iterator it = this.f2427w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar2 = (j) weakReference.get();
            if (jVar2 == null) {
                this.f2427w.remove(weakReference);
            } else if (!d3) {
                d3 = jVar2.d(mVar);
            }
        }
        return d3;
    }

    private static int n(ArrayList arrayList, int i4) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((g) arrayList.get(size)).f() <= i4) {
                return size + 1;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f2424t;
    }

    Resources C() {
        return this.f2406b;
    }

    public e D() {
        return this;
    }

    public ArrayList E() {
        if (!this.f2412h) {
            return this.f2411g;
        }
        this.f2411g.clear();
        int size = this.f2410f.size();
        for (int i4 = 0; i4 < size; i4++) {
            g gVar = (g) this.f2410f.get(i4);
            if (gVar.isVisible()) {
                this.f2411g.add(gVar);
            }
        }
        this.f2412h = false;
        this.f2415k = true;
        return this.f2411g;
    }

    public boolean F() {
        return !this.f2421q;
    }

    public boolean G() {
        return this.f2429y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean H() {
        return this.f2407c;
    }

    public boolean I() {
        return this.f2408d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(g gVar) {
        this.f2415k = true;
        L(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(g gVar) {
        this.f2412h = true;
        L(true);
    }

    public void L(boolean z4) {
        if (this.f2421q) {
            this.f2422r = true;
            if (z4) {
                this.f2423s = true;
                return;
            }
            return;
        }
        if (z4) {
            this.f2412h = true;
            this.f2415k = true;
        }
        i(z4);
    }

    public boolean M(MenuItem menuItem, int i4) {
        return N(menuItem, null, i4);
    }

    public boolean N(MenuItem menuItem, j jVar, int i4) {
        g gVar = (g) menuItem;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        boolean k4 = gVar.k();
        androidx.core.view.b a3 = gVar.a();
        boolean z4 = a3 != null && a3.a();
        if (gVar.j()) {
            k4 |= gVar.expandActionView();
            if (k4) {
                e(true);
            }
        } else if (gVar.hasSubMenu() || z4) {
            if ((i4 & 4) == 0) {
                e(false);
            }
            if (!gVar.hasSubMenu()) {
                gVar.x(new m(u(), this, gVar));
            }
            m mVar = (m) gVar.getSubMenu();
            if (z4) {
                a3.e(mVar);
            }
            k4 |= j(mVar, jVar);
            if (!k4) {
                e(true);
            }
        } else if ((i4 & 1) == 0) {
            e(true);
        }
        return k4;
    }

    public void P(j jVar) {
        Iterator it = this.f2427w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar2 = (j) weakReference.get();
            if (jVar2 == null || jVar2 == jVar) {
                this.f2427w.remove(weakReference);
            }
        }
    }

    public void Q(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(t());
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItem item = getItem(i4);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).Q(bundle);
            }
        }
        int i5 = bundle.getInt("android:menu:expandedactionview");
        if (i5 <= 0 || (findItem = findItem(i5)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    public void R(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i4 = 0; i4 < size; i4++) {
            MenuItem item = getItem(i4);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).R(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(t(), sparseArray);
        }
    }

    public void S(a aVar) {
        this.f2409e = aVar;
    }

    public e T(int i4) {
        this.f2416l = i4;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f2410f.size();
        e0();
        for (int i4 = 0; i4 < size; i4++) {
            g gVar = (g) this.f2410f.get(i4);
            if (gVar.getGroupId() == groupId && gVar.m() && gVar.isCheckable()) {
                gVar.s(gVar == menuItem);
            }
        }
        d0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public e V(int i4) {
        X(0, null, i4, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public e W(Drawable drawable) {
        X(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public e Y(int i4) {
        X(i4, null, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public e Z(CharSequence charSequence) {
        X(0, charSequence, 0, null, null);
        return this;
    }

    protected MenuItem a(int i4, int i5, int i6, CharSequence charSequence) {
        int B = B(i6);
        g g4 = g(i4, i5, i6, B, charSequence, this.f2416l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f2417m;
        if (contextMenuInfo != null) {
            g4.v(contextMenuInfo);
        }
        ArrayList arrayList = this.f2410f;
        arrayList.add(n(arrayList, B), g4);
        L(true);
        return g4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public e a0(View view) {
        X(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(int i4) {
        return a(0, 0, 0, this.f2406b.getString(i4));
    }

    @Override // android.view.Menu
    public MenuItem add(int i4, int i5, int i6, int i7) {
        return a(i4, i5, i6, this.f2406b.getString(i7));
    }

    @Override // android.view.Menu
    public MenuItem add(int i4, int i5, int i6, CharSequence charSequence) {
        return a(i4, i5, i6, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i4, int i5, int i6, ComponentName componentName, Intent[] intentArr, Intent intent, int i7, MenuItem[] menuItemArr) {
        int i8;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i7 & 1) == 0) {
            removeGroup(i4);
        }
        for (int i9 = 0; i9 < size; i9++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i9);
            int i10 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i10 < 0 ? intent : intentArr[i10]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i4, i5, i6, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i8 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i8] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i4) {
        return addSubMenu(0, 0, 0, this.f2406b.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i4, int i5, int i6, int i7) {
        return addSubMenu(i4, i5, i6, this.f2406b.getString(i7));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i4, int i5, int i6, CharSequence charSequence) {
        g gVar = (g) a(i4, i5, i6, charSequence);
        m mVar = new m(this.a, this, gVar);
        gVar.x(mVar);
        return mVar;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(j jVar) {
        c(jVar, this.a);
    }

    public void b0(boolean z4) {
        this.f2430z = z4;
    }

    public void c(j jVar, Context context) {
        this.f2427w.add(new WeakReference(jVar));
        jVar.i(context, this);
        this.f2415k = true;
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.f2428x;
        if (gVar != null) {
            f(gVar);
        }
        this.f2410f.clear();
        L(true);
    }

    public void clearHeader() {
        this.f2419o = null;
        this.f2418n = null;
        this.f2420p = null;
        L(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f2409e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void d0() {
        this.f2421q = false;
        if (this.f2422r) {
            this.f2422r = false;
            L(this.f2423s);
        }
    }

    public final void e(boolean z4) {
        if (this.f2425u) {
            return;
        }
        this.f2425u = true;
        Iterator it = this.f2427w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.f2427w.remove(weakReference);
            } else {
                jVar.a(this, z4);
            }
        }
        this.f2425u = false;
    }

    public void e0() {
        if (this.f2421q) {
            return;
        }
        this.f2421q = true;
        this.f2422r = false;
        this.f2423s = false;
    }

    public boolean f(g gVar) {
        boolean z4 = false;
        if (!this.f2427w.isEmpty() && this.f2428x == gVar) {
            e0();
            Iterator it = this.f2427w.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                j jVar = (j) weakReference.get();
                if (jVar == null) {
                    this.f2427w.remove(weakReference);
                } else {
                    z4 = jVar.h(this, gVar);
                    if (z4) {
                        break;
                    }
                }
            }
            d0();
            if (z4) {
                this.f2428x = null;
            }
        }
        return z4;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i4) {
        MenuItem findItem;
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = (g) this.f2410f.get(i5);
            if (gVar.getItemId() == i4) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (findItem = gVar.getSubMenu().findItem(i4)) != null) {
                return findItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i4) {
        return (MenuItem) this.f2410f.get(i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(e eVar, MenuItem menuItem) {
        a aVar = this.f2409e;
        return aVar != null && aVar.a(eVar, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f2430z) {
            return true;
        }
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((g) this.f2410f.get(i4)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i4, KeyEvent keyEvent) {
        return p(i4, keyEvent) != null;
    }

    public boolean k(g gVar) {
        boolean z4 = false;
        if (this.f2427w.isEmpty()) {
            return false;
        }
        e0();
        Iterator it = this.f2427w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.f2427w.remove(weakReference);
            } else {
                z4 = jVar.b(this, gVar);
                if (z4) {
                    break;
                }
            }
        }
        d0();
        if (z4) {
            this.f2428x = gVar;
        }
        return z4;
    }

    public int l(int i4) {
        return m(i4, 0);
    }

    public int m(int i4, int i5) {
        int size = size();
        if (i5 < 0) {
            i5 = 0;
        }
        while (i5 < size) {
            if (((g) this.f2410f.get(i5)).getGroupId() == i4) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    public int o(int i4) {
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            if (((g) this.f2410f.get(i5)).getItemId() == i4) {
                return i5;
            }
        }
        return -1;
    }

    g p(int i4, KeyEvent keyEvent) {
        ArrayList arrayList = this.f2426v;
        arrayList.clear();
        q(arrayList, i4, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (g) arrayList.get(0);
        }
        boolean H = H();
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = (g) arrayList.get(i5);
            char alphabeticShortcut = H ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (H && alphabeticShortcut == '\b' && i4 == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i4, int i5) {
        return M(findItem(i4), i5);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i4, KeyEvent keyEvent, int i5) {
        g p4 = p(i4, keyEvent);
        boolean M = p4 != null ? M(p4, i5) : false;
        if ((i5 & 2) != 0) {
            e(true);
        }
        return M;
    }

    void q(List list, int i4, KeyEvent keyEvent) {
        boolean H = H();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i4 == 67) {
            int size = this.f2410f.size();
            for (int i5 = 0; i5 < size; i5++) {
                g gVar = (g) this.f2410f.get(i5);
                if (gVar.hasSubMenu()) {
                    ((e) gVar.getSubMenu()).q(list, i4, keyEvent);
                }
                char alphabeticShortcut = H ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
                if ((modifiers & 69647) == ((H ? gVar.getAlphabeticModifiers() : gVar.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (H && alphabeticShortcut == '\b' && i4 == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    public void r() {
        ArrayList E = E();
        if (this.f2415k) {
            Iterator it = this.f2427w.iterator();
            boolean z4 = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                j jVar = (j) weakReference.get();
                if (jVar == null) {
                    this.f2427w.remove(weakReference);
                } else {
                    z4 |= jVar.g();
                }
            }
            if (z4) {
                this.f2413i.clear();
                this.f2414j.clear();
                int size = E.size();
                for (int i4 = 0; i4 < size; i4++) {
                    g gVar = (g) E.get(i4);
                    if (gVar.l()) {
                        this.f2413i.add(gVar);
                    } else {
                        this.f2414j.add(gVar);
                    }
                }
            } else {
                this.f2413i.clear();
                this.f2414j.clear();
                this.f2414j.addAll(E());
            }
            this.f2415k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i4) {
        int l4 = l(i4);
        if (l4 >= 0) {
            int size = this.f2410f.size() - l4;
            int i5 = 0;
            while (true) {
                int i6 = i5 + 1;
                if (i5 >= size || ((g) this.f2410f.get(l4)).getGroupId() != i4) {
                    break;
                }
                O(l4, false);
                i5 = i6;
            }
            L(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i4) {
        O(o(i4), true);
    }

    public ArrayList s() {
        r();
        return this.f2413i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i4, boolean z4, boolean z5) {
        int size = this.f2410f.size();
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = (g) this.f2410f.get(i5);
            if (gVar.getGroupId() == i4) {
                gVar.t(z5);
                gVar.setCheckable(z4);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z4) {
        this.f2429y = z4;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i4, boolean z4) {
        int size = this.f2410f.size();
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = (g) this.f2410f.get(i5);
            if (gVar.getGroupId() == i4) {
                gVar.setEnabled(z4);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i4, boolean z4) {
        int size = this.f2410f.size();
        boolean z5 = false;
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = (g) this.f2410f.get(i5);
            if (gVar.getGroupId() == i4 && gVar.y(z4)) {
                z5 = true;
            }
        }
        if (z5) {
            L(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z4) {
        this.f2407c = z4;
        L(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f2410f.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String t() {
        return "android:menu:actionviewstates";
    }

    public Context u() {
        return this.a;
    }

    public g v() {
        return this.f2428x;
    }

    public Drawable w() {
        return this.f2419o;
    }

    public CharSequence x() {
        return this.f2418n;
    }

    public View y() {
        return this.f2420p;
    }

    public ArrayList z() {
        r();
        return this.f2414j;
    }
}
