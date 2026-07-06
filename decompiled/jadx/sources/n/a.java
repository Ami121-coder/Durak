package n;

import java.util.HashMap;
import java.util.Map;
import n.b;

/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: f, reason: collision with root package name */
    private final HashMap f12794f = new HashMap();

    @Override // n.b
    protected b.c b(Object obj) {
        return (b.c) this.f12794f.get(obj);
    }

    public boolean contains(Object obj) {
        return this.f12794f.containsKey(obj);
    }

    @Override // n.b
    public Object g(Object obj, Object obj2) {
        b.c b2 = b(obj);
        if (b2 != null) {
            return b2.f12800c;
        }
        this.f12794f.put(obj, f(obj, obj2));
        return null;
    }

    @Override // n.b
    public Object h(Object obj) {
        Object h4 = super.h(obj);
        this.f12794f.remove(obj);
        return h4;
    }

    public Map.Entry i(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f12794f.get(obj)).f12802e;
        }
        return null;
    }
}
