package io.appmetrica.analytics;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.impl.C0199be;
import io.appmetrica.analytics.impl.Dn;
import java.util.Currency;

/* loaded from: classes4.dex */
public class Revenue {
    public final Currency currency;
    public final String payload;
    public final long priceMicros;
    public final String productID;
    public final Integer quantity;
    public final Receipt receipt;

    /* loaded from: classes4.dex */
    public static class Builder {

        /* renamed from: g, reason: collision with root package name */
        private static final Dn f9547g = new Dn(new C0199be(Application.s("\uf495")));
        final long a;

        /* renamed from: b, reason: collision with root package name */
        final Currency f9548b;

        /* renamed from: c, reason: collision with root package name */
        Integer f9549c;

        /* renamed from: d, reason: collision with root package name */
        String f9550d;

        /* renamed from: e, reason: collision with root package name */
        String f9551e;

        /* renamed from: f, reason: collision with root package name */
        Receipt f9552f;

        private Builder(long j2, Currency currency) {
            f9547g.a(currency);
            this.a = j2;
            this.f9548b = currency;
        }

        /* synthetic */ Builder(long j2, Currency currency, int i4) {
            this(j2, currency);
        }

        public Revenue build() {
            return new Revenue(this, 0);
        }

        public Builder withPayload(String str) {
            this.f9551e = str;
            return this;
        }

        public Builder withProductID(String str) {
            this.f9550d = str;
            return this;
        }

        public Builder withQuantity(Integer num) {
            this.f9549c = num;
            return this;
        }

        public Builder withReceipt(Receipt receipt) {
            this.f9552f = receipt;
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static class Receipt {
        public final String data;
        public final String signature;

        /* loaded from: classes4.dex */
        public static class Builder {
            private String a;

            /* renamed from: b, reason: collision with root package name */
            private String f9553b;

            private Builder() {
            }

            /* synthetic */ Builder(int i4) {
                this();
            }

            public Receipt build() {
                return new Receipt(this, 0);
            }

            public Builder withData(String str) {
                this.a = str;
                return this;
            }

            public Builder withSignature(String str) {
                this.f9553b = str;
                return this;
            }
        }

        private Receipt(Builder builder) {
            this.data = builder.a;
            this.signature = builder.f9553b;
        }

        /* synthetic */ Receipt(Builder builder, int i4) {
            this(builder);
        }

        public static Builder newBuilder() {
            return new Builder(0);
        }
    }

    private Revenue(Builder builder) {
        this.priceMicros = builder.a;
        this.currency = builder.f9548b;
        this.quantity = builder.f9549c;
        this.productID = builder.f9550d;
        this.payload = builder.f9551e;
        this.receipt = builder.f9552f;
    }

    /* synthetic */ Revenue(Builder builder, int i4) {
        this(builder);
    }

    public static Builder newBuilder(long j2, Currency currency) {
        return new Builder(j2, currency, 0);
    }
}
