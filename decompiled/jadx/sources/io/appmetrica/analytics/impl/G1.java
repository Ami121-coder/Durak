package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class G1 {
    public final C0195ba a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10146b;

    public G1() {
        this(new C0195ba());
    }

    public G1(C0195ba c0195ba) {
        this.f10146b = false;
        this.a = c0195ba;
    }

    public final synchronized long a(Context context) {
        String a;
        try {
            C0195ba c0195ba = this.a;
            String s4 = Application.s("\uf75c");
            c0195ba.getClass();
            a = Ka.a(FileUtils.getFileFromAppStorage(context, s4));
        } catch (Throwable unused) {
        }
        return TextUtils.isEmpty(a) ? 0L : new JSONObject(a).optLong(Application.s("\uf75d"));
    }

    public final void b(Context context) {
        synchronized (this) {
        }
        if (this.f10146b) {
            return;
        }
        long a = a(context);
        if (a > 0) {
            try {
                Thread.sleep(a);
            } catch (Throwable unused) {
            }
        }
        this.f10146b = true;
    }
}
