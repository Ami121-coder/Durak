package androidx.transition;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class o {
    private Context a;

    /* renamed from: b, reason: collision with root package name */
    private int f8223b = -1;

    /* renamed from: c, reason: collision with root package name */
    private ViewGroup f8224c;

    /* renamed from: d, reason: collision with root package name */
    private View f8225d;

    /* renamed from: e, reason: collision with root package name */
    private Runnable f8226e;

    /* renamed from: f, reason: collision with root package name */
    private Runnable f8227f;

    public o(ViewGroup viewGroup, View view) {
        this.f8224c = viewGroup;
        this.f8225d = view;
    }

    public static o c(ViewGroup viewGroup) {
        return (o) viewGroup.getTag(n3.e.f12912e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(ViewGroup viewGroup, o oVar) {
        viewGroup.setTag(n3.e.f12912e, oVar);
    }

    public void a() {
        if (this.f8223b > 0 || this.f8225d != null) {
            d().removeAllViews();
            if (this.f8223b > 0) {
                LayoutInflater.from(this.a).inflate(this.f8223b, this.f8224c);
            } else {
                this.f8224c.addView(this.f8225d);
            }
        }
        Runnable runnable = this.f8226e;
        if (runnable != null) {
            runnable.run();
        }
        f(this.f8224c, this);
    }

    public void b() {
        Runnable runnable;
        if (c(this.f8224c) != this || (runnable = this.f8227f) == null) {
            return;
        }
        runnable.run();
    }

    public ViewGroup d() {
        return this.f8224c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.f8223b > 0;
    }

    public void g(Runnable runnable) {
        this.f8227f = runnable;
    }
}
