package f;

import a7.r;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public class d extends f.a {
    public static final a a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final ResolveInfo a(Context context) {
            p.i(context, "context");
            return context.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112);
        }

        public final ResolveInfo b(Context context) {
            p.i(context, "context");
            return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
        }

        public final String c(InterfaceC0101d interfaceC0101d) {
            p.i(interfaceC0101d, "input");
            if (interfaceC0101d instanceof c) {
                return "image/*";
            }
            if (interfaceC0101d instanceof b) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final boolean d(Context context) {
            p.i(context, "context");
            return a(context) != null;
        }

        public final boolean e(Context context) {
            p.i(context, "context");
            return b(context) != null;
        }

        public final boolean f() {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 33) {
                return true;
            }
            return i4 >= 30 && f.c.a(30) >= 2;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements InterfaceC0101d {
        public static final b a = new b();

        private b() {
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements InterfaceC0101d {
        public static final c a = new c();

        private c() {
        }
    }

    /* renamed from: f.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0101d {
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, e.e eVar) {
        Intent intent;
        p.i(context, "context");
        p.i(eVar, "input");
        a aVar = a;
        if (aVar.f()) {
            Intent intent2 = new Intent("android.provider.action.PICK_IMAGES");
            intent2.setType(aVar.c(eVar.a()));
            return intent2;
        }
        if (aVar.e(context)) {
            ResolveInfo b2 = aVar.b(context);
            if (b2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo = b2.activityInfo;
            intent = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
            intent.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
            intent.setType(aVar.c(eVar.a()));
        } else {
            if (!aVar.d(context)) {
                Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent3.setType(aVar.c(eVar.a()));
                if (intent3.getType() != null) {
                    return intent3;
                }
                intent3.setType("*/*");
                intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                return intent3;
            }
            ResolveInfo a3 = aVar.a(context);
            if (a3 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo2 = a3.activityInfo;
            intent = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
            intent.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
            intent.setType(aVar.c(eVar.a()));
        }
        return intent;
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final a$a b(Context context, e.e eVar) {
        p.i(context, "context");
        p.i(eVar, "input");
        return null;
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Uri c(int i4, Intent intent) {
        if (i4 != -1) {
            intent = null;
        }
        if (intent == null) {
            return null;
        }
        Uri data = intent.getData();
        if (data == null) {
            data = (Uri) r.c0(f.b.a.a(intent));
        }
        return data;
    }
}
