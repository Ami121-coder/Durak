package p1;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
final class e implements a {

    /* renamed from: b, reason: collision with root package name */
    private static final Ordering f13079b = Ordering.natural().onResultOf(new c()).compound(Ordering.natural().reverse().onResultOf(new d()));
    private final List a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long h(p2.e eVar) {
        return Long.valueOf(eVar.f13089b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long i(p2.e eVar) {
        return Long.valueOf(eVar.f13090c);
    }

    @Override // p1.a
    public boolean a(p2.e eVar, long j2) {
        y0.a.a(eVar.f13089b != -9223372036854775807L);
        y0.a.a(eVar.f13090c != -9223372036854775807L);
        boolean z4 = eVar.f13089b <= j2 && j2 < eVar.f13091d;
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (eVar.f13089b >= ((p2.e) this.a.get(size)).f13089b) {
                this.a.add(size + 1, eVar);
                return z4;
            }
        }
        this.a.add(0, eVar);
        return z4;
    }

    @Override // p1.a
    public ImmutableList b(long j2) {
        if (!this.a.isEmpty()) {
            if (j2 >= ((p2.e) this.a.get(0)).f13089b) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < this.a.size(); i4++) {
                    p2.e eVar = (p2.e) this.a.get(i4);
                    if (j2 >= eVar.f13089b && j2 < eVar.f13091d) {
                        arrayList.add(eVar);
                    }
                    if (j2 < eVar.f13089b) {
                        break;
                    }
                }
                ImmutableList sortedCopyOf = ImmutableList.sortedCopyOf(f13079b, arrayList);
                ImmutableList.Builder builder = ImmutableList.builder();
                for (int i5 = 0; i5 < sortedCopyOf.size(); i5++) {
                    builder.addAll(((p2.e) sortedCopyOf.get(i5)).a);
                }
                return builder.build();
            }
        }
        return ImmutableList.of();
    }

    @Override // p1.a
    public long c(long j2) {
        if (this.a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j2 < ((p2.e) this.a.get(0)).f13089b) {
            return -9223372036854775807L;
        }
        long j4 = ((p2.e) this.a.get(0)).f13089b;
        for (int i4 = 0; i4 < this.a.size(); i4++) {
            long j5 = ((p2.e) this.a.get(i4)).f13089b;
            long j6 = ((p2.e) this.a.get(i4)).f13091d;
            if (j6 > j2) {
                if (j5 > j2) {
                    break;
                }
                j4 = Math.max(j4, j5);
            } else {
                j4 = Math.max(j4, j6);
            }
        }
        return j4;
    }

    @Override // p1.a
    public void clear() {
        this.a.clear();
    }

    @Override // p1.a
    public long d(long j2) {
        int i4 = 0;
        long j4 = -9223372036854775807L;
        while (true) {
            if (i4 >= this.a.size()) {
                break;
            }
            long j5 = ((p2.e) this.a.get(i4)).f13089b;
            long j6 = ((p2.e) this.a.get(i4)).f13091d;
            if (j2 < j5) {
                j4 = j4 == -9223372036854775807L ? j5 : Math.min(j4, j5);
            } else {
                if (j2 < j6) {
                    j4 = j4 == -9223372036854775807L ? j6 : Math.min(j4, j6);
                }
                i4++;
            }
        }
        if (j4 != -9223372036854775807L) {
            return j4;
        }
        return Long.MIN_VALUE;
    }

    @Override // p1.a
    public void e(long j2) {
        int i4 = 0;
        while (i4 < this.a.size()) {
            long j4 = ((p2.e) this.a.get(i4)).f13089b;
            if (j2 > j4 && j2 > ((p2.e) this.a.get(i4)).f13091d) {
                this.a.remove(i4);
                i4--;
            } else if (j2 < j4) {
                return;
            }
            i4++;
        }
    }
}
