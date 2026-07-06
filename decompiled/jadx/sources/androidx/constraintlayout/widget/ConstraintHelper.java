package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: b, reason: collision with root package name */
    protected int[] f4046b;

    /* renamed from: c, reason: collision with root package name */
    protected int f4047c;

    /* renamed from: d, reason: collision with root package name */
    protected Context f4048d;

    /* renamed from: e, reason: collision with root package name */
    protected u.a f4049e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f4050f;

    /* renamed from: g, reason: collision with root package name */
    protected String f4051g;

    /* renamed from: h, reason: collision with root package name */
    protected String f4052h;

    /* renamed from: i, reason: collision with root package name */
    private View[] f4053i;

    /* renamed from: j, reason: collision with root package name */
    protected HashMap f4054j;

    public ConstraintHelper(Context context) {
        super(context);
        this.f4046b = new int[32];
        this.f4050f = false;
        this.f4053i = null;
        this.f4054j = new HashMap();
        this.f4048d = context;
        o(null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4046b = new int[32];
        this.f4050f = false;
        this.f4053i = null;
        this.f4054j = new HashMap();
        this.f4048d = context;
        o(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f4046b = new int[32];
        this.f4050f = false;
        this.f4053i = null;
        this.f4054j = new HashMap();
        this.f4048d = context;
        o(attributeSet);
    }

    private void e(String str) {
        if (str == null || str.length() == 0 || this.f4048d == null) {
            return;
        }
        String trim = str.trim();
        int m4 = m(trim);
        if (m4 != 0) {
            this.f4054j.put(Integer.valueOf(m4), trim);
            f(m4);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
    }

    private void f(int i4) {
        if (i4 == getId()) {
            return;
        }
        int i5 = this.f4047c + 1;
        int[] iArr = this.f4046b;
        if (i5 > iArr.length) {
            this.f4046b = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f4046b;
        int i6 = this.f4047c;
        iArr2[i6] = i4;
        this.f4047c = i6 + 1;
    }

    private void g(String str) {
        if (str == null || str.length() == 0 || this.f4048d == null) {
            return;
        }
        String trim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = constraintLayout.getChildAt(i4);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && trim.equals(((ConstraintLayout.LayoutParams) layoutParams).f4084c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    f(childAt.getId());
                }
            }
        }
    }

    private int[] k(String str) {
        String[] split = str.split(",");
        int[] iArr = new int[split.length];
        int i4 = 0;
        for (String str2 : split) {
            int m4 = m(str2.trim());
            if (m4 != 0) {
                iArr[i4] = m4;
                i4++;
            }
        }
        return i4 != split.length ? Arrays.copyOf(iArr, i4) : iArr;
    }

    private int l(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || constraintLayout == null || (resources = this.f4048d.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = constraintLayout.getChildAt(i4);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int m(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i4 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object h4 = constraintLayout.h(0, str);
            if (h4 instanceof Integer) {
                i4 = ((Integer) h4).intValue();
            }
        }
        if (i4 == 0 && constraintLayout != null) {
            i4 = l(constraintLayout, str);
        }
        if (i4 == 0) {
            try {
                i4 = d.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i4 == 0 ? this.f4048d.getResources().getIdentifier(str, "id", this.f4048d.getPackageName()) : i4;
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f4046b, this.f4047c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        i((ConstraintLayout) parent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i4 = 0; i4 < this.f4047c; i4++) {
            View p4 = constraintLayout.p(this.f4046b[i4]);
            if (p4 != null) {
                p4.setVisibility(visibility);
                if (elevation > 0.0f) {
                    p4.setTranslationZ(p4.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void j(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View[] n(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f4053i;
        if (viewArr == null || viewArr.length != this.f4047c) {
            this.f4053i = new View[this.f4047c];
        }
        for (int i4 = 0; i4 < this.f4047c; i4++) {
            this.f4053i[i4] = constraintLayout.p(this.f4046b[i4]);
        }
        return this.f4053i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f4288f1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.D1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f4051g = string;
                    setIds(string);
                } else if (index == e.E1) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f4052h = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f4051g;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f4052h;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        if (this.f4050f) {
            super.onMeasure(i4, i5);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void p(b.a aVar, u.b bVar, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        b.C0015b c0015b = aVar.f4174e;
        int[] iArr = c0015b.f4209k0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = c0015b.f4211l0;
            if (str != null) {
                if (str.length() > 0) {
                    b.C0015b c0015b2 = aVar.f4174e;
                    c0015b2.f4209k0 = k(c0015b2.f4211l0);
                } else {
                    aVar.f4174e.f4209k0 = null;
                }
            }
        }
        if (bVar == null) {
            return;
        }
        bVar.b();
        if (aVar.f4174e.f4209k0 == null) {
            return;
        }
        int i4 = 0;
        while (true) {
            int[] iArr2 = aVar.f4174e.f4209k0;
            if (i4 >= iArr2.length) {
                return;
            }
            ConstraintWidget constraintWidget = (ConstraintWidget) sparseArray.get(iArr2[i4]);
            if (constraintWidget != null) {
                bVar.a(constraintWidget);
            }
            i4++;
        }
    }

    public void q(ConstraintWidget constraintWidget, boolean z4) {
    }

    public void r(ConstraintLayout constraintLayout) {
    }

    public void s(ConstraintLayout constraintLayout) {
    }

    protected void setIds(String str) {
        this.f4051g = str;
        if (str == null) {
            return;
        }
        int i4 = 0;
        this.f4047c = 0;
        while (true) {
            int indexOf = str.indexOf(44, i4);
            if (indexOf == -1) {
                e(str.substring(i4));
                return;
            } else {
                e(str.substring(i4, indexOf));
                i4 = indexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f4052h = str;
        if (str == null) {
            return;
        }
        int i4 = 0;
        this.f4047c = 0;
        while (true) {
            int indexOf = str.indexOf(44, i4);
            if (indexOf == -1) {
                g(str.substring(i4));
                return;
            } else {
                g(str.substring(i4, indexOf));
                i4 = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f4051g = null;
        this.f4047c = 0;
        for (int i4 : iArr) {
            f(i4);
        }
    }

    @Override // android.view.View
    public void setTag(int i4, Object obj) {
        super.setTag(i4, obj);
        if (obj == null && this.f4051g == null) {
            f(i4);
        }
    }

    public void t(ConstraintLayout constraintLayout) {
    }

    public void u(androidx.constraintlayout.core.widgets.d dVar, u.a aVar, SparseArray sparseArray) {
        aVar.b();
        for (int i4 = 0; i4 < this.f4047c; i4++) {
            aVar.a((ConstraintWidget) sparseArray.get(this.f4046b[i4]));
        }
    }

    public void v(ConstraintLayout constraintLayout) {
        String str;
        int l4;
        if (isInEditMode()) {
            setIds(this.f4051g);
        }
        u.a aVar = this.f4049e;
        if (aVar == null) {
            return;
        }
        aVar.b();
        for (int i4 = 0; i4 < this.f4047c; i4++) {
            int i5 = this.f4046b[i4];
            View p4 = constraintLayout.p(i5);
            if (p4 == null && (l4 = l(constraintLayout, (str = (String) this.f4054j.get(Integer.valueOf(i5))))) != 0) {
                this.f4046b[i4] = l4;
                this.f4054j.put(Integer.valueOf(l4), str);
                p4 = constraintLayout.p(l4);
            }
            if (p4 != null) {
                this.f4049e.a(constraintLayout.q(p4));
            }
        }
        this.f4049e.c(constraintLayout.f4058d);
    }

    public void w() {
        if (this.f4049e == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).f4121v0 = (ConstraintWidget) this.f4049e;
        }
    }
}
