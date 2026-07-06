package io.appmetrica.analytics.coreapi.internal.servicecomponents;

import com.google.android.play.core.common.Application;
import java.util.Arrays;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class ServiceModuleCounterReport {
    public static final Companion Companion = new Companion(null);
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9733b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f9734c;

    /* renamed from: d, reason: collision with root package name */
    private final int f9735d;

    /* loaded from: classes4.dex */
    public static final class Builder {
        private String a;

        /* renamed from: b, reason: collision with root package name */
        private String f9736b;

        /* renamed from: c, reason: collision with root package name */
        private byte[] f9737c;

        /* renamed from: d, reason: collision with root package name */
        private int f9738d;

        public final ServiceModuleCounterReport build() {
            return new ServiceModuleCounterReport(this.a, this.f9736b, this.f9737c, this.f9738d);
        }

        public final Builder withName(String str) {
            this.a = str;
            return this;
        }

        public final Builder withType(int i4) {
            this.f9738d = i4;
            return this;
        }

        public final Builder withValue(String str) {
            this.f9736b = str;
            return this;
        }

        public final Builder withValueBytes(byte[] bArr) {
            this.f9737c = bArr;
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final Builder newBuilder() {
            return new Builder();
        }
    }

    public ServiceModuleCounterReport(String str, String str2, byte[] bArr, int i4) {
        this.a = str;
        this.f9733b = str2;
        this.f9734c = bArr;
        this.f9735d = i4;
    }

    public static /* synthetic */ ServiceModuleCounterReport copy$default(ServiceModuleCounterReport serviceModuleCounterReport, String str, String str2, byte[] bArr, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = serviceModuleCounterReport.a;
        }
        if ((i5 & 2) != 0) {
            str2 = serviceModuleCounterReport.f9733b;
        }
        if ((i5 & 4) != 0) {
            bArr = serviceModuleCounterReport.f9734c;
        }
        if ((i5 & 8) != 0) {
            i4 = serviceModuleCounterReport.f9735d;
        }
        return serviceModuleCounterReport.copy(str, str2, bArr, i4);
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.f9733b;
    }

    public final byte[] component3() {
        return this.f9734c;
    }

    public final int component4() {
        return this.f9735d;
    }

    public final ServiceModuleCounterReport copy(String str, String str2, byte[] bArr, int i4) {
        return new ServiceModuleCounterReport(str, str2, bArr, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceModuleCounterReport)) {
            return false;
        }
        ServiceModuleCounterReport serviceModuleCounterReport = (ServiceModuleCounterReport) obj;
        return this.f9735d == serviceModuleCounterReport.f9735d && p.e(this.a, serviceModuleCounterReport.a) && p.e(this.f9733b, serviceModuleCounterReport.f9733b) && Arrays.equals(this.f9734c, serviceModuleCounterReport.f9734c);
    }

    public final String getName() {
        return this.a;
    }

    public final int getType() {
        return this.f9735d;
    }

    public final String getValue() {
        return this.f9733b;
    }

    public final byte[] getValueBytes() {
        return this.f9734c;
    }

    public int hashCode() {
        int i4 = this.f9735d * 31;
        String str = this.a;
        int hashCode = (i4 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9733b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        byte[] bArr = this.f9734c;
        return hashCode2 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        return Application.s("\uf597") + this.a + Application.s("\uf598") + this.f9733b + Application.s("\uf599") + Arrays.toString(this.f9734c) + Application.s("\uf59a") + this.f9735d + ')';
    }
}
