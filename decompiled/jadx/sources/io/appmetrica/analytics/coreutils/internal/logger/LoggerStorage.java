package io.appmetrica.analytics.coreutils.internal.logger;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;

/* loaded from: classes4.dex */
public abstract class LoggerStorage {
    private static HashMap a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f9771b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static volatile PublicLogger f9772c = PublicLogger.getAnonymousInstance();

    public static PublicLogger getMainPublicOrAnonymousLogger() {
        return f9772c;
    }

    public static PublicLogger getOrCreateMainPublicLogger(String str) {
        f9772c = getOrCreatePublicLogger(str);
        return f9772c;
    }

    public static PublicLogger getOrCreatePublicLogger(String str) {
        if (TextUtils.isEmpty(str)) {
            return PublicLogger.getAnonymousInstance();
        }
        PublicLogger publicLogger = (PublicLogger) a.get(str);
        if (publicLogger == null) {
            synchronized (f9771b) {
                try {
                    publicLogger = (PublicLogger) a.get(str);
                    if (publicLogger == null) {
                        publicLogger = new PublicLogger(ApiKeyUtils.createPartialApiKey(str));
                        a.put(str, publicLogger);
                    }
                } finally {
                }
            }
        }
        return publicLogger;
    }

    public static void unsetPublicLoggers() {
        a = new HashMap();
        f9772c = PublicLogger.getAnonymousInstance();
    }
}
