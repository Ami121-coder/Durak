package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
class k0 extends i0.c implements View.OnClickListener {

    /* renamed from: m, reason: collision with root package name */
    private final SearchView f2915m;

    /* renamed from: n, reason: collision with root package name */
    private final SearchableInfo f2916n;

    /* renamed from: o, reason: collision with root package name */
    private final Context f2917o;

    /* renamed from: p, reason: collision with root package name */
    private final WeakHashMap f2918p;

    /* renamed from: q, reason: collision with root package name */
    private final int f2919q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f2920r;

    /* renamed from: s, reason: collision with root package name */
    private int f2921s;

    /* renamed from: t, reason: collision with root package name */
    private ColorStateList f2922t;

    /* renamed from: u, reason: collision with root package name */
    private int f2923u;

    /* renamed from: v, reason: collision with root package name */
    private int f2924v;

    /* renamed from: w, reason: collision with root package name */
    private int f2925w;

    /* renamed from: x, reason: collision with root package name */
    private int f2926x;

    /* renamed from: y, reason: collision with root package name */
    private int f2927y;

    /* renamed from: z, reason: collision with root package name */
    private int f2928z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        public final TextView a;

        /* renamed from: b, reason: collision with root package name */
        public final TextView f2929b;

        /* renamed from: c, reason: collision with root package name */
        public final ImageView f2930c;

        /* renamed from: d, reason: collision with root package name */
        public final ImageView f2931d;

        /* renamed from: e, reason: collision with root package name */
        public final ImageView f2932e;

