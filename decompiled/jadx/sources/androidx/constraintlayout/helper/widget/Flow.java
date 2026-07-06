package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.core.widgets.i;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.b;

/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: m, reason: collision with root package name */
    private e f3537m;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        this.f3537m = new e();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.f4288f1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == androidx.constraintlayout.widget.e.f4293g1) {
                    this.f3537m.I2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f4298h1) {
                    this.f3537m.N1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f4345r1) {
                    this.f3537m.S1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f4351s1) {
                    this.f3537m.P1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f4303i1) {
                    this.f3537m.Q1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f4308j1) {
                    this.f3537m.T1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f4312k1) {
                    this.f3537m.R1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f4317l1) {
                    this.f3537m.O1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.W1) {
                    this.f3537m.N2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.M1) {
                    this.f3537m.C2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.V1) {
                    this.f3537m.M2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.G1) {
                    this.f3537m.w2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.O1) {
                    this.f3537m.E2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.I1) {
                    this.f3537m.y2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.Q1) {
                    this.f3537m.G2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.K1) {
                    this.f3537m.A2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.F1) {
                    this.f3537m.v2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.N1) {
                    this.f3537m.D2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.H1) {
                    this.f3537m.x2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.P1) {
                    this.f3537m.F2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.T1) {
                    this.f3537m.K2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.J1) {
                    this.f3537m.z2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == androidx.constraintlayout.widget.e.S1) {
                    this.f3537m.J2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == androidx.constraintlayout.widget.e.L1) {
                    this.f3537m.B2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.U1) {
                    this.f3537m.L2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.R1) {
                    this.f3537m.H2(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f4049e = this.f3537m;
        w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onMeasure(int i4, int i5) {
        x(this.f3537m, i4, i5);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void p(b.a aVar, u.b bVar, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        super.p(aVar, bVar, layoutParams, sparseArray);
        if (bVar instanceof e) {
            e eVar = (e) bVar;
            int i4 = layoutParams.Z;
            if (i4 != -1) {
                eVar.I2(i4);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void q(ConstraintWidget constraintWidget, boolean z4) {
        this.f3537m.y1(z4);
    }

    public void setFirstHorizontalBias(float f4) {
        this.f3537m.v2(f4);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i4) {
        this.f3537m.w2(i4);
        requestLayout();
    }

    public void setFirstVerticalBias(float f4) {
        this.f3537m.x2(f4);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i4) {
        this.f3537m.y2(i4);
        requestLayout();
    }

    public void setHorizontalAlign(int i4) {
        this.f3537m.z2(i4);
        requestLayout();
    }

    public void setHorizontalBias(float f4) {
        this.f3537m.A2(f4);
        requestLayout();
    }

    public void setHorizontalGap(int i4) {
        this.f3537m.B2(i4);
        requestLayout();
    }

    public void setHorizontalStyle(int i4) {
        this.f3537m.C2(i4);
        requestLayout();
    }

    public void setLastHorizontalBias(float f4) {
        this.f3537m.D2(f4);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i4) {
        this.f3537m.E2(i4);
        requestLayout();
    }

    public void setLastVerticalBias(float f4) {
        this.f3537m.F2(f4);
        requestLayout();
    }

    public void setLastVerticalStyle(int i4) {
        this.f3537m.G2(i4);
        requestLayout();
    }

    public void setMaxElementsWrap(int i4) {
        this.f3537m.H2(i4);
        requestLayout();
    }

    public void setOrientation(int i4) {
        this.f3537m.I2(i4);
        requestLayout();
    }

    public void setPadding(int i4) {
        this.f3537m.N1(i4);
        requestLayout();
    }

    public void setPaddingBottom(int i4) {
        this.f3537m.O1(i4);
        requestLayout();
    }

    public void setPaddingLeft(int i4) {
        this.f3537m.Q1(i4);
        requestLayout();
    }

    public void setPaddingRight(int i4) {
        this.f3537m.R1(i4);
        requestLayout();
    }

    public void setPaddingTop(int i4) {
        this.f3537m.T1(i4);
        requestLayout();
    }

    public void setVerticalAlign(int i4) {
        this.f3537m.J2(i4);
        requestLayout();
    }

    public void setVerticalBias(float f4) {
        this.f3537m.K2(f4);
        requestLayout();
    }

    public void setVerticalGap(int i4) {
        this.f3537m.L2(i4);
        requestLayout();
    }

    public void setVerticalStyle(int i4) {
        this.f3537m.M2(i4);
        requestLayout();
    }

    public void setWrapMode(int i4) {
        this.f3537m.N2(i4);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void x(i iVar, int i4, int i5) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i5);
        if (iVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            iVar.H1(mode, size, mode2, size2);
            setMeasuredDimension(iVar.C1(), iVar.B1());
        }
    }
}
