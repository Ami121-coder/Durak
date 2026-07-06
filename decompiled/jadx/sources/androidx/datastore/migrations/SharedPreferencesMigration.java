package androidx.datastore.migrations;

import a7.r;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.datastore.core.f;
import e7.c;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlin.g;
import kotlin.jvm.internal.i;
import l7.p;
import l7.q;

/* loaded from: classes.dex */
public final class SharedPreferencesMigration implements f {
    private final p a;

    /* renamed from: b, reason: collision with root package name */
    private final q f4858b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f4859c;

    /* renamed from: d, reason: collision with root package name */
    private final String f4860d;

    /* renamed from: e, reason: collision with root package name */
    private final z6.f f4861e;

    /* renamed from: f, reason: collision with root package name */
    private final Set f4862f;

    /* JADX INFO: Access modifiers changed from: package-private */
    @d(c = "`", f = "a", l = {}, m = "%")
    /* renamed from: androidx.datastore.migrations.SharedPreferencesMigration$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements p {
        int label;

        AnonymousClass3(c cVar) {
            super(2, cVar);
        }

        public final c create(Object obj, c cVar) {
            return new AnonymousClass3(cVar);
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, c cVar) {
            return create(obj, cVar).invokeSuspend(z6.q.a);
        }

        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
            return kotlin.coroutines.jvm.internal.a.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        public static final a a = new a();

        private a() {
        }

        public static final boolean a(Context context, String str) {
            kotlin.jvm.internal.p.i(context, "context");
            kotlin.jvm.internal.p.i(str, "name");
            return context.deleteSharedPreferences(str);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(final Context context, final String str, Set set, p pVar, q qVar) {
        this(new l7.a() { // from class: androidx.datastore.migrations.SharedPreferencesMigration.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SharedPreferences invoke() {
                SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
                kotlin.jvm.internal.p.h(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
                return sharedPreferences;
            }
        }, set, pVar, qVar, context, str);
        kotlin.jvm.internal.p.i(context, "context");
        kotlin.jvm.internal.p.i(str, "sharedPreferencesName");
        kotlin.jvm.internal.p.i(set, "keysToMigrate");
        kotlin.jvm.internal.p.i(pVar, "shouldRunMigration");
        kotlin.jvm.internal.p.i(qVar, "migrate");
    }

    public /* synthetic */ SharedPreferencesMigration(Context context, String str, Set set, p pVar, q qVar, int i4, i iVar) {
        this(context, str, (i4 & 4) != 0 ? androidx.datastore.migrations.a.a() : set, (i4 & 8) != 0 ? new AnonymousClass3(null) : pVar, qVar);
    }

    private SharedPreferencesMigration(l7.a aVar, Set set, p pVar, q qVar, Context context, String str) {
        this.a = pVar;
        this.f4858b = qVar;
        this.f4859c = context;
        this.f4860d = str;
        this.f4861e = kotlin.d.b(aVar);
        this.f4862f = set == androidx.datastore.migrations.a.a() ? null : r.I0(set);
    }

    private final void a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            a.a(context, str);
            return;
        }
        File d3 = d(context, str);
        File c2 = c(d3);
        d3.delete();
        c2.delete();
    }

    private final SharedPreferences b() {
        return (SharedPreferences) this.f4861e.getValue();
    }

    private final File c(File file) {
        return new File(file.getPath() + ".bak");
    }

    private final File d(Context context, String str) {
        return new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), str + ".xml");
    }

    @Override // androidx.datastore.core.f
    public Object cleanUp(c cVar) {
        Context context;
        String str;
        SharedPreferences.Editor edit = b().edit();
        Set set = this.f4862f;
        if (set == null) {
            edit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                edit.remove((String) it.next());
            }
        }
        if (!edit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (b().getAll().isEmpty() && (context = this.f4859c) != null && (str = this.f4860d) != null) {
            a(context, str);
        }
        Set set2 = this.f4862f;
        if (set2 != null) {
            set2.clear();
        }
        return z6.q.a;
    }

    @Override // androidx.datastore.core.f
    public Object migrate(Object obj, c cVar) {
        return this.f4858b.invoke(new b(b(), this.f4862f), obj, cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r5.isEmpty() == false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // androidx.datastore.core.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object shouldMigrate(java.lang.Object r5, e7.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.datastore.migrations.SharedPreferencesMigration$shouldMigrate$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.datastore.migrations.SharedPreferencesMigration$shouldMigrate$1 r0 = (androidx.datastore.migrations.SharedPreferencesMigration$shouldMigrate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.migrations.SharedPreferencesMigration$shouldMigrate$1 r0 = new androidx.datastore.migrations.SharedPreferencesMigration$shouldMigrate$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            androidx.datastore.migrations.SharedPreferencesMigration r5 = (androidx.datastore.migrations.SharedPreferencesMigration) r5
            kotlin.g.b(r6)
            goto L46
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.g.b(r6)
            l7.p r6 = r4.a
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            r5 = r4
        L46:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r0 = 0
            if (r6 != 0) goto L54
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.a.a(r0)
            return r5
        L54:
            java.util.Set r6 = r5.f4862f
            if (r6 != 0) goto L6e
            android.content.SharedPreferences r5 = r5.b()
            java.util.Map r5 = r5.getAll()
            java.lang.String r6 = "sharedPrefs.all"
            kotlin.jvm.internal.p.h(r5, r6)
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L6c
            goto L98
        L6c:
            r3 = r0
            goto L98
        L6e:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            android.content.SharedPreferences r5 = r5.b()
            boolean r1 = r6 instanceof java.util.Collection
            if (r1 == 0) goto L82
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L82
            goto L6c
        L82:
            java.util.Iterator r6 = r6.iterator()
        L86:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r5.contains(r1)
            if (r1 == 0) goto L86
        L98:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.a.a(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.migrations.SharedPreferencesMigration.shouldMigrate(java.lang.Object, e7.c):java.lang.Object");
    }
}
