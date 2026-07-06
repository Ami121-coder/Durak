package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.n3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0494n3 {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final Ve f11688b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11689c;

    /* renamed from: d, reason: collision with root package name */
    public final SafePackageManager f11690d;

    public C0494n3(Context context, Ve ve, String str, SafePackageManager safePackageManager) {
        this.a = context;
        this.f11688b = ve;
        this.f11689c = str;
        this.f11690d = safePackageManager;
    }

    public final List a() {
        Signature[] signatureArr;
        String str;
        List<String> g4 = this.f11688b.g();
        boolean isEmpty = g4.isEmpty();
        List<String> list = g4;
        if (isEmpty) {
            ArrayList arrayList = new ArrayList();
            try {
                if (AndroidUtils.isApiAchieved(28)) {
                    SigningInfo a = com.google.android.gms.common.c.a(this.f11690d.getPackageInfo(this.a, this.f11689c, 134217728));
                    signatureArr = com.google.android.gms.common.d.a(a) ? a.getApkContentsSigners() : com.google.android.gms.common.e.a(a);
                } else {
                    signatureArr = this.f11690d.getPackageInfo(this.a, this.f11689c, 64).signatures;
                }
                if (signatureArr != null) {
                    for (Signature signature : signatureArr) {
                        try {
                            str = StringUtils.formatSha1(MessageDigest.getInstance(Application.s("ﲑ")).digest(signature.toByteArray()));
                        } catch (Throwable unused) {
                            str = null;
                        }
                        if (str != null) {
                            arrayList.add(str);
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
            Collections.sort(arrayList);
            boolean isEmpty2 = arrayList.isEmpty();
            list = arrayList;
            if (!isEmpty2) {
                this.f11688b.a(arrayList).b();
                list = arrayList;
            }
        }
        return list;
    }
}
