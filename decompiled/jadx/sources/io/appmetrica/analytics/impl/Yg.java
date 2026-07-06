package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.networktasks.internal.AdvIdWithLimitedAppender;
import io.appmetrica.analytics.networktasks.internal.IParamsAppender;
import io.appmetrica.analytics.networktasks.internal.NetworkTaskForSendingDataParamsAppender;
import io.appmetrica.analytics.networktasks.internal.RequestBodyEncrypter;

/* loaded from: classes4.dex */
public final class Yg implements IParamsAppender {
    public final AdvIdWithLimitedAppender a;

    /* renamed from: b, reason: collision with root package name */
    public final NetworkTaskForSendingDataParamsAppender f10870b;

    /* renamed from: c, reason: collision with root package name */
    public C0473m7 f10871c;

    /* renamed from: d, reason: collision with root package name */
    public final Ib f10872d;

    /* renamed from: e, reason: collision with root package name */
    public long f10873e;

    public Yg(AdvIdWithLimitedAppender advIdWithLimitedAppender, NetworkTaskForSendingDataParamsAppender networkTaskForSendingDataParamsAppender, Ib ib) {
        this.a = advIdWithLimitedAppender;
        this.f10870b = networkTaskForSendingDataParamsAppender;
        this.f10872d = ib;
    }

    public Yg(RequestBodyEncrypter requestBodyEncrypter) {
        this(new AdvIdWithLimitedAppender(), new NetworkTaskForSendingDataParamsAppender(requestBodyEncrypter), new Ib());
    }

    public static void a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public final void a(long j2) {
        this.f10873e = j2;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.IParamsAppender
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void appendParams(Uri.Builder builder, C0408jh c0408jh) {
        builder.path(Application.s("煮"));
        this.f10870b.appendEncryptedData(builder);
        C0473m7 c0473m7 = this.f10871c;
        if (c0473m7 != null) {
            builder.appendQueryParameter(Application.s("瞧"), StringUtils.ifIsEmptyToDef(c0473m7.a, c0408jh.getDeviceId()));
            builder.appendQueryParameter(Application.s("爵"), StringUtils.ifIsEmptyToDef(this.f10871c.f11648b, c0408jh.getUuid()));
            a(builder, Application.s("犯"), this.f10871c.f11649c);
            builder.appendQueryParameter(Application.s("猪"), StringUtils.ifIsEmptyToDef(this.f10871c.f11652f, c0408jh.getAppVersion()));
            builder.appendQueryParameter(Application.s("瑱"), StringUtils.ifIsEmptyToDef(this.f10871c.f11654h, c0408jh.getAppBuildNumber()));
            builder.appendQueryParameter(Application.s("甆"), StringUtils.ifIsEmptyToDef(this.f10871c.f11655i, c0408jh.getOsVersion()));
            a(builder, Application.s("画"), this.f10871c.f11656j);
            a(builder, Application.s("瘝"), this.f10871c.f11650d);
            a(builder, Application.s("瘟"), this.f10871c.f11651e);
            a(builder, Application.s("益"), this.f10871c.f11653g);
            builder.appendQueryParameter(Application.s("盛"), StringUtils.ifIsEmptyToDef(this.f10871c.f11657k, c0408jh.getLocale()));
            builder.appendQueryParameter(Application.s("直"), StringUtils.ifIsEmptyToDef(this.f10871c.f11658l, c0408jh.getDeviceRootStatus()));
            builder.appendQueryParameter(Application.s("睊"), StringUtils.ifIsEmptyToDef(this.f10871c.f11659m, c0408jh.getAppFramework()));
            a(builder, Application.s("着"), this.f10871c.f11660n);
        }
        builder.appendQueryParameter(Application.s("磌"), c0408jh.f11511m);
        builder.appendQueryParameter(Application.s("窱"), c0408jh.getPackageName());
        builder.appendQueryParameter(Application.s("節"), c0408jh.getAppPlatform());
        builder.appendQueryParameter(Application.s("类"), c0408jh.getModel());
        builder.appendQueryParameter(Application.s("絛"), c0408jh.getManufacturer());
        builder.appendQueryParameter(Application.s("練"), String.valueOf(c0408jh.getScreenWidth()));
        builder.appendQueryParameter(Application.s("缾"), String.valueOf(c0408jh.getScreenHeight()));
        builder.appendQueryParameter(Application.s("者"), String.valueOf(c0408jh.getScreenDpi()));
        builder.appendQueryParameter(Application.s("荒"), String.valueOf(c0408jh.getScaleFactor()));
        builder.appendQueryParameter(Application.s("華"), c0408jh.getDeviceType());
        a(builder, Application.s("蝹"), (String) WrapUtils.getOrDefault(c0408jh.f11514p, ""));
        builder.appendQueryParameter(Application.s("襁"), c0408jh.getAppSetId());
        builder.appendQueryParameter(Application.s("覆"), c0408jh.getAppSetIdScope());
        AdvIdWithLimitedAppender advIdWithLimitedAppender = this.a;
        this.f10872d.getClass();
        advIdWithLimitedAppender.appendParams(builder, C0526oa.I.c().getIdentifiers());
        builder.appendQueryParameter(Application.s("視"), String.valueOf(this.f10873e));
    }

    public final void a(C0473m7 c0473m7) {
        this.f10871c = c0473m7;
    }
}
