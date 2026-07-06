package io.appmetrica.analytics.logger.common;

import android.content.Context;
import android.util.Log;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.common.impl.a;
import io.appmetrica.analytics.logger.common.impl.b;
import io.appmetrica.analytics.logger.common.impl.c;
import io.appmetrica.analytics.logger.common.impl.d;
import java.util.Iterator;

/* loaded from: classes4.dex */
public abstract class BaseReleaseLogger {

    /* renamed from: d, reason: collision with root package name */
    private static volatile String f12295d = "";
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f12296b = false;

    /* renamed from: c, reason: collision with root package name */
    private final c f12297c;

    public BaseReleaseLogger(String str, String str2) {
        this.f12297c = new c(new d(str), new a(), new b());
        this.a = str2;
    }

    public static void init(Context context) {
        f12295d = Application.s("\ufe75") + context.getPackageName() + Application.s("ﹶ");
    }

    public void error(String str, Object... objArr) {
        if (this.f12296b) {
            c cVar = this.f12297c;
            String prefix = getPrefix();
            cVar.f12298b.getClass();
            Iterator it = cVar.f12299c.a(a.a(prefix, str, objArr)).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String str3 = cVar.a.a;
                if (str2 == null) {
                    str2 = "";
                }
                Log.println(6, str3, str2);
            }
        }
    }

    public void error(Throwable th, String str, Object... objArr) {
        if (this.f12296b) {
            c cVar = this.f12297c;
            String prefix = getPrefix();
            cVar.f12298b.getClass();
            StringBuilder sb = new StringBuilder();
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append(Application.s("ﹷ"));
            sb.append(Log.getStackTraceString(th));
            Iterator it = cVar.f12299c.a(a.a(prefix, sb.toString(), objArr)).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String str3 = cVar.a.a;
                if (str2 == null) {
                    str2 = "";
                }
                Log.println(6, str3, str2);
            }
        }
    }

    public String getPrefix() {
        return f12295d + this.a;
    }

    public void info(String str, Object... objArr) {
        if (this.f12296b) {
            c cVar = this.f12297c;
            String prefix = getPrefix();
            cVar.f12298b.getClass();
            Iterator it = cVar.f12299c.a(a.a(prefix, str, objArr)).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String str3 = cVar.a.a;
                if (str2 == null) {
                    str2 = "";
                }
                Log.println(4, str3, str2);
            }
        }
    }

    public void setEnabled(boolean z4) {
        this.f12296b = z4;
    }

    public void warning(String str, Object... objArr) {
        if (this.f12296b) {
            c cVar = this.f12297c;
            String prefix = getPrefix();
            cVar.f12298b.getClass();
            Iterator it = cVar.f12299c.a(a.a(prefix, str, objArr)).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String str3 = cVar.a.a;
                if (str2 == null) {
                    str2 = "";
                }
                Log.println(5, str3, str2);
            }
        }
    }
}
