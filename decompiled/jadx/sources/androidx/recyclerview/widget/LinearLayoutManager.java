package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.badlogic.gdx.graphics.GL31;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.o implements RecyclerView.w.b {
    int a;

    /* renamed from: b, reason: collision with root package name */
    private c f7678b;

    /* renamed from: c, reason: collision with root package name */
    p f7679c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7680d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7681e;

    /* renamed from: f, reason: collision with root package name */
    boolean f7682f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7683g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7684h;

    /* renamed from: i, reason: collision with root package name */
    int f7685i;

    /* renamed from: j, reason: collision with root package name */
    int f7686j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7687k;

    /* renamed from: l, reason: collision with root package name */
    SavedState f7688l;

    /* renamed from: m, reason: collision with root package name */
    final a f7689m;

    /* renamed from: n, reason: collision with root package name */
    private final b f7690n;

    /* renamed from: o, reason: collision with root package name */
    private int f7691o;

    /* renamed from: p, reason: collision with root package name */
    private int[] f7692p;

    @SuppressLint({"\u0002"})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        int f7693b;

        /* renamed from: c, reason: collision with root package name */
        int f7694c;

        /* renamed from: d, reason: collision with root package name */
        boolean f7695d;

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
            this.f7693b = parcel.readInt();
            this.f7694c = parcel.readInt();
            this.f7695d = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.f7693b = savedState.f7693b;
            this.f7694c = savedState.f7694c;
            this.f7695d = savedState.f7695d;
        }

        boolean c() {
            return this.f7693b >= 0;
        }

        void d() {
            this.f7693b = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            parcel.writeInt(this.f7693b);
            parcel.writeInt(this.f7694c);
            parcel.writeInt(this.f7695d ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        p a;

        /* renamed from: b, reason: collision with root package name */
        int f7696b;

        /* renamed from: c, reason: collision with root package name */
        int f7697c;

        /* renamed from: d, reason: collision with root package name */
        boolean f7698d;

        /* renamed from: e, reason: collision with root package name */
        boolean f7699e;

        a() {
            e();
        }

        void a() {
            this.f7697c = this.f7698d ? this.a.i() : this.a.n();
        }

        public void b(View view, int i4) {
            if (this.f7698d) {
                this.f7697c = this.a.d(view) + this.a.p();
            } else {
                this.f7697c = this.a.g(view);
            }
            this.f7696b = i4;
        }

        public void c(View view, int i4) {
            int p4 = this.a.p();
            if (p4 >= 0) {
                b(view, i4);
                return;
            }
            this.f7696b = i4;
            if (this.f7698d) {
                int i5 = (this.a.i() - p4) - this.a.d(view);
                this.f7697c = this.a.i() - i5;
                if (i5 > 0) {
                    int e4 = this.f7697c - this.a.e(view);
                    int n4 = this.a.n();
                    int min = e4 - (n4 + Math.min(this.a.g(view) - n4, 0));
                    if (min < 0) {
                        this.f7697c += Math.min(i5, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int g4 = this.a.g(view);
            int n5 = g4 - this.a.n();
            this.f7697c = g4;
            if (n5 > 0) {
                int i6 = (this.a.i() - Math.min(0, (this.a.i() - p4) - this.a.d(view))) - (g4 + this.a.e(view));
                if (i6 < 0) {
                    this.f7697c -= Math.min(n5, -i6);
                }
            }
        }

        boolean d(View view, RecyclerView.x xVar) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return !layoutParams.c() && layoutParams.a() >= 0 && layoutParams.a() < xVar.b();
        }

        void e() {
            this.f7696b = -1;
            this.f7697c = RecyclerView.UNDEFINED_DURATION;
            this.f7698d = false;
            this.f7699e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f7696b + ", mCoordinate=" + this.f7697c + ", mLayoutFromEnd=" + this.f7698d + ", mValid=" + this.f7699e + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class b {
        public int a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f7700b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f7701c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f7702d;

        protected b() {
        }

        void a() {
            this.a = 0;
            this.f7700b = false;
            this.f7701c = false;
            this.f7702d = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: b, reason: collision with root package name */
        int f7703b;

        /* renamed from: c, reason: collision with root package name */
        int f7704c;

        /* renamed from: d, reason: collision with root package name */
        int f7705d;

        /* renamed from: e, reason: collision with root package name */
        int f7706e;

        /* renamed from: f, reason: collision with root package name */
        int f7707f;

        /* renamed from: g, reason: collision with root package name */
        int f7708g;

        /* renamed from: k, reason: collision with root package name */
        int f7712k;

        /* renamed from: m, reason: collision with root package name */
        boolean f7714m;
        boolean a = true;

        /* renamed from: h, reason: collision with root package name */
        int f7709h = 0;

        /* renamed from: i, reason: collision with root package name */
        int f7710i = 0;

        /* renamed from: j, reason: collision with root package name */
        boolean f7711j = false;

        /* renamed from: l, reason: collision with root package name */
        List f7713l = null;

        c() {
        }

        private View e() {
            int size = this.f7713l.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((RecyclerView.b0) this.f7713l.get(i4)).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.c() && this.f7705d == layoutParams.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View f4 = f(view);
            if (f4 == null) {
                this.f7705d = -1;
            } else {
                this.f7705d = ((RecyclerView.LayoutParams) f4.getLayoutParams()).a();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean c(RecyclerView.x xVar) {
            int i4 = this.f7705d;
            return i4 >= 0 && i4 < xVar.b();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public View d(RecyclerView.t tVar) {
            if (this.f7713l != null) {
                return e();
            }
            View o2 = tVar.o(this.f7705d);
            this.f7705d += this.f7706e;
            return o2;
        }

        public View f(View view) {
            int a;
            int size = this.f7713l.size();
            View view2 = null;
            int i4 = Integer.MAX_VALUE;
            for (int i5 = 0; i5 < size; i5++) {
                View view3 = ((RecyclerView.b0) this.f7713l.get(i5)).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.c() && (a = (layoutParams.a() - this.f7705d) * this.f7706e) >= 0 && a < i4) {
                    view2 = view3;
                    if (a == 0) {
                        break;
                    }
                    i4 = a;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i4, boolean z4) {
        this.a = 1;
        this.f7681e = false;
        this.f7682f = false;
        this.f7683g = false;
        this.f7684h = true;
        this.f7685i = -1;
        this.f7686j = RecyclerView.UNDEFINED_DURATION;
        this.f7688l = null;
        this.f7689m = new a();
        this.f7690n = new b();
        this.f7691o = 2;
        this.f7692p = new int[2];
        setOrientation(i4);
        setReverseLayout(z4);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        this.a = 1;
        this.f7681e = false;
        this.f7682f = false;
        this.f7683g = false;
        this.f7684h = true;
        this.f7685i = -1;
        this.f7686j = RecyclerView.UNDEFINED_DURATION;
        this.f7688l = null;
        this.f7689m = new a();
        this.f7690n = new b();
        this.f7691o = 2;
        this.f7692p = new int[2];
        RecyclerView.o.d properties = RecyclerView.o.getProperties(context, attributeSet, i4, i5);
        setOrientation(properties.a);
        setReverseLayout(properties.f7741c);
        R(properties.f7742d);
    }

    private View A() {
        return this.f7682f ? v() : q();
    }

    private int C(int i4, RecyclerView.t tVar, RecyclerView.x xVar, boolean z4) {
        int i5;
        int i6 = this.f7679c.i() - i4;
        if (i6 <= 0) {
            return 0;
        }
        int i7 = -scrollBy(-i6, tVar, xVar);
        int i8 = i4 + i7;
        if (!z4 || (i5 = this.f7679c.i() - i8) <= 0) {
            return i7;
        }
        this.f7679c.s(i5);
        return i5 + i7;
    }

    private int D(int i4, RecyclerView.t tVar, RecyclerView.x xVar, boolean z4) {
        int n4;
        int n5 = i4 - this.f7679c.n();
        if (n5 <= 0) {
            return 0;
        }
        int i5 = -scrollBy(n5, tVar, xVar);
        int i6 = i4 + i5;
        if (!z4 || (n4 = i6 - this.f7679c.n()) <= 0) {
            return i5;
        }
        this.f7679c.s(-n4);
        return i5 - n4;
    }

    private View E() {
        return getChildAt(this.f7682f ? 0 : getChildCount() - 1);
    }

    private View F() {
        return getChildAt(this.f7682f ? getChildCount() - 1 : 0);
    }

    private void J(RecyclerView.t tVar, RecyclerView.x xVar, int i4, int i5) {
        if (!xVar.g() || getChildCount() == 0 || xVar.e() || !supportsPredictiveItemAnimations()) {
            return;
        }
        List k4 = tVar.k();
        int size = k4.size();
        int position = getPosition(getChildAt(0));
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            RecyclerView.b0 b0Var = (RecyclerView.b0) k4.get(i8);
            if (!b0Var.isRemoved()) {
                if ((b0Var.getLayoutPosition() < position) != this.f7682f) {
                    i6 += this.f7679c.e(b0Var.itemView);
                } else {
                    i7 += this.f7679c.e(b0Var.itemView);
                }
            }
        }
        this.f7678b.f7713l = k4;
        if (i6 > 0) {
            Y(getPosition(F()), i4);
            c cVar = this.f7678b;
            cVar.f7709h = i6;
            cVar.f7704c = 0;
            cVar.a();
            o(tVar, this.f7678b, xVar, false);
        }
        if (i7 > 0) {
            W(getPosition(E()), i5);
            c cVar2 = this.f7678b;
            cVar2.f7709h = i7;
            cVar2.f7704c = 0;
            cVar2.a();
            o(tVar, this.f7678b, xVar, false);
        }
        this.f7678b.f7713l = null;
    }

    private void L(RecyclerView.t tVar, c cVar) {
        if (!cVar.a || cVar.f7714m) {
            return;
        }
        int i4 = cVar.f7708g;
        int i5 = cVar.f7710i;
        if (cVar.f7707f == -1) {
            N(tVar, i4, i5);
        } else {
            O(tVar, i4, i5);
        }
    }

    private void M(RecyclerView.t tVar, int i4, int i5) {
        if (i4 == i5) {
            return;
        }
        if (i5 <= i4) {
            while (i4 > i5) {
                removeAndRecycleViewAt(i4, tVar);
                i4--;
            }
        } else {
            for (int i6 = i5 - 1; i6 >= i4; i6--) {
                removeAndRecycleViewAt(i6, tVar);
            }
        }
    }

    private void N(RecyclerView.t tVar, int i4, int i5) {
        int childCount = getChildCount();
        if (i4 < 0) {
            return;
        }
        int h4 = (this.f7679c.h() - i4) + i5;
        if (this.f7682f) {
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (this.f7679c.g(childAt) < h4 || this.f7679c.r(childAt) < h4) {
                    M(tVar, 0, i6);
                    return;
                }
            }
            return;
        }
        int i7 = childCount - 1;
        for (int i8 = i7; i8 >= 0; i8--) {
            View childAt2 = getChildAt(i8);
            if (this.f7679c.g(childAt2) < h4 || this.f7679c.r(childAt2) < h4) {
                M(tVar, i7, i8);
                return;
            }
        }
    }

    private void O(RecyclerView.t tVar, int i4, int i5) {
        if (i4 < 0) {
            return;
        }
        int i6 = i4 - i5;
        int childCount = getChildCount();
        if (!this.f7682f) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                if (this.f7679c.d(childAt) > i6 || this.f7679c.q(childAt) > i6) {
                    M(tVar, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = childCount - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View childAt2 = getChildAt(i9);
            if (this.f7679c.d(childAt2) > i6 || this.f7679c.q(childAt2) > i6) {
                M(tVar, i8, i9);
                return;
            }
        }
    }

    private void Q() {
        if (this.a == 1 || !isLayoutRTL()) {
            this.f7682f = this.f7681e;
        } else {
            this.f7682f = !this.f7681e;
        }
    }

    private boolean S(RecyclerView.t tVar, RecyclerView.x xVar, a aVar) {
        View B;
        boolean z4 = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && aVar.d(focusedChild, xVar)) {
            aVar.c(focusedChild, getPosition(focusedChild));
            return true;
        }
        boolean z5 = this.f7680d;
        boolean z6 = this.f7683g;
        if (z5 != z6 || (B = B(tVar, xVar, aVar.f7698d, z6)) == null) {
            return false;
        }
        aVar.b(B, getPosition(B));
        if (!xVar.e() && supportsPredictiveItemAnimations()) {
            int g4 = this.f7679c.g(B);
            int d3 = this.f7679c.d(B);
            int n4 = this.f7679c.n();
            int i4 = this.f7679c.i();
            boolean z7 = d3 <= n4 && g4 < n4;
            if (g4 >= i4 && d3 > i4) {
                z4 = true;
            }
            if (z7 || z4) {
                if (aVar.f7698d) {
                    n4 = i4;
                }
                aVar.f7697c = n4;
            }
        }
        return true;
    }

    private boolean T(RecyclerView.x xVar, a aVar) {
        int i4;
        if (!xVar.e() && (i4 = this.f7685i) != -1) {
            if (i4 >= 0 && i4 < xVar.b()) {
                aVar.f7696b = this.f7685i;
                SavedState savedState = this.f7688l;
                if (savedState != null && savedState.c()) {
                    boolean z4 = this.f7688l.f7695d;
                    aVar.f7698d = z4;
                    if (z4) {
                        aVar.f7697c = this.f7679c.i() - this.f7688l.f7694c;
                    } else {
                        aVar.f7697c = this.f7679c.n() + this.f7688l.f7694c;
                    }
                    return true;
                }
                if (this.f7686j != Integer.MIN_VALUE) {
                    boolean z5 = this.f7682f;
                    aVar.f7698d = z5;
                    if (z5) {
                        aVar.f7697c = this.f7679c.i() - this.f7686j;
                    } else {
                        aVar.f7697c = this.f7679c.n() + this.f7686j;
                    }
                    return true;
                }
                View findViewByPosition = findViewByPosition(this.f7685i);
                if (findViewByPosition == null) {
                    if (getChildCount() > 0) {
                        aVar.f7698d = (this.f7685i < getPosition(getChildAt(0))) == this.f7682f;
                    }
                    aVar.a();
                } else {
                    if (this.f7679c.e(findViewByPosition) > this.f7679c.o()) {
                        aVar.a();
                        return true;
                    }
                    if (this.f7679c.g(findViewByPosition) - this.f7679c.n() < 0) {
                        aVar.f7697c = this.f7679c.n();
                        aVar.f7698d = false;
                        return true;
                    }
                    if (this.f7679c.i() - this.f7679c.d(findViewByPosition) < 0) {
                        aVar.f7697c = this.f7679c.i();
                        aVar.f7698d = true;
                        return true;
                    }
                    aVar.f7697c = aVar.f7698d ? this.f7679c.d(findViewByPosition) + this.f7679c.p() : this.f7679c.g(findViewByPosition);
                }
                return true;
            }
            this.f7685i = -1;
            this.f7686j = RecyclerView.UNDEFINED_DURATION;
        }
        return false;
    }

    private void U(RecyclerView.t tVar, RecyclerView.x xVar, a aVar) {
        if (T(xVar, aVar) || S(tVar, xVar, aVar)) {
            return;
        }
        aVar.a();
        aVar.f7696b = this.f7683g ? xVar.b() - 1 : 0;
    }

    private void V(int i4, int i5, boolean z4, RecyclerView.x xVar) {
        int n4;
        this.f7678b.f7714m = P();
        this.f7678b.f7707f = i4;
        int[] iArr = this.f7692p;
        iArr[0] = 0;
        iArr[1] = 0;
        g(xVar, iArr);
        int max = Math.max(0, this.f7692p[0]);
        int max2 = Math.max(0, this.f7692p[1]);
        boolean z5 = i4 == 1;
        c cVar = this.f7678b;
        int i6 = z5 ? max2 : max;
        cVar.f7709h = i6;
        if (!z5) {
            max = max2;
        }
        cVar.f7710i = max;
        if (z5) {
            cVar.f7709h = i6 + this.f7679c.j();
            View E = E();
            c cVar2 = this.f7678b;
            cVar2.f7706e = this.f7682f ? -1 : 1;
            int position = getPosition(E);
            c cVar3 = this.f7678b;
            cVar2.f7705d = position + cVar3.f7706e;
            cVar3.f7703b = this.f7679c.d(E);
            n4 = this.f7679c.d(E) - this.f7679c.i();
        } else {
            View F = F();
            this.f7678b.f7709h += this.f7679c.n();
            c cVar4 = this.f7678b;
            cVar4.f7706e = this.f7682f ? 1 : -1;
            int position2 = getPosition(F);
            c cVar5 = this.f7678b;
            cVar4.f7705d = position2 + cVar5.f7706e;
            cVar5.f7703b = this.f7679c.g(F);
            n4 = (-this.f7679c.g(F)) + this.f7679c.n();
        }
        c cVar6 = this.f7678b;
        cVar6.f7704c = i5;
        if (z4) {
            cVar6.f7704c = i5 - n4;
        }
        cVar6.f7708g = n4;
    }

    private void W(int i4, int i5) {
        this.f7678b.f7704c = this.f7679c.i() - i5;
        c cVar = this.f7678b;
        cVar.f7706e = this.f7682f ? -1 : 1;
        cVar.f7705d = i4;
        cVar.f7707f = 1;
        cVar.f7703b = i5;
        cVar.f7708g = RecyclerView.UNDEFINED_DURATION;
    }

    private void X(a aVar) {
        W(aVar.f7696b, aVar.f7697c);
    }

    private void Y(int i4, int i5) {
        this.f7678b.f7704c = i5 - this.f7679c.n();
        c cVar = this.f7678b;
        cVar.f7705d = i4;
        cVar.f7706e = this.f7682f ? 1 : -1;
        cVar.f7707f = -1;
        cVar.f7703b = i5;
        cVar.f7708g = RecyclerView.UNDEFINED_DURATION;
    }

    private void Z(a aVar) {
        Y(aVar.f7696b, aVar.f7697c);
    }

    private int i(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        n();
        return s.a(xVar, this.f7679c, s(!this.f7684h, true), r(!this.f7684h, true), this, this.f7684h);
    }

    private int j(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        n();
        return s.b(xVar, this.f7679c, s(!this.f7684h, true), r(!this.f7684h, true), this, this.f7684h, this.f7682f);
    }

    private int k(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        n();
        return s.c(xVar, this.f7679c, s(!this.f7684h, true), r(!this.f7684h, true), this, this.f7684h);
    }

    private View q() {
        return x(0, getChildCount());
    }

    private View v() {
        return x(getChildCount() - 1, -1);
    }

    private View z() {
        return this.f7682f ? q() : v();
    }

    View B(RecyclerView.t tVar, RecyclerView.x xVar, boolean z4, boolean z5) {
        int i4;
        int i5;
        int i6;
        n();
        int childCount = getChildCount();
        if (z5) {
            i5 = getChildCount() - 1;
            i4 = -1;
            i6 = -1;
        } else {
            i4 = childCount;
            i5 = 0;
            i6 = 1;
        }
        int b2 = xVar.b();
        int n4 = this.f7679c.n();
        int i7 = this.f7679c.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i5 != i4) {
            View childAt = getChildAt(i5);
            int position = getPosition(childAt);
            int g4 = this.f7679c.g(childAt);
            int d3 = this.f7679c.d(childAt);
            if (position >= 0 && position < b2) {
                if (!((RecyclerView.LayoutParams) childAt.getLayoutParams()).c()) {
                    boolean z6 = d3 <= n4 && g4 < n4;
                    boolean z7 = g4 >= i7 && d3 > i7;
                    if (!z6 && !z7) {
                        return childAt;
                    }
                    if (z4) {
                        if (!z7) {
                            if (view != null) {
                            }
                            view = childAt;
                        }
                        view2 = childAt;
                    } else {
                        if (!z6) {
                            if (view != null) {
                            }
                            view = childAt;
                        }
                        view2 = childAt;
                    }
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            i5 += i6;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    protected int G(RecyclerView.x xVar) {
        if (xVar.d()) {
            return this.f7679c.o();
        }
        return 0;
    }

    public boolean H() {
        return this.f7684h;
    }

    void I(RecyclerView.t tVar, RecyclerView.x xVar, c cVar, b bVar) {
        int i4;
        int i5;
        int i6;
        int i7;
        int f4;
        View d3 = cVar.d(tVar);
        if (d3 == null) {
            bVar.f7700b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) d3.getLayoutParams();
        if (cVar.f7713l == null) {
            if (this.f7682f == (cVar.f7707f == -1)) {
                addView(d3);
            } else {
                addView(d3, 0);
            }
        } else {
            if (this.f7682f == (cVar.f7707f == -1)) {
                addDisappearingView(d3);
            } else {
                addDisappearingView(d3, 0);
            }
        }
        measureChildWithMargins(d3, 0, 0);
        bVar.a = this.f7679c.e(d3);
        if (this.a == 1) {
            if (isLayoutRTL()) {
                f4 = getWidth() - getPaddingRight();
                i7 = f4 - this.f7679c.f(d3);
            } else {
                i7 = getPaddingLeft();
                f4 = this.f7679c.f(d3) + i7;
            }
            if (cVar.f7707f == -1) {
                int i8 = cVar.f7703b;
                i6 = i8;
                i5 = f4;
                i4 = i8 - bVar.a;
            } else {
                int i9 = cVar.f7703b;
                i4 = i9;
                i5 = f4;
                i6 = bVar.a + i9;
            }
        } else {
            int paddingTop = getPaddingTop();
            int f5 = this.f7679c.f(d3) + paddingTop;
            if (cVar.f7707f == -1) {
                int i10 = cVar.f7703b;
                i5 = i10;
                i4 = paddingTop;
                i6 = f5;
                i7 = i10 - bVar.a;
            } else {
                int i11 = cVar.f7703b;
                i4 = paddingTop;
                i5 = bVar.a + i11;
                i6 = f5;
                i7 = i11;
            }
        }
        layoutDecoratedWithMargins(d3, i7, i4, i5, i6);
        if (layoutParams.c() || layoutParams.b()) {
            bVar.f7701c = true;
        }
        bVar.f7702d = d3.hasFocusable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(RecyclerView.t tVar, RecyclerView.x xVar, a aVar, int i4) {
    }

    boolean P() {
        return this.f7679c.l() == 0 && this.f7679c.h() == 0;
    }

    public void R(boolean z4) {
        assertNotInLayoutOrScroll(null);
        if (this.f7683g == z4) {
            return;
        }
        this.f7683g = z4;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f7688l == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean canScrollHorizontally() {
        return this.a == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean canScrollVertically() {
        return this.a == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void collectAdjacentPrefetchPositions(int i4, int i5, RecyclerView.x xVar, RecyclerView.o.c cVar) {
        if (this.a != 0) {
            i4 = i5;
        }
        if (getChildCount() == 0 || i4 == 0) {
            return;
        }
        n();
        V(i4 > 0 ? 1 : -1, Math.abs(i4), true, xVar);
        h(xVar, this.f7678b, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void collectInitialPrefetchPositions(int i4, RecyclerView.o.c cVar) {
        boolean z4;
        int i5;
        SavedState savedState = this.f7688l;
        if (savedState == null || !savedState.c()) {
            Q();
            z4 = this.f7682f;
            i5 = this.f7685i;
            if (i5 == -1) {
                i5 = z4 ? i4 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.f7688l;
            z4 = savedState2.f7695d;
            i5 = savedState2.f7693b;
        }
        int i6 = z4 ? -1 : 1;
        for (int i7 = 0; i7 < this.f7691o && i5 >= 0 && i5 < i4; i7++) {
            cVar.a(i5, 0);
            i5 += i6;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollExtent(RecyclerView.x xVar) {
        return i(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollOffset(RecyclerView.x xVar) {
        return j(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollRange(RecyclerView.x xVar) {
        return k(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public PointF computeScrollVectorForPosition(int i4) {
        if (getChildCount() == 0) {
            return null;
        }
        int i5 = (i4 < getPosition(getChildAt(0))) != this.f7682f ? -1 : 1;
        return this.a == 0 ? new PointF(i5, 0.0f) : new PointF(0.0f, i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollExtent(RecyclerView.x xVar) {
        return i(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollOffset(RecyclerView.x xVar) {
        return j(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollRange(RecyclerView.x xVar) {
        return k(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View findViewByPosition(int i4) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i4 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i4) {
                return childAt;
            }
        }
        return super.findViewByPosition(i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g(RecyclerView.x xVar, int[] iArr) {
        int i4;
        int G = G(xVar);
        if (this.f7678b.f7707f == -1) {
            i4 = 0;
        } else {
            i4 = G;
            G = 0;
        }
        iArr[0] = G;
        iArr[1] = i4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public int getOrientation() {
        return this.a;
    }

    void h(RecyclerView.x xVar, c cVar, RecyclerView.o.c cVar2) {
        int i4 = cVar.f7705d;
        if (i4 < 0 || i4 >= xVar.b()) {
            return;
        }
        cVar2.a(i4, Math.max(0, cVar.f7708g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int l(int i4) {
        if (i4 == 1) {
            return (this.a != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i4 == 2) {
            return (this.a != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i4 == 17) {
            if (this.a == 0) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 == 33) {
            if (this.a == 1) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 == 66) {
            if (this.a == 0) {
                return 1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 == 130 && this.a == 1) {
            return 1;
        }
        return RecyclerView.UNDEFINED_DURATION;
    }

    c m() {
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n() {
        if (this.f7678b == null) {
            this.f7678b = m();
        }
    }

    int o(RecyclerView.t tVar, c cVar, RecyclerView.x xVar, boolean z4) {
        int i4 = cVar.f7704c;
        int i5 = cVar.f7708g;
        if (i5 != Integer.MIN_VALUE) {
            if (i4 < 0) {
                cVar.f7708g = i5 + i4;
            }
            L(tVar, cVar);
        }
        int i6 = cVar.f7704c + cVar.f7709h;
        b bVar = this.f7690n;
        while (true) {
            if ((!cVar.f7714m && i6 <= 0) || !cVar.c(xVar)) {
                break;
            }
            bVar.a();
            I(tVar, xVar, cVar, bVar);
            if (!bVar.f7700b) {
                cVar.f7703b += bVar.a * cVar.f7707f;
                if (!bVar.f7701c || cVar.f7713l != null || !xVar.e()) {
                    int i7 = cVar.f7704c;
                    int i8 = bVar.a;
                    cVar.f7704c = i7 - i8;
                    i6 -= i8;
                }
                int i9 = cVar.f7708g;
                if (i9 != Integer.MIN_VALUE) {
                    int i10 = i9 + bVar.a;
                    cVar.f7708g = i10;
                    int i11 = cVar.f7704c;
                    if (i11 < 0) {
                        cVar.f7708g = i10 + i11;
                    }
                    L(tVar, cVar);
                }
                if (z4 && bVar.f7702d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i4 - cVar.f7704c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.t tVar) {
        super.onDetachedFromWindow(recyclerView, tVar);
        if (this.f7687k) {
            removeAndRecycleAllViews(tVar);
            tVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View onFocusSearchFailed(View view, int i4, RecyclerView.t tVar, RecyclerView.x xVar) {
        int l4;
        Q();
        if (getChildCount() == 0 || (l4 = l(i4)) == Integer.MIN_VALUE) {
            return null;
        }
        n();
        V(l4, (int) (this.f7679c.o() * 0.33333334f), false, xVar);
        c cVar = this.f7678b;
        cVar.f7708g = RecyclerView.UNDEFINED_DURATION;
        cVar.a = false;
        o(tVar, cVar, xVar, true);
        View A = l4 == -1 ? A() : z();
        View F = l4 == -1 ? F() : E();
        if (!F.hasFocusable()) {
            return A;
        }
        if (A == null) {
            return null;
        }
        return F;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(t());
            accessibilityEvent.setToIndex(w());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutChildren(RecyclerView.t tVar, RecyclerView.x xVar) {
        int i4;
        int i5;
        int i6;
        int i7;
        int C;
        int i8;
        View findViewByPosition;
        int g4;
        int i9;
        int i10 = -1;
        if (!(this.f7688l == null && this.f7685i == -1) && xVar.b() == 0) {
            removeAndRecycleAllViews(tVar);
            return;
        }
        SavedState savedState = this.f7688l;
        if (savedState != null && savedState.c()) {
            this.f7685i = this.f7688l.f7693b;
        }
        n();
        this.f7678b.a = false;
        Q();
        View focusedChild = getFocusedChild();
        a aVar = this.f7689m;
        if (!aVar.f7699e || this.f7685i != -1 || this.f7688l != null) {
            aVar.e();
            a aVar2 = this.f7689m;
            aVar2.f7698d = this.f7682f ^ this.f7683g;
            U(tVar, xVar, aVar2);
            this.f7689m.f7699e = true;
        } else if (focusedChild != null && (this.f7679c.g(focusedChild) >= this.f7679c.i() || this.f7679c.d(focusedChild) <= this.f7679c.n())) {
            this.f7689m.c(focusedChild, getPosition(focusedChild));
        }
        c cVar = this.f7678b;
        cVar.f7707f = cVar.f7712k >= 0 ? 1 : -1;
        int[] iArr = this.f7692p;
        iArr[0] = 0;
        iArr[1] = 0;
        g(xVar, iArr);
        int max = Math.max(0, this.f7692p[0]) + this.f7679c.n();
        int max2 = Math.max(0, this.f7692p[1]) + this.f7679c.j();
        if (xVar.e() && (i8 = this.f7685i) != -1 && this.f7686j != Integer.MIN_VALUE && (findViewByPosition = findViewByPosition(i8)) != null) {
            if (this.f7682f) {
                i9 = this.f7679c.i() - this.f7679c.d(findViewByPosition);
                g4 = this.f7686j;
            } else {
                g4 = this.f7679c.g(findViewByPosition) - this.f7679c.n();
                i9 = this.f7686j;
            }
            int i11 = i9 - g4;
            if (i11 > 0) {
                max += i11;
            } else {
                max2 -= i11;
            }
        }
        a aVar3 = this.f7689m;
        if (!aVar3.f7698d ? !this.f7682f : this.f7682f) {
            i10 = 1;
        }
        K(tVar, xVar, aVar3, i10);
        detachAndScrapAttachedViews(tVar);
        this.f7678b.f7714m = P();
        this.f7678b.f7711j = xVar.e();
        this.f7678b.f7710i = 0;
        a aVar4 = this.f7689m;
        if (aVar4.f7698d) {
            Z(aVar4);
            c cVar2 = this.f7678b;
            cVar2.f7709h = max;
            o(tVar, cVar2, xVar, false);
            c cVar3 = this.f7678b;
            i5 = cVar3.f7703b;
            int i12 = cVar3.f7705d;
            int i13 = cVar3.f7704c;
            if (i13 > 0) {
                max2 += i13;
            }
            X(this.f7689m);
            c cVar4 = this.f7678b;
            cVar4.f7709h = max2;
            cVar4.f7705d += cVar4.f7706e;
            o(tVar, cVar4, xVar, false);
            c cVar5 = this.f7678b;
            i4 = cVar5.f7703b;
            int i14 = cVar5.f7704c;
            if (i14 > 0) {
                Y(i12, i5);
                c cVar6 = this.f7678b;
                cVar6.f7709h = i14;
                o(tVar, cVar6, xVar, false);
                i5 = this.f7678b.f7703b;
            }
        } else {
            X(aVar4);
            c cVar7 = this.f7678b;
            cVar7.f7709h = max2;
            o(tVar, cVar7, xVar, false);
            c cVar8 = this.f7678b;
            i4 = cVar8.f7703b;
            int i15 = cVar8.f7705d;
            int i16 = cVar8.f7704c;
            if (i16 > 0) {
                max += i16;
            }
            Z(this.f7689m);
            c cVar9 = this.f7678b;
            cVar9.f7709h = max;
            cVar9.f7705d += cVar9.f7706e;
            o(tVar, cVar9, xVar, false);
            c cVar10 = this.f7678b;
            i5 = cVar10.f7703b;
            int i17 = cVar10.f7704c;
            if (i17 > 0) {
                W(i15, i4);
                c cVar11 = this.f7678b;
                cVar11.f7709h = i17;
                o(tVar, cVar11, xVar, false);
                i4 = this.f7678b.f7703b;
            }
        }
        if (getChildCount() > 0) {
            if (this.f7682f ^ this.f7683g) {
                int C2 = C(i4, tVar, xVar, true);
                i6 = i5 + C2;
                i7 = i4 + C2;
                C = D(i6, tVar, xVar, false);
            } else {
                int D = D(i5, tVar, xVar, true);
                i6 = i5 + D;
                i7 = i4 + D;
                C = C(i7, tVar, xVar, false);
            }
            i5 = i6 + C;
            i4 = i7 + C;
        }
        J(tVar, xVar, i5, i4);
        if (xVar.e()) {
            this.f7689m.e();
        } else {
            this.f7679c.t();
        }
        this.f7680d = this.f7683g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        this.f7688l = null;
        this.f7685i = -1;
        this.f7686j = RecyclerView.UNDEFINED_DURATION;
        this.f7689m.e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f7688l = savedState;
            if (this.f7685i != -1) {
                savedState.d();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable onSaveInstanceState() {
        if (this.f7688l != null) {
            return new SavedState(this.f7688l);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            n();
            boolean z4 = this.f7680d ^ this.f7682f;
            savedState.f7695d = z4;
            if (z4) {
                View E = E();
                savedState.f7694c = this.f7679c.i() - this.f7679c.d(E);
                savedState.f7693b = getPosition(E);
            } else {
                View F = F();
                savedState.f7693b = getPosition(F);
                savedState.f7694c = this.f7679c.g(F) - this.f7679c.n();
            }
        } else {
            savedState.d();
        }
        return savedState;
    }

    public int p() {
        View y4 = y(0, getChildCount(), true, false);
        if (y4 == null) {
            return -1;
        }
        return getPosition(y4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View r(boolean z4, boolean z5) {
        return this.f7682f ? y(0, getChildCount(), z4, z5) : y(getChildCount() - 1, -1, z4, z5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View s(boolean z4, boolean z5) {
        return this.f7682f ? y(getChildCount() - 1, -1, z4, z5) : y(0, getChildCount(), z4, z5);
    }

    int scrollBy(int i4, RecyclerView.t tVar, RecyclerView.x xVar) {
        if (getChildCount() == 0 || i4 == 0) {
            return 0;
        }
        n();
        this.f7678b.a = true;
        int i5 = i4 > 0 ? 1 : -1;
        int abs = Math.abs(i4);
        V(i5, abs, true, xVar);
        c cVar = this.f7678b;
        int o2 = cVar.f7708g + o(tVar, cVar, xVar, false);
        if (o2 < 0) {
            return 0;
        }
        if (abs > o2) {
            i4 = i5 * o2;
        }
        this.f7679c.s(-i4);
        this.f7678b.f7712k = i4;
        return i4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int scrollHorizontallyBy(int i4, RecyclerView.t tVar, RecyclerView.x xVar) {
        if (this.a == 1) {
            return 0;
        }
        return scrollBy(i4, tVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void scrollToPosition(int i4) {
        this.f7685i = i4;
        this.f7686j = RecyclerView.UNDEFINED_DURATION;
        SavedState savedState = this.f7688l;
        if (savedState != null) {
            savedState.d();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int scrollVerticallyBy(int i4, RecyclerView.t tVar, RecyclerView.x xVar) {
        if (this.a == 0) {
            return 0;
        }
        return scrollBy(i4, tVar, xVar);
    }

    public void setOrientation(int i4) {
        if (i4 != 0 && i4 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i4);
        }
        assertNotInLayoutOrScroll(null);
        if (i4 != this.a || this.f7679c == null) {
            p b2 = p.b(this, i4);
            this.f7679c = b2;
            this.f7689m.a = b2;
            this.a = i4;
            requestLayout();
        }
    }

    public void setReverseLayout(boolean z4) {
        assertNotInLayoutOrScroll(null);
        if (z4 == this.f7681e) {
            return;
        }
        this.f7681e = z4;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i4) {
        l lVar = new l(recyclerView.getContext());
        lVar.setTargetPosition(i4);
        startSmoothScroll(lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean supportsPredictiveItemAnimations() {
        return this.f7688l == null && this.f7680d == this.f7683g;
    }

    public int t() {
        View y4 = y(0, getChildCount(), false, true);
        if (y4 == null) {
            return -1;
        }
        return getPosition(y4);
    }

    public int u() {
        View y4 = y(getChildCount() - 1, -1, true, false);
        if (y4 == null) {
            return -1;
        }
        return getPosition(y4);
    }

    public int w() {
        View y4 = y(getChildCount() - 1, -1, false, true);
        if (y4 == null) {
            return -1;
        }
        return getPosition(y4);
    }

    View x(int i4, int i5) {
        int i6;
        int i7;
        n();
        if (i5 <= i4 && i5 >= i4) {
            return getChildAt(i4);
        }
        if (this.f7679c.g(getChildAt(i4)) < this.f7679c.n()) {
            i6 = 16644;
            i7 = 16388;
        } else {
            i6 = 4161;
            i7 = GL31.GL_TEXTURE_HEIGHT;
        }
        return this.a == 0 ? this.mHorizontalBoundCheck.a(i4, i5, i6, i7) : this.mVerticalBoundCheck.a(i4, i5, i6, i7);
    }

    View y(int i4, int i5, boolean z4, boolean z5) {
        n();
        int i6 = z4 ? 24579 : 320;
        int i7 = z5 ? 320 : 0;
        return this.a == 0 ? this.mHorizontalBoundCheck.a(i4, i5, i6, i7) : this.mVerticalBoundCheck.a(i4, i5, i6, i7);
    }
}
