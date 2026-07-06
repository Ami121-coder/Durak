package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreapi.internal.data.JsonParser;
import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigExtensionConfiguration;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Yc implements JsonParser, Converter {
    public final RemoteConfigExtensionConfiguration a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JsonParser f10852b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Converter f10853c;

    public Yc(RemoteConfigExtensionConfiguration<Object> remoteConfigExtensionConfiguration) {
        this.a = remoteConfigExtensionConfiguration;
        this.f10852b = remoteConfigExtensionConfiguration.getJsonParser();
        this.f10853c = remoteConfigExtensionConfiguration.getProtobufConverter();
    }

    public final RemoteConfigExtensionConfiguration<Object> a() {
        return this.a;
    }

    public final Object a(JSONObject jSONObject) {
        return this.f10852b.parse(jSONObject);
    }

    public final Object a(byte[] bArr) {
        return this.f10853c.toModel(bArr);
    }

    public final byte[] a(Object obj) {
        return (byte[]) this.f10853c.fromModel(obj);
    }

    public final Object b(JSONObject jSONObject) {
        return this.f10852b.parseOrNull(jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        return (byte[]) this.f10853c.fromModel(obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    public final Object parse(JSONObject jSONObject) {
        return this.f10852b.parse(jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    public final Object parseOrNull(JSONObject jSONObject) {
        return this.f10852b.parseOrNull(jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return this.f10853c.toModel((byte[]) obj);
    }
}
