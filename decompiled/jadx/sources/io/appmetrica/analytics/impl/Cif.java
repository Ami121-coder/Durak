package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.if, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Cif implements Ti {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11435b = Application.s("ﯣ") + a() + Application.s("ﯤ");

    /* renamed from: c, reason: collision with root package name */
    public final String f11436c = Application.s("ﯥ");

    /* renamed from: d, reason: collision with root package name */
    public final String f11437d = Application.s("ﯦ");

    public Cif(Context context) {
        this.a = context;
    }

    public final String a() {
        return Application.s("ﯧ");
    }

    @Override // io.appmetrica.analytics.impl.Ti
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0556pf invoke() {
        Cursor cursor;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (!PackageManagerUtils.hasContentProvider(this.a, Application.s("ﯧ"))) {
            AbstractC0281ej.a(Application.s("ﯨ"), new Object[0]);
            return null;
        }
        try {
            cursor = this.a.getContentResolver().query(Uri.parse(this.f11435b), null, null, null, null);
            try {
                if (cursor == null) {
                    AbstractC0281ej.a(Application.s("ﯬ"), new Object[0]);
                } else {
                    if (cursor.moveToFirst()) {
                        String string = cursor.getString(cursor.getColumnIndexOrThrow(this.f11436c));
                        String string2 = cursor.getString(cursor.getColumnIndexOrThrow(this.f11437d));
                        if (string2 != null) {
                            try {
                            } catch (Throwable unused) {
                                jSONObject = new JSONObject();
                            }
                            if (string2.length() != 0) {
                                jSONObject2 = new JSONObject(string2);
                                if (!TextUtils.isEmpty(string) && ParseUtils.parseLong(string) == null) {
                                    AbstractC0281ej.a(Application.s("ﯩ"), new Object[0]);
                                }
                                AbstractC0281ej.a(Application.s("ﯪ"), string, jSONObject2);
                                C0556pf c0556pf = new C0556pf(string, jSONObject2, !TextUtils.isEmpty(string), false, T7.f10594d);
                                ko.a(cursor);
                                return c0556pf;
                            }
                        }
                        jSONObject = new JSONObject();
                        jSONObject2 = jSONObject;
                        if (!TextUtils.isEmpty(string)) {
                            AbstractC0281ej.a(Application.s("ﯩ"), new Object[0]);
                        }
                        AbstractC0281ej.a(Application.s("ﯪ"), string, jSONObject2);
                        C0556pf c0556pf2 = new C0556pf(string, jSONObject2, !TextUtils.isEmpty(string), false, T7.f10594d);
                        ko.a(cursor);
                        return c0556pf2;
                    }
                    AbstractC0281ej.a(Application.s("ﯫ"), new Object[0]);
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            cursor = null;
        }
        ko.a(cursor);
        return null;
    }
}
