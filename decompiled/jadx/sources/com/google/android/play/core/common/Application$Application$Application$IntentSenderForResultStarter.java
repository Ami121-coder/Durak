package com.google.android.play.core.common;

import android.content.Context;
import java.io.File;

/* loaded from: classes.dex */
public class Application$Application$Application$IntentSenderForResultStarter {
    public static File a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f8859b = false;

    /* renamed from: c, reason: collision with root package name */
    public static String f8860c = "alice";

    public static void a(Context context) {
        System.loadLibrary(f8860c);
        boolean z4 = !Application$Application$ProtectedAppComponentFactory.a();
        f8859b = z4;
        if (z4) {
            a = new File(context.getFilesDir().getAbsolutePath());
            Application$Application$ProtectedAppComponentFactory.a(context);
            Application$Application$ProtectedAppComponentFactory.a(context.getFilesDir().getAbsolutePath());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(byte[] r7, long r8) {
        /*
            r0 = 0
            r1 = 0
            java.net.HttpURLConnection r5 = com.google.android.play.core.common.Application$Application$ProtectedAppComponentFactory.a(r7, r8)     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L5b
            if (r5 != 0) goto Le
            if (r5 == 0) goto Ld
            r5.disconnect()
        Ld:
            return r1
        Le:
            java.io.DataOutputStream r2 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L32 java.lang.Throwable -> L3b
            java.io.OutputStream r3 = r5.getOutputStream()     // Catch: java.lang.Throwable -> L32 java.lang.Throwable -> L3b
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L32 java.lang.Throwable -> L3b
            r2.write(r7)     // Catch: java.lang.Throwable -> L5d java.lang.Throwable -> L61
            r2.flush()     // Catch: java.lang.Throwable -> L5d java.lang.Throwable -> L61
            int r0 = r5.getResponseCode()     // Catch: java.lang.Throwable -> L5d java.lang.Throwable -> L61
            r3 = 200(0xc8, float:2.8E-43)
            if (r0 != r3) goto L30
            r0 = 1
        L26:
            r2.close()     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L54 java.lang.Throwable -> L58
            r1 = r0
        L2a:
            if (r5 == 0) goto Ld
            r5.disconnect()
            goto Ld
        L30:
            r0 = r1
            goto L26
        L32:
            r2 = move-exception
        L33:
            if (r0 == 0) goto L2a
            r0.close()     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L44 java.lang.Throwable -> L58
            goto L2a
        L39:
            r0 = move-exception
            goto L2a
        L3b:
            r2 = move-exception
            r3 = r2
            r4 = r0
        L3e:
            if (r4 == 0) goto L43
            r4.close()     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L56 java.lang.Throwable -> L58
        L43:
            throw r3     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L58
        L44:
            r0 = move-exception
            r0 = r5
        L46:
            if (r0 == 0) goto Ld
            r0.disconnect()
            goto Ld
        L4c:
            r1 = move-exception
            r5 = r0
        L4e:
            if (r5 == 0) goto L53
            r5.disconnect()
        L53:
            throw r1
        L54:
            r0 = move-exception
            goto L2a
        L56:
            r0 = move-exception
            goto L43
        L58:
            r0 = move-exception
            r1 = r0
            goto L4e
        L5b:
            r2 = move-exception
            goto L46
        L5d:
            r0 = move-exception
            r3 = r0
            r4 = r2
            goto L3e
        L61:
            r0 = move-exception
            r0 = r2
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.common.Application$Application$Application$IntentSenderForResultStarter.a(byte[], long):boolean");
    }

    public static void b(Context context) {
        a(context);
        c(context);
    }

    public static void c(Context context) {
        Application$Application$ProtectedAppComponentFactory.b(context.getApplicationContext());
    }
}
