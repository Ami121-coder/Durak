package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class o0 extends h0 {

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference f2957b;

    public o0(Context context, Resources resources) {
        super(resources);
        this.f2957b = new WeakReference(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i4) {
        Drawable a = a(i4);
        Context context = (Context) this.f2957b.get();
        if (a != null && context != null) {
            g0.h().x(context, i4, a);
        }
        return a;
    }
}
