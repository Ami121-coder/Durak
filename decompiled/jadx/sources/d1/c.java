package d1;

import android.media.MediaCodec;
import y0.n0;

/* loaded from: classes.dex */
public final class c {
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f8870b;

    /* renamed from: c, reason: collision with root package name */
    public int f8871c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f8872d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f8873e;

    /* renamed from: f, reason: collision with root package name */
    public int f8874f;

    /* renamed from: g, reason: collision with root package name */
    public int f8875g;

    /* renamed from: h, reason: collision with root package name */
    public int f8876h;

    /* renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f8877i;

    /* renamed from: j, reason: collision with root package name */
    private final b f8878j;

    /* loaded from: classes.dex */
    private static final class b {
        private final MediaCodec.CryptoInfo a;

        /* renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f8879b;

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.a = cryptoInfo;
            this.f8879b = d.a(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i4, int i5) {
            e.a(this.f8879b, i4, i5);
            f.a(this.a, this.f8879b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f8877i = cryptoInfo;
        this.f8878j = n0.a >= 24 ? new b(cryptoInfo) : null;
    }

    public MediaCodec.CryptoInfo a() {
        return this.f8877i;
    }

    public void b(int i4) {
        if (i4 == 0) {
            return;
        }
        if (this.f8872d == null) {
            int[] iArr = new int[1];
            this.f8872d = iArr;
            this.f8877i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f8872d;
        iArr2[0] = iArr2[0] + i4;
    }

    public void c(int i4, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i5, int i6, int i7) {
        this.f8874f = i4;
        this.f8872d = iArr;
        this.f8873e = iArr2;
        this.f8870b = bArr;
        this.a = bArr2;
        this.f8871c = i5;
        this.f8875g = i6;
        this.f8876h = i7;
        MediaCodec.CryptoInfo cryptoInfo = this.f8877i;
        cryptoInfo.numSubSamples = i4;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i5;
        if (n0.a >= 24) {
            ((b) y0.a.e(this.f8878j)).b(i6, i7);
        }
    }
}
