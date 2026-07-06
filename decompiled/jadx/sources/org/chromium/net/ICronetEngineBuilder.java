package org.chromium.net;

import java.util.Date;
import java.util.Set;
import org.chromium.net.CronetEngine;

/* loaded from: classes4.dex */
public abstract class ICronetEngineBuilder {
    public abstract ICronetEngineBuilder addPublicKeyPins(String str, Set<byte[]> set, boolean z4, Date date);

    public abstract ICronetEngineBuilder addQuicHint(String str, int i4, int i5);

    public abstract ExperimentalCronetEngine build();

    public ICronetEngineBuilder enableBrotli(boolean z4) {
        return this;
    }

    public abstract ICronetEngineBuilder enableHttp2(boolean z4);

    public abstract ICronetEngineBuilder enableHttpCache(int i4, long j2);

    public ICronetEngineBuilder enableNetworkQualityEstimator(boolean z4) {
        return this;
    }

    public abstract ICronetEngineBuilder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z4);

    public abstract ICronetEngineBuilder enableQuic(boolean z4);

    public abstract ICronetEngineBuilder enableSdch(boolean z4);

    public abstract String getDefaultUserAgent();

    public abstract ICronetEngineBuilder setExperimentalOptions(String str);

    public abstract ICronetEngineBuilder setLibraryLoader(CronetEngine.Builder.LibraryLoader libraryLoader);

    public abstract ICronetEngineBuilder setStoragePath(String str);

    public ICronetEngineBuilder setThreadPriority(int i4) {
        return this;
    }

    public abstract ICronetEngineBuilder setUserAgent(String str);
}
