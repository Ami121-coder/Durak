package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.io.GZIPCompressor;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.networktasks.internal.DefaultNetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.RequestBodyEncrypter;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import io.appmetrica.analytics.networktasks.internal.SendingDataTaskHelper;
import io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.th, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0657th implements UnderlyingNetworkTask {
    public final Y4 a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f11989b;

    /* renamed from: c, reason: collision with root package name */
    public C0473m7 f11990c;

    /* renamed from: d, reason: collision with root package name */
    public C0425k9 f11991d;

    /* renamed from: e, reason: collision with root package name */
    public final M6 f11992e;

    /* renamed from: f, reason: collision with root package name */
    public List f11993f;

    /* renamed from: g, reason: collision with root package name */
    public int f11994g;

    /* renamed from: h, reason: collision with root package name */
    public int f11995h;

    /* renamed from: i, reason: collision with root package name */
    public int f11996i;

    /* renamed from: j, reason: collision with root package name */
    public C0632sh f11997j;

    /* renamed from: k, reason: collision with root package name */
    public final C0162a3 f11998k;

    /* renamed from: l, reason: collision with root package name */
    public final PublicLogger f11999l;

    /* renamed from: m, reason: collision with root package name */
    public final wo f12000m;

    /* renamed from: n, reason: collision with root package name */
    public final Sa f12001n;

    /* renamed from: o, reason: collision with root package name */
    public final Yg f12002o;

    /* renamed from: p, reason: collision with root package name */
    public final FullUrlFormer f12003p;

    /* renamed from: q, reason: collision with root package name */
    public final C0801zb f12004q;

    /* renamed from: r, reason: collision with root package name */
    public final RequestDataHolder f12005r;

    /* renamed from: s, reason: collision with root package name */
    public final ResponseDataHolder f12006s;

    /* renamed from: t, reason: collision with root package name */
    public final SendingDataTaskHelper f12007t;

    /* renamed from: u, reason: collision with root package name */
    public int f12008u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f12009v;

    public C0657th(Y4 y4, Yg yg, C0801zb c0801zb, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, M6 m6, PublicLogger publicLogger, wo woVar, RequestBodyEncrypter requestBodyEncrypter) {
        this(y4, publicLogger, m6, yg, woVar, c0801zb, new C0162a3(1024000, Application.s("ﴭ"), publicLogger), AbstractC0766y1.a(), fullUrlFormer, requestDataHolder, responseDataHolder, requestBodyEncrypter);
    }

    public C0657th(Y4 y4, Yg yg, C0801zb c0801zb, FullUrlFormer<C0408jh> fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, RequestBodyEncrypter requestBodyEncrypter) {
        this(y4, yg, c0801zb, fullUrlFormer, requestDataHolder, responseDataHolder, y4.i(), y4.p(), y4.u(), requestBodyEncrypter);
    }

    public C0657th(Y4 y4, PublicLogger publicLogger, M6 m6, Yg yg, wo woVar, C0801zb c0801zb, C0162a3 c0162a3, Pj pj, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, RequestBodyEncrypter requestBodyEncrypter) {
        this.f11989b = new LinkedHashMap();
        this.f11994g = 0;
        this.f11995h = 0;
        this.f11996i = -1;
        this.f12009v = false;
        this.f12007t = new SendingDataTaskHelper(requestBodyEncrypter, new GZIPCompressor(), requestDataHolder, responseDataHolder, new DefaultNetworkResponseHandler());
        this.f12002o = yg;
        this.a = y4;
        this.f11992e = m6;
        this.f11999l = publicLogger;
        this.f11998k = c0162a3;
        this.f12000m = woVar;
        this.f12004q = c0801zb;
        this.f12001n = pj;
        this.f12005r = requestDataHolder;
        this.f12006s = responseDataHolder;
        this.f12003p = fullUrlFormer;
    }

    public static C0366i0 a(ContentValues contentValues) {
        C0295f7 model = new C0321g7(null, 1, null).toModel(contentValues);
        return new C0366i0((String) WrapUtils.getOrDefault(model.f11258g.f11172g, ""), ((Long) WrapUtils.getOrDefault(model.f11258g.f11173h, 0L)).longValue());
    }

    public static Z8[] a(JSONObject jSONObject) {
        int length = jSONObject.length();
        if (length <= 0) {
            return null;
        }
        Z8[] z8Arr = new Z8[length];
        Iterator<String> keys = jSONObject.keys();
        int i4 = 0;
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                Z8 z8 = new Z8();
                z8.a = next;
                z8.f10890b = jSONObject.getString(next);
                z8Arr[i4] = z8;
            } catch (Throwable unused) {
            }
            i4++;
        }
        return z8Arr;
    }

    public final Cursor a() {
        Cursor cursor;
        SQLiteDatabase readableDatabase;
        M6 m6 = this.f11992e;
        LinkedHashMap linkedHashMap = this.f11989b;
        m6.a.lock();
        try {
            readableDatabase = m6.f10345c.getReadableDatabase();
        } catch (Throwable unused) {
        }
        if (readableDatabase != null) {
            cursor = readableDatabase.query(Application.s("ﴮ"), null, M6.a(linkedHashMap), M6.a(new String[]{Long.toString(0L)}, linkedHashMap), null, null, Application.s("ﴯ"), null);
            m6.a.unlock();
            return cursor;
        }
        cursor = null;
        m6.a.unlock();
        return cursor;
    }

    public final Cursor a(long j2, Uk uk) {
        Cursor cursor;
        SQLiteDatabase readableDatabase;
        M6 m6 = this.f11992e;
        m6.a.lock();
        try {
            readableDatabase = m6.f10345c.getReadableDatabase();
        } catch (Throwable unused) {
        }
        if (readableDatabase != null) {
            cursor = readableDatabase.query(Application.s("ﴰ"), null, Application.s("ﴱ"), new String[]{Long.toString(j2), Integer.toString(uk.a)}, null, null, Application.s("ﴲ"), null);
            m6.a.unlock();
            return cursor;
        }
        cursor = null;
        m6.a.unlock();
        return cursor;
    }

    public final C0425k9 a(C0632sh c0632sh, List list, C0408jh c0408jh) {
        C0425k9 c0425k9 = new C0425k9();
        C0220c9 c0220c9 = new C0220c9();
        c0220c9.a = WrapUtils.getOrDefaultIfEmpty(this.f11990c.f11648b, c0408jh.getUuid());
        c0220c9.f11031b = WrapUtils.getOrDefaultIfEmpty(this.f11990c.a, c0408jh.getDeviceId());
        this.f11994g = CodedOutputByteBufferNano.computeMessageSize(4, c0220c9) + this.f11994g;
        c0425k9.f11552b = c0220c9;
        C0514nn C = C0526oa.I.C();
        C0583qh c0583qh = new C0583qh(this, c0425k9);
        synchronized (C) {
            C.a.a(c0583qh);
        }
        c0425k9.a = (C0349h9[]) c0632sh.a.toArray(new C0349h9[0]);
        c0425k9.f11553c = a(c0632sh.f11950c);
        c0425k9.f11555e = (String[]) list.toArray(new String[0]);
        Set set = c0408jh.f11522x;
        String[] strArr = (String[]) set.toArray(new String[0]);
        c0425k9.f11556f = new byte[strArr.length];
        for (int i4 = 0; i4 < set.size(); i4++) {
            c0425k9.f11556f[i4] = StringUtils.getUTF8Bytes(strArr[i4]);
        }
        return c0425k9;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006c A[Catch: all -> 0x009b, TryCatch #4 {all -> 0x009b, blocks: (B:12:0x0026, B:13:0x002c, B:15:0x0033, B:17:0x0039, B:28:0x006c, B:30:0x0072, B:70:0x0093, B:33:0x00a7, B:35:0x00b6, B:40:0x00c2, B:41:0x00c1, B:42:0x00bc, B:43:0x00c8, B:46:0x00da, B:58:0x00e1, B:74:0x00a0, B:51:0x00f4, B:53:0x00fa, B:57:0x00ea, B:81:0x0066), top: B:11:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ea A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0607rh a(long r17, io.appmetrica.analytics.impl.C0323g9 r19, io.appmetrica.analytics.impl.C0408jh r20, java.util.ArrayList r21, int r22) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0657th.a(long, io.appmetrica.analytics.impl.g9, io.appmetrica.analytics.impl.jh, java.util.ArrayList, int):io.appmetrica.analytics.impl.rh");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea A[LOOP:1: B:60:0x00e4->B:62:0x00ea, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0632sh a(io.appmetrica.analytics.impl.C0408jh r17) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0657th.a(io.appmetrica.analytics.impl.jh):io.appmetrica.analytics.impl.sh");
    }

    public final void a(boolean z4) {
        wo woVar = this.f12000m;
        int i4 = this.f12008u;
        synchronized (woVar) {
            xo xoVar = woVar.a;
            xoVar.a(xoVar.a().put(Application.s("ﴴ"), i4));
        }
        C0349h9[] c0349h9Arr = this.f11991d.a;
        for (int i5 = 0; i5 < c0349h9Arr.length; i5++) {
            try {
                C0349h9 c0349h9 = c0349h9Arr[i5];
                long longValue = ((Long) this.f11993f.get(i5)).longValue();
                Uk uk = (Uk) Of.f10452b.get(c0349h9.f11365b.f11333c);
                if (uk == null) {
                    uk = Uk.f10675b;
                }
                this.f11992e.a(longValue, uk.a, c0349h9.f11366c.length, z4);
                Of.a(c0349h9);
            } catch (Throwable unused) {
            }
        }
        M6 m6 = this.f11992e;
        long a = this.a.f10819j.a();
        m6.f10344b.lock();
        try {
            if (AbstractC0745x5.a.booleanValue()) {
                m6.c();
            }
            SQLiteDatabase writableDatabase = m6.f10345c.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.delete(Application.s("ﴮ"), AbstractC0695v5.f12053c, new String[]{String.valueOf(a)});
            }
        } catch (Throwable unused2) {
        }
        m6.f10344b.unlock();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final String description() {
        return Application.s("ﴵ") + ApiKeyUtils.createPartialApiKey(this.a.f10811b.f10529b);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final FullUrlFormer<?> getFullUrlFormer() {
        return this.f12003p;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final RequestDataHolder getRequestDataHolder() {
        return this.f12005r;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final ResponseDataHolder getResponseDataHolder() {
        return this.f12006s;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final RetryPolicyConfig getRetryPolicyConfig() {
        return ((C0408jh) this.a.f10820k.a()).getRetryPolicyConfig();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final SSLSocketFactory getSslSocketFactory() {
        ((C0811zl) C0526oa.I.z()).getClass();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onCreateTask() {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0657th.onCreateTask():boolean");
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPerformRequest() {
        this.f12007t.onPerformRequest();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPostRequestComplete(boolean z4) {
        String a;
        if (z4) {
            a(false);
        } else if (this.f12006s.getResponseCode() == 400) {
            a(true);
        }
        if (z4) {
            for (int i4 = 0; i4 < this.f11997j.a.size(); i4++) {
                for (C0297f9 c0297f9 : ((C0349h9) this.f11997j.a.get(i4)).f11366c) {
                    if (c0297f9 != null && (a = Pf.a(c0297f9)) != null) {
                        this.f11999l.info(a, new Object[0]);
                    }
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onRequestComplete() {
        return this.f12007t.isResponseValid();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onRequestError(Throwable th) {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onShouldNotExecute() {
        this.f12009v = true;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onSuccessfulTaskFinished() {
        this.f12009v = true;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskAdded() {
        ((C0446l5) this.a.f10825p).f11600d.set(false);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskFinished() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskRemoved() {
        ((C0446l5) this.a.f10825p).f11600d.set(true);
        if (this.f12009v) {
            ((C0446l5) this.a.f10825p).f();
        }
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onUnsuccessfulTaskFinished() {
    }
}
