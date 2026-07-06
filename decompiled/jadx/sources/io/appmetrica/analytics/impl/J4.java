package io.appmetrica.analytics.impl;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;

/* loaded from: classes4.dex */
public final class J4 extends DatabaseScript {
    public final int a = 2000;

    /* renamed from: b, reason: collision with root package name */
    public final String f10225b = Application.s("\uf7fd");

    /* renamed from: c, reason: collision with root package name */
    public final String f10226c = Application.s("\uf7fe");

    /* renamed from: d, reason: collision with root package name */
    public final String f10227d = Application.s("\uf7ff");

    /* renamed from: e, reason: collision with root package name */
    public final String f10228e = Application.s("\uf800");

    /* renamed from: f, reason: collision with root package name */
    public final String f10229f = Application.s("\uf801");

    /* renamed from: g, reason: collision with root package name */
    public final String f10230g = Application.s("\uf802");

    /* renamed from: h, reason: collision with root package name */
    public final String f10231h = Application.s("\uf803");

    /* renamed from: i, reason: collision with root package name */
    public final String f10232i = Application.s("\uf804");

    /* renamed from: j, reason: collision with root package name */
    public final String f10233j = Application.s("\uf805");

    /* renamed from: k, reason: collision with root package name */
    public final String f10234k = Application.s("\uf806");

    /* renamed from: l, reason: collision with root package name */
    public final String f10235l = Application.s("\uf807");

    /* renamed from: m, reason: collision with root package name */
    public final String f10236m = Application.s("\uf808");

    /* renamed from: n, reason: collision with root package name */
    public final String f10237n = Application.s("\uf809");

    /* renamed from: o, reason: collision with root package name */
    public final String f10238o = Application.s("\uf80a");

    /* renamed from: p, reason: collision with root package name */
    public final String f10239p = Application.s("\uf80b");

    /* renamed from: q, reason: collision with root package name */
    public final String f10240q = Application.s("\uf80c");

    /* renamed from: r, reason: collision with root package name */
    public final String f10241r = Application.s("\uf80d");

    /* renamed from: s, reason: collision with root package name */
    public final String f10242s = Application.s("\uf80e");

    /* renamed from: t, reason: collision with root package name */
    public final String f10243t = Application.s("\uf80f");

    /* renamed from: u, reason: collision with root package name */
    public final String f10244u = Application.s("\uf810");

    /* renamed from: v, reason: collision with root package name */
    public final String f10245v = Application.s("\uf811");

    /* renamed from: w, reason: collision with root package name */
    public final String f10246w = Application.s("\uf812");

    /* renamed from: x, reason: collision with root package name */
    public final C0321g7 f10247x;

    public J4() {
        C0244d7 c0244d7 = null;
        this.f10247x = new C0321g7(c0244d7, 1, c0244d7);
    }

