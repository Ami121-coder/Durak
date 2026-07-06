package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m0 extends ContextWrapper {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f2944c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static ArrayList f2945d;
    private final Resources a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources.Theme f2946b;

    private m0(Context context) {
        super(context);
        if (!z0.c()) {
            this.a = new o0(this, context.getResources());
            this.f2946b = null;
            return;
        }
        z0 z0Var = new z0(this, context.getResources());
        this.a = z0Var;
        Resources.Theme newTheme = z0Var.newTheme();
        this.f2946b = newTheme;
        newTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        if ((context instanceof m0) || (context.getResources() instanceof o0) || (context.getResources() instanceof z0)) {
            return false;
        }
        return z0.c();
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f2944c) {
            try {
                ArrayList arrayList = f2945d;
                if (arrayList == null) {
                    f2945d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f2945d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f2945d.remove(size);
                        }
                    }
                    for (int size2 = f2945d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f2945d.get(size2);
                        m0 m0Var = weakReference2 != null ? (m0) weakReference2.get() : null;
                        if (m0Var != null && m0Var.getBaseContext() == context) {
                            return m0Var;
                        }
                    }
                }
                m0 m0Var2 = new m0(context);
                f2945d.add(new WeakReference(m0Var2));
                return m0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f2946b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i4) {
        Resources.Theme theme = this.f2946b;
        if (theme == null) {
            super.setTheme(i4);
        } else {
            theme.applyStyle(i4, true);
        }
    }
}
