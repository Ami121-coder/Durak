package u;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.g;
import androidx.constraintlayout.core.widgets.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class b extends ConstraintWidget implements a {
    public ConstraintWidget[] V0 = new ConstraintWidget[4];
    public int W0 = 0;

    @Override // u.a
    public void a(ConstraintWidget constraintWidget) {
        if (constraintWidget == this || constraintWidget == null) {
            return;
        }
        int i4 = this.W0 + 1;
        ConstraintWidget[] constraintWidgetArr = this.V0;
        if (i4 > constraintWidgetArr.length) {
            this.V0 = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
        }
        ConstraintWidget[] constraintWidgetArr2 = this.V0;
        int i5 = this.W0;
        constraintWidgetArr2[i5] = constraintWidget;
        this.W0 = i5 + 1;
    }

    @Override // u.a
    public void b() {
        this.W0 = 0;
        Arrays.fill(this.V0, (Object) null);
    }

    public void c(d dVar) {
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void n(ConstraintWidget constraintWidget, HashMap hashMap) {
        super.n(constraintWidget, hashMap);
        b bVar = (b) constraintWidget;
        this.W0 = 0;
        int i4 = bVar.W0;
        for (int i5 = 0; i5 < i4; i5++) {
            a((ConstraintWidget) hashMap.get(bVar.V0[i5]));
        }
    }

    public void w1(ArrayList arrayList, int i4, v.b bVar) {
        for (int i5 = 0; i5 < this.W0; i5++) {
            bVar.a(this.V0[i5]);
        }
        for (int i6 = 0; i6 < this.W0; i6++) {
            g.a(this.V0[i6], i4, arrayList, bVar);
        }
    }

    public int x1(int i4) {
        int i5;
        int i6;
        for (int i7 = 0; i7 < this.W0; i7++) {
            ConstraintWidget constraintWidget = this.V0[i7];
            if (i4 == 0 && (i6 = constraintWidget.S0) != -1) {
                return i6;
            }
            if (i4 == 1 && (i5 = constraintWidget.T0) != -1) {
                return i5;
            }
        }
        return -1;
    }
}
