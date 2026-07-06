package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    static final ThreadLocal f7933f = new ThreadLocal();

    /* renamed from: g, reason: collision with root package name */
    static Comparator f7934g = new a();

    /* renamed from: c, reason: collision with root package name */
    long f7936c;

    /* renamed from: d, reason: collision with root package name */
    long f7937d;

    /* renamed from: b, reason: collision with root package name */
    ArrayList f7935b = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f7938e = new ArrayList();

    /* loaded from: classes.dex */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f7944d;
            if ((recyclerView == null) != (cVar2.f7944d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z4 = cVar.a;
            if (z4 != cVar2.a) {
                return z4 ? -1 : 1;
            }
            int i4 = cVar2.f7942b - cVar.f7942b;
            if (i4 != 0) {
                return i4;
            }
            int i5 = cVar.f7943c - cVar2.f7943c;
            if (i5 != 0) {
                return i5;
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b implements RecyclerView.o.c {
        int a;

        /* renamed from: b, reason: collision with root package name */
        int f7939b;

        /* renamed from: c, reason: collision with root package name */
        int[] f7940c;

        /* renamed from: d, reason: collision with root package name */
        int f7941d;

        @Override // androidx.recyclerview.widget.RecyclerView.o.c
        public void a(int i4, int i5) {
            if (i4 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i5 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i6 = this.f7941d;
            int i7 = i6 * 2;
            int[] iArr = this.f7940c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f7940c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i7 >= iArr.length) {
                int[] iArr3 = new int[i6 * 4];
                this.f7940c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f7940c;
            iArr4[i7] = i4;
            iArr4[i7 + 1] = i5;
            this.f7941d++;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b() {
            int[] iArr = this.f7940c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f7941d = 0;
        }

        void c(RecyclerView recyclerView, boolean z4) {
            this.f7941d = 0;
            int[] iArr = this.f7940c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || oVar == null || !oVar.isItemPrefetchEnabled()) {
                return;
            }
            if (z4) {
                if (!recyclerView.mAdapterHelper.p()) {
                    oVar.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                oVar.collectAdjacentPrefetchPositions(this.a, this.f7939b, recyclerView.mState, this);
            }
            int i4 = this.f7941d;
            if (i4 > oVar.mPrefetchMaxCountObserved) {
                oVar.mPrefetchMaxCountObserved = i4;
                oVar.mPrefetchMaxObservedInInitialPrefetch = z4;
                recyclerView.mRecycler.P();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean d(int i4) {
            if (this.f7940c != null) {
                int i5 = this.f7941d * 2;
                for (int i6 = 0; i6 < i5; i6 += 2) {
                    if (this.f7940c[i6] == i4) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i4, int i5) {
            this.a = i4;
            this.f7939b = i5;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        public boolean a;

        /* renamed from: b, reason: collision with root package name */
        public int f7942b;

        /* renamed from: c, reason: collision with root package name */
        public int f7943c;

        /* renamed from: d, reason: collision with root package name */
        public RecyclerView f7944d;

        /* renamed from: e, reason: collision with root package name */
        public int f7945e;

        c() {
        }

        public void a() {
            this.a = false;
            this.f7942b = 0;
            this.f7943c = 0;
            this.f7944d = null;
            this.f7945e = 0;
        }
    }

    private void b() {
        c cVar;
        int size = this.f7935b.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView = (RecyclerView) this.f7935b.get(i5);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.c(recyclerView, false);
                i4 += recyclerView.mPrefetchRegistry.f7941d;
            }
        }
        this.f7938e.ensureCapacity(i4);
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f7935b.get(i7);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.mPrefetchRegistry;
                int abs = Math.abs(bVar.a) + Math.abs(bVar.f7939b);
                for (int i8 = 0; i8 < bVar.f7941d * 2; i8 += 2) {
                    if (i6 >= this.f7938e.size()) {
                        cVar = new c();
                        this.f7938e.add(cVar);
                    } else {
                        cVar = (c) this.f7938e.get(i6);
                    }
                    int[] iArr = bVar.f7940c;
                    int i9 = iArr[i8 + 1];
                    cVar.a = i9 <= abs;
                    cVar.f7942b = abs;
                    cVar.f7943c = i9;
                    cVar.f7944d = recyclerView2;
                    cVar.f7945e = iArr[i8];
                    i6++;
                }
            }
        }
        Collections.sort(this.f7938e, f7934g);
    }

    private void c(c cVar, long j2) {
        RecyclerView.b0 i4 = i(cVar.f7944d, cVar.f7945e, cVar.a ? Long.MAX_VALUE : j2);
        if (i4 == null || i4.mNestedRecyclerView == null || !i4.isBound() || i4.isInvalid()) {
            return;
        }
        h(i4.mNestedRecyclerView.get(), j2);
    }

    private void d(long j2) {
        for (int i4 = 0; i4 < this.f7938e.size(); i4++) {
            c cVar = (c) this.f7938e.get(i4);
            if (cVar.f7944d == null) {
                return;
            }
            c(cVar, j2);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i4) {
        int j2 = recyclerView.mChildHelper.j();
        for (int i5 = 0; i5 < j2; i5++) {
            RecyclerView.b0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.i(i5));
            if (childViewHolderInt.mPosition == i4 && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j2) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.j() != 0) {
            recyclerView.removeAndRecycleViews();
        }
        b bVar = recyclerView.mPrefetchRegistry;
        bVar.c(recyclerView, true);
        if (bVar.f7941d != 0) {
            try {
                androidx.core.os.u.a("RV Nested Prefetch");
                recyclerView.mState.f(recyclerView.mAdapter);
                for (int i4 = 0; i4 < bVar.f7941d * 2; i4 += 2) {
                    i(recyclerView, bVar.f7940c[i4], j2);
                }
            } finally {
                androidx.core.os.u.b();
            }
        }
    }

    private RecyclerView.b0 i(RecyclerView recyclerView, int i4, long j2) {
        if (e(recyclerView, i4)) {
            return null;
        }
        RecyclerView.t tVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.b0 N = tVar.N(i4, false, j2);
            if (N != null) {
                if (!N.isBound() || N.isInvalid()) {
                    tVar.a(N, false);
                } else {
                    tVar.G(N.itemView);
                }
            }
            recyclerView.onExitLayoutOrScroll(false);
            return N;
        } catch (Throwable th) {
            recyclerView.onExitLayoutOrScroll(false);
            throw th;
        }
    }

    public void a(RecyclerView recyclerView) {
        if (RecyclerView.sDebugAssertionsEnabled && this.f7935b.contains(recyclerView)) {
            throw new IllegalStateException("RecyclerView already present in worker list!");
        }
        this.f7935b.add(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(RecyclerView recyclerView, int i4, int i5) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.sDebugAssertionsEnabled && !this.f7935b.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f7936c == 0) {
                this.f7936c = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        recyclerView.mPrefetchRegistry.e(i4, i5);
    }

    void g(long j2) {
        b();
        d(j2);
    }

    public void j(RecyclerView recyclerView) {
        boolean remove = this.f7935b.remove(recyclerView);
        if (RecyclerView.sDebugAssertionsEnabled && !remove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            androidx.core.os.u.a("RV Prefetch");
            if (!this.f7935b.isEmpty()) {
                int size = this.f7935b.size();
                long j2 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    RecyclerView recyclerView = (RecyclerView) this.f7935b.get(i4);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j2 = Math.max(recyclerView.getDrawingTime(), j2);
                    }
                }
                if (j2 != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(j2) + this.f7937d);
                    this.f7936c = 0L;
                    androidx.core.os.u.b();
                }
            }
        } finally {
            this.f7936c = 0L;
            androidx.core.os.u.b();
        }
    }
}
