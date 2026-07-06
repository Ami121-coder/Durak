package androidx.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.badlogic.gdx.graphics.GL20;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
final class MultiDexExtractor implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    private final File f7599b;

    /* renamed from: c, reason: collision with root package name */
    private final long f7600c;

    /* renamed from: d, reason: collision with root package name */
    private final File f7601d;

    /* renamed from: e, reason: collision with root package name */
    private final RandomAccessFile f7602e;

    /* renamed from: f, reason: collision with root package name */
    private final FileChannel f7603f;

    /* renamed from: g, reason: collision with root package name */
    private final FileLock f7604g;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ExtractedDex extends File {
        public long crc;

        public ExtractedDex(File file, String str) {
            super(file, str);
            this.crc = -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiDexExtractor(File file, File file2) {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f7599b = file;
        this.f7601d = file2;
        this.f7600c = g(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f7602e = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f7603f = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f7604g = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e4) {
                e = e4;
                b(this.f7603f);
                throw e;
            } catch (Error e5) {
                e = e5;
                b(this.f7603f);
                throw e;
            } catch (RuntimeException e6) {
                e = e6;
                b(this.f7603f);
                throw e;
            }
        } catch (IOException e7) {
            e = e7;
            b(this.f7602e);
            throw e;
        } catch (Error e8) {
            e = e8;
            b(this.f7602e);
            throw e;
        } catch (RuntimeException e9) {
            e = e9;
            b(this.f7602e);
            throw e;
        }
    }

    private void a() {
        File[] listFiles = this.f7601d.listFiles(new a());
        if (listFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.f7601d.getPath() + ").");
            return;
        }
        for (File file : listFiles) {
            Log.i("MultiDex", "Trying to delete old file " + file.getPath() + " of size " + file.length());
            if (file.delete()) {
                Log.i("MultiDex", "Deleted old file " + file.getPath());
            } else {
                Log.w("MultiDex", "Failed to delete old file " + file.getPath());
            }
        }
    }

    private static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e4) {
            Log.w("MultiDex", "Failed to close resource", e4);
        }
    }

    private static void c(ZipFile zipFile, ZipEntry zipEntry, File file, String str) {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        Log.i("MultiDex", "Extracting " + createTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[GL20.GL_COLOR_BUFFER_BIT];
                for (int read = inputStream.read(bArr); read != -1; read = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, read);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!createTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + file.getPath());
                if (createTempFile.renameTo(file)) {
                    b(inputStream);
                    createTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            b(inputStream);
            createTempFile.delete();
            throw th2;
        }
    }

    private static SharedPreferences e(Context context) {
        return context.getSharedPreferences("multidex.version", 4);
    }

    private static long f(File file) {
        long lastModified = file.lastModified();
        return lastModified == -1 ? lastModified - 1 : lastModified;
    }

    private static long g(File file) {
        long c2 = b.c(file);
        return c2 == -1 ? c2 - 1 : c2;
    }

    private static boolean j(Context context, File file, long j2, String str) {
        SharedPreferences e4 = e(context);
        if (e4.getLong(str + "timestamp", -1L) == f(file)) {
            if (e4.getLong(str + "crc", -1L) == j2) {
                return false;
            }
        }
        return true;
    }

    private List m(Context context, String str) {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f7599b.getName() + ".classes";
        SharedPreferences e4 = e(context);
        int i4 = e4.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i4 + (-1));
        int i5 = 2;
        while (i5 <= i4) {
            ExtractedDex extractedDex = new ExtractedDex(this.f7601d, str2 + i5 + ".zip");
            if (!extractedDex.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + extractedDex.getPath() + "'");
            }
            extractedDex.crc = g(extractedDex);
            long j2 = e4.getLong(str + "dex.crc." + i5, -1L);
            long j4 = e4.getLong(str + "dex.time." + i5, -1L);
            long lastModified = extractedDex.lastModified();
            if (j4 == lastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = e4;
                if (j2 == extractedDex.crc) {
                    arrayList.add(extractedDex);
                    i5++;
                    e4 = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + extractedDex + " (key \"" + str + "\"), expected modification time: " + j4 + ", modification time: " + lastModified + ", expected crc: " + j2 + ", file crc: " + extractedDex.crc);
        }
        return arrayList;
    }

    private List q() {
        boolean z4;
        String str = this.f7599b.getName() + ".classes";
        a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f7599b);
        try {
            int i4 = 2;
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            while (entry != null) {
                ExtractedDex extractedDex = new ExtractedDex(this.f7601d, str + i4 + ".zip");
                arrayList.add(extractedDex);
                Log.i("MultiDex", "Extraction is needed for file " + extractedDex);
                int i5 = 0;
                boolean z5 = false;
                while (i5 < 3 && !z5) {
                    int i6 = i5 + 1;
                    c(zipFile, entry, extractedDex, str);
                    try {
                        extractedDex.crc = g(extractedDex);
                        z4 = true;
                    } catch (IOException e4) {
                        Log.w("MultiDex", "Failed to read crc from " + extractedDex.getAbsolutePath(), e4);
                        z4 = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z4 ? "succeeded" : "failed");
                    sb.append(" '");
                    sb.append(extractedDex.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(extractedDex.length());
                    sb.append(" - crc: ");
                    sb.append(extractedDex.crc);
                    Log.i("MultiDex", sb.toString());
                    if (!z4) {
                        extractedDex.delete();
                        if (extractedDex.exists()) {
                            Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + extractedDex.getPath() + "'");
                        }
                    }
                    z5 = z4;
                    i5 = i6;
                }
                if (!z5) {
                    throw new IOException("Could not create zip file " + extractedDex.getAbsolutePath() + " for secondary dex (" + i4 + ")");
                }
                i4++;
                entry = zipFile.getEntry("classes" + i4 + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException e5) {
                Log.w("MultiDex", "Failed to close resource", e5);
            }
            return arrayList;
        } finally {
        }
    }

    private static void s(Context context, String str, long j2, long j4, List list) {
        SharedPreferences.Editor edit = e(context).edit();
        edit.putLong(str + "timestamp", j2);
        edit.putLong(str + "crc", j4);
        edit.putInt(str + "dex.number", list.size() + 1);
        Iterator it = list.iterator();
        int i4 = 2;
        while (it.hasNext()) {
            ExtractedDex extractedDex = (ExtractedDex) it.next();
            edit.putLong(str + "dex.crc." + i4, extractedDex.crc);
            edit.putLong(str + "dex.time." + i4, extractedDex.lastModified());
            i4++;
        }
        edit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7604g.release();
        this.f7603f.close();
        this.f7602e.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List k(Context context, String str, boolean z4) {
        List q4;
        List list;
        Log.i("MultiDex", "MultiDexExtractor.load(" + this.f7599b.getPath() + ", " + z4 + ", " + str + ")");
        if (!this.f7604g.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z4 && !j(context, this.f7599b, this.f7600c, str)) {
            try {
                list = m(context, str);
            } catch (IOException e4) {
                Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e4);
                q4 = q();
                s(context, str, f(this.f7599b), this.f7600c, q4);
            }
            Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
            return list;
        }
        if (z4) {
            Log.i("MultiDex", "Forced extraction must be performed.");
        } else {
            Log.i("MultiDex", "Detected that extraction must be performed.");
        }
        q4 = q();
        s(context, str, f(this.f7599b), this.f7600c, q4);
        list = q4;
        Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
        return list;
    }
}
