package d0;

/* loaded from: classes.dex */
public class c {
    public final Object a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8866b;

    public c(Object obj, Object obj2) {
        this.a = obj;
        this.f8866b = obj2;
    }

    public static c a(Object obj, Object obj2) {
        return new c(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b.a(cVar.a, this.a) && b.a(cVar.f8866b, this.f8866b);
    }

    public int hashCode() {
        Object obj = this.a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f8866b;
        return hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.a + " " + this.f8866b + "}";
    }
}
