package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public final class Si implements Ti {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10565b = Application.s("殺") + a() + Application.s("辰");

    /* renamed from: c, reason: collision with root package name */
    public final String f10566c = Application.s("沈");

    /* renamed from: d, reason: collision with root package name */
    public final String f10567d = Application.s("拾");

    public Si(Context context) {
        this.a = context;
    }

    public final String a() {
        return Application.s("若");
    }

    @Override // io.appmetrica.analytics.impl.Ti
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0618s3 invoke() {
        Cursor cursor;
        if (!PackageManagerUtils.hasContentProvider(this.a, Application.s("若"))) {
            AbstractC0281ej.a(Application.s("掠"), new Object[0]);
            return null;
        }
        try {
            cursor = this.a.getContentResolver().query(Uri.parse(this.f10565b), null, null, null, null);
            try {
            } catch (Throwable th) {
                th = th;
                try {
                    ImportantLogger.INSTANCE.info(Application.s("梁"), String.format(Application.s("凉"), new Object[0]) + Application.s("糧") + StringUtils.throwableToString(th), new Object[0]);
                    return null;
                } finally {
                    ko.a(cursor);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
        if (cursor == null) {
            AbstractC0281ej.a(Application.s("兩"), new Object[0]);
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (cursor.moveToNext()) {
            try {
                String string = cursor.getString(cursor.getColumnIndexOrThrow(this.f10566c));
                String string2 = cursor.getString(cursor.getColumnIndexOrThrow(this.f10567d));
                if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                    AbstractC0281ej.a(Application.s("略"), string, string2);
                } else {
                    linkedHashMap.put(string, string2);
                }
            } catch (Throwable unused) {
            }
        }
        AbstractC0281ej.a(Application.s("亮"), linkedHashMap);
        return new C0618s3(linkedHashMap, T7.f10594d);
    }
}
