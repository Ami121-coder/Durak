package c1;

import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class h implements f {

    /* renamed from: c, reason: collision with root package name */
    public static final h f8758c = new h(Collections.emptyMap());
    private int a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f8759b;

    public h(Map map) {
        this.f8759b = Collections.unmodifiableMap(map);
    }

    private static void c(HashMap hashMap, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            hashMap.put((String) entry.getKey(), g(entry.getValue()));
        }
    }

    private static Map d(Map map, g gVar) {
        HashMap hashMap = new HashMap(map);
        i(hashMap, gVar.c());
        c(hashMap, gVar.b());
        return hashMap;
    }

    private static byte[] g(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(Charsets.UTF_8);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    private static boolean h(Map map, Map map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!Arrays.equals((byte[]) entry.getValue(), (byte[]) map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static void i(HashMap hashMap, List list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            hashMap.remove(list.get(i4));
        }
    }

    @Override // c1.f
    public final long a(String str, long j2) {
        byte[] bArr = (byte[]) this.f8759b.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j2;
    }

    @Override // c1.f
    public final String b(String str, String str2) {
        byte[] bArr = (byte[]) this.f8759b.get(str);
        return bArr != null ? new String(bArr, Charsets.UTF_8) : str2;
    }

    public h e(g gVar) {
        Map d3 = d(this.f8759b, gVar);
        return h(this.f8759b, d3) ? this : new h(d3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        return h(this.f8759b, ((h) obj).f8759b);
    }

    public Set f() {
        return this.f8759b.entrySet();
    }

    public int hashCode() {
        if (this.a == 0) {
            int i4 = 0;
            for (Map.Entry entry : this.f8759b.entrySet()) {
                i4 += Arrays.hashCode((byte[]) entry.getValue()) ^ ((String) entry.getKey()).hashCode();
            }
            this.a = i4;
        }
        return this.a;
    }
}
