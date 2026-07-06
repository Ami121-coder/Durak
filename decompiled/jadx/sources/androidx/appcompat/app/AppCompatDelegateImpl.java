package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.b;
import androidx.appcompat.view.f;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.a1;
import androidx.appcompat.widget.p0;
import androidx.appcompat.widget.z0;
import androidx.core.content.res.h;
import androidx.core.view.f1;
import androidx.core.view.h0;
import androidx.core.view.h1;
import androidx.core.view.k1;
import androidx.core.view.u;
import androidx.core.view.x0;
import androidx.lifecycle.Lifecycle;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL31;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends androidx.appcompat.app.d implements e.a, LayoutInflater.Factory2 {

    /* renamed from: k0, reason: collision with root package name */
    private static final androidx.collection.h f2119k0 = new androidx.collection.h();

    /* renamed from: l0, reason: collision with root package name */
    private static final boolean f2120l0 = false;

    /* renamed from: m0, reason: collision with root package name */
    private static final int[] f2121m0 = {R.attr.windowBackground};

    /* renamed from: n0, reason: collision with root package name */
    private static final boolean f2122n0 = !"robolectric".equals(Build.FINGERPRINT);
    private boolean A;
    private boolean B;
    ViewGroup C;
    private TextView D;
    private View E;
    private boolean F;
    private boolean G;
    boolean H;
    boolean I;
    boolean J;
    boolean K;
    boolean L;
    private boolean M;
    private PanelFeatureState[] N;
    private PanelFeatureState O;
    private boolean P;
    private boolean Q;
    private boolean R;
    boolean S;
    private Configuration T;
    private int U;
    private int V;
    private int W;
    private boolean X;
    private n Y;
    private n Z;

    /* renamed from: a0, reason: collision with root package name */
    boolean f2123a0;

    /* renamed from: b0, reason: collision with root package name */
    int f2124b0;

    /* renamed from: c0, reason: collision with root package name */
    private final Runnable f2125c0;

    /* renamed from: d0, reason: collision with root package name */
    private boolean f2126d0;

    /* renamed from: e0, reason: collision with root package name */
    private Rect f2127e0;

    /* renamed from: f0, reason: collision with root package name */
    private Rect f2128f0;

    /* renamed from: g0, reason: collision with root package name */
    private v f2129g0;

    /* renamed from: h0, reason: collision with root package name */
    private w f2130h0;

    /* renamed from: i0, reason: collision with root package name */
    private OnBackInvokedDispatcher f2131i0;

    /* renamed from: j0, reason: collision with root package name */
    private OnBackInvokedCallback f2132j0;

    /* renamed from: k, reason: collision with root package name */
    final Object f2133k;

    /* renamed from: l, reason: collision with root package name */
    final Context f2134l;

    /* renamed from: m, reason: collision with root package name */
    Window f2135m;

    /* renamed from: n, reason: collision with root package name */
    private l f2136n;

    /* renamed from: o, reason: collision with root package name */
    final androidx.appcompat.app.b f2137o;

    /* renamed from: p, reason: collision with root package name */
    ActionBar f2138p;

    /* renamed from: q, reason: collision with root package name */
    MenuInflater f2139q;

    /* renamed from: r, reason: collision with root package name */
    private CharSequence f2140r;

    /* renamed from: s, reason: collision with root package name */
    private androidx.appcompat.widget.t f2141s;

    /* renamed from: t, reason: collision with root package name */
    private f f2142t;

    /* renamed from: u, reason: collision with root package name */
    private q f2143u;

    /* renamed from: v, reason: collision with root package name */
    androidx.appcompat.view.b f2144v;

    /* renamed from: w, reason: collision with root package name */
    ActionBarContextView f2145w;

    /* renamed from: x, reason: collision with root package name */
    PopupWindow f2146x;

    /* renamed from: y, reason: collision with root package name */
    Runnable f2147y;

    /* renamed from: z, reason: collision with root package name */
    f1 f2148z;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class PanelFeatureState {
        int a;

        /* renamed from: b, reason: collision with root package name */
        int f2149b;

        /* renamed from: c, reason: collision with root package name */
        int f2150c;

        /* renamed from: d, reason: collision with root package name */
        int f2151d;

        /* renamed from: e, reason: collision with root package name */
        int f2152e;

        /* renamed from: f, reason: collision with root package name */
        int f2153f;

        /* renamed from: g, reason: collision with root package name */
        ViewGroup f2154g;

        /* renamed from: h, reason: collision with root package name */
        View f2155h;

        /* renamed from: i, reason: collision with root package name */
        View f2156i;

        /* renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.e f2157j;

        /* renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.c f2158k;

        /* renamed from: l, reason: collision with root package name */
        Context f2159l;

        /* renamed from: m, reason: collision with root package name */
        boolean f2160m;

        /* renamed from: n, reason: collision with root package name */
        boolean f2161n;

        /* renamed from: o, reason: collision with root package name */
        boolean f2162o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f2163p;

        /* renamed from: q, reason: collision with root package name */
        boolean f2164q = false;

        /* renamed from: r, reason: collision with root package name */
        boolean f2165r;

        /* renamed from: s, reason: collision with root package name */
        Bundle f2166s;

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"\u0002"})
        /* loaded from: classes.dex */
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();

            /* renamed from: b, reason: collision with root package name */
            int f2167b;

            /* renamed from: c, reason: collision with root package name */
            boolean f2168c;

            /* renamed from: d, reason: collision with root package name */
            Bundle f2169d;

            /* loaded from: classes.dex */
            class a implements Parcelable.ClassLoaderCreator {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.a(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i4) {
                    return new SavedState[i4];
                }
            }

            SavedState() {
            }

            static SavedState a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f2167b = parcel.readInt();
                boolean z4 = parcel.readInt() == 1;
                savedState.f2168c = z4;
                if (z4) {
                    savedState.f2169d = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i4) {
                parcel.writeInt(this.f2167b);
                parcel.writeInt(this.f2168c ? 1 : 0);
                if (this.f2168c) {
                    parcel.writeBundle(this.f2169d);
                }
            }
        }

        PanelFeatureState(int i4) {
            this.a = i4;
        }

        androidx.appcompat.view.menu.k a(j.a aVar) {
            if (this.f2157j == null) {
                return null;
            }
            if (this.f2158k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f2159l, g.g.f9153l);
                this.f2158k = cVar;
                cVar.c(aVar);
                this.f2157j.b(this.f2158k);
            }
            return this.f2158k.j(this.f2154g);
        }

        public boolean b() {
            if (this.f2155h == null) {
                return false;
            }
            return this.f2156i != null || this.f2158k.e().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f2157j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.P(this.f2158k);
            }
            this.f2157j = eVar;
            if (eVar == null || (cVar = this.f2158k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(g.a.a, typedValue, true);
            int i4 = typedValue.resourceId;
            if (i4 != 0) {
                newTheme.applyStyle(i4, true);
            }
            newTheme.resolveAttribute(g.a.D, typedValue, true);
            int i5 = typedValue.resourceId;
            if (i5 != 0) {
                newTheme.applyStyle(i5, true);
            } else {
                newTheme.applyStyle(g.i.f9178b, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.f2159l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(g.j.A0);
            this.f2149b = obtainStyledAttributes.getResourceId(g.j.D0, 0);
            this.f2153f = obtainStyledAttributes.getResourceId(g.j.C0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f2124b0 & 1) != 0) {
                appCompatDelegateImpl.g0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f2124b0 & 4096) != 0) {
                appCompatDelegateImpl2.g0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.f2123a0 = false;
            appCompatDelegateImpl3.f2124b0 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements h0 {
        b() {
        }

        @Override // androidx.core.view.h0
        public k1 onApplyWindowInsets(View view, k1 k1Var) {
            int k4 = k1Var.k();
            int d12 = AppCompatDelegateImpl.this.d1(k1Var, null);
            if (k4 != d12) {
                k1Var = k1Var.p(k1Var.i(), d12, k1Var.j(), k1Var.h());
            }
            return x0.U(view, k1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.e0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* loaded from: classes.dex */
        class a extends h1 {
            a() {
            }

            @Override // androidx.core.view.g1
            public void b(View view) {
                AppCompatDelegateImpl.this.f2145w.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f2148z.h(null);
                AppCompatDelegateImpl.this.f2148z = null;
            }

            @Override // androidx.core.view.h1, androidx.core.view.g1
            public void c(View view) {
                AppCompatDelegateImpl.this.f2145w.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.f2146x.showAtLocation(appCompatDelegateImpl.f2145w, 55, 0, 0);
            AppCompatDelegateImpl.this.h0();
            if (!AppCompatDelegateImpl.this.S0()) {
                AppCompatDelegateImpl.this.f2145w.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f2145w.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.f2145w.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f2148z = x0.d(appCompatDelegateImpl2.f2145w).b(1.0f);
                AppCompatDelegateImpl.this.f2148z.h(new a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e extends h1 {
        e() {
        }

        @Override // androidx.core.view.g1
        public void b(View view) {
            AppCompatDelegateImpl.this.f2145w.setAlpha(1.0f);
            AppCompatDelegateImpl.this.f2148z.h(null);
            AppCompatDelegateImpl.this.f2148z = null;
        }

        @Override // androidx.core.view.h1, androidx.core.view.g1
        public void c(View view) {
            AppCompatDelegateImpl.this.f2145w.setVisibility(0);
            if (AppCompatDelegateImpl.this.f2145w.getParent() instanceof View) {
                x0.f0((View) AppCompatDelegateImpl.this.f2145w.getParent());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z4) {
            AppCompatDelegateImpl.this.X(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback t02 = AppCompatDelegateImpl.this.t0();
            if (t02 == null) {
                return true;
            }
            t02.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements b.a {
        private b.a a;

        /* loaded from: classes.dex */
        class a extends h1 {
            a() {
            }

            @Override // androidx.core.view.g1
            public void b(View view) {
                AppCompatDelegateImpl.this.f2145w.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.f2146x;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f2145w.getParent() instanceof View) {
                    x0.f0((View) AppCompatDelegateImpl.this.f2145w.getParent());
                }
                AppCompatDelegateImpl.this.f2145w.k();
                AppCompatDelegateImpl.this.f2148z.h(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f2148z = null;
                x0.f0(appCompatDelegateImpl2.C);
            }
        }

        public g(b.a aVar) {
            this.a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.a.a(bVar);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f2146x != null) {
                appCompatDelegateImpl.f2135m.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f2147y);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f2145w != null) {
                appCompatDelegateImpl2.h0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f2148z = x0.d(appCompatDelegateImpl3.f2145w).b(0.0f);
                AppCompatDelegateImpl.this.f2148z.h(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            androidx.appcompat.app.b bVar2 = appCompatDelegateImpl4.f2137o;
            if (bVar2 != null) {
                bVar2.c(appCompatDelegateImpl4.f2144v);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f2144v = null;
            x0.f0(appCompatDelegateImpl5.C);
            AppCompatDelegateImpl.this.b1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.a.c(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, Menu menu) {
            x0.f0(AppCompatDelegateImpl.this.C);
            return this.a.d(bVar, menu);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class i {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales;
            LocaleList locales2;
            boolean equals;
            locales = configuration.getLocales();
            locales2 = configuration2.getLocales();
            equals = locales.equals(locales2);
            if (equals) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static androidx.core.os.i b(Configuration configuration) {
            LocaleList locales;
            String languageTags;
            locales = configuration.getLocales();
            languageTags = locales.toLanguageTags();
            return androidx.core.os.i.c(languageTags);
        }

        public static void c(androidx.core.os.i iVar) {
            LocaleList forLanguageTags;
            forLanguageTags = LocaleList.forLanguageTags(iVar.h());
            LocaleList.setDefault(forLanguageTags);
        }

        static void d(Configuration configuration, androidx.core.os.i iVar) {
            LocaleList forLanguageTags;
            forLanguageTags = LocaleList.forLanguageTags(iVar.h());
            configuration.setLocales(forLanguageTags);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class j {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            i4 = configuration.colorMode;
            int i12 = i4 & 3;
            i5 = configuration2.colorMode;
            if (i12 != (i5 & 3)) {
                i10 = configuration3.colorMode;
                i11 = configuration2.colorMode;
                configuration3.colorMode = i10 | (i11 & 3);
            }
            i6 = configuration.colorMode;
            int i13 = i6 & 12;
            i7 = configuration2.colorMode;
            if (i13 != (i7 & 12)) {
                i8 = configuration3.colorMode;
                i9 = configuration2.colorMode;
                configuration3.colorMode = i8 | (i9 & 12);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k {
        static OnBackInvokedDispatcher a(Activity activity) {
            OnBackInvokedDispatcher onBackInvokedDispatcher;
            onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            return onBackInvokedDispatcher;
        }

        static OnBackInvokedCallback b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.s
                public final void onBackInvoked() {
                    AppCompatDelegateImpl.this.B0();
                }
            };
            androidx.appcompat.app.o.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.o.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.n.a(obj2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class l extends androidx.appcompat.view.i {

        /* renamed from: c, reason: collision with root package name */
        private boolean f2174c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f2175d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f2176e;

        l(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f2175d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f2175d = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f2174c = true;
                callback.onContentChanged();
            } finally {
                this.f2174c = false;
            }
        }

        public void d(Window.Callback callback, int i4, Menu menu) {
            try {
                this.f2176e = true;
                callback.onPanelClosed(i4, menu);
            } finally {
                this.f2176e = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f2175d ? a().dispatchKeyEvent(keyEvent) : AppCompatDelegateImpl.this.f0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.E0(keyEvent.getKeyCode(), keyEvent);
        }

        final ActionMode e(ActionMode.Callback callback) {
            f.a aVar = new f.a(AppCompatDelegateImpl.this.f2134l, callback);
            androidx.appcompat.view.b V0 = AppCompatDelegateImpl.this.V0(aVar);
            if (V0 != null) {
                return aVar.e(V0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f2174c) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i4, Menu menu) {
            if (i4 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i4, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i4) {
            return super.onCreatePanelView(i4);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i4, Menu menu) {
            super.onMenuOpened(i4, menu);
            AppCompatDelegateImpl.this.H0(i4);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i4, Menu menu) {
            if (this.f2176e) {
                a().onPanelClosed(i4, menu);
            } else {
                super.onPanelClosed(i4, menu);
                AppCompatDelegateImpl.this.I0(i4);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i4, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i4 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.b0(true);
            }
            boolean onPreparePanel = super.onPreparePanel(i4, view, menu);
            if (eVar != null) {
                eVar.b0(false);
            }
            return onPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i4) {
            androidx.appcompat.view.menu.e eVar;
            PanelFeatureState r0 = AppCompatDelegateImpl.this.r0(0, true);
            if (r0 == null || (eVar = r0.f2157j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i4);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i4);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i4) {
            return (AppCompatDelegateImpl.this.z0() && i4 == 0) ? e(callback) : super.onWindowStartingActionMode(callback, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class m extends n {

        /* renamed from: c, reason: collision with root package name */
        private final PowerManager f2178c;

        m(Context context) {
            super();
            this.f2178c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public int c() {
            return h.a(this.f2178c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public void d() {
            AppCompatDelegateImpl.this.R();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public abstract class n {
        private BroadcastReceiver a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                n.this.d();
            }
        }

        n() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f2134l.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter b2 = b();
            if (b2 == null || b2.countActions() == 0) {
                return;
            }
            if (this.a == null) {
                this.a = new a();
            }
            AppCompatDelegateImpl.this.f2134l.registerReceiver(this.a, b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class o extends n {

        /* renamed from: c, reason: collision with root package name */
        private final a0 f2181c;

        o(a0 a0Var) {
            super();
            this.f2181c = a0Var;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public int c() {
            return this.f2181c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public void d() {
            AppCompatDelegateImpl.this.R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class p extends ContentFrameLayout {
        public p(Context context) {
            super(context);
        }

        private boolean b(int i4, int i5) {
            return i4 < -5 || i5 < -5 || i4 > getWidth() + 5 || i5 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.f0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.Z(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i4) {
            setBackgroundDrawable(h.a.b(getContext(), i4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class q implements j.a {
        q() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z4) {
            androidx.appcompat.view.menu.e D = eVar.D();
            boolean z5 = D != eVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z5) {
                eVar = D;
            }
            PanelFeatureState k02 = appCompatDelegateImpl.k0(eVar);
            if (k02 != null) {
                if (!z5) {
                    AppCompatDelegateImpl.this.a0(k02, z4);
                } else {
                    AppCompatDelegateImpl.this.W(k02.a, k02, D);
                    AppCompatDelegateImpl.this.a0(k02, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback t02;
            if (eVar != eVar.D()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.H || (t02 = appCompatDelegateImpl.t0()) == null || AppCompatDelegateImpl.this.S) {
                return true;
            }
            t02.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Activity activity, androidx.appcompat.app.b bVar) {
        this(activity, null, bVar, activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Dialog dialog, androidx.appcompat.app.b bVar) {
        this(dialog.getContext(), dialog.getWindow(), bVar, dialog);
    }

    private AppCompatDelegateImpl(Context context, Window window, androidx.appcompat.app.b bVar, Object obj) {
        AppCompatActivity Y0;
        this.f2148z = null;
        this.A = true;
        this.U = -100;
        this.f2125c0 = new a();
        this.f2134l = context;
        this.f2137o = bVar;
        this.f2133k = obj;
        if (this.U == -100 && (obj instanceof Dialog) && (Y0 = Y0()) != null) {
            this.U = Y0.E().n();
        }
        if (this.U == -100) {
            androidx.collection.h hVar = f2119k0;
            Integer num = (Integer) hVar.get(obj.getClass().getName());
            if (num != null) {
                this.U = num.intValue();
                hVar.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            T(window);
        }
        androidx.appcompat.widget.g.h();
    }

    private boolean D0(int i4, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState r0 = r0(i4, true);
        if (r0.f2162o) {
            return false;
        }
        return N0(r0, keyEvent);
    }

    private boolean G0(int i4, KeyEvent keyEvent) {
        boolean z4;
        androidx.appcompat.widget.t tVar;
        if (this.f2144v != null) {
            return false;
        }
        boolean z5 = true;
        PanelFeatureState r0 = r0(i4, true);
        if (i4 != 0 || (tVar = this.f2141s) == null || !tVar.a() || ViewConfiguration.get(this.f2134l).hasPermanentMenuKey()) {
            boolean z6 = r0.f2162o;
            if (z6 || r0.f2161n) {
                a0(r0, true);
                z5 = z6;
            } else {
                if (r0.f2160m) {
                    if (r0.f2165r) {
                        r0.f2160m = false;
                        z4 = N0(r0, keyEvent);
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        K0(r0, keyEvent);
                    }
                }
                z5 = false;
            }
        } else if (this.f2141s.e()) {
            z5 = this.f2141s.b();
        } else {
            if (!this.S && N0(r0, keyEvent)) {
                z5 = this.f2141s.c();
            }
            z5 = false;
        }
        if (z5) {
            AudioManager audioManager = (AudioManager) this.f2134l.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void K0(androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.K0(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.KeyEvent):void");
    }

    private boolean M0(PanelFeatureState panelFeatureState, int i4, KeyEvent keyEvent, int i5) {
        androidx.appcompat.view.menu.e eVar;
        boolean z4 = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f2160m || N0(panelFeatureState, keyEvent)) && (eVar = panelFeatureState.f2157j) != null) {
            z4 = eVar.performShortcut(i4, keyEvent, i5);
        }
        if (z4 && (i5 & 1) == 0 && this.f2141s == null) {
            a0(panelFeatureState, true);
        }
        return z4;
    }

    private boolean N0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        androidx.appcompat.widget.t tVar;
        androidx.appcompat.widget.t tVar2;
        androidx.appcompat.widget.t tVar3;
        if (this.S) {
            return false;
        }
        if (panelFeatureState.f2160m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.O;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            a0(panelFeatureState2, false);
        }
        Window.Callback t02 = t0();
        if (t02 != null) {
            panelFeatureState.f2156i = t02.onCreatePanelView(panelFeatureState.a);
        }
        int i4 = panelFeatureState.a;
        boolean z4 = i4 == 0 || i4 == 108;
        if (z4 && (tVar3 = this.f2141s) != null) {
            tVar3.f();
        }
        if (panelFeatureState.f2156i == null) {
            if (z4) {
                L0();
            }
            androidx.appcompat.view.menu.e eVar = panelFeatureState.f2157j;
            if (eVar == null || panelFeatureState.f2165r) {
                if (eVar == null && (!x0(panelFeatureState) || panelFeatureState.f2157j == null)) {
                    return false;
                }
                if (z4 && this.f2141s != null) {
                    if (this.f2142t == null) {
                        this.f2142t = new f();
                    }
                    this.f2141s.d(panelFeatureState.f2157j, this.f2142t);
                }
                panelFeatureState.f2157j.e0();
                if (!t02.onCreatePanelMenu(panelFeatureState.a, panelFeatureState.f2157j)) {
                    panelFeatureState.c(null);
                    if (z4 && (tVar = this.f2141s) != null) {
                        tVar.d(null, this.f2142t);
                    }
                    return false;
                }
                panelFeatureState.f2165r = false;
            }
            panelFeatureState.f2157j.e0();
            Bundle bundle = panelFeatureState.f2166s;
            if (bundle != null) {
                panelFeatureState.f2157j.Q(bundle);
                panelFeatureState.f2166s = null;
            }
            if (!t02.onPreparePanel(0, panelFeatureState.f2156i, panelFeatureState.f2157j)) {
                if (z4 && (tVar2 = this.f2141s) != null) {
                    tVar2.d(null, this.f2142t);
                }
                panelFeatureState.f2157j.d0();
                return false;
            }
            boolean z5 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f2163p = z5;
            panelFeatureState.f2157j.setQwertyMode(z5);
            panelFeatureState.f2157j.d0();
        }
        panelFeatureState.f2160m = true;
        panelFeatureState.f2161n = false;
        this.O = panelFeatureState;
        return true;
    }

    private void O0(boolean z4) {
        androidx.appcompat.widget.t tVar = this.f2141s;
        if (tVar == null || !tVar.a() || (ViewConfiguration.get(this.f2134l).hasPermanentMenuKey() && !this.f2141s.g())) {
            PanelFeatureState r0 = r0(0, true);
            r0.f2164q = true;
            a0(r0, false);
            K0(r0, null);
            return;
        }
        Window.Callback t02 = t0();
        if (this.f2141s.e() && z4) {
            this.f2141s.b();
            if (this.S) {
                return;
            }
            t02.onPanelClosed(108, r0(0, true).f2157j);
            return;
        }
        if (t02 == null || this.S) {
            return;
        }
        if (this.f2123a0 && (this.f2124b0 & 1) != 0) {
            this.f2135m.getDecorView().removeCallbacks(this.f2125c0);
            this.f2125c0.run();
        }
        PanelFeatureState r02 = r0(0, true);
        androidx.appcompat.view.menu.e eVar = r02.f2157j;
        if (eVar == null || r02.f2165r || !t02.onPreparePanel(0, r02.f2156i, eVar)) {
            return;
        }
        t02.onMenuOpened(108, r02.f2157j);
        this.f2141s.c();
    }

    private boolean P(boolean z4) {
        return Q(z4, true);
    }

    private int P0(int i4) {
        if (i4 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i4 != 9) {
            return i4;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean Q(boolean z4, boolean z5) {
        if (this.S) {
            return false;
        }
        int V = V();
        int A0 = A0(this.f2134l, V);
        androidx.core.os.i U = Build.VERSION.SDK_INT < 33 ? U(this.f2134l) : null;
        if (!z5 && U != null) {
            U = q0(this.f2134l.getResources().getConfiguration());
        }
        boolean a12 = a1(A0, U, z4);
        if (V == 0) {
            p0(this.f2134l).e();
        } else {
            n nVar = this.Y;
            if (nVar != null) {
                nVar.a();
            }
        }
        if (V == 3) {
            o0(this.f2134l).e();
        } else {
            n nVar2 = this.Z;
            if (nVar2 != null) {
                nVar2.a();
            }
        }
        return a12;
    }

    private void S() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.C.findViewById(R.id.content);
        View decorView = this.f2135m.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f2134l.obtainStyledAttributes(g.j.A0);
        obtainStyledAttributes.getValue(g.j.M0, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(g.j.N0, contentFrameLayout.getMinWidthMinor());
        int i4 = g.j.K0;
        if (obtainStyledAttributes.hasValue(i4)) {
            obtainStyledAttributes.getValue(i4, contentFrameLayout.getFixedWidthMajor());
        }
        int i5 = g.j.L0;
        if (obtainStyledAttributes.hasValue(i5)) {
            obtainStyledAttributes.getValue(i5, contentFrameLayout.getFixedWidthMinor());
        }
        int i6 = g.j.I0;
        if (obtainStyledAttributes.hasValue(i6)) {
            obtainStyledAttributes.getValue(i6, contentFrameLayout.getFixedHeightMajor());
        }
        int i7 = g.j.J0;
        if (obtainStyledAttributes.hasValue(i7)) {
            obtainStyledAttributes.getValue(i7, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void T(Window window) {
        if (this.f2135m != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof l) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        l lVar = new l(callback);
        this.f2136n = lVar;
        window.setCallback(lVar);
        p0 t4 = p0.t(this.f2134l, null, f2121m0);
        Drawable g4 = t4.g(0);
        if (g4 != null) {
            window.setBackgroundDrawable(g4);
        }
        t4.w();
        this.f2135m = window;
        if (Build.VERSION.SDK_INT < 33 || this.f2131i0 != null) {
            return;
        }
        K(null);
    }

    private boolean T0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f2135m.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int V() {
        int i4 = this.U;
        return i4 != -100 ? i4 : androidx.appcompat.app.d.m();
    }

    private void X0() {
        if (this.B) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void Y() {
        n nVar = this.Y;
        if (nVar != null) {
            nVar.a();
        }
        n nVar2 = this.Z;
        if (nVar2 != null) {
            nVar2.a();
        }
    }

    private AppCompatActivity Y0() {
        for (Context context = this.f2134l; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof AppCompatActivity) {
                return (AppCompatActivity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Z0(Configuration configuration) {
        Activity activity = (Activity) this.f2133k;
        if (activity instanceof androidx.lifecycle.n) {
            if (((androidx.lifecycle.n) activity).getLifecycle().getCurrentState().b(Lifecycle.State.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.R || this.S) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a1(int r10, androidx.core.os.i r11, boolean r12) {
        /*
            r9 = this;
            android.content.Context r1 = r9.f2134l
            r4 = 0
            r5 = 0
            r0 = r9
            r2 = r10
            r3 = r11
            android.content.res.Configuration r0 = r0.b0(r1, r2, r3, r4, r5)
            android.content.Context r1 = r9.f2134l
            int r1 = r9.n0(r1)
            android.content.res.Configuration r2 = r9.T
            if (r2 != 0) goto L1f
            android.content.Context r2 = r9.f2134l
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
        L1f:
            int r3 = r2.uiMode
            r3 = r3 & 48
            int r4 = r0.uiMode
            r4 = r4 & 48
            androidx.core.os.i r2 = r9.q0(r2)
            r5 = 0
            if (r11 != 0) goto L30
            r6 = r5
            goto L34
        L30:
            androidx.core.os.i r6 = r9.q0(r0)
        L34:
            r7 = 0
            if (r3 == r4) goto L3a
            r3 = 512(0x200, float:7.17E-43)
            goto L3b
        L3a:
            r3 = r7
        L3b:
            if (r6 == 0) goto L45
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L45
            r3 = r3 | 8196(0x2004, float:1.1485E-41)
        L45:
            int r2 = ~r1
            r2 = r2 & r3
            r8 = 1
            if (r2 == 0) goto L8c
            if (r12 == 0) goto L8c
            boolean r12 = r9.Q
            if (r12 == 0) goto L8c
            boolean r12 = androidx.appcompat.app.AppCompatDelegateImpl.f2122n0
            if (r12 != 0) goto L58
            boolean r12 = r9.R
            if (r12 == 0) goto L8c
        L58:
            java.lang.Object r12 = r9.f2133k
            boolean r2 = r12 instanceof android.app.Activity
            if (r2 == 0) goto L8c
            android.app.Activity r12 = (android.app.Activity) r12
            boolean r12 = r12.isChild()
            if (r12 != 0) goto L8c
            int r12 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r12 < r2) goto L83
            r12 = r3 & 8192(0x2000, float:1.148E-41)
            if (r12 == 0) goto L83
            java.lang.Object r12 = r9.f2133k
            android.app.Activity r12 = (android.app.Activity) r12
            android.view.Window r12 = r12.getWindow()
            android.view.View r12 = r12.getDecorView()
            int r0 = r0.getLayoutDirection()
            r12.setLayoutDirection(r0)
        L83:
            java.lang.Object r12 = r9.f2133k
            android.app.Activity r12 = (android.app.Activity) r12
            androidx.core.app.b.f(r12)
            r12 = r8
            goto L8d
        L8c:
            r12 = r7
        L8d:
            if (r12 != 0) goto L9a
            if (r3 == 0) goto L9a
            r12 = r3 & r1
            if (r12 != r3) goto L96
            r7 = r8
        L96:
            r9.c1(r4, r6, r7, r5)
            goto L9b
        L9a:
            r8 = r12
        L9b:
            if (r8 == 0) goto Lb7
            java.lang.Object r12 = r9.f2133k
            boolean r0 = r12 instanceof androidx.appcompat.app.AppCompatActivity
            if (r0 == 0) goto Lb7
            r0 = r3 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto Lac
            androidx.appcompat.app.AppCompatActivity r12 = (androidx.appcompat.app.AppCompatActivity) r12
            r12.J(r10)
        Lac:
            r10 = r3 & 4
            if (r10 == 0) goto Lb7
            java.lang.Object r10 = r9.f2133k
            androidx.appcompat.app.AppCompatActivity r10 = (androidx.appcompat.app.AppCompatActivity) r10
            r10.I(r11)
        Lb7:
            if (r6 == 0) goto Lca
            android.content.Context r10 = r9.f2134l
            android.content.res.Resources r10 = r10.getResources()
            android.content.res.Configuration r10 = r10.getConfiguration()
            androidx.core.os.i r10 = r9.q0(r10)
            r9.R0(r10)
        Lca:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.a1(int, androidx.core.os.i, boolean):boolean");
    }

    private Configuration b0(Context context, int i4, androidx.core.os.i iVar, Configuration configuration, boolean z4) {
        int i5 = i4 != 1 ? i4 != 2 ? z4 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i5 | (configuration2.uiMode & (-49));
        if (iVar != null) {
            Q0(configuration2, iVar);
        }
        return configuration2;
    }

    private ViewGroup c0() {
        ViewGroup viewGroup;
        TypedArray obtainStyledAttributes = this.f2134l.obtainStyledAttributes(g.j.A0);
        int i4 = g.j.F0;
        if (!obtainStyledAttributes.hasValue(i4)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(g.j.O0, false)) {
            G(1);
        } else if (obtainStyledAttributes.getBoolean(i4, false)) {
            G(108);
        }
        if (obtainStyledAttributes.getBoolean(g.j.G0, false)) {
            G(109);
        }
        if (obtainStyledAttributes.getBoolean(g.j.H0, false)) {
            G(10);
        }
        this.K = obtainStyledAttributes.getBoolean(g.j.B0, false);
        obtainStyledAttributes.recycle();
        j0();
        this.f2135m.getDecorView();
        LayoutInflater from = LayoutInflater.from(this.f2134l);
        if (this.L) {
            viewGroup = this.J ? (ViewGroup) from.inflate(g.g.f9158q, (ViewGroup) null) : (ViewGroup) from.inflate(g.g.f9157p, (ViewGroup) null);
        } else if (this.K) {
            viewGroup = (ViewGroup) from.inflate(g.g.f9149h, (ViewGroup) null);
            this.I = false;
            this.H = false;
        } else if (this.H) {
            TypedValue typedValue = new TypedValue();
            this.f2134l.getTheme().resolveAttribute(g.a.f9051d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f2134l, typedValue.resourceId) : this.f2134l).inflate(g.g.f9159r, (ViewGroup) null);
            androidx.appcompat.widget.t tVar = (androidx.appcompat.widget.t) viewGroup.findViewById(g.f.f9133q);
            this.f2141s = tVar;
            tVar.setWindowCallback(t0());
            if (this.I) {
                this.f2141s.h(109);
            }
            if (this.F) {
                this.f2141s.h(2);
            }
            if (this.G) {
                this.f2141s.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.H + ", windowActionBarOverlay: " + this.I + ", android:windowIsFloating: " + this.K + ", windowActionModeOverlay: " + this.J + ", windowNoTitle: " + this.L + " }");
        }
        x0.w0(viewGroup, new b());
        if (this.f2141s == null) {
            this.D = (TextView) viewGroup.findViewById(g.f.S);
        }
        a1.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(g.f.f9118b);
        ViewGroup viewGroup2 = (ViewGroup) this.f2135m.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f2135m.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void c1(int i4, androidx.core.os.i iVar, boolean z4, Configuration configuration) {
        Resources resources = this.f2134l.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i4 | (resources.getConfiguration().uiMode & (-49));
        if (iVar != null) {
            Q0(configuration2, iVar);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            y.a(resources);
        }
        int i5 = this.V;
        if (i5 != 0) {
            this.f2134l.setTheme(i5);
            this.f2134l.getTheme().applyStyle(this.V, true);
        }
        if (z4 && (this.f2133k instanceof Activity)) {
            Z0(configuration2);
        }
    }

    private void e1(View view) {
        view.setBackgroundColor((x0.J(view) & GL31.GL_SHADER_STORAGE_BARRIER_BIT) != 0 ? androidx.core.content.a.getColor(this.f2134l, g.c.f9074b) : androidx.core.content.a.getColor(this.f2134l, g.c.a));
    }

    private void i0() {
        if (this.B) {
            return;
        }
        this.C = c0();
        CharSequence s02 = s0();
        if (!TextUtils.isEmpty(s02)) {
            androidx.appcompat.widget.t tVar = this.f2141s;
            if (tVar != null) {
                tVar.setWindowTitle(s02);
            } else if (L0() != null) {
                L0().s(s02);
            } else {
                TextView textView = this.D;
                if (textView != null) {
                    textView.setText(s02);
                }
            }
        }
        S();
        J0(this.C);
        this.B = true;
        PanelFeatureState r0 = r0(0, false);
        if (this.S) {
            return;
        }
        if (r0 == null || r0.f2157j == null) {
            y0(108);
        }
    }

    private void j0() {
        if (this.f2135m == null) {
            Object obj = this.f2133k;
            if (obj instanceof Activity) {
                T(((Activity) obj).getWindow());
            }
        }
        if (this.f2135m == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration l0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f4 = configuration.fontScale;
            float f5 = configuration2.fontScale;
            if (f4 != f5) {
                configuration3.fontScale = f5;
            }
            int i4 = configuration.mcc;
            int i5 = configuration2.mcc;
            if (i4 != i5) {
                configuration3.mcc = i5;
            }
            int i6 = configuration.mnc;
            int i7 = configuration2.mnc;
            if (i6 != i7) {
                configuration3.mnc = i7;
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 24) {
                i.a(configuration, configuration2, configuration3);
            } else if (!d0.b.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i9 = configuration.touchscreen;
            int i10 = configuration2.touchscreen;
            if (i9 != i10) {
                configuration3.touchscreen = i10;
            }
            int i11 = configuration.keyboard;
            int i12 = configuration2.keyboard;
            if (i11 != i12) {
                configuration3.keyboard = i12;
            }
            int i13 = configuration.keyboardHidden;
            int i14 = configuration2.keyboardHidden;
            if (i13 != i14) {
                configuration3.keyboardHidden = i14;
            }
            int i15 = configuration.navigation;
            int i16 = configuration2.navigation;
            if (i15 != i16) {
                configuration3.navigation = i16;
            }
            int i17 = configuration.navigationHidden;
            int i18 = configuration2.navigationHidden;
            if (i17 != i18) {
                configuration3.navigationHidden = i18;
            }
            int i19 = configuration.orientation;
            int i20 = configuration2.orientation;
            if (i19 != i20) {
                configuration3.orientation = i20;
            }
            int i21 = configuration.screenLayout & 15;
            int i22 = configuration2.screenLayout;
            if (i21 != (i22 & 15)) {
                configuration3.screenLayout |= i22 & 15;
            }
            int i23 = configuration.screenLayout & Input.Keys.F22;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & Input.Keys.F22)) {
                configuration3.screenLayout |= i24 & Input.Keys.F22;
            }
            int i25 = configuration.screenLayout & 48;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & 48)) {
                configuration3.screenLayout |= i26 & 48;
            }
            int i27 = configuration.screenLayout & GL20.GL_SRC_COLOR;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & GL20.GL_SRC_COLOR)) {
                configuration3.screenLayout |= i28 & GL20.GL_SRC_COLOR;
            }
            if (i8 >= 26) {
                j.a(configuration, configuration2, configuration3);
            }
            int i29 = configuration.uiMode & 15;
            int i30 = configuration2.uiMode;
            if (i29 != (i30 & 15)) {
                configuration3.uiMode |= i30 & 15;
            }
            int i31 = configuration.uiMode & 48;
            int i32 = configuration2.uiMode;
            if (i31 != (i32 & 48)) {
                configuration3.uiMode |= i32 & 48;
            }
            int i33 = configuration.screenWidthDp;
            int i34 = configuration2.screenWidthDp;
            if (i33 != i34) {
                configuration3.screenWidthDp = i34;
            }
            int i35 = configuration.screenHeightDp;
            int i36 = configuration2.screenHeightDp;
            if (i35 != i36) {
                configuration3.screenHeightDp = i36;
            }
            int i37 = configuration.smallestScreenWidthDp;
            int i38 = configuration2.smallestScreenWidthDp;
            if (i37 != i38) {
                configuration3.smallestScreenWidthDp = i38;
            }
            int i39 = configuration.densityDpi;
            int i40 = configuration2.densityDpi;
            if (i39 != i40) {
                configuration3.densityDpi = i40;
            }
        }
        return configuration3;
    }

    private int n0(Context context) {
        if (!this.X && (this.f2133k instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i4 = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f2133k.getClass()), i4 >= 29 ? 269221888 : i4 >= 24 ? 786432 : 0);
                if (activityInfo != null) {
                    this.W = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e4) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e4);
                this.W = 0;
            }
        }
        this.X = true;
        return this.W;
    }

    private n o0(Context context) {
        if (this.Z == null) {
            this.Z = new m(context);
        }
        return this.Z;
    }

    private n p0(Context context) {
        if (this.Y == null) {
            this.Y = new o(a0.a(context));
        }
        return this.Y;
    }

    private void u0() {
        i0();
        if (this.H && this.f2138p == null) {
            Object obj = this.f2133k;
            if (obj instanceof Activity) {
                this.f2138p = new c0((Activity) this.f2133k, this.I);
            } else if (obj instanceof Dialog) {
                this.f2138p = new c0((Dialog) this.f2133k);
            }
            ActionBar actionBar = this.f2138p;
            if (actionBar != null) {
                actionBar.q(this.f2126d0);
            }
        }
    }

    private boolean v0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f2156i;
        if (view != null) {
            panelFeatureState.f2155h = view;
            return true;
        }
        if (panelFeatureState.f2157j == null) {
            return false;
        }
        if (this.f2143u == null) {
            this.f2143u = new q();
        }
        View view2 = (View) panelFeatureState.a(this.f2143u);
        panelFeatureState.f2155h = view2;
        return view2 != null;
    }

    private boolean w0(PanelFeatureState panelFeatureState) {
        panelFeatureState.d(m0());
        panelFeatureState.f2154g = new p(panelFeatureState.f2159l);
        panelFeatureState.f2150c = 81;
        return true;
    }

    private boolean x0(PanelFeatureState panelFeatureState) {
        Resources.Theme theme;
        Context context = this.f2134l;
        int i4 = panelFeatureState.a;
        if ((i4 == 0 || i4 == 108) && this.f2141s != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme2 = context.getTheme();
            theme2.resolveAttribute(g.a.f9051d, typedValue, true);
            if (typedValue.resourceId != 0) {
                theme = context.getResources().newTheme();
                theme.setTo(theme2);
                theme.applyStyle(typedValue.resourceId, true);
                theme.resolveAttribute(g.a.f9052e, typedValue, true);
            } else {
                theme2.resolveAttribute(g.a.f9052e, typedValue, true);
                theme = null;
            }
            if (typedValue.resourceId != 0) {
                if (theme == null) {
                    theme = context.getResources().newTheme();
                    theme.setTo(theme2);
                }
                theme.applyStyle(typedValue.resourceId, true);
            }
            if (theme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(theme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.S(this);
        panelFeatureState.c(eVar);
        return true;
    }

    private void y0(int i4) {
        this.f2124b0 = (1 << i4) | this.f2124b0;
        if (this.f2123a0) {
            return;
        }
        x0.a0(this.f2135m.getDecorView(), this.f2125c0);
        this.f2123a0 = true;
    }

    @Override // androidx.appcompat.app.d
    public void A() {
        ActionBar r4 = r();
        if (r4 != null) {
            r4.r(true);
        }
    }

    int A0(Context context, int i4) {
        if (i4 == -100) {
            return -1;
        }
        if (i4 != -1) {
            if (i4 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return p0(context).c();
            }
            if (i4 != 1 && i4 != 2) {
                if (i4 == 3) {
                    return o0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i4;
    }

    @Override // androidx.appcompat.app.d
    public void B(Bundle bundle) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean B0() {
        boolean z4 = this.P;
        this.P = false;
        PanelFeatureState r0 = r0(0, false);
        if (r0 != null && r0.f2162o) {
            if (!z4) {
                a0(r0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f2144v;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        ActionBar r4 = r();
        return r4 != null && r4.g();
    }

    @Override // androidx.appcompat.app.d
    public void C() {
        Q(true, false);
    }

    boolean C0(int i4, KeyEvent keyEvent) {
        if (i4 == 4) {
            this.P = (keyEvent.getFlags() & 128) != 0;
        } else if (i4 == 82) {
            D0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.d
    public void D() {
        ActionBar r4 = r();
        if (r4 != null) {
            r4.r(false);
        }
    }

    boolean E0(int i4, KeyEvent keyEvent) {
        ActionBar r4 = r();
        if (r4 != null && r4.n(i4, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.O;
        if (panelFeatureState != null && M0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.O;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f2161n = true;
            }
            return true;
        }
        if (this.O == null) {
            PanelFeatureState r0 = r0(0, true);
            N0(r0, keyEvent);
            boolean M0 = M0(r0, keyEvent.getKeyCode(), keyEvent, 1);
            r0.f2160m = false;
            if (M0) {
                return true;
            }
        }
        return false;
    }

    boolean F0(int i4, KeyEvent keyEvent) {
        if (i4 != 4) {
            if (i4 == 82) {
                G0(0, keyEvent);
                return true;
            }
        } else if (B0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.d
    public boolean G(int i4) {
        int P0 = P0(i4);
        if (this.L && P0 == 108) {
            return false;
        }
        if (this.H && P0 == 1) {
            this.H = false;
        }
        if (P0 == 1) {
            X0();
            this.L = true;
            return true;
        }
        if (P0 == 2) {
            X0();
            this.F = true;
            return true;
        }
        if (P0 == 5) {
            X0();
            this.G = true;
            return true;
        }
        if (P0 == 10) {
            X0();
            this.J = true;
            return true;
        }
        if (P0 == 108) {
            X0();
            this.H = true;
            return true;
        }
        if (P0 != 109) {
            return this.f2135m.requestFeature(P0);
        }
        X0();
        this.I = true;
        return true;
    }

    @Override // androidx.appcompat.app.d
    public void H(int i4) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f2134l).inflate(i4, viewGroup);
        this.f2136n.c(this.f2135m.getCallback());
    }

    void H0(int i4) {
        ActionBar r4;
        if (i4 != 108 || (r4 = r()) == null) {
            return;
        }
        r4.h(true);
    }

    @Override // androidx.appcompat.app.d
    public void I(View view) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f2136n.c(this.f2135m.getCallback());
    }

    void I0(int i4) {
        if (i4 == 108) {
            ActionBar r4 = r();
            if (r4 != null) {
                r4.h(false);
                return;
            }
            return;
        }
        if (i4 == 0) {
            PanelFeatureState r0 = r0(i4, true);
            if (r0.f2162o) {
                a0(r0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.d
    public void J(View view, ViewGroup.LayoutParams layoutParams) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f2136n.c(this.f2135m.getCallback());
    }

    void J0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.d
    public void K(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.K(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f2131i0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f2132j0) != null) {
            k.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f2132j0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f2133k;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                this.f2131i0 = k.a((Activity) this.f2133k);
                b1();
            }
        }
        this.f2131i0 = onBackInvokedDispatcher;
        b1();
    }

    @Override // androidx.appcompat.app.d
    public void L(int i4) {
        this.V = i4;
    }

    final ActionBar L0() {
        return this.f2138p;
    }

    @Override // androidx.appcompat.app.d
    public final void M(CharSequence charSequence) {
        this.f2140r = charSequence;
        androidx.appcompat.widget.t tVar = this.f2141s;
        if (tVar != null) {
            tVar.setWindowTitle(charSequence);
            return;
        }
        if (L0() != null) {
            L0().s(charSequence);
            return;
        }
        TextView textView = this.D;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    void Q0(Configuration configuration, androidx.core.os.i iVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            i.d(configuration, iVar);
        } else {
            configuration.setLocale(iVar.d(0));
            configuration.setLayoutDirection(iVar.d(0));
        }
    }

    public boolean R() {
        return P(true);
    }

    void R0(androidx.core.os.i iVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            i.c(iVar);
        } else {
            Locale.setDefault(iVar.d(0));
        }
    }

    final boolean S0() {
        ViewGroup viewGroup;
        return this.B && (viewGroup = this.C) != null && viewGroup.isLaidOut();
    }

    androidx.core.os.i U(Context context) {
        androidx.core.os.i q4;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33 || (q4 = androidx.appcompat.app.d.q()) == null) {
            return null;
        }
        androidx.core.os.i q02 = q0(context.getApplicationContext().getResources().getConfiguration());
        androidx.core.os.i b2 = i4 >= 24 ? x.b(q4, q02) : q4.f() ? androidx.core.os.i.e() : androidx.core.os.i.c(h.b(q4.d(0)));
        return b2.f() ? q02 : b2;
    }

    boolean U0() {
        if (this.f2131i0 == null) {
            return false;
        }
        PanelFeatureState r0 = r0(0, false);
        return (r0 != null && r0.f2162o) || this.f2144v != null;
    }

    public androidx.appcompat.view.b V0(b.a aVar) {
        androidx.appcompat.app.b bVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar2 = this.f2144v;
        if (bVar2 != null) {
            bVar2.c();
        }
        g gVar = new g(aVar);
        ActionBar r4 = r();
        if (r4 != null) {
            androidx.appcompat.view.b t4 = r4.t(gVar);
            this.f2144v = t4;
            if (t4 != null && (bVar = this.f2137o) != null) {
                bVar.b(t4);
            }
        }
        if (this.f2144v == null) {
            this.f2144v = W0(gVar);
        }
        b1();
        return this.f2144v;
    }

    void W(int i4, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i4 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.N;
                if (i4 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i4];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f2157j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f2162o) && !this.S) {
            this.f2136n.d(this.f2135m.getCallback(), i4, menu);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    androidx.appcompat.view.b W0(androidx.appcompat.view.b.a r8) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.W0(androidx.appcompat.view.b$a):androidx.appcompat.view.b");
    }

    void X(androidx.appcompat.view.menu.e eVar) {
        if (this.M) {
            return;
        }
        this.M = true;
        this.f2141s.l();
        Window.Callback t02 = t0();
        if (t02 != null && !this.S) {
            t02.onPanelClosed(108, eVar);
        }
        this.M = false;
    }

    void Z(int i4) {
        a0(r0(i4, true), true);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        PanelFeatureState k02;
        Window.Callback t02 = t0();
        if (t02 == null || this.S || (k02 = k0(eVar.D())) == null) {
            return false;
        }
        return t02.onMenuItemSelected(k02.a, menuItem);
    }

    void a0(PanelFeatureState panelFeatureState, boolean z4) {
        ViewGroup viewGroup;
        androidx.appcompat.widget.t tVar;
        if (z4 && panelFeatureState.a == 0 && (tVar = this.f2141s) != null && tVar.e()) {
            X(panelFeatureState.f2157j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f2134l.getSystemService("window");
        if (windowManager != null && panelFeatureState.f2162o && (viewGroup = panelFeatureState.f2154g) != null) {
            windowManager.removeView(viewGroup);
            if (z4) {
                W(panelFeatureState.a, panelFeatureState, null);
            }
        }
        panelFeatureState.f2160m = false;
        panelFeatureState.f2161n = false;
        panelFeatureState.f2162o = false;
        panelFeatureState.f2155h = null;
        panelFeatureState.f2164q = true;
        if (this.O == panelFeatureState) {
            this.O = null;
        }
        if (panelFeatureState.a == 0) {
            b1();
        }
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        O0(true);
    }

    void b1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean U0 = U0();
            if (U0 && this.f2132j0 == null) {
                this.f2132j0 = k.b(this.f2131i0, this);
            } else {
                if (U0 || (onBackInvokedCallback = this.f2132j0) == null) {
                    return;
                }
                k.c(this.f2131i0, onBackInvokedCallback);
                this.f2132j0 = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View d0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z4;
        boolean z5 = false;
        if (this.f2129g0 == null) {
            TypedArray obtainStyledAttributes = this.f2134l.obtainStyledAttributes(g.j.A0);
            String string = obtainStyledAttributes.getString(g.j.E0);
            obtainStyledAttributes.recycle();
            if (string == null) {
                this.f2129g0 = new v();
            } else {
                try {
                    this.f2129g0 = (v) this.f2134l.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f2129g0 = new v();
                }
            }
        }
        boolean z6 = f2120l0;
        if (z6) {
            if (this.f2130h0 == null) {
                this.f2130h0 = new w();
            }
            if (this.f2130h0.a(attributeSet)) {
                z4 = true;
                return this.f2129g0.r(view, str, context, attributeSet, z4, z6, true, z0.c());
            }
            if (!(attributeSet instanceof XmlPullParser)) {
                z5 = T0((ViewParent) view);
            } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                z5 = true;
            }
        }
        z4 = z5;
        return this.f2129g0.r(view, str, context, attributeSet, z4, z6, true, z0.c());
    }

    final int d1(k1 k1Var, Rect rect) {
        boolean z4;
        boolean z5;
        int k4 = k1Var != null ? k1Var.k() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f2145w;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z4 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2145w.getLayoutParams();
            if (this.f2145w.isShown()) {
                if (this.f2127e0 == null) {
                    this.f2127e0 = new Rect();
                    this.f2128f0 = new Rect();
                }
                Rect rect2 = this.f2127e0;
                Rect rect3 = this.f2128f0;
                if (k1Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(k1Var.i(), k1Var.k(), k1Var.j(), k1Var.h());
                }
                a1.a(this.C, rect2, rect3);
                int i4 = rect2.top;
                int i5 = rect2.left;
                int i6 = rect2.right;
                k1 F = x0.F(this.C);
                int i7 = F == null ? 0 : F.i();
                int j2 = F == null ? 0 : F.j();
                if (marginLayoutParams.topMargin == i4 && marginLayoutParams.leftMargin == i5 && marginLayoutParams.rightMargin == i6) {
                    z5 = false;
                } else {
                    marginLayoutParams.topMargin = i4;
                    marginLayoutParams.leftMargin = i5;
                    marginLayoutParams.rightMargin = i6;
                    z5 = true;
                }
                if (i4 <= 0 || this.E != null) {
                    View view = this.E;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i8 = marginLayoutParams2.height;
                        int i9 = marginLayoutParams.topMargin;
                        if (i8 != i9 || marginLayoutParams2.leftMargin != i7 || marginLayoutParams2.rightMargin != j2) {
                            marginLayoutParams2.height = i9;
                            marginLayoutParams2.leftMargin = i7;
                            marginLayoutParams2.rightMargin = j2;
                            this.E.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f2134l);
                    this.E = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i7;
                    layoutParams.rightMargin = j2;
                    this.C.addView(this.E, -1, layoutParams);
                }
                View view3 = this.E;
                r5 = view3 != null;
                if (r5 && view3.getVisibility() != 0) {
                    e1(this.E);
                }
                if (!this.J && r5) {
                    k4 = 0;
                }
                z4 = r5;
                r5 = z5;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z4 = false;
            } else {
                z4 = false;
                r5 = false;
            }
            if (r5) {
                this.f2145w.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.E;
        if (view4 != null) {
            view4.setVisibility(z4 ? 0 : 8);
        }
        return k4;
    }

    @Override // androidx.appcompat.app.d
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        i0();
        ((ViewGroup) this.C.findViewById(R.id.content)).addView(view, layoutParams);
        this.f2136n.c(this.f2135m.getCallback());
    }

    void e0() {
        androidx.appcompat.view.menu.e eVar;
        androidx.appcompat.widget.t tVar = this.f2141s;
        if (tVar != null) {
            tVar.l();
        }
        if (this.f2146x != null) {
            this.f2135m.getDecorView().removeCallbacks(this.f2147y);
            if (this.f2146x.isShowing()) {
                try {
                    this.f2146x.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f2146x = null;
        }
        h0();
        PanelFeatureState r0 = r0(0, false);
        if (r0 == null || (eVar = r0.f2157j) == null) {
            return;
        }
        eVar.close();
    }

    boolean f0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f2133k;
        if (((obj instanceof u.a) || (obj instanceof u)) && (decorView = this.f2135m.getDecorView()) != null && androidx.core.view.u.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f2136n.b(this.f2135m.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? C0(keyCode, keyEvent) : F0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.d
    public Context g(Context context) {
        this.Q = true;
        int A0 = A0(context, V());
        if (androidx.appcompat.app.d.u(context)) {
            androidx.appcompat.app.d.O(context);
        }
        androidx.core.os.i U = U(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(b0(context, A0, U, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context).applyOverrideConfiguration(b0(context, A0, U, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f2122n0) {
            return super.g(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration b02 = b0(context, A0, U, !configuration2.equals(configuration3) ? l0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, g.i.f9179c);
        dVar.applyOverrideConfiguration(b02);
        try {
            if (context.getTheme() != null) {
                h.f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.g(dVar);
    }

    void g0(int i4) {
        PanelFeatureState r0;
        PanelFeatureState r02 = r0(i4, true);
        if (r02.f2157j != null) {
            Bundle bundle = new Bundle();
            r02.f2157j.R(bundle);
            if (bundle.size() > 0) {
                r02.f2166s = bundle;
            }
            r02.f2157j.e0();
            r02.f2157j.clear();
        }
        r02.f2165r = true;
        r02.f2164q = true;
        if ((i4 != 108 && i4 != 0) || this.f2141s == null || (r0 = r0(0, false)) == null) {
            return;
        }
        r0.f2160m = false;
        N0(r0, null);
    }

    void h0() {
        f1 f1Var = this.f2148z;
        if (f1Var != null) {
            f1Var.c();
        }
    }

    @Override // androidx.appcompat.app.d
    public View j(int i4) {
        i0();
        return this.f2135m.findViewById(i4);
    }

    PanelFeatureState k0(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.N;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i4 = 0; i4 < length; i4++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i4];
            if (panelFeatureState != null && panelFeatureState.f2157j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.d
    public Context l() {
        return this.f2134l;
    }

    final Context m0() {
        ActionBar r4 = r();
        Context j2 = r4 != null ? r4.j() : null;
        return j2 == null ? this.f2134l : j2;
    }

    @Override // androidx.appcompat.app.d
    public int n() {
        return this.U;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return d0(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.d
    public MenuInflater p() {
        if (this.f2139q == null) {
            u0();
            ActionBar actionBar = this.f2138p;
            this.f2139q = new androidx.appcompat.view.g(actionBar != null ? actionBar.j() : this.f2134l);
        }
        return this.f2139q;
    }

    androidx.core.os.i q0(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? i.b(configuration) : androidx.core.os.i.c(h.b(configuration.locale));
    }

    @Override // androidx.appcompat.app.d
    public ActionBar r() {
        u0();
        return this.f2138p;
    }

    protected PanelFeatureState r0(int i4, boolean z4) {
        PanelFeatureState[] panelFeatureStateArr = this.N;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i4) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i4 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.N = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i4];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i4);
        panelFeatureStateArr[i4] = panelFeatureState2;
        return panelFeatureState2;
    }

    @Override // androidx.appcompat.app.d
    public void s() {
        LayoutInflater from = LayoutInflater.from(this.f2134l);
        if (from.getFactory() == null) {
            androidx.core.view.v.a(from, this);
        } else {
            if (from.getFactory2() instanceof AppCompatDelegateImpl) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    final CharSequence s0() {
        Object obj = this.f2133k;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f2140r;
    }

    @Override // androidx.appcompat.app.d
    public void t() {
        if (L0() == null || r().k()) {
            return;
        }
        y0(0);
    }

    final Window.Callback t0() {
        return this.f2135m.getCallback();
    }

    @Override // androidx.appcompat.app.d
    public void w(Configuration configuration) {
        ActionBar r4;
        if (this.H && this.B && (r4 = r()) != null) {
            r4.l(configuration);
        }
        androidx.appcompat.widget.g.b().g(this.f2134l);
        this.T = new Configuration(this.f2134l.getResources().getConfiguration());
        Q(false, false);
    }

    @Override // androidx.appcompat.app.d
    public void x(Bundle bundle) {
        String str;
        this.Q = true;
        P(false);
        j0();
        Object obj = this.f2133k;
        if (obj instanceof Activity) {
            try {
                str = androidx.core.app.n.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                ActionBar L0 = L0();
                if (L0 == null) {
                    this.f2126d0 = true;
                } else {
                    L0.q(true);
                }
            }
            androidx.appcompat.app.d.d(this);
        }
        this.T = new Configuration(this.f2134l.getResources().getConfiguration());
        this.R = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    @Override // androidx.appcompat.app.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void y() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2133k
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.d.E(r3)
        L9:
            boolean r0 = r3.f2123a0
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f2135m
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f2125c0
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.S = r0
            int r0 = r3.U
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.f2133k
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            androidx.collection.h r0 = androidx.appcompat.app.AppCompatDelegateImpl.f2119k0
            java.lang.Object r1 = r3.f2133k
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.U
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            androidx.collection.h r0 = androidx.appcompat.app.AppCompatDelegateImpl.f2119k0
            java.lang.Object r1 = r3.f2133k
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.ActionBar r0 = r3.f2138p
            if (r0 == 0) goto L5b
            r0.m()
        L5b:
            r3.Y()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.y():void");
    }

    @Override // androidx.appcompat.app.d
    public void z(Bundle bundle) {
        i0();
    }

    public boolean z0() {
        return this.A;
    }
}
