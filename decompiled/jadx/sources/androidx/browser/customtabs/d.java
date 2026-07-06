package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import b.a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class d {
    private final b.b a;

    /* renamed from: b, reason: collision with root package name */
    private final ComponentName f3056b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f3057c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends a.AbstractBinderC0084a {

        /* renamed from: b, reason: collision with root package name */
        private Handler f3058b = new Handler(Looper.getMainLooper());

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.browser.customtabs.c f3059c;

        /* renamed from: androidx.browser.customtabs.d$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0008a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f3061b;

            RunnableC0008a(Bundle bundle) {
                this.f3061b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f3059c.onUnminimized(this.f3061b);
            }
        }

        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f3063b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Bundle f3064c;

            b(int i4, Bundle bundle) {
                this.f3063b = i4;
                this.f3064c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f3059c.onNavigationEvent(this.f3063b, this.f3064c);
            }
        }

        /* loaded from: classes.dex */
        class c implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f3066b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Bundle f3067c;

            c(String str, Bundle bundle) {
                this.f3066b = str;
                this.f3067c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f3059c.extraCallback(this.f3066b, this.f3067c);
            }
        }

        /* renamed from: androidx.browser.customtabs.d$a$d, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0009d implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f3069b;

            RunnableC0009d(Bundle bundle) {
                this.f3069b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f3059c.onMessageChannelReady(this.f3069b);
            }
        }

        /* loaded from: classes.dex */
        class e implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f3071b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Bundle f3072c;

            e(String str, Bundle bundle) {
                this.f3071b = str;
                this.f3072c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f3059c.onPostMessage(this.f3071b, this.f3072c);
            }
        }

        /* loaded from: classes.dex */
        class f implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f3074b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Uri f3075c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f3076d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ Bundle f3077e;

            f(int i4, Uri uri, boolean z4, Bundle bundle) {
                this.f3074b = i4;
                this.f3075c = uri;
                this.f3076d = z4;
                this.f3077e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f3059c.onRelationshipValidationResult(this.f3074b, this.f3075c, this.f3076d, this.f3077e);
            }
        }

        /* loaded from: classes.dex */
        class g implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f3079b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f3080c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ Bundle f3081d;

            g(int i4, int i5, Bundle bundle) {
                this.f3079b = i4;
                this.f3080c = i5;
                this.f3081d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f3059c.onActivityResized(this.f3079b, this.f3080c, this.f3081d);
            }
        }

        /* loaded from: classes.dex */
        class h implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f3083b;

            h(Bundle bundle) {
                this.f3083b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f3059c.onWarmupCompleted(this.f3083b);
            }
        }

        /* loaded from: classes.dex */
        class i implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f3085b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f3086c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f3087d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f3088e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f3089f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ Bundle f3090g;

            i(int i4, int i5, int i6, int i7, int i8, Bundle bundle) {
                this.f3085b = i4;
                this.f3086c = i5;
                this.f3087d = i6;
                this.f3088e = i7;
                this.f3089f = i8;
                this.f3090g = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f3059c.onActivityLayout(this.f3085b, this.f3086c, this.f3087d, this.f3088e, this.f3089f, this.f3090g);
            }
        }

        /* loaded from: classes.dex */
        class j implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f3092b;

            j(Bundle bundle) {
                this.f3092b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f3059c.onMinimized(this.f3092b);
            }
        }

        a(androidx.browser.customtabs.c cVar) {
            this.f3059c = cVar;
        }

        @Override // b.a
        public void B(int i4, int i5, Bundle bundle) {
            if (this.f3059c == null) {
                return;
            }
            this.f3058b.post(new g(i4, i5, bundle));
        }

        @Override // b.a
        public void I(int i4, Bundle bundle) {
            if (this.f3059c == null) {
                return;
            }
            this.f3058b.post(new b(i4, bundle));
        }

        @Override // b.a
        public void J(String str, Bundle bundle) {
            if (this.f3059c == null) {
                return;
            }
            this.f3058b.post(new e(str, bundle));
        }

        @Override // b.a
        public void K(Bundle bundle) {
            if (this.f3059c == null) {
                return;
            }
            this.f3058b.post(new RunnableC0009d(bundle));
        }

        @Override // b.a
        public void L(int i4, Uri uri, boolean z4, Bundle bundle) {
            if (this.f3059c == null) {
                return;
            }
            this.f3058b.post(new f(i4, uri, z4, bundle));
        }

        @Override // b.a
        public void c(int i4, int i5, int i6, int i7, int i8, Bundle bundle) {
            if (this.f3059c == null) {
                return;
            }
            this.f3058b.post(new i(i4, i5, i6, i7, i8, bundle));
        }

        @Override // b.a
        public Bundle e(String str, Bundle bundle) {
            androidx.browser.customtabs.c cVar = this.f3059c;
            if (cVar == null) {
                return null;
            }
            return cVar.extraCallbackWithResult(str, bundle);
        }

        @Override // b.a
        public void m(String str, Bundle bundle) {
            if (this.f3059c == null) {
                return;
            }
            this.f3058b.post(new c(str, bundle));
        }

        @Override // b.a
        public void q(Bundle bundle) {
            if (this.f3059c == null) {
                return;
            }
            this.f3058b.post(new h(bundle));
        }

        @Override // b.a
        public void x(Bundle bundle) {
            if (this.f3059c == null) {
                return;
            }
            this.f3058b.post(new j(bundle));
        }

        @Override // b.a
        public void z(Bundle bundle) {
            if (this.f3059c == null) {
                return;
            }
            this.f3058b.post(new RunnableC0008a(bundle));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(b.b bVar, ComponentName componentName, Context context) {
        this.a = bVar;
        this.f3056b = componentName;
        this.f3057c = context;
    }

    public static boolean a(Context context, String str, g gVar) {
        gVar.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, gVar, 33);
    }

    private a.AbstractBinderC0084a b(c cVar) {
        return new a(cVar);
    }

    public static String c(Context context, List list) {
        return d(context, list, false);
    }

    public static String d(Context context, List list, boolean z4) {
        ResolveInfo resolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z4 && (resolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    private h f(c cVar, PendingIntent pendingIntent) {
        boolean y4;
        a.AbstractBinderC0084a b2 = b(cVar);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                y4 = this.a.p(b2, bundle);
            } else {
                y4 = this.a.y(b2);
            }
            if (y4) {
                return new h(this.a, b2, this.f3056b, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    public h e(c cVar) {
        return f(cVar, null);
    }

    public boolean g(long j2) {
        try {
            return this.a.w(j2);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
