package q3;

import java.util.Objects;

/* loaded from: classes.dex */
public class f {
    private final g[] a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13323b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13324c;

    /* renamed from: d, reason: collision with root package name */
    private final int f13325d;

    public f(String str, g[] gVarArr) {
        this.f13323b = str;
        this.f13324c = null;
        this.a = gVarArr;
        this.f13325d = 0;
    }

    public f(byte[] bArr, g[] gVarArr) {
        Objects.requireNonNull(bArr);
        this.f13324c = bArr;
        this.f13323b = null;
        this.a = gVarArr;
        this.f13325d = 1;
    }

    private void a(int i4) {
        if (i4 == this.f13325d) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + c(this.f13325d) + " expected, but got " + c(i4));
    }

    private String c(int i4) {
        return i4 != 0 ? i4 != 1 ? "Unknown" : "ArrayBuffer" : "String";
    }

    public String b() {
        a(0);
        return this.f13323b;
    }
}
