package androidx.media3.datasource;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.media3.datasource.a;
import b1.h;
import b1.n;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import y0.n0;

/* loaded from: classes.dex */
public final class FileDataSource extends b1.a {

    /* renamed from: r, reason: collision with root package name */
    private RandomAccessFile f5924r;

    /* renamed from: s, reason: collision with root package name */
    private Uri f5925s;

    /* renamed from: t, reason: collision with root package name */
    private long f5926t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f5927u;

    /* loaded from: classes.dex */
    public static class FileDataSourceException extends DataSourceException {
        public FileDataSourceException(String str, Throwable th, int i4) {
            super(str, th, i4);
        }

        public FileDataSourceException(Throwable th, int i4) {
            super(th, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static boolean b(Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements a.InterfaceC0050a {
        private n a;

        @Override // androidx.media3.datasource.a.InterfaceC0050a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FileDataSource createDataSource() {
            FileDataSource fileDataSource = new FileDataSource();
            n nVar = this.a;
            if (nVar != null) {
                fileDataSource.addTransferListener(nVar);
            }
            return fileDataSource;
        }
    }

    public FileDataSource() {
        super(false);
    }

    private static RandomAccessFile k(Uri uri) {
        try {
            return new RandomAccessFile((String) y0.a.e(uri.getPath()), "r");
        } catch (FileNotFoundException e4) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(e4, (n0.a < 21 || !a.b(e4.getCause())) ? 2005 : 2006);
            }
            throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e4, 1004);
        } catch (SecurityException e5) {
            throw new FileDataSourceException(e5, 2006);
        } catch (RuntimeException e6) {
            throw new FileDataSourceException(e6, 2000);
        }
    }

    public void close() {
        this.f5925s = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f5924r;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e4) {
                throw new FileDataSourceException(e4, 2000);
            }
        } finally {
            this.f5924r = null;
            if (this.f5927u) {
                this.f5927u = false;
                transferEnded();
            }
        }
    }

    public Uri getUri() {
        return this.f5925s;
    }

    public long open(h hVar) {
        Uri uri = hVar.a;
        this.f5925s = uri;
        transferInitializing(hVar);
        RandomAccessFile k4 = k(uri);
        this.f5924r = k4;
        try {
            k4.seek(hVar.f8690g);
            long j2 = hVar.f8691h;
            if (j2 == -1) {
                j2 = this.f5924r.length() - hVar.f8690g;
            }
            this.f5926t = j2;
            if (j2 < 0) {
                throw new FileDataSourceException(null, null, 2008);
            }
            this.f5927u = true;
            transferStarted(hVar);
            return this.f5926t;
        } catch (IOException e4) {
            throw new FileDataSourceException(e4, 2000);
        }
    }

    public int read(byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        if (this.f5926t == 0) {
            return -1;
        }
        try {
            int read = ((RandomAccessFile) n0.h(this.f5924r)).read(bArr, i4, (int) Math.min(this.f5926t, i5));
            if (read > 0) {
                this.f5926t -= read;
                bytesTransferred(read);
            }
            return read;
        } catch (IOException e4) {
            throw new FileDataSourceException(e4, 2000);
        }
    }
}