    public static boolean a(C0295f7 c0295f7) {
        Long l4;
        EnumC0222cb enumC0222cb;
        Long l5;
        Long l6;
        Long l7;
        Integer num;
        Long l8 = c0295f7.a;
        return (l8 == null || l8.longValue() < 10000000000L || c0295f7.f11253b == null || (l4 = c0295f7.f11254c) == null || l4.longValue() < 0 || (enumC0222cb = c0295f7.f11255d) == null || enumC0222cb == EnumC0222cb.f11044c || (l5 = c0295f7.f11256e) == null || l5.longValue() < 0 || (l6 = c0295f7.f11257f) == null || l6.longValue() < 0 || ((l7 = c0295f7.f11258g.f11169d) != null && l7.longValue() < 0) || ((num = c0295f7.f11258g.f11174i) != null && num.intValue() < 0)) ? false : true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:2|3|(3:(2:58|(1:60)(15:61|6|(2:51|(1:53)(2:54|(1:56)(12:57|9|10|11|(2:44|(1:46)(8:47|48|14|15|(2:38|(3:40|18|19))|17|18|19))|13|14|15|(0)|17|18|19)))|8|9|10|11|(0)|13|14|15|(0)|17|18|19))|18|19)|5|6|(0)|8|9|10|11|(0)|13|14|15|(0)|17|(3:(0)|(9:21|22|23|24|25|(1:27)(1:33)|28|29|30)|(5:25|(0)(0)|28|29|30))) */
    /* JADX WARN: Can't wrap try/catch for region: R(19:2|3|(2:58|(1:60)(15:61|6|(2:51|(1:53)(2:54|(1:56)(12:57|9|10|11|(2:44|(1:46)(8:47|48|14|15|(2:38|(3:40|18|19))|17|18|19))|13|14|15|(0)|17|18|19)))|8|9|10|11|(0)|13|14|15|(0)|17|18|19))|5|6|(0)|8|9|10|11|(0)|13|14|15|(0)|17|18|19|(3:(0)|(9:21|22|23|24|25|(1:27)(1:33)|28|29|30)|(5:25|(0)(0)|28|29|30))) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x012e, code lost:
    
        if (r32.getInt(r32.getColumnIndexOrThrow(r31.f10243t)) == 1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0122, code lost:
    
        r27 = io.appmetrica.analytics.impl.EnumC0500n9.f11713b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0103, code lost:
    
        r3 = io.appmetrica.analytics.impl.EnumC0272ea.f11187b;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0151 A[Catch: all -> 0x016b, TryCatch #4 {all -> 0x016b, blocks: (B:3:0x0005, B:6:0x002a, B:9:0x00e0, B:22:0x0132, B:25:0x0142, B:28:0x0157, B:33:0x0151, B:42:0x0120, B:50:0x0103, B:51:0x00d4, B:54:0x00d9, B:58:0x0024, B:15:0x0107, B:38:0x0118, B:11:0x00ea, B:44:0x00fb, B:47:0x0100), top: B:2:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0118 A[Catch: all -> 0x0120, TRY_LEAVE, TryCatch #0 {all -> 0x0120, blocks: (B:15:0x0107, B:38:0x0118), top: B:14:0x0107, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fb A[Catch: all -> 0x0103, TryCatch #3 {all -> 0x0103, blocks: (B:11:0x00ea, B:44:0x00fb, B:47:0x0100), top: B:10:0x00ea, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4 A[Catch: all -> 0x016b, TryCatch #4 {all -> 0x016b, blocks: (B:3:0x0005, B:6:0x002a, B:9:0x00e0, B:22:0x0132, B:25:0x0142, B:28:0x0157, B:33:0x0151, B:42:0x0120, B:50:0x0103, B:51:0x00d4, B:54:0x00d9, B:58:0x0024, B:15:0x0107, B:38:0x0118, B:11:0x00ea, B:44:0x00fb, B:47:0x0100), top: B:2:0x0005, inners: #0, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0295f7 a(android.database.Cursor r32) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.J4.a(android.database.Cursor):io.appmetrica.analytics.impl.f7");
    }

    @Override // io.appmetrica.analytics.coreapi.internal.db.DatabaseScript
    public final void runScript(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor;
        sQLiteDatabase.execSQL(Application.s("\uf813"));
        Cursor cursor2 = null;
        try {
            cursor = sQLiteDatabase.query(this.f10246w, null, null, null, null, null, null, String.valueOf(this.a));
            while (cursor.moveToNext()) {
                try {
                    C0295f7 a = a(cursor);
                    if (a != null && a(a)) {
                        try {
                            sQLiteDatabase.insertOrThrow(Application.s("\uf814"), null, this.f10247x.fromModel(a));
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable unused2) {
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor = cursor2;
                        cursor.close();
                    }
                    sQLiteDatabase.execSQL(Application.s("\uf815") + this.f10246w);
                }
            }
        } catch (Throwable unused3) {
        }
        cursor.close();
        sQLiteDatabase.execSQL(Application.s("\uf815") + this.f10246w);
    }
}
