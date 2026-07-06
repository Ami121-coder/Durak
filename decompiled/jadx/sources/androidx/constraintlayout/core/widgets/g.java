package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* loaded from: classes.dex */
public abstract class g {
    static boolean[] a = new boolean[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(d dVar, androidx.constraintlayout.core.d dVar2, ConstraintWidget constraintWidget) {
        constraintWidget.f3334t = -1;
        constraintWidget.f3336u = -1;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dVar.f3300b0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2 && constraintWidget.f3300b0[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i4 = constraintWidget.Q.f3285g;
            int Y = dVar.Y() - constraintWidget.S.f3285g;
            ConstraintAnchor constraintAnchor = constraintWidget.Q;
            constraintAnchor.f3287i = dVar2.q(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.S;
            constraintAnchor2.f3287i = dVar2.q(constraintAnchor2);
            dVar2.f(constraintWidget.Q.f3287i, i4);
            dVar2.f(constraintWidget.S.f3287i, Y);
            constraintWidget.f3334t = 2;
            constraintWidget.T0(i4, Y);
        }
        if (dVar.f3300b0[1] == dimensionBehaviour2 || constraintWidget.f3300b0[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        int i5 = constraintWidget.R.f3285g;
        int z4 = dVar.z() - constraintWidget.T.f3285g;
        ConstraintAnchor constraintAnchor3 = constraintWidget.R;
        constraintAnchor3.f3287i = dVar2.q(constraintAnchor3);
        ConstraintAnchor constraintAnchor4 = constraintWidget.T;
        constraintAnchor4.f3287i = dVar2.q(constraintAnchor4);
        dVar2.f(constraintWidget.R.f3287i, i5);
        dVar2.f(constraintWidget.T.f3287i, z4);
        if (constraintWidget.f3324n0 > 0 || constraintWidget.X() == 8) {
            ConstraintAnchor constraintAnchor5 = constraintWidget.U;
            constraintAnchor5.f3287i = dVar2.q(constraintAnchor5);
            dVar2.f(constraintWidget.U.f3287i, constraintWidget.f3324n0 + i5);
        }
        constraintWidget.f3336u = 2;
        constraintWidget.k1(i5, z4);
    }

    public static final boolean b(int i4, int i5) {
        return (i4 & i5) == i5;
    }
}
