package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class n {
    private final n0.b a;

    /* renamed from: b, reason: collision with root package name */
    private final char[] f5225b;

    /* renamed from: c, reason: collision with root package name */
    private final a f5226c = new a(1024);

    /* renamed from: d, reason: collision with root package name */
    private final Typeface f5227d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        private final SparseArray a;

        /* renamed from: b, reason: collision with root package name */
        private p f5228b;

        private a() {
            this(1);
        }

        a(int i4) {
            this.a = new SparseArray(i4);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(int i4) {
            SparseArray sparseArray = this.a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i4);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final p b() {
            return this.f5228b;
        }

        void c(p pVar, int i4, int i5) {
            a a = a(pVar.b(i4));
            if (a == null) {
                a = new a();
                this.a.put(pVar.b(i4), a);
            }
            if (i5 > i4) {
                a.c(pVar, i4 + 1, i5);
            } else {
                a.f5228b = pVar;
            }
        }
    }

    private n(Typeface typeface, n0.b bVar) {
        this.f5227d = typeface;
        this.a = bVar;
        this.f5225b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(n0.b bVar) {
        int k4 = bVar.k();
        for (int i4 = 0; i4 < k4; i4++) {
            p pVar = new p(this, i4);
            Character.toChars(pVar.f(), this.f5225b, i4 * 2);
            h(pVar);
        }
    }

    public static n b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            androidx.core.os.u.a("EmojiCompat.MetadataRepo.create");
            return new n(typeface, m.b(byteBuffer));
        } finally {
            androidx.core.os.u.b();
        }
    }

    public char[] c() {
        return this.f5225b;
    }

    public n0.b d() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.a.l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a f() {
        return this.f5226c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Typeface g() {
        return this.f5227d;
    }

    void h(p pVar) {
        d0.g.g(pVar, "emoji metadata cannot be null");
        d0.g.a(pVar.c() > 0, "invalid metadata codepoint length");
        this.f5226c.c(pVar, 0, pVar.c() - 1);
    }
}
