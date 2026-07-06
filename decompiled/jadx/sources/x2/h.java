package x2;

import androidx.media3.common.ParserException;
import java.util.regex.Pattern;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
public abstract class h {
    private static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(b0 b0Var) {
        String s4 = b0Var.s();
        return s4 != null && s4.startsWith("WEBVTT");
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        String[] a12 = n0.a1(str, "\\.");
        long j2 = 0;
        for (String str2 : n0.Z0(a12[0], ":")) {
            j2 = (j2 * 60) + Long.parseLong(str2);
        }
        long j4 = j2 * 1000;
        if (a12.length == 2) {
            j4 += Long.parseLong(a12[1]);
        }
        return j4 * 1000;
    }

    public static void d(b0 b0Var) {
        int f4 = b0Var.f();
        if (a(b0Var)) {
            return;
        }
        b0Var.U(f4);
        throw ParserException.a("Expected WEBVTT. Got " + b0Var.s(), null);
    }
}
