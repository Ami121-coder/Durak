package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class g {
    private static final androidx.concurrent.futures.b a = androidx.concurrent.futures.b.j();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f7641b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static c f7642c = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {
        static PackageInfo a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        final int a;

        /* renamed from: b, reason: collision with root package name */
        final int f7643b;

        /* renamed from: c, reason: collision with root package name */
        final long f7644c;

        /* renamed from: d, reason: collision with root package name */
        final long f7645d;

        b(int i4, int i5, long j2, long j4) {
            this.a = i4;
            this.f7643b = i5;
            this.f7644c = j2;
            this.f7645d = j4;
        }

        static b a(File file) {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        void b(File file) {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.a);
                dataOutputStream.writeInt(this.f7643b);
                dataOutputStream.writeLong(this.f7644c);
                dataOutputStream.writeLong(this.f7645d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f7643b == bVar.f7643b && this.f7644c == bVar.f7644c && this.a == bVar.a && this.f7645d == bVar.f7645d;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f7643b), Long.valueOf(this.f7644c), Integer.valueOf(this.a), Long.valueOf(this.f7645d));
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        final int a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f7646b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f7647c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f7648d;

        c(int i4, boolean z4, boolean z5, boolean z6) {
            this.a = i4;
            this.f7647c = z5;
            this.f7646b = z4;
            this.f7648d = z6;
        }
    }

    private static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static c b(int i4, boolean z4, boolean z5, boolean z6) {
        c cVar = new c(i4, z4, z5, z6);
        f7642c = cVar;
        a.set(cVar);
        return f7642c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(20:23|(1:89)(1:27)|28|(1:88)(1:32)|33|34|35|(2:74|75)(1:37)|38|(8:45|(1:49)|(1:56)|57|(2:64|65)|61|62|63)|(1:71)(1:(1:73))|(1:49)|(3:51|54|56)|57|(1:59)|64|65|61|62|63) */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00fc, code lost:
    
        r5 = 196608;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00c8, code lost:
    
        r5 = 327680;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.profileinstaller.g.c c(android.content.Context r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.g.c(android.content.Context, boolean):androidx.profileinstaller.g$c");
    }
}
