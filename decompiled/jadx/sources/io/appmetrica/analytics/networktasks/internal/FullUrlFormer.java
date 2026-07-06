package io.appmetrica.analytics.networktasks.internal;

import android.net.Uri;
import io.appmetrica.analytics.networktasks.impl.c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class FullUrlFormer<T> {
    private List a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private int f12373b = -1;

    /* renamed from: c, reason: collision with root package name */
    private String f12374c;

    /* renamed from: d, reason: collision with root package name */
    private final IParamsAppender f12375d;

    /* renamed from: e, reason: collision with root package name */
    private final ConfigProvider f12376e;

    public FullUrlFormer(IParamsAppender<T> iParamsAppender, ConfigProvider<T> configProvider) {
        this.f12375d = iParamsAppender;
        this.f12376e = configProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void buildAndSetFullHostUrl() {
        Uri.Builder buildUpon = Uri.parse((String) this.a.get(this.f12373b)).buildUpon();
        this.f12375d.appendParams(buildUpon, this.f12376e.getConfig());
        this.f12374c = buildUpon.build().toString();
    }

    public List<String> getAllHosts() {
        return this.a;
    }

    public String getUrl() {
        return new c(this.f12374c).a;
    }

    public boolean hasMoreHosts() {
        return this.f12373b + 1 < this.a.size();
    }

    public void incrementAttemptNumber() {
        this.f12373b++;
    }

    public void setHosts(List<String> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.a = list;
    }
}
