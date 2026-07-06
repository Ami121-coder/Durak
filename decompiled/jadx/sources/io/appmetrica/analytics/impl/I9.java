package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class I9 extends Qg {

    /* renamed from: b, reason: collision with root package name */
    public final J9 f10189b;

    public I9(Y4 y4, TimeProvider timeProvider) {
        super(y4);
        this.f10189b = new J9(y4, timeProvider);
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        long optLong;
        J9 j9 = this.f10189b;
        C9 c9 = j9.a.t().B;
        Long valueOf = c9 != null ? Long.valueOf(c9.a) : null;
        if (valueOf != null) {
            wo woVar = j9.a.f10829t;
            synchronized (woVar) {
                optLong = woVar.a.a().optLong(Application.s("\uf7bf"), -1L);
            }
            if (optLong < 0) {
                optLong = j9.f10255b.currentTimeMillis();
                j9.a.f10829t.a(optLong);
            }
            if (j9.f10255b.currentTimeMillis() - optLong <= valueOf.longValue()) {
                B9 b9 = (B9) MessageNano.mergeFrom(new B9(), q5.getValueBytes());
                int i4 = b9.a;
                String str = new String(b9.f9990b, t7.a.b);
                String str2 = this.f10189b.a.f10812c.k().get(Integer.valueOf(i4));
                if (str2 != null) {
                    try {
                        if (JsonUtils.isEqualTo(new JSONObject(str), new JSONObject(str2))) {
                            this.a.f10822m.info(Application.s("\uf7c0") + L9.a(i4) + Application.s("\uf7c1") + str + Application.s("\uf7c2"), new Object[0]);
                            return true;
                        }
                    } catch (Throwable unused) {
                    }
                }
                J9 j92 = this.f10189b;
                Map<Integer, String> k4 = j92.a.f10812c.k();
                k4.put(Integer.valueOf(i4), str);
                j92.a.f10812c.b(k4);
                this.a.f10822m.info(Application.s("\uf7c3") + L9.a(i4) + '`', new Object[0]);
                return false;
            }
        }
        this.a.f10822m.info(Application.s("\uf7c4"), new Object[0]);
        return true;
    }
}
