package io.appmetrica.analytics.billing.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.billing.internal.config.BillingConfig;
import io.appmetrica.analytics.billing.internal.config.RemoteBillingConfig;
import io.appmetrica.analytics.coreapi.internal.data.JsonParser;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class q implements JsonParser {
    public final g a;

    /* renamed from: b, reason: collision with root package name */
    public final f f9584b;

    /* JADX WARN: Multi-variable type inference failed */
    public q() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public q(g gVar, f fVar) {
        this.a = gVar;
        this.f9584b = fVar;
    }

    public /* synthetic */ q(g gVar, f fVar, int i4, kotlin.jvm.internal.i iVar) {
        this((i4 & 1) != 0 ? new g() : gVar, (i4 & 2) != 0 ? new f() : fVar);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final RemoteBillingConfig parse(JSONObject jSONObject) {
        s sVar;
        g gVar = this.a;
        this.f9584b.getClass();
        JSONObject optJSONObject = jSONObject.optJSONObject(Application.s("\uf513"));
        if (optJSONObject == null) {
            sVar = new s();
        } else {
            s sVar2 = new s();
            Integer optIntOrNull = JsonUtils.optIntOrNull(optJSONObject, Application.s("\uf514"));
            if (optIntOrNull != null) {
                sVar2.a = optIntOrNull.intValue();
            }
            Integer optIntOrNull2 = JsonUtils.optIntOrNull(optJSONObject, Application.s("\uf515"));
            if (optIntOrNull2 != null) {
                sVar2.f9586b = optIntOrNull2.intValue();
            }
            sVar = sVar2;
        }
        gVar.getClass();
        return new RemoteBillingConfig(true, new BillingConfig(sVar.a, sVar.f9586b));
    }

    public final RemoteBillingConfig b(JSONObject jSONObject) {
        return (RemoteBillingConfig) JsonParser.DefaultImpls.parseOrNull(this, jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    public final Object parseOrNull(JSONObject jSONObject) {
        return (RemoteBillingConfig) JsonParser.DefaultImpls.parseOrNull(this, jSONObject);
    }
}
