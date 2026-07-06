package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ConstraintAnchor {

    /* renamed from: b, reason: collision with root package name */
    private int f3280b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3281c;

    /* renamed from: d, reason: collision with root package name */
    public final ConstraintWidget f3282d;

    /* renamed from: e, reason: collision with root package name */
    public final Type f3283e;

    /* renamed from: f, reason: collision with root package name */
    public ConstraintAnchor f3284f;

    /* renamed from: i, reason: collision with root package name */
    SolverVariable f3287i;
    private HashSet a = null;

    /* renamed from: g, reason: collision with root package name */
    public int f3285g = 0;

    /* renamed from: h, reason: collision with root package name */
    int f3286h = RecyclerView.UNDEFINED_DURATION;

    /* loaded from: classes.dex */
    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f3282d = constraintWidget;
        this.f3283e = type;
    }

    public boolean a(ConstraintAnchor constraintAnchor, int i4) {
        return b(constraintAnchor, i4, RecyclerView.UNDEFINED_DURATION, false);
    }

    public boolean b(ConstraintAnchor constraintAnchor, int i4, int i5, boolean z4) {
        if (constraintAnchor == null) {
            q();
            return true;
        }
        if (!z4 && !p(constraintAnchor)) {
            return false;
        }
        this.f3284f = constraintAnchor;
        if (constraintAnchor.a == null) {
            constraintAnchor.a = new HashSet();
        }
        HashSet hashSet = this.f3284f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f3285g = i4;
        this.f3286h = i5;
        return true;
    }

    public void c(int i4, ArrayList arrayList, v.b bVar) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                androidx.constraintlayout.core.widgets.analyzer.g.a(((ConstraintAnchor) it.next()).f3282d, i4, arrayList, bVar);
            }
        }
    }

    public HashSet d() {
        return this.a;
    }

    public int e() {
        if (this.f3281c) {
            return this.f3280b;
        }
        return 0;
    }

    public int f() {
        ConstraintAnchor constraintAnchor;
        if (this.f3282d.X() == 8) {
            return 0;
        }
        return (this.f3286h == Integer.MIN_VALUE || (constraintAnchor = this.f3284f) == null || constraintAnchor.f3282d.X() != 8) ? this.f3285g : this.f3286h;
    }

    public final ConstraintAnchor g() {
        switch (this.f3283e) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
                return this.f3282d.S;
            case TOP:
                return this.f3282d.T;
            case RIGHT:
                return this.f3282d.Q;
            case BOTTOM:
                return this.f3282d.R;
            default:
                throw new AssertionError(this.f3283e.name());
        }
    }

    public ConstraintWidget h() {
        return this.f3282d;
    }

    public SolverVariable i() {
        return this.f3287i;
    }

    public ConstraintAnchor j() {
        return this.f3284f;
    }

    public Type k() {
        return this.f3283e;
    }

    public boolean l() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((ConstraintAnchor) it.next()).g().o()) {
                return true;
            }
        }
        return false;
    }

    public boolean m() {
        HashSet hashSet = this.a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean n() {
        return this.f3281c;
    }

    public boolean o() {
        return this.f3284f != null;
    }

    public boolean p(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type k4 = constraintAnchor.k();
        Type type = this.f3283e;
        if (k4 == type) {
            return type != Type.BASELINE || (constraintAnchor.h().b0() && h().b0());
        }
        switch (type) {
            case NONE:
            case CENTER_X:
            case CENTER_Y:
                return false;
            case LEFT:
            case RIGHT:
                boolean z4 = k4 == Type.LEFT || k4 == Type.RIGHT;
                if (constraintAnchor.h() instanceof f) {
                    return z4 || k4 == Type.CENTER_X;
                }
                return z4;
            case TOP:
            case BOTTOM:
                boolean z5 = k4 == Type.TOP || k4 == Type.BOTTOM;
                if (constraintAnchor.h() instanceof f) {
                    return z5 || k4 == Type.CENTER_Y;
                }
                return z5;
            case BASELINE:
                return (k4 == Type.LEFT || k4 == Type.RIGHT) ? false : true;
            case CENTER:
                return (k4 == Type.BASELINE || k4 == Type.CENTER_X || k4 == Type.CENTER_Y) ? false : true;
            default:
                throw new AssertionError(this.f3283e.name());
        }
    }

    public void q() {
        HashSet hashSet;
        ConstraintAnchor constraintAnchor = this.f3284f;
        if (constraintAnchor != null && (hashSet = constraintAnchor.a) != null) {
            hashSet.remove(this);
            if (this.f3284f.a.size() == 0) {
                this.f3284f.a = null;
            }
        }
        this.a = null;
        this.f3284f = null;
        this.f3285g = 0;
        this.f3286h = RecyclerView.UNDEFINED_DURATION;
        this.f3281c = false;
        this.f3280b = 0;
    }

    public void r() {
        this.f3281c = false;
        this.f3280b = 0;
    }

    public void s(androidx.constraintlayout.core.c cVar) {
        SolverVariable solverVariable = this.f3287i;
        if (solverVariable == null) {
            this.f3287i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, null);
        } else {
            solverVariable.f();
        }
    }

    public void t(int i4) {
        this.f3280b = i4;
        this.f3281c = true;
    }

    public String toString() {
        return this.f3282d.v() + ":" + this.f3283e.toString();
    }

    public void u(int i4) {
        if (o()) {
            this.f3286h = i4;
        }
    }
}
