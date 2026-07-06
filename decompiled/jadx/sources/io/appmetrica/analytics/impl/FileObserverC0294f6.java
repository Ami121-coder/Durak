package io.appmetrica.analytics.impl;

import android.os.FileObserver;
import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;

/* renamed from: io.appmetrica.analytics.impl.f6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class FileObserverC0294f6 extends FileObserver {
    public final Consumer a;

    /* renamed from: b, reason: collision with root package name */
    public final File f11251b;

    /* renamed from: c, reason: collision with root package name */
    public final C0195ba f11252c;

    public FileObserverC0294f6(File file, C0346h6 c0346h6, C0195ba c0195ba) {
        super(file.getAbsolutePath(), 8);
        this.a = c0346h6;
        this.f11251b = file;
        this.f11252c = c0195ba;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i4, String str) {
        if (i4 != 8 || TextUtils.isEmpty(str)) {
            return;
        }
        Consumer consumer = this.a;
        C0195ba c0195ba = this.f11252c;
        File file = this.f11251b;
        c0195ba.getClass();
        consumer.consume(new File(file, str));
    }
}
