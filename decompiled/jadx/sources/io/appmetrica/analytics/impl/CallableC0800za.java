package io.appmetrica.analytics.impl;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import java.util.concurrent.Callable;

/* renamed from: io.appmetrica.analytics.impl.za, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class CallableC0800za implements Callable {
    public final /* synthetic */ Aa a;

    public CallableC0800za(Aa aa) {
        this.a = aa;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Uri parse = Uri.parse(Application.s("﷼"));
        ContentResolver contentResolver = this.a.a.getContentResolver();
        Aa aa = this.a;
        aa.f9927b = contentResolver.query(parse, null, null, new String[]{aa.a.getPackageName()}, null);
        Cursor cursor = this.a.f9927b;
        if (cursor != null && cursor.moveToFirst()) {
            String string = this.a.f9927b.getString(0);
            if (!TextUtils.isEmpty(string)) {
                return new C0482mg(string, this.a.f9927b.getLong(1), this.a.f9927b.getLong(2), EnumC0457lg.f11625d);
            }
        }
        return null;
    }
}
