package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public class f {

    /* renamed from: o, reason: collision with root package name */
    private static final Object f5163o = new Object();

    /* renamed from: p, reason: collision with root package name */
    private static final Object f5164p = new Object();

    /* renamed from: q, reason: collision with root package name */
    private static volatile f f5165q;

    /* renamed from: b, reason: collision with root package name */
    private final Set f5166b;

    /* renamed from: e, reason: collision with root package name */
    private final b f5169e;

    /* renamed from: f, reason: collision with root package name */
    final h f5170f;

    /* renamed from: g, reason: collision with root package name */
    private final j f5171g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f5172h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f5173i;

    /* renamed from: j, reason: collision with root package name */
    final int[] f5174j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f5175k;

    /* renamed from: l, reason: collision with root package name */
    private final int f5176l;

    /* renamed from: m, reason: collision with root package name */
    private final int f5177m;

    /* renamed from: n, reason: collision with root package name */
    private final e f5178n;
    private final ReadWriteLock a = new ReentrantReadWriteLock();

    /* renamed from: c, reason: collision with root package name */
    private volatile int f5167c = 3;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f5168d = new Handler(Looper.getMainLooper());

    /* loaded from: classes.dex */
    private static final class a extends b {

        /* renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.i f5179b;

        /* renamed from: c, reason: collision with root package name */
        private volatile n f5180c;

        /* renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0033a extends i {
            C0033a() {
            }

            @Override // androidx.emoji2.text.f.i
            public void a(Throwable th) {
                a.this.a.n(th);
            }

            @Override // androidx.emoji2.text.f.i
            public void b(n nVar) {
                a.this.d(nVar);
            }
        }

        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.emoji2.text.f.b
        void a() {
            try {
                this.a.f5170f.a(new C0033a());
            } catch (Throwable th) {
                this.a.n(th);
            }
        }

        @Override // androidx.emoji2.text.f.b
        CharSequence b(CharSequence charSequence, int i4, int i5, int i6, boolean z4) {
            return this.f5179b.h(charSequence, i4, i5, i6, z4);
        }

        @Override // androidx.emoji2.text.f.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f5180c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.a.f5172h);
        }

        void d(n nVar) {
            if (nVar == null) {
                this.a.n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f5180c = nVar;
            n nVar2 = this.f5180c;
            j jVar = this.a.f5171g;
            e eVar = this.a.f5178n;
            f fVar = this.a;
            this.f5179b = new androidx.emoji2.text.i(nVar2, jVar, eVar, fVar.f5173i, fVar.f5174j, androidx.emoji2.text.h.a());
            this.a.o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        final f a;

        b(f fVar) {
            this.a = fVar;
        }

        abstract void a();

        abstract CharSequence b(CharSequence charSequence, int i4, int i5, int i6, boolean z4);

        abstract void c(EditorInfo editorInfo);
    }

    /* loaded from: classes.dex */
    public static abstract class c {
        final h a;

        /* renamed from: b, reason: collision with root package name */
        j f5181b;

        /* renamed from: c, reason: collision with root package name */
        boolean f5182c;

        /* renamed from: d, reason: collision with root package name */
        boolean f5183d;

        /* renamed from: e, reason: collision with root package name */
        int[] f5184e;

        /* renamed from: f, reason: collision with root package name */
        Set f5185f;

        /* renamed from: g, reason: collision with root package name */
        boolean f5186g;

        /* renamed from: h, reason: collision with root package name */
        int f5187h = -16711936;

        /* renamed from: i, reason: collision with root package name */
        int f5188i = 0;

        /* renamed from: j, reason: collision with root package name */
        e f5189j = new androidx.emoji2.text.e();

        /* JADX INFO: Access modifiers changed from: protected */
        public c(h hVar) {
            d0.g.g(hVar, "metadataLoader cannot be null.");
            this.a = hVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final h a() {
            return this.a;
        }

        public c b(int i4) {
            this.f5188i = i4;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class d implements j {
        @Override // androidx.emoji2.text.f.j
        public androidx.emoji2.text.j a(p pVar) {
            return new q(pVar);
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        boolean a(CharSequence charSequence, int i4, int i5, int i6);
    }

    /* renamed from: androidx.emoji2.text.f$f, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0034f {
        public void a(Throwable th) {
        }

        public void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final List f5190b;

        /* renamed from: c, reason: collision with root package name */
        private final Throwable f5191c;

        /* renamed from: d, reason: collision with root package name */
        private final int f5192d;

        g(AbstractC0034f abstractC0034f, int i4) {
            this(Arrays.asList((AbstractC0034f) d0.g.g(abstractC0034f, "initCallback cannot be null")), i4, null);
        }

        g(Collection collection, int i4) {
            this(collection, i4, null);
        }

        g(Collection collection, int i4, Throwable th) {
            d0.g.g(collection, "initCallbacks cannot be null");
            this.f5190b = new ArrayList(collection);
            this.f5192d = i4;
            this.f5191c = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f5190b.size();
            int i4 = 0;
            if (this.f5192d != 1) {
                while (i4 < size) {
                    ((AbstractC0034f) this.f5190b.get(i4)).a(this.f5191c);
                    i4++;
                }
            } else {
                while (i4 < size) {
                    ((AbstractC0034f) this.f5190b.get(i4)).b();
                    i4++;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface h {
        void a(i iVar);
    }

    /* loaded from: classes.dex */
    public static abstract class i {
        public abstract void a(Throwable th);

        public abstract void b(n nVar);
    }

    /* loaded from: classes.dex */
    public interface j {
        androidx.emoji2.text.j a(p pVar);
    }

    private f(c cVar) {
        this.f5172h = cVar.f5182c;
        this.f5173i = cVar.f5183d;
        this.f5174j = cVar.f5184e;
        this.f5175k = cVar.f5186g;
        this.f5176l = cVar.f5187h;
        this.f5170f = cVar.a;
        this.f5177m = cVar.f5188i;
        this.f5178n = cVar.f5189j;
        androidx.collection.b bVar = new androidx.collection.b();
        this.f5166b = bVar;
        j jVar = cVar.f5181b;
        this.f5171g = jVar == null ? new d() : jVar;
        Set set = cVar.f5185f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f5185f);
        }
        this.f5169e = new a(this);
        m();
    }

    public static f c() {
        f fVar;
        synchronized (f5163o) {
            fVar = f5165q;
            d0.g.h(fVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return fVar;
    }

    public static boolean f(InputConnection inputConnection, Editable editable, int i4, int i5, boolean z4) {
        return androidx.emoji2.text.i.b(inputConnection, editable, i4, i5, z4);
    }

    public static boolean g(Editable editable, int i4, KeyEvent keyEvent) {
        return androidx.emoji2.text.i.c(editable, i4, keyEvent);
    }

    public static f h(c cVar) {
        f fVar = f5165q;
        if (fVar == null) {
            synchronized (f5163o) {
                try {
                    fVar = f5165q;
                    if (fVar == null) {
                        fVar = new f(cVar);
                        f5165q = fVar;
                    }
                } finally {
                }
            }
        }
        return fVar;
    }

    public static boolean i() {
        return f5165q != null;
    }

    private boolean k() {
        return e() == 1;
    }

    private void m() {
        this.a.writeLock().lock();
        try {
            if (this.f5177m == 0) {
                this.f5167c = 0;
            }
            this.a.writeLock().unlock();
            if (e() == 0) {
                this.f5169e.a();
            }
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public int d() {
        return this.f5176l;
    }

    public int e() {
        this.a.readLock().lock();
        try {
            return this.f5167c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public boolean j() {
        return this.f5175k;
    }

    public void l() {
        d0.g.h(this.f5177m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (k()) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.f5167c == 0) {
                return;
            }
            this.f5167c = 0;
            this.a.writeLock().unlock();
            this.f5169e.a();
        } finally {
            this.a.writeLock().unlock();
        }
    }

    void n(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.f5167c = 2;
            arrayList.addAll(this.f5166b);
            this.f5166b.clear();
            this.a.writeLock().unlock();
            this.f5168d.post(new g(arrayList, this.f5167c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    void o() {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.f5167c = 1;
            arrayList.addAll(this.f5166b);
            this.f5166b.clear();
            this.a.writeLock().unlock();
            this.f5168d.post(new g(arrayList, this.f5167c));
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence p(CharSequence charSequence) {
        return q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence q(CharSequence charSequence, int i4, int i5) {
        return r(charSequence, i4, i5, Integer.MAX_VALUE);
    }

    public CharSequence r(CharSequence charSequence, int i4, int i5, int i6) {
        return s(charSequence, i4, i5, i6, 0);
    }

    public CharSequence s(CharSequence charSequence, int i4, int i5, int i6, int i7) {
        boolean z4;
        d0.g.h(k(), "Not initialized yet");
        d0.g.d(i4, "start cannot be negative");
        d0.g.d(i5, "end cannot be negative");
        d0.g.d(i6, "maxEmojiCount cannot be negative");
        d0.g.a(i4 <= i5, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        d0.g.a(i4 <= charSequence.length(), "start should be < than charSequence length");
        d0.g.a(i5 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i4 == i5) {
            return charSequence;
        }
        if (i7 != 1) {
            z4 = i7 != 2 ? this.f5172h : false;
        } else {
            z4 = true;
        }
        return this.f5169e.b(charSequence, i4, i5, i6, z4);
    }

    public void t(AbstractC0034f abstractC0034f) {
        d0.g.g(abstractC0034f, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.f5167c != 1 && this.f5167c != 2) {
                this.f5166b.add(abstractC0034f);
                this.a.writeLock().unlock();
            }
            this.f5168d.post(new g(abstractC0034f, this.f5167c));
            this.a.writeLock().unlock();
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public void u(AbstractC0034f abstractC0034f) {
        d0.g.g(abstractC0034f, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            this.f5166b.remove(abstractC0034f);
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public void v(EditorInfo editorInfo) {
        if (!k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f5169e.c(editorInfo);
    }
}
