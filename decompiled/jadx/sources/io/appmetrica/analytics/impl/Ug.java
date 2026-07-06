package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import com.badlogic.gdx.graphics.GL20;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class Ug extends Qg {

    /* renamed from: b, reason: collision with root package name */
    public final SafePackageManager f10673b;

    public Ug(Y4 y4) {
        this(y4, new SafePackageManager());
    }

    public Ug(Y4 y4, SafePackageManager safePackageManager) {
        super(y4);
        this.f10673b = safePackageManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:14:0x0043, B:16:0x004d, B:17:0x005e, B:18:0x0067, B:20:0x006d, B:22:0x0098, B:24:0x00a1, B:27:0x00a5), top: B:13:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:14:0x0043, B:16:0x004d, B:17:0x005e, B:18:0x0067, B:20:0x006d, B:22:0x0098, B:24:0x00a1, B:27:0x00a5), top: B:13:0x0043 }] */
    @Override // io.appmetrica.analytics.impl.Qg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(io.appmetrica.analytics.impl.Q5 r10) {
        /*
            r9 = this;
            io.appmetrica.analytics.impl.Y4 r0 = r9.a
            io.appmetrica.analytics.impl.wo r1 = r0.f10829t
            boolean r1 = r1.c()
            r2 = 0
            if (r1 == 0) goto Le1
            boolean r1 = r0.y()
            if (r1 == 0) goto Le1
            io.appmetrica.analytics.impl.Ve r1 = r0.f10812c
            io.appmetrica.analytics.impl.Y4 r3 = r9.a
            io.appmetrica.analytics.impl.Ve r3 = r3.f10812c
            java.lang.String r3 = r3.e()
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 == 0) goto L22
            goto L42
        L22:
            java.util.HashSet r4 = new java.util.HashSet     // Catch: java.lang.Throwable -> L42
            r4.<init>()     // Catch: java.lang.Throwable -> L42
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L42
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L42
            r3 = r2
        L2d:
            int r6 = r5.length()     // Catch: java.lang.Throwable -> L42
            if (r3 >= r6) goto L43
            io.appmetrica.analytics.impl.S9 r6 = new io.appmetrica.analytics.impl.S9     // Catch: java.lang.Throwable -> L42
            org.json.JSONObject r7 = r5.getJSONObject(r3)     // Catch: java.lang.Throwable -> L42
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L42
            r4.add(r6)     // Catch: java.lang.Throwable -> L42
            int r3 = r3 + 1
            goto L2d
        L42:
            r4 = 0
        L43:
            java.util.ArrayList r3 = r9.b()     // Catch: java.lang.Throwable -> Le1
            boolean r4 = io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils.areCollectionsEqual(r4, r3)     // Catch: java.lang.Throwable -> Le1
            if (r4 == 0) goto L5e
            io.appmetrica.analytics.impl.l9 r10 = r0.f10823n     // Catch: java.lang.Throwable -> Le1
            int r0 = r10.f11611j     // Catch: java.lang.Throwable -> Le1
            r10.f11613l = r0     // Catch: java.lang.Throwable -> Le1
            io.appmetrica.analytics.impl.Ve r10 = r10.a     // Catch: java.lang.Throwable -> Le1
            io.appmetrica.analytics.impl.Ve r10 = r10.a(r0)     // Catch: java.lang.Throwable -> Le1
            r10.b()     // Catch: java.lang.Throwable -> Le1
            goto Le1
        L5e:
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Le1
            r4.<init>()     // Catch: java.lang.Throwable -> Le1
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> Le1
        L67:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> Le1
            if (r5 == 0) goto La5
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> Le1
            io.appmetrica.analytics.impl.S9 r5 = (io.appmetrica.analytics.impl.S9) r5     // Catch: java.lang.Throwable -> Le1
            r5.getClass()     // Catch: java.lang.Throwable -> Le1
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Le1
            r6.<init>()     // Catch: java.lang.Throwable -> Le1
            java.lang.String r7 = "履"
            java.lang.String r7 = com.google.android.play.core.common.Application.s(r7)     // Catch: java.lang.Throwable -> Le1
            java.lang.String r8 = r5.a     // Catch: java.lang.Throwable -> Le1
            org.json.JSONObject r6 = r6.put(r7, r8)     // Catch: java.lang.Throwable -> Le1
            java.lang.String r7 = "易"
            java.lang.String r7 = com.google.android.play.core.common.Application.s(r7)     // Catch: java.lang.Throwable -> Le1
            boolean r8 = r5.f10555c     // Catch: java.lang.Throwable -> Le1
            org.json.JSONObject r6 = r6.put(r7, r8)     // Catch: java.lang.Throwable -> Le1
            int r5 = r5.f10554b     // Catch: java.lang.Throwable -> Le1
            r7 = -1
            if (r5 == r7) goto La1
            java.lang.String r7 = "李"
            java.lang.String r7 = com.google.android.play.core.common.Application.s(r7)     // Catch: java.lang.Throwable -> Le1
            r6.put(r7, r5)     // Catch: java.lang.Throwable -> Le1
        La1:
            r4.put(r6)     // Catch: java.lang.Throwable -> Le1
            goto L67
        La5:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Le1
            r3.<init>()     // Catch: java.lang.Throwable -> Le1
            java.lang.String r5 = "梨"
            java.lang.String r5 = com.google.android.play.core.common.Application.s(r5)     // Catch: java.lang.Throwable -> Le1
            org.json.JSONObject r3 = r3.put(r5, r4)     // Catch: java.lang.Throwable -> Le1
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Le1
            io.appmetrica.analytics.impl.Q5 r10 = io.appmetrica.analytics.impl.Q5.a(r10, r3)     // Catch: java.lang.Throwable -> Le1
            io.appmetrica.analytics.impl.l9 r0 = r0.f10823n     // Catch: java.lang.Throwable -> Le1
            io.appmetrica.analytics.impl.Qk r3 = r0.f11604c     // Catch: java.lang.Throwable -> Le1
            io.appmetrica.analytics.impl.Ck r3 = r3.b(r10)     // Catch: java.lang.Throwable -> Le1
            long r5 = r10.f10496i     // Catch: java.lang.Throwable -> Le1
            io.appmetrica.analytics.impl.Sk r3 = io.appmetrica.analytics.impl.Qk.a(r3, r5)     // Catch: java.lang.Throwable -> Le1
            r0.a(r10, r3)     // Catch: java.lang.Throwable -> Le1
            int r10 = r0.f11611j     // Catch: java.lang.Throwable -> Le1
            r0.f11613l = r10     // Catch: java.lang.Throwable -> Le1
            io.appmetrica.analytics.impl.Ve r0 = r0.a     // Catch: java.lang.Throwable -> Le1
            io.appmetrica.analytics.impl.Ve r10 = r0.a(r10)     // Catch: java.lang.Throwable -> Le1
            r10.b()     // Catch: java.lang.Throwable -> Le1
            java.lang.String r10 = r4.toString()     // Catch: java.lang.Throwable -> Le1
            r1.i(r10)     // Catch: java.lang.Throwable -> Le1
        Le1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Ug.a(io.appmetrica.analytics.impl.Q5):boolean");
    }

    public final ArrayList b() {
        FeatureInfo[] featureInfoArr;
        try {
            Y4 y4 = this.a;
            SafePackageManager safePackageManager = this.f10673b;
            Context context = y4.a;
            PackageInfo packageInfo = safePackageManager.getPackageInfo(context, context.getPackageName(), GL20.GL_COLOR_BUFFER_BIT);
            ArrayList arrayList = new ArrayList();
            R9 p9 = AndroidUtils.isApiAchieved(24) ? new P9() : new Q9();
            if (packageInfo != null && (featureInfoArr = packageInfo.reqFeatures) != null) {
                for (FeatureInfo featureInfo : featureInfoArr) {
                    arrayList.add(p9.a(featureInfo));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }
}
