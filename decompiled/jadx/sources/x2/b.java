package x2;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import y0.a;
import y0.b0;
import y0.f;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
final class b {

    /* renamed from: c, reason: collision with root package name */
    private static final Pattern f14499c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: d, reason: collision with root package name */
    private static final Pattern f14500d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final b0 a = new b0();

    /* renamed from: b, reason: collision with root package name */
    private final StringBuilder f14501b = new StringBuilder();

    private void a(c cVar, String str) {
        if ("".equals(str)) {
            return;
        }
        int indexOf = str.indexOf(91);
        if (indexOf != -1) {
            Matcher matcher = f14499c.matcher(str.substring(indexOf));
            if (matcher.matches()) {
                cVar.z((String) a.e(matcher.group(1)));
            }
            str = str.substring(0, indexOf);
        }
        String[] Z0 = n0.Z0(str, "\\.");
        String str2 = Z0[0];
        int indexOf2 = str2.indexOf(35);
        if (indexOf2 != -1) {
            cVar.y(str2.substring(0, indexOf2));
            cVar.x(str2.substring(indexOf2 + 1));
        } else {
            cVar.y(str2);
        }
        if (Z0.length > 1) {
            cVar.w((String[]) n0.L0(Z0, 1, Z0.length));
        }
    }

    private static boolean b(b0 b0Var) {
        int f4 = b0Var.f();
        int g4 = b0Var.g();
        byte[] e4 = b0Var.e();
        if (f4 + 2 > g4) {
            return false;
        }
        int i4 = f4 + 1;
        if (e4[f4] != 47) {
            return false;
        }
        int i5 = f4 + 2;
        if (e4[i4] != 42) {
            return false;
        }
        while (true) {
            int i6 = i5 + 1;
            if (i6 >= g4) {
                b0Var.V(g4 - b0Var.f());
                return true;
            }
            if (((char) e4[i5]) == '*' && ((char) e4[i6]) == '/') {
                i5 += 2;
                g4 = i5;
            } else {
                i5 = i6;
            }
        }
    }

    private static boolean c(b0 b0Var) {
        char k4 = k(b0Var, b0Var.f());
        if (k4 != '\t' && k4 != '\n' && k4 != '\f' && k4 != '\r' && k4 != ' ') {
            return false;
        }
        b0Var.V(1);
        return true;
    }

