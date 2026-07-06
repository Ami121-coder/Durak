package k0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.i;
import androidx.core.view.d1;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL31;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import e0.w;
import e0.x;
import e0.y;
import java.util.ArrayList;
import java.util.List;
import k0.b;

/* loaded from: classes.dex */
public abstract class a extends androidx.core.view.a {
    private static final Rect INVALID_PARENT_BOUNDS = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION);
    private static final b.a NODE_ADAPTER = new C0107a();
    private static final b.InterfaceC0108b SPARSE_VALUES_ADAPTER = new b();
    private final View mHost;
    private final AccessibilityManager mManager;
    private c mNodeProvider;
    private final Rect mTempScreenRect = new Rect();
    private final Rect mTempParentRect = new Rect();
    private final Rect mTempVisibleRect = new Rect();
    private final int[] mTempGlobalRect = new int[2];
    int mAccessibilityFocusedVirtualViewId = RecyclerView.UNDEFINED_DURATION;
    int mKeyboardFocusedVirtualViewId = RecyclerView.UNDEFINED_DURATION;
    private int mHoveredVirtualViewId = RecyclerView.UNDEFINED_DURATION;

    /* renamed from: k0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0107a implements b.a {
        C0107a() {
        }

        @Override // k0.b.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(w wVar, Rect rect) {
            wVar.m(rect);
        }
    }

    /* loaded from: classes.dex */
    static class b implements b.InterfaceC0108b {
        b() {
        }

        @Override // k0.b.InterfaceC0108b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public w a(i iVar, int i4) {
            return (w) iVar.l(i4);
        }

        @Override // k0.b.InterfaceC0108b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(i iVar) {
            return iVar.k();
        }
    }

    /* loaded from: classes.dex */
    private class c extends x {
        c() {
        }

        @Override // e0.x
        public w b(int i4) {
            return w.a0(a.this.obtainAccessibilityNodeInfo(i4));
        }

        @Override // e0.x
        public w d(int i4) {
            int i5 = i4 == 2 ? a.this.mAccessibilityFocusedVirtualViewId : a.this.mKeyboardFocusedVirtualViewId;
            if (i5 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i5);
        }

        @Override // e0.x
        public boolean f(int i4, int i5, Bundle bundle) {
            return a.this.performAction(i4, i5, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.mHost = view;
        this.mManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (x0.y(view) == 0) {
            x0.r0(view, 1);
        }
    }

    private boolean c(int i4) {
        if (this.mAccessibilityFocusedVirtualViewId != i4) {
            return false;
        }
        this.mAccessibilityFocusedVirtualViewId = RecyclerView.UNDEFINED_DURATION;
        this.mHost.invalidate();
        sendEventForVirtualView(i4, MeshBuilder.MAX_VERTICES);
        return true;
    }

    private boolean d() {
        int i4 = this.mKeyboardFocusedVirtualViewId;
        return i4 != Integer.MIN_VALUE && onPerformActionForVirtualView(i4, 16, null);
    }

    private AccessibilityEvent e(int i4, int i5) {
        return i4 != -1 ? f(i4, i5) : g(i5);
    }

    private AccessibilityEvent f(int i4, int i5) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i5);
        w obtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i4);
        obtain.getText().add(obtainAccessibilityNodeInfo.B());
        obtain.setContentDescription(obtainAccessibilityNodeInfo.t());
        obtain.setScrollable(obtainAccessibilityNodeInfo.U());
        obtain.setPassword(obtainAccessibilityNodeInfo.T());
        obtain.setEnabled(obtainAccessibilityNodeInfo.N());
        obtain.setChecked(obtainAccessibilityNodeInfo.K());
        onPopulateEventForVirtualView(i4, obtain);
        if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        obtain.setClassName(obtainAccessibilityNodeInfo.q());
        y.c(obtain, this.mHost, i4);
        obtain.setPackageName(this.mHost.getContext().getPackageName());
        return obtain;
    }

    private AccessibilityEvent g(int i4) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i4);
        this.mHost.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    private w h(int i4) {
        w Y = w.Y();
        Y.r0(true);
        Y.s0(true);
        Y.m0("android.view.View");
        Rect rect = INVALID_PARENT_BOUNDS;
        Y.h0(rect);
        Y.i0(rect);
        Y.z0(this.mHost);
        onPopulateNodeForVirtualView(i4, Y);
        if (Y.B() == null && Y.t() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Y.m(this.mTempParentRect);
        if (this.mTempParentRect.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int k4 = Y.k();
        if ((k4 & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((k4 & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        Y.x0(this.mHost.getContext().getPackageName());
        Y.G0(this.mHost, i4);
        if (this.mAccessibilityFocusedVirtualViewId == i4) {
            Y.f0(true);
            Y.a(128);
        } else {
            Y.f0(false);
            Y.a(64);
        }
        boolean z4 = this.mKeyboardFocusedVirtualViewId == i4;
        if (z4) {
            Y.a(2);
        } else if (Y.O()) {
            Y.a(1);
        }
        Y.t0(z4);
        this.mHost.getLocationOnScreen(this.mTempGlobalRect);
        Y.n(this.mTempScreenRect);
        if (this.mTempScreenRect.equals(rect)) {
            Y.m(this.mTempScreenRect);
            if (Y.f8916b != -1) {
                w Y2 = w.Y();
                for (int i5 = Y.f8916b; i5 != -1; i5 = Y2.f8916b) {
                    Y2.A0(this.mHost, -1);
                    Y2.h0(INVALID_PARENT_BOUNDS);
                    onPopulateNodeForVirtualView(i5, Y2);
                    Y2.m(this.mTempParentRect);
                    Rect rect2 = this.mTempScreenRect;
                    Rect rect3 = this.mTempParentRect;
                    rect2.offset(rect3.left, rect3.top);
                }
                Y2.c0();
            }
            this.mTempScreenRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
        }
        if (this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
            this.mTempVisibleRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
            if (this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                Y.i0(this.mTempScreenRect);
                if (m(this.mTempScreenRect)) {
                    Y.I0(true);
                }
            }
        }
        return Y;
    }

    private w i() {
        w Z = w.Z(this.mHost);
        x0.V(this.mHost, Z);
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        if (Z.p() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            Z.d(this.mHost, ((Integer) arrayList.get(i4)).intValue());
        }
        return Z;
    }

    private i j() {
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        i iVar = new i();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            iVar.j(i4, h(i4));
        }
        return iVar;
    }

    private void k(int i4, Rect rect) {
        obtainAccessibilityNodeInfo(i4).m(rect);
    }

    private static Rect l(View view, int i4, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i4 == 17) {
            rect.set(width, 0, width, height);
        } else if (i4 == 33) {
            rect.set(0, height, width, height);
        } else if (i4 == 66) {
            rect.set(-1, 0, -1, height);
        } else {
            if (i4 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    private boolean m(Rect rect) {
        if (rect == null || rect.isEmpty() || this.mHost.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.mHost.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int n(int i4) {
        if (i4 == 19) {
            return 33;
        }
        if (i4 == 21) {
            return 17;
        }
        if (i4 != 22) {
            return Input.Keys.CONTROL_RIGHT;
        }
        return 66;
    }

    private boolean o(int i4, Rect rect) {
        w wVar;
        i j2 = j();
        int i5 = this.mKeyboardFocusedVirtualViewId;
        int i6 = RecyclerView.UNDEFINED_DURATION;
        w wVar2 = i5 == Integer.MIN_VALUE ? null : (w) j2.f(i5);
        if (i4 == 1 || i4 == 2) {
            wVar = (w) k0.b.d(j2, SPARSE_VALUES_ADAPTER, NODE_ADAPTER, wVar2, i4, x0.A(this.mHost) == 1, false);
        } else {
            if (i4 != 17 && i4 != 33 && i4 != 66 && i4 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i7 = this.mKeyboardFocusedVirtualViewId;
            if (i7 != Integer.MIN_VALUE) {
                k(i7, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                l(this.mHost, i4, rect2);
            }
            wVar = (w) k0.b.c(j2, SPARSE_VALUES_ADAPTER, NODE_ADAPTER, wVar2, rect2, i4);
        }
        if (wVar != null) {
            i6 = j2.i(j2.h(wVar));
        }
        return requestKeyboardFocusForVirtualView(i6);
    }

    private boolean p(int i4, int i5, Bundle bundle) {
        return i5 != 1 ? i5 != 2 ? i5 != 64 ? i5 != 128 ? onPerformActionForVirtualView(i4, i5, bundle) : c(i4) : r(i4) : clearKeyboardFocusForVirtualView(i4) : requestKeyboardFocusForVirtualView(i4);
    }

    private boolean q(int i4, Bundle bundle) {
        return x0.X(this.mHost, i4, bundle);
    }

    private boolean r(int i4) {
        int i5;
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled() || (i5 = this.mAccessibilityFocusedVirtualViewId) == i4) {
            return false;
        }
        if (i5 != Integer.MIN_VALUE) {
            c(i5);
        }
        this.mAccessibilityFocusedVirtualViewId = i4;
        this.mHost.invalidate();
        sendEventForVirtualView(i4, GL20.GL_COVERAGE_BUFFER_BIT_NV);
        return true;
    }

    private void s(int i4) {
        int i5 = this.mHoveredVirtualViewId;
        if (i5 == i4) {
            return;
        }
        this.mHoveredVirtualViewId = i4;
        sendEventForVirtualView(i4, 128);
        sendEventForVirtualView(i5, 256);
    }

    public final boolean clearKeyboardFocusForVirtualView(int i4) {
        if (this.mKeyboardFocusedVirtualViewId != i4) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = RecyclerView.UNDEFINED_DURATION;
        onVirtualViewKeyboardFocusChanged(i4, false);
        sendEventForVirtualView(i4, 8);
        return true;
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int virtualViewAt = getVirtualViewAt(motionEvent.getX(), motionEvent.getY());
            s(virtualViewAt);
            return virtualViewAt != Integer.MIN_VALUE;
        }
        if (action != 10 || this.mHoveredVirtualViewId == Integer.MIN_VALUE) {
            return false;
        }
        s(RecyclerView.UNDEFINED_DURATION);
        return true;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i4 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return o(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return o(1, null);
            }
            return false;
        }
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    int n4 = n(keyCode);
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z4 = false;
                    while (i4 < repeatCount && o(n4, null)) {
                        i4++;
                        z4 = true;
                    }
                    return z4;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        d();
        return true;
    }

    @Override // androidx.core.view.a
    public x getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new c();
        }
        return this.mNodeProvider;
    }

    protected abstract int getVirtualViewAt(float f4, float f5);

    protected abstract void getVisibleVirtualViews(List list);

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i4) {
        invalidateVirtualView(i4, 0);
    }

    public final void invalidateVirtualView(int i4, int i5) {
        ViewParent parent;
        if (i4 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return;
        }
        AccessibilityEvent e4 = e(i4, GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT);
        e0.b.b(e4, i5);
        d1.h(parent, this.mHost, e4);
    }

    w obtainAccessibilityNodeInfo(int i4) {
        return i4 == -1 ? i() : h(i4);
    }

    public final void onFocusChanged(boolean z4, int i4, Rect rect) {
        int i5 = this.mKeyboardFocusedVirtualViewId;
        if (i5 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i5);
        }
        if (z4) {
            o(i4, rect);
        }
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        onPopulateEventForHost(accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(View view, w wVar) {
        super.onInitializeAccessibilityNodeInfo(view, wVar);
        onPopulateNodeForHost(wVar);
    }

    protected abstract boolean onPerformActionForVirtualView(int i4, int i5, Bundle bundle);

    protected void onPopulateEventForHost(AccessibilityEvent accessibilityEvent) {
    }

    protected void onPopulateEventForVirtualView(int i4, AccessibilityEvent accessibilityEvent) {
    }

    protected void onPopulateNodeForHost(w wVar) {
    }

    protected abstract void onPopulateNodeForVirtualView(int i4, w wVar);

    protected void onVirtualViewKeyboardFocusChanged(int i4, boolean z4) {
    }

    boolean performAction(int i4, int i5, Bundle bundle) {
        return i4 != -1 ? p(i4, i5, bundle) : q(i5, bundle);
    }

    public final boolean requestKeyboardFocusForVirtualView(int i4) {
        int i5;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i5 = this.mKeyboardFocusedVirtualViewId) == i4) {
            return false;
        }
        if (i5 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i5);
        }
        this.mKeyboardFocusedVirtualViewId = i4;
        onVirtualViewKeyboardFocusChanged(i4, true);
        sendEventForVirtualView(i4, 8);
        return true;
    }

    public final boolean sendEventForVirtualView(int i4, int i5) {
        ViewParent parent;
        if (i4 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return false;
        }
        return d1.h(parent, this.mHost, e(i4, i5));
    }
}
