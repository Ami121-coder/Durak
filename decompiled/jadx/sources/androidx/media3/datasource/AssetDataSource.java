package androidx.media3.datasource;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import b1.h;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import y0.n0;

/* loaded from: classes.dex */
public final class AssetDataSource extends b1.a {

    /* renamed from: r, reason: collision with root package name */
    private final AssetManager f5913r;

    /* renamed from: s, reason: collision with root package name */
    private Uri f5914s;

    /* renamed from: t, reason: collision with root package name */
    private InputStream f5915t;

    /* renamed from: u, reason: collision with root package name */
    private long f5916u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f5917v;

    /* loaded from: classes.dex */
    public static final class AssetDataSourceException extends DataSourceException {
        public AssetDataSourceException(Throwable th, int i4) {
            super(th, i4);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f5913r = context.getAssets();
    }

    public void close() {
        this.f5914s = null;
        try {
            try {
                InputStream inputStream = this.f5915t;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e4) {
                throw new AssetDataSourceException(e4, 2000);
            }
        } finally {
            this.f5915t = null;
            if (this.f5917v) {
                this.f5917v = false;
                transferEnded();
            }
        }
    }

    public Uri getUri() {
        return this.f5914s;
    }

    public long open(h hVar) {
        try {
            Uri uri = hVar.a;
            this.f5914s = uri;
            String str = (String) y0.a.e(uri.getPath());
            if (str.startsWith("/android_asset/")) {
                str = str.substring(15);
            } else if (str.startsWith("/")) {
                str = str.substring(1);
            }
            transferInitializing(hVar);
            InputStream open = this.f5913r.open(str, 1);
            this.f5915t = open;
            if (open.skip(hVar.f8690g) < hVar.f8690g) {
                throw new AssetDataSourceException(null, 2008);
            }
            long j2 = hVar.f8691h;
            if (j2 != -1) {
                this.f5916u = j2;
            } else {
                long available = this.f5915t.available();
                this.f5916u = available;
                if (available == 2147483647L) {
                    this.f5916u = -1L;
                }
            }
            this.f5917v = true;
            transferStarted(hVar);
            return this.f5916u;
        } catch (AssetDataSourceException e4) {
            throw e4;
        } catch (IOException e5) {
            throw new AssetDataSourceException(e5, e5 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    public int read(byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        long j2 = this.f5916u;
        if (j2 == 0) {
            return -1;
        }
        if (j2 != -1) {
            try {
                i5 = (int) Math.min(j2, i5);
            } catch (IOException e4) {
                throw new AssetDataSourceException(e4, 2000);
            }
        }
        int read = ((InputStream) n0.h(this.f5915t)).read(bArr, i4, i5);
        if (read == -1) {
            return -1;
        }
        long j4 = this.f5916u;
        if (j4 != -1) {
            this.f5916u = j4 - read;
        }
        bytesTransferred(read);
        return read;
    }
}
