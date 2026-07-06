package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Locale;
import java.util.UUID;

/* loaded from: classes4.dex */
public final class Ae {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final no f9932b;

    /* renamed from: c, reason: collision with root package name */
    public final oo f9933c;

    public Ae(Context context) {
        this(context, new no(), new oo());
    }

    public Ae(Context context, no noVar, oo ooVar) {
        this.a = context;
        this.f9932b = noVar;
        this.f9933c = ooVar;
    }

    public final String a(String str) {
        try {
            this.f9933c.getClass();
            if (!oo.a(str)) {
                this.f9932b.getClass();
                str = kotlin.text.g.J(UUID.randomUUID().toString(), Application.s("\uf6c4"), "", false, 4, (Object) null).toLowerCase(Locale.US);
            }
            File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(this.a, Application.s("\uf6c5"));
            if (fileFromSdkStorage != null && str != null) {
                Ka.a(str, new FileOutputStream(fileFromSdkStorage));
            }
            return str;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void a() {
        File fileFromAppStorage;
        Context context = this.a;
        String s4 = Application.s("\uf6c5");
        File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(context, s4);
        if (fileFromSdkStorage == null || fileFromSdkStorage.exists() || (fileFromAppStorage = FileUtils.getFileFromAppStorage(this.a, s4)) == null || !fileFromAppStorage.exists()) {
            return;
        }
        FileUtils.copyToNullable(fileFromAppStorage, fileFromSdkStorage);
    }
}
