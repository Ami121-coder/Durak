package e0;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.app.b0;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL31;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import e0.z;
import java.lang.ref.WeakReference;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class w {

    /* renamed from: d, reason: collision with root package name */
    private static int f8915d;
    private final AccessibilityNodeInfo a;

    /* renamed from: b, reason: collision with root package name */
    public int f8916b = -1;

    /* renamed from: c, reason: collision with root package name */
    private int f8917c = -1;

    /* loaded from: classes.dex */
    public static class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;
        public static final a R;
        public static final a S;
        public static final a T;
        public static final a U;
        public static final a V;

        /* renamed from: e, reason: collision with root package name */
        public static final a f8918e = new a(1, null);

        /* renamed from: f, reason: collision with root package name */
        public static final a f8919f = new a(2, null);

        /* renamed from: g, reason: collision with root package name */
        public static final a f8920g = new a(4, null);

        /* renamed from: h, reason: collision with root package name */
        public static final a f8921h = new a(8, null);

        /* renamed from: i, reason: collision with root package name */
        public static final a f8922i = new a(16, null);

        /* renamed from: j, reason: collision with root package name */
        public static final a f8923j = new a(32, null);

        /* renamed from: k, reason: collision with root package name */
        public static final a f8924k = new a(64, null);

        /* renamed from: l, reason: collision with root package name */
        public static final a f8925l = new a(128, null);

        /* renamed from: m, reason: collision with root package name */
        public static final a f8926m = new a(256, null, z.b.class);

        /* renamed from: n, reason: collision with root package name */
        public static final a f8927n = new a(512, null, z.b.class);

        /* renamed from: o, reason: collision with root package name */
        public static final a f8928o = new a(1024, null, z.c.class);

        /* renamed from: p, reason: collision with root package name */
        public static final a f8929p = new a(GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT, null, z.c.class);

        /* renamed from: q, reason: collision with root package name */
        public static final a f8930q = new a(4096, null);

        /* renamed from: r, reason: collision with root package name */
        public static final a f8931r = new a(GL31.GL_SHADER_STORAGE_BARRIER_BIT, null);

        /* renamed from: s, reason: collision with root package name */
        public static final a f8932s = new a(GL20.GL_COLOR_BUFFER_BIT, null);

        /* renamed from: t, reason: collision with root package name */
        public static final a f8933t = new a(GL20.GL_COVERAGE_BUFFER_BIT_NV, null);

        /* renamed from: u, reason: collision with root package name */
        public static final a f8934u = new a(MeshBuilder.MAX_VERTICES, null);

        /* renamed from: v, reason: collision with root package name */
        public static final a f8935v = new a(131072, null, z.g.class);

        /* renamed from: w, reason: collision with root package name */
        public static final a f8936w = new a(262144, null);

        /* renamed from: x, reason: collision with root package name */
        public static final a f8937x = new a(524288, null);

        /* renamed from: y, reason: collision with root package name */
        public static final a f8938y = new a(1048576, null);

        /* renamed from: z, reason: collision with root package name */
        public static final a f8939z = new a(2097152, null, z.h.class);
        final Object a;

        /* renamed from: b, reason: collision with root package name */
        private final int f8940b;

        /* renamed from: c, reason: collision with root package name */
        private final Class f8941c;

        /* renamed from: d, reason: collision with root package name */
        protected final z f8942d;

        static {
            int i4 = Build.VERSION.SDK_INT;
            A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, z.e.class);
            C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            G = new a(i4 >= 29 ? i.a() : null, R.id.accessibilityActionPageUp, null, null, null);
            H = new a(i4 >= 29 ? r.a() : null, R.id.accessibilityActionPageDown, null, null, null);
            I = new a(i4 >= 29 ? s.a() : null, R.id.accessibilityActionPageLeft, null, null, null);
            J = new a(i4 >= 29 ? t.a() : null, R.id.accessibilityActionPageRight, null, null, null);
            K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            L = new a(i4 >= 24 ? u.a() : null, R.id.accessibilityActionSetProgress, null, null, z.f.class);
            M = new a(i4 >= 26 ? v.a() : null, R.id.accessibilityActionMoveWindow, null, null, z.d.class);
            N = new a(i4 >= 28 ? j.a() : null, R.id.accessibilityActionShowTooltip, null, null, null);
            O = new a(i4 >= 28 ? k.a() : null, R.id.accessibilityActionHideTooltip, null, null, null);
            P = new a(i4 >= 30 ? l.a() : null, R.id.accessibilityActionPressAndHold, null, null, null);
            Q = new a(i4 >= 30 ? m.a() : null, R.id.accessibilityActionImeEnter, null, null, null);
            R = new a(i4 >= 32 ? n.a() : null, R.id.ALT, null, null, null);
            S = new a(i4 >= 32 ? o.a() : null, R.id.CTRL, null, null, null);
            T = new a(i4 >= 32 ? p.a() : null, R.id.FUNCTION, null, null, null);
            U = new a(i4 >= 33 ? q.a() : null, R.id.KEYCODE_0, null, null, null);
            V = new a(i4 >= 34 ? d.a() : null, R.id.KEYCODE_3D_MODE, null, null, null);
        }

        public a(int i4, CharSequence charSequence) {
            this(null, i4, charSequence, null, null);
        }

        private a(int i4, CharSequence charSequence, Class cls) {
            this(null, i4, charSequence, null, cls);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        a(Object obj, int i4, CharSequence charSequence, z zVar, Class cls) {
            this.f8940b = i4;
            this.f8942d = zVar;
            if (obj == null) {
                this.a = new AccessibilityNodeInfo.AccessibilityAction(i4, charSequence);
            } else {
                this.a = obj;
            }
            this.f8941c = cls;
        }

        public a a(CharSequence charSequence, z zVar) {
            return new a(null, this.f8940b, charSequence, zVar, this.f8941c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f8942d == null) {
                return false;
            }
            Class cls = this.f8941c;
            if (cls != null) {
                try {
                    b0.a(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    throw null;
                } catch (Exception e4) {
                    Class cls2 = this.f8941c;
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e4);
                }
            }
            return this.f8942d.a(view, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.a;
            return obj2 == null ? aVar.a == null : obj2.equals(aVar.a);
        }

        public int hashCode() {
            Object obj = this.a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String j2 = w.j(this.f8940b);
            if (j2.equals("ACTION_UNKNOWN") && c() != null) {
                j2 = c().toString();
            }
            sb.append(j2);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        public static Object a(int i4, float f4, float f5, float f6) {
            return new AccessibilityNodeInfo.RangeInfo(i4, f4, f5, f6);
        }

        public static CharSequence b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {
        public static f a(boolean z4, int i4, int i5, int i6, int i7, boolean z5, String str, String str2) {
            return new f(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z4).setColumnIndex(i4).setRowIndex(i5).setColumnSpan(i6).setRowSpan(i7).setSelected(z5).setRowTitle(str).setColumnTitle(str2).build());
        }

        public static w b(AccessibilityNodeInfo accessibilityNodeInfo, int i4, int i5) {
            return w.L0(accessibilityNodeInfo.getChild(i4, i5));
        }

        public static String c(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
        }

        public static String d(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
        }

        public static AccessibilityNodeInfo.ExtraRenderingInfo e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExtraRenderingInfo();
        }

        public static w f(AccessibilityNodeInfo accessibilityNodeInfo, int i4) {
            return w.L0(accessibilityNodeInfo.getParent(i4));
        }

        public static String g(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean h(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        public static void i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z4) {
            accessibilityNodeInfo.setTextSelectable(z4);
        }

        public static void j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
            accessibilityNodeInfo.setUniqueId(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static long d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getMinDurationBetweenContentChanges().toMillis();
        }

        public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.hasRequestInitialAccessibilityFocus();
        }

        public static boolean f(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        public static void g(AccessibilityNodeInfo accessibilityNodeInfo, boolean z4) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z4);
        }

        public static void h(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.setBoundsInWindow(rect);
        }

        public static void i(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setContainerTitle(charSequence);
        }

        public static void j(AccessibilityNodeInfo accessibilityNodeInfo, long j2) {
            accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(j2));
        }

        public static void k(AccessibilityNodeInfo accessibilityNodeInfo, View view, boolean z4) {
            accessibilityNodeInfo.setQueryFromAppProcessEnabled(view, z4);
        }

        public static void l(AccessibilityNodeInfo accessibilityNodeInfo, boolean z4) {
            accessibilityNodeInfo.setRequestInitialAccessibilityFocus(z4);
        }
    }

    /* loaded from: classes.dex */
    public static class e {
        final Object a;

        e(Object obj) {
            this.a = obj;
        }

        public static e a(int i4, int i5, boolean z4, int i6) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i4, i5, z4, i6));
        }
    }

    /* loaded from: classes.dex */
    public static class f {
        final Object a;

        f(Object obj) {
            this.a = obj;
        }

        public static f a(int i4, int i5, int i6, int i7, boolean z4, boolean z5) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i4, i5, i6, i7, z4, z5));
        }
    }

    /* loaded from: classes.dex */
    public static class g {
        final Object a;

        g(Object obj) {
            this.a = obj;
        }

        public static g a(int i4, float f4, float f5, float f6) {
            return new g(AccessibilityNodeInfo.RangeInfo.obtain(i4, f4, f5, f6));
        }
    }

    private w(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.a = accessibilityNodeInfo;
    }

    public w(Object obj) {
        this.a = (AccessibilityNodeInfo) obj;
    }

    private boolean F() {
        return !h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int G(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i4)).get())) {
                    return sparseArray.keyAt(i4);
                }
            }
        }
        int i5 = f8915d;
        f8915d = i5 + 1;
        return i5;
    }

    public static w K0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new w(accessibilityNodeInfo);
    }

    static w L0(Object obj) {
        if (obj != null) {
            return new w(obj);
        }
        return null;
    }

    public static w Y() {
        return K0(AccessibilityNodeInfo.obtain());
    }

    public static w Z(View view) {
        return K0(AccessibilityNodeInfo.obtain(view));
    }

    public static w a0(w wVar) {
        return K0(AccessibilityNodeInfo.obtain(wVar.a));
    }

    private void e(ClickableSpan clickableSpan, Spanned spanned, int i4) {
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i4));
    }

    private void e0(View view) {
        SparseArray z4 = z(view);
        if (z4 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i4 = 0; i4 < z4.size(); i4++) {
                if (((WeakReference) z4.valueAt(i4)).get() == null) {
                    arrayList.add(Integer.valueOf(i4));
                }
            }
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                z4.remove(((Integer) arrayList.get(i5)).intValue());
            }
        }
    }

    private void g() {
        this.a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private void g0(int i4, boolean z4) {
        Bundle v4 = v();
        if (v4 != null) {
            int i5 = v4.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i4);
            if (!z4) {
                i4 = 0;
            }
            v4.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i4 | i5);
        }
    }

    private List h(String str) {
        ArrayList<Integer> integerArrayList = this.a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    static String j(int i4) {
        if (i4 == 1) {
            return "ACTION_FOCUS";
        }
        if (i4 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i4) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT /* 2048 */:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case GL31.GL_SHADER_STORAGE_BARRIER_BIT /* 8192 */:
                return "ACTION_SCROLL_BACKWARD";
            case GL20.GL_COLOR_BUFFER_BIT /* 16384 */:
                return "ACTION_COPY";
            case GL20.GL_COVERAGE_BUFFER_BIT_NV /* 32768 */:
                return "ACTION_PASTE";
            case MeshBuilder.MAX_VERTICES /* 65536 */:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.KEYCODE_3D_MODE:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i4) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i4) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i4) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.ALT:
                                        return "ACTION_DRAG_START";
                                    case R.id.CTRL:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.FUNCTION:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean l(int i4) {
        Bundle v4 = v();
        return v4 != null && (v4.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i4) == i4;
    }

    public static ClickableSpan[] r(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray x(View view) {
        SparseArray z4 = z(view);
        if (z4 != null) {
            return z4;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(x.c.I, sparseArray);
        return sparseArray;
    }

    private SparseArray z(View view) {
        return (SparseArray) view.getTag(x.c.I);
    }

    public CharSequence A() {
        return Build.VERSION.SDK_INT >= 30 ? b.b(this.a) : this.a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void A0(View view, int i4) {
        this.f8916b = i4;
        this.a.setParent(view, i4);
    }

    public CharSequence B() {
        if (!F()) {
            return this.a.getText();
        }
        List h4 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List h5 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List h6 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List h7 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.a.getText(), 0, this.a.getText().length()));
        for (int i4 = 0; i4 < h4.size(); i4++) {
            spannableString.setSpan(new e0.a(((Integer) h7.get(i4)).intValue(), this, v().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) h4.get(i4)).intValue(), ((Integer) h5.get(i4)).intValue(), ((Integer) h6.get(i4)).intValue());
        }
        return spannableString;
    }

    public void B0(g gVar) {
        this.a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) gVar.a);
    }

    public CharSequence C() {
        return Build.VERSION.SDK_INT >= 28 ? e0.g.a(this.a) : this.a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void C0(boolean z4) {
        if (Build.VERSION.SDK_INT >= 28) {
            e0.d.a(this.a, z4);
        } else {
            g0(1, z4);
        }
    }

    public String D() {
        return Build.VERSION.SDK_INT >= 33 ? c.g(this.a) : this.a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void D0(boolean z4) {
        this.a.setScrollable(z4);
    }

    public String E() {
        return this.a.getViewIdResourceName();
    }

    public void E0(boolean z4) {
        this.a.setSelected(z4);
    }

    public void F0(View view) {
        this.f8917c = -1;
        this.a.setSource(view);
    }

    public void G0(View view, int i4) {
        this.f8917c = i4;
        this.a.setSource(view, i4);
    }

    public boolean H() {
        return Build.VERSION.SDK_INT >= 34 ? d.f(this.a) : l(64);
    }

    public void H0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.c(this.a, charSequence);
        } else {
            this.a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean I() {
        return this.a.isAccessibilityFocused();
    }

    public void I0(boolean z4) {
        this.a.setVisibleToUser(z4);
    }

    public boolean J() {
        return this.a.isCheckable();
    }

    public AccessibilityNodeInfo J0() {
        return this.a;
    }

    public boolean K() {
        return this.a.isChecked();
    }

    public boolean L() {
        return this.a.isClickable();
    }

    public boolean M() {
        return this.a.isContextClickable();
    }

    public boolean N() {
        return this.a.isEnabled();
    }

    public boolean O() {
        return this.a.isFocusable();
    }

    public boolean P() {
        return this.a.isFocused();
    }

    public boolean Q() {
        return l(67108864);
    }

    public boolean R() {
        if (Build.VERSION.SDK_INT >= 24) {
            return e0.c.a(this.a);
        }
        return true;
    }

    public boolean S() {
        return this.a.isLongClickable();
    }

    public boolean T() {
        return this.a.isPassword();
    }

    public boolean U() {
        return this.a.isScrollable();
    }

    public boolean V() {
        return this.a.isSelected();
    }

    public boolean W() {
        return Build.VERSION.SDK_INT >= 33 ? c.h(this.a) : l(8388608);
    }

    public boolean X() {
        return this.a.isVisibleToUser();
    }

    public void a(int i4) {
        this.a.addAction(i4);
    }

    public void b(a aVar) {
        this.a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.a);
    }

    public boolean b0(int i4, Bundle bundle) {
        return this.a.performAction(i4, bundle);
    }

    public void c(View view) {
        this.a.addChild(view);
    }

    public void c0() {
    }

    public void d(View view, int i4) {
        this.a.addChild(view, i4);
    }

    public boolean d0(a aVar) {
        return this.a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        if (accessibilityNodeInfo == null) {
            if (wVar.a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(wVar.a)) {
            return false;
        }
        return this.f8917c == wVar.f8917c && this.f8916b == wVar.f8916b;
    }

    public void f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            g();
            e0(view);
            ClickableSpan[] r4 = r(charSequence);
            if (r4 == null || r4.length <= 0) {
                return;
            }
            v().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", x.c.a);
            SparseArray x4 = x(view);
            for (int i4 = 0; i4 < r4.length; i4++) {
                int G = G(r4[i4], x4);
                x4.put(G, new WeakReference(r4[i4]));
                e(r4[i4], (Spanned) charSequence, G);
            }
        }
    }

    public void f0(boolean z4) {
        this.a.setAccessibilityFocused(z4);
    }

    public void h0(Rect rect) {
        this.a.setBoundsInParent(rect);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public List i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.a.getActionList();
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(new a(actionList.get(i4)));
        }
        return arrayList;
    }

    public void i0(Rect rect) {
        this.a.setBoundsInScreen(rect);
    }

    public void j0(boolean z4) {
        this.a.setCanOpenPopup(z4);
    }

    public int k() {
        return this.a.getActions();
    }

    public void k0(boolean z4) {
        this.a.setCheckable(z4);
    }

    public void l0(boolean z4) {
        this.a.setChecked(z4);
    }

    public void m(Rect rect) {
        this.a.getBoundsInParent(rect);
    }

    public void m0(CharSequence charSequence) {
        this.a.setClassName(charSequence);
    }

    public void n(Rect rect) {
        this.a.getBoundsInScreen(rect);
    }

    public void n0(boolean z4) {
        this.a.setClickable(z4);
    }

    public void o(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.a, rect);
            return;
        }
        Rect rect2 = (Rect) this.a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void o0(Object obj) {
        this.a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).a);
    }

    public int p() {
        return this.a.getChildCount();
    }

    public void p0(Object obj) {
        this.a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).a);
    }

    public CharSequence q() {
        return this.a.getClassName();
    }

    public void q0(CharSequence charSequence) {
        this.a.setContentDescription(charSequence);
    }

    public void r0(boolean z4) {
        this.a.setEnabled(z4);
    }

    public CharSequence s() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.a) : this.a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void s0(boolean z4) {
        this.a.setFocusable(z4);
    }

    public CharSequence t() {
        return this.a.getContentDescription();
    }

    public void t0(boolean z4) {
        this.a.setFocused(z4);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m(rect);
        sb.append("; boundsInParent: " + rect);
        n(rect);
        sb.append("; boundsInScreen: " + rect);
        o(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(y());
        sb.append("; className: ");
        sb.append(q());
        sb.append("; text: ");
        sb.append(B());
        sb.append("; error: ");
        sb.append(u());
        sb.append("; maxTextLength: ");
        sb.append(w());
        sb.append("; stateDescription: ");
        sb.append(A());
        sb.append("; contentDescription: ");
        sb.append(t());
        sb.append("; tooltipText: ");
        sb.append(C());
        sb.append("; viewIdResName: ");
        sb.append(E());
        sb.append("; uniqueId: ");
        sb.append(D());
        sb.append("; checkable: ");
        sb.append(J());
        sb.append("; checked: ");
        sb.append(K());
        sb.append("; focusable: ");
        sb.append(O());
        sb.append("; focused: ");
        sb.append(P());
        sb.append("; selected: ");
        sb.append(V());
        sb.append("; clickable: ");
        sb.append(L());
        sb.append("; longClickable: ");
        sb.append(S());
        sb.append("; contextClickable: ");
        sb.append(M());
        sb.append("; enabled: ");
        sb.append(N());
        sb.append("; password: ");
        sb.append(T());
        sb.append("; scrollable: " + U());
        sb.append("; containerTitle: ");
        sb.append(s());
        sb.append("; granularScrollingSupported: ");
        sb.append(Q());
        sb.append("; importantForAccessibility: ");
        sb.append(R());
        sb.append("; visible: ");
        sb.append(X());
        sb.append("; isTextSelectable: ");
        sb.append(W());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(H());
        sb.append("; [");
        List i4 = i();
        for (int i5 = 0; i5 < i4.size(); i5++) {
            a aVar = (a) i4.get(i5);
            String j2 = j(aVar.b());
            if (j2.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                j2 = aVar.c().toString();
            }
            sb.append(j2);
            if (i5 != i4.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public CharSequence u() {
        return this.a.getError();
    }

    public void u0(boolean z4) {
        if (Build.VERSION.SDK_INT >= 28) {
            e0.f.a(this.a, z4);
        } else {
            g0(2, z4);
        }
    }

    public Bundle v() {
        return this.a.getExtras();
    }

    public void v0(boolean z4) {
        if (Build.VERSION.SDK_INT >= 24) {
            h.a(this.a, z4);
        }
    }

    public int w() {
        return this.a.getMaxTextLength();
    }

    public void w0(boolean z4) {
        this.a.setLongClickable(z4);
    }

    public void x0(CharSequence charSequence) {
        this.a.setPackageName(charSequence);
    }

    public CharSequence y() {
        return this.a.getPackageName();
    }

    public void y0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            e0.e.a(this.a, charSequence);
        } else {
            this.a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public void z0(View view) {
        this.f8916b = -1;
        this.a.setParent(view);
    }
}
