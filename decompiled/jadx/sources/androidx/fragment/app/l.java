package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public abstract class l extends i {

    /* renamed from: b, reason: collision with root package name */
    private final Activity f5461b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f5462c;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f5463d;

    /* renamed from: e, reason: collision with root package name */
    private final int f5464e;

    /* renamed from: f, reason: collision with root package name */
    final FragmentManager f5465f;

    l(Activity activity, Context context, Handler handler, int i4) {
        this.f5465f = new t();
        this.f5461b = activity;
        this.f5462c = (Context) d0.g.g(context, "context == null");
        this.f5463d = (Handler) d0.g.g(handler, "handler == null");
        this.f5464e = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Activity e() {
        return this.f5461b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context f() {
        return this.f5462c;
    }

    public Handler g() {
        return this.f5463d;
    }

    public abstract void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object i();

    public abstract LayoutInflater j();

    public void k(Fragment fragment, String[] strArr, int i4) {
    }

    public abstract boolean l(String str);

    public void m(Fragment fragment, Intent intent, int i4, Bundle bundle) {
        if (i4 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        androidx.core.content.a.startActivity(this.f5462c, intent, bundle);
    }

    public void n(Fragment fragment, IntentSender intentSender, int i4, Intent intent, int i5, int i6, int i7, Bundle bundle) {
        if (i4 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        androidx.core.app.b.l(this.f5461b, intentSender, i4, intent, i5, i6, i7, bundle);
    }

    public abstract void o();
}
