package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.k;
import androidx.core.view.b;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;

/* loaded from: classes.dex */
public final class g implements z.b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final int f2435b;

    /* renamed from: c, reason: collision with root package name */
    private final int f2436c;

    /* renamed from: d, reason: collision with root package name */
    private final int f2437d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f2438e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f2439f;

    /* renamed from: g, reason: collision with root package name */
    private Intent f2440g;

    /* renamed from: h, reason: collision with root package name */
    private char f2441h;

    /* renamed from: j, reason: collision with root package name */
    private char f2443j;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f2445l;

    /* renamed from: n, reason: collision with root package name */
    e f2447n;

    /* renamed from: o, reason: collision with root package name */
    private m f2448o;

    /* renamed from: p, reason: collision with root package name */
    private Runnable f2449p;

    /* renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f2450q;

    /* renamed from: r, reason: collision with root package name */
    private CharSequence f2451r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f2452s;

    /* renamed from: z, reason: collision with root package name */
    private int f2459z;

    /* renamed from: i, reason: collision with root package name */
    private int f2442i = 4096;

    /* renamed from: k, reason: collision with root package name */
    private int f2444k = 4096;

    /* renamed from: m, reason: collision with root package name */
    private int f2446m = 0;

    /* renamed from: t, reason: collision with root package name */
    private ColorStateList f2453t = null;

    /* renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f2454u = null;

    /* renamed from: v, reason: collision with root package name */
    private boolean f2455v = false;

    /* renamed from: w, reason: collision with root package name */
    private boolean f2456w = false;

    /* renamed from: x, reason: collision with root package name */
    private boolean f2457x = false;

    /* renamed from: y, reason: collision with root package name */
    private int f2458y = 16;
    private boolean D = false;

    /* loaded from: classes.dex */
    class a implements b.InterfaceC0027b {
        a() {
        }

        @Override // androidx.core.view.b.InterfaceC0027b
        public void onActionProviderVisibilityChanged(boolean z4) {
            g gVar = g.this;
            gVar.f2447n.K(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(e eVar, int i4, int i5, int i6, int i7, CharSequence charSequence, int i8) {
        this.f2447n = eVar;
        this.a = i5;
        this.f2435b = i4;
        this.f2436c = i6;
        this.f2437d = i7;
        this.f2438e = charSequence;
        this.f2459z = i8;
    }

    private static void d(StringBuilder sb, int i4, int i5, String str) {
        if ((i4 & i5) == i5) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f2457x && (this.f2455v || this.f2456w)) {
            drawable = androidx.core.graphics.drawable.a.q(drawable).mutate();
            if (this.f2455v) {
                androidx.core.graphics.drawable.a.n(drawable, this.f2453t);
            }
            if (this.f2456w) {
                androidx.core.graphics.drawable.a.o(drawable, this.f2454u);
            }
            this.f2457x = false;
        }
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f2447n.I() && g() != 0;
    }

    public boolean B() {
        return (this.f2459z & 4) == 4;
    }

    @Override // z.b
    public androidx.core.view.b a() {
        return this.B;
    }

    @Override // z.b
    public z.b b(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.g();
        }
        this.A = null;
        this.B = bVar;
        this.f2447n.L(true);
        androidx.core.view.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.i(new a());
        }
        return this;
    }

    public void c() {
        this.f2447n.J(this);
    }

    @Override // z.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f2459z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f2447n.f(this);
        }
        return false;
    }

    @Override // z.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f2447n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f2437d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public char g() {
        return this.f2447n.H() ? this.f2443j : this.f2441h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // z.b, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.B;
        if (bVar == null) {
            return null;
        }
        View c2 = bVar.c(this);
        this.A = c2;
        return c2;
    }

    @Override // z.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f2444k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f2443j;
    }

    @Override // z.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f2451r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f2435b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f2445l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f2446m == 0) {
            return null;
        }
        Drawable b2 = h.a.b(this.f2447n.u(), this.f2446m);
        this.f2446m = 0;
        this.f2445l = b2;
        return e(b2);
    }

    @Override // z.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f2453t;
    }

    @Override // z.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f2454u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f2440g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // z.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f2442i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f2441h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f2436c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f2448o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f2438e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2439f;
        return charSequence != null ? charSequence : this.f2438e;
    }

    @Override // z.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f2452s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String h() {
        char g4 = g();
        if (g4 == 0) {
            return "";
        }
        Resources resources = this.f2447n.u().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f2447n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(g.h.f9176n));
        }
        int i4 = this.f2447n.H() ? this.f2444k : this.f2442i;
        d(sb, i4, MeshBuilder.MAX_VERTICES, resources.getString(g.h.f9172j));
        d(sb, i4, 4096, resources.getString(g.h.f9168f));
        d(sb, i4, 2, resources.getString(g.h.f9167e));
        d(sb, i4, 1, resources.getString(g.h.f9173k));
        d(sb, i4, 4, resources.getString(g.h.f9175m));
        d(sb, i4, 8, resources.getString(g.h.f9171i));
        if (g4 == '\b') {
            sb.append(resources.getString(g.h.f9169g));
        } else if (g4 == '\n') {
            sb.append(resources.getString(g.h.f9170h));
        } else if (g4 != ' ') {
            sb.append(g4);
        } else {
            sb.append(resources.getString(g.h.f9174l));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f2448o != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence i(k.a aVar) {
        return (aVar == null || !aVar.d()) ? getTitle() : getTitleCondensed();
    }

    @Override // z.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f2458y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f2458y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f2458y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.B;
        return (bVar == null || !bVar.f()) ? (this.f2458y & 8) == 0 : (this.f2458y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        androidx.core.view.b bVar;
        if ((this.f2459z & 8) == 0) {
            return false;
        }
        if (this.A == null && (bVar = this.B) != null) {
            this.A = bVar.c(this);
        }
        return this.A != null;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f2450q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.f2447n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.f2449p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f2440g != null) {
            try {
                this.f2447n.u().startActivity(this.f2440g);
                return true;
            } catch (ActivityNotFoundException e4) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e4);
            }
        }
        androidx.core.view.b bVar = this.B;
        return bVar != null && bVar.d();
    }

    public boolean l() {
        return (this.f2458y & 32) == 32;
    }

    public boolean m() {
        return (this.f2458y & 4) != 0;
    }

    public boolean n() {
        return (this.f2459z & 1) == 1;
    }

    public boolean o() {
        return (this.f2459z & 2) == 2;
    }

    @Override // z.b, android.view.MenuItem
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public z.b setActionView(int i4) {
        Context u2 = this.f2447n.u();
        setActionView(LayoutInflater.from(u2).inflate(i4, (ViewGroup) new LinearLayout(u2), false));
        return this;
    }

    @Override // z.b, android.view.MenuItem
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public z.b setActionView(View view) {
        int i4;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i4 = this.a) > 0) {
            view.setId(i4);
        }
        this.f2447n.J(this);
        return this;
    }

    public void r(boolean z4) {
        this.D = z4;
        this.f2447n.L(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(boolean z4) {
        int i4 = this.f2458y;
        int i5 = (z4 ? 2 : 0) | (i4 & (-3));
        this.f2458y = i5;
        if (i4 != i5) {
            this.f2447n.L(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2) {
        if (this.f2443j == c2) {
            return this;
        }
        this.f2443j = Character.toLowerCase(c2);
        this.f2447n.L(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2, int i4) {
        if (this.f2443j == c2 && this.f2444k == i4) {
            return this;
        }
        this.f2443j = Character.toLowerCase(c2);
        this.f2444k = KeyEvent.normalizeMetaState(i4);
        this.f2447n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z4) {
        int i4 = this.f2458y;
        int i5 = (z4 ? 1 : 0) | (i4 & (-2));
        this.f2458y = i5;
        if (i4 != i5) {
            this.f2447n.L(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z4) {
        if ((this.f2458y & 4) != 0) {
            this.f2447n.U(this);
        } else {
            s(z4);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public z.b setContentDescription(CharSequence charSequence) {
        this.f2451r = charSequence;
        this.f2447n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z4) {
        if (z4) {
            this.f2458y |= 16;
        } else {
            this.f2458y &= -17;
        }
        this.f2447n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i4) {
        this.f2445l = null;
        this.f2446m = i4;
        this.f2457x = true;
        this.f2447n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f2446m = 0;
        this.f2445l = drawable;
        this.f2457x = true;
        this.f2447n.L(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2453t = colorStateList;
        this.f2455v = true;
        this.f2457x = true;
        this.f2447n.L(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2454u = mode;
        this.f2456w = true;
        this.f2457x = true;
        this.f2447n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f2440g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c2) {
        if (this.f2441h == c2) {
            return this;
        }
        this.f2441h = c2;
        this.f2447n.L(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c2, int i4) {
        if (this.f2441h == c2 && this.f2442i == i4) {
            return this;
        }
        this.f2441h = c2;
        this.f2442i = KeyEvent.normalizeMetaState(i4);
        this.f2447n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2450q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c2, char c4) {
        this.f2441h = c2;
        this.f2443j = Character.toLowerCase(c4);
        this.f2447n.L(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setShortcut(char c2, char c4, int i4, int i5) {
        this.f2441h = c2;
        this.f2442i = KeyEvent.normalizeMetaState(i4);
        this.f2443j = Character.toLowerCase(c4);
        this.f2444k = KeyEvent.normalizeMetaState(i5);
        this.f2447n.L(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public void setShowAsAction(int i4) {
        int i5 = i4 & 3;
        if (i5 != 0 && i5 != 1 && i5 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f2459z = i4;
        this.f2447n.J(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i4) {
        return setTitle(this.f2447n.u().getString(i4));
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f2438e = charSequence;
        this.f2447n.L(false);
        m mVar = this.f2448o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2439f = charSequence;
        this.f2447n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public z.b setTooltipText(CharSequence charSequence) {
        this.f2452s = charSequence;
        this.f2447n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z4) {
        if (y(z4)) {
            this.f2447n.K(this);
        }
        return this;
    }

    public void t(boolean z4) {
        this.f2458y = (z4 ? 4 : 0) | (this.f2458y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f2438e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z4) {
        if (z4) {
            this.f2458y |= 32;
        } else {
            this.f2458y &= -33;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @Override // z.b, android.view.MenuItem
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public z.b setShowAsActionFlags(int i4) {
        setShowAsAction(i4);
        return this;
    }

    public void x(m mVar) {
        this.f2448o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean y(boolean z4) {
        int i4 = this.f2458y;
        int i5 = (z4 ? 0 : 8) | (i4 & (-9));
        this.f2458y = i5;
        return i4 != i5;
    }

    public boolean z() {
        return this.f2447n.A();
    }
}
