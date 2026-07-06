package androidx.core.app;

import android.app.RemoteInput;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class x {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final CharSequence f4514b;

    /* renamed from: c, reason: collision with root package name */
    private final CharSequence[] f4515c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f4516d;

    /* renamed from: e, reason: collision with root package name */
    private final int f4517e;

    /* renamed from: f, reason: collision with root package name */
    private final Bundle f4518f;

    /* renamed from: g, reason: collision with root package name */
    private final Set f4519g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static void a(Object obj, Intent intent, Bundle bundle) {
            RemoteInput.addResultsToIntent((RemoteInput[]) obj, intent, bundle);
        }

        public static RemoteInput b(x xVar) {
            Set d3;
            RemoteInput.Builder addExtras = new RemoteInput.Builder(xVar.i()).setLabel(xVar.h()).setChoices(xVar.e()).setAllowFreeFormInput(xVar.c()).addExtras(xVar.g());
            if (Build.VERSION.SDK_INT >= 26 && (d3 = xVar.d()) != null) {
                Iterator it = d3.iterator();
                while (it.hasNext()) {
                    b.d(addExtras, (String) it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(addExtras, xVar.f());
            }
            return addExtras.build();
        }

        static Bundle c(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        static void a(x xVar, Intent intent, Map<String, Uri> map) {
            RemoteInput.addDataResultToIntent(x.a(xVar), intent, map);
        }

        static Set<String> b(Object obj) {
            return ((RemoteInput) obj).getAllowedDataTypes();
        }

        static Map<String, Uri> c(Intent intent, String str) {
            return RemoteInput.getDataResultsFromIntent(intent, str);
        }

        static RemoteInput.Builder d(RemoteInput.Builder builder, String str, boolean z4) {
            return builder.setAllowDataType(str, z4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        static int a(Object obj) {
            return ((RemoteInput) obj).getEditChoicesBeforeSending();
        }

        static RemoteInput.Builder b(RemoteInput.Builder builder, int i4) {
            return builder.setEditChoicesBeforeSending(i4);
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
        private final String a;

        /* renamed from: d, reason: collision with root package name */
        private CharSequence f4522d;

        /* renamed from: e, reason: collision with root package name */
        private CharSequence[] f4523e;

        /* renamed from: b, reason: collision with root package name */
        private final Set f4520b = new HashSet();

        /* renamed from: c, reason: collision with root package name */
        private final Bundle f4521c = new Bundle();

        /* renamed from: f, reason: collision with root package name */
        private boolean f4524f = true;

        /* renamed from: g, reason: collision with root package name */
        private int f4525g = 0;

        public d(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.a = str;
        }

        public x a() {
            return new x(this.a, this.f4522d, this.f4523e, this.f4524f, this.f4525g, this.f4521c, this.f4520b);
        }

        public d b(CharSequence charSequence) {
            this.f4522d = charSequence;
            return this;
        }
    }

    x(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z4, int i4, Bundle bundle, Set set) {
        this.a = str;
        this.f4514b = charSequence;
        this.f4515c = charSequenceArr;
        this.f4516d = z4;
        this.f4517e = i4;
        this.f4518f = bundle;
        this.f4519g = set;
        if (f() == 2 && !c()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    static RemoteInput a(x xVar) {
        return a.b(xVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static RemoteInput[] b(x[] xVarArr) {
        if (xVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[xVarArr.length];
        for (int i4 = 0; i4 < xVarArr.length; i4++) {
            remoteInputArr[i4] = a(xVarArr[i4]);
        }
        return remoteInputArr;
    }

    public static Bundle j(Intent intent) {
        return a.c(intent);
    }

    public boolean c() {
        return this.f4516d;
    }

    public Set d() {
        return this.f4519g;
    }

    public CharSequence[] e() {
        return this.f4515c;
    }

    public int f() {
        return this.f4517e;
    }

    public Bundle g() {
        return this.f4518f;
    }

    public CharSequence h() {
        return this.f4514b;
    }

    public String i() {
        return this.a;
    }

    public boolean k() {
        return (c() || (e() != null && e().length != 0) || d() == null || d().isEmpty()) ? false : true;
    }
}
