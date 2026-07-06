package c1;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import y0.a;

/* loaded from: classes.dex */
public class g {
    private final Map a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final List f8757b = new ArrayList();

    private g a(String str, Object obj) {
        this.a.put((String) a.e(str), a.e(obj));
        this.f8757b.remove(str);
        return this;
    }

    public static g g(g gVar, long j2) {
        return gVar.e("exo_len", j2);
    }

    public static g h(g gVar, Uri uri) {
        return uri == null ? gVar.d("exo_redir") : gVar.f("exo_redir", uri.toString());
    }

    public Map b() {
        HashMap hashMap = new HashMap(this.a);
        for (Map.Entry entry : hashMap.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public List c() {
        return Collections.unmodifiableList(new ArrayList(this.f8757b));
    }

    public g d(String str) {
        this.f8757b.add(str);
        this.a.remove(str);
        return this;
    }

    public g e(String str, long j2) {
        return a(str, Long.valueOf(j2));
    }

    public g f(String str, String str2) {
        return a(str, str2);
    }
}
