package q1;

import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;
import q1.a0;
import v0.e0;

/* loaded from: classes.dex */
public abstract class c0 {
    public static v0.e0 a(a0.a aVar, List[] listArr) {
        boolean z4;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i4 = 0; i4 < aVar.d(); i4++) {
            n1.y f4 = aVar.f(i4);
            List list = listArr[i4];
            for (int i5 = 0; i5 < f4.a; i5++) {
                v0.c0 b2 = f4.b(i5);
                boolean z5 = aVar.a(i4, i5, false) != 0;
                int i6 = b2.a;
                int[] iArr = new int[i6];
                boolean[] zArr = new boolean[i6];
                for (int i7 = 0; i7 < b2.a; i7++) {
                    iArr[i7] = aVar.g(i4, i5, i7);
                    int i8 = 0;
                    while (true) {
                        if (i8 >= list.size()) {
                            z4 = false;
                            break;
                        }
                        b0 b0Var = (b0) list.get(i8);
                        if (b0Var.l().equals(b2) && b0Var.k(i7) != -1) {
                            z4 = true;
                            break;
                        }
                        i8++;
                    }
                    zArr[i7] = z4;
                }
                builder.add(new e0.a(b2, z5, iArr, zArr));
            }
        }
        n1.y h4 = aVar.h();
        for (int i9 = 0; i9 < h4.a; i9++) {
            v0.c0 b5 = h4.b(i9);
            int[] iArr2 = new int[b5.a];
            Arrays.fill(iArr2, 0);
            builder.add(new e0.a(b5, false, iArr2, new boolean[b5.a]));
        }
        return new v0.e0(builder.build());
    }

    public static v0.e0 b(a0.a aVar, b0[] b0VarArr) {
        List[] listArr = new List[b0VarArr.length];
        for (int i4 = 0; i4 < b0VarArr.length; i4++) {
            b0 b0Var = b0VarArr[i4];
            listArr[i4] = b0Var != null ? ImmutableList.of(b0Var) : ImmutableList.of();
        }
        return a(aVar, listArr);
    }
}
