package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import java.io.File;

/* renamed from: io.appmetrica.analytics.impl.da, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0247da {
    public volatile Boolean a;

    public final void a(Context context) {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        boolean z4 = false;
                        try {
                            File fileFromAppStorage = FileUtils.getFileFromAppStorage(context, Application.s("ﭛ"));
                            boolean exists = fileFromAppStorage != null ? fileFromAppStorage.exists() : false;
                            File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(context, Application.s("ﭛ"));
                            boolean exists2 = fileFromSdkStorage != null ? fileFromSdkStorage.exists() : false;
                            if (exists || exists2) {
                                z4 = true;
                            }
                        } catch (Throwable unused) {
                        }
                        this.a = Boolean.valueOf(z4);
                    }
                    z6.q qVar = z6.q.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
