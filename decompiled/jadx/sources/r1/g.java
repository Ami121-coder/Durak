package r1;

import java.util.regex.Pattern;
import q1.y;
import v0.u;

/* loaded from: classes.dex */
public abstract class g {

    /* loaded from: classes.dex */
    public static final class a {
        private static final Pattern a = Pattern.compile(".*-.*");

        public static String b(y yVar) {
            y0.a.a(yVar != null);
            int i4 = u.i(yVar.r().f5726n);
            if (i4 == -1) {
                i4 = u.i(yVar.r().f5725m);
            }
            if (i4 == 1) {
                return "a";
            }
            if (i4 == 2) {
                return "v";
            }
            return null;
        }

        public abstract g a();

        public abstract a c(long j2);

        public abstract a d(String str);

        public abstract a e(String str);

        public abstract a f(String str);
    }

    public abstract b1.h a(b1.h hVar);
}
