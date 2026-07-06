package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class g {
    public static v.b a(ConstraintWidget constraintWidget, int i4, ArrayList arrayList, v.b bVar) {
        int x12;
        int i5 = i4 == 0 ? constraintWidget.S0 : constraintWidget.T0;
        if (i5 != -1 && (bVar == null || i5 != bVar.c())) {
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                v.b bVar2 = (v.b) arrayList.get(i6);
                if (bVar2.c() == i5) {
                    if (bVar != null) {
                        bVar.g(i4, bVar2);
                        arrayList.remove(bVar);
                    }
                    bVar = bVar2;
                } else {
                    i6++;
                }
            }
        } else if (i5 != -1) {
            return bVar;
        }
        if (bVar == null) {
            if ((constraintWidget instanceof u.b) && (x12 = ((u.b) constraintWidget).x1(i4)) != -1) {
                int i7 = 0;
                while (true) {
                    if (i7 >= arrayList.size()) {
                        break;
                    }
                    v.b bVar3 = (v.b) arrayList.get(i7);
                    if (bVar3.c() == x12) {
                        bVar = bVar3;
                        break;
                    }
                    i7++;
                }
            }
            if (bVar == null) {
                bVar = new v.b(i4);
            }
            arrayList.add(bVar);
        }
        if (bVar.a(constraintWidget)) {
            if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
                fVar.w1().c(fVar.x1() == 0 ? 1 : 0, arrayList, bVar);
            }
            if (i4 == 0) {
                constraintWidget.S0 = bVar.c();
                constraintWidget.Q.c(i4, arrayList, bVar);
                constraintWidget.S.c(i4, arrayList, bVar);
            } else {
                constraintWidget.T0 = bVar.c();
                constraintWidget.R.c(i4, arrayList, bVar);
                constraintWidget.U.c(i4, arrayList, bVar);
                constraintWidget.T.c(i4, arrayList, bVar);
            }
            constraintWidget.X.c(i4, arrayList, bVar);
        }
        return bVar;
    }

    private static v.b b(ArrayList arrayList, int i4) {
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            v.b bVar = (v.b) arrayList.get(i5);
            if (i4 == bVar.c()) {
                return bVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0392 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x038d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(androidx.constraintlayout.core.widgets.d r16, androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0012b r17) {
        /*
            Method dump skipped, instructions count: 921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.g.c(androidx.constraintlayout.core.widgets.d, androidx.constraintlayout.core.widgets.analyzer.b$b):boolean");
    }

    public static boolean d(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
        return (dimensionBehaviour3 == dimensionBehaviour7 || dimensionBehaviour3 == (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour != dimensionBehaviour6)) || (dimensionBehaviour4 == dimensionBehaviour7 || dimensionBehaviour4 == (dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour2 != dimensionBehaviour5));
    }
}
