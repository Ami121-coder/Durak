package t2;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.Ints;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import y0.n;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13696b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f13697c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f13698d;

    /* renamed from: e, reason: collision with root package name */
    public final float f13699e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f13700f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f13701g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f13702h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f13703i;

    /* renamed from: j, reason: collision with root package name */
    public final int f13704j;

    /* loaded from: classes.dex */
    static final class a {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f13705b;

        /* renamed from: c, reason: collision with root package name */
        public final int f13706c;

        /* renamed from: d, reason: collision with root package name */
        public final int f13707d;

        /* renamed from: e, reason: collision with root package name */
        public final int f13708e;

        /* renamed from: f, reason: collision with root package name */
        public final int f13709f;

        /* renamed from: g, reason: collision with root package name */
        public final int f13710g;

        /* renamed from: h, reason: collision with root package name */
        public final int f13711h;

        /* renamed from: i, reason: collision with root package name */
        public final int f13712i;

        /* renamed from: j, reason: collision with root package name */
        public final int f13713j;

        /* renamed from: k, reason: collision with root package name */
        public final int f13714k;

        private a(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
            this.a = i4;
            this.f13705b = i5;
            this.f13706c = i6;
            this.f13707d = i7;
            this.f13708e = i8;
            this.f13709f = i9;
            this.f13710g = i10;
            this.f13711h = i11;
            this.f13712i = i12;
            this.f13713j = i13;
            this.f13714k = i14;
        }

        public static a a(String str) {
            char c2;
            String[] split = TextUtils.split(str.substring(7), ",");
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            for (int i14 = 0; i14 < split.length; i14++) {
                String lowerCase = Ascii.toLowerCase(split[i14].trim());
                lowerCase.hashCode();
                switch (lowerCase.hashCode()) {
                    case -1178781136:
                        if (lowerCase.equals("italic")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case -1026963764:
                        if (lowerCase.equals("underline")) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case -192095652:
                        if (lowerCase.equals("strikeout")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case -70925746:
                        if (lowerCase.equals("primarycolour")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 3029637:
                        if (lowerCase.equals("bold")) {
                            c2 = 4;
                            break;
                        }
                        break;
                    case 3373707:
                        if (lowerCase.equals("name")) {
                            c2 = 5;
                            break;
                        }
                        break;
                    case 366554320:
                        if (lowerCase.equals("fontsize")) {
                            c2 = 6;
                            break;
                        }
                        break;
                    case 767321349:
                        if (lowerCase.equals("borderstyle")) {
                            c2 = 7;
                            break;
                        }
                        break;
                    case 1767875043:
                        if (lowerCase.equals("alignment")) {
                            c2 = '\b';
                            break;
                        }
                        break;
                    case 1988365454:
                        if (lowerCase.equals("outlinecolour")) {
                            c2 = '\t';
                            break;
                        }
                        break;
                }
                c2 = 65535;
                switch (c2) {
                    case 0:
                        i10 = i14;
                        break;
                    case 1:
                        i11 = i14;
                        break;
                    case 2:
                        i12 = i14;
                        break;
                    case 3:
                        i6 = i14;
                        break;
                    case 4:
                        i9 = i14;
                        break;
                    case 5:
                        i4 = i14;
                        break;
                    case 6:
                        i8 = i14;
                        break;
                    case 7:
                        i13 = i14;
                        break;
                    case '\b':
                        i5 = i14;
                        break;
                    case '\t':
                        i7 = i14;
                        break;
                }
            }
            if (i4 != -1) {
                return new a(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, split.length);
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    static final class b {

        /* renamed from: c, reason: collision with root package name */
        private static final Pattern f13715c = Pattern.compile("\\{([^}]*)\\}");

        /* renamed from: d, reason: collision with root package name */
        private static final Pattern f13716d = Pattern.compile(n0.F("\\\\pos\\((%1$s),(%1$s)\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));

        /* renamed from: e, reason: collision with root package name */
        private static final Pattern f13717e = Pattern.compile(n0.F("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));

        /* renamed from: f, reason: collision with root package name */
        private static final Pattern f13718f = Pattern.compile("\\\\an(\\d+)");
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final PointF f13719b;

        private b(int i4, PointF pointF) {
            this.a = i4;
            this.f13719b = pointF;
        }

        private static int a(String str) {
            Matcher matcher = f13718f.matcher(str);
            if (matcher.find()) {
                return c.e((String) y0.a.e(matcher.group(1)));
            }
            return -1;
        }

        public static b b(String str) {
            Matcher matcher = f13715c.matcher(str);
            PointF pointF = null;
            int i4 = -1;
            while (matcher.find()) {
                String str2 = (String) y0.a.e(matcher.group(1));
                try {
                    PointF c2 = c(str2);
                    if (c2 != null) {
                        pointF = c2;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int a = a(str2);
                    if (a != -1) {
                        i4 = a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i4, pointF);
        }

        private static PointF c(String str) {
            String group;
            String group2;
            Matcher matcher = f13716d.matcher(str);
            Matcher matcher2 = f13717e.matcher(str);
            boolean find = matcher.find();
            boolean find2 = matcher2.find();
            if (find) {
                if (find2) {
                    n.f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                group = matcher.group(1);
                group2 = matcher.group(2);
            } else {
                if (!find2) {
                    return null;
                }
                group = matcher2.group(1);
                group2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) y0.a.e(group)).trim()), Float.parseFloat(((String) y0.a.e(group2)).trim()));
        }

        public static String d(String str) {
            return f13715c.matcher(str).replaceAll("");
        }
    }

    private c(String str, int i4, Integer num, Integer num2, float f4, boolean z4, boolean z5, boolean z6, boolean z7, int i5) {
        this.a = str;
        this.f13696b = i4;
        this.f13697c = num;
        this.f13698d = num2;
        this.f13699e = f4;
        this.f13700f = z4;
        this.f13701g = z5;
        this.f13702h = z6;
        this.f13703i = z7;
        this.f13704j = i5;
    }

    public static c b(String str, a aVar) {
        y0.a.a(str.startsWith("Style:"));
        String[] split = TextUtils.split(str.substring(6), ",");
        int length = split.length;
        int i4 = aVar.f13714k;
        if (length != i4) {
            n.h("SsaStyle", n0.F("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", new Object[]{Integer.valueOf(i4), Integer.valueOf(split.length), str}));
            return null;
        }
        try {
            String trim = split[aVar.a].trim();
            int i5 = aVar.f13705b;
            int e4 = i5 != -1 ? e(split[i5].trim()) : -1;
            int i6 = aVar.f13706c;
            Integer h4 = i6 != -1 ? h(split[i6].trim()) : null;
            int i7 = aVar.f13707d;
            Integer h5 = i7 != -1 ? h(split[i7].trim()) : null;
            int i8 = aVar.f13708e;
            float i9 = i8 != -1 ? i(split[i8].trim()) : -3.4028235E38f;
            int i10 = aVar.f13709f;
            boolean z4 = i10 != -1 && f(split[i10].trim());
            int i11 = aVar.f13710g;
            boolean z5 = i11 != -1 && f(split[i11].trim());
            int i12 = aVar.f13711h;
            boolean z6 = i12 != -1 && f(split[i12].trim());
            int i13 = aVar.f13712i;
            boolean z7 = i13 != -1 && f(split[i13].trim());
            int i14 = aVar.f13713j;
            return new c(trim, e4, h4, h5, i9, z4, z5, z6, z7, i14 != -1 ? g(split[i14].trim()) : -1);
        } catch (RuntimeException e5) {
            n.i("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e5);
            return null;
        }
    }

    private static boolean c(int i4) {
        switch (i4) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static boolean d(int i4) {
        return i4 == 1 || i4 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(String str) {
        try {
            int parseInt = Integer.parseInt(str.trim());
            if (c(parseInt)) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        n.h("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    private static boolean f(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e4) {
            n.i("SsaStyle", "Failed to parse boolean value: '" + str + "'", e4);
            return false;
        }
    }

    private static int g(String str) {
        try {
            int parseInt = Integer.parseInt(str.trim());
            if (d(parseInt)) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        n.h("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    public static Integer h(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            y0.a.a(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(Ints.checkedCast(((parseLong >> 24) & 255) ^ 255), Ints.checkedCast(parseLong & 255), Ints.checkedCast((parseLong >> 8) & 255), Ints.checkedCast((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e4) {
            n.i("SsaStyle", "Failed to parse color expression: '" + str + "'", e4);
            return null;
        }
    }

    private static float i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e4) {
            n.i("SsaStyle", "Failed to parse font size: '" + str + "'", e4);
            return -3.4028235E38f;
        }
    }
}
