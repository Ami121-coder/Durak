package io.appmetrica.analytics.logger.appmetrica.internal;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.common.BaseImportantLogger;

/* loaded from: classes4.dex */
public final class ImportantLogger extends BaseImportantLogger {
    public static final ImportantLogger INSTANCE = new ImportantLogger();

    private ImportantLogger() {
        super(Application.s("ﹴ"));
    }
}
