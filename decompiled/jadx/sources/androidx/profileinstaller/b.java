package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.e;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class b {
    private final AssetManager a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f7621b;

    /* renamed from: c, reason: collision with root package name */
    private final e.c f7622c;

    /* renamed from: e, reason: collision with root package name */
    private final File f7624e;

    /* renamed from: f, reason: collision with root package name */
    private final String f7625f;

    /* renamed from: g, reason: collision with root package name */
    private final String f7626g;

    /* renamed from: h, reason: collision with root package name */
    private final String f7627h;

    /* renamed from: j, reason: collision with root package name */
    private c[] f7629j;

    /* renamed from: k, reason: collision with root package name */
    private byte[] f7630k;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7628i = false;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f7623d = d();

    public b(AssetManager assetManager, Executor executor, e.c cVar, String str, String str2, String str3, File file) {
        this.a = assetManager;
        this.f7621b = executor;
        this.f7622c = cVar;
        this.f7625f = str;
        this.f7626g = str2;
        this.f7627h = str3;
        this.f7624e = file;
    }

    private b b(c[] cVarArr, byte[] bArr) {
        InputStream h4;
        try {
            h4 = h(this.a, this.f7627h);
        } catch (FileNotFoundException e4) {
            this.f7622c.a(9, e4);
        } catch (IOException e5) {
            this.f7622c.a(7, e5);
        } catch (IllegalStateException e6) {
            this.f7629j = null;
            this.f7622c.a(8, e6);
        }
        if (h4 == null) {
            if (h4 != null) {
                h4.close();
            }
            return null;
        }
        try {
            this.f7629j = f.r(h4, f.p(h4, f.f7640b), bArr, cVarArr);
            h4.close();
            return this;
        } catch (Throwable th) {
            try {
                h4.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void c() {
        if (!this.f7628i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 24) {
            return null;
        }
        if (i4 >= 31) {
            return h.a;
        }
        switch (i4) {
            case 24:
            case 25:
                return h.f7652e;
            case 26:
                return h.f7651d;
            case 27:
                return h.f7650c;
            case 28:
            case 29:
            case 30:
                return h.f7649b;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return h(assetManager, this.f7626g);
        } catch (FileNotFoundException e4) {
            this.f7622c.a(6, e4);
            return null;
        } catch (IOException e5) {
            this.f7622c.a(7, e5);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(int i4, Object obj) {
        this.f7622c.a(i4, obj);
    }

    private InputStream h(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e4) {
            String message = e4.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f7622c.b(5, null);
            }
            return null;
        }
    }

    private c[] j(InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        c[] x4 = f.x(inputStream, f.p(inputStream, f.a), this.f7625f);
                        try {
                            inputStream.close();
                            return x4;
                        } catch (IOException e4) {
                            this.f7622c.a(7, e4);
                            return x4;
                        }
                    } catch (IOException e5) {
                        this.f7622c.a(7, e5);
                        return null;
                    }
                } catch (IllegalStateException e6) {
                    this.f7622c.a(8, e6);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e7) {
                this.f7622c.a(7, e7);
                inputStream.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e8) {
                this.f7622c.a(7, e8);
            }
            throw th;
        }
    }

    private static boolean k() {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 24) {
            return false;
        }
        return i4 >= 31 || i4 == 24 || i4 == 25;
    }

    private void l(int i4, Object obj) {
        this.f7621b.execute(new d3.b(this, i4, obj));
    }

    public boolean e() {
        if (this.f7623d == null) {
            l(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f7624e.exists()) {
            try {
                if (!this.f7624e.createNewFile()) {
                    l(4, null);
                    return false;
                }
            } catch (IOException unused) {
                l(4, null);
                return false;
            }
        } else if (!this.f7624e.canWrite()) {
            l(4, null);
            return false;
        }
        this.f7628i = true;
        return true;
    }

    public b i() {
        b b2;
        c();
        if (this.f7623d == null) {
            return this;
        }
        InputStream f4 = f(this.a);
        if (f4 != null) {
            this.f7629j = j(f4);
        }
        c[] cVarArr = this.f7629j;
        return (cVarArr == null || !k() || (b2 = b(cVarArr, this.f7623d)) == null) ? this : b2;
    }

    public b m() {
        ByteArrayOutputStream byteArrayOutputStream;
        c[] cVarArr = this.f7629j;
        byte[] bArr = this.f7623d;
        if (cVarArr != null && bArr != null) {
            c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    f.F(byteArrayOutputStream, bArr);
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e4) {
                this.f7622c.a(7, e4);
            } catch (IllegalStateException e5) {
                this.f7622c.a(8, e5);
            }
            if (!f.C(byteArrayOutputStream, bArr, cVarArr)) {
                this.f7622c.a(5, null);
                this.f7629j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f7630k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f7629j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean n() {
        byte[] bArr = this.f7630k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f7624e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock tryLock = channel.tryLock();
                            try {
                                d.l(byteArrayInputStream, fileOutputStream, tryLock);
                                l(1, null);
                                if (tryLock != null) {
                                    tryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                return true;
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (FileNotFoundException e4) {
                l(6, e4);
                return false;
            } catch (IOException e5) {
                l(7, e5);
                return false;
            }
        } finally {
            this.f7630k = null;
            this.f7629j = null;
        }
    }
}
