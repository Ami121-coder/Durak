package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

/* loaded from: classes.dex */
class y0 {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final View f3027b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f3028c;

    /* renamed from: d, reason: collision with root package name */
    private final WindowManager.LayoutParams f3029d;

    /* renamed from: e, reason: collision with root package name */
    private final Rect f3030e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f3031f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f3032g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y0(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f3029d = layoutParams;
        this.f3030e = new Rect();
        this.f3031f = new int[2];
        this.f3032g = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(g.g.f9162u, (ViewGroup) null);
        this.f3027b = inflate;
        this.f3028c = (TextView) inflate.findViewById(g.f.f9141y);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = g.i.a;
        layoutParams.flags = 24;
    }

    private void a(View view, int i4, int i5, boolean z4, WindowManager.LayoutParams layoutParams) {
        int height;
        int i6;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.a.getResources().getDimensionPixelOffset(g.d.f9090k);
        if (view.getWidth() < dimensionPixelOffset) {
            i4 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.a.getResources().getDimensionPixelOffset(g.d.f9089j);
            height = i5 + dimensionPixelOffset2;
            i6 = i5 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i6 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.a.getResources().getDimensionPixelOffset(z4 ? g.d.f9092m : g.d.f9091l);
        View b2 = b(view);
        if (b2 == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        b2.getWindowVisibleDisplayFrame(this.f3030e);
        Rect rect = this.f3030e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f3030e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        b2.getLocationOnScreen(this.f3032g);
        view.getLocationOnScreen(this.f3031f);
        int[] iArr = this.f3031f;
        int i7 = iArr[0];
        int[] iArr2 = this.f3032g;
        int i8 = i7 - iArr2[0];
        iArr[0] = i8;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i8 + i4) - (b2.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f3027b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f3027b.getMeasuredHeight();
        int i9 = this.f3031f[1];
        int i10 = ((i6 + i9) - dimensionPixelOffset3) - measuredHeight;
        int i11 = i9 + height + dimensionPixelOffset3;
        if (z4) {
            if (i10 >= 0) {
                layoutParams.y = i10;
                return;
            } else {
                layoutParams.y = i11;
                return;
            }
        }
        if (measuredHeight + i11 <= this.f3030e.height()) {
            layoutParams.y = i11;
        } else {
            layoutParams.y = i10;
        }
    }

    private static View b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        if (d()) {
            ((WindowManager) this.a.getSystemService("window")).removeView(this.f3027b);
        }
    }

    boolean d() {
        return this.f3027b.getParent() != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(View view, int i4, int i5, boolean z4, CharSequence charSequence) {
        if (d()) {
            c();
        }
        this.f3028c.setText(charSequence);
        a(view, i4, i5, z4, this.f3029d);
        ((WindowManager) this.a.getSystemService("window")).addView(this.f3027b, this.f3029d);
    }
}
