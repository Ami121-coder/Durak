package io.appmetrica.analytics.idsync.impl;

import com.badlogic.gdx.net.HttpStatus;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.JsonParser;
import io.appmetrica.analytics.coreutils.internal.parsing.RemoteConfigJsonUtils;
import io.appmetrica.analytics.idsync.internal.model.IdSyncConfig;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.idsync.impl.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0153c implements JsonParser {
    public final C0155e a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9848b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9849c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9850d;

    /* renamed from: e, reason: collision with root package name */
    public final String f9851e;

    /* renamed from: f, reason: collision with root package name */
    public final String f9852f;

    /* renamed from: g, reason: collision with root package name */
    public final String f9853g;

    /* renamed from: h, reason: collision with root package name */
    public final String f9854h;

    /* renamed from: i, reason: collision with root package name */
    public final String f9855i;

    /* renamed from: j, reason: collision with root package name */
    public final String f9856j;

    /* renamed from: k, reason: collision with root package name */
    public final String f9857k;

    /* renamed from: l, reason: collision with root package name */
    public final String f9858l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9859m;

    /* renamed from: n, reason: collision with root package name */
    public final String f9860n;

    /* renamed from: o, reason: collision with root package name */
    public final String f9861o;

    /* renamed from: p, reason: collision with root package name */
    public final String f9862p;

    public C0153c(C0155e c0155e) {
        this.a = c0155e;
        String s4 = Application.s("\uf677");
        this.f9848b = s4;
        this.f9849c = s4;
        this.f9850d = Application.s("\uf678");
        this.f9851e = Application.s("\uf679");
        this.f9852f = Application.s("\uf67a");
        this.f9853g = Application.s("\uf67b");
        this.f9854h = Application.s("\uf67c");
        this.f9855i = Application.s("\uf67d");
        this.f9856j = Application.s("\uf67e");
        this.f9857k = Application.s("\uf67f");
        this.f9858l = Application.s("\uf680");
        this.f9859m = Application.s("\uf681");
        this.f9860n = Application.s("\uf682");
        this.f9861o = Application.s("\uf683");
        this.f9862p = Application.s("\uf684");
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final IdSyncConfig parse(JSONObject jSONObject) {
        k[] kVarArr;
        JSONArray jSONArray;
        int i4;
        i[] iVarArr;
        JSONArray jSONArray2;
        int i5;
        JSONObject jSONObject2;
        byte[][] bArr;
        int[] iArr;
        int[] iArr2;
        int i6;
        JSONObject optJSONObject = jSONObject.optJSONObject(this.f9849c);
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        m mVar = new m();
        mVar.a = RemoteConfigJsonUtils.extractFeature(jSONObject, this.f9848b, mVar.a);
        l lVar = new l();
        lVar.a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(optJSONObject, this.f9850d, lVar.a);
        JSONArray optJSONArray = optJSONObject.optJSONArray(this.f9851e);
        int i7 = 0;
        if (optJSONArray == null) {
            kVarArr = new k[0];
        } else {
            int length = optJSONArray.length();
            k[] kVarArr2 = new k[length];
            int i8 = 0;
            while (i8 < length) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i8);
                k kVar = new k();
                if (optJSONObject2 == null) {
                    jSONArray = optJSONArray;
                    i4 = length;
                    i6 = i7;
                } else {
                    String optString = optJSONObject2.optString(this.f9852f);
                    Charset charset = t7.a.b;
                    kVar.a = optString.getBytes(charset);
                    JSONObject optJSONObject3 = optJSONObject2.optJSONObject(this.f9858l);
                    j jVar = new j();
                    if (optJSONObject3 != null && kotlin.jvm.internal.p.e(optJSONObject3.optString(this.f9859m), this.f9860n)) {
                        jVar.a = 1;
                    }
                    kVar.f9873b = jVar;
                    kVar.f9874c = optJSONObject2.optString(this.f9853g).getBytes(charset);
                    JSONObject optJSONObject4 = optJSONObject2.optJSONObject(this.f9854h);
                    if (optJSONObject4 == null) {
                        iVarArr = new i[i7];
                        jSONArray = optJSONArray;
                        i4 = length;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        Iterator<String> keys = optJSONObject4.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            i iVar = new i();
                            iVar.a = next.getBytes(t7.a.b);
                            JSONArray optJSONArray2 = optJSONObject4.optJSONArray(next);
                            if (optJSONArray2 == null) {
                                bArr = new byte[i7];
                                jSONArray2 = optJSONArray;
                                i5 = length;
                                jSONObject2 = optJSONObject4;
                            } else {
                                int length2 = optJSONArray2.length();
                                byte[][] bArr2 = new byte[length2];
                                jSONArray2 = optJSONArray;
                                int i9 = 0;
                                while (i9 < length2) {
                                    bArr2[i9] = optJSONArray2.optString(i9).getBytes(t7.a.b);
                                    i9++;
                                    length = length;
                                    optJSONObject4 = optJSONObject4;
                                }
                                i5 = length;
                                jSONObject2 = optJSONObject4;
                                bArr = bArr2;
                            }
                            iVar.f9870b = bArr;
                            arrayList.add(iVar);
                            optJSONArray = jSONArray2;
                            length = i5;
                            optJSONObject4 = jSONObject2;
                            i7 = 0;
                        }
                        jSONArray = optJSONArray;
                        i4 = length;
                        Object[] array = arrayList.toArray(new i[i7]);
                        if (array == null) {
                            throw new NullPointerException(Application.s("\uf685"));
                        }
                        iVarArr = (i[]) array;
                    }
                    kVar.f9875d = iVarArr;
                    kVar.f9876e = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(optJSONObject2, this.f9855i, kVar.f9876e);
                    kVar.f9877f = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(optJSONObject2, this.f9856j, kVar.f9877f);
                    JSONArray optJSONArray3 = optJSONObject2.optJSONArray(this.f9857k);
                    if (optJSONArray3 == null) {
                        iArr = new int[0];
                    } else {
                        int length3 = optJSONArray3.length();
                        int[] iArr3 = new int[length3];
                        for (int i10 = 0; i10 < length3; i10++) {
                            iArr3[i10] = optJSONArray3.optInt(i10);
                        }
                        iArr = iArr3;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i11 : iArr) {
                        if (i11 != 0) {
                            arrayList2.add(Integer.valueOf(i11));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        arrayList2 = null;
                    }
                    if (arrayList2 == null || (iArr2 = a7.r.D0(arrayList2)) == null) {
                        i6 = 0;
                        iArr2 = new int[]{HttpStatus.SC_OK};
                    } else {
                        i6 = 0;
                    }
                    kVar.f9878g = iArr2;
                    kVar.f9879h = optJSONObject2.optBoolean(this.f9861o, kVar.f9879h);
                    kVar.f9880i = optJSONObject2.optString(this.f9862p);
                }
                kVarArr2[i8] = kVar;
                i8++;
                i7 = i6;
                optJSONArray = jSONArray;
                length = i4;
            }
            kVarArr = kVarArr2;
        }
        lVar.f9882b = kVarArr;
        mVar.f9886b = lVar;
        return this.a.toModel(mVar);
    }

    public final IdSyncConfig b(JSONObject jSONObject) {
        return (IdSyncConfig) JsonParser.DefaultImpls.parseOrNull(this, jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    public final Object parseOrNull(JSONObject jSONObject) {
        return (IdSyncConfig) JsonParser.DefaultImpls.parseOrNull(this, jSONObject);
    }
}
