package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.security.MessageDigest;

/* renamed from: io.appmetrica.analytics.impl.fj, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0307fj {
    public static byte[] a(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(Application.s("ﮌ"));
        messageDigest.reset();
        messageDigest.update(str.getBytes(Application.s("ﮍ")));
        return messageDigest.digest();
    }
}
