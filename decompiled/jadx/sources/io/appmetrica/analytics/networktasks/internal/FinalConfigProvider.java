package io.appmetrica.analytics.networktasks.internal;

/* loaded from: classes4.dex */
public final class FinalConfigProvider<T> implements ConfigProvider<T> {
    private final Object a;

    public FinalConfigProvider(T t4) {
        this.a = t4;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ConfigProvider
    public T getConfig() {
        return (T) this.a;
    }
}
