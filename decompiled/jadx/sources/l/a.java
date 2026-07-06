package l;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public class a implements z.b {
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12625b;

    /* renamed from: c, reason: collision with root package name */
    private final int f12626c;

    /* renamed from: d, reason: collision with root package name */
    private CharSequence f12627d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f12628e;

    /* renamed from: f, reason: collision with root package name */
    private Intent f12629f;

    /* renamed from: g, reason: collision with root package name */
    private char f12630g;

    /* renamed from: i, reason: collision with root package name */
    private char f12632i;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f12634k;

    /* renamed from: l, reason: collision with root package name */
    private Context f12635l;

    /* renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f12636m;

    /* renamed from: n, reason: collision with root package name */
    private CharSequence f12637n;

    /* renamed from: o, reason: collision with root package name */
    private CharSequence f12638o;

    /* renamed from: h, reason: collision with root package name */
    private int f12631h = 4096;

    /* renamed from: j, reason: collision with root package name */
    private int f12633j = 4096;

    /* renamed from: p, reason: collision with root package name */
    private ColorStateList f12639p = null;

    /* renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f12640q = null;

    /* renamed from: r, reason: collision with root package name */
    private boolean f12641r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f12642s = false;

    /* renamed from: t, reason: collision with root package name */
    private int f12643t = 16;

    public a(Context context, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        this.f12635l = context;
        this.a = i5;
        this.f12625b = i4;
        this.f12626c = i7;
        this.f12627d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f12634k;
        if (drawable != null) {
            if (this.f12641r || this.f12642s) {
                Drawable q4 = androidx.core.graphics.drawable.a.q(drawable);
                this.f12634k = q4;
                Drawable mutate = q4.mutate();
                this.f12634k = mutate;
                if (this.f12641r) {
                    androidx.core.graphics.drawable.a.n(mutate, this.f12639p);
                }
                if (this.f12642s) {
                    androidx.core.graphics.drawable.a.o(this.f12634k, this.f12640q);
                }
            }
        }
    }

    @Override // z.b
    public androidx.core.view.b a() {
        return null;
    }

    @Override // z.b
    public z.b b(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // z.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // z.b, android.view.MenuItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public z.b setActionView(int i4) {
        throw new UnsupportedOperationException();
    }

    @Override // z.b, android.view.MenuItem
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public z.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // z.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // z.b, android.view.MenuItem
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public z.b setShowAsActionFlags(int i4) {
        setShowAsAction(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // z.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // z.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f12633j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f12632i;
    }

    @Override // z.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f12637n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f12625b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f12634k;
    }

    @Override // z.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f12639p;
    }

    @Override // z.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f12640q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f12629f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // z.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f12631h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f12630g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f12626c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f12627d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f12628e;
        return charSequence != null ? charSequence : this.f12627d;
    }

    @Override // z.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f12638o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // z.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f12643t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f12643t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f12643t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f12643t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2) {
        this.f12632i = Character.toLowerCase(c2);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2, int i4) {
        this.f12632i = Character.toLowerCase(c2);
        this.f12633j = KeyEvent.normalizeMetaState(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z4) {
        this.f12643t = (z4 ? 1 : 0) | (this.f12643t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z4) {
        this.f12643t = (z4 ? 2 : 0) | (this.f12643t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public z.b setContentDescription(CharSequence charSequence) {
        this.f12637n = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z4) {
        this.f12643t = (z4 ? 16 : 0) | (this.f12643t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i4) {
        this.f12634k = androidx.core.content.a.getDrawable(this.f12635l, i4);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f12634k = drawable;
        c();
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f12639p = colorStateList;
        this.f12641r = true;
        c();
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f12640q = mode;
        this.f12642s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f12629f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c2) {
        this.f12630g = c2;
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c2, int i4) {
        this.f12630g = c2;
        this.f12631h = KeyEvent.normalizeMetaState(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f12636m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c2, char c4) {
        this.f12630g = c2;
        this.f12632i = Character.toLowerCase(c4);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setShortcut(char c2, char c4, int i4, int i5) {
        this.f12630g = c2;
        this.f12631h = KeyEvent.normalizeMetaState(i4);
        this.f12632i = Character.toLowerCase(c4);
        this.f12633j = KeyEvent.normalizeMetaState(i5);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public void setShowAsAction(int i4) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i4) {
        this.f12627d = this.f12635l.getResources().getString(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f12627d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f12628e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public z.b setTooltipText(CharSequence charSequence) {
        this.f12638o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z4) {
        this.f12643t = (this.f12643t & 8) | (z4 ? 0 : 8);
        return this;
    }
}
