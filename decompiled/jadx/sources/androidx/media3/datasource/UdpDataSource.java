package androidx.media3.datasource;

import android.net.Uri;
import b1.h;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public final class UdpDataSource extends b1.a {

    /* renamed from: r, reason: collision with root package name */
    private final int f5934r;

    /* renamed from: s, reason: collision with root package name */
    private final byte[] f5935s;

    /* renamed from: t, reason: collision with root package name */
    private final DatagramPacket f5936t;

    /* renamed from: u, reason: collision with root package name */
    private Uri f5937u;

    /* renamed from: v, reason: collision with root package name */
    private DatagramSocket f5938v;

    /* renamed from: w, reason: collision with root package name */
    private MulticastSocket f5939w;

    /* renamed from: x, reason: collision with root package name */
    private InetAddress f5940x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f5941y;

    /* renamed from: z, reason: collision with root package name */
    private int f5942z;

    /* loaded from: classes.dex */
    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th, int i4) {
            super(th, i4);
        }
    }

    public UdpDataSource() {
        this(2000);
    }

    public UdpDataSource(int i4) {
        this(i4, 8000);
    }

    public UdpDataSource(int i4, int i5) {
        super(true);
        this.f5934r = i5;
        byte[] bArr = new byte[i4];
        this.f5935s = bArr;
        this.f5936t = new DatagramPacket(bArr, 0, i4);
    }

    public void close() {
        this.f5937u = null;
        MulticastSocket multicastSocket = this.f5939w;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) y0.a.e(this.f5940x));
            } catch (IOException unused) {
            }
            this.f5939w = null;
        }
        DatagramSocket datagramSocket = this.f5938v;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f5938v = null;
        }
        this.f5940x = null;
        this.f5942z = 0;
        if (this.f5941y) {
            this.f5941y = false;
            transferEnded();
        }
    }

    public Uri getUri() {
        return this.f5937u;
    }

    public long open(h hVar) {
        Uri uri = hVar.a;
        this.f5937u = uri;
        String str = (String) y0.a.e(uri.getHost());
        int port = this.f5937u.getPort();
        transferInitializing(hVar);
        try {
            this.f5940x = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f5940x, port);
            if (this.f5940x.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f5939w = multicastSocket;
                multicastSocket.joinGroup(this.f5940x);
                this.f5938v = this.f5939w;
            } else {
                this.f5938v = new DatagramSocket(inetSocketAddress);
            }
            this.f5938v.setSoTimeout(this.f5934r);
            this.f5941y = true;
            transferStarted(hVar);
            return -1L;
        } catch (IOException e4) {
            throw new UdpDataSourceException(e4, 2001);
        } catch (SecurityException e5) {
            throw new UdpDataSourceException(e5, 2006);
        }
    }

    public int read(byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        if (this.f5942z == 0) {
            try {
                ((DatagramSocket) y0.a.e(this.f5938v)).receive(this.f5936t);
                int length = this.f5936t.getLength();
                this.f5942z = length;
                bytesTransferred(length);
            } catch (SocketTimeoutException e4) {
                throw new UdpDataSourceException(e4, 2002);
            } catch (IOException e5) {
                throw new UdpDataSourceException(e5, 2001);
            }
        }
        int length2 = this.f5936t.getLength();
        int i6 = this.f5942z;
        int min = Math.min(i6, i5);
        System.arraycopy(this.f5935s, length2 - i6, bArr, i4, min);
        this.f5942z -= min;
        return min;
    }
}
