package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.w.b {
    private int mFullSizeSpec;
    private boolean mLastLayoutFromEnd;
    private boolean mLastLayoutRTL;
    private final k mLayoutState;
    private int mOrientation;
    private SavedState mPendingSavedState;
    private int[] mPrefetchDistances;
    p mPrimaryOrientation;
    private BitSet mRemainingSpans;
    p mSecondaryOrientation;
    private int mSizePerSpan;
    c[] mSpans;
    private int mSpanCount = -1;
    boolean mReverseLayout = false;
    boolean mShouldReverseLayout = false;
    int mPendingScrollPosition = -1;
    int mPendingScrollPositionOffset = RecyclerView.UNDEFINED_DURATION;
    LazySpanLookup mLazySpanLookup = new LazySpanLookup();
    private int mGapStrategy = 2;
    private final Rect mTmpRect = new Rect();
    private final b mAnchorInfo = new b();
    private boolean mLaidOutInvalidFullSpan = false;
    private boolean mSmoothScrollbarEnabled = true;
    private final Runnable mCheckForGapsRunnable = new a();

    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: e, reason: collision with root package name */
        c f7775e;

        /* renamed from: f, reason: collision with root package name */
        boolean f7776f;

        public LayoutParams(int i4, int i5) {
            super(i4, i5);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public boolean e() {
            return this.f7776f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class LazySpanLookup {
        int[] a;

        /* renamed from: b, reason: collision with root package name */
        List f7777b;

        /* JADX INFO: Access modifiers changed from: package-private */
        @SuppressLint({"\u0002"})
        /* loaded from: classes.dex */
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new a();

            /* renamed from: b, reason: collision with root package name */
            int f7778b;

            /* renamed from: c, reason: collision with root package name */
            int f7779c;

            /* renamed from: d, reason: collision with root package name */
            int[] f7780d;

            /* renamed from: e, reason: collision with root package name */
            boolean f7781e;

            /* loaded from: classes.dex */
            class a implements Parcelable.Creator {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i4) {
                    return new FullSpanItem[i4];
                }
            }

            FullSpanItem() {
            }

            FullSpanItem(Parcel parcel) {
                this.f7778b = parcel.readInt();
                this.f7779c = parcel.readInt();
                this.f7781e = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f7780d = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i4) {
                int[] iArr = this.f7780d;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i4];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f7778b + ", mGapDir=" + this.f7779c + ", mHasUnwantedGapAfter=" + this.f7781e + ", mGapPerSpan=" + Arrays.toString(this.f7780d) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i4) {
                parcel.writeInt(this.f7778b);
                parcel.writeInt(this.f7779c);
                parcel.writeInt(this.f7781e ? 1 : 0);
                int[] iArr = this.f7780d;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f7780d);
                }
            }
        }

        LazySpanLookup() {
        }

        private int i(int i4) {
            if (this.f7777b == null) {
                return -1;
            }
            FullSpanItem f4 = f(i4);
            if (f4 != null) {
                this.f7777b.remove(f4);
            }
            int size = this.f7777b.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    i5 = -1;
                    break;
                }
                if (((FullSpanItem) this.f7777b.get(i5)).f7778b >= i4) {
                    break;
                }
                i5++;
            }
            if (i5 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = (FullSpanItem) this.f7777b.get(i5);
            this.f7777b.remove(i5);
            return fullSpanItem.f7778b;
        }

        private void l(int i4, int i5) {
            List list = this.f7777b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f7777b.get(size);
                int i6 = fullSpanItem.f7778b;
                if (i6 >= i4) {
                    fullSpanItem.f7778b = i6 + i5;
                }
            }
        }

        private void m(int i4, int i5) {
            List list = this.f7777b;
            if (list == null) {
                return;
            }
            int i6 = i4 + i5;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f7777b.get(size);
                int i7 = fullSpanItem.f7778b;
                if (i7 >= i4) {
                    if (i7 < i6) {
                        this.f7777b.remove(size);
                    } else {
                        fullSpanItem.f7778b = i7 - i5;
                    }
                }
            }
        }

        public void a(FullSpanItem fullSpanItem) {
            if (this.f7777b == null) {
                this.f7777b = new ArrayList();
            }
            int size = this.f7777b.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem2 = (FullSpanItem) this.f7777b.get(i4);
                if (fullSpanItem2.f7778b == fullSpanItem.f7778b) {
                    this.f7777b.remove(i4);
                }
                if (fullSpanItem2.f7778b >= fullSpanItem.f7778b) {
                    this.f7777b.add(i4, fullSpanItem);
                    return;
                }
            }
            this.f7777b.add(fullSpanItem);
        }

        void b() {
            int[] iArr = this.a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f7777b = null;
        }

        void c(int i4) {
            int[] iArr = this.a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i4, 10) + 1];
                this.a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int[] iArr3 = new int[o(i4)];
                this.a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i4) {
            List list = this.f7777b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((FullSpanItem) this.f7777b.get(size)).f7778b >= i4) {
                        this.f7777b.remove(size);
                    }
                }
            }
            return h(i4);
        }

        public FullSpanItem e(int i4, int i5, int i6, boolean z4) {
            List list = this.f7777b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f7777b.get(i7);
                int i8 = fullSpanItem.f7778b;
                if (i8 >= i5) {
                    return null;
                }
                if (i8 >= i4 && (i6 == 0 || fullSpanItem.f7779c == i6 || (z4 && fullSpanItem.f7781e))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public FullSpanItem f(int i4) {
            List list = this.f7777b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f7777b.get(size);
                if (fullSpanItem.f7778b == i4) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        int g(int i4) {
            int[] iArr = this.a;
            if (iArr == null || i4 >= iArr.length) {
                return -1;
            }
            return iArr[i4];
        }

        int h(int i4) {
            int[] iArr = this.a;
            if (iArr == null || i4 >= iArr.length) {
                return -1;
            }
            int i5 = i(i4);
            if (i5 == -1) {
                int[] iArr2 = this.a;
                Arrays.fill(iArr2, i4, iArr2.length, -1);
                return this.a.length;
            }
            int min = Math.min(i5 + 1, this.a.length);
            Arrays.fill(this.a, i4, min, -1);
            return min;
        }

        void j(int i4, int i5) {
            int[] iArr = this.a;
            if (iArr == null || i4 >= iArr.length) {
                return;
            }
            int i6 = i4 + i5;
            c(i6);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i4, iArr2, i6, (iArr2.length - i4) - i5);
            Arrays.fill(this.a, i4, i6, -1);
            l(i4, i5);
        }

        void k(int i4, int i5) {
            int[] iArr = this.a;
            if (iArr == null || i4 >= iArr.length) {
                return;
            }
            int i6 = i4 + i5;
            c(i6);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i6, iArr2, i4, (iArr2.length - i4) - i5);
            int[] iArr3 = this.a;
            Arrays.fill(iArr3, iArr3.length - i5, iArr3.length, -1);
            m(i4, i5);
        }

        void n(int i4, c cVar) {
            c(i4);
            this.a[i4] = cVar.f7802e;
        }

        int o(int i4) {
            int length = this.a.length;
            while (length <= i4) {
                length *= 2;
            }
            return length;
        }
    }

    @SuppressLint({"\u0002"})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        int f7782b;

        /* renamed from: c, reason: collision with root package name */
        int f7783c;

        /* renamed from: d, reason: collision with root package name */
        int f7784d;

        /* renamed from: e, reason: collision with root package name */
        int[] f7785e;

        /* renamed from: f, reason: collision with root package name */
        int f7786f;

        /* renamed from: g, reason: collision with root package name */
        int[] f7787g;

        /* renamed from: h, reason: collision with root package name */
        List f7788h;

        /* renamed from: i, reason: collision with root package name */
        boolean f7789i;

        /* renamed from: j, reason: collision with root package name */
        boolean f7790j;

        /* renamed from: k, reason: collision with root package name */
        boolean f7791k;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i4) {
                return new SavedState[i4];
            }
        }

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f7782b = parcel.readInt();
            this.f7783c = parcel.readInt();
            int readInt = parcel.readInt();
            this.f7784d = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f7785e = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f7786f = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f7787g = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f7789i = parcel.readInt() == 1;
            this.f7790j = parcel.readInt() == 1;
            this.f7791k = parcel.readInt() == 1;
            this.f7788h = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f7784d = savedState.f7784d;
            this.f7782b = savedState.f7782b;
            this.f7783c = savedState.f7783c;
            this.f7785e = savedState.f7785e;
            this.f7786f = savedState.f7786f;
            this.f7787g = savedState.f7787g;
            this.f7789i = savedState.f7789i;
            this.f7790j = savedState.f7790j;
            this.f7791k = savedState.f7791k;
            this.f7788h = savedState.f7788h;
        }

        void c() {
            this.f7785e = null;
            this.f7784d = 0;
            this.f7782b = -1;
            this.f7783c = -1;
        }

        void d() {
            this.f7785e = null;
            this.f7784d = 0;
            this.f7786f = 0;
            this.f7787g = null;
            this.f7788h = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            parcel.writeInt(this.f7782b);
            parcel.writeInt(this.f7783c);
            parcel.writeInt(this.f7784d);
            if (this.f7784d > 0) {
                parcel.writeIntArray(this.f7785e);
            }
            parcel.writeInt(this.f7786f);
            if (this.f7786f > 0) {
                parcel.writeIntArray(this.f7787g);
            }
            parcel.writeInt(this.f7789i ? 1 : 0);
            parcel.writeInt(this.f7790j ? 1 : 0);
            parcel.writeInt(this.f7791k ? 1 : 0);
            parcel.writeList(this.f7788h);
        }
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.checkForGaps();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b {
        int a;

        /* renamed from: b, reason: collision with root package name */
        int f7793b;

        /* renamed from: c, reason: collision with root package name */
        boolean f7794c;

        /* renamed from: d, reason: collision with root package name */
        boolean f7795d;

        /* renamed from: e, reason: collision with root package name */
        boolean f7796e;

        /* renamed from: f, reason: collision with root package name */
        int[] f7797f;

        b() {
            c();
        }

        void a() {
            this.f7793b = this.f7794c ? StaggeredGridLayoutManager.this.mPrimaryOrientation.i() : StaggeredGridLayoutManager.this.mPrimaryOrientation.n();
        }

        void b(int i4) {
            if (this.f7794c) {
                this.f7793b = StaggeredGridLayoutManager.this.mPrimaryOrientation.i() - i4;
            } else {
                this.f7793b = StaggeredGridLayoutManager.this.mPrimaryOrientation.n() + i4;
            }
        }

        void c() {
            this.a = -1;
            this.f7793b = RecyclerView.UNDEFINED_DURATION;
            this.f7794c = false;
            this.f7795d = false;
            this.f7796e = false;
            int[] iArr = this.f7797f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(c[] cVarArr) {
            int length = cVarArr.length;
            int[] iArr = this.f7797f;
            if (iArr == null || iArr.length < length) {
                this.f7797f = new int[StaggeredGridLayoutManager.this.mSpans.length];
            }
            for (int i4 = 0; i4 < length; i4++) {
                this.f7797f[i4] = cVarArr[i4].u(RecyclerView.UNDEFINED_DURATION);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c {
        ArrayList a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        int f7799b = RecyclerView.UNDEFINED_DURATION;

        /* renamed from: c, reason: collision with root package name */
        int f7800c = RecyclerView.UNDEFINED_DURATION;

        /* renamed from: d, reason: collision with root package name */
        int f7801d = 0;

        /* renamed from: e, reason: collision with root package name */
        final int f7802e;

        c(int i4) {
            this.f7802e = i4;
        }

        void A(int i4) {
            this.f7799b = i4;
            this.f7800c = i4;
        }

        void a(View view) {
            LayoutParams s4 = s(view);
            s4.f7775e = this;
            this.a.add(view);
            this.f7800c = RecyclerView.UNDEFINED_DURATION;
            if (this.a.size() == 1) {
                this.f7799b = RecyclerView.UNDEFINED_DURATION;
            }
            if (s4.c() || s4.b()) {
                this.f7801d += StaggeredGridLayoutManager.this.mPrimaryOrientation.e(view);
            }
        }

        void b(boolean z4, int i4) {
            int q4 = z4 ? q(RecyclerView.UNDEFINED_DURATION) : u(RecyclerView.UNDEFINED_DURATION);
            e();
            if (q4 == Integer.MIN_VALUE) {
                return;
            }
            if (!z4 || q4 >= StaggeredGridLayoutManager.this.mPrimaryOrientation.i()) {
                if (z4 || q4 <= StaggeredGridLayoutManager.this.mPrimaryOrientation.n()) {
                    if (i4 != Integer.MIN_VALUE) {
                        q4 += i4;
                    }
                    this.f7800c = q4;
                    this.f7799b = q4;
                }
            }
        }

        void c() {
            LazySpanLookup.FullSpanItem f4;
            ArrayList arrayList = this.a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            LayoutParams s4 = s(view);
            this.f7800c = StaggeredGridLayoutManager.this.mPrimaryOrientation.d(view);
            if (s4.f7776f && (f4 = StaggeredGridLayoutManager.this.mLazySpanLookup.f(s4.a())) != null && f4.f7779c == 1) {
                this.f7800c += f4.a(this.f7802e);
            }
        }

        void d() {
            LazySpanLookup.FullSpanItem f4;
            View view = (View) this.a.get(0);
            LayoutParams s4 = s(view);
            this.f7799b = StaggeredGridLayoutManager.this.mPrimaryOrientation.g(view);
            if (s4.f7776f && (f4 = StaggeredGridLayoutManager.this.mLazySpanLookup.f(s4.a())) != null && f4.f7779c == -1) {
                this.f7799b -= f4.a(this.f7802e);
            }
        }

        void e() {
            this.a.clear();
            v();
            this.f7801d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.mReverseLayout ? n(this.a.size() - 1, -1, true) : n(0, this.a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.mReverseLayout ? m(this.a.size() - 1, -1, true) : m(0, this.a.size(), true);
        }

        public int h() {
            return StaggeredGridLayoutManager.this.mReverseLayout ? n(this.a.size() - 1, -1, false) : n(0, this.a.size(), false);
        }

        public int i() {
            return StaggeredGridLayoutManager.this.mReverseLayout ? n(0, this.a.size(), true) : n(this.a.size() - 1, -1, true);
        }

        public int j() {
            return StaggeredGridLayoutManager.this.mReverseLayout ? m(0, this.a.size(), true) : m(this.a.size() - 1, -1, true);
        }

        public int k() {
            return StaggeredGridLayoutManager.this.mReverseLayout ? n(0, this.a.size(), false) : n(this.a.size() - 1, -1, false);
        }

        int l(int i4, int i5, boolean z4, boolean z5, boolean z6) {
            int n4 = StaggeredGridLayoutManager.this.mPrimaryOrientation.n();
            int i6 = StaggeredGridLayoutManager.this.mPrimaryOrientation.i();
            int i7 = i5 > i4 ? 1 : -1;
            while (i4 != i5) {
                View view = (View) this.a.get(i4);
                int g4 = StaggeredGridLayoutManager.this.mPrimaryOrientation.g(view);
                int d3 = StaggeredGridLayoutManager.this.mPrimaryOrientation.d(view);
                boolean z7 = false;
                boolean z8 = !z6 ? g4 >= i6 : g4 > i6;
                if (!z6 ? d3 > n4 : d3 >= n4) {
                    z7 = true;
                }
                if (z8 && z7) {
                    if (z4 && z5) {
                        if (g4 >= n4 && d3 <= i6) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else {
                        if (z5) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (g4 < n4 || d3 > i6) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    }
                }
                i4 += i7;
            }
            return -1;
        }

        int m(int i4, int i5, boolean z4) {
            return l(i4, i5, false, false, z4);
        }

        int n(int i4, int i5, boolean z4) {
            return l(i4, i5, z4, true, false);
        }

        public int o() {
            return this.f7801d;
        }

        int p() {
            int i4 = this.f7800c;
            if (i4 != Integer.MIN_VALUE) {
                return i4;
            }
            c();
            return this.f7800c;
        }

        int q(int i4) {
            int i5 = this.f7800c;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            if (this.a.size() == 0) {
                return i4;
            }
            c();
            return this.f7800c;
        }

        public View r(int i4, int i5) {
            View view = null;
            if (i5 != -1) {
                int size = this.a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.mReverseLayout && staggeredGridLayoutManager.getPosition(view2) >= i4) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.mReverseLayout && staggeredGridLayoutManager2.getPosition(view2) <= i4) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.a.size();
                int i6 = 0;
                while (i6 < size2) {
                    View view3 = (View) this.a.get(i6);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.mReverseLayout && staggeredGridLayoutManager3.getPosition(view3) <= i4) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.mReverseLayout && staggeredGridLayoutManager4.getPosition(view3) >= i4) || !view3.hasFocusable()) {
                        break;
                    }
                    i6++;
                    view = view3;
                }
            }
            return view;
        }

        LayoutParams s(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        int t() {
            int i4 = this.f7799b;
            if (i4 != Integer.MIN_VALUE) {
                return i4;
            }
            d();
            return this.f7799b;
        }

        int u(int i4) {
            int i5 = this.f7799b;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            if (this.a.size() == 0) {
                return i4;
            }
            d();
            return this.f7799b;
        }

        void v() {
            this.f7799b = RecyclerView.UNDEFINED_DURATION;
            this.f7800c = RecyclerView.UNDEFINED_DURATION;
        }

        void w(int i4) {
            int i5 = this.f7799b;
            if (i5 != Integer.MIN_VALUE) {
                this.f7799b = i5 + i4;
            }
            int i6 = this.f7800c;
            if (i6 != Integer.MIN_VALUE) {
                this.f7800c = i6 + i4;
            }
        }

        void x() {
            int size = this.a.size();
            View view = (View) this.a.remove(size - 1);
            LayoutParams s4 = s(view);
            s4.f7775e = null;
            if (s4.c() || s4.b()) {
                this.f7801d -= StaggeredGridLayoutManager.this.mPrimaryOrientation.e(view);
            }
            if (size == 1) {
                this.f7799b = RecyclerView.UNDEFINED_DURATION;
            }
            this.f7800c = RecyclerView.UNDEFINED_DURATION;
        }

        void y() {
            View view = (View) this.a.remove(0);
            LayoutParams s4 = s(view);
            s4.f7775e = null;
            if (this.a.size() == 0) {
                this.f7800c = RecyclerView.UNDEFINED_DURATION;
            }
            if (s4.c() || s4.b()) {
                this.f7801d -= StaggeredGridLayoutManager.this.mPrimaryOrientation.e(view);
            }
            this.f7799b = RecyclerView.UNDEFINED_DURATION;
        }

        void z(View view) {
            LayoutParams s4 = s(view);
            s4.f7775e = this;
            this.a.add(0, view);
            this.f7799b = RecyclerView.UNDEFINED_DURATION;
            if (this.a.size() == 1) {
                this.f7800c = RecyclerView.UNDEFINED_DURATION;
            }
            if (s4.c() || s4.b()) {
                this.f7801d += StaggeredGridLayoutManager.this.mPrimaryOrientation.e(view);
            }
        }
    }

    public StaggeredGridLayoutManager(int i4, int i5) {
        this.mOrientation = i5;
        setSpanCount(i4);
        this.mLayoutState = new k();
        r();
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        RecyclerView.o.d properties = RecyclerView.o.getProperties(context, attributeSet, i4, i5);
        setOrientation(properties.a);
        setSpanCount(properties.f7740b);
        setReverseLayout(properties.f7741c);
        this.mLayoutState = new k();
        r();
    }

    private int A(int i4) {
        int u2 = this.mSpans[0].u(i4);
        for (int i5 = 1; i5 < this.mSpanCount; i5++) {
            int u4 = this.mSpans[i5].u(i4);
            if (u4 < u2) {
                u2 = u4;
            }
        }
        return u2;
    }

    private c B(k kVar) {
        int i4;
        int i5;
        int i6;
        if (G(kVar.f7949e)) {
            i5 = this.mSpanCount - 1;
            i4 = -1;
            i6 = -1;
        } else {
            i4 = this.mSpanCount;
            i5 = 0;
            i6 = 1;
        }
        c cVar = null;
        if (kVar.f7949e == 1) {
            int n4 = this.mPrimaryOrientation.n();
            int i7 = Integer.MAX_VALUE;
            while (i5 != i4) {
                c cVar2 = this.mSpans[i5];
                int q4 = cVar2.q(n4);
                if (q4 < i7) {
                    cVar = cVar2;
                    i7 = q4;
                }
                i5 += i6;
            }
            return cVar;
        }
        int i8 = this.mPrimaryOrientation.i();
        int i9 = RecyclerView.UNDEFINED_DURATION;
        while (i5 != i4) {
            c cVar3 = this.mSpans[i5];
            int u2 = cVar3.u(i8);
            if (u2 > i9) {
                cVar = cVar3;
                i9 = u2;
            }
            i5 += i6;
        }
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void C(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.mShouldReverseLayout
            if (r0 == 0) goto L9
            int r0 = r6.getLastChildPosition()
            goto Ld
        L9:
            int r0 = r6.getFirstChildPosition()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1b
            if (r7 >= r8) goto L17
            int r2 = r8 + 1
        L15:
            r3 = r7
            goto L1e
        L17:
            int r2 = r7 + 1
            r3 = r8
            goto L1e
        L1b:
            int r2 = r7 + r8
            goto L15
        L1e:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r6.mLazySpanLookup
            r4.h(r3)
            r4 = 1
            if (r9 == r4) goto L3d
            r5 = 2
            if (r9 == r5) goto L37
            if (r9 == r1) goto L2c
            goto L42
        L2c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.mLazySpanLookup
            r9.k(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r7 = r6.mLazySpanLookup
            r7.j(r8, r4)
            goto L42
        L37:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.mLazySpanLookup
            r9.k(r7, r8)
            goto L42
        L3d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.mLazySpanLookup
            r9.j(r7, r8)
        L42:
            if (r2 > r0) goto L45
            return
        L45:
            boolean r7 = r6.mShouldReverseLayout
            if (r7 == 0) goto L4e
            int r7 = r6.getFirstChildPosition()
            goto L52
        L4e:
            int r7 = r6.getLastChildPosition()
        L52:
            if (r3 > r7) goto L57
            r6.requestLayout()
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.C(int, int, int):void");
    }

    private void D(View view, int i4, int i5, boolean z4) {
        calculateItemDecorationsForChild(view, this.mTmpRect);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.mTmpRect;
        int S = S(i4, i6 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.mTmpRect;
        int S2 = S(i5, i7 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom);
        if (z4 ? shouldReMeasureChild(view, S, S2, layoutParams) : shouldMeasureChild(view, S, S2, layoutParams)) {
            view.measure(S, S2);
        }
    }

    private void E(View view, LayoutParams layoutParams, boolean z4) {
        if (layoutParams.f7776f) {
            if (this.mOrientation == 1) {
                D(view, this.mFullSizeSpec, RecyclerView.o.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z4);
                return;
            } else {
                D(view, RecyclerView.o.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), this.mFullSizeSpec, z4);
                return;
            }
        }
        if (this.mOrientation == 1) {
            D(view, RecyclerView.o.getChildMeasureSpec(this.mSizePerSpan, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.o.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z4);
        } else {
            D(view, RecyclerView.o.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), RecyclerView.o.getChildMeasureSpec(this.mSizePerSpan, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false), z4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0152, code lost:
    
        if (checkForGaps() != false) goto L87;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void F(androidx.recyclerview.widget.RecyclerView.t r9, androidx.recyclerview.widget.RecyclerView.x r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.F(androidx.recyclerview.widget.RecyclerView$t, androidx.recyclerview.widget.RecyclerView$x, boolean):void");
    }

    private boolean G(int i4) {
        if (this.mOrientation == 0) {
            return (i4 == -1) != this.mShouldReverseLayout;
        }
        return ((i4 == -1) == this.mShouldReverseLayout) == isLayoutRTL();
    }

    private void H(View view) {
        for (int i4 = this.mSpanCount - 1; i4 >= 0; i4--) {
            this.mSpans[i4].z(view);
        }
    }

    private void I(RecyclerView.t tVar, k kVar) {
        if (!kVar.a || kVar.f7953i) {
            return;
        }
        if (kVar.f7946b == 0) {
            if (kVar.f7949e == -1) {
                J(tVar, kVar.f7951g);
                return;
            } else {
                K(tVar, kVar.f7950f);
                return;
            }
        }
        if (kVar.f7949e != -1) {
            int z4 = z(kVar.f7951g) - kVar.f7951g;
            K(tVar, z4 < 0 ? kVar.f7950f : Math.min(z4, kVar.f7946b) + kVar.f7950f);
        } else {
            int i4 = kVar.f7950f;
            int y4 = i4 - y(i4);
            J(tVar, y4 < 0 ? kVar.f7951g : kVar.f7951g - Math.min(y4, kVar.f7946b));
        }
    }

    private void J(RecyclerView.t tVar, int i4) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.mPrimaryOrientation.g(childAt) < i4 || this.mPrimaryOrientation.r(childAt) < i4) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.f7776f) {
                for (int i5 = 0; i5 < this.mSpanCount; i5++) {
                    if (this.mSpans[i5].a.size() == 1) {
                        return;
                    }
                }
                for (int i6 = 0; i6 < this.mSpanCount; i6++) {
                    this.mSpans[i6].x();
                }
            } else if (layoutParams.f7775e.a.size() == 1) {
                return;
            } else {
                layoutParams.f7775e.x();
            }
            removeAndRecycleView(childAt, tVar);
        }
    }

    private void K(RecyclerView.t tVar, int i4) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.mPrimaryOrientation.d(childAt) > i4 || this.mPrimaryOrientation.q(childAt) > i4) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.f7776f) {
                for (int i5 = 0; i5 < this.mSpanCount; i5++) {
                    if (this.mSpans[i5].a.size() == 1) {
                        return;
                    }
                }
                for (int i6 = 0; i6 < this.mSpanCount; i6++) {
                    this.mSpans[i6].y();
                }
            } else if (layoutParams.f7775e.a.size() == 1) {
                return;
            } else {
                layoutParams.f7775e.y();
            }
            removeAndRecycleView(childAt, tVar);
        }
    }

    private void L() {
        if (this.mSecondaryOrientation.l() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float f4 = 0.0f;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            float e4 = this.mSecondaryOrientation.e(childAt);
            if (e4 >= f4) {
                if (((LayoutParams) childAt.getLayoutParams()).e()) {
                    e4 = (e4 * 1.0f) / this.mSpanCount;
                }
                f4 = Math.max(f4, e4);
            }
        }
        int i5 = this.mSizePerSpan;
        int round = Math.round(f4 * this.mSpanCount);
        if (this.mSecondaryOrientation.l() == Integer.MIN_VALUE) {
            round = Math.min(round, this.mSecondaryOrientation.o());
        }
        updateMeasureSpecs(round);
        if (this.mSizePerSpan == i5) {
            return;
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt2 = getChildAt(i6);
            LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
            if (!layoutParams.f7776f) {
                if (isLayoutRTL() && this.mOrientation == 1) {
                    int i7 = this.mSpanCount;
                    int i8 = layoutParams.f7775e.f7802e;
                    childAt2.offsetLeftAndRight(((-((i7 - 1) - i8)) * this.mSizePerSpan) - ((-((i7 - 1) - i8)) * i5));
                } else {
                    int i9 = layoutParams.f7775e.f7802e;
                    int i10 = this.mSizePerSpan * i9;
                    int i11 = i9 * i5;
                    if (this.mOrientation == 1) {
                        childAt2.offsetLeftAndRight(i10 - i11);
                    } else {
                        childAt2.offsetTopAndBottom(i10 - i11);
                    }
                }
            }
        }
    }

    private void M() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    private void N(int i4) {
        k kVar = this.mLayoutState;
        kVar.f7949e = i4;
        kVar.f7948d = this.mShouldReverseLayout != (i4 == -1) ? -1 : 1;
    }

    private void O(int i4, int i5) {
        for (int i6 = 0; i6 < this.mSpanCount; i6++) {
            if (!this.mSpans[i6].a.isEmpty()) {
                R(this.mSpans[i6], i4, i5);
            }
        }
    }

    private boolean P(RecyclerView.x xVar, b bVar) {
        bVar.a = this.mLastLayoutFromEnd ? u(xVar.b()) : t(xVar.b());
        bVar.f7793b = RecyclerView.UNDEFINED_DURATION;
        return true;
    }

    private void Q(int i4, RecyclerView.x xVar) {
        int i5;
        int i6;
        int c2;
        k kVar = this.mLayoutState;
        boolean z4 = false;
        kVar.f7946b = 0;
        kVar.f7947c = i4;
        if (!isSmoothScrolling() || (c2 = xVar.c()) == -1) {
            i5 = 0;
            i6 = 0;
        } else {
            if (this.mShouldReverseLayout == (c2 < i4)) {
                i5 = this.mPrimaryOrientation.o();
                i6 = 0;
            } else {
                i6 = this.mPrimaryOrientation.o();
                i5 = 0;
            }
        }
        if (getClipToPadding()) {
            this.mLayoutState.f7950f = this.mPrimaryOrientation.n() - i6;
            this.mLayoutState.f7951g = this.mPrimaryOrientation.i() + i5;
        } else {
            this.mLayoutState.f7951g = this.mPrimaryOrientation.h() + i5;
            this.mLayoutState.f7950f = -i6;
        }
        k kVar2 = this.mLayoutState;
        kVar2.f7952h = false;
        kVar2.a = true;
        if (this.mPrimaryOrientation.l() == 0 && this.mPrimaryOrientation.h() == 0) {
            z4 = true;
        }
        kVar2.f7953i = z4;
    }

    private void R(c cVar, int i4, int i5) {
        int o2 = cVar.o();
        if (i4 == -1) {
            if (cVar.t() + o2 <= i5) {
                this.mRemainingSpans.set(cVar.f7802e, false);
            }
        } else if (cVar.p() - o2 >= i5) {
            this.mRemainingSpans.set(cVar.f7802e, false);
        }
    }

    private int S(int i4, int i5, int i6) {
        if (i5 == 0 && i6 == 0) {
            return i4;
        }
        int mode = View.MeasureSpec.getMode(i4);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i4) - i5) - i6), mode) : i4;
    }

    private void g(View view) {
        for (int i4 = this.mSpanCount - 1; i4 >= 0; i4--) {
            this.mSpans[i4].a(view);
        }
    }

    private void h(b bVar) {
        SavedState savedState = this.mPendingSavedState;
        int i4 = savedState.f7784d;
        if (i4 > 0) {
            if (i4 == this.mSpanCount) {
                for (int i5 = 0; i5 < this.mSpanCount; i5++) {
                    this.mSpans[i5].e();
                    SavedState savedState2 = this.mPendingSavedState;
                    int i6 = savedState2.f7785e[i5];
                    if (i6 != Integer.MIN_VALUE) {
                        i6 += savedState2.f7790j ? this.mPrimaryOrientation.i() : this.mPrimaryOrientation.n();
                    }
                    this.mSpans[i5].A(i6);
                }
            } else {
                savedState.d();
                SavedState savedState3 = this.mPendingSavedState;
                savedState3.f7782b = savedState3.f7783c;
            }
        }
        SavedState savedState4 = this.mPendingSavedState;
        this.mLastLayoutRTL = savedState4.f7791k;
        setReverseLayout(savedState4.f7789i);
        M();
        SavedState savedState5 = this.mPendingSavedState;
        int i7 = savedState5.f7782b;
        if (i7 != -1) {
            this.mPendingScrollPosition = i7;
            bVar.f7794c = savedState5.f7790j;
        } else {
            bVar.f7794c = this.mShouldReverseLayout;
        }
        if (savedState5.f7786f > 1) {
            LazySpanLookup lazySpanLookup = this.mLazySpanLookup;
            lazySpanLookup.a = savedState5.f7787g;
            lazySpanLookup.f7777b = savedState5.f7788h;
        }
    }

    private void i(View view, LayoutParams layoutParams, k kVar) {
        if (kVar.f7949e == 1) {
            if (layoutParams.f7776f) {
                g(view);
                return;
            } else {
                layoutParams.f7775e.a(view);
                return;
            }
        }
        if (layoutParams.f7776f) {
            H(view);
        } else {
            layoutParams.f7775e.z(view);
        }
    }

    private int j(int i4) {
        if (getChildCount() == 0) {
            return this.mShouldReverseLayout ? 1 : -1;
        }
        return (i4 < getFirstChildPosition()) != this.mShouldReverseLayout ? -1 : 1;
    }

    private boolean k(c cVar) {
        if (this.mShouldReverseLayout) {
            if (cVar.p() < this.mPrimaryOrientation.i()) {
                ArrayList arrayList = cVar.a;
                return !cVar.s((View) arrayList.get(arrayList.size() - 1)).f7776f;
            }
        } else if (cVar.t() > this.mPrimaryOrientation.n()) {
            return !cVar.s((View) cVar.a.get(0)).f7776f;
        }
        return false;
    }

    private int l(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return s.a(xVar, this.mPrimaryOrientation, findFirstVisibleItemClosestToStart(!this.mSmoothScrollbarEnabled), findFirstVisibleItemClosestToEnd(!this.mSmoothScrollbarEnabled), this, this.mSmoothScrollbarEnabled);
    }

    private int m(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return s.b(xVar, this.mPrimaryOrientation, findFirstVisibleItemClosestToStart(!this.mSmoothScrollbarEnabled), findFirstVisibleItemClosestToEnd(!this.mSmoothScrollbarEnabled), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int n(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return s.c(xVar, this.mPrimaryOrientation, findFirstVisibleItemClosestToStart(!this.mSmoothScrollbarEnabled), findFirstVisibleItemClosestToEnd(!this.mSmoothScrollbarEnabled), this, this.mSmoothScrollbarEnabled);
    }

    private int o(int i4) {
        if (i4 == 1) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i4 == 2) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i4 == 17) {
            if (this.mOrientation == 0) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 == 33) {
            if (this.mOrientation == 1) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 == 66) {
            if (this.mOrientation == 0) {
                return 1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 == 130 && this.mOrientation == 1) {
            return 1;
        }
        return RecyclerView.UNDEFINED_DURATION;
    }

    private LazySpanLookup.FullSpanItem p(int i4) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f7780d = new int[this.mSpanCount];
        for (int i5 = 0; i5 < this.mSpanCount; i5++) {
            fullSpanItem.f7780d[i5] = i4 - this.mSpans[i5].q(i4);
        }
        return fullSpanItem;
    }

    private LazySpanLookup.FullSpanItem q(int i4) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f7780d = new int[this.mSpanCount];
        for (int i5 = 0; i5 < this.mSpanCount; i5++) {
            fullSpanItem.f7780d[i5] = this.mSpans[i5].u(i4) - i4;
        }
        return fullSpanItem;
    }

    private void r() {
        this.mPrimaryOrientation = p.b(this, this.mOrientation);
        this.mSecondaryOrientation = p.b(this, 1 - this.mOrientation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r9v7 */
    private int s(RecyclerView.t tVar, k kVar, RecyclerView.x xVar) {
        c cVar;
        int e4;
        int i4;
        int i5;
        int e5;
        boolean z4;
        ?? r9 = 0;
        this.mRemainingSpans.set(0, this.mSpanCount, true);
        int i6 = this.mLayoutState.f7953i ? kVar.f7949e == 1 ? Integer.MAX_VALUE : RecyclerView.UNDEFINED_DURATION : kVar.f7949e == 1 ? kVar.f7951g + kVar.f7946b : kVar.f7950f - kVar.f7946b;
        O(kVar.f7949e, i6);
        int i7 = this.mShouldReverseLayout ? this.mPrimaryOrientation.i() : this.mPrimaryOrientation.n();
        boolean z5 = false;
        while (kVar.a(xVar) && (this.mLayoutState.f7953i || !this.mRemainingSpans.isEmpty())) {
            View b2 = kVar.b(tVar);
            LayoutParams layoutParams = (LayoutParams) b2.getLayoutParams();
            int a3 = layoutParams.a();
            int g4 = this.mLazySpanLookup.g(a3);
            boolean z6 = g4 == -1 ? true : r9;
            if (z6) {
                cVar = layoutParams.f7776f ? this.mSpans[r9] : B(kVar);
                this.mLazySpanLookup.n(a3, cVar);
            } else {
                cVar = this.mSpans[g4];
            }
            c cVar2 = cVar;
            layoutParams.f7775e = cVar2;
            if (kVar.f7949e == 1) {
                addView(b2);
            } else {
                addView(b2, r9);
            }
            E(b2, layoutParams, r9);
            if (kVar.f7949e == 1) {
                int x4 = layoutParams.f7776f ? x(i7) : cVar2.q(i7);
                int e6 = this.mPrimaryOrientation.e(b2) + x4;
                if (z6 && layoutParams.f7776f) {
                    LazySpanLookup.FullSpanItem p4 = p(x4);
                    p4.f7779c = -1;
                    p4.f7778b = a3;
                    this.mLazySpanLookup.a(p4);
                }
                i4 = e6;
                e4 = x4;
            } else {
                int A = layoutParams.f7776f ? A(i7) : cVar2.u(i7);
                e4 = A - this.mPrimaryOrientation.e(b2);
                if (z6 && layoutParams.f7776f) {
                    LazySpanLookup.FullSpanItem q4 = q(A);
                    q4.f7779c = 1;
                    q4.f7778b = a3;
                    this.mLazySpanLookup.a(q4);
                }
                i4 = A;
            }
            if (layoutParams.f7776f && kVar.f7948d == -1) {
                if (z6) {
                    this.mLaidOutInvalidFullSpan = true;
                } else {
                    if (!(kVar.f7949e == 1 ? areAllEndsEqual() : areAllStartsEqual())) {
                        LazySpanLookup.FullSpanItem f4 = this.mLazySpanLookup.f(a3);
                        if (f4 != null) {
                            f4.f7781e = true;
                        }
                        this.mLaidOutInvalidFullSpan = true;
                    }
                }
            }
            i(b2, layoutParams, kVar);
            if (isLayoutRTL() && this.mOrientation == 1) {
                int i8 = layoutParams.f7776f ? this.mSecondaryOrientation.i() : this.mSecondaryOrientation.i() - (((this.mSpanCount - 1) - cVar2.f7802e) * this.mSizePerSpan);
                e5 = i8;
                i5 = i8 - this.mSecondaryOrientation.e(b2);
            } else {
                int n4 = layoutParams.f7776f ? this.mSecondaryOrientation.n() : (cVar2.f7802e * this.mSizePerSpan) + this.mSecondaryOrientation.n();
                i5 = n4;
                e5 = this.mSecondaryOrientation.e(b2) + n4;
            }
            if (this.mOrientation == 1) {
                layoutDecoratedWithMargins(b2, i5, e4, e5, i4);
            } else {
                layoutDecoratedWithMargins(b2, e4, i5, i4, e5);
            }
            if (layoutParams.f7776f) {
                O(this.mLayoutState.f7949e, i6);
            } else {
                R(cVar2, this.mLayoutState.f7949e, i6);
            }
            I(tVar, this.mLayoutState);
            if (this.mLayoutState.f7952h && b2.hasFocusable()) {
                if (layoutParams.f7776f) {
                    this.mRemainingSpans.clear();
                } else {
                    z4 = false;
                    this.mRemainingSpans.set(cVar2.f7802e, false);
                    r9 = z4;
                    z5 = true;
                }
            }
            z4 = false;
            r9 = z4;
            z5 = true;
        }
        int i9 = r9;
        if (!z5) {
            I(tVar, this.mLayoutState);
        }
        int n5 = this.mLayoutState.f7949e == -1 ? this.mPrimaryOrientation.n() - A(this.mPrimaryOrientation.n()) : x(this.mPrimaryOrientation.i()) - this.mPrimaryOrientation.i();
        return n5 > 0 ? Math.min(kVar.f7946b, n5) : i9;
    }

    private int t(int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            int position = getPosition(getChildAt(i5));
            if (position >= 0 && position < i4) {
                return position;
            }
        }
        return 0;
    }

    private int u(int i4) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i4) {
                return position;
            }
        }
        return 0;
    }

    private void v(RecyclerView.t tVar, RecyclerView.x xVar, boolean z4) {
        int i4;
        int x4 = x(RecyclerView.UNDEFINED_DURATION);
        if (x4 != Integer.MIN_VALUE && (i4 = this.mPrimaryOrientation.i() - x4) > 0) {
            int i5 = i4 - (-scrollBy(-i4, tVar, xVar));
            if (!z4 || i5 <= 0) {
                return;
            }
            this.mPrimaryOrientation.s(i5);
        }
    }

    private void w(RecyclerView.t tVar, RecyclerView.x xVar, boolean z4) {
        int n4;
        int A = A(Integer.MAX_VALUE);
        if (A != Integer.MAX_VALUE && (n4 = A - this.mPrimaryOrientation.n()) > 0) {
            int scrollBy = n4 - scrollBy(n4, tVar, xVar);
            if (!z4 || scrollBy <= 0) {
                return;
            }
            this.mPrimaryOrientation.s(-scrollBy);
        }
    }

    private int x(int i4) {
        int q4 = this.mSpans[0].q(i4);
        for (int i5 = 1; i5 < this.mSpanCount; i5++) {
            int q5 = this.mSpans[i5].q(i4);
            if (q5 > q4) {
                q4 = q5;
            }
        }
        return q4;
    }

    private int y(int i4) {
        int u2 = this.mSpans[0].u(i4);
        for (int i5 = 1; i5 < this.mSpanCount; i5++) {
            int u4 = this.mSpans[i5].u(i4);
            if (u4 > u2) {
                u2 = u4;
            }
        }
        return u2;
    }

    private int z(int i4) {
        int q4 = this.mSpans[0].q(i4);
        for (int i5 = 1; i5 < this.mSpanCount; i5++) {
            int q5 = this.mSpans[i5].q(i4);
            if (q5 < q4) {
                q4 = q5;
            }
        }
        return q4;
    }

    boolean areAllEndsEqual() {
        int q4 = this.mSpans[0].q(RecyclerView.UNDEFINED_DURATION);
        for (int i4 = 1; i4 < this.mSpanCount; i4++) {
            if (this.mSpans[i4].q(RecyclerView.UNDEFINED_DURATION) != q4) {
                return false;
            }
        }
        return true;
    }

    boolean areAllStartsEqual() {
        int u2 = this.mSpans[0].u(RecyclerView.UNDEFINED_DURATION);
        for (int i4 = 1; i4 < this.mSpanCount; i4++) {
            if (this.mSpans[i4].u(RecyclerView.UNDEFINED_DURATION) != u2) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    boolean checkForGaps() {
        int firstChildPosition;
        int lastChildPosition;
        if (getChildCount() == 0 || this.mGapStrategy == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.mShouldReverseLayout) {
            firstChildPosition = getLastChildPosition();
            lastChildPosition = getFirstChildPosition();
        } else {
            firstChildPosition = getFirstChildPosition();
            lastChildPosition = getLastChildPosition();
        }
        if (firstChildPosition == 0 && hasGapsToFix() != null) {
            this.mLazySpanLookup.b();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.mLaidOutInvalidFullSpan) {
            return false;
        }
        int i4 = this.mShouldReverseLayout ? -1 : 1;
        int i5 = lastChildPosition + 1;
        LazySpanLookup.FullSpanItem e4 = this.mLazySpanLookup.e(firstChildPosition, i5, i4, true);
        if (e4 == null) {
            this.mLaidOutInvalidFullSpan = false;
            this.mLazySpanLookup.d(i5);
            return false;
        }
        LazySpanLookup.FullSpanItem e5 = this.mLazySpanLookup.e(firstChildPosition, e4.f7778b, i4 * (-1), true);
        if (e5 == null) {
            this.mLazySpanLookup.d(e4.f7778b);
        } else {
            this.mLazySpanLookup.d(e5.f7778b + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void collectAdjacentPrefetchPositions(int i4, int i5, RecyclerView.x xVar, RecyclerView.o.c cVar) {
        int q4;
        int i6;
        if (this.mOrientation != 0) {
            i4 = i5;
        }
        if (getChildCount() == 0 || i4 == 0) {
            return;
        }
        prepareLayoutStateForDelta(i4, xVar);
        int[] iArr = this.mPrefetchDistances;
        if (iArr == null || iArr.length < this.mSpanCount) {
            this.mPrefetchDistances = new int[this.mSpanCount];
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.mSpanCount; i8++) {
            k kVar = this.mLayoutState;
            if (kVar.f7948d == -1) {
                q4 = kVar.f7950f;
                i6 = this.mSpans[i8].u(q4);
            } else {
                q4 = this.mSpans[i8].q(kVar.f7951g);
                i6 = this.mLayoutState.f7951g;
            }
            int i9 = q4 - i6;
            if (i9 >= 0) {
                this.mPrefetchDistances[i7] = i9;
                i7++;
            }
        }
        Arrays.sort(this.mPrefetchDistances, 0, i7);
        for (int i10 = 0; i10 < i7 && this.mLayoutState.a(xVar); i10++) {
            cVar.a(this.mLayoutState.f7947c, this.mPrefetchDistances[i10]);
            k kVar2 = this.mLayoutState;
            kVar2.f7947c += kVar2.f7948d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollExtent(RecyclerView.x xVar) {
        return l(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollOffset(RecyclerView.x xVar) {
        return m(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollRange(RecyclerView.x xVar) {
        return n(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public PointF computeScrollVectorForPosition(int i4) {
        int j2 = j(i4);
        PointF pointF = new PointF();
        if (j2 == 0) {
            return null;
        }
        if (this.mOrientation == 0) {
            pointF.x = j2;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = j2;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollExtent(RecyclerView.x xVar) {
        return l(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollOffset(RecyclerView.x xVar) {
        return m(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollRange(RecyclerView.x xVar) {
        return n(xVar);
    }

    public int[] findFirstCompletelyVisibleItemPositions(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.mSpanCount];
        } else if (iArr.length < this.mSpanCount) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.mSpanCount + ", array size:" + iArr.length);
        }
        for (int i4 = 0; i4 < this.mSpanCount; i4++) {
            iArr[i4] = this.mSpans[i4].f();
        }
        return iArr;
    }

    View findFirstVisibleItemClosestToEnd(boolean z4) {
        int n4 = this.mPrimaryOrientation.n();
        int i4 = this.mPrimaryOrientation.i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int g4 = this.mPrimaryOrientation.g(childAt);
            int d3 = this.mPrimaryOrientation.d(childAt);
            if (d3 > n4 && g4 < i4) {
                if (d3 <= i4 || !z4) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    View findFirstVisibleItemClosestToStart(boolean z4) {
        int n4 = this.mPrimaryOrientation.n();
        int i4 = this.mPrimaryOrientation.i();
        int childCount = getChildCount();
        View view = null;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int g4 = this.mPrimaryOrientation.g(childAt);
            if (this.mPrimaryOrientation.d(childAt) > n4 && g4 < i4) {
                if (g4 >= n4 || !z4) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    int findFirstVisibleItemPositionInt() {
        View findFirstVisibleItemClosestToEnd = this.mShouldReverseLayout ? findFirstVisibleItemClosestToEnd(true) : findFirstVisibleItemClosestToStart(true);
        if (findFirstVisibleItemClosestToEnd == null) {
            return -1;
        }
        return getPosition(findFirstVisibleItemClosestToEnd);
    }

    public int[] findFirstVisibleItemPositions(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.mSpanCount];
        } else if (iArr.length < this.mSpanCount) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.mSpanCount + ", array size:" + iArr.length);
        }
        for (int i4 = 0; i4 < this.mSpanCount; i4++) {
            iArr[i4] = this.mSpans[i4].h();
        }
        return iArr;
    }

    public int[] findLastCompletelyVisibleItemPositions(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.mSpanCount];
        } else if (iArr.length < this.mSpanCount) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.mSpanCount + ", array size:" + iArr.length);
        }
        for (int i4 = 0; i4 < this.mSpanCount; i4++) {
            iArr[i4] = this.mSpans[i4].i();
        }
        return iArr;
    }

    public int[] findLastVisibleItemPositions(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.mSpanCount];
        } else if (iArr.length < this.mSpanCount) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.mSpanCount + ", array size:" + iArr.length);
        }
        for (int i4 = 0; i4 < this.mSpanCount; i4++) {
            iArr[i4] = this.mSpans[i4].k();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    int getFirstChildPosition() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    int getLastChildPosition() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getSpanCount() {
        return this.mSpanCount;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    android.view.View hasGapsToFix() {
        /*
            r12 = this;
            int r0 = r12.getChildCount()
            int r1 = r0 + (-1)
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.mSpanCount
            r2.<init>(r3)
            int r3 = r12.mSpanCount
            r4 = 0
            r5 = 1
            r2.set(r4, r3, r5)
            int r3 = r12.mOrientation
            r6 = -1
            if (r3 != r5) goto L21
            boolean r3 = r12.isLayoutRTL()
            if (r3 == 0) goto L21
            r3 = r5
            goto L22
        L21:
            r3 = r6
        L22:
            boolean r7 = r12.mShouldReverseLayout
            if (r7 == 0) goto L28
            r0 = r6
            goto L29
        L28:
            r1 = r4
        L29:
            if (r1 >= r0) goto L2c
            r6 = r5
        L2c:
            if (r1 == r0) goto La4
            android.view.View r7 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r8.f7775e
            int r9 = r9.f7802e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L52
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r8.f7775e
            boolean r9 = r12.k(r9)
            if (r9 == 0) goto L4b
            return r7
        L4b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r8.f7775e
            int r9 = r9.f7802e
            r2.clear(r9)
        L52:
            boolean r9 = r8.f7776f
            if (r9 == 0) goto L57
            goto La2
        L57:
            int r9 = r1 + r6
            if (r9 == r0) goto La2
            android.view.View r9 = r12.getChildAt(r9)
            boolean r10 = r12.mShouldReverseLayout
            if (r10 == 0) goto L75
            androidx.recyclerview.widget.p r10 = r12.mPrimaryOrientation
            int r10 = r10.d(r7)
            androidx.recyclerview.widget.p r11 = r12.mPrimaryOrientation
            int r11 = r11.d(r9)
            if (r10 >= r11) goto L72
            return r7
        L72:
            if (r10 != r11) goto La2
            goto L86
        L75:
            androidx.recyclerview.widget.p r10 = r12.mPrimaryOrientation
            int r10 = r10.g(r7)
            androidx.recyclerview.widget.p r11 = r12.mPrimaryOrientation
            int r11 = r11.g(r9)
            if (r10 <= r11) goto L84
            return r7
        L84:
            if (r10 != r11) goto La2
        L86:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = r8.f7775e
            int r8 = r8.f7802e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r9.f7775e
            int r9 = r9.f7802e
            int r8 = r8 - r9
            if (r8 >= 0) goto L99
            r8 = r5
            goto L9a
        L99:
            r8 = r4
        L9a:
            if (r3 >= 0) goto L9e
            r9 = r5
            goto L9f
        L9e:
            r9 = r4
        L9f:
            if (r8 == r9) goto La2
            return r7
        La2:
            int r1 = r1 + r6
            goto L2c
        La4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.hasGapsToFix():android.view.View");
    }

    public void invalidateSpanAssignments() {
        this.mLazySpanLookup.b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean isAutoMeasureEnabled() {
        return this.mGapStrategy != 0;
    }

    boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void offsetChildrenHorizontal(int i4) {
        super.offsetChildrenHorizontal(i4);
        for (int i5 = 0; i5 < this.mSpanCount; i5++) {
            this.mSpans[i5].w(i4);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void offsetChildrenVertical(int i4) {
        super.offsetChildrenVertical(i4);
        for (int i5 = 0; i5 < this.mSpanCount; i5++) {
            this.mSpans[i5].w(i4);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        this.mLazySpanLookup.b();
        for (int i4 = 0; i4 < this.mSpanCount; i4++) {
            this.mSpans[i4].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.t tVar) {
        super.onDetachedFromWindow(recyclerView, tVar);
        removeCallbacks(this.mCheckForGapsRunnable);
        for (int i4 = 0; i4 < this.mSpanCount; i4++) {
            this.mSpans[i4].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View onFocusSearchFailed(View view, int i4, RecyclerView.t tVar, RecyclerView.x xVar) {
        View findContainingItemView;
        View r4;
        if (getChildCount() == 0 || (findContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        M();
        int o2 = o(i4);
        if (o2 == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) findContainingItemView.getLayoutParams();
        boolean z4 = layoutParams.f7776f;
        c cVar = layoutParams.f7775e;
        int lastChildPosition = o2 == 1 ? getLastChildPosition() : getFirstChildPosition();
        Q(lastChildPosition, xVar);
        N(o2);
        k kVar = this.mLayoutState;
        kVar.f7947c = kVar.f7948d + lastChildPosition;
        kVar.f7946b = (int) (this.mPrimaryOrientation.o() * 0.33333334f);
        k kVar2 = this.mLayoutState;
        kVar2.f7952h = true;
        kVar2.a = false;
        s(tVar, kVar2, xVar);
        this.mLastLayoutFromEnd = this.mShouldReverseLayout;
        if (!z4 && (r4 = cVar.r(lastChildPosition, o2)) != null && r4 != findContainingItemView) {
            return r4;
        }
        if (G(o2)) {
            for (int i5 = this.mSpanCount - 1; i5 >= 0; i5--) {
                View r5 = this.mSpans[i5].r(lastChildPosition, o2);
                if (r5 != null && r5 != findContainingItemView) {
                    return r5;
                }
            }
        } else {
            for (int i6 = 0; i6 < this.mSpanCount; i6++) {
                View r6 = this.mSpans[i6].r(lastChildPosition, o2);
                if (r6 != null && r6 != findContainingItemView) {
                    return r6;
                }
            }
        }
        boolean z5 = (this.mReverseLayout ^ true) == (o2 == -1);
        if (!z4) {
            View findViewByPosition = findViewByPosition(z5 ? cVar.g() : cVar.j());
            if (findViewByPosition != null && findViewByPosition != findContainingItemView) {
                return findViewByPosition;
            }
        }
        if (G(o2)) {
            for (int i7 = this.mSpanCount - 1; i7 >= 0; i7--) {
                if (i7 != cVar.f7802e) {
                    View findViewByPosition2 = findViewByPosition(z5 ? this.mSpans[i7].g() : this.mSpans[i7].j());
                    if (findViewByPosition2 != null && findViewByPosition2 != findContainingItemView) {
                        return findViewByPosition2;
                    }
                }
            }
        } else {
            for (int i8 = 0; i8 < this.mSpanCount; i8++) {
                View findViewByPosition3 = findViewByPosition(z5 ? this.mSpans[i8].g() : this.mSpans[i8].j());
                if (findViewByPosition3 != null && findViewByPosition3 != findContainingItemView) {
                    return findViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View findFirstVisibleItemClosestToStart = findFirstVisibleItemClosestToStart(false);
            View findFirstVisibleItemClosestToEnd = findFirstVisibleItemClosestToEnd(false);
            if (findFirstVisibleItemClosestToStart == null || findFirstVisibleItemClosestToEnd == null) {
                return;
            }
            int position = getPosition(findFirstVisibleItemClosestToStart);
            int position2 = getPosition(findFirstVisibleItemClosestToEnd);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsAdded(RecyclerView recyclerView, int i4, int i5) {
        C(i4, i5, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsChanged(RecyclerView recyclerView) {
        this.mLazySpanLookup.b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsMoved(RecyclerView recyclerView, int i4, int i5, int i6) {
        C(i4, i5, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsRemoved(RecyclerView recyclerView, int i4, int i5) {
        C(i4, i5, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsUpdated(RecyclerView recyclerView, int i4, int i5, Object obj) {
        C(i4, i5, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutChildren(RecyclerView.t tVar, RecyclerView.x xVar) {
        F(tVar, xVar, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = RecyclerView.UNDEFINED_DURATION;
        this.mPendingSavedState = null;
        this.mAnchorInfo.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.c();
                this.mPendingSavedState.d();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable onSaveInstanceState() {
        int u2;
        int n4;
        int[] iArr;
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        savedState.f7789i = this.mReverseLayout;
        savedState.f7790j = this.mLastLayoutFromEnd;
        savedState.f7791k = this.mLastLayoutRTL;
        LazySpanLookup lazySpanLookup = this.mLazySpanLookup;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.a) == null) {
            savedState.f7786f = 0;
        } else {
            savedState.f7787g = iArr;
            savedState.f7786f = iArr.length;
            savedState.f7788h = lazySpanLookup.f7777b;
        }
        if (getChildCount() > 0) {
            savedState.f7782b = this.mLastLayoutFromEnd ? getLastChildPosition() : getFirstChildPosition();
            savedState.f7783c = findFirstVisibleItemPositionInt();
            int i4 = this.mSpanCount;
            savedState.f7784d = i4;
            savedState.f7785e = new int[i4];
            for (int i5 = 0; i5 < this.mSpanCount; i5++) {
                if (this.mLastLayoutFromEnd) {
                    u2 = this.mSpans[i5].q(RecyclerView.UNDEFINED_DURATION);
                    if (u2 != Integer.MIN_VALUE) {
                        n4 = this.mPrimaryOrientation.i();
                        u2 -= n4;
                        savedState.f7785e[i5] = u2;
                    } else {
                        savedState.f7785e[i5] = u2;
                    }
                } else {
                    u2 = this.mSpans[i5].u(RecyclerView.UNDEFINED_DURATION);
                    if (u2 != Integer.MIN_VALUE) {
                        n4 = this.mPrimaryOrientation.n();
                        u2 -= n4;
                        savedState.f7785e[i5] = u2;
                    } else {
                        savedState.f7785e[i5] = u2;
                    }
                }
            }
        } else {
            savedState.f7782b = -1;
            savedState.f7783c = -1;
            savedState.f7784d = 0;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onScrollStateChanged(int i4) {
        if (i4 == 0) {
            checkForGaps();
        }
    }

    void prepareLayoutStateForDelta(int i4, RecyclerView.x xVar) {
        int firstChildPosition;
        int i5;
        if (i4 > 0) {
            firstChildPosition = getLastChildPosition();
            i5 = 1;
        } else {
            firstChildPosition = getFirstChildPosition();
            i5 = -1;
        }
        this.mLayoutState.a = true;
        Q(firstChildPosition, xVar);
        N(i5);
        k kVar = this.mLayoutState;
        kVar.f7947c = firstChildPosition + kVar.f7948d;
        kVar.f7946b = Math.abs(i4);
    }

    int scrollBy(int i4, RecyclerView.t tVar, RecyclerView.x xVar) {
        if (getChildCount() == 0 || i4 == 0) {
            return 0;
        }
        prepareLayoutStateForDelta(i4, xVar);
        int s4 = s(tVar, this.mLayoutState, xVar);
        if (this.mLayoutState.f7946b >= s4) {
            i4 = i4 < 0 ? -s4 : s4;
        }
        this.mPrimaryOrientation.s(-i4);
        this.mLastLayoutFromEnd = this.mShouldReverseLayout;
        k kVar = this.mLayoutState;
        kVar.f7946b = 0;
        I(tVar, kVar);
        return i4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int scrollHorizontallyBy(int i4, RecyclerView.t tVar, RecyclerView.x xVar) {
        return scrollBy(i4, tVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void scrollToPosition(int i4) {
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.f7782b != i4) {
            savedState.c();
        }
        this.mPendingScrollPosition = i4;
        this.mPendingScrollPositionOffset = RecyclerView.UNDEFINED_DURATION;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int scrollVerticallyBy(int i4, RecyclerView.t tVar, RecyclerView.x xVar) {
        return scrollBy(i4, tVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void setMeasuredDimension(Rect rect, int i4, int i5) {
        int chooseSize;
        int chooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            chooseSize2 = RecyclerView.o.chooseSize(i5, rect.height() + paddingTop, getMinimumHeight());
            chooseSize = RecyclerView.o.chooseSize(i4, (this.mSizePerSpan * this.mSpanCount) + paddingLeft, getMinimumWidth());
        } else {
            chooseSize = RecyclerView.o.chooseSize(i4, rect.width() + paddingLeft, getMinimumWidth());
            chooseSize2 = RecyclerView.o.chooseSize(i5, (this.mSizePerSpan * this.mSpanCount) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(chooseSize, chooseSize2);
    }

    public void setOrientation(int i4) {
        if (i4 != 0 && i4 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i4 == this.mOrientation) {
            return;
        }
        this.mOrientation = i4;
        p pVar = this.mPrimaryOrientation;
        this.mPrimaryOrientation = this.mSecondaryOrientation;
        this.mSecondaryOrientation = pVar;
        requestLayout();
    }

    public void setReverseLayout(boolean z4) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.f7789i != z4) {
            savedState.f7789i = z4;
        }
        this.mReverseLayout = z4;
        requestLayout();
    }

    public void setSpanCount(int i4) {
        assertNotInLayoutOrScroll(null);
        if (i4 != this.mSpanCount) {
            invalidateSpanAssignments();
            this.mSpanCount = i4;
            this.mRemainingSpans = new BitSet(this.mSpanCount);
            this.mSpans = new c[this.mSpanCount];
            for (int i5 = 0; i5 < this.mSpanCount; i5++) {
                this.mSpans[i5] = new c(i5);
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i4) {
        l lVar = new l(recyclerView.getContext());
        lVar.setTargetPosition(i4);
        startSmoothScroll(lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null;
    }

    boolean updateAnchorFromPendingData(RecyclerView.x xVar, b bVar) {
        int i4;
        if (!xVar.e() && (i4 = this.mPendingScrollPosition) != -1) {
            if (i4 >= 0 && i4 < xVar.b()) {
                SavedState savedState = this.mPendingSavedState;
                if (savedState == null || savedState.f7782b == -1 || savedState.f7784d < 1) {
                    View findViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                    if (findViewByPosition != null) {
                        bVar.a = this.mShouldReverseLayout ? getLastChildPosition() : getFirstChildPosition();
                        if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) {
                            if (bVar.f7794c) {
                                bVar.f7793b = (this.mPrimaryOrientation.i() - this.mPendingScrollPositionOffset) - this.mPrimaryOrientation.d(findViewByPosition);
                            } else {
                                bVar.f7793b = (this.mPrimaryOrientation.n() + this.mPendingScrollPositionOffset) - this.mPrimaryOrientation.g(findViewByPosition);
                            }
                            return true;
                        }
                        if (this.mPrimaryOrientation.e(findViewByPosition) > this.mPrimaryOrientation.o()) {
                            bVar.f7793b = bVar.f7794c ? this.mPrimaryOrientation.i() : this.mPrimaryOrientation.n();
                            return true;
                        }
                        int g4 = this.mPrimaryOrientation.g(findViewByPosition) - this.mPrimaryOrientation.n();
                        if (g4 < 0) {
                            bVar.f7793b = -g4;
                            return true;
                        }
                        int i5 = this.mPrimaryOrientation.i() - this.mPrimaryOrientation.d(findViewByPosition);
                        if (i5 < 0) {
                            bVar.f7793b = i5;
                            return true;
                        }
                        bVar.f7793b = RecyclerView.UNDEFINED_DURATION;
                    } else {
                        int i6 = this.mPendingScrollPosition;
                        bVar.a = i6;
                        int i7 = this.mPendingScrollPositionOffset;
                        if (i7 == Integer.MIN_VALUE) {
                            bVar.f7794c = j(i6) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i7);
                        }
                        bVar.f7795d = true;
                    }
                } else {
                    bVar.f7793b = RecyclerView.UNDEFINED_DURATION;
                    bVar.a = this.mPendingScrollPosition;
                }
                return true;
            }
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = RecyclerView.UNDEFINED_DURATION;
        }
        return false;
    }

    void updateAnchorInfoForLayout(RecyclerView.x xVar, b bVar) {
        if (updateAnchorFromPendingData(xVar, bVar) || P(xVar, bVar)) {
            return;
        }
        bVar.a();
        bVar.a = 0;
    }

    void updateMeasureSpecs(int i4) {
        this.mSizePerSpan = i4 / this.mSpanCount;
        this.mFullSizeSpec = View.MeasureSpec.makeMeasureSpec(i4, this.mSecondaryOrientation.l());
    }
}
