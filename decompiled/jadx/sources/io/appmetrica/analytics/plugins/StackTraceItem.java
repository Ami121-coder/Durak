package io.appmetrica.analytics.plugins;

/* loaded from: classes4.dex */
public class StackTraceItem {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12411b;

    /* renamed from: c, reason: collision with root package name */
    private final Integer f12412c;

    /* renamed from: d, reason: collision with root package name */
    private final Integer f12413d;

    /* renamed from: e, reason: collision with root package name */
    private final String f12414e;

    /* loaded from: classes4.dex */
    public static class Builder {
        private String a;

        /* renamed from: b, reason: collision with root package name */
        private String f12415b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f12416c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f12417d;

        /* renamed from: e, reason: collision with root package name */
        private String f12418e;

        public StackTraceItem build() {
            return new StackTraceItem(this.a, this.f12415b, this.f12416c, this.f12417d, this.f12418e, 0);
        }

        public Builder withClassName(String str) {
            this.a = str;
            return this;
        }

        public Builder withColumn(Integer num) {
            this.f12417d = num;
            return this;
        }

        public Builder withFileName(String str) {
            this.f12415b = str;
            return this;
        }

        public Builder withLine(Integer num) {
            this.f12416c = num;
            return this;
        }

        public Builder withMethodName(String str) {
            this.f12418e = str;
            return this;
        }
    }

    private StackTraceItem(String str, String str2, Integer num, Integer num2, String str3) {
        this.a = str;
        this.f12411b = str2;
        this.f12412c = num;
        this.f12413d = num2;
        this.f12414e = str3;
    }

    /* synthetic */ StackTraceItem(String str, String str2, Integer num, Integer num2, String str3, int i4) {
        this(str, str2, num, num2, str3);
    }

    public String getClassName() {
        return this.a;
    }

    public Integer getColumn() {
        return this.f12413d;
    }

    public String getFileName() {
        return this.f12411b;
    }

    public Integer getLine() {
        return this.f12412c;
    }

    public String getMethodName() {
        return this.f12414e;
    }
}
