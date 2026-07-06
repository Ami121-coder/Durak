package androidx.room;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/* loaded from: classes.dex */
class i implements j3.c {

    /* renamed from: b, reason: collision with root package name */
    private final Context f8059b;

    /* renamed from: c, reason: collision with root package name */
    private final String f8060c;

    /* renamed from: d, reason: collision with root package name */
    private final File f8061d;

    /* renamed from: e, reason: collision with root package name */
    private final int f8062e;

    /* renamed from: f, reason: collision with root package name */
    private final j3.c f8063f;

    /* renamed from: g, reason: collision with root package name */
    private a f8064g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f8065h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(Context context, String str, File file, int i4, j3.c cVar) {
        this.f8059b = context;
        this.f8060c = str;
        this.f8061d = file;
        this.f8062e = i4;
        this.f8063f = cVar;
    }

    private void a(File file) {
        ReadableByteChannel channel;
        if (this.f8060c != null) {
            channel = Channels.newChannel(this.f8059b.getAssets().open(this.f8060c));
        } else {
            if (this.f8061d == null) {
                throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
            }
            channel = new FileInputStream(this.f8061d).getChannel();
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f8059b.getCacheDir());
        createTempFile.deleteOnExit();
        h3.d.a(channel, new FileOutputStream(createTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        if (createTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private void c() {
        String databaseName = getDatabaseName();
        File databasePath = this.f8059b.getDatabasePath(databaseName);
        a aVar = this.f8064g;
        h3.a aVar2 = new h3.a(databaseName, this.f8059b.getFilesDir(), aVar == null || aVar.f8006j);
        try {
            aVar2.b();
            if (!databasePath.exists()) {
                try {
                    a(databasePath);
                    aVar2.c();
                    return;
                } catch (IOException e4) {
                    throw new RuntimeException("Unable to copy database file.", e4);
                }
            }
            if (this.f8064g == null) {
                aVar2.c();
                return;
            }
            try {
                int c2 = h3.c.c(databasePath);
                int i4 = this.f8062e;
                if (c2 == i4) {
                    aVar2.c();
                    return;
                }
                if (this.f8064g.a(c2, i4)) {
                    aVar2.c();
                    return;
                }
                if (this.f8059b.deleteDatabase(databaseName)) {
                    try {
                        a(databasePath);
                    } catch (IOException e5) {
                        Log.w("ROOM", "Unable to copy database file.", e5);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar2.c();
                return;
            } catch (IOException e6) {
                Log.w("ROOM", "Unable to read database version.", e6);
                aVar2.c();
                return;
            }
        } catch (Throwable th) {
            aVar2.c();
            throw th;
        }
        aVar2.c();
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(a aVar) {
        this.f8064g = aVar;
    }

    @Override // j3.c, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f8063f.close();
        this.f8065h = false;
    }

    @Override // j3.c
    public String getDatabaseName() {
        return this.f8063f.getDatabaseName();
    }

    @Override // j3.c
    public synchronized j3.b getWritableDatabase() {
        try {
            if (!this.f8065h) {
                c();
                this.f8065h = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f8063f.getWritableDatabase();
    }

    @Override // j3.c
    public void setWriteAheadLoggingEnabled(boolean z4) {
        this.f8063f.setWriteAheadLoggingEnabled(z4);
    }
}
