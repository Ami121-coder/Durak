package androidx.privacysandbox.ads.adservices.topics;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class f {
    public static final a a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.i iVar) {
            this();
        }

        public final f a(Context context) {
            kotlin.jvm.internal.p.i(context, "context");
            b3.a aVar = b3.a.a;
            if (aVar.a() >= 5) {
                return new n(context);
            }
            if (aVar.a() == 4) {
                return new i(context);
            }
            return null;
        }
    }

    public abstract Object a(b bVar, e7.c cVar);
}
