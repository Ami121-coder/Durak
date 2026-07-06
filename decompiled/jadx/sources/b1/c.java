package b1;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import com.google.common.base.Charsets;
import java.net.URLDecoder;
import y0.a;
import y0.n0;

/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: r, reason: collision with root package name */
    private h f8675r;

    /* renamed from: s, reason: collision with root package name */
    private byte[] f8676s;

    /* renamed from: t, reason: collision with root package name */
    private int f8677t;

    /* renamed from: u, reason: collision with root package name */
    private int f8678u;

    public c() {
        super(false);
    }

    public void close() {
        if (this.f8676s != null) {
            this.f8676s = null;
            transferEnded();
        }
        this.f8675r = null;
    }

    public Uri getUri() {
        h hVar = this.f8675r;
        if (hVar != null) {
            return hVar.a;
        }
        return null;
    }

    public long open(h hVar) {
        transferInitializing(hVar);
        this.f8675r = hVar;
        Uri normalizeScheme = hVar.a.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        a.b("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] Z0 = n0.Z0(normalizeScheme.getSchemeSpecificPart(), ",");
        if (Z0.length != 2) {
            throw ParserException.b("Unexpected URI format: " + normalizeScheme, null);
        }
        String str = Z0[1];
        if (Z0[0].contains(";base64")) {
            try {
                this.f8676s = Base64.decode(str, 0);
            } catch (IllegalArgumentException e4) {
                throw ParserException.b("Error while parsing Base64 encoded string: " + str, e4);
            }
        } else {
            this.f8676s = n0.o0(URLDecoder.decode(str, Charsets.US_ASCII.name()));
        }
        long j2 = hVar.f8690g;
        byte[] bArr = this.f8676s;
        if (j2 > bArr.length) {
            this.f8676s = null;
            throw new DataSourceException(2008);
        }
        int i4 = (int) j2;
        this.f8677t = i4;
        int length = bArr.length - i4;
        this.f8678u = length;
        long j4 = hVar.f8691h;
        if (j4 != -1) {
            this.f8678u = (int) Math.min(length, j4);
        }
        transferStarted(hVar);
        long j5 = hVar.f8691h;
        return j5 != -1 ? j5 : this.f8678u;
    }

    public int read(byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        int i6 = this.f8678u;
        if (i6 == 0) {
            return -1;
        }
        int min = Math.min(i5, i6);
        System.arraycopy(n0.h(this.f8676s), this.f8677t, bArr, i4, min);
        this.f8677t += min;
        this.f8678u -= min;
        bytesTransferred(min);
        return min;
    }
}
