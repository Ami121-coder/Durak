package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* renamed from: io.appmetrica.analytics.impl.g7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0321g7 implements Converter {
    public final C0244d7 a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0321g7() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0321g7.<init>():void");
    }

    public C0321g7(C0244d7 c0244d7) {
        this.a = c0244d7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C0321g7(io.appmetrica.analytics.impl.C0244d7 r1, int r2, kotlin.jvm.internal.i r3) {
        /*
            r0 = this;
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto La
            io.appmetrica.analytics.impl.d7 r1 = new io.appmetrica.analytics.impl.d7
            r2 = 0
            r1.<init>(r2, r3, r2)
        La:
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0321g7.<init>(io.appmetrica.analytics.impl.d7, int, kotlin.jvm.internal.i):void");
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ContentValues fromModel(C0295f7 c0295f7) {
        ContentValues contentValues = new ContentValues();
        Long l4 = c0295f7.a;
        if (l4 != null) {
            contentValues.put(Application.s("ﮓ"), Long.valueOf(l4.longValue()));
        }
        Uk uk = c0295f7.f11253b;
        if (uk != null) {
            contentValues.put(Application.s("ﮔ"), Integer.valueOf(uk.a));
        }
        Long l5 = c0295f7.f11254c;
        if (l5 != null) {
            contentValues.put(Application.s("ﮕ"), Long.valueOf(l5.longValue()));
        }
        EnumC0222cb enumC0222cb = c0295f7.f11255d;
        if (enumC0222cb != null) {
            contentValues.put(Application.s("ﮖ"), Integer.valueOf(enumC0222cb.a));
        }
        Long l6 = c0295f7.f11256e;
        if (l6 != null) {
            contentValues.put(Application.s("ﮗ"), Long.valueOf(l6.longValue()));
        }
        Long l7 = c0295f7.f11257f;
        if (l7 != null) {
            contentValues.put(Application.s("ﮘ"), Long.valueOf(l7.longValue()));
        }
        C0244d7 c0244d7 = this.a;
        contentValues.put(Application.s("ﮙ"), MessageNano.toByteArray(c0244d7.a.fromModel(c0295f7.f11258g)));
        return contentValues;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0295f7 toModel(ContentValues contentValues) {
        Uk uk;
        Long asLong = contentValues.getAsLong(Application.s("ﮓ"));
        Integer asInteger = contentValues.getAsInteger(Application.s("ﮔ"));
        if (asInteger != null) {
            int intValue = asInteger.intValue();
            uk = Uk.f10675b;
            if (intValue != 0 && intValue == 1) {
                uk = Uk.f10676c;
            }
        } else {
            uk = null;
        }
        Long asLong2 = contentValues.getAsLong(Application.s("ﮕ"));
        Integer asInteger2 = contentValues.getAsInteger(Application.s("ﮖ"));
        return new C0295f7(asLong, uk, asLong2, asInteger2 != null ? EnumC0222cb.a(asInteger2.intValue()) : null, contentValues.getAsLong(Application.s("ﮗ")), contentValues.getAsLong(Application.s("ﮘ")), this.a.toModel(contentValues.getAsByteArray(Application.s("ﮙ"))));
    }
}
