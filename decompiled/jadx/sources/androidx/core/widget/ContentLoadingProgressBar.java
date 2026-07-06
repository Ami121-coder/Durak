package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: b, reason: collision with root package name */
    long f4732b;

    /* renamed from: c, reason: collision with root package name */
    boolean f4733c;

    /* renamed from: d, reason: collision with root package name */
    boolean f4734d;

    /* renamed from: e, reason: collision with root package name */
    boolean f4735e;

    /* renamed from: f, reason: collision with root package name */
    private final Runnable f4736f;

    /* renamed from: g, reason: collision with root package name */
    private final Runnable f4737g;

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4732b = -1L;
        this.f4733c = false;
        this.f4734d = false;
        this.f4735e = false;
        this.f4736f = new Runnable() { // from class: androidx.core.widget.d
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.this.c();
            }
        };
        this.f4737g = new Runnable() { // from class: androidx.core.widget.e
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.this.d();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        this.f4733c = false;
        this.f4732b = -1L;
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f4734d = false;
        if (this.f4735e) {
            return;
        }
        this.f4732b = System.currentTimeMillis();
        setVisibility(0);
    }

    private void e() {
        removeCallbacks(this.f4736f);
        removeCallbacks(this.f4737g);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        e();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }
}
