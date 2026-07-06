package n1;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import v0.c0;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final y f12849d = new y(new c0[0]);

    /* renamed from: e, reason: collision with root package name */
    private static final String f12850e = n0.t0(0);
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    private final ImmutableList f12851b;

    /* renamed from: c, reason: collision with root package name */
    private int f12852c;

    public y(c0... c0VarArr) {
        this.f12851b = ImmutableList.copyOf(c0VarArr);
        this.a = c0VarArr.length;
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer e(c0 c0Var) {
        return Integer.valueOf(c0Var.f13844c);
    }

    private void f() {
        int i4 = 0;
        while (i4 < this.f12851b.size()) {
            int i5 = i4 + 1;
            for (int i6 = i5; i6 < this.f12851b.size(); i6++) {
                if (((c0) this.f12851b.get(i4)).equals(this.f12851b.get(i6))) {
                    n.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i4 = i5;
        }
    }

    public c0 b(int i4) {
        return (c0) this.f12851b.get(i4);
    }

    public ImmutableList c() {
        return ImmutableList.copyOf(Lists.transform(this.f12851b, new x()));
    }

    public int d(c0 c0Var) {
        int indexOf = this.f12851b.indexOf(c0Var);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        y yVar = (y) obj;
        return this.a == yVar.a && this.f12851b.equals(yVar.f12851b);
    }

    public int hashCode() {
        if (this.f12852c == 0) {
            this.f12852c = this.f12851b.hashCode();
        }
        return this.f12852c;
    }
}
