package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e extends RecyclerView.OnScrollListener {
    private ViewPager2.i a;

    /* renamed from: b, reason: collision with root package name */
    private final ViewPager2 f8446b;

    /* renamed from: c, reason: collision with root package name */
    private final RecyclerView f8447c;

    /* renamed from: d, reason: collision with root package name */
    private final LinearLayoutManager f8448d;

    /* renamed from: e, reason: collision with root package name */
    private int f8449e;

    /* renamed from: f, reason: collision with root package name */
    private int f8450f;

    /* renamed from: g, reason: collision with root package name */
    private a f8451g;

    /* renamed from: h, reason: collision with root package name */
    private int f8452h;

    /* renamed from: i, reason: collision with root package name */
    private int f8453i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8454j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f8455k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f8456l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f8457m;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        int a;

        /* renamed from: b, reason: collision with root package name */
        float f8458b;

        /* renamed from: c, reason: collision with root package name */
        int f8459c;

        a() {
        }

        void a() {
            this.a = -1;
            this.f8458b = 0.0f;
            this.f8459c = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(ViewPager2 viewPager2) {
        this.f8446b = viewPager2;
        RecyclerView recyclerView = viewPager2.f8414k;
        this.f8447c = recyclerView;
        this.f8448d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f8451g = new a();
        l();
    }

    private void a(int i4, float f4, int i5) {
        ViewPager2.i iVar = this.a;
        if (iVar != null) {
            iVar.onPageScrolled(i4, f4, i5);
        }
    }

    private void b(int i4) {
        ViewPager2.i iVar = this.a;
        if (iVar != null) {
            iVar.onPageSelected(i4);
        }
    }

    private void c(int i4) {
        if ((this.f8449e == 3 && this.f8450f == 0) || this.f8450f == i4) {
            return;
        }
        this.f8450f = i4;
        ViewPager2.i iVar = this.a;
        if (iVar != null) {
            iVar.onPageScrollStateChanged(i4);
        }
    }

    private int d() {
        return this.f8448d.t();
    }

    private boolean i() {
        int i4 = this.f8449e;
        return i4 == 1 || i4 == 4;
    }

    private void l() {
        this.f8449e = 0;
        this.f8450f = 0;
        this.f8451g.a();
        this.f8452h = -1;
        this.f8453i = -1;
        this.f8454j = false;
        this.f8455k = false;
        this.f8457m = false;
        this.f8456l = false;
    }

    private void n(boolean z4) {
        this.f8457m = z4;
        this.f8449e = z4 ? 4 : 1;
        int i4 = this.f8453i;
        if (i4 != -1) {
            this.f8452h = i4;
            this.f8453i = -1;
        } else if (this.f8452h == -1) {
            this.f8452h = d();
        }
        c(1);
    }

    private void o() {
        int top;
        a aVar = this.f8451g;
        int t4 = this.f8448d.t();
        aVar.a = t4;
        if (t4 == -1) {
            aVar.a();
            return;
        }
        View findViewByPosition = this.f8448d.findViewByPosition(t4);
        if (findViewByPosition == null) {
            aVar.a();
            return;
        }
        int leftDecorationWidth = this.f8448d.getLeftDecorationWidth(findViewByPosition);
        int rightDecorationWidth = this.f8448d.getRightDecorationWidth(findViewByPosition);
        int topDecorationHeight = this.f8448d.getTopDecorationHeight(findViewByPosition);
        int bottomDecorationHeight = this.f8448d.getBottomDecorationHeight(findViewByPosition);
        ViewGroup.LayoutParams layoutParams = findViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = findViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = findViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.f8448d.getOrientation() == 0) {
            top = (findViewByPosition.getLeft() - leftDecorationWidth) - this.f8447c.getPaddingLeft();
            if (this.f8446b.e()) {
                top = -top;
            }
            height = width;
        } else {
            top = (findViewByPosition.getTop() - topDecorationHeight) - this.f8447c.getPaddingTop();
        }
        int i4 = -top;
        aVar.f8459c = i4;
        if (i4 >= 0) {
            aVar.f8458b = height == 0 ? 0.0f : i4 / height;
        } else {
            if (!new androidx.viewpager2.widget.a(this.f8448d).d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f8459c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public double e() {
        o();
        a aVar = this.f8451g;
        return aVar.a + aVar.f8458b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f8450f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return this.f8457m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h() {
        return this.f8450f == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        this.f8456l = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(int i4, boolean z4) {
        this.f8449e = z4 ? 2 : 3;
        this.f8457m = false;
        boolean z5 = this.f8453i != i4;
        this.f8453i = i4;
        c(2);
        if (z5) {
            b(i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(ViewPager2.i iVar) {
        this.a = iVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i4) {
        if (!(this.f8449e == 1 && this.f8450f == 1) && i4 == 1) {
            n(false);
            return;
        }
        if (i() && i4 == 2) {
            if (this.f8455k) {
                c(2);
                this.f8454j = true;
                return;
            }
            return;
        }
        if (i() && i4 == 0) {
            o();
            if (this.f8455k) {
                a aVar = this.f8451g;
                if (aVar.f8459c == 0) {
                    int i5 = this.f8452h;
                    int i6 = aVar.a;
                    if (i5 != i6) {
                        b(i6);
                    }
                }
            } else {
                int i7 = this.f8451g.a;
                if (i7 != -1) {
                    a(i7, 0.0f, 0);
                }
            }
            c(0);
            l();
        }
        if (this.f8449e == 2 && i4 == 0 && this.f8456l) {
            o();
            a aVar2 = this.f8451g;
            if (aVar2.f8459c == 0) {
                int i8 = this.f8453i;
                int i9 = aVar2.a;
                if (i8 != i9) {
                    if (i9 == -1) {
                        i9 = 0;
                    }
                    b(i9);
                }
                c(0);
                l();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if ((r5 < 0) == r3.f8446b.e()) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onScrolled(androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.f8455k = r4
            r3.o()
            boolean r0 = r3.f8454j
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L37
            r3.f8454j = r2
            if (r6 > 0) goto L1f
            if (r6 != 0) goto L29
            if (r5 >= 0) goto L16
            r5 = r4
            goto L17
        L16:
            r5 = r2
        L17:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.f8446b
            boolean r6 = r6.e()
            if (r5 != r6) goto L29
        L1f:
            androidx.viewpager2.widget.e$a r5 = r3.f8451g
            int r6 = r5.f8459c
            if (r6 == 0) goto L29
            int r5 = r5.a
            int r5 = r5 + r4
            goto L2d
        L29:
            androidx.viewpager2.widget.e$a r5 = r3.f8451g
            int r5 = r5.a
        L2d:
            r3.f8453i = r5
            int r6 = r3.f8452h
            if (r6 == r5) goto L45
            r3.b(r5)
            goto L45
        L37:
            int r5 = r3.f8449e
            if (r5 != 0) goto L45
            androidx.viewpager2.widget.e$a r5 = r3.f8451g
            int r5 = r5.a
            if (r5 != r1) goto L42
            r5 = r2
        L42:
            r3.b(r5)
        L45:
            androidx.viewpager2.widget.e$a r5 = r3.f8451g
            int r6 = r5.a
            if (r6 != r1) goto L4c
            r6 = r2
        L4c:
            float r0 = r5.f8458b
            int r5 = r5.f8459c
            r3.a(r6, r0, r5)
            androidx.viewpager2.widget.e$a r5 = r3.f8451g
            int r6 = r5.a
            int r0 = r3.f8453i
            if (r6 == r0) goto L5d
            if (r0 != r1) goto L6b
        L5d:
            int r5 = r5.f8459c
            if (r5 != 0) goto L6b
            int r5 = r3.f8450f
            if (r5 == r4) goto L6b
            r3.c(r2)
            r3.l()
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.e.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
