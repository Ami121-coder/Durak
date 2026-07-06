package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.customview.view.AbsSavedState;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements androidx.appcompat.view.c {

    /* renamed from: o0, reason: collision with root package name */
    static final o f2710o0;
    private Rect A;
    private Rect B;
    private int[] C;
    private int[] D;
    private final ImageView E;
    private final Drawable F;
    private final int G;
    private final int H;
    private final Intent I;
    private final Intent J;
    private final CharSequence K;
    View.OnFocusChangeListener L;
    private View.OnClickListener M;
    private boolean N;
    private boolean O;
    i0.a P;
    private boolean Q;
    private CharSequence R;
    private boolean S;
    private boolean T;
    private int U;
    private boolean V;
    private CharSequence W;

    /* renamed from: a0, reason: collision with root package name */
    private CharSequence f2711a0;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f2712b0;

    /* renamed from: c0, reason: collision with root package name */
    private int f2713c0;

    /* renamed from: d0, reason: collision with root package name */
    SearchableInfo f2714d0;

    /* renamed from: e0, reason: collision with root package name */
    private Bundle f2715e0;

    /* renamed from: f0, reason: collision with root package name */
    private final Runnable f2716f0;

    /* renamed from: g0, reason: collision with root package name */
    private Runnable f2717g0;

    /* renamed from: h0, reason: collision with root package name */
    private final WeakHashMap f2718h0;

    /* renamed from: i0, reason: collision with root package name */
    private final View.OnClickListener f2719i0;

    /* renamed from: j0, reason: collision with root package name */
    View.OnKeyListener f2720j0;

    /* renamed from: k0, reason: collision with root package name */
    private final TextView.OnEditorActionListener f2721k0;

    /* renamed from: l0, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f2722l0;

    /* renamed from: m0, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f2723m0;

    /* renamed from: n0, reason: collision with root package name */
    private TextWatcher f2724n0;

    /* renamed from: q, reason: collision with root package name */
    final SearchAutoComplete f2725q;

    /* renamed from: r, reason: collision with root package name */
    private final View f2726r;

    /* renamed from: s, reason: collision with root package name */
    private final View f2727s;

    /* renamed from: t, reason: collision with root package name */
    private final View f2728t;

    /* renamed from: u, reason: collision with root package name */
    final ImageView f2729u;

    /* renamed from: v, reason: collision with root package name */
    final ImageView f2730v;

    /* renamed from: w, reason: collision with root package name */
    final ImageView f2731w;

    /* renamed from: x, reason: collision with root package name */
    final ImageView f2732x;

    /* renamed from: y, reason: collision with root package name */
    private final View f2733y;

    /* renamed from: z, reason: collision with root package name */
    private p f2734z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: d, reason: collision with root package name */
        boolean f2735d;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i4) {
                return new SavedState[i4];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2735d = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f2735d + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            super.writeToParcel(parcel, i4);
            parcel.writeValue(Boolean.valueOf(this.f2735d));
        }
    }

    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: f, reason: collision with root package name */
        private int f2736f;

        /* renamed from: g, reason: collision with root package name */
        private SearchView f2737g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f2738h;

        /* renamed from: i, reason: collision with root package name */
        final Runnable f2739i;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, g.a.f9060m);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i4) {
            super(context, attributeSet, i4);
            this.f2739i = new a();
            this.f2736f = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i4 = configuration.screenWidthDp;
            int i5 = configuration.screenHeightDp;
            if (i4 < 960 || i5 < 720 || configuration.orientation != 2) {
                return i4 < 600 ? (i4 < 640 || i5 < 480) ? Input.Keys.NUMPAD_ENTER : Input.Keys.F22 : Input.Keys.F22;
            }
            return 256;
        }

        void b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f2710o0.c(this);
                return;
            }
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void d() {
            if (this.f2738h) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f2738h = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f2736f <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f2738h) {
                removeCallbacks(this.f2739i);
                post(this.f2739i);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z4, int i4, Rect rect) {
            super.onFocusChanged(z4, i4, rect);
            this.f2737g.X();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i4, KeyEvent keyEvent) {
            if (i4 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f2737g.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i4, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z4) {
            super.onWindowFocusChanged(z4);
            if (z4 && this.f2737g.hasFocus() && getVisibility() == 0) {
                this.f2738h = true;
                if (SearchView.K(getContext())) {
                    b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z4) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z4) {
                this.f2738h = false;
                removeCallbacks(this.f2739i);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f2738h = true;
                    return;
                }
                this.f2738h = false;
                removeCallbacks(this.f2739i);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f2737g = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i4) {
            super.setThreshold(i4);
            this.f2736f = i4;
        }
    }

    /* loaded from: classes.dex */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
            SearchView.this.W(charSequence);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.d0();
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i0.a aVar = SearchView.this.P;
            if (aVar instanceof k0) {
                aVar.a(null);
            }
        }
    }

    /* loaded from: classes.dex */
    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z4) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.L;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z4);
            }
        }
    }

    /* loaded from: classes.dex */
    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
            SearchView.this.z();
        }
    }

    /* loaded from: classes.dex */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f2729u) {
                searchView.T();
                return;
            }
            if (view == searchView.f2731w) {
                searchView.P();
                return;
            }
            if (view == searchView.f2730v) {
                searchView.U();
            } else if (view == searchView.f2732x) {
                searchView.Y();
            } else if (view == searchView.f2725q) {
                searchView.F();
            }
        }
    }

    /* loaded from: classes.dex */
    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i4, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f2714d0 == null) {
                return false;
            }
            if (searchView.f2725q.isPopupShowing() && SearchView.this.f2725q.getListSelection() != -1) {
                return SearchView.this.V(view, i4, keyEvent);
            }
            if (SearchView.this.f2725q.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i4 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.N(0, null, searchView2.f2725q.getText().toString());
            return true;
        }
    }

    /* loaded from: classes.dex */
    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
            SearchView.this.U();
            return true;
        }
    }

    /* loaded from: classes.dex */
    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i4, long j2) {
            SearchView.this.Q(i4, 0, null);
        }
    }

    /* loaded from: classes.dex */
    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i4, long j2) {
            SearchView.this.R(i4);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i4) {
            searchAutoComplete.setInputMethodMode(i4);
        }
    }

    /* loaded from: classes.dex */
    public interface l {
    }

    /* loaded from: classes.dex */
    public interface m {
    }

    /* loaded from: classes.dex */
    public interface n {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class o {
        private Method a;

        /* renamed from: b, reason: collision with root package name */
        private Method f2749b;

        /* renamed from: c, reason: collision with root package name */
        private Method f2750c;

        o() {
            this.a = null;
            this.f2749b = null;
            this.f2750c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f2749b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f2750c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f2749b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f2750c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* loaded from: classes.dex */
    private static class p extends TouchDelegate {
        private final View a;

        /* renamed from: b, reason: collision with root package name */
        private final Rect f2751b;

        /* renamed from: c, reason: collision with root package name */
        private final Rect f2752c;

        /* renamed from: d, reason: collision with root package name */
        private final Rect f2753d;

        /* renamed from: e, reason: collision with root package name */
        private final int f2754e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f2755f;

        public p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f2754e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f2751b = new Rect();
            this.f2753d = new Rect();
            this.f2752c = new Rect();
            a(rect, rect2);
            this.a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f2751b.set(rect);
            this.f2753d.set(rect);
            Rect rect3 = this.f2753d;
            int i4 = this.f2754e;
            rect3.inset(-i4, -i4);
            this.f2752c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z4;
            boolean z5;
            int x4 = (int) motionEvent.getX();
            int y4 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z6 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z5 = this.f2755f;
                    if (z5 && !this.f2753d.contains(x4, y4)) {
                        z6 = z5;
                        z4 = false;
                    }
                } else {
                    if (action == 3) {
                        z5 = this.f2755f;
                        this.f2755f = false;
                    }
                    z4 = true;
                    z6 = false;
                }
                z6 = z5;
                z4 = true;
            } else {
                if (this.f2751b.contains(x4, y4)) {
                    this.f2755f = true;
                    z4 = true;
                }
                z4 = true;
                z6 = false;
            }
            if (!z6) {
                return false;
            }
            if (!z4 || this.f2752c.contains(x4, y4)) {
                Rect rect = this.f2752c;
                motionEvent.setLocation(x4 - rect.left, y4 - rect.top);
            } else {
                motionEvent.setLocation(this.a.getWidth() / 2, this.a.getHeight() / 2);
            }
            return this.a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f2710o0 = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a.H);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.A = new Rect();
        this.B = new Rect();
        this.C = new int[2];
        this.D = new int[2];
        this.f2716f0 = new b();
        this.f2717g0 = new c();
        this.f2718h0 = new WeakHashMap();
        f fVar = new f();
        this.f2719i0 = fVar;
        this.f2720j0 = new g();
        h hVar = new h();
        this.f2721k0 = hVar;
        i iVar = new i();
        this.f2722l0 = iVar;
        j jVar = new j();
        this.f2723m0 = jVar;
        this.f2724n0 = new a();
        int[] iArr = g.j.f9214h2;
        p0 u2 = p0.u(context, attributeSet, iArr, i4, 0);
        androidx.core.view.x0.g0(this, context, iArr, attributeSet, u2.q(), i4, 0);
        LayoutInflater.from(context).inflate(u2.m(g.j.f9261r2, g.g.f9161t), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(g.f.J);
        this.f2725q = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f2726r = findViewById(g.f.F);
        View findViewById = findViewById(g.f.I);
        this.f2727s = findViewById;
        View findViewById2 = findViewById(g.f.P);
        this.f2728t = findViewById2;
        ImageView imageView = (ImageView) findViewById(g.f.D);
        this.f2729u = imageView;
        ImageView imageView2 = (ImageView) findViewById(g.f.G);
        this.f2730v = imageView2;
        ImageView imageView3 = (ImageView) findViewById(g.f.E);
        this.f2731w = imageView3;
        ImageView imageView4 = (ImageView) findViewById(g.f.K);
        this.f2732x = imageView4;
        ImageView imageView5 = (ImageView) findViewById(g.f.H);
        this.E = imageView5;
        androidx.core.view.x0.l0(findViewById, u2.f(g.j.f9266s2));
        androidx.core.view.x0.l0(findViewById2, u2.f(g.j.w2));
        int i5 = g.j.f9280v2;
        imageView.setImageDrawable(u2.f(i5));
        imageView2.setImageDrawable(u2.f(g.j.f9252p2));
        imageView3.setImageDrawable(u2.f(g.j.f9238m2));
        imageView4.setImageDrawable(u2.f(g.j.f9292y2));
        imageView5.setImageDrawable(u2.f(i5));
        this.F = u2.f(g.j.u2);
        u0.a(imageView, getResources().getString(g.h.f9177o));
        this.G = u2.m(g.j.f9288x2, g.g.f9160s);
        this.H = u2.m(g.j.f9243n2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f2724n0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f2720j0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(u2.a(g.j.f9257q2, true));
        int e4 = u2.e(g.j.j2, -1);
        if (e4 != -1) {
            setMaxWidth(e4);
        }
        this.K = u2.o(g.j.o2);
        this.R = u2.o(g.j.f9271t2);
        int j2 = u2.j(g.j.f9233l2, -1);
        if (j2 != -1) {
            setImeOptions(j2);
        }
        int j4 = u2.j(g.j.f9228k2, -1);
        if (j4 != -1) {
            setInputType(j4);
        }
        setFocusable(u2.a(g.j.f9219i2, true));
        u2.w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.I = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.J = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f2733y = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new e());
        }
        i0(this.N);
        e0();
    }

    private Intent A(String str, Uri uri, String str2, String str3, int i4, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f2711a0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f2715e0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i4 != 0) {
            intent.putExtra("action_key", i4);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f2714d0.getSearchActivity());
        return intent;
    }

    private Intent B(Cursor cursor, int i4, String str) {
        int i5;
        String o2;
        try {
            String o4 = k0.o(cursor, "suggest_intent_action");
            if (o4 == null) {
                o4 = this.f2714d0.getSuggestIntentAction();
            }
            if (o4 == null) {
                o4 = "android.intent.action.SEARCH";
            }
            String str2 = o4;
            String o5 = k0.o(cursor, "suggest_intent_data");
            if (o5 == null) {
                o5 = this.f2714d0.getSuggestIntentData();
            }
            if (o5 != null && (o2 = k0.o(cursor, "suggest_intent_data_id")) != null) {
                o5 = o5 + "/" + Uri.encode(o2);
            }
            return A(str2, o5 == null ? null : Uri.parse(o5), k0.o(cursor, "suggest_intent_extra_data"), k0.o(cursor, "suggest_intent_query"), i4, str);
        } catch (RuntimeException e4) {
            try {
                i5 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i5 = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + i5 + " returned exception.", e4);
            return null;
        }
    }

    private Intent C(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2715e0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent D(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void E() {
        this.f2725q.dismissDropDown();
    }

    private void G(View view, Rect rect) {
        view.getLocationInWindow(this.C);
        getLocationInWindow(this.D);
        int[] iArr = this.C;
        int i4 = iArr[1];
        int[] iArr2 = this.D;
        int i5 = i4 - iArr2[1];
        int i6 = iArr[0] - iArr2[0];
        rect.set(i6, i5, view.getWidth() + i6, view.getHeight() + i5);
    }

    private CharSequence H(CharSequence charSequence) {
        if (!this.N || this.F == null) {
            return charSequence;
        }
        int textSize = (int) (this.f2725q.getTextSize() * 1.25d);
        this.F.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean I() {
        SearchableInfo searchableInfo = this.f2714d0;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = this.f2714d0.getVoiceSearchLaunchWebSearch() ? this.I : this.f2714d0.getVoiceSearchLaunchRecognizer() ? this.J : null;
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, MeshBuilder.MAX_VERTICES) == null) ? false : true;
    }

    static boolean K(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean L() {
        return (this.Q || this.V) && !J();
    }

    private void M(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e4) {
            Log.e("SearchView", "Failed launch activity: " + intent, e4);
        }
    }

    private boolean O(int i4, int i5, String str) {
        Cursor d3 = this.P.d();
        if (d3 == null || !d3.moveToPosition(i4)) {
            return false;
        }
        M(B(d3, i5, str));
        return true;
    }

    private void Z() {
        post(this.f2716f0);
    }

    private void a0(int i4) {
        Editable text = this.f2725q.getText();
        Cursor d3 = this.P.d();
        if (d3 == null) {
            return;
        }
        if (!d3.moveToPosition(i4)) {
            setQuery(text);
            return;
        }
        CharSequence b2 = this.P.b(d3);
        if (b2 != null) {
            setQuery(b2);
        } else {
            setQuery(text);
        }
    }

    private void c0() {
        boolean isEmpty = TextUtils.isEmpty(this.f2725q.getText());
        this.f2731w.setVisibility(!isEmpty || (this.N && !this.f2712b0) ? 0 : 8);
        Drawable drawable = this.f2731w.getDrawable();
        if (drawable != null) {
            drawable.setState(!isEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void e0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f2725q;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(H(queryHint));
    }

    private void f0() {
        this.f2725q.setThreshold(this.f2714d0.getSuggestThreshold());
        this.f2725q.setImeOptions(this.f2714d0.getImeOptions());
        int inputType = this.f2714d0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f2714d0.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f2725q.setInputType(inputType);
        i0.a aVar = this.P;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.f2714d0.getSuggestAuthority() != null) {
            k0 k0Var = new k0(getContext(), this, this.f2714d0, this.f2718h0);
            this.P = k0Var;
            this.f2725q.setAdapter(k0Var);
            ((k0) this.P).x(this.S ? 2 : 1);
        }
    }

    private void g0() {
        this.f2728t.setVisibility((L() && (this.f2730v.getVisibility() == 0 || this.f2732x.getVisibility() == 0)) ? 0 : 8);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(g.d.f9084e);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(g.d.f9085f);
    }

    private void h0(boolean z4) {
        this.f2730v.setVisibility((this.Q && L() && hasFocus() && (z4 || !this.V)) ? 0 : 8);
    }

    private void i0(boolean z4) {
        this.O = z4;
        int i4 = 8;
        int i5 = z4 ? 0 : 8;
        boolean isEmpty = TextUtils.isEmpty(this.f2725q.getText());
        this.f2729u.setVisibility(i5);
        h0(!isEmpty);
        this.f2726r.setVisibility(z4 ? 8 : 0);
        if (this.E.getDrawable() != null && !this.N) {
            i4 = 0;
        }
        this.E.setVisibility(i4);
        c0();
        j0(isEmpty);
        g0();
    }

    private void j0(boolean z4) {
        int i4 = 8;
        if (this.V && !J() && z4) {
            this.f2730v.setVisibility(8);
            i4 = 0;
        }
        this.f2732x.setVisibility(i4);
    }

    private void setQuery(CharSequence charSequence) {
        this.f2725q.setText(charSequence);
        this.f2725q.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void F() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.f2725q);
            return;
        }
        o oVar = f2710o0;
        oVar.b(this.f2725q);
        oVar.a(this.f2725q);
    }

    public boolean J() {
        return this.O;
    }

    void N(int i4, String str, String str2) {
        getContext().startActivity(A("android.intent.action.SEARCH", null, null, str2, i4, str));
    }

    void P() {
        if (!TextUtils.isEmpty(this.f2725q.getText())) {
            this.f2725q.setText("");
            this.f2725q.requestFocus();
            this.f2725q.setImeVisibility(true);
        } else if (this.N) {
            clearFocus();
            i0(true);
        }
    }

    boolean Q(int i4, int i5, String str) {
        O(i4, 0, null);
        this.f2725q.setImeVisibility(false);
        E();
        return true;
    }

    boolean R(int i4) {
        a0(i4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void S(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void T() {
        i0(false);
        this.f2725q.requestFocus();
        this.f2725q.setImeVisibility(true);
        View.OnClickListener onClickListener = this.M;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void U() {
        Editable text = this.f2725q.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f2714d0 != null) {
            N(0, null, text.toString());
        }
        this.f2725q.setImeVisibility(false);
        E();
    }

    boolean V(View view, int i4, KeyEvent keyEvent) {
        if (this.f2714d0 != null && this.P != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i4 == 66 || i4 == 84 || i4 == 61) {
                return Q(this.f2725q.getListSelection(), 0, null);
            }
            if (i4 == 21 || i4 == 22) {
                this.f2725q.setSelection(i4 == 21 ? 0 : this.f2725q.length());
                this.f2725q.setListSelection(0);
                this.f2725q.clearListSelection();
                this.f2725q.b();
                return true;
            }
            if (i4 == 19) {
                this.f2725q.getListSelection();
                return false;
            }
        }
        return false;
    }

    void W(CharSequence charSequence) {
        Editable text = this.f2725q.getText();
        this.f2711a0 = text;
        boolean isEmpty = TextUtils.isEmpty(text);
        h0(!isEmpty);
        j0(isEmpty);
        c0();
        g0();
        this.W = charSequence.toString();
    }

    void X() {
        i0(J());
        Z();
        if (this.f2725q.hasFocus()) {
            F();
        }
    }

    void Y() {
        SearchableInfo searchableInfo = this.f2714d0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(D(this.I, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(C(this.J, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    @Override // androidx.appcompat.view.c
    public void b() {
        if (this.f2712b0) {
            return;
        }
        this.f2712b0 = true;
        int imeOptions = this.f2725q.getImeOptions();
        this.f2713c0 = imeOptions;
        this.f2725q.setImeOptions(imeOptions | 33554432);
        this.f2725q.setText("");
        setIconified(false);
    }

    public void b0(CharSequence charSequence, boolean z4) {
        this.f2725q.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f2725q;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f2711a0 = charSequence;
        }
        if (!z4 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        U();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.T = true;
        super.clearFocus();
        this.f2725q.clearFocus();
        this.f2725q.setImeVisibility(false);
        this.T = false;
    }

    @Override // androidx.appcompat.view.c
    public void d() {
        b0("", false);
        clearFocus();
        i0(true);
        this.f2725q.setImeOptions(this.f2713c0);
        this.f2712b0 = false;
    }

    void d0() {
        int[] iArr = this.f2725q.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f2727s.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f2728t.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f2725q.getImeOptions();
    }

    public int getInputType() {
        return this.f2725q.getInputType();
    }

    public int getMaxWidth() {
        return this.U;
    }

    public CharSequence getQuery() {
        return this.f2725q.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.R;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f2714d0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.K : getContext().getText(this.f2714d0.getHintId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionCommitIconResId() {
        return this.H;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionRowLayout() {
        return this.G;
    }

    public i0.a getSuggestionsAdapter() {
        return this.P;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f2716f0);
        post(this.f2717g0);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        super.onLayout(z4, i4, i5, i6, i7);
        if (z4) {
            G(this.f2725q, this.A);
            Rect rect = this.B;
            Rect rect2 = this.A;
            rect.set(rect2.left, 0, rect2.right, i7 - i5);
            p pVar = this.f2734z;
            if (pVar != null) {
                pVar.a(this.B, this.A);
                return;
            }
            p pVar2 = new p(this.B, this.A, this.f2725q);
            this.f2734z = pVar2;
            setTouchDelegate(pVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i4, int i5) {
        int i6;
        if (J()) {
            super.onMeasure(i4, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode == Integer.MIN_VALUE) {
            int i7 = this.U;
            size = i7 > 0 ? Math.min(i7, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.U;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i6 = this.U) > 0) {
            size = Math.min(i6, size);
        }
        int mode2 = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i5);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.c());
        i0(savedState.f2735d);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2735d = J();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        Z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i4, Rect rect) {
        if (this.T || !isFocusable()) {
            return false;
        }
        if (J()) {
            return super.requestFocus(i4, rect);
        }
        boolean requestFocus = this.f2725q.requestFocus(i4, rect);
        if (requestFocus) {
            i0(false);
        }
        return requestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f2715e0 = bundle;
    }

    public void setIconified(boolean z4) {
        if (z4) {
            P();
        } else {
            T();
        }
    }

    public void setIconifiedByDefault(boolean z4) {
        if (this.N == z4) {
            return;
        }
        this.N = z4;
        i0(z4);
        e0();
    }

    public void setImeOptions(int i4) {
        this.f2725q.setImeOptions(i4);
    }

    public void setInputType(int i4) {
        this.f2725q.setInputType(i4);
    }

    public void setMaxWidth(int i4) {
        this.U = i4;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.L = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.M = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.R = charSequence;
        e0();
    }

    public void setQueryRefinementEnabled(boolean z4) {
        this.S = z4;
        i0.a aVar = this.P;
        if (aVar instanceof k0) {
            ((k0) aVar).x(z4 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f2714d0 = searchableInfo;
        if (searchableInfo != null) {
            f0();
            e0();
        }
        boolean I = I();
        this.V = I;
        if (I) {
            this.f2725q.setPrivateImeOptions("nm");
        }
        i0(J());
    }

    public void setSubmitButtonEnabled(boolean z4) {
        this.Q = z4;
        i0(J());
    }

    public void setSuggestionsAdapter(i0.a aVar) {
        this.P = aVar;
        this.f2725q.setAdapter(aVar);
    }

    void z() {
        if (this.f2733y.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f2727s.getPaddingLeft();
            Rect rect = new Rect();
            boolean b2 = a1.b(this);
            int dimensionPixelSize = this.N ? resources.getDimensionPixelSize(g.d.f9082c) + resources.getDimensionPixelSize(g.d.f9083d) : 0;
            this.f2725q.getDropDownBackground().getPadding(rect);
            this.f2725q.setDropDownHorizontalOffset(b2 ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f2725q.setDropDownWidth((((this.f2733y.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }
}
