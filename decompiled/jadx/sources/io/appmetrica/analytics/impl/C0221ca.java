package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import java.io.File;
import java.nio.charset.Charset;

/* renamed from: io.appmetrica.analytics.impl.ca, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0221ca implements Ao {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11043b;

    public C0221ca(Context context, String str) {
        this.a = context;
        this.f11043b = str;
    }

    @Override // io.appmetrica.analytics.impl.Ao
    public final String a() {
        try {
            File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(this.a, this.f11043b);
            if (fileFromSdkStorage == null) {
                return null;
            }
            fileFromSdkStorage.exists();
            File fileFromAppStorage = FileUtils.getFileFromAppStorage(this.a, this.f11043b);
            if (fileFromAppStorage != null) {
                FileUtils.copyToNullable(fileFromAppStorage, fileFromSdkStorage);
            }
            return j7.e.i(fileFromSdkStorage, (Charset) null, 1, (Object) null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // io.appmetrica.analytics.impl.Ao
    public final void a(String str) {
        try {
            File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(this.a, this.f11043b);
            if (fileFromSdkStorage != null) {
                j7.e.l(fileFromSdkStorage, str, (Charset) null, 2, (Object) null);
            }
        } catch (Throwable unused) {
        }
    }
}
