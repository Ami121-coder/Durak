package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.h;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class d {

    /* renamed from: h, reason: collision with root package name */
    private static final Executor f7820h = new c();
    private final n a;

    /* renamed from: b, reason: collision with root package name */
    final androidx.recyclerview.widget.c f7821b;

    /* renamed from: c, reason: collision with root package name */
    Executor f7822c;

    /* renamed from: e, reason: collision with root package name */
    private List f7824e;

    /* renamed from: g, reason: collision with root package name */
    int f7826g;

    /* renamed from: d, reason: collision with root package name */
    private final List f7823d = new CopyOnWriteArrayList();

    /* renamed from: f, reason: collision with root package name */
    private List f7825f = Collections.emptyList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f7827b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f7828c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f7829d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Runnable f7830e;

        /* renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0066a extends h.b {
            C0066a() {
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean areContentsTheSame(int i4, int i5) {
                Object obj = a.this.f7827b.get(i4);
                Object obj2 = a.this.f7828c.get(i5);
                if (obj != null && obj2 != null) {
                    return d.this.f7821b.b().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean areItemsTheSame(int i4, int i5) {
                Object obj = a.this.f7827b.get(i4);
                Object obj2 = a.this.f7828c.get(i5);
                return (obj == null || obj2 == null) ? obj == null && obj2 == null : d.this.f7821b.b().areItemsTheSame(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.h.b
            public Object getChangePayload(int i4, int i5) {
                Object obj = a.this.f7827b.get(i4);
                Object obj2 = a.this.f7828c.get(i5);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return d.this.f7821b.b().getChangePayload(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getNewListSize() {
                return a.this.f7828c.size();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getOldListSize() {
                return a.this.f7827b.size();
            }
        }

        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ h.e f7832b;

            b(h.e eVar) {
                this.f7832b = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.f7826g == aVar.f7829d) {
                    dVar.c(aVar.f7828c, this.f7832b, aVar.f7830e);
                }
            }
        }

        a(List list, List list2, int i4, Runnable runnable) {
            this.f7827b = list;
            this.f7828c = list2;
            this.f7829d = i4;
            this.f7830e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f7822c.execute(new b(h.b(new C0066a())));
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(List list, List list2);
    }

    /* loaded from: classes.dex */
    private static class c implements Executor {

        /* renamed from: b, reason: collision with root package name */
        final Handler f7834b = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f7834b.post(runnable);
        }
    }

    public d(n nVar, androidx.recyclerview.widget.c cVar) {
        this.a = nVar;
        this.f7821b = cVar;
        if (cVar.c() != null) {
            this.f7822c = cVar.c();
        } else {
            this.f7822c = f7820h;
        }
    }

    private void d(List list, Runnable runnable) {
        Iterator it = this.f7823d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(list, this.f7825f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(b bVar) {
        this.f7823d.add(bVar);
    }

    public List b() {
        return this.f7825f;
    }

    void c(List list, h.e eVar, Runnable runnable) {
        List list2 = this.f7825f;
        this.f7824e = list;
        this.f7825f = Collections.unmodifiableList(list);
        eVar.b(this.a);
        d(list2, runnable);
    }

    public void e(List list) {
        f(list, null);
    }

    public void f(List list, Runnable runnable) {
        int i4 = this.f7826g + 1;
        this.f7826g = i4;
        List list2 = this.f7824e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List list3 = this.f7825f;
        if (list == null) {
            int size = list2.size();
            this.f7824e = null;
            this.f7825f = Collections.emptyList();
            this.a.onRemoved(0, size);
            d(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f7821b.a().execute(new a(list2, list, i4, runnable));
            return;
        }
        this.f7824e = list;
        this.f7825f = Collections.unmodifiableList(list);
        this.a.onInserted(0, list.size());
        d(list3, runnable);
    }
}
