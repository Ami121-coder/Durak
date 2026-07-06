package androidx.browser.customtabs;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.browser.customtabs.b;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e {
    public final Intent a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f3094b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {
        static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {
        static void a(ActivityOptions activityOptions, boolean z4) {
            activityOptions.setShareIdentityEnabled(z4);
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: c, reason: collision with root package name */
        private ArrayList f3096c;

        /* renamed from: d, reason: collision with root package name */
        private ActivityOptions f3097d;

        /* renamed from: e, reason: collision with root package name */
        private ArrayList f3098e;

        /* renamed from: f, reason: collision with root package name */
        private SparseArray f3099f;

        /* renamed from: g, reason: collision with root package name */
        private Bundle f3100g;

        /* renamed from: j, reason: collision with root package name */
        private boolean f3103j;
        private final Intent a = new Intent("android.intent.action.VIEW");

        /* renamed from: b, reason: collision with root package name */
        private final b.a f3095b = new b.a();

        /* renamed from: h, reason: collision with root package name */
        private int f3101h = 0;

        /* renamed from: i, reason: collision with root package name */
        private boolean f3102i = true;

        public d() {
        }

        public d(h hVar) {
            if (hVar != null) {
                f(hVar);
            }
        }

        private void c() {
            String a = b.a();
            if (TextUtils.isEmpty(a)) {
                return;
            }
            Bundle bundleExtra = this.a.hasExtra("com.android.browser.headers") ? this.a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", a);
            this.a.putExtra("com.android.browser.headers", bundleExtra);
        }

        private void g(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.a.putExtras(bundle);
        }

        private void h() {
            if (this.f3097d == null) {
                this.f3097d = a.a();
            }
            c.a(this.f3097d, this.f3103j);
        }

        public e a() {
            if (!this.a.hasExtra("android.support.customtabs.extra.SESSION")) {
                g(null, null);
            }
            ArrayList<? extends Parcelable> arrayList = this.f3096c;
            if (arrayList != null) {
                this.a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f3098e;
            if (arrayList2 != null) {
                this.a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f3102i);
            this.a.putExtras(this.f3095b.a().a());
            Bundle bundle = this.f3100g;
            if (bundle != null) {
                this.a.putExtras(bundle);
            }
            if (this.f3099f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f3099f);
                this.a.putExtras(bundle2);
            }
            this.a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f3101h);
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 24) {
                c();
            }
            if (i4 >= 34) {
                h();
            }
            ActivityOptions activityOptions = this.f3097d;
            return new e(this.a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        public d b(int i4) {
            if (i4 < 0 || i4 > 2) {
                throw new IllegalArgumentException("Invalid value for the position argument");
            }
            this.a.putExtra("androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION", i4);
            return this;
        }

        public d d(int i4) {
            return e(i4, 0);
        }

        public d e(int i4, int i5) {
            if (i4 <= 0) {
                throw new IllegalArgumentException("Invalid value for the initialHeightPx argument");
            }
            if (i5 < 0 || i5 > 2) {
                throw new IllegalArgumentException("Invalid value for the activityHeightResizeBehavior argument");
            }
            this.a.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX", i4);
            this.a.putExtra("androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR", i5);
            return this;
        }

        public d f(h hVar) {
            this.a.setPackage(hVar.e().getPackageName());
            g(hVar.d(), hVar.f());
            return this;
        }
    }

    e(Intent intent, Bundle bundle) {
        this.a = intent;
        this.f3094b = bundle;
    }

    public void a(Context context, Uri uri) {
        this.a.setData(uri);
        androidx.core.content.a.startActivity(context, this.a, this.f3094b);
    }
}
