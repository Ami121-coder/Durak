package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.e;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class Grid extends VirtualLayout {
    private int A;
    private int B;
    private boolean C;
    private boolean D;
    private boolean[][] E;
    Set F;
    private int[] G;

    /* renamed from: m, reason: collision with root package name */
    private final int f3538m;

    /* renamed from: n, reason: collision with root package name */
    private final int f3539n;

    /* renamed from: o, reason: collision with root package name */
    private View[] f3540o;

    /* renamed from: p, reason: collision with root package name */
    ConstraintLayout f3541p;

    /* renamed from: q, reason: collision with root package name */
    private int f3542q;

    /* renamed from: r, reason: collision with root package name */
    private int f3543r;

    /* renamed from: s, reason: collision with root package name */
    private int f3544s;

    /* renamed from: t, reason: collision with root package name */
    private int f3545t;

    /* renamed from: u, reason: collision with root package name */
    private String f3546u;

    /* renamed from: v, reason: collision with root package name */
    private String f3547v;

    /* renamed from: w, reason: collision with root package name */
    private String f3548w;

    /* renamed from: x, reason: collision with root package name */
    private String f3549x;

    /* renamed from: y, reason: collision with root package name */
    private float f3550y;

    /* renamed from: z, reason: collision with root package name */
    private float f3551z;

    public Grid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3538m = 50;
        this.f3539n = 50;
        this.B = 0;
        this.F = new HashSet();
    }

    public Grid(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3538m = 50;
        this.f3539n = 50;
        this.B = 0;
        this.F = new HashSet();
    }

    private void A(View view) {
        ConstraintLayout.LayoutParams N = N(view);
        N.L = -1.0f;
        N.f4089f = -1;
        N.f4087e = -1;
        N.f4091g = -1;
        N.f4093h = -1;
        ((ViewGroup.MarginLayoutParams) N).leftMargin = -1;
        view.setLayoutParams(N);
    }

    private void B(View view) {
        ConstraintLayout.LayoutParams N = N(view);
        N.M = -1.0f;
        N.f4097j = -1;
        N.f4095i = -1;
        N.f4099k = -1;
        N.f4101l = -1;
        ((ViewGroup.MarginLayoutParams) N).topMargin = -1;
        view.setLayoutParams(N);
    }

    private void C(View view, int i4, int i5, int i6, int i7) {
        ConstraintLayout.LayoutParams N = N(view);
        int[] iArr = this.G;
        N.f4087e = iArr[i5];
        N.f4095i = iArr[i4];
        N.f4093h = iArr[(i5 + i7) - 1];
        N.f4101l = iArr[(i4 + i6) - 1];
        view.setLayoutParams(N);
    }

    private boolean D(boolean z4) {
        int[][] O;
        int[][] O2;
        if (this.f3541p == null || this.f3542q < 1 || this.f3544s < 1) {
            return false;
        }
        if (z4) {
            for (int i4 = 0; i4 < this.E.length; i4++) {
                int i5 = 0;
                while (true) {
                    boolean[][] zArr = this.E;
                    if (i5 < zArr[0].length) {
                        zArr[i4][i5] = true;
                        i5++;
                    }
                }
            }
            this.F.clear();
        }
        this.B = 0;
        z();
        String str = this.f3547v;
        boolean G = (str == null || str.trim().isEmpty() || (O2 = O(this.f3547v)) == null) ? true : G(O2);
        String str2 = this.f3546u;
        if (str2 != null && !str2.trim().isEmpty() && (O = O(this.f3546u)) != null) {
            G &= H(this.f4046b, O);
        }
        return (G && y()) || !this.C;
    }

    private int E(int i4) {
        return this.A == 1 ? i4 / this.f3542q : i4 % this.f3544s;
    }

    private int F(int i4) {
        return this.A == 1 ? i4 % this.f3542q : i4 / this.f3544s;
    }

    private boolean G(int[][] iArr) {
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int F = F(iArr[i4][0]);
            int E = E(iArr[i4][0]);
            int[] iArr2 = iArr[i4];
            if (!J(F, E, iArr2[1], iArr2[2])) {
                return false;
            }
        }
        return true;
    }

    private boolean H(int[] iArr, int[][] iArr2) {
        View[] n4 = n(this.f3541p);
        for (int i4 = 0; i4 < iArr2.length; i4++) {
            int F = F(iArr2[i4][0]);
            int E = E(iArr2[i4][0]);
            int[] iArr3 = iArr2[i4];
            if (!J(F, E, iArr3[1], iArr3[2])) {
                return false;
            }
            View view = n4[i4];
            int[] iArr4 = iArr2[i4];
            C(view, F, E, iArr4[1], iArr4[2]);
            this.F.add(Integer.valueOf(iArr[i4]));
        }
        return true;
    }

    private void I() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.f3542q, this.f3544s);
        this.E = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
    }

    private boolean J(int i4, int i5, int i6, int i7) {
        for (int i8 = i4; i8 < i4 + i6; i8++) {
            for (int i9 = i5; i9 < i5 + i7; i9++) {
                boolean[][] zArr = this.E;
                if (i8 < zArr.length && i9 < zArr[0].length) {
                    boolean[] zArr2 = zArr[i8];
                    if (zArr2[i9]) {
                        zArr2[i9] = false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    private boolean K(CharSequence charSequence) {
        return true;
    }

    private boolean L(String str) {
        return true;
    }

    private View M() {
        View view = new View(getContext());
        view.setId(View.generateViewId());
        view.setVisibility(4);
        this.f3541p.addView(view, new ConstraintLayout.LayoutParams(0, 0));
        return view;
    }

    private ConstraintLayout.LayoutParams N(View view) {
        return (ConstraintLayout.LayoutParams) view.getLayoutParams();
    }

    private int[][] O(String str) {
        if (!K(str)) {
            return null;
        }
        String[] split = str.split(",");
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, split.length, 3);
        for (int i4 = 0; i4 < split.length; i4++) {
            String[] split2 = split[i4].trim().split(":");
            String[] split3 = split2[1].split("x");
            iArr[i4][0] = Integer.parseInt(split2[0]);
            iArr[i4][1] = Integer.parseInt(split3[0]);
            iArr[i4][2] = Integer.parseInt(split3[1]);
        }
        return iArr;
    }

    private float[] P(int i4, String str) {
        float[] fArr = null;
        if (str != null && !str.trim().isEmpty()) {
            String[] split = str.split(",");
            if (split.length != i4) {
                return null;
            }
            fArr = new float[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                fArr[i5] = Float.parseFloat(split[i5].trim());
            }
        }
        return fArr;
    }

    private void Q() {
        int i4;
        int id = getId();
        int max = Math.max(this.f3542q, this.f3544s);
        float[] P = P(this.f3544s, this.f3549x);
        int i5 = 0;
        ConstraintLayout.LayoutParams N = N(this.f3540o[0]);
        if (this.f3544s == 1) {
            A(this.f3540o[0]);
            N.f4087e = id;
            N.f4093h = id;
            this.f3540o[0].setLayoutParams(N);
            return;
        }
        while (true) {
            i4 = this.f3544s;
            if (i5 >= i4) {
                break;
            }
            ConstraintLayout.LayoutParams N2 = N(this.f3540o[i5]);
            A(this.f3540o[i5]);
            if (P != null) {
                N2.L = P[i5];
            }
            if (i5 > 0) {
                N2.f4089f = this.G[i5 - 1];
            } else {
                N2.f4087e = id;
            }
            if (i5 < this.f3544s - 1) {
                N2.f4091g = this.G[i5 + 1];
            } else {
                N2.f4093h = id;
            }
            if (i5 > 0) {
                ((ViewGroup.MarginLayoutParams) N2).leftMargin = (int) this.f3550y;
            }
            this.f3540o[i5].setLayoutParams(N2);
            i5++;
        }
        while (i4 < max) {
            ConstraintLayout.LayoutParams N3 = N(this.f3540o[i4]);
            A(this.f3540o[i4]);
            N3.f4087e = id;
            N3.f4093h = id;
            this.f3540o[i4].setLayoutParams(N3);
            i4++;
        }
    }

    private void R() {
        int i4;
        int id = getId();
        int max = Math.max(this.f3542q, this.f3544s);
        float[] P = P(this.f3542q, this.f3548w);
        int i5 = 0;
        if (this.f3542q == 1) {
            ConstraintLayout.LayoutParams N = N(this.f3540o[0]);
            B(this.f3540o[0]);
            N.f4095i = id;
            N.f4101l = id;
            this.f3540o[0].setLayoutParams(N);
            return;
        }
        while (true) {
            i4 = this.f3542q;
            if (i5 >= i4) {
                break;
            }
            ConstraintLayout.LayoutParams N2 = N(this.f3540o[i5]);
            B(this.f3540o[i5]);
            if (P != null) {
                N2.M = P[i5];
            }
            if (i5 > 0) {
                N2.f4097j = this.G[i5 - 1];
            } else {
                N2.f4095i = id;
            }
            if (i5 < this.f3542q - 1) {
                N2.f4099k = this.G[i5 + 1];
            } else {
                N2.f4101l = id;
            }
            if (i5 > 0) {
                ((ViewGroup.MarginLayoutParams) N2).topMargin = (int) this.f3550y;
            }
            this.f3540o[i5].setLayoutParams(N2);
            i5++;
        }
        while (i4 < max) {
            ConstraintLayout.LayoutParams N3 = N(this.f3540o[i4]);
            B(this.f3540o[i4]);
            N3.f4095i = id;
            N3.f4101l = id;
            this.f3540o[i4].setLayoutParams(N3);
            i4++;
        }
    }

    private void S() {
        int i4;
        int i5 = this.f3543r;
        if (i5 != 0 && (i4 = this.f3545t) != 0) {
            this.f3542q = i5;
            this.f3544s = i4;
            return;
        }
        int i6 = this.f3545t;
        if (i6 > 0) {
            this.f3544s = i6;
            this.f3542q = ((this.f4047c + i6) - 1) / i6;
        } else if (i5 > 0) {
            this.f3542q = i5;
            this.f3544s = ((this.f4047c + i5) - 1) / i5;
        } else {
            int sqrt = (int) (Math.sqrt(this.f4047c) + 1.5d);
            this.f3542q = sqrt;
            this.f3544s = ((this.f4047c + sqrt) - 1) / sqrt;
        }
    }

    private int getNextPosition() {
        boolean z4 = false;
        int i4 = 0;
        while (!z4) {
            i4 = this.B;
            if (i4 >= this.f3542q * this.f3544s) {
                return -1;
            }
            int F = F(i4);
            int E = E(this.B);
            boolean[] zArr = this.E[F];
            if (zArr[E]) {
                zArr[E] = false;
                z4 = true;
            }
            this.B++;
        }
        return i4;
    }

    private boolean y() {
        View[] n4 = n(this.f3541p);
        for (int i4 = 0; i4 < this.f4047c; i4++) {
            if (!this.F.contains(Integer.valueOf(this.f4046b[i4]))) {
                int nextPosition = getNextPosition();
                int F = F(nextPosition);
                int E = E(nextPosition);
                if (nextPosition == -1) {
                    return false;
                }
                C(n4[i4], F, E, 1, 1);
            }
        }
        return true;
    }

    private void z() {
        int max = Math.max(this.f3542q, this.f3544s);
        View[] viewArr = this.f3540o;
        int i4 = 0;
        if (viewArr == null) {
            this.f3540o = new View[max];
            int i5 = 0;
            while (true) {
                View[] viewArr2 = this.f3540o;
                if (i5 >= viewArr2.length) {
                    break;
                }
                viewArr2[i5] = M();
                i5++;
            }
        } else if (max != viewArr.length) {
            View[] viewArr3 = new View[max];
            for (int i6 = 0; i6 < max; i6++) {
                View[] viewArr4 = this.f3540o;
                if (i6 < viewArr4.length) {
                    viewArr3[i6] = viewArr4[i6];
                } else {
                    viewArr3[i6] = M();
                }
            }
            int i7 = max;
            while (true) {
                View[] viewArr5 = this.f3540o;
                if (i7 >= viewArr5.length) {
                    break;
                }
                this.f3541p.removeView(viewArr5[i7]);
                i7++;
            }
            this.f3540o = viewArr3;
        }
        this.G = new int[max];
        while (true) {
            View[] viewArr6 = this.f3540o;
            if (i4 >= viewArr6.length) {
                R();
                Q();
                return;
            } else {
                this.G[i4] = viewArr6[i4].getId();
                i4++;
            }
        }
    }

    public String getColumnWeights() {
        return this.f3549x;
    }

    public int getColumns() {
        return this.f3545t;
    }

    public float getHorizontalGaps() {
        return this.f3550y;
    }

    public int getOrientation() {
        return this.A;
    }

    public String getRowWeights() {
        return this.f3548w;
    }

    public int getRows() {
        return this.f3543r;
    }

    public String getSkips() {
        return this.f3547v;
    }

    public String getSpans() {
        return this.f3546u;
    }

    public float getVerticalGaps() {
        return this.f3551z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        this.f4050f = true;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.s5) {
                    this.f3543r = obtainStyledAttributes.getInteger(index, 0);
                } else if (index == e.o5) {
                    this.f3545t = obtainStyledAttributes.getInteger(index, 0);
                } else if (index == e.u5) {
                    this.f3546u = obtainStyledAttributes.getString(index);
                } else if (index == e.t5) {
                    this.f3547v = obtainStyledAttributes.getString(index);
                } else if (index == e.r5) {
                    this.f3548w = obtainStyledAttributes.getString(index);
                } else if (index == e.n5) {
                    this.f3549x = obtainStyledAttributes.getString(index);
                } else if (index == e.q5) {
                    this.A = obtainStyledAttributes.getInt(index, 0);
                } else if (index == e.p5) {
                    this.f3550y = obtainStyledAttributes.getDimension(index, 0.0f);
                } else if (index == e.x5) {
                    this.f3551z = obtainStyledAttributes.getDimension(index, 0.0f);
                } else if (index == e.w5) {
                    this.C = obtainStyledAttributes.getBoolean(index, false);
                } else if (index == e.v5) {
                    this.D = obtainStyledAttributes.getBoolean(index, false);
                }
            }
            S();
            I();
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3541p = (ConstraintLayout) getParent();
        D(false);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode()) {
            Paint paint = new Paint();
            paint.setColor(-65536);
            paint.setStyle(Paint.Style.STROKE);
            int top = getTop();
            int left = getLeft();
            int bottom = getBottom();
            int right = getRight();
            View[] viewArr = this.f3540o;
            int length = viewArr.length;
            int i4 = 0;
            while (i4 < length) {
                View view = viewArr[i4];
                int left2 = view.getLeft() - left;
                int top2 = view.getTop() - top;
                int right2 = view.getRight() - left;
                int bottom2 = view.getBottom() - top;
                canvas.drawRect(left2, 0.0f, right2, bottom - top, paint);
                canvas.drawRect(0.0f, top2, right - left, bottom2, paint);
                i4++;
                top = top;
            }
        }
    }

    public void setColumnWeights(String str) {
        if (L(str)) {
            String str2 = this.f3549x;
            if (str2 == null || !str2.equals(str)) {
                this.f3549x = str;
                D(true);
                invalidate();
            }
        }
    }

    public void setColumns(int i4) {
        if (i4 <= 50 && this.f3545t != i4) {
            this.f3545t = i4;
            S();
            I();
            D(false);
            invalidate();
        }
    }

    public void setHorizontalGaps(float f4) {
        if (f4 >= 0.0f && this.f3550y != f4) {
            this.f3550y = f4;
            D(true);
            invalidate();
        }
    }

    public void setOrientation(int i4) {
        if ((i4 == 0 || i4 == 1) && this.A != i4) {
            this.A = i4;
            D(true);
            invalidate();
        }
    }

    public void setRowWeights(String str) {
        if (L(str)) {
            String str2 = this.f3548w;
            if (str2 == null || !str2.equals(str)) {
                this.f3548w = str;
                D(true);
                invalidate();
            }
        }
    }

    public void setRows(int i4) {
        if (i4 <= 50 && this.f3543r != i4) {
            this.f3543r = i4;
            S();
            I();
            D(false);
            invalidate();
        }
    }

    public void setSkips(String str) {
        if (K(str)) {
            String str2 = this.f3547v;
            if (str2 == null || !str2.equals(str)) {
                this.f3547v = str;
                D(true);
                invalidate();
            }
        }
    }

    public void setSpans(CharSequence charSequence) {
        if (K(charSequence)) {
            String str = this.f3546u;
            if (str == null || !str.contentEquals(charSequence)) {
                this.f3546u = charSequence.toString();
                D(true);
                invalidate();
            }
        }
    }

    public void setVerticalGaps(float f4) {
        if (f4 >= 0.0f && this.f3551z != f4) {
            this.f3551z = f4;
            D(true);
            invalidate();
        }
    }
}
