package androidx.work.impl;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.room.g;
import androidx.work.impl.a;
import j3.c;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import s3.h;
import z3.e;
import z3.k;
import z3.n;
import z3.q;
import z3.t;

/* loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {

    /* renamed from: l, reason: collision with root package name */
    private static final long f8544l = TimeUnit.DAYS.toMillis(1);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements c.InterfaceC0106c {
        final /* synthetic */ Context a;

        a(Context context) {
            this.a = context;
        }

        @Override // j3.c.InterfaceC0106c
        public c a(c.b bVar) {
            c.b.a a = c.b.a(this.a);
            a.c(bVar.f12537b).b(bVar.f12538c).d(true);
            return new k3.c().a(a.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends RoomDatabase.b {
        b() {
        }

        @Override // androidx.room.RoomDatabase.b
        public void c(j3.b bVar) {
            super.c(bVar);
            bVar.beginTransaction();
            try {
                bVar.execSQL(WorkDatabase.w());
                bVar.setTransactionSuccessful();
            } finally {
                bVar.endTransaction();
            }
        }
    }

    public static WorkDatabase s(Context context, Executor executor, boolean z4) {
        RoomDatabase.a a3;
        if (z4) {
            a3 = g.c(context, WorkDatabase.class).c();
        } else {
            a3 = g.a(context, WorkDatabase.class, h.d());
            a3.f(new a(context));
        }
        return (WorkDatabase) a3.g(executor).a(u()).b(androidx.work.impl.a.a).b(new a.h(context, 2, 3)).b(androidx.work.impl.a.f8553b).b(androidx.work.impl.a.f8554c).b(new a.h(context, 5, 6)).b(androidx.work.impl.a.f8555d).b(androidx.work.impl.a.f8556e).b(androidx.work.impl.a.f8557f).b(new a.i(context)).b(new a.h(context, 10, 11)).b(androidx.work.impl.a.f8558g).e().d();
    }

    static RoomDatabase.b u() {
        return new b();
    }

    static long v() {
        return System.currentTimeMillis() - f8544l;
    }

    static String w() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + v() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    public abstract n A();

    public abstract q B();

    public abstract t C();

    public abstract z3.b t();

    public abstract e x();

    public abstract z3.h y();

    public abstract k z();
}
