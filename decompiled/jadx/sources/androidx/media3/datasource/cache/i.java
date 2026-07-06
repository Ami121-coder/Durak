package androidx.media3.datasource.cache;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import y0.n0;

/* loaded from: classes.dex */
final class i extends c1.d {

    /* renamed from: h, reason: collision with root package name */
    private static final Pattern f6047h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: i, reason: collision with root package name */
    private static final Pattern f6048i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: j, reason: collision with root package name */
    private static final Pattern f6049j = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private i(String str, long j2, long j4, long j5, File file) {
        super(str, j2, j4, j5, file);
    }

    public static i f(File file, long j2, long j4, f fVar) {
        File file2;
        String i4;
        String name = file.getName();
        if (name.endsWith(".v3.exo")) {
            file2 = file;
        } else {
            File k4 = k(file, fVar);
            if (k4 == null) {
                return null;
            }
            file2 = k4;
            name = k4.getName();
        }
        Matcher matcher = f6049j.matcher(name);
        if (!matcher.matches() || (i4 = fVar.i(Integer.parseInt((String) y0.a.e(matcher.group(1))))) == null) {
            return null;
        }
        long length = j2 == -1 ? file2.length() : j2;
        if (length == 0) {
            return null;
        }
        return new i(i4, Long.parseLong((String) y0.a.e(matcher.group(2))), length, j4 == -9223372036854775807L ? Long.parseLong((String) y0.a.e(matcher.group(3))) : j4, file2);
    }

    public static i g(File file, long j2, f fVar) {
        return f(file, j2, -9223372036854775807L, fVar);
    }

    public static i h(String str, long j2, long j4) {
        return new i(str, j2, j4, -9223372036854775807L, null);
    }

    public static i i(String str, long j2) {
        return new i(str, j2, -1L, -9223372036854775807L, null);
    }

    public static File j(File file, int i4, long j2, long j4) {
        return new File(file, i4 + "." + j2 + "." + j4 + ".v3.exo");
    }

    private static File k(File file, f fVar) {
        String str;
        String name = file.getName();
        Matcher matcher = f6048i.matcher(name);
        if (matcher.matches()) {
            str = n0.i1((String) y0.a.e(matcher.group(1)));
        } else {
            matcher = f6047h.matcher(name);
            str = matcher.matches() ? (String) y0.a.e(matcher.group(1)) : null;
        }
        if (str == null) {
            return null;
        }
        File j2 = j((File) y0.a.i(file.getParentFile()), fVar.e(str), Long.parseLong((String) y0.a.e(matcher.group(2))), Long.parseLong((String) y0.a.e(matcher.group(3))));
        if (file.renameTo(j2)) {
            return j2;
        }
        return null;
    }

    public i e(File file, long j2) {
        y0.a.g(this.f8754e);
        return new i(this.f8751b, this.f8752c, this.f8753d, j2, file);
    }
}
