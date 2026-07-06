package io.appmetrica.analytics.logger.appmetrica.internal;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.common.BaseReleaseLogger;
import kotlin.jvm.internal.i;

/* loaded from: classes4.dex */
public final class PublicLogger extends BaseReleaseLogger {
    public static final Companion Companion = new Companion(null);
    private static final PublicLogger a = new PublicLogger("");

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final PublicLogger getAnonymousInstance() {
            return PublicLogger.a;
        }

        public final void init(Context context) {
            BaseReleaseLogger.init(context);
        }
    }

    public PublicLogger(String str) {
        super(Application.s("ﹹ"), Application.s("ﹸ") + str + ']');
    }

    public static final PublicLogger getAnonymousInstance() {
        return Companion.getAnonymousInstance();
    }
}
