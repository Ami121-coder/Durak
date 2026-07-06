package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.executors.BlockingExecutor;
import io.appmetrica.analytics.coreutils.internal.network.UserAgent;
import io.appmetrica.analytics.networktasks.internal.AESRSARequestBodyEncrypter;
import io.appmetrica.analytics.networktasks.internal.AllHostsExponentialBackoffPolicy;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseValidityChecker;
import io.appmetrica.analytics.networktasks.internal.ExponentialBackoffDataHolder;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public final class Vd {
    public static final Vd a = new Vd();

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f10695b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final String f10696c = UserAgent.getFor(Application.s("林"), Application.s("鱗"), Application.s("麟"));

    public static final NetworkTask a(Y4 y4) {
        AESRSARequestBodyEncrypter aESRSARequestBodyEncrypter = new AESRSARequestBodyEncrypter();
        Yg yg = new Yg(aESRSARequestBodyEncrypter);
        C0801zb c0801zb = new C0801zb(y4);
        return new NetworkTask(new BlockingExecutor(), new C0571q5(y4.a), new AllHostsExponentialBackoffPolicy(a.a(Td.a)), new C0657th(y4, yg, c0801zb, new FullUrlFormer(yg, c0801zb), new RequestDataHolder(), new ResponseDataHolder(new DefaultResponseValidityChecker()), y4.i(), y4.p(), y4.u(), aESRSARequestBodyEncrypter), a7.r.e(new jo()), f10696c);
    }

    public final synchronized ExponentialBackoffDataHolder a(Td td) {
        Object obj;
        try {
            LinkedHashMap linkedHashMap = f10695b;
            obj = linkedHashMap.get(td);
            if (obj == null) {
                obj = new ExponentialBackoffDataHolder(new C0750xa(C0526oa.I.y(), td), td.name());
                linkedHashMap.put(td, obj);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ExponentialBackoffDataHolder) obj;
    }
}
