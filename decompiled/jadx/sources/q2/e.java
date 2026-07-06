package q2;

import d1.h;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p2.k;
import p2.l;
import p2.o;
import p2.p;
import q2.e;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class e implements l {
    private final ArrayDeque a = new ArrayDeque();

    /* renamed from: b, reason: collision with root package name */
    private final ArrayDeque f13314b;

    /* renamed from: c, reason: collision with root package name */
    private final PriorityQueue f13315c;

    /* renamed from: d, reason: collision with root package name */
    private b f13316d;

    /* renamed from: e, reason: collision with root package name */
    private long f13317e;

    /* renamed from: f, reason: collision with root package name */
    private long f13318f;

    /* renamed from: g, reason: collision with root package name */
    private long f13319g;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b extends o implements Comparable {

        /* renamed from: l, reason: collision with root package name */
        private long f13320l;

        private b() {
        }

        @Override // java.lang.Comparable
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (j() != bVar.j()) {
                return j() ? 1 : -1;
            }
            long j2 = this.f6055g - bVar.f6055g;
            if (j2 == 0) {
                j2 = this.f13320l - bVar.f13320l;
                if (j2 == 0) {
                    return 0;
                }
            }
            return j2 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c extends p {

        /* renamed from: h, reason: collision with root package name */
        private h.a f13321h;

        public c(h.a aVar) {
            this.f13321h = aVar;
        }

        @Override // d1.h
        public final void o() {
            this.f13321h.a(this);
        }
    }

    public e() {
        for (int i4 = 0; i4 < 10; i4++) {
            this.a.add(new b());
        }
        this.f13314b = new ArrayDeque();
        for (int i5 = 0; i5 < 2; i5++) {
            this.f13314b.add(new c(new h.a() { // from class: q2.d
                @Override // d1.h.a
                public final void a(h hVar) {
                    e.this.p((e.c) hVar);
                }
            }));
        }
        this.f13315c = new PriorityQueue();
        this.f13319g = -9223372036854775807L;
    }

    private void o(b bVar) {
        bVar.g();
        this.a.add(bVar);
    }

    @Override // p2.l
    public void b(long j2) {
        this.f13317e = j2;
    }

    @Override // d1.g
    public final void d(long j2) {
        this.f13319g = j2;
    }

    @Override // d1.g
    public void flush() {
        this.f13318f = 0L;
        this.f13317e = 0L;
        while (!this.f13315c.isEmpty()) {
            o((b) n0.h((b) this.f13315c.poll()));
        }
        b bVar = this.f13316d;
        if (bVar != null) {
            o(bVar);
            this.f13316d = null;
        }
    }

    protected abstract k g();

    protected abstract void h(o oVar);

    @Override // d1.g
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public o e() {
        y0.a.g(this.f13316d == null);
        if (this.a.isEmpty()) {
            return null;
        }
        b bVar = (b) this.a.pollFirst();
        this.f13316d = bVar;
        return bVar;
    }

    @Override // d1.g
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public p a() {
        if (this.f13314b.isEmpty()) {
            return null;
        }
        while (!this.f13315c.isEmpty() && ((b) n0.h((b) this.f13315c.peek())).f6055g <= this.f13317e) {
            b bVar = (b) n0.h((b) this.f13315c.poll());
            if (bVar.j()) {
                p pVar = (p) n0.h((p) this.f13314b.pollFirst());
                pVar.f(4);
                o(bVar);
                return pVar;
            }
            h(bVar);
            if (m()) {
                k g4 = g();
                p pVar2 = (p) n0.h((p) this.f13314b.pollFirst());
                pVar2.p(bVar.f6055g, g4, Long.MAX_VALUE);
                o(bVar);
                return pVar2;
            }
            o(bVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final p k() {
        return (p) this.f13314b.pollFirst();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final long l() {
        return this.f13317e;
    }

    protected abstract boolean m();

    @Override // d1.g
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void c(o oVar) {
        y0.a.a(oVar == this.f13316d);
        b bVar = (b) oVar;
        long j2 = this.f13319g;
        if (j2 == -9223372036854775807L || bVar.f6055g >= j2) {
            long j4 = this.f13318f;
            this.f13318f = 1 + j4;
            bVar.f13320l = j4;
            this.f13315c.add(bVar);
        } else {
            o(bVar);
        }
        this.f13316d = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(p pVar) {
        pVar.g();
        this.f13314b.add(pVar);
    }

    @Override // d1.g
    public void release() {
    }
}
