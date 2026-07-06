package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewTreeLifecycleOwner;

/* loaded from: classes.dex */
public class q extends Dialog implements androidx.lifecycle.n, x, i3.d {

    /* renamed from: b, reason: collision with root package name */
    private androidx.lifecycle.p f2015b;

    /* renamed from: c, reason: collision with root package name */
    private final i3.c f2016c;

    /* renamed from: d, reason: collision with root package name */
    private final OnBackPressedDispatcher f2017d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, int i4) {
        super(context, i4);
        kotlin.jvm.internal.p.i(context, "context");
        this.f2016c = i3.c.f9481d.a(this);
        this.f2017d = new OnBackPressedDispatcher(new Runnable() { // from class: androidx.activity.p
            @Override // java.lang.Runnable
            public final void run() {
                q.g(q.this);
            }
        });
    }

    private final androidx.lifecycle.p e() {
        androidx.lifecycle.p pVar = this.f2015b;
        if (pVar != null) {
            return pVar;
        }
        androidx.lifecycle.p pVar2 = new androidx.lifecycle.p(this);
        this.f2015b = pVar2;
        return pVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(q qVar) {
        kotlin.jvm.internal.p.i(qVar, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.p.i(view, "view");
        f();
        super.addContentView(view, layoutParams);
    }

    public void f() {
        Window window = getWindow();
        kotlin.jvm.internal.p.f(window);
        View decorView = window.getDecorView();
        kotlin.jvm.internal.p.h(decorView, "window!!.decorView");
        ViewTreeLifecycleOwner.b(decorView, this);
        Window window2 = getWindow();
        kotlin.jvm.internal.p.f(window2);
        View decorView2 = window2.getDecorView();
        kotlin.jvm.internal.p.h(decorView2, "window!!.decorView");
        ViewTreeOnBackPressedDispatcherOwner.b(decorView2, this);
        Window window3 = getWindow();
        kotlin.jvm.internal.p.f(window3);
        View decorView3 = window3.getDecorView();
        kotlin.jvm.internal.p.h(decorView3, "window!!.decorView");
        i3.e.a(decorView3, this);
    }

    @Override // androidx.lifecycle.n
    public Lifecycle getLifecycle() {
        return e();
    }

    @Override // androidx.activity.x
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.f2017d;
    }

    @Override // i3.d
    public androidx.savedstate.a getSavedStateRegistry() {
        return this.f2016c.b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f2017d.l();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackPressedDispatcher onBackPressedDispatcher = this.f2017d;
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            kotlin.jvm.internal.p.h(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            onBackPressedDispatcher.o(onBackInvokedDispatcher);
        }
        this.f2016c.d(bundle);
        e().e(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        kotlin.jvm.internal.p.h(onSaveInstanceState, "super.onSaveInstanceState()");
        this.f2016c.e(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        e().e(Lifecycle.Event.ON_RESUME);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onStop() {
        e().e(Lifecycle.Event.ON_DESTROY);
        this.f2015b = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i4) {
        f();
        super.setContentView(i4);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        kotlin.jvm.internal.p.i(view, "view");
        f();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.p.i(view, "view");
        f();
        super.setContentView(view, layoutParams);
    }
}
