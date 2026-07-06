package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.emoji2.text.f;
import androidx.emoji2.text.k;
import c0.h;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public class k extends f.c {

    /* renamed from: k, reason: collision with root package name */
    private static final a f5213k = new a();

    /* loaded from: classes.dex */
    public static class a {
        public Typeface a(Context context, h.b bVar) {
            return c0.h.a(context, null, new h.b[]{bVar});
        }

        public h.a b(Context context, c0.f fVar) {
            return c0.h.b(context, null, fVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b implements f.h {
        private final Context a;

        /* renamed from: b, reason: collision with root package name */
        private final c0.f f5214b;

        /* renamed from: c, reason: collision with root package name */
        private final a f5215c;

        /* renamed from: d, reason: collision with root package name */
        private final Object f5216d = new Object();

        /* renamed from: e, reason: collision with root package name */
        private Handler f5217e;

        /* renamed from: f, reason: collision with root package name */
        private Executor f5218f;

        /* renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f5219g;

        /* renamed from: h, reason: collision with root package name */
        f.i f5220h;

        /* renamed from: i, reason: collision with root package name */
        private ContentObserver f5221i;

        /* renamed from: j, reason: collision with root package name */
        private Runnable f5222j;

        b(Context context, c0.f fVar, a aVar) {
            d0.g.g(context, "Context cannot be null");
            d0.g.g(fVar, "FontRequest cannot be null");
            this.a = context.getApplicationContext();
            this.f5214b = fVar;
            this.f5215c = aVar;
        }

        private void b() {
            synchronized (this.f5216d) {
                try {
                    this.f5220h = null;
                    ContentObserver contentObserver = this.f5221i;
                    if (contentObserver != null) {
                        this.f5215c.c(this.a, contentObserver);
                        this.f5221i = null;
                    }
                    Handler handler = this.f5217e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f5222j);
                    }
                    this.f5217e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f5219g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f5218f = null;
                    this.f5219g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private h.b e() {
            try {
                h.a b2 = this.f5215c.b(this.a, this.f5214b);
                if (b2.c() == 0) {
                    h.b[] b5 = b2.b();
                    if (b5 == null || b5.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return b5[0];
                }
                throw new RuntimeException("fetchFonts failed (" + b2.c() + ")");
            } catch (PackageManager.NameNotFoundException e4) {
                throw new RuntimeException("provider not found", e4);
            }
        }

        @Override // androidx.emoji2.text.f.h
        public void a(f.i iVar) {
            d0.g.g(iVar, "LoaderCallback cannot be null");
            synchronized (this.f5216d) {
                this.f5220h = iVar;
            }
            d();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void c() {
            synchronized (this.f5216d) {
                try {
                    if (this.f5220h == null) {
                        return;
                    }
                    try {
                        h.b e4 = e();
                        int b2 = e4.b();
                        if (b2 == 2) {
                            synchronized (this.f5216d) {
                            }
                        }
                        if (b2 != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + b2 + ")");
                        }
                        try {
                            androidx.core.os.u.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface a = this.f5215c.a(this.a, e4);
                            ByteBuffer f4 = androidx.core.graphics.l.f(this.a, null, e4.d());
                            if (f4 == null || a == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            n b5 = n.b(a, f4);
                            androidx.core.os.u.b();
                            synchronized (this.f5216d) {
                                try {
                                    f.i iVar = this.f5220h;
                                    if (iVar != null) {
                                        iVar.b(b5);
                                    }
                                } finally {
                                }
                            }
                            b();
                        } catch (Throwable th) {
                            androidx.core.os.u.b();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (this.f5216d) {
                            try {
                                f.i iVar2 = this.f5220h;
                                if (iVar2 != null) {
                                    iVar2.a(th2);
                                }
                                b();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        void d() {
            synchronized (this.f5216d) {
                try {
                    if (this.f5220h == null) {
                        return;
                    }
                    if (this.f5218f == null) {
                        ThreadPoolExecutor b2 = c.b("emojiCompat");
                        this.f5219g = b2;
                        this.f5218f = b2;
                    }
                    this.f5218f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            k.b.this.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f5216d) {
                this.f5218f = executor;
            }
        }
    }

    public k(Context context, c0.f fVar) {
        super(new b(context, fVar, f5213k));
    }

    public k c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
