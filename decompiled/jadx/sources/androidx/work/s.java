package androidx.work;

import android.os.Build;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class s {
    private UUID a;

    /* renamed from: b, reason: collision with root package name */
    private z3.p f8666b;

    /* renamed from: c, reason: collision with root package name */
    private Set f8667c;

    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: c, reason: collision with root package name */
        z3.p f8669c;

        /* renamed from: e, reason: collision with root package name */
        Class f8671e;
        boolean a = false;

        /* renamed from: d, reason: collision with root package name */
        Set f8670d = new HashSet();

        /* renamed from: b, reason: collision with root package name */
        UUID f8668b = UUID.randomUUID();

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Class cls) {
            this.f8671e = cls;
            this.f8669c = new z3.p(this.f8668b.toString(), cls.getName());
            a(cls.getName());
        }

        public final a a(String str) {
            this.f8670d.add(str);
            return d();
        }

        public final s b() {
            s c2 = c();
            b bVar = this.f8669c.f15034j;
            boolean z4 = (Build.VERSION.SDK_INT >= 24 && bVar.e()) || bVar.f() || bVar.g() || bVar.h();
            if (this.f8669c.f15041q && z4) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            this.f8668b = UUID.randomUUID();
            z3.p pVar = new z3.p(this.f8669c);
            this.f8669c = pVar;
            pVar.a = this.f8668b.toString();
            return c2;
        }

        abstract s c();

        abstract a d();

        public final a e(b bVar) {
            this.f8669c.f15034j = bVar;
            return d();
        }

        public final a f(d dVar) {
            this.f8669c.f15029e = dVar;
            return d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public s(UUID uuid, z3.p pVar, Set set) {
        this.a = uuid;
        this.f8666b = pVar;
        this.f8667c = set;
    }

    public String a() {
        return this.a.toString();
    }

    public Set b() {
        return this.f8667c;
    }

    public z3.p c() {
        return this.f8666b;
    }
}
