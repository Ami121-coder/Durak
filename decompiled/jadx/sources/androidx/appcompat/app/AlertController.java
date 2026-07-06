package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.x0;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class AlertController {
    NestedScrollView A;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    private int J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    Handler R;
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    final u f2052b;

    /* renamed from: c, reason: collision with root package name */
    private final Window f2053c;

    /* renamed from: d, reason: collision with root package name */
    private final int f2054d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f2055e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f2056f;

    /* renamed from: g, reason: collision with root package name */
    ListView f2057g;

    /* renamed from: h, reason: collision with root package name */
    private View f2058h;

    /* renamed from: i, reason: collision with root package name */
    private int f2059i;

    /* renamed from: j, reason: collision with root package name */
    private int f2060j;

    /* renamed from: k, reason: collision with root package name */
    private int f2061k;

    /* renamed from: l, reason: collision with root package name */
    private int f2062l;

    /* renamed from: m, reason: collision with root package name */
    private int f2063m;

    /* renamed from: o, reason: collision with root package name */
    Button f2065o;

    /* renamed from: p, reason: collision with root package name */
    private CharSequence f2066p;

    /* renamed from: q, reason: collision with root package name */
    Message f2067q;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f2068r;

    /* renamed from: s, reason: collision with root package name */
    Button f2069s;

    /* renamed from: t, reason: collision with root package name */
    private CharSequence f2070t;

    /* renamed from: u, reason: collision with root package name */
    Message f2071u;

    /* renamed from: v, reason: collision with root package name */
    private Drawable f2072v;

    /* renamed from: w, reason: collision with root package name */
    Button f2073w;

    /* renamed from: x, reason: collision with root package name */
    private CharSequence f2074x;

    /* renamed from: y, reason: collision with root package name */
    Message f2075y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f2076z;

    /* renamed from: n, reason: collision with root package name */
    private boolean f2064n = false;
    private int B = 0;
    int I = -1;
    private int Q = 0;
    private final View.OnClickListener S = new a();

    /* loaded from: classes.dex */
    public static class RecycleListView extends ListView {

        /* renamed from: b, reason: collision with root package name */
        private final int f2077b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2078c;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.j.f9199e2);
            this.f2078c = obtainStyledAttributes.getDimensionPixelOffset(g.j.f9204f2, -1);
            this.f2077b = obtainStyledAttributes.getDimensionPixelOffset(g.j.f9209g2, -1);
        }

        public void a(boolean z4, boolean z5) {
            if (z5 && z4) {
                return;
            }
            setPadding(getPaddingLeft(), z4 ? getPaddingTop() : this.f2077b, getPaddingRight(), z5 ? getPaddingBottom() : this.f2078c);
        }
    }

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            Message obtain = (view != alertController.f2065o || (message3 = alertController.f2067q) == null) ? (view != alertController.f2069s || (message2 = alertController.f2071u) == null) ? (view != alertController.f2073w || (message = alertController.f2075y) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
            if (obtain != null) {
                obtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f2052b).sendToTarget();
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public DialogInterface.OnMultiChoiceClickListener J;
        public Cursor K;
        public String L;
        public String M;
        public AdapterView.OnItemSelectedListener N;
        public final Context a;

        /* renamed from: b, reason: collision with root package name */
        public final LayoutInflater f2080b;

        /* renamed from: d, reason: collision with root package name */
        public Drawable f2082d;

        /* renamed from: f, reason: collision with root package name */
        public CharSequence f2084f;

        /* renamed from: g, reason: collision with root package name */
        public View f2085g;

        /* renamed from: h, reason: collision with root package name */
        public CharSequence f2086h;

        /* renamed from: i, reason: collision with root package name */
        public CharSequence f2087i;

        /* renamed from: j, reason: collision with root package name */
        public Drawable f2088j;

        /* renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f2089k;

        /* renamed from: l, reason: collision with root package name */
        public CharSequence f2090l;

        /* renamed from: m, reason: collision with root package name */
        public Drawable f2091m;

        /* renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f2092n;

        /* renamed from: o, reason: collision with root package name */
        public CharSequence f2093o;

        /* renamed from: p, reason: collision with root package name */
        public Drawable f2094p;

        /* renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f2095q;

        /* renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f2097s;

        /* renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f2098t;

        /* renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f2099u;

        /* renamed from: v, reason: collision with root package name */
        public CharSequence[] f2100v;

        /* renamed from: w, reason: collision with root package name */
        public ListAdapter f2101w;

        /* renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f2102x;

        /* renamed from: y, reason: collision with root package name */
        public int f2103y;

        /* renamed from: z, reason: collision with root package name */
        public View f2104z;

        /* renamed from: c, reason: collision with root package name */
        public int f2081c = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f2083e = 0;
        public boolean E = false;
        public int I = -1;
        public boolean O = true;

        /* renamed from: r, reason: collision with root package name */
        public boolean f2096r = true;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a extends ArrayAdapter {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ RecycleListView f2105b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i4, int i5, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i4, i5, charSequenceArr);
                this.f2105b = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i4, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i4, view, viewGroup);
                boolean[] zArr = b.this.F;
                if (zArr != null && zArr[i4]) {
                    this.f2105b.setItemChecked(i4, true);
                }
                return view2;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0003b extends CursorAdapter {

            /* renamed from: b, reason: collision with root package name */
            private final int f2107b;

            /* renamed from: c, reason: collision with root package name */
            private final int f2108c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ RecycleListView f2109d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ AlertController f2110e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0003b(Context context, Cursor cursor, boolean z4, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z4);
                this.f2109d = recycleListView;
                this.f2110e = alertController;
                Cursor cursor2 = getCursor();
                this.f2107b = cursor2.getColumnIndexOrThrow(b.this.L);
                this.f2108c = cursor2.getColumnIndexOrThrow(b.this.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f2107b));
                this.f2109d.setItemChecked(cursor.getPosition(), cursor.getInt(this.f2108c) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f2080b.inflate(this.f2110e.M, viewGroup, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class c implements AdapterView.OnItemClickListener {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AlertController f2112b;

            c(AlertController alertController) {
                this.f2112b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i4, long j2) {
                b.this.f2102x.onClick(this.f2112b.f2052b, i4);
                if (b.this.H) {
                    return;
                }
                this.f2112b.f2052b.dismiss();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class d implements AdapterView.OnItemClickListener {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ RecycleListView f2114b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ AlertController f2115c;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f2114b = recycleListView;
                this.f2115c = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i4, long j2) {
                boolean[] zArr = b.this.F;
                if (zArr != null) {
                    zArr[i4] = this.f2114b.isItemChecked(i4);
                }
                b.this.J.onClick(this.f2115c.f2052b, i4, this.f2114b.isItemChecked(i4));
            }
        }

        public b(Context context) {
            this.a = context;
            this.f2080b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            ListAdapter listAdapter;
            RecycleListView recycleListView = (RecycleListView) this.f2080b.inflate(alertController.L, (ViewGroup) null);
            if (this.G) {
                listAdapter = this.K == null ? new a(this.a, alertController.M, R.id.text1, this.f2100v, recycleListView) : new C0003b(this.a, this.K, false, recycleListView, alertController);
            } else {
                int i4 = this.H ? alertController.N : alertController.O;
                if (this.K != null) {
                    listAdapter = new SimpleCursorAdapter(this.a, i4, this.K, new String[]{this.L}, new int[]{R.id.text1});
                } else {
                    listAdapter = this.f2101w;
                    if (listAdapter == null) {
                        listAdapter = new d(this.a, i4, R.id.text1, this.f2100v);
                    }
                }
            }
            alertController.H = listAdapter;
            alertController.I = this.I;
            if (this.f2102x != null) {
                recycleListView.setOnItemClickListener(new c(alertController));
            } else if (this.J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.H) {
                recycleListView.setChoiceMode(1);
            } else if (this.G) {
                recycleListView.setChoiceMode(2);
            }
            alertController.f2057g = recycleListView;
        }

        public void a(AlertController alertController) {
            View view = this.f2085g;
            if (view != null) {
                alertController.k(view);
            } else {
                CharSequence charSequence = this.f2084f;
                if (charSequence != null) {
                    alertController.p(charSequence);
                }
                Drawable drawable = this.f2082d;
                if (drawable != null) {
                    alertController.m(drawable);
                }
                int i4 = this.f2081c;
                if (i4 != 0) {
                    alertController.l(i4);
                }
                int i5 = this.f2083e;
                if (i5 != 0) {
                    alertController.l(alertController.c(i5));
                }
            }
            CharSequence charSequence2 = this.f2086h;
            if (charSequence2 != null) {
                alertController.n(charSequence2);
            }
            CharSequence charSequence3 = this.f2087i;
            if (charSequence3 != null || this.f2088j != null) {
                alertController.j(-1, charSequence3, this.f2089k, null, this.f2088j);
            }
            CharSequence charSequence4 = this.f2090l;
            if (charSequence4 != null || this.f2091m != null) {
                alertController.j(-2, charSequence4, this.f2092n, null, this.f2091m);
            }
            CharSequence charSequence5 = this.f2093o;
            if (charSequence5 != null || this.f2094p != null) {
                alertController.j(-3, charSequence5, this.f2095q, null, this.f2094p);
            }
            if (this.f2100v != null || this.K != null || this.f2101w != null) {
                b(alertController);
            }
            View view2 = this.f2104z;
            if (view2 != null) {
                if (this.E) {
                    alertController.s(view2, this.A, this.B, this.C, this.D);
                    return;
                } else {
                    alertController.r(view2);
                    return;
                }
            }
            int i6 = this.f2103y;
            if (i6 != 0) {
                alertController.q(i6);
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class c extends Handler {
        private WeakReference a;

        public c(DialogInterface dialogInterface) {
            this.a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i4 = message.what;
            if (i4 == -3 || i4 == -2 || i4 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.a.get(), message.what);
            } else {
                if (i4 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends ArrayAdapter {
        public d(Context context, int i4, int i5, CharSequence[] charSequenceArr) {
            super(context, i4, i5, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i4) {
            return i4;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, u uVar, Window window) {
        this.a = context;
        this.f2052b = uVar;
        this.f2053c = window;
        this.R = new c(uVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, g.j.H, g.a.f9058k, 0);
        this.J = obtainStyledAttributes.getResourceId(g.j.I, 0);
        this.K = obtainStyledAttributes.getResourceId(g.j.K, 0);
        this.L = obtainStyledAttributes.getResourceId(g.j.M, 0);
        this.M = obtainStyledAttributes.getResourceId(g.j.N, 0);
        this.N = obtainStyledAttributes.getResourceId(g.j.P, 0);
        this.O = obtainStyledAttributes.getResourceId(g.j.L, 0);
        this.P = obtainStyledAttributes.getBoolean(g.j.O, true);
        this.f2054d = obtainStyledAttributes.getDimensionPixelSize(g.j.J, 0);
        obtainStyledAttributes.recycle();
        uVar.k(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    private ViewGroup h(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int i() {
        int i4 = this.K;
        return (i4 != 0 && this.Q == 1) ? i4 : this.J;
    }

    private void o(ViewGroup viewGroup, View view, int i4, int i5) {
        View findViewById = this.f2053c.findViewById(g.f.B);
        View findViewById2 = this.f2053c.findViewById(g.f.A);
        x0.z0(view, i4, i5);
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
        }
        if (findViewById2 != null) {
            viewGroup.removeView(findViewById2);
        }
    }

    private void t(ViewGroup viewGroup) {
        int i4;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f2065o = button;
        button.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f2066p) && this.f2068r == null) {
            this.f2065o.setVisibility(8);
            i4 = 0;
        } else {
            this.f2065o.setText(this.f2066p);
            Drawable drawable = this.f2068r;
            if (drawable != null) {
                int i5 = this.f2054d;
                drawable.setBounds(0, 0, i5, i5);
                this.f2065o.setCompoundDrawables(this.f2068r, null, null, null);
            }
            this.f2065o.setVisibility(0);
            i4 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f2069s = button2;
        button2.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f2070t) && this.f2072v == null) {
            this.f2069s.setVisibility(8);
        } else {
            this.f2069s.setText(this.f2070t);
            Drawable drawable2 = this.f2072v;
            if (drawable2 != null) {
                int i6 = this.f2054d;
                drawable2.setBounds(0, 0, i6, i6);
                this.f2069s.setCompoundDrawables(this.f2072v, null, null, null);
            }
            this.f2069s.setVisibility(0);
            i4 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f2073w = button3;
        button3.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f2074x) && this.f2076z == null) {
            this.f2073w.setVisibility(8);
        } else {
            this.f2073w.setText(this.f2074x);
            Drawable drawable3 = this.f2076z;
            if (drawable3 != null) {
                int i7 = this.f2054d;
                drawable3.setBounds(0, 0, i7, i7);
                this.f2073w.setCompoundDrawables(this.f2076z, null, null, null);
            }
            this.f2073w.setVisibility(0);
            i4 |= 4;
        }
        if (y(this.a)) {
            if (i4 == 1) {
                b(this.f2065o);
            } else if (i4 == 2) {
                b(this.f2069s);
            } else if (i4 == 4) {
                b(this.f2073w);
            }
        }
        if (i4 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f2053c.findViewById(g.f.C);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f2056f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.A.removeView(this.F);
        if (this.f2057g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
        int indexOfChild = viewGroup2.indexOfChild(this.A);
        viewGroup2.removeViewAt(indexOfChild);
        viewGroup2.addView(this.f2057g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void v(ViewGroup viewGroup) {
        View view = this.f2058h;
        if (view == null) {
            view = this.f2059i != 0 ? LayoutInflater.from(this.a).inflate(this.f2059i, viewGroup, false) : null;
        }
        boolean z4 = view != null;
        if (!z4 || !a(view)) {
            this.f2053c.setFlags(131072, 131072);
        }
        if (!z4) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f2053c.findViewById(g.f.f9131o);
        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
        if (this.f2064n) {
            frameLayout.setPadding(this.f2060j, this.f2061k, this.f2062l, this.f2063m);
        }
        if (this.f2057g != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void w(ViewGroup viewGroup) {
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f2053c.findViewById(g.f.U).setVisibility(8);
            return;
        }
        this.D = (ImageView) this.f2053c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f2055e) || !this.P) {
            this.f2053c.findViewById(g.f.U).setVisibility(8);
            this.D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f2053c.findViewById(g.f.f9127k);
        this.E = textView;
        textView.setText(this.f2055e);
        int i4 = this.B;
        if (i4 != 0) {
            this.D.setImageResource(i4);
            return;
        }
        Drawable drawable = this.C;
        if (drawable != null) {
            this.D.setImageDrawable(drawable);
        } else {
            this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
            this.D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        View findViewById;
        ListAdapter listAdapter;
        View findViewById2;
        View findViewById3 = this.f2053c.findViewById(g.f.f9142z);
        int i4 = g.f.V;
        View findViewById4 = findViewById3.findViewById(i4);
        int i5 = g.f.f9130n;
        View findViewById5 = findViewById3.findViewById(i5);
        int i6 = g.f.f9128l;
        View findViewById6 = findViewById3.findViewById(i6);
        ViewGroup viewGroup = (ViewGroup) findViewById3.findViewById(g.f.f9132p);
        v(viewGroup);
        View findViewById7 = viewGroup.findViewById(i4);
        View findViewById8 = viewGroup.findViewById(i5);
        View findViewById9 = viewGroup.findViewById(i6);
        ViewGroup h4 = h(findViewById7, findViewById4);
        ViewGroup h5 = h(findViewById8, findViewById5);
        ViewGroup h6 = h(findViewById9, findViewById6);
        u(h5);
        t(h6);
        w(h4);
        boolean z4 = viewGroup.getVisibility() != 8;
        boolean z5 = (h4 == null || h4.getVisibility() == 8) ? 0 : 1;
        boolean z6 = (h6 == null || h6.getVisibility() == 8) ? false : true;
        if (!z6 && h5 != null && (findViewById2 = h5.findViewById(g.f.Q)) != null) {
            findViewById2.setVisibility(0);
        }
        if (z5 != 0) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View findViewById10 = (this.f2056f == null && this.f2057g == null) ? null : h4.findViewById(g.f.T);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        } else if (h5 != null && (findViewById = h5.findViewById(g.f.R)) != null) {
            findViewById.setVisibility(0);
        }
        ListView listView = this.f2057g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z5, z6);
        }
        if (!z4) {
            View view = this.f2057g;
            if (view == null) {
                view = this.A;
            }
            if (view != null) {
                o(h5, view, z5 | (z6 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f2057g;
        if (listView2 == null || (listAdapter = this.H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i7 = this.I;
        if (i7 > -1) {
            listView2.setItemChecked(i7, true);
            listView2.setSelection(i7);
        }
    }

    private static boolean y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(g.a.f9057j, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i4) {
        TypedValue typedValue = new TypedValue();
        this.a.getTheme().resolveAttribute(i4, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f2057g;
    }

    public void e() {
        this.f2052b.setContentView(i());
        x();
    }

    public boolean f(int i4, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public boolean g(int i4, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public void j(int i4, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i4, onClickListener);
        }
        if (i4 == -3) {
            this.f2074x = charSequence;
            this.f2075y = message;
            this.f2076z = drawable;
        } else if (i4 == -2) {
            this.f2070t = charSequence;
            this.f2071u = message;
            this.f2072v = drawable;
        } else {
            if (i4 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f2066p = charSequence;
            this.f2067q = message;
            this.f2068r = drawable;
        }
    }

    public void k(View view) {
        this.G = view;
    }

    public void l(int i4) {
        this.C = null;
        this.B = i4;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (i4 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageResource(this.B);
            }
        }
    }

    public void m(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageDrawable(drawable);
            }
        }
    }

    public void n(CharSequence charSequence) {
        this.f2056f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void p(CharSequence charSequence) {
        this.f2055e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(int i4) {
        this.f2058h = null;
        this.f2059i = i4;
        this.f2064n = false;
    }

    public void r(View view) {
        this.f2058h = view;
        this.f2059i = 0;
        this.f2064n = false;
    }

    public void s(View view, int i4, int i5, int i6, int i7) {
        this.f2058h = view;
        this.f2059i = 0;
        this.f2064n = true;
        this.f2060j = i4;
        this.f2061k = i5;
        this.f2062l = i6;
        this.f2063m = i7;
    }
}
