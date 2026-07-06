package a4;

import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.m;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import s3.e;

/* loaded from: classes.dex */
public abstract class a implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    private final s3.c f1898b = new s3.c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a4.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0000a extends a {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ s3.j f1899c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ UUID f1900d;

        C0000a(s3.j jVar, UUID uuid) {
            this.f1899c = jVar;
            this.f1900d = uuid;
        }

        @Override // a4.a
        void h() {
            WorkDatabase o2 = this.f1899c.o();
            o2.c();
            try {
                a(this.f1899c, this.f1900d.toString());
                o2.r();
                o2.g();
                g(this.f1899c);
            } catch (Throwable th) {
                o2.g();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends a {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ s3.j f1901c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f1902d;

        b(s3.j jVar, String str) {
            this.f1901c = jVar;
            this.f1902d = str;
        }

        @Override // a4.a
        void h() {
            WorkDatabase o2 = this.f1901c.o();
            o2.c();
            try {
                Iterator it = o2.B().h(this.f1902d).iterator();
                while (it.hasNext()) {
                    a(this.f1901c, (String) it.next());
                }
                o2.r();
                o2.g();
                g(this.f1901c);
            } catch (Throwable th) {
                o2.g();
                throw th;
            }
        }
    }

    /* loaded from: classes.dex */
    class c extends a {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ s3.j f1903c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f1904d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f1905e;

        c(s3.j jVar, String str, boolean z4) {
            this.f1903c = jVar;
            this.f1904d = str;
            this.f1905e = z4;
        }

        @Override // a4.a
        void h() {
            WorkDatabase o2 = this.f1903c.o();
            o2.c();
            try {
                Iterator it = o2.B().e(this.f1904d).iterator();
                while (it.hasNext()) {
                    a(this.f1903c, (String) it.next());
                }
                o2.r();
                o2.g();
                if (this.f1905e) {
                    g(this.f1903c);
                }
            } catch (Throwable th) {
                o2.g();
                throw th;
            }
        }
    }

    public static a b(UUID uuid, s3.j jVar) {
        return new C0000a(jVar, uuid);
    }

    public static a c(String str, s3.j jVar, boolean z4) {
        return new c(jVar, str, z4);
    }

    public static a d(String str, s3.j jVar) {
        return new b(jVar, str);
    }

    private void f(WorkDatabase workDatabase, String str) {
        z3.q B = workDatabase.B();
        z3.b t4 = workDatabase.t();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo$State f4 = B.f(str2);
            if (f4 != WorkInfo$State.SUCCEEDED && f4 != WorkInfo$State.FAILED) {
                B.b(WorkInfo$State.CANCELLED, str2);
            }
            linkedList.addAll(t4.a(str2));
        }
    }

    void a(s3.j jVar, String str) {
        f(jVar.o(), str);
        jVar.m().l(str);
        Iterator it = jVar.n().iterator();
        while (it.hasNext()) {
            ((e) it.next()).c(str);
        }
    }

    public androidx.work.m e() {
        return this.f1898b;
    }

    void g(s3.j jVar) {
        s3.f.b(jVar.i(), jVar.o(), jVar.n());
    }

    abstract void h();

    @Override // java.lang.Runnable
    public void run() {
        try {
            h();
            this.f1898b.a(androidx.work.m.a);
        } catch (Throwable th) {
            this.f1898b.a(new m.b.a(th));
        }
    }
}
