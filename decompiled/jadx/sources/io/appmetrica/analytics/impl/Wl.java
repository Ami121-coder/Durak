package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.IParamsAppender;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Wl implements IParamsAppender {
    public final C0328ge a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0529od f10775b;

    /* renamed from: c, reason: collision with root package name */
    public final Ib f10776c = new Ib();

    public Wl(C0328ge c0328ge, InterfaceC0529od interfaceC0529od) {
        this.a = c0328ge;
        this.f10775b = interfaceC0529od;
    }

    public final void a(Uri.Builder builder, DataSendingRestrictionController dataSendingRestrictionController, Ib ib) {
        ib.getClass();
        AdvertisingIdsHolder identifiers = C0526oa.I.c().getIdentifiers();
        String s4 = Application.s("福");
        String s5 = Application.s("靖");
        String s6 = Application.s("精");
        if (identifiers == null || dataSendingRestrictionController.isRestrictedForSdk()) {
            builder.appendQueryParameter(this.a.a(s6), "");
            builder.appendQueryParameter(this.a.a(s5), "");
            builder.appendQueryParameter(this.a.a(s4), "");
            return;
        }
        AdTrackingInfoResult google = identifiers.getGoogle();
        if (google.isValid()) {
            builder.appendQueryParameter(this.a.a(s6), google.mAdTrackingInfo.advId);
        } else {
            builder.appendQueryParameter(this.a.a(s6), "");
        }
        AdTrackingInfoResult huawei = identifiers.getHuawei();
        if (huawei.isValid()) {
            builder.appendQueryParameter(this.a.a(s5), huawei.mAdTrackingInfo.advId);
        } else {
            builder.appendQueryParameter(this.a.a(s5), "");
        }
        AdTrackingInfoResult yandex = identifiers.getYandex();
        if (yandex.isValid()) {
            builder.appendQueryParameter(this.a.a(s4), yandex.mAdTrackingInfo.advId);
        } else {
            builder.appendQueryParameter(this.a.a(s4), "");
        }
    }

    @Override // io.appmetrica.analytics.networktasks.internal.IParamsAppender
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void appendParams(Uri.Builder builder, C0181am c0181am) {
        C0482mg c0482mg;
        builder.path(Application.s("羽"));
        builder.appendQueryParameter(this.a.a(Application.s("﨟")), c0181am.getDeviceId());
        a(builder, C0526oa.I.h(), this.f10776c);
        builder.appendQueryParameter(this.a.a(Application.s("蘒")), c0181am.getAppSetId());
        builder.appendQueryParameter(this.a.a(Application.s("﨡")), c0181am.getAppSetIdScope());
        builder.appendQueryParameter(this.a.a(Application.s("諸")), c0181am.getAppPlatform());
        builder.appendQueryParameter(this.a.a(Application.s("﨣")), c0181am.getProtocolVersion());
        builder.appendQueryParameter(this.a.a(Application.s("﨤")), c0181am.getAnalyticsSdkVersionName());
        builder.appendQueryParameter(this.a.a(Application.s("逸")), c0181am.getModel());
        builder.appendQueryParameter(this.a.a(Application.s("都")), c0181am.getManufacturer());
        builder.appendQueryParameter(this.a.a(Application.s("﨧")), c0181am.getOsVersion());
        builder.appendQueryParameter(this.a.a(Application.s("﨨")), String.valueOf(c0181am.getScreenWidth()));
        builder.appendQueryParameter(this.a.a(Application.s("﨩")), String.valueOf(c0181am.getScreenHeight()));
        builder.appendQueryParameter(this.a.a(Application.s("飯")), String.valueOf(c0181am.getScreenDpi()));
        builder.appendQueryParameter(this.a.a(Application.s("飼")), String.valueOf(c0181am.getScaleFactor()));
        builder.appendQueryParameter(this.a.a(Application.s("館")), c0181am.getLocale());
        builder.appendQueryParameter(this.a.a(Application.s("鶴")), c0181am.getDeviceType());
        builder.appendQueryParameter(this.a.a(Application.s("郞")), String.valueOf(1));
        builder.appendQueryParameter(this.a.a(Application.s("隷")), String.valueOf(2));
        String a = this.a.a(Application.s("侮"));
        List<String> h4 = ((C0735wk) this.f10775b).h();
        C0328ge c0328ge = this.a;
        String s4 = Application.s("僧");
        String[] strArr = {c0328ge.a(s4), this.a.a(Application.s("免")), this.a.a(Application.s("勉")), this.a.a(Application.s("勤")), this.a.a(Application.s("卑")), this.a.a(Application.s("喝"))};
        ArrayList arrayList = new ArrayList(h4);
        arrayList.addAll(Arrays.asList(strArr));
        builder.appendQueryParameter(a, StringUtils.wrapFeatures((String[]) arrayList.toArray(new String[0])));
        builder.appendQueryParameter(this.a.a(Application.s("嘆")), c0181am.getPackageName());
        builder.appendQueryParameter(this.a.a(Application.s("器")), ((O5) c0181am).a);
        if (c0181am.f10949l) {
            String str = c0181am.f10950m;
            if (!TextUtils.isEmpty(str)) {
                builder.appendQueryParameter(this.a.a(Application.s("塀")), str);
            }
        } else {
            builder.appendQueryParameter(this.a.a(Application.s("墨")), String.valueOf(1));
        }
        C0618s3 c0618s3 = c0181am.f10946i;
        if (!ko.a(c0618s3.a)) {
            builder.appendQueryParameter(this.a.a(Application.s("層")), String.valueOf(1));
            builder.appendQueryParameter(this.a.a(Application.s("屮")), Em.a(c0618s3.a));
            int ordinal = c0618s3.f11943b.ordinal();
            builder.appendQueryParameter(this.a.a(Application.s("懲")), ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? "" : Application.s("悔") : Application.s("慨") : Application.s("憎"));
            String str2 = c0181am.f10943f;
            String str3 = c0181am.f10944g;
            if (TextUtils.isEmpty(str2) && (c0482mg = c0181am.f10952o.f11573b) != null) {
                str2 = c0482mg.a;
                str3 = c0482mg.f11675d.a;
            }
            if (!TextUtils.isEmpty(str2)) {
                builder.appendQueryParameter(this.a.a(Application.s("敏")), str2);
                if (str3 == null) {
                    str3 = Application.s("既");
                }
                builder.appendQueryParameter(this.a.a(Application.s("暑")), str3);
            }
        }
        String uuid = c0181am.getUuid();
        if (!TextUtils.isEmpty(uuid)) {
            builder.appendQueryParameter(this.a.a(Application.s("梅")), uuid);
        }
        builder.appendQueryParameter(this.a.a(Application.s("海")), String.valueOf(1));
        builder.appendQueryParameter(this.a.a(Application.s("渚")), String.valueOf(1));
        builder.appendQueryParameter(this.a.a(Application.s("漢")), String.valueOf(1));
        builder.appendQueryParameter(this.a.a(Application.s("煮")), String.valueOf(1));
        builder.appendQueryParameter(this.a.a(s4), String.valueOf(1));
        builder.appendQueryParameter(this.a.a(Application.s("爫")), ((O5) c0181am).f10427b);
        builder.appendQueryParameter(this.a.a(Application.s("琢")), String.valueOf(1));
        builder.appendQueryParameter(this.a.a(Application.s("碑")), String.valueOf(1));
        builder.appendQueryParameter(this.a.a(Application.s("社")), String.valueOf(1));
        Map<String, Integer> d3 = ((C0735wk) this.f10775b).d();
        for (String str4 : d3.keySet()) {
            builder.appendQueryParameter(str4, String.valueOf(d3.get(str4)));
        }
    }
}
