package r1;

import android.content.Context;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Map;
import y0.d;
import y0.n0;

/* loaded from: classes.dex */
public final class j$b {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private Map f13336b;

    /* renamed from: c, reason: collision with root package name */
    private int f13337c;

    /* renamed from: d, reason: collision with root package name */
    private d f13338d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f13339e;

    public j$b(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
        this.f13336b = b(n0.P(context));
        this.f13337c = 2000;
        this.f13338d = d.a;
        this.f13339e = true;
    }

    private static Map b(String str) {
        int[] k4 = j.k(str);
        HashMap hashMap = new HashMap(8);
        hashMap.put(0, 1000000L);
        ImmutableList immutableList = j.p;
        hashMap.put(2, (Long) immutableList.get(k4[0]));
        hashMap.put(3, (Long) j.q.get(k4[1]));
        hashMap.put(4, (Long) j.r.get(k4[2]));
        hashMap.put(5, (Long) j.s.get(k4[3]));
        hashMap.put(10, (Long) j.t.get(k4[4]));
        hashMap.put(9, (Long) j.u.get(k4[5]));
        hashMap.put(7, (Long) immutableList.get(k4[0]));
        return hashMap;
    }

    public j a() {
        return new j(this.a, this.f13336b, this.f13337c, this.f13338d, this.f13339e, (j$a) null);
    }
}
