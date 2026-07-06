package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.io.Closeable;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: classes4.dex */
public abstract class Ka {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.io.File r9) {
        /*
            r0 = 0
            if (r9 == 0) goto L82
            boolean r1 = r9.exists()
            if (r1 != 0) goto Lb
            goto L82
        Lb:
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> L77
            java.lang.String r2 = "\uf83c"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> L77
            r1.<init>(r9, r2)     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> L77
            java.nio.channels.FileChannel r2 = r1.getChannel()     // Catch: java.lang.Throwable -> L46 java.lang.Throwable -> L49
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r8 = 1
            r4 = 0
            r3 = r2
            java.nio.channels.FileLock r3 = r3.lock(r4, r6, r8)     // Catch: java.lang.Throwable -> L46 java.lang.Throwable -> L49
            long r4 = r9.length()     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L79
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L79
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r4)     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L79
            r2.read(r4)     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L79
            r4.flip()     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L79
            byte[] r2 = r4.array()     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L79
            r9.getAbsolutePath()
            a(r3)
            io.appmetrica.analytics.impl.ko.a(r1)
            goto L83
        L44:
            r2 = move-exception
            goto L4f
        L46:
            r2 = move-exception
            r3 = r0
            goto L4f
        L49:
            r3 = r0
            goto L79
        L4b:
            r1 = move-exception
            r2 = r1
            r1 = r0
            r3 = r1
        L4f:
            io.appmetrica.analytics.impl.Pj r4 = io.appmetrica.analytics.impl.AbstractC0510nj.a     // Catch: java.lang.Throwable -> L6c
            java.lang.String r5 = "\uf83d"
            java.lang.String r5 = com.google.android.play.core.common.Application.s(r5)     // Catch: java.lang.Throwable -> L6c
            r4.getClass()     // Catch: java.lang.Throwable -> L6c
            io.appmetrica.analytics.impl.oj r6 = new io.appmetrica.analytics.impl.oj     // Catch: java.lang.Throwable -> L6c
            r6.<init>(r5, r2)     // Catch: java.lang.Throwable -> L6c
            r4.a(r6)     // Catch: java.lang.Throwable -> L6c
            r9.getAbsolutePath()
            a(r3)
            io.appmetrica.analytics.impl.ko.a(r1)
            goto L82
        L6c:
            r0 = move-exception
            r9.getAbsolutePath()
            a(r3)
            io.appmetrica.analytics.impl.ko.a(r1)
            throw r0
        L77:
            r1 = r0
            r3 = r1
        L79:
            r9.getAbsolutePath()
            a(r3)
            io.appmetrica.analytics.impl.ko.a(r1)
        L82:
            r2 = r0
        L83:
            if (r2 == 0) goto Laa
            java.lang.String r0 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L91
            java.lang.String r9 = "\uf83e"
            java.lang.String r9 = com.google.android.play.core.common.Application.s(r9)     // Catch: java.io.UnsupportedEncodingException -> L91
            r0.<init>(r2, r9)     // Catch: java.io.UnsupportedEncodingException -> L91
            goto Laa
        L91:
            r9 = move-exception
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2)
            io.appmetrica.analytics.impl.Pj r1 = io.appmetrica.analytics.impl.AbstractC0510nj.a
            r1.getClass()
            io.appmetrica.analytics.impl.oj r2 = new io.appmetrica.analytics.impl.oj
            java.lang.String r3 = "\uf83f"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
            r2.<init>(r3, r9)
            r1.a(r2)
        Laa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Ka.a(java.io.File):java.lang.String");
    }

    public static void a(String str, FileOutputStream fileOutputStream) {
        FileLock fileLock = null;
        try {
            FileChannel channel = fileOutputStream.getChannel();
            fileLock = channel.lock();
            byte[] bytes = str.getBytes(Application.s("\uf83e"));
            ByteBuffer allocate = ByteBuffer.allocate(bytes.length);
            allocate.put(bytes);
            allocate.flip();
            channel.write(allocate);
            channel.force(true);
        } catch (IOException unused) {
        } finally {
            a(fileLock);
            ko.a((Closeable) fileOutputStream);
        }
    }

    public static void a(FileLock fileLock) {
        if (fileLock == null || !fileLock.isValid()) {
            return;
        }
        try {
            fileLock.release();
        } catch (IOException unused) {
        }
    }
}
