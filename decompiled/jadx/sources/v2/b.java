package v2;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableSet;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
final class b {

    /* renamed from: d, reason: collision with root package name */
    private static final Pattern f14287d = Pattern.compile("\\s+");

    /* renamed from: e, reason: collision with root package name */
    private static final ImmutableSet f14288e = ImmutableSet.of("auto", "none");

    /* renamed from: f, reason: collision with root package name */
    private static final ImmutableSet f14289f = ImmutableSet.of("dot", "sesame", "circle");

    /* renamed from: g, reason: collision with root package name */
    private static final ImmutableSet f14290g = ImmutableSet.of("filled", "open");

    /* renamed from: h, reason: collision with root package name */
    private static final ImmutableSet f14291h = ImmutableSet.of("after", "before", "outside");
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14292b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14293c;

    private b(int i4, int i5, int i6) {
        this.a = i4;
        this.f14292b = i5;
        this.f14293c = i6;
    }

    public static b a(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = Ascii.toLowerCase(str.trim());
        if (lowerCase.isEmpty()) {
            return null;
        }
        return b(ImmutableSet.copyOf(TextUtils.split(lowerCase, f14287d)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ed, code lost:
    
        if (r9.equals("dot") != false) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static v2.b b(com.google.common.collect.ImmutableSet r9) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.b.b(com.google.common.collect.ImmutableSet):v2.b");
    }
}
