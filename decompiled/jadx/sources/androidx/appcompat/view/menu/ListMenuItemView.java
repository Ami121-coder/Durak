package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.p0;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: b, reason: collision with root package name */
    private g f2329b;

    /* renamed from: c, reason: collision with root package name */
    private ImageView f2330c;

    /* renamed from: d, reason: collision with root package name */
    private RadioButton f2331d;

    /* renamed from: e, reason: collision with root package name */
    private TextView f2332e;

    /* renamed from: f, reason: collision with root package name */
    private CheckBox f2333f;

    /* renamed from: g, reason: collision with root package name */
    private TextView f2334g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f2335h;

    /* renamed from: i, reason: collision with root package name */
    private ImageView f2336i;

    /* renamed from: j, reason: collision with root package name */
    private LinearLayout f2337j;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f2338k;

    /* renamed from: l, reason: collision with root package name */
    private int f2339l;

    /* renamed from: m, reason: collision with root package name */
    private Context f2340m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f2341n;

    /* renamed from: o, reason: collision with root package name */
    private Drawable f2342o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f2343p;

    /* renamed from: q, reason: collision with root package name */
    private LayoutInflater f2344q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f2345r;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a.B);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet);
        p0 u2 = p0.u(getContext(), attributeSet, g.j.V1, i4, 0);
        this.f2338k = u2.f(g.j.X1);
        this.f2339l = u2.m(g.j.W1, -1);
        this.f2341n = u2.a(g.j.Y1, false);
        this.f2340m = context;
        this.f2342o = u2.f(g.j.Z1);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, g.a.f9072y, 0);
        this.f2343p = obtainStyledAttributes.hasValue(0);
        u2.w();
        obtainStyledAttributes.recycle();
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i4) {
        LinearLayout linearLayout = this.f2337j;
        if (linearLayout != null) {
            linearLayout.addView(view, i4);
        } else {
            addView(view, i4);
        }
    }

    private void e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(g.g.f9151j, (ViewGroup) this, false);
        this.f2333f = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(g.g.f9152k, (ViewGroup) this, false);
        this.f2330c = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(g.g.f9154m, (ViewGroup) this, false);
        this.f2331d = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f2344q == null) {
            this.f2344q = LayoutInflater.from(getContext());
        }
        return this.f2344q;
    }

    private void setSubMenuArrowVisible(boolean z4) {
        ImageView imageView = this.f2335h;
        if (imageView != null) {
            imageView.setVisibility(z4 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f2336i;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2336i.getLayoutParams();
        rect.top += this.f2336i.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void c(g gVar, int i4) {
        this.f2329b = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.i(this));
        setCheckable(gVar.isCheckable());
        h(gVar.A(), gVar.g());
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f2329b;
    }

    public void h(boolean z4, char c2) {
        int i4 = (z4 && this.f2329b.A()) ? 0 : 8;
        if (i4 == 0) {
            this.f2334g.setText(this.f2329b.h());
        }
        if (this.f2334g.getVisibility() != i4) {
            this.f2334g.setVisibility(i4);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f2338k);
        TextView textView = (TextView) findViewById(g.f.S);
        this.f2332e = textView;
        int i4 = this.f2339l;
        if (i4 != -1) {
            textView.setTextAppearance(this.f2340m, i4);
        }
        this.f2334g = (TextView) findViewById(g.f.L);
        ImageView imageView = (ImageView) findViewById(g.f.O);
        this.f2335h = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f2342o);
        }
        this.f2336i = (ImageView) findViewById(g.f.f9137u);
        this.f2337j = (LinearLayout) findViewById(g.f.f9129m);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i4, int i5) {
        if (this.f2330c != null && this.f2341n) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2330c.getLayoutParams();
            int i6 = layoutParams.height;
            if (i6 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i6;
            }
        }
        super.onMeasure(i4, i5);
    }

    public void setCheckable(boolean z4) {
        CompoundButton compoundButton;
        View view;
        if (!z4 && this.f2331d == null && this.f2333f == null) {
            return;
        }
        if (this.f2329b.m()) {
            if (this.f2331d == null) {
                g();
            }
            compoundButton = this.f2331d;
            view = this.f2333f;
        } else {
            if (this.f2333f == null) {
                e();
            }
            compoundButton = this.f2333f;
            view = this.f2331d;
        }
        if (z4) {
            compoundButton.setChecked(this.f2329b.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f2333f;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f2331d;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z4) {
        CompoundButton compoundButton;
        if (this.f2329b.m()) {
            if (this.f2331d == null) {
                g();
            }
            compoundButton = this.f2331d;
        } else {
            if (this.f2333f == null) {
                e();
            }
            compoundButton = this.f2333f;
        }
        compoundButton.setChecked(z4);
    }

    public void setForceShowIcon(boolean z4) {
        this.f2345r = z4;
        this.f2341n = z4;
    }

    public void setGroupDividerEnabled(boolean z4) {
        ImageView imageView = this.f2336i;
        if (imageView != null) {
            imageView.setVisibility((this.f2343p || !z4) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z4 = this.f2329b.z() || this.f2345r;
        if (z4 || this.f2341n) {
            ImageView imageView = this.f2330c;
            if (imageView == null && drawable == null && !this.f2341n) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f2341n) {
                this.f2330c.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f2330c;
            if (!z4) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f2330c.getVisibility() != 0) {
                this.f2330c.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f2332e.getVisibility() != 8) {
                this.f2332e.setVisibility(8);
            }
        } else {
            this.f2332e.setText(charSequence);
            if (this.f2332e.getVisibility() != 0) {
                this.f2332e.setVisibility(0);
            }
        }
    }
}
