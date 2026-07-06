package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: k, reason: collision with root package name */
    private int f4027k;

    /* renamed from: l, reason: collision with root package name */
    private int f4028l;

    /* renamed from: m, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.a f4029m;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        super.setVisibility(8);
    }

    private void x(ConstraintWidget constraintWidget, int i4, boolean z4) {
        this.f4028l = i4;
        if (z4) {
            int i5 = this.f4027k;
            if (i5 == 5) {
                this.f4028l = 1;
            } else if (i5 == 6) {
                this.f4028l = 0;
            }
        } else {
            int i6 = this.f4027k;
            if (i6 == 5) {
                this.f4028l = 0;
            } else if (i6 == 6) {
                this.f4028l = 1;
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.a) {
            ((androidx.constraintlayout.core.widgets.a) constraintWidget).F1(this.f4028l);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f4029m.z1();
    }

    public int getMargin() {
        return this.f4029m.B1();
    }

    public int getType() {
        return this.f4027k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        this.f4029m = new androidx.constraintlayout.core.widgets.a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f4288f1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.f4366v1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == e.f4362u1) {
                    this.f4029m.E1(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == e.w1) {
                    this.f4029m.G1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f4049e = this.f4029m;
        w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void p(b.a aVar, u.b bVar, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        super.p(aVar, bVar, layoutParams, sparseArray);
        if (bVar instanceof androidx.constraintlayout.core.widgets.a) {
            androidx.constraintlayout.core.widgets.a aVar2 = (androidx.constraintlayout.core.widgets.a) bVar;
            x(aVar2, aVar.f4174e.f4203h0, ((androidx.constraintlayout.core.widgets.d) bVar.M()).V1());
            aVar2.E1(aVar.f4174e.f4219p0);
            aVar2.G1(aVar.f4174e.f4205i0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void q(ConstraintWidget constraintWidget, boolean z4) {
        x(constraintWidget, this.f4027k, z4);
    }

    public void setAllowsGoneWidget(boolean z4) {
        this.f4029m.E1(z4);
    }

    public void setDpMargin(int i4) {
        this.f4029m.G1((int) ((i4 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i4) {
        this.f4029m.G1(i4);
    }

    public void setType(int i4) {
        this.f4027k = i4;
    }
}
