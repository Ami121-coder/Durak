package androidx.media3.datasource;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import b1.h;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;
import y0.n0;

/* loaded from: classes.dex */
public final class RawResourceDataSource extends b1.a {

    /* renamed from: r, reason: collision with root package name */
    private final Context f5928r;

    /* renamed from: s, reason: collision with root package name */
    private h f5929s;

    /* renamed from: t, reason: collision with root package name */
    private AssetFileDescriptor f5930t;

    /* renamed from: u, reason: collision with root package name */
    private InputStream f5931u;

    /* renamed from: v, reason: collision with root package name */
    private long f5932v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f5933w;

    /* loaded from: classes.dex */
    public static class RawResourceDataSourceException extends DataSourceException {
        public RawResourceDataSourceException(String str) {
            super(str, null, 2000);
        }

        public RawResourceDataSourceException(String str, Throwable th, int i4) {
            super(str, th, i4);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f5928r = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i4) {
        return Uri.parse("rawresource:///" + i4);
    }

    private static AssetFileDescriptor k(Context context, h hVar) {
        Resources resourcesForApplication;
        int identifier;
        Uri normalizeScheme = hVar.a.normalizeScheme();
        if (TextUtils.equals("rawresource", normalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = normalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new RawResourceDataSourceException("rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
            identifier = l(pathSegments.get(0));
        } else {
            if (!TextUtils.equals("android.resource", normalizeScheme.getScheme())) {
                throw new RawResourceDataSourceException("Unsupported URI scheme (" + normalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String str = (String) y0.a.e(normalizeScheme.getPath());
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            String packageName = TextUtils.isEmpty(normalizeScheme.getHost()) ? context.getPackageName() : normalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e4) {
                    throw new RawResourceDataSourceException("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e4, 2005);
                }
            }
            if (str.matches("\\d+")) {
                identifier = l(str);
            } else {
                identifier = resourcesForApplication.getIdentifier(packageName + ":" + str, "raw", null);
                if (identifier == 0) {
                    throw new RawResourceDataSourceException("Resource not found.", null, 2005);
                }
            }
        }
        try {
            AssetFileDescriptor openRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (openRawResourceFd != null) {
                return openRawResourceFd;
            }
            throw new RawResourceDataSourceException("Resource is compressed: " + normalizeScheme, null, 2000);
        } catch (Resources.NotFoundException e5) {
            throw new RawResourceDataSourceException(null, e5, 2005);
        }
    }

    private static int l(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
        }
    }

    public void close() {
        this.f5929s = null;
        try {
            try {
                InputStream inputStream = this.f5931u;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f5931u = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f5930t;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e4) {
                        throw new RawResourceDataSourceException(null, e4, 2000);
                    }
                } finally {
                    this.f5930t = null;
                    if (this.f5933w) {
                        this.f5933w = false;
                        transferEnded();
                    }
                }
            } catch (IOException e5) {
                throw new RawResourceDataSourceException(null, e5, 2000);
            }
        } catch (Throwable th) {
            this.f5931u = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f5930t;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f5930t = null;
                    if (this.f5933w) {
                        this.f5933w = false;
                        transferEnded();
                    }
                    throw th;
                } catch (IOException e6) {
                    throw new RawResourceDataSourceException(null, e6, 2000);
                }
            } finally {
                this.f5930t = null;
                if (this.f5933w) {
                    this.f5933w = false;
                    transferEnded();
                }
            }
        }
    }

    public Uri getUri() {
        h hVar = this.f5929s;
        if (hVar != null) {
            return hVar.a;
        }
        return null;
    }

    public long open(h hVar) {
        this.f5929s = hVar;
        transferInitializing(hVar);
        AssetFileDescriptor k4 = k(this.f5928r, hVar);
        this.f5930t = k4;
        long length = k4.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f5930t.getFileDescriptor());
        this.f5931u = fileInputStream;
        if (length != -1) {
            try {
                if (hVar.f8690g > length) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            } catch (RawResourceDataSourceException e4) {
                throw e4;
            } catch (IOException e5) {
                throw new RawResourceDataSourceException(null, e5, 2000);
            }
        }
        long startOffset = this.f5930t.getStartOffset();
        long skip = fileInputStream.skip(hVar.f8690g + startOffset) - startOffset;
        if (skip != hVar.f8690g) {
            throw new RawResourceDataSourceException(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f5932v = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.f5932v = size;
                if (size < 0) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            }
        } else {
            long j2 = length - skip;
            this.f5932v = j2;
            if (j2 < 0) {
                throw new DataSourceException(2008);
            }
        }
        long j4 = hVar.f8691h;
        if (j4 != -1) {
            long j5 = this.f5932v;
            if (j5 != -1) {
                j4 = Math.min(j5, j4);
            }
            this.f5932v = j4;
        }
        this.f5933w = true;
        transferStarted(hVar);
        long j6 = hVar.f8691h;
        return j6 != -1 ? j6 : this.f5932v;
    }

    public int read(byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        long j2 = this.f5932v;
        if (j2 == 0) {
            return -1;
        }
        if (j2 != -1) {
            try {
                i5 = (int) Math.min(j2, i5);
            } catch (IOException e4) {
                throw new RawResourceDataSourceException(null, e4, 2000);
            }
        }
        int read = ((InputStream) n0.h(this.f5931u)).read(bArr, i4, i5);
        if (read == -1) {
            if (this.f5932v == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j4 = this.f5932v;
        if (j4 != -1) {
            this.f5932v = j4 - read;
        }
        bytesTransferred(read);
        return read;
    }
}
