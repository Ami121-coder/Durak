package o0;

import android.text.Editable;
import androidx.emoji2.text.o;

/* loaded from: classes.dex */
final class b extends Editable.Factory {
    private static final Object a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f12920b;

    /* renamed from: c, reason: collision with root package name */
    private static Class f12921c;

    private b() {
        try {
            f12921c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f12920b == null) {
            synchronized (a) {
                try {
                    if (f12920b == null) {
                        f12920b = new b();
                    }
                } finally {
                }
            }
        }
        return f12920b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f12921c;
        return cls != null ? o.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
