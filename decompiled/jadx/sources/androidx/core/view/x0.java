package androidx.core.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.core.view.a;
import androidx.core.view.k1;
import com.badlogic.gdx.graphics.GL31;
import e0.w;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class x0 {
    private static WeakHashMap a;

    /* renamed from: b, reason: collision with root package name */
    private static Field f4713b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f4714c;

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f4715d = {x.c.f14369b, x.c.f14370c, x.c.f14381n, x.c.f14392y, x.c.B, x.c.C, x.c.D, x.c.E, x.c.F, x.c.G, x.c.f14371d, x.c.f14372e, x.c.f14373f, x.c.f14374g, x.c.f14375h, x.c.f14376i, x.c.f14377j, x.c.f14378k, x.c.f14379l, x.c.f14380m, x.c.f14382o, x.c.f14383p, x.c.f14384q, x.c.f14385r, x.c.f14386s, x.c.f14387t, x.c.f14388u, x.c.f14389v, x.c.f14390w, x.c.f14391x, x.c.f14393z, x.c.A};

    /* renamed from: e, reason: collision with root package name */
    private static final j0 f4716e = new j0() { // from class: androidx.core.view.w0
        @Override // androidx.core.view.j0
        public final d onReceiveContent(d dVar) {
            d Q;
            Q = x0.Q(dVar);
            return Q;
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private static final e f4717f = new e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends f {
        a(int i4, Class cls, int i5) {
            super(i4, cls, i5);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(k.d(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            k.j(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends f {
        b(int i4, Class cls, int i5, int i6) {
            super(i4, cls, i5, i6);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return k.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            k.h(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends f {
        c(int i4, Class cls, int i5, int i6) {
            super(i4, cls, i5, i6);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return m.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            m.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends f {
        d(int i4, Class cls, int i5) {
            super(i4, cls, i5);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(k.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            k.g(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.x0.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* loaded from: classes.dex */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: b, reason: collision with root package name */
        private final WeakHashMap f4718b = new WeakHashMap();

        e() {
        }

        private void b(Map.Entry entry) {
            View view = (View) entry.getKey();
            boolean booleanValue = ((Boolean) entry.getValue()).booleanValue();
            boolean z4 = view.isShown() && view.getWindowVisibility() == 0;
            if (booleanValue != z4) {
                x0.R(view, z4 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z4));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f4718b.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                c(view);
            }
        }

        void d(View view) {
            this.f4718b.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator it = this.f4718b.entrySet().iterator();
                while (it.hasNext()) {
                    b((Map.Entry) it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class f {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final Class f4719b;

        /* renamed from: c, reason: collision with root package name */
        private final int f4720c;

        /* renamed from: d, reason: collision with root package name */
        private final int f4721d;

        f(int i4, Class cls, int i5) {
            this(i4, cls, 0, i5);
        }

        f(int i4, Class cls, int i5, int i6) {
            this.a = i4;
            this.f4719b = cls;
            this.f4721d = i5;
            this.f4720c = i6;
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f4720c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract Object c(View view);

        abstract void d(View view, Object obj);

        Object e(View view) {
            if (b()) {
                return c(view);
            }
            Object tag = view.getTag(this.a);
            if (this.f4719b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        void f(View view, Object obj) {
            if (b()) {
                d(view, obj);
            } else if (g(e(view), obj)) {
                x0.k(view);
                view.setTag(this.a, obj);
                x0.R(view, this.f4721d);
            }
        }

        abstract boolean g(Object obj, Object obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* loaded from: classes.dex */
    private static class h {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements View.OnApplyWindowInsetsListener {
            k1 a = null;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f4722b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ h0 f4723c;

            a(View view, h0 h0Var) {
                this.f4722b = view;
                this.f4723c = h0Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                k1 w2 = k1.w(windowInsets, view);
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 30) {
                    h.a(windowInsets, this.f4722b);
                    if (w2.equals(this.a)) {
                        return this.f4723c.onApplyWindowInsets(view, w2).u();
                    }
                }
                this.a = w2;
                k1 onApplyWindowInsets = this.f4723c.onApplyWindowInsets(view, w2);
                if (i4 >= 30) {
                    return onApplyWindowInsets.u();
                }
                x0.f0(view);
                return onApplyWindowInsets.u();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(x.c.S);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static k1 b(View view, k1 k1Var, Rect rect) {
            WindowInsets u2 = k1Var.u();
            if (u2 != null) {
                return k1.w(view.computeSystemWindowInsets(u2, rect), view);
            }
            rect.setEmpty();
            return k1Var;
        }

        static boolean c(View view, float f4, float f5, boolean z4) {
            return view.dispatchNestedFling(f4, f5, z4);
        }

        static boolean d(View view, float f4, float f5) {
            return view.dispatchNestedPreFling(f4, f5);
        }

        static boolean e(View view, int i4, int i5, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i4, i5, iArr, iArr2);
        }

        static boolean f(View view, int i4, int i5, int i6, int i7, int[] iArr) {
            return view.dispatchNestedScroll(i4, i5, i6, i7, iArr);
        }

        static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        static float i(View view) {
            return view.getElevation();
        }

        public static k1 j(View view) {
            return k1.a.a(view);
        }

        static String k(View view) {
            return view.getTransitionName();
        }

        static float l(View view) {
            return view.getTranslationZ();
        }

        static float m(View view) {
            return view.getZ();
        }

        static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void s(View view, float f4) {
            view.setElevation(f4);
        }

        static void t(View view, boolean z4) {
            view.setNestedScrollingEnabled(z4);
        }

        static void u(View view, h0 h0Var) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(x.c.L, h0Var);
            }
            if (h0Var == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(x.c.S));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, h0Var));
            }
        }

        static void v(View view, String str) {
            view.setTransitionName(str);
        }

        static void w(View view, float f4) {
            view.setTranslationZ(f4);
        }

        static void x(View view, float f4) {
            view.setZ(f4);
        }

        static boolean y(View view, int i4) {
            return view.startNestedScroll(i4);
        }

        static void z(View view) {
            view.stopNestedScroll();
        }
    }

    /* loaded from: classes.dex */
    private static class i {
        public static k1 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            k1 v4 = k1.v(rootWindowInsets);
            v4.s(v4);
            v4.d(view.getRootView());
            return v4;
        }

        static int b(View view) {
            return view.getScrollIndicators();
        }

        static void c(View view, int i4) {
            view.setScrollIndicators(i4);
        }

        static void d(View view, int i4, int i5) {
            view.setScrollIndicators(i4, i5);
        }
    }

    /* loaded from: classes.dex */
    static class j {
        static void a(View view, Collection<View> collection, int i4) {
            view.addKeyboardNavigationClusters(collection, i4);
        }

        public static AutofillId b(View view) {
            return view.getAutofillId();
        }

        static int c(View view) {
            return view.getImportantForAutofill();
        }

        static int d(View view) {
            return view.getNextClusterForwardId();
        }

        static boolean e(View view) {
            return view.hasExplicitFocusable();
        }

        static boolean f(View view) {
            return view.isFocusedByDefault();
        }

        static boolean g(View view) {
            return view.isImportantForAutofill();
        }

        static boolean h(View view) {
            return view.isKeyboardNavigationCluster();
        }

        static View i(View view, View view2, int i4) {
            return view.keyboardNavigationClusterSearch(view2, i4);
        }

        static boolean j(View view) {
            return view.restoreDefaultFocus();
        }

        static void k(View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        static void l(View view, boolean z4) {
            view.setFocusedByDefault(z4);
        }

        static void m(View view, int i4) {
            view.setImportantForAutofill(i4);
        }

        static void n(View view, boolean z4) {
            view.setKeyboardNavigationCluster(z4);
        }

        static void o(View view, int i4) {
            view.setNextClusterForwardId(i4);
        }

        static void p(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k {
        static void a(View view, final p pVar) {
            int i4 = x.c.R;
            androidx.collection.h hVar = (androidx.collection.h) view.getTag(i4);
            if (hVar == null) {
                hVar = new androidx.collection.h();
                view.setTag(i4, hVar);
            }
            Objects.requireNonNull(pVar);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener(pVar) { // from class: androidx.core.view.y0
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    throw null;
                }
            };
            hVar.put(pVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        static void e(View view, p pVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            androidx.collection.h hVar = (androidx.collection.h) view.getTag(x.c.R);
            if (hVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) hVar.get(pVar)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        static <T> T f(View view, int i4) {
            return (T) view.requireViewById(i4);
        }

        static void g(View view, boolean z4) {
            view.setAccessibilityHeading(z4);
        }

        static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        public static void i(View view, f0.a aVar) {
            view.setAutofillId(null);
        }

        static void j(View view, boolean z4) {
            view.setScreenReaderFocusable(z4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class l {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static ContentCaptureSession b(View view) {
            return view.getContentCaptureSession();
        }

        static List<Rect> c(View view) {
            return view.getSystemGestureExclusionRects();
        }

        static void d(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i4, int i5) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i4, i5);
        }

        static void e(View view, g0.a aVar) {
            view.setContentCaptureSession(null);
        }

        static void f(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class m {
        static int a(View view) {
            return view.getImportantForContentCapture();
        }

        static CharSequence b(View view) {
            return view.getStateDescription();
        }

        static boolean c(View view) {
            return view.isImportantForContentCapture();
        }

        static void d(View view, int i4) {
            view.setImportantForContentCapture(i4);
        }

        static void e(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* loaded from: classes.dex */
    private static final class n {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static androidx.core.view.d b(View view, androidx.core.view.d dVar) {
            ContentInfo f4 = dVar.f();
            ContentInfo performReceiveContent = view.performReceiveContent(f4);
            if (performReceiveContent == null) {
                return null;
            }
            return performReceiveContent == f4 ? dVar : androidx.core.view.d.g(performReceiveContent);
        }

        public static void c(View view, String[] strArr, i0 i0Var) {
            if (i0Var == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new o(i0Var));
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class o implements OnReceiveContentListener {
        private final i0 a;

        o(i0 i0Var) {
            this.a = i0Var;
        }

        public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            androidx.core.view.d g4 = androidx.core.view.d.g(contentInfo);
            androidx.core.view.d a = this.a.a(view, g4);
            if (a == null) {
                return null;
            }
            return a == g4 ? contentInfo : a.f();
        }
    }

    /* loaded from: classes.dex */
    public interface p {
    }

    /* loaded from: classes.dex */
    static class q {

        /* renamed from: d, reason: collision with root package name */
        private static final ArrayList f4724d = new ArrayList();
        private WeakHashMap a = null;

        /* renamed from: b, reason: collision with root package name */
        private SparseArray f4725b = null;

        /* renamed from: c, reason: collision with root package name */
        private WeakReference f4726c = null;

        q() {
        }

        static q a(View view) {
            int i4 = x.c.Q;
            q qVar = (q) view.getTag(i4);
            if (qVar != null) {
                return qVar;
            }
            q qVar2 = new q();
            view.setTag(i4, qVar2);
            return qVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View c2 = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (c2 != null) {
                            return c2;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray d() {
            if (this.f4725b == null) {
                this.f4725b = new SparseArray();
            }
            return this.f4725b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            int size;
            ArrayList arrayList = (ArrayList) view.getTag(x.c.R);
            if (arrayList == null || arrayList.size() - 1 < 0) {
                return false;
            }
            androidx.appcompat.app.b0.a(arrayList.get(size));
            throw null;
        }

        private void g() {
            WeakHashMap weakHashMap = this.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f4724d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.a == null) {
                        this.a = new WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = f4724d;
                        View view = (View) ((WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View c2 = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (c2 != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference(c2));
                }
            }
            return c2 != null;
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int indexOfKey;
            WeakReference weakReference2 = this.f4726c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f4726c = new WeakReference(keyEvent);
            SparseArray d3 = d();
            if (keyEvent.getAction() != 1 || (indexOfKey = d3.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) d3.valueAt(indexOfKey);
                d3.removeAt(indexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) d3.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && view.isAttachedToWindow()) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    public static int A(View view) {
        return view.getLayoutDirection();
    }

    public static void A0(View view, CharSequence charSequence) {
        E0().f(view, charSequence);
    }

    public static int B(View view) {
        return view.getMinimumHeight();
    }

    public static void B0(View view, String str) {
        h.v(view, str);
    }

    public static int C(View view) {
        return view.getMinimumWidth();
    }

    public static void C0(View view, float f4) {
        h.w(view, f4);
    }

    public static String[] D(View view) {
        return Build.VERSION.SDK_INT >= 31 ? n.a(view) : (String[]) view.getTag(x.c.N);
    }

    public static boolean D0(View view, int i4) {
        return h.y(view, i4);
    }

    public static ViewParent E(View view) {
        return view.getParentForAccessibility();
    }

    private static f E0() {
        return new c(x.c.P, CharSequence.class, 64, 30);
    }

    public static k1 F(View view) {
        return i.a(view);
    }

    public static void F0(View view) {
        h.z(view);
    }

    public static CharSequence G(View view) {
        return (CharSequence) E0().e(view);
    }

    public static String H(View view) {
        return h.k(view);
    }

    public static float I(View view) {
        return h.l(view);
    }

    public static int J(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static boolean K(View view) {
        return view.hasOverlappingRendering();
    }

    public static boolean L(View view) {
        return view.hasTransientState();
    }

    public static boolean M(View view) {
        Boolean bool = (Boolean) b().e(view);
        return bool != null && bool.booleanValue();
    }

    public static boolean N(View view) {
        return view.isAttachedToWindow();
    }

    public static boolean O(View view) {
        return view.isLaidOut();
    }

    public static boolean P(View view) {
        Boolean bool = (Boolean) h0().e(view);
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ androidx.core.view.d Q(androidx.core.view.d dVar) {
        return dVar;
    }

    static void R(View view, int i4) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z4 = p(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z4) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z4 ? 32 : GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT);
                obtain.setContentChangeTypes(i4);
                if (z4) {
                    obtain.getText().add(p(view));
                    s0(view);
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i4 == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                obtain2.setContentChangeTypes(i4);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(p(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i4);
                } catch (AbstractMethodError e4) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e4);
                }
            }
        }
    }

    public static void S(View view, int i4) {
        view.offsetLeftAndRight(i4);
    }

    public static void T(View view, int i4) {
        view.offsetTopAndBottom(i4);
    }

    public static k1 U(View view, k1 k1Var) {
        WindowInsets u2 = k1Var.u();
        if (u2 != null) {
            WindowInsets b2 = g.b(view, u2);
            if (!b2.equals(u2)) {
                return k1.w(b2, view);
            }
        }
        return k1Var;
    }

    public static void V(View view, e0.w wVar) {
        view.onInitializeAccessibilityNodeInfo(wVar.J0());
    }

    private static f W() {
        return new b(x.c.K, CharSequence.class, 8, 28);
    }

    public static boolean X(View view, int i4, Bundle bundle) {
        return view.performAccessibilityAction(i4, bundle);
    }

    public static androidx.core.view.d Y(View view, androidx.core.view.d dVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + dVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return n.b(view, dVar);
        }
        i0 i0Var = (i0) view.getTag(x.c.M);
        if (i0Var == null) {
            return w(view).onReceiveContent(dVar);
        }
        androidx.core.view.d a3 = i0Var.a(view, dVar);
        if (a3 == null) {
            return null;
        }
        return w(view).onReceiveContent(a3);
    }

    public static void Z(View view) {
        view.postInvalidateOnAnimation();
    }

    public static void a0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    private static f b() {
        return new d(x.c.J, Boolean.class, 28);
    }

    public static void b0(View view, Runnable runnable, long j2) {
        view.postOnAnimationDelayed(runnable, j2);
    }

    private static void c(View view, w.a aVar) {
        k(view);
        d0(aVar.b(), view);
        q(view).add(aVar);
        R(view, 0);
    }

    public static void c0(View view, int i4) {
        d0(i4, view);
        R(view, 0);
    }

    public static f1 d(View view) {
        if (a == null) {
            a = new WeakHashMap();
        }
        f1 f1Var = (f1) a.get(view);
        if (f1Var != null) {
            return f1Var;
        }
        f1 f1Var2 = new f1(view);
        a.put(view, f1Var2);
        return f1Var2;
    }

    private static void d0(int i4, View view) {
        List q4 = q(view);
        for (int i5 = 0; i5 < q4.size(); i5++) {
            if (((w.a) q4.get(i5)).b() == i4) {
                q4.remove(i5);
                return;
            }
        }
    }

    public static k1 e(View view, k1 k1Var, Rect rect) {
        return h.b(view, k1Var, rect);
    }

    public static void e0(View view, w.a aVar, CharSequence charSequence, e0.z zVar) {
        if (zVar == null && charSequence == null) {
            c0(view, aVar.b());
        } else {
            c(view, aVar.a(charSequence, zVar));
        }
    }

    public static k1 f(View view, k1 k1Var) {
        WindowInsets u2 = k1Var.u();
        if (u2 != null) {
            WindowInsets a3 = g.a(view, u2);
            if (!a3.equals(u2)) {
                return k1.w(a3, view);
            }
        }
        return k1Var;
    }

    public static void f0(View view) {
        g.c(view);
    }

    public static boolean g(View view, int i4, int i5, int i6, int i7, int[] iArr) {
        return h.f(view, i4, i5, i6, i7, iArr);
    }

    public static void g0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i4, int i5) {
        if (Build.VERSION.SDK_INT >= 29) {
            l.d(view, context, iArr, attributeSet, typedArray, i4, i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean h(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return q.a(view).b(view, keyEvent);
    }

    private static f h0() {
        return new a(x.c.O, Boolean.class, 28);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return q.a(view).f(keyEvent);
    }

    public static void i0(View view, androidx.core.view.a aVar) {
        if (aVar == null && (n(view) instanceof a.C0026a)) {
            aVar = new androidx.core.view.a();
        }
        s0(view);
        view.setAccessibilityDelegate(aVar == null ? null : aVar.getBridge());
    }

    public static void j(View view) {
        k(view);
    }

    public static void j0(View view, boolean z4) {
        b().f(view, Boolean.valueOf(z4));
    }

    static void k(View view) {
        androidx.core.view.a m4 = m(view);
        if (m4 == null) {
            m4 = new androidx.core.view.a();
        }
        i0(view, m4);
    }

    public static void k0(View view, CharSequence charSequence) {
        W().f(view, charSequence);
        if (charSequence != null) {
            f4717f.a(view);
        } else {
            f4717f.d(view);
        }
    }

    public static int l() {
        return View.generateViewId();
    }

    public static void l0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static androidx.core.view.a m(View view) {
        View.AccessibilityDelegate n4 = n(view);
        if (n4 == null) {
            return null;
        }
        return n4 instanceof a.C0026a ? ((a.C0026a) n4).a : new androidx.core.view.a(n4);
    }

    public static void m0(View view, ColorStateList colorStateList) {
        h.q(view, colorStateList);
    }

    private static View.AccessibilityDelegate n(View view) {
        return Build.VERSION.SDK_INT >= 29 ? l.a(view) : o(view);
    }

    public static void n0(View view, PorterDuff.Mode mode) {
        h.r(view, mode);
    }

    private static View.AccessibilityDelegate o(View view) {
        if (f4714c) {
            return null;
        }
        if (f4713b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f4713b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f4714c = true;
                return null;
            }
        }
        try {
            Object obj = f4713b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f4714c = true;
            return null;
        }
    }

    public static void o0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    public static CharSequence p(View view) {
        return (CharSequence) W().e(view);
    }

    public static void p0(View view, float f4) {
        h.s(view, f4);
    }

    private static List q(View view) {
        int i4 = x.c.H;
        ArrayList arrayList = (ArrayList) view.getTag(i4);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i4, arrayList2);
        return arrayList2;
    }

    public static void q0(View view, boolean z4) {
        view.setHasTransientState(z4);
    }

    public static ColorStateList r(View view) {
        return h.g(view);
    }

    public static void r0(View view, int i4) {
        view.setImportantForAccessibility(i4);
    }

    public static PorterDuff.Mode s(View view) {
        return h.h(view);
    }

    private static void s0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static Rect t(View view) {
        return view.getClipBounds();
    }

    public static void t0(View view, int i4) {
        if (Build.VERSION.SDK_INT >= 26) {
            j.m(view, i4);
        }
    }

    public static Display u(View view) {
        return view.getDisplay();
    }

    public static void u0(View view, int i4) {
        view.setLayoutDirection(i4);
    }

    public static float v(View view) {
        return h.i(view);
    }

    public static void v0(View view, boolean z4) {
        h.t(view, z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static j0 w(View view) {
        return view instanceof j0 ? (j0) view : f4716e;
    }

    public static void w0(View view, h0 h0Var) {
        h.u(view, h0Var);
    }

    public static boolean x(View view) {
        return view.getFitsSystemWindows();
    }

    public static void x0(View view, int i4, int i5, int i6, int i7) {
        view.setPaddingRelative(i4, i5, i6, i7);
    }

    public static int y(View view) {
        return view.getImportantForAccessibility();
    }

    public static void y0(View view, boolean z4) {
        h0().f(view, Boolean.valueOf(z4));
    }

    public static int z(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return j.c(view);
        }
        return 0;
    }

    public static void z0(View view, int i4, int i5) {
        i.d(view, i4, i5);
    }
}