        public a(View view) {
            this.a = (TextView) view.findViewById(R.id.text1);
            this.f2929b = (TextView) view.findViewById(R.id.text2);
            this.f2930c = (ImageView) view.findViewById(R.id.icon1);
            this.f2931d = (ImageView) view.findViewById(R.id.icon2);
            this.f2932e = (ImageView) view.findViewById(g.f.f9135s);
        }
    }

    public k0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f2920r = false;
        this.f2921s = 1;
        this.f2923u = -1;
        this.f2924v = -1;
        this.f2925w = -1;
        this.f2926x = -1;
        this.f2927y = -1;
        this.f2928z = -1;
        this.f2915m = searchView;
        this.f2916n = searchableInfo;
        this.f2919q = searchView.getSuggestionCommitIconResId();
        this.f2917o = context;
        this.f2918p = weakHashMap;
    }

    private void A(String str, Drawable drawable) {
        if (drawable != null) {
            this.f2918p.put(str, drawable.getConstantState());
        }
    }

    private void B(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable k(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f2918p.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence l(CharSequence charSequence) {
        if (this.f2922t == null) {
            TypedValue typedValue = new TypedValue();
            this.f2917o.getTheme().resolveAttribute(g.a.L, typedValue, true);
            this.f2922t = this.f2917o.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f2922t, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable m(ComponentName componentName) {
        PackageManager packageManager = this.f2917o.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e4) {
            Log.w("SuggestionsAdapter", e4.toString());
            return null;
        }
    }

    private Drawable n(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        if (!this.f2918p.containsKey(flattenToShortString)) {
            Drawable m4 = m(componentName);
            this.f2918p.put(flattenToShortString, m4 != null ? m4.getConstantState() : null);
            return m4;
        }
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f2918p.get(flattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f2917o.getResources());
    }

    public static String o(Cursor cursor, String str) {
        return w(cursor, cursor.getColumnIndex(str));
    }

    private Drawable p() {
        Drawable n4 = n(this.f2916n.getSearchActivity());
        return n4 != null ? n4 : this.f2917o.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable q(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return r(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream openInputStream = this.f2917o.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                return Drawable.createFromStream(openInputStream, null);
            } finally {
                try {
                    openInputStream.close();
                } catch (IOException e4) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e4);
                }
            }
        } catch (FileNotFoundException e5) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e5.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e5.getMessage());
        return null;
    }

    private Drawable s(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f2917o.getPackageName() + "/" + parseInt;
            Drawable k4 = k(str2);
            if (k4 != null) {
                return k4;
            }
            Drawable drawable = androidx.core.content.a.getDrawable(this.f2917o, parseInt);
            A(str2, drawable);
            return drawable;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable k5 = k(str);
            if (k5 != null) {
                return k5;
            }
            Drawable q4 = q(Uri.parse(str));
            A(str, q4);
            return q4;
        }
    }

    private Drawable t(Cursor cursor) {
        int i4 = this.f2926x;
        if (i4 == -1) {
            return null;
        }
        Drawable s4 = s(cursor.getString(i4));
        return s4 != null ? s4 : p();
    }

    private Drawable u(Cursor cursor) {
        int i4 = this.f2927y;
        if (i4 == -1) {
            return null;
        }
        return s(cursor.getString(i4));
    }

    private static String w(Cursor cursor, int i4) {
        if (i4 == -1) {
            return null;
        }
        try {
            return cursor.getString(i4);
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e4);
            return null;
        }
    }

    private void y(ImageView imageView, Drawable drawable, int i4) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i4);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void z(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    @Override // i0.a, i0.b.a
    public void a(Cursor cursor) {
        if (this.f2920r) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.f2923u = cursor.getColumnIndex("suggest_text_1");
                this.f2924v = cursor.getColumnIndex("suggest_text_2");
                this.f2925w = cursor.getColumnIndex("suggest_text_2_url");
                this.f2926x = cursor.getColumnIndex("suggest_icon_1");
                this.f2927y = cursor.getColumnIndex("suggest_icon_2");
                this.f2928z = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e4);
        }
    }

    @Override // i0.a, i0.b.a
    public CharSequence b(Cursor cursor) {
        String o2;
        String o4;
        if (cursor == null) {
            return null;
        }
        String o5 = o(cursor, "suggest_intent_query");
        if (o5 != null) {
            return o5;
        }
        if (this.f2916n.shouldRewriteQueryFromData() && (o4 = o(cursor, "suggest_intent_data")) != null) {
            return o4;
        }
        if (!this.f2916n.shouldRewriteQueryFromText() || (o2 = o(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return o2;
    }

    @Override // i0.b.a
    public Cursor c(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f2915m.getVisibility() == 0 && this.f2915m.getWindowVisibility() == 0) {
            try {
                Cursor v4 = v(this.f2916n, charSequence2, 50);
                if (v4 != null) {
                    v4.getCount();
                    return v4;
                }
            } catch (RuntimeException e4) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e4);
            }
        }
        return null;
    }

    @Override // i0.a
    public void e(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i4 = this.f2928z;
        int i5 = i4 != -1 ? cursor.getInt(i4) : 0;
        if (aVar.a != null) {
            z(aVar.a, w(cursor, this.f2923u));
        }
        if (aVar.f2929b != null) {
            String w2 = w(cursor, this.f2925w);
            CharSequence l4 = w2 != null ? l(w2) : w(cursor, this.f2924v);
            if (TextUtils.isEmpty(l4)) {
                TextView textView = aVar.a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.a.setMaxLines(1);
                }
            }
            z(aVar.f2929b, l4);
        }
        ImageView imageView = aVar.f2930c;
        if (imageView != null) {
            y(imageView, t(cursor), 4);
        }
        ImageView imageView2 = aVar.f2931d;
        if (imageView2 != null) {
            y(imageView2, u(cursor), 8);
        }
        int i6 = this.f2921s;
        if (i6 != 2 && (i6 != 1 || (i5 & 1) == 0)) {
            aVar.f2932e.setVisibility(8);
            return;
        }
        aVar.f2932e.setVisibility(0);
        aVar.f2932e.setTag(aVar.a.getText());
        aVar.f2932e.setOnClickListener(this);
    }

    @Override // i0.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i4, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i4, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View g4 = g(this.f2917o, d(), viewGroup);
            if (g4 != null) {
                ((a) g4.getTag()).a.setText(e4.toString());
            }
            return g4;
        }
    }

    @Override // i0.a, android.widget.Adapter
    public View getView(int i4, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i4, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View h4 = h(this.f2917o, d(), viewGroup);
            if (h4 != null) {
                ((a) h4.getTag()).a.setText(e4.toString());
            }
            return h4;
        }
    }

    @Override // i0.c, i0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        View h4 = super.h(context, cursor, viewGroup);
        h4.setTag(new a(h4));
        ((ImageView) h4.findViewById(g.f.f9135s)).setImageResource(this.f2919q);
        return h4;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        B(d());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        B(d());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f2915m.S((CharSequence) tag);
        }
    }

    Drawable r(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f2917o.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    parseInt = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (parseInt != 0) {
                return resourcesForApplication.getDrawable(parseInt);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    Cursor v(SearchableInfo searchableInfo, String str, int i4) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i4 > 0) {
            fragment.appendQueryParameter("limit", String.valueOf(i4));
        }
        return this.f2917o.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    public void x(int i4) {
        this.f2921s = i4;
    }
}
