package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* renamed from: io.appmetrica.analytics.impl.u7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0672u7 implements Converter {
    public final C0597r7 a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0672u7() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0672u7.<init>():void");
    }

    public C0672u7(C0597r7 c0597r7) {
        this.a = c0597r7;
    }

    public /* synthetic */ C0672u7(C0597r7 c0597r7, int i4, kotlin.jvm.internal.i iVar) {
        this((i4 & 1) != 0 ? new C0597r7(null, 1, null) : c0597r7);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ContentValues fromModel(C0647t7 c0647t7) {
        ContentValues contentValues = new ContentValues();
        Long l4 = c0647t7.a;
        if (l4 != null) {
            contentValues.put(Application.s("﵈"), Long.valueOf(l4.longValue()));
        }
        Uk uk = c0647t7.f11964b;
        if (uk != null) {
            contentValues.put(Application.s("﵉"), Integer.valueOf(uk.a));
        }
        String str = c0647t7.f11965c;
        if (str != null) {
            contentValues.put(Application.s("﵊"), str);
        }
        C0597r7 c0597r7 = this.a;
        contentValues.put(Application.s("﵋"), MessageNano.toByteArray(c0597r7.a.fromModel(c0647t7.f11966d)));
        return contentValues;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0647t7 toModel(ContentValues contentValues) {
        Uk uk;
        Long asLong = contentValues.getAsLong(Application.s("﵈"));
        Integer asInteger = contentValues.getAsInteger(Application.s("﵉"));
        if (asInteger != null) {
            int intValue = asInteger.intValue();
            uk = Uk.f10675b;
            if (intValue != 0 && intValue == 1) {
                uk = Uk.f10676c;
            }
        } else {
            uk = null;
        }
        return new C0647t7(asLong, uk, contentValues.getAsString(Application.s("﵊")), this.a.toModel(contentValues.getAsByteArray(Application.s("﵋"))));
    }
}
