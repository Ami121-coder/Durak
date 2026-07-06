package androidx.media3.datasource;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import b1.h;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import y0.n0;

/* loaded from: classes.dex */
public final class ContentDataSource extends b1.a {

    /* renamed from: r, reason: collision with root package name */
    private final ContentResolver f5918r;

    /* renamed from: s, reason: collision with root package name */
    private Uri f5919s;

    /* renamed from: t, reason: collision with root package name */
    private AssetFileDescriptor f5920t;

    /* renamed from: u, reason: collision with root package name */
    private FileInputStream f5921u;

    /* renamed from: v, reason: collision with root package name */
    private long f5922v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f5923w;

    /* loaded from: classes.dex */
    public static class ContentDataSourceException extends DataSourceException {
        public ContentDataSourceException(IOException iOException, int i4) {
            super(iOException, i4);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f5918r = context.getContentResolver();
    }

    public void close() {
        this.f5919s = null;
        try {
            try {
                FileInputStream fileInputStream = this.f5921u;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f5921u = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f5920t;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e4) {
                        throw new ContentDataSourceException(e4, 2000);
                    }
                } finally {
                    this.f5920t = null;
                    if (this.f5923w) {
                        this.f5923w = false;
                        transferEnded();
                    }
                }
            } catch (IOException e5) {
                throw new ContentDataSourceException(e5, 2000);
            }
        } catch (Throwable th) {
            this.f5921u = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f5920t;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f5920t = null;
                    if (this.f5923w) {
                        this.f5923w = false;
                        transferEnded();
                    }
                    throw th;
                } catch (IOException e6) {
                    throw new ContentDataSourceException(e6, 2000);
                }
            } finally {
                this.f5920t = null;
                if (this.f5923w) {
                    this.f5923w = false;
                    transferEnded();
                }
            }
        }
    }

    public Uri getUri() {
        return this.f5919s;
    }

    public long open(h hVar) {
        AssetFileDescriptor openAssetFileDescriptor;
        try {
            Uri normalizeScheme = hVar.a.normalizeScheme();
            this.f5919s = normalizeScheme;
            transferInitializing(hVar);
            if ("content".equals(normalizeScheme.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                openAssetFileDescriptor = this.f5918r.openTypedAssetFileDescriptor(normalizeScheme, "*/*", bundle);
            } else {
                openAssetFileDescriptor = this.f5918r.openAssetFileDescriptor(normalizeScheme, "r");
            }
            this.f5920t = openAssetFileDescriptor;
            if (openAssetFileDescriptor == null) {
                throw new ContentDataSourceException(new IOException("Could not open file descriptor for: " + normalizeScheme), 2000);
            }
            long length = openAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
            this.f5921u = fileInputStream;
            if (length != -1 && hVar.f8690g > length) {
                throw new ContentDataSourceException(null, 2008);
            }
            long startOffset = openAssetFileDescriptor.getStartOffset();
            long skip = fileInputStream.skip(hVar.f8690g + startOffset) - startOffset;
            if (skip != hVar.f8690g) {
                throw new ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f5922v = -1L;
                } else {
                    long position = size - channel.position();
                    this.f5922v = position;
                    if (position < 0) {
                        throw new ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j2 = length - skip;
                this.f5922v = j2;
                if (j2 < 0) {
                    throw new ContentDataSourceException(null, 2008);
                }
            }
            long j4 = hVar.f8691h;
            if (j4 != -1) {
                long j5 = this.f5922v;
                if (j5 != -1) {
                    j4 = Math.min(j5, j4);
                }
                this.f5922v = j4;
            }
            this.f5923w = true;
            transferStarted(hVar);
            long j6 = hVar.f8691h;
            return j6 != -1 ? j6 : this.f5922v;
        } catch (ContentDataSourceException e4) {
            throw e4;
        } catch (IOException e5) {
            throw new ContentDataSourceException(e5, e5 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    public int read(byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        long j2 = this.f5922v;
        if (j2 == 0) {
            return -1;
        }
        if (j2 != -1) {
            try {
                i5 = (int) Math.min(j2, i5);
            } catch (IOException e4) {
                throw new ContentDataSourceException(e4, 2000);
            }
        }
        int read = ((FileInputStream) n0.h(this.f5921u)).read(bArr, i4, i5);
        if (read == -1) {
            return -1;
        }
        long j4 = this.f5922v;
        if (j4 != -1) {
            this.f5922v = j4 - read;
        }
        bytesTransferred(read);
        return read;
    }
}
