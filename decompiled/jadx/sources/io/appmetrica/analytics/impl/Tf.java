package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;

/* loaded from: classes4.dex */
public final class Tf implements Runnable {
    public final File a;

    /* renamed from: b, reason: collision with root package name */
    public final Consumer f10605b;

    public Tf(File file, C0346h6 c0346h6) {
        this.a = file;
        this.f10605b = c0346h6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File[] listFiles;
        if (!this.a.exists() || !this.a.isDirectory() || (listFiles = this.a.listFiles()) == null || listFiles.length == 0) {
            return;
        }
        for (File file : listFiles) {
            try {
                this.f10605b.consume(file);
            } catch (Throwable unused) {
            }
        }
    }
}