    private static void e(String str, c cVar) {
        Matcher matcher = f14500d.matcher(Ascii.toLowerCase(str));
        if (!matcher.matches()) {
            n.h("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) a.e(matcher.group(2));
        str2.hashCode();
        char c2 = 65535;
        switch (str2.hashCode()) {
            case 37:
                if (str2.equals("%")) {
                    c2 = 0;
                    break;
                }
                break;
            case 3240:
                if (str2.equals("em")) {
                    c2 = 1;
                    break;
                }
                break;
            case 3592:
                if (str2.equals("px")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                cVar.t(3);
                break;
            case 1:
                cVar.t(2);
                break;
            case 2:
                cVar.t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        cVar.s(Float.parseFloat((String) a.e(matcher.group(1))));
    }

    private static String f(b0 b0Var, StringBuilder sb) {
        boolean z4 = false;
        sb.setLength(0);
        int f4 = b0Var.f();
        int g4 = b0Var.g();
        while (f4 < g4 && !z4) {
            char c2 = (char) b0Var.e()[f4];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z4 = true;
            } else {
                f4++;
                sb.append(c2);
            }
        }
        b0Var.V(f4 - b0Var.f());
        return sb.toString();
    }

    static String g(b0 b0Var, StringBuilder sb) {
        n(b0Var);
        if (b0Var.a() == 0) {
            return null;
        }
        String f4 = f(b0Var, sb);
        if (!"".equals(f4)) {
            return f4;
        }
        return "" + ((char) b0Var.H());
    }

    private static String h(b0 b0Var, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z4 = false;
        while (!z4) {
            int f4 = b0Var.f();
            String g4 = g(b0Var, sb);
            if (g4 == null) {
                return null;
            }
            if ("}".equals(g4) || ";".equals(g4)) {
                b0Var.U(f4);
                z4 = true;
            } else {
                sb2.append(g4);
            }
        }
        return sb2.toString();
    }

    private static String i(b0 b0Var, StringBuilder sb) {
        n(b0Var);
        if (b0Var.a() < 5 || !"::cue".equals(b0Var.E(5))) {
            return null;
        }
        int f4 = b0Var.f();
        String g4 = g(b0Var, sb);
        if (g4 == null) {
            return null;
        }
        if ("{".equals(g4)) {
            b0Var.U(f4);
            return "";
        }
        String l4 = "(".equals(g4) ? l(b0Var) : null;
        if (")".equals(g(b0Var, sb))) {
            return l4;
        }
        return null;
    }

    private static void j(b0 b0Var, c cVar, StringBuilder sb) {
        n(b0Var);
        String f4 = f(b0Var, sb);
        if (!"".equals(f4) && ":".equals(g(b0Var, sb))) {
            n(b0Var);
            String h4 = h(b0Var, sb);
            if (h4 == null || "".equals(h4)) {
                return;
            }
            int f5 = b0Var.f();
            String g4 = g(b0Var, sb);
            if (!";".equals(g4)) {
                if (!"}".equals(g4)) {
                    return;
                } else {
                    b0Var.U(f5);
                }
            }
            if ("color".equals(f4)) {
                cVar.q(f.b(h4));
                return;
            }
            if ("background-color".equals(f4)) {
                cVar.n(f.b(h4));
                return;
            }
            boolean z4 = true;
            if ("ruby-position".equals(f4)) {
                if ("over".equals(h4)) {
                    cVar.v(1);
                    return;
                } else {
                    if ("under".equals(h4)) {
                        cVar.v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(f4)) {
                if (!"all".equals(h4) && !h4.startsWith("digits")) {
                    z4 = false;
                }
                cVar.p(z4);
                return;
            }
            if ("text-decoration".equals(f4)) {
                if ("underline".equals(h4)) {
                    cVar.A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(f4)) {
                cVar.r(h4);
                return;
            }
            if ("font-weight".equals(f4)) {
                if ("bold".equals(h4)) {
                    cVar.o(true);
                }
            } else if ("font-style".equals(f4)) {
                if ("italic".equals(h4)) {
                    cVar.u(true);
                }
            } else if ("font-size".equals(f4)) {
                e(h4, cVar);
            }
        }
    }

    private static char k(b0 b0Var, int i4) {
        return (char) b0Var.e()[i4];
    }

    private static String l(b0 b0Var) {
        int f4 = b0Var.f();
        int g4 = b0Var.g();
        boolean z4 = false;
        while (f4 < g4 && !z4) {
            int i4 = f4 + 1;
            z4 = ((char) b0Var.e()[f4]) == ')';
            f4 = i4;
        }
        return b0Var.E((f4 - 1) - b0Var.f()).trim();
    }

    static void m(b0 b0Var) {
        do {
        } while (!TextUtils.isEmpty(b0Var.s()));
    }

    static void n(b0 b0Var) {
        while (true) {
            for (boolean z4 = true; b0Var.a() > 0 && z4; z4 = false) {
                if (!c(b0Var) && !b(b0Var)) {
                }
            }
            return;
        }
    }

    public List d(b0 b0Var) {
        this.f14501b.setLength(0);
        int f4 = b0Var.f();
        m(b0Var);
        this.a.S(b0Var.e(), b0Var.f());
        this.a.U(f4);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String i4 = i(this.a, this.f14501b);
            if (i4 == null || !"{".equals(g(this.a, this.f14501b))) {
                return arrayList;
            }
            c cVar = new c();
            a(cVar, i4);
            String str = null;
            boolean z4 = false;
            while (!z4) {
                int f5 = this.a.f();
                String g4 = g(this.a, this.f14501b);
                boolean z5 = g4 == null || "}".equals(g4);
                if (!z5) {
                    this.a.U(f5);
                    j(this.a, cVar, this.f14501b);
                }
                str = g4;
                z4 = z5;
            }
            if ("}".equals(str)) {
                arrayList.add(cVar);
            }
        }
    }
}
