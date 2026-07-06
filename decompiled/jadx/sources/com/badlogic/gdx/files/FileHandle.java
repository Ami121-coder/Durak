package com.badlogic.gdx.files;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.StreamUtils;
import com.google.android.play.core.common.Application;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public class FileHandle {
    protected File file;
    protected Files.FileType type;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.badlogic.gdx.files.FileHandle$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$Files$FileType;

        static {
            int[] iArr = new int[Files.FileType.values().length];
            $SwitchMap$com$badlogic$gdx$Files$FileType = iArr;
            try {
                iArr[Files.FileType.Internal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$Files$FileType[Files.FileType.Classpath.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$Files$FileType[Files.FileType.Absolute.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$Files$FileType[Files.FileType.External.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    protected FileHandle() {
    }

    public FileHandle(File file) {
        this.file = file;
        this.type = Files.FileType.Absolute;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public FileHandle(File file, Files.FileType fileType) {
        this.file = file;
        this.type = fileType;
    }

    public FileHandle(String str) {
        this.file = new File(str);
        this.type = Files.FileType.Absolute;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public FileHandle(String str, Files.FileType fileType) {
        this.type = fileType;
        this.file = new File(str);
    }

    private static void copyDirectory(FileHandle fileHandle, FileHandle fileHandle2) {
        fileHandle2.mkdirs();
        for (FileHandle fileHandle3 : fileHandle.list()) {
            FileHandle child = fileHandle2.child(fileHandle3.name());
            if (fileHandle3.isDirectory()) {
                copyDirectory(fileHandle3, child);
            } else {
                copyFile(fileHandle3, child);
            }
        }
    }

    private static void copyFile(FileHandle fileHandle, FileHandle fileHandle2) {
        try {
            fileHandle2.write(fileHandle.read(), false);
        } catch (Exception e4) {
            StringBuilder sb = new StringBuilder();
            sb.append(Application.s("љ"));
            sb.append(fileHandle.file);
            String s4 = Application.s("њ");
            sb.append(s4);
            sb.append(fileHandle.type);
            sb.append(Application.s("ћ"));
            sb.append(fileHandle2.file);
            sb.append(s4);
            sb.append(fileHandle2.type);
            sb.append(Application.s("ќ"));
            throw new GdxRuntimeException(sb.toString(), e4);
        }
    }

    private static boolean deleteDirectory(File file) {
        emptyDirectory(file, false);
        return file.delete();
    }

    private static void emptyDirectory(File file, boolean z4) {
        File[] listFiles;
        if (!file.exists() || (listFiles = file.listFiles()) == null) {
            return;
        }
        int length = listFiles.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (!listFiles[i4].isDirectory()) {
                listFiles[i4].delete();
            } else if (z4) {
                emptyDirectory(listFiles[i4], true);
            } else {
                deleteDirectory(listFiles[i4]);
            }
        }
    }

    private int estimateLength() {
        int length = (int) length();
        if (length != 0) {
            return length;
        }
        return 512;
    }

    public static FileHandle tempDirectory(String str) {
        try {
            File createTempFile = File.createTempFile(str, null);
            if (!createTempFile.delete()) {
                throw new IOException(Application.s("ў") + createTempFile);
            }
            if (createTempFile.mkdir()) {
                return new FileHandle(createTempFile);
            }
            throw new IOException(Application.s("ѝ") + createTempFile);
        } catch (IOException e4) {
            throw new GdxRuntimeException(Application.s("џ"), e4);
        }
    }

    public static FileHandle tempFile(String str) {
        try {
            return new FileHandle(File.createTempFile(str, null));
        } catch (IOException e4) {
            throw new GdxRuntimeException(Application.s("џ"), e4);
        }
    }

    public FileHandle child(String str) {
        return this.file.getPath().length() == 0 ? new FileHandle(new File(str), this.type) : new FileHandle(new File(this.file, str), this.type);
    }

    public void copyTo(FileHandle fileHandle) {
        if (!isDirectory()) {
            if (fileHandle.isDirectory()) {
                fileHandle = fileHandle.child(name());
            }
            copyFile(this, fileHandle);
            return;
        }
        if (!fileHandle.exists()) {
            fileHandle.mkdirs();
            if (!fileHandle.isDirectory()) {
                throw new GdxRuntimeException(Application.s("ѡ") + fileHandle);
            }
        } else if (!fileHandle.isDirectory()) {
            throw new GdxRuntimeException(Application.s("Ѡ") + fileHandle);
        }
        copyDirectory(this, fileHandle.child(name()));
    }

    public boolean delete() {
        Files.FileType fileType = this.type;
        if (fileType == Files.FileType.Classpath) {
            throw new GdxRuntimeException(Application.s("ѣ") + this.file);
        }
        if (fileType != Files.FileType.Internal) {
            return file().delete();
        }
        throw new GdxRuntimeException(Application.s("Ѣ") + this.file);
    }

    public boolean deleteDirectory() {
        Files.FileType fileType = this.type;
        if (fileType == Files.FileType.Classpath) {
            throw new GdxRuntimeException(Application.s("ѣ") + this.file);
        }
        if (fileType != Files.FileType.Internal) {
            return deleteDirectory(file());
        }
        throw new GdxRuntimeException(Application.s("Ѣ") + this.file);
    }

    public void emptyDirectory() {
        emptyDirectory(false);
    }

    public void emptyDirectory(boolean z4) {
        Files.FileType fileType = this.type;
        if (fileType == Files.FileType.Classpath) {
            throw new GdxRuntimeException(Application.s("ѣ") + this.file);
        }
        if (fileType != Files.FileType.Internal) {
            emptyDirectory(file(), z4);
            return;
        }
        throw new GdxRuntimeException(Application.s("Ѣ") + this.file);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FileHandle)) {
            return false;
        }
        FileHandle fileHandle = (FileHandle) obj;
        return this.type == fileHandle.type && path().equals(fileHandle.path());
    }

    public boolean exists() {
        int i4 = AnonymousClass1.$SwitchMap$com$badlogic$gdx$Files$FileType[this.type.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                return file().exists();
            }
        } else if (file().exists()) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("Ѥ"));
        sb.append(this.file.getPath().replace('\\', '/'));
        return FileHandle.class.getResource(sb.toString()) != null;
    }

    public String extension() {
        String name = this.file.getName();
        int lastIndexOf = name.lastIndexOf(46);
        return lastIndexOf == -1 ? "" : name.substring(lastIndexOf + 1);
    }

    public File file() {
        return this.type == Files.FileType.External ? new File(Gdx.files.getExternalStoragePath(), this.file.getPath()) : this.file;
    }

    public int hashCode() {
        return ((37 + this.type.hashCode()) * 67) + path().hashCode();
    }

    public boolean isDirectory() {
        if (this.type == Files.FileType.Classpath) {
            return false;
        }
        return file().isDirectory();
    }

    public long lastModified() {
        return file().lastModified();
    }

    public long length() {
        Files.FileType fileType = this.type;
        if (fileType != Files.FileType.Classpath && (fileType != Files.FileType.Internal || this.file.exists())) {
            return file().length();
        }
        InputStream read = read();
        try {
            long available = read.available();
            StreamUtils.closeQuietly(read);
            return available;
        } catch (Exception unused) {
            StreamUtils.closeQuietly(read);
            return 0L;
        } catch (Throwable th) {
            StreamUtils.closeQuietly(read);
            throw th;
        }
    }

    public FileHandle[] list() {
        if (this.type == Files.FileType.Classpath) {
            throw new GdxRuntimeException(Application.s("ѥ") + this.file);
        }
        String[] list = file().list();
        if (list == null) {
            return new FileHandle[0];
        }
        FileHandle[] fileHandleArr = new FileHandle[list.length];
        int length = list.length;
        for (int i4 = 0; i4 < length; i4++) {
            fileHandleArr[i4] = child(list[i4]);
        }
        return fileHandleArr;
    }

    public FileHandle[] list(FileFilter fileFilter) {
        if (this.type == Files.FileType.Classpath) {
            throw new GdxRuntimeException(Application.s("ѥ") + this.file);
        }
        String[] list = file().list();
        if (list == null) {
            return new FileHandle[0];
        }
        FileHandle[] fileHandleArr = new FileHandle[list.length];
        int i4 = 0;
        for (String str : list) {
            FileHandle child = child(str);
            if (fileFilter.accept(child.file())) {
                fileHandleArr[i4] = child;
                i4++;
            }
        }
        if (i4 >= list.length) {
            return fileHandleArr;
        }
        FileHandle[] fileHandleArr2 = new FileHandle[i4];
        System.arraycopy(fileHandleArr, 0, fileHandleArr2, 0, i4);
        return fileHandleArr2;
    }

    public FileHandle[] list(FilenameFilter filenameFilter) {
        if (this.type == Files.FileType.Classpath) {
            throw new GdxRuntimeException(Application.s("ѥ") + this.file);
        }
        File file = file();
        String[] list = file.list();
        if (list == null) {
            return new FileHandle[0];
        }
        FileHandle[] fileHandleArr = new FileHandle[list.length];
        int i4 = 0;
        for (String str : list) {
            if (filenameFilter.accept(file, str)) {
                fileHandleArr[i4] = child(str);
                i4++;
            }
        }
        if (i4 >= list.length) {
            return fileHandleArr;
        }
        FileHandle[] fileHandleArr2 = new FileHandle[i4];
        System.arraycopy(fileHandleArr, 0, fileHandleArr2, 0, i4);
        return fileHandleArr2;
    }

    public FileHandle[] list(String str) {
        if (this.type == Files.FileType.Classpath) {
            throw new GdxRuntimeException(Application.s("ѥ") + this.file);
        }
        String[] list = file().list();
        if (list == null) {
            return new FileHandle[0];
        }
        FileHandle[] fileHandleArr = new FileHandle[list.length];
        int i4 = 0;
        for (String str2 : list) {
            if (str2.endsWith(str)) {
                fileHandleArr[i4] = child(str2);
                i4++;
            }
        }
        if (i4 >= list.length) {
            return fileHandleArr;
        }
        FileHandle[] fileHandleArr2 = new FileHandle[i4];
        System.arraycopy(fileHandleArr, 0, fileHandleArr2, 0, i4);
        return fileHandleArr2;
    }

    public ByteBuffer map() {
        return map(FileChannel.MapMode.READ_ONLY);
    }

    public ByteBuffer map(FileChannel.MapMode mapMode) {
        File file;
        RandomAccessFile randomAccessFile;
        if (this.type == Files.FileType.Classpath) {
            throw new GdxRuntimeException(Application.s("ѩ") + this);
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                file = file();
                randomAccessFile = new RandomAccessFile(file, mapMode == FileChannel.MapMode.READ_ONLY ? Application.s("Ѧ") : Application.s("ѧ"));
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            MappedByteBuffer map = randomAccessFile.getChannel().map(mapMode, 0L, file.length());
            map.order(ByteOrder.nativeOrder());
            StreamUtils.closeQuietly(randomAccessFile);
            return map;
        } catch (Exception e5) {
            e = e5;
            randomAccessFile2 = randomAccessFile;
            throw new GdxRuntimeException(Application.s("Ѩ") + this + Application.s("њ") + this.type + Application.s("ќ"), e);
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            StreamUtils.closeQuietly(randomAccessFile2);
            throw th;
        }
    }

    public void mkdirs() {
        Files.FileType fileType = this.type;
        if (fileType == Files.FileType.Classpath) {
            throw new GdxRuntimeException(Application.s("ѫ") + this.file);
        }
        if (fileType != Files.FileType.Internal) {
            file().mkdirs();
            return;
        }
        throw new GdxRuntimeException(Application.s("Ѫ") + this.file);
    }

    public void moveTo(FileHandle fileHandle) {
        int i4 = AnonymousClass1.$SwitchMap$com$badlogic$gdx$Files$FileType[this.type.ordinal()];
        if (i4 == 1) {
            throw new GdxRuntimeException(Application.s("ѭ") + this.file);
        }
        if (i4 == 2) {
            throw new GdxRuntimeException(Application.s("Ѭ") + this.file);
        }
        if ((i4 == 3 || i4 == 4) && file().renameTo(fileHandle.file())) {
            return;
        }
        copyTo(fileHandle);
        delete();
        if (exists() && isDirectory()) {
            deleteDirectory();
        }
    }

    public String name() {
        return this.file.getName();
    }

    public String nameWithoutExtension() {
        String name = this.file.getName();
        int lastIndexOf = name.lastIndexOf(46);
        return lastIndexOf == -1 ? name : name.substring(0, lastIndexOf);
    }

    public FileHandle parent() {
        File parentFile = this.file.getParentFile();
        if (parentFile == null) {
            parentFile = this.type == Files.FileType.Absolute ? new File(Application.s("Ѥ")) : new File("");
        }
        return new FileHandle(parentFile, this.type);
    }

    public String path() {
        return this.file.getPath().replace('\\', '/');
    }

    public String pathWithoutExtension() {
        String replace = this.file.getPath().replace('\\', '/');
        int lastIndexOf = replace.lastIndexOf(46);
        return lastIndexOf == -1 ? replace : replace.substring(0, lastIndexOf);
    }

    public BufferedInputStream read(int i4) {
        return new BufferedInputStream(read(), i4);
    }

    public InputStream read() {
        Files.FileType fileType = this.type;
        Files.FileType fileType2 = Files.FileType.Classpath;
        String s4 = Application.s("ќ");
        String s5 = Application.s("њ");
        if (fileType == fileType2 || ((fileType == Files.FileType.Internal && !file().exists()) || (this.type == Files.FileType.Local && !file().exists()))) {
            InputStream qEiHm = Application.qEiHm(FileHandle.class, Application.s("Ѥ") + this.file.getPath().replace('\\', '/'));
            if (qEiHm != null) {
                return qEiHm;
            }
            throw new GdxRuntimeException(Application.s("Ѱ") + this.file + s5 + this.type + s4);
        }
        try {
            return new FileInputStream(file());
        } catch (Exception e4) {
            if (file().isDirectory()) {
                throw new GdxRuntimeException(Application.s("Ѯ") + this.file + s5 + this.type + s4, e4);
            }
            throw new GdxRuntimeException(Application.s("ѯ") + this.file + s5 + this.type + s4, e4);
        }
    }

    public int readBytes(byte[] bArr, int i4, int i5) {
        InputStream read = read();
        int i6 = 0;
        while (true) {
            try {
                try {
                    int read2 = read.read(bArr, i4 + i6, i5 - i6);
                    if (read2 <= 0) {
                        StreamUtils.closeQuietly(read);
                        return i6 - i4;
                    }
                    i6 += read2;
                } catch (IOException e4) {
                    throw new GdxRuntimeException(Application.s("ѯ") + this, e4);
                }
            } catch (Throwable th) {
                StreamUtils.closeQuietly(read);
                throw th;
            }
        }
    }

    public byte[] readBytes() {
        InputStream read = read();
        try {
            try {
                return StreamUtils.copyStreamToByteArray(read, estimateLength());
            } catch (IOException e4) {
                throw new GdxRuntimeException(Application.s("ѯ") + this, e4);
            }
        } finally {
            StreamUtils.closeQuietly(read);
        }
    }

    public String readString() {
        return readString(null);
    }

    public String readString(String str) {
        StringBuilder sb = new StringBuilder(estimateLength());
        InputStreamReader inputStreamReader = null;
        try {
            try {
                inputStreamReader = str == null ? new InputStreamReader(read()) : new InputStreamReader(read(), str);
                char[] cArr = new char[256];
                while (true) {
                    int read = inputStreamReader.read(cArr);
                    if (read == -1) {
                        StreamUtils.closeQuietly(inputStreamReader);
                        return sb.toString();
                    }
                    sb.append(cArr, 0, read);
                }
            } catch (IOException e4) {
                throw new GdxRuntimeException(Application.s("ѱ") + this, e4);
            }
        } catch (Throwable th) {
            StreamUtils.closeQuietly(inputStreamReader);
            throw th;
        }
    }

    public BufferedReader reader(int i4) {
        return new BufferedReader(new InputStreamReader(read()), i4);
    }

    public BufferedReader reader(int i4, String str) {
        try {
            return new BufferedReader(new InputStreamReader(read(), str), i4);
        } catch (UnsupportedEncodingException e4) {
            throw new GdxRuntimeException(Application.s("ѯ") + this, e4);
        }
    }

    public Reader reader() {
        return new InputStreamReader(read());
    }

    public Reader reader(String str) {
        InputStream read = read();
        try {
            return new InputStreamReader(read, str);
        } catch (UnsupportedEncodingException e4) {
            StreamUtils.closeQuietly(read);
            throw new GdxRuntimeException(Application.s("ѯ") + this, e4);
        }
    }

    public FileHandle sibling(String str) {
        if (this.file.getPath().length() != 0) {
            return new FileHandle(new File(this.file.getParent(), str), this.type);
        }
        throw new GdxRuntimeException(Application.s("Ѳ"));
    }

    public String toString() {
        return this.file.getPath().replace('\\', '/');
    }

    public Files.FileType type() {
        return this.type;
    }

    public OutputStream write(boolean z4) {
        Files.FileType fileType = this.type;
        if (fileType == Files.FileType.Classpath) {
            throw new GdxRuntimeException(Application.s("ѵ") + this.file);
        }
        if (fileType == Files.FileType.Internal) {
            throw new GdxRuntimeException(Application.s("Ѵ") + this.file);
        }
        parent().mkdirs();
        try {
            return new FileOutputStream(file(), z4);
        } catch (Exception e4) {
            boolean isDirectory = file().isDirectory();
            String s4 = Application.s("ќ");
            String s5 = Application.s("њ");
            if (isDirectory) {
                throw new GdxRuntimeException(Application.s("Ѯ") + this.file + s5 + this.type + s4, e4);
            }
            throw new GdxRuntimeException(Application.s("ѳ") + this.file + s5 + this.type + s4, e4);
        }
    }

    public OutputStream write(boolean z4, int i4) {
        return new BufferedOutputStream(write(z4), i4);
    }

    public void write(InputStream inputStream, boolean z4) {
        OutputStream outputStream = null;
        try {
            try {
                outputStream = write(z4);
                StreamUtils.copyStream(inputStream, outputStream);
            } catch (Exception e4) {
                throw new GdxRuntimeException(Application.s("Ѷ") + this.file + Application.s("њ") + this.type + Application.s("ќ"), e4);
            }
        } finally {
            StreamUtils.closeQuietly(inputStream);
            StreamUtils.closeQuietly(outputStream);
        }
    }

    public void writeBytes(byte[] bArr, int i4, int i5, boolean z4) {
        OutputStream write = write(z4);
        try {
            try {
                write.write(bArr, i4, i5);
            } catch (IOException e4) {
                throw new GdxRuntimeException(Application.s("ѳ") + this.file + Application.s("њ") + this.type + Application.s("ќ"), e4);
            }
        } finally {
            StreamUtils.closeQuietly(write);
        }
    }

    public void writeBytes(byte[] bArr, boolean z4) {
        OutputStream write = write(z4);
        try {
            try {
                write.write(bArr);
            } catch (IOException e4) {
                throw new GdxRuntimeException(Application.s("ѳ") + this.file + Application.s("њ") + this.type + Application.s("ќ"), e4);
            }
        } finally {
            StreamUtils.closeQuietly(write);
        }
    }

    public void writeString(String str, boolean z4) {
        writeString(str, z4, null);
    }

    public void writeString(String str, boolean z4, String str2) {
        Writer writer = null;
        try {
            try {
                writer = writer(z4, str2);
                writer.write(str);
            } catch (Exception e4) {
                throw new GdxRuntimeException(Application.s("ѳ") + this.file + Application.s("њ") + this.type + Application.s("ќ"), e4);
            }
        } finally {
            StreamUtils.closeQuietly(writer);
        }
    }

    public Writer writer(boolean z4) {
        return writer(z4, null);
    }

    public Writer writer(boolean z4, String str) {
        Files.FileType fileType = this.type;
        if (fileType == Files.FileType.Classpath) {
            throw new GdxRuntimeException(Application.s("ѵ") + this.file);
        }
        if (fileType == Files.FileType.Internal) {
            throw new GdxRuntimeException(Application.s("Ѵ") + this.file);
        }
        parent().mkdirs();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file(), z4);
            return str == null ? new OutputStreamWriter(fileOutputStream) : new OutputStreamWriter(fileOutputStream, str);
        } catch (IOException e4) {
            boolean isDirectory = file().isDirectory();
            String s4 = Application.s("ќ");
            String s5 = Application.s("њ");
            if (isDirectory) {
                throw new GdxRuntimeException(Application.s("Ѯ") + this.file + s5 + this.type + s4, e4);
            }
            throw new GdxRuntimeException(Application.s("ѳ") + this.file + s5 + this.type + s4, e4);
        }
    }
}
