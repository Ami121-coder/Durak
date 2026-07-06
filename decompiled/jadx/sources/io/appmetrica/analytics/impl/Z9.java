package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: classes4.dex */
public final class Z9 {
    public final File a;

    /* renamed from: b, reason: collision with root package name */
    public FileLock f10891b;

    /* renamed from: c, reason: collision with root package name */
    public RandomAccessFile f10892c;

    /* renamed from: d, reason: collision with root package name */
    public FileChannel f10893d;

    /* renamed from: e, reason: collision with root package name */
    public int f10894e;

    public Z9(Context context, String str) {
        this(a(context, str));
    }

    public Z9(File file) {
        this.f10894e = 0;
        this.a = file;
    }

    public Z9(String str) {
        this(FileUtils.getFileFromPath(str + Application.s("陼")));
    }

    public static File a(Context context, String str) {
        File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(context, str + Application.s("陼"));
        if (fileFromSdkStorage != null) {
            return fileFromSdkStorage;
        }
        throw new IllegalStateException(Application.s("難"));
    }

    public final synchronized void a() {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.a, Application.s("靖"));
            this.f10892c = randomAccessFile;
            FileChannel channel = randomAccessFile.getChannel();
            this.f10893d = channel;
            if (this.f10894e == 0) {
                this.f10891b = channel.lock();
            }
            this.f10894e++;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            this.a.getAbsolutePath();
            int i4 = this.f10894e - 1;
            this.f10894e = i4;
            if (i4 == 0) {
                Ka.a(this.f10891b);
            }
            ko.a((Closeable) this.f10892c);
            ko.a((Closeable) this.f10893d);
            this.f10892c = null;
            this.f10891b = null;
            this.f10893d = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
