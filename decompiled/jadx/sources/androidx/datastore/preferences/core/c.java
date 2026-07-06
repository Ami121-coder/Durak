package androidx.datastore.preferences.core;

import java.util.Map;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public abstract class c {

    /* loaded from: classes.dex */
    public static final class a {
        private final String a;

        public a(String str) {
            p.i(str, "name");
            this.a = str;
        }

        public final String a() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return p.e(this.a, ((a) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return this.a;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
    }

    public abstract Map a();

    public abstract boolean b(a aVar);

    public abstract Object c(a aVar);

    public final MutablePreferences d() {
        return new MutablePreferences(kotlin.collections.c.B(a()), false);
    }

    public final c e() {
        return new MutablePreferences(kotlin.collections.c.B(a()), true);
    }
}
