package h1;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class g {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9344b;

    /* renamed from: c, reason: collision with root package name */
    public final List f9345c;

    /* renamed from: d, reason: collision with root package name */
    public final List f9346d;

    /* renamed from: e, reason: collision with root package name */
    public final e f9347e;

    public g(String str, long j2, List list, List list2) {
        this(str, j2, list, list2, null);
    }

    public g(String str, long j2, List list, List list2, e eVar) {
        this.a = str;
        this.f9344b = j2;
        this.f9345c = Collections.unmodifiableList(list);
        this.f9346d = Collections.unmodifiableList(list2);
        this.f9347e = eVar;
    }

    public int a(int i4) {
        int size = this.f9345c.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (((a) this.f9345c.get(i5)).f9306b == i4) {
                return i5;
            }
        }
        return -1;
    }
}
