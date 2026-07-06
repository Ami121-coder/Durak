package io.appmetrica.analytics.networktasks.internal;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class RequestDataHolder {
    private NetworkTask.Method a = NetworkTask.Method.GET;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f12389b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private byte[] f12390c = null;

    /* renamed from: d, reason: collision with root package name */
    private Long f12391d;

    /* renamed from: e, reason: collision with root package name */
    private Integer f12392e;

    public void applySendTime(long j2) {
        this.f12391d = Long.valueOf(j2);
        this.f12392e = Integer.valueOf(((GregorianCalendar) Calendar.getInstance()).getTimeZone().getOffset(TimeUnit.MILLISECONDS.toSeconds(j2) * 1000) / AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT);
    }

    public Map<String, List<String>> getHeaders() {
        return this.f12389b;
    }

    public NetworkTask.Method getMethod() {
        return this.a;
    }

    public byte[] getPostData() {
        return this.f12390c;
    }

    public Long getSendTimestamp() {
        return this.f12391d;
    }

    public Integer getSendTimezoneSec() {
        return this.f12392e;
    }

    public void setHeader(String str, String... strArr) {
        this.f12389b.put(str, Arrays.asList(strArr));
    }

    public void setPostData(byte[] bArr) {
        this.a = NetworkTask.Method.POST;
        this.f12390c = bArr;
    }
}
