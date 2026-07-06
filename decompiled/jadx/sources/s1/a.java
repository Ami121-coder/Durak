package s1;

import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.Loader;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: c, reason: collision with root package name */
    private static boolean f13552c;

    /* renamed from: d, reason: collision with root package name */
    private static long f13553d;

    /* renamed from: e, reason: collision with root package name */
    private static String f13554e = "time.android.com";
    private static final Object a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f13551b = new Object();

    /* loaded from: classes.dex */
    public interface b {
        void a(IOException iOException);

        void b();
    }

    /* loaded from: classes.dex */
    private static final class c implements Loader.b {

        /* renamed from: b, reason: collision with root package name */
        private final b f13555b;

        public c(b bVar) {
            this.f13555b = bVar;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        public Loader.c f(Loader.e eVar, long j2, long j4, IOException iOException, int i4) {
            b bVar = this.f13555b;
            if (bVar != null) {
                bVar.a(iOException);
            }
            return Loader.f7116f;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        public void k(Loader.e eVar, long j2, long j4) {
            if (this.f13555b != null) {
                if (a.k()) {
                    this.f13555b.b();
                } else {
                    this.f13555b.a(new IOException(new ConcurrentModificationException()));
                }
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        public void l(Loader.e eVar, long j2, long j4, boolean z4) {
        }
    }

    /* loaded from: classes.dex */
    private static final class d implements Loader.e {
        private d() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void b() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void load() {
            synchronized (a.a) {
                synchronized (a.f13551b) {
                    if (a.f13552c) {
                        return;
                    }
                    long e4 = a.e();
                    synchronized (a.f13551b) {
                        long unused = a.f13553d = e4;
                        boolean unused2 = a.f13552c = true;
                    }
                }
            }
        }
    }

    static /* synthetic */ long e() {
        return l();
    }

    private static void g(byte b2, byte b5, int i4, long j2) {
        if (b2 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b5 != 4 && b5 != 5) {
            throw new IOException("SNTP: Untrusted mode: " + ((int) b5));
        }
        if (i4 != 0 && i4 <= 15) {
            if (j2 == 0) {
                throw new IOException("SNTP: Zero transmitTime");
            }
        } else {
            throw new IOException("SNTP: Untrusted stratum: " + i4);
        }
    }

    public static long h() {
        long j2;
        synchronized (f13551b) {
            try {
                j2 = f13552c ? f13553d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j2;
    }

    public static String i() {
        String str;
        synchronized (f13551b) {
            str = f13554e;
        }
        return str;
    }

    public static void j(Loader loader, b bVar) {
        if (k()) {
            if (bVar != null) {
                bVar.b();
            }
        } else {
            if (loader == null) {
                loader = new Loader("SntpClient");
            }
            loader.n(new d(), new c(bVar), 1);
        }
    }

    public static boolean k() {
        boolean z4;
        synchronized (f13551b) {
            z4 = f13552c;
        }
        return z4;
    }

    private static long l() {
        InetAddress byName = InetAddress.getByName(i());
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = 27;
            long currentTimeMillis = System.currentTimeMillis();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            o(bArr, 40, currentTimeMillis);
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j2 = currentTimeMillis + (elapsedRealtime2 - elapsedRealtime);
            byte b2 = bArr[0];
            int i4 = bArr[1] & 255;
            long n4 = n(bArr, 24);
            long n5 = n(bArr, 32);
            long n6 = n(bArr, 40);
            g((byte) ((b2 >> 6) & 3), (byte) (b2 & 7), i4, n6);
            long j4 = (j2 + (((n5 - n4) + (n6 - j2)) / 2)) - elapsedRealtime2;
            datagramSocket.close();
            return j4;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static long m(byte[] bArr, int i4) {
        int i5 = bArr[i4];
        int i6 = bArr[i4 + 1];
        int i7 = bArr[i4 + 2];
        int i8 = bArr[i4 + 3];
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        if ((i6 & 128) == 128) {
            i6 = (i6 & 127) + 128;
        }
        if ((i7 & 128) == 128) {
            i7 = (i7 & 127) + 128;
        }
        if ((i8 & 128) == 128) {
            i8 = (i8 & 127) + 128;
        }
        return (i5 << 24) + (i6 << 16) + (i7 << 8) + i8;
    }

    private static long n(byte[] bArr, int i4) {
        long m4 = m(bArr, i4);
        long m5 = m(bArr, i4 + 4);
        if (m4 == 0 && m5 == 0) {
            return 0L;
        }
        return ((m4 - 2208988800L) * 1000) + ((m5 * 1000) / 4294967296L);
    }

    private static void o(byte[] bArr, int i4, long j2) {
        if (j2 == 0) {
            Arrays.fill(bArr, i4, i4 + 8, (byte) 0);
            return;
        }
        long j4 = j2 / 1000;
        long j5 = j2 - (j4 * 1000);
        bArr[i4] = (byte) (r2 >> 24);
        bArr[i4 + 1] = (byte) (r2 >> 16);
        bArr[i4 + 2] = (byte) (r2 >> 8);
        bArr[i4 + 3] = (byte) (j4 + 2208988800L);
        long j6 = (j5 * 4294967296L) / 1000;
        bArr[i4 + 4] = (byte) (j6 >> 24);
        bArr[i4 + 5] = (byte) (j6 >> 16);
        bArr[i4 + 6] = (byte) (j6 >> 8);
        bArr[i4 + 7] = (byte) (Math.random() * 255.0d);
    }
}
