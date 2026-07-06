package androidx.media3.exoplayer.upstream;

import java.io.IOException;
import n1.i;
import n1.j;

/* loaded from: classes.dex */
public interface b {

    /* loaded from: classes.dex */
    public static final class a {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f7132b;

        /* renamed from: c, reason: collision with root package name */
        public final int f7133c;

        /* renamed from: d, reason: collision with root package name */
        public final int f7134d;

        public a(int i4, int i5, int i6, int i7) {
            this.a = i4;
            this.f7132b = i5;
            this.f7133c = i6;
            this.f7134d = i7;
        }

        public boolean a(int i4) {
            if (i4 == 1) {
                if (this.a - this.f7132b <= 1) {
                    return false;
                }
            } else if (this.f7133c - this.f7134d <= 1) {
                return false;
            }
            return true;
        }
    }

    /* renamed from: androidx.media3.exoplayer.upstream.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0060b {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final long f7135b;

        public C0060b(int i4, long j2) {
            y0.a.a(j2 >= 0);
            this.a = i4;
            this.f7135b = j2;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        public final i a;

        /* renamed from: b, reason: collision with root package name */
        public final j f7136b;

        /* renamed from: c, reason: collision with root package name */
        public final IOException f7137c;

        /* renamed from: d, reason: collision with root package name */
        public final int f7138d;

        public c(i iVar, j jVar, IOException iOException, int i4) {
            this.a = iVar;
            this.f7136b = jVar;
            this.f7137c = iOException;
            this.f7138d = i4;
        }
    }

    long a(c cVar);

    int b(int i4);

    void c(long j2);

    C0060b d(a aVar, c cVar);
}
