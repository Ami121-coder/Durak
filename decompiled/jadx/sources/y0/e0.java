package y0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;
import y0.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e0 implements j {

    /* renamed from: b, reason: collision with root package name */
    private static final List f14579b = new ArrayList(50);
    private final Handler a;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b implements j.a {
        private Message a;

        /* renamed from: b, reason: collision with root package name */
        private e0 f14580b;

        private b() {
        }

        private void b() {
            this.a = null;
            this.f14580b = null;
            e0.m(this);
        }

        @Override // y0.j.a
        public void a() {
            ((Message) y0.a.e(this.a)).sendToTarget();
            b();
        }

        public boolean c(Handler handler) {
            boolean sendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) y0.a.e(this.a));
            b();
            return sendMessageAtFrontOfQueue;
        }

        public b d(Message message, e0 e0Var) {
            this.a = message;
            this.f14580b = e0Var;
            return this;
        }
    }

    public e0(Handler handler) {
        this.a = handler;
    }

    private static b l() {
        b bVar;
        List list = f14579b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : (b) list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(b bVar) {
        List list = f14579b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // y0.j
    public j.a a(int i4) {
        return l().d(this.a.obtainMessage(i4), this);
    }

    @Override // y0.j
    public boolean b(int i4) {
        y0.a.a(i4 != 0);
        return this.a.hasMessages(i4);
    }

    @Override // y0.j
    public j.a c(int i4, Object obj) {
        return l().d(this.a.obtainMessage(i4, obj), this);
    }

    @Override // y0.j
    public void d(Object obj) {
        this.a.removeCallbacksAndMessages(obj);
    }

    @Override // y0.j
    public j.a e(int i4, int i5, int i6) {
        return l().d(this.a.obtainMessage(i4, i5, i6), this);
    }

    @Override // y0.j
    public boolean f(Runnable runnable) {
        return this.a.post(runnable);
    }

    @Override // y0.j
    public boolean g(j.a aVar) {
        return ((b) aVar).c(this.a);
    }

    @Override // y0.j
    public Looper getLooper() {
        return this.a.getLooper();
    }

    @Override // y0.j
    public boolean h(int i4) {
        return this.a.sendEmptyMessage(i4);
    }

    @Override // y0.j
    public boolean i(int i4, long j2) {
        return this.a.sendEmptyMessageAtTime(i4, j2);
    }

    @Override // y0.j
    public void j(int i4) {
        y0.a.a(i4 != 0);
        this.a.removeMessages(i4);
    }
}
