package io.appmetrica.analytics.ndkcrashesapi.internal;

import kotlin.jvm.internal.i;

/* loaded from: classes4.dex */
public final class NativeCrash {
    private final NativeCrashSource a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12324b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12325c;

    /* renamed from: d, reason: collision with root package name */
    private final String f12326d;

    /* renamed from: e, reason: collision with root package name */
    private final long f12327e;

    /* renamed from: f, reason: collision with root package name */
    private final String f12328f;

    /* loaded from: classes4.dex */
    public static final class Builder {
        private final NativeCrashSource a;

        /* renamed from: b, reason: collision with root package name */
        private final String f12329b;

        /* renamed from: c, reason: collision with root package name */
        private final String f12330c;

        /* renamed from: d, reason: collision with root package name */
        private final String f12331d;

        /* renamed from: e, reason: collision with root package name */
        private final long f12332e;

        /* renamed from: f, reason: collision with root package name */
        private final String f12333f;

        public Builder(NativeCrashSource nativeCrashSource, String str, String str2, String str3, long j2, String str4) {
            this.a = nativeCrashSource;
            this.f12329b = str;
            this.f12330c = str2;
            this.f12331d = str3;
            this.f12332e = j2;
            this.f12333f = str4;
        }

        public final NativeCrash build() {
            return new NativeCrash(this.a, this.f12329b, this.f12330c, this.f12331d, this.f12332e, this.f12333f, null);
        }
    }

    private NativeCrash(NativeCrashSource nativeCrashSource, String str, String str2, String str3, long j2, String str4) {
        this.a = nativeCrashSource;
        this.f12324b = str;
        this.f12325c = str2;
        this.f12326d = str3;
        this.f12327e = j2;
        this.f12328f = str4;
    }

    public /* synthetic */ NativeCrash(NativeCrashSource nativeCrashSource, String str, String str2, String str3, long j2, String str4, i iVar) {
        this(nativeCrashSource, str, str2, str3, j2, str4);
    }

    public final long getCreationTime() {
        return this.f12327e;
    }

    public final String getDumpFile() {
        return this.f12326d;
    }

    public final String getHandlerVersion() {
        return this.f12324b;
    }

    public final String getMetadata() {
        return this.f12328f;
    }

    public final NativeCrashSource getSource() {
        return this.a;
    }

    public final String getUuid() {
        return this.f12325c;
    }
}
