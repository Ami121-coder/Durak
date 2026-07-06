package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.Architecture;
import com.google.android.play.core.common.Application;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Random;
import java.util.UUID;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public class SharedLibraryLoader {
    public static Architecture architecture;
    public static Architecture.Bitness bitness;

    @Deprecated
    public static boolean is64Bit;

    @Deprecated
    public static boolean isARM;

    @Deprecated
    public static boolean isAndroid;

    @Deprecated
    public static boolean isIos;

    @Deprecated
    public static boolean isLinux;

    @Deprecated
    public static boolean isMac;

    @Deprecated
    public static boolean isWindows;
    private static final HashSet<String> loadedLibraries;
    public static Os os;
    private static final Random random;
    private String nativesJar;

    static {
        Architecture.Bitness bitness2 = Architecture.Bitness._32;
        bitness = bitness2;
        Architecture architecture2 = Architecture.x86;
        architecture = architecture2;
        String s4 = Application.s("แ");
        if (System.getProperty(s4).contains(Application.s("โ"))) {
            os = Os.Windows;
        } else if (System.getProperty(s4).contains(Application.s("ใ"))) {
            os = Os.Linux;
        } else if (System.getProperty(s4).contains(Application.s("ไ"))) {
            os = Os.MacOsX;
        }
        String s5 = Application.s("ๅ");
        if (System.getProperty(s5).startsWith(Application.s("ๆ")) || System.getProperty(s5).startsWith(Application.s("็"))) {
            architecture = Architecture.ARM;
        } else if (System.getProperty(s5).startsWith(Application.s("่"))) {
            architecture = Architecture.RISCV;
        } else if (System.getProperty(s5).startsWith(Application.s("้"))) {
            architecture = Architecture.LOONGARCH;
        }
        if (System.getProperty(s5).contains(Application.s("๊")) || System.getProperty(s5).startsWith(Application.s("๋"))) {
            bitness = Architecture.Bitness._64;
        } else if (System.getProperty(s5).contains(Application.s("์"))) {
            bitness = Architecture.Bitness._128;
        }
        boolean z4 = System.getProperty(Application.s("ํ")) != null;
        String property = System.getProperty(Application.s("๎"));
        if (property != null && property.contains(Application.s("๏"))) {
            os = Os.Android;
            bitness = bitness2;
            architecture = architecture2;
        }
        if (z4 || (os != Os.Android && os != Os.Windows && os != Os.Linux && os != Os.MacOsX)) {
            os = Os.IOS;
            bitness = bitness2;
            architecture = architecture2;
        }
        isWindows = os == Os.Windows;
        isLinux = os == Os.Linux;
        isMac = os == Os.MacOsX;
        isIos = os == Os.IOS;
        isAndroid = os == Os.Android;
        isARM = architecture == Architecture.ARM;
        is64Bit = bitness == Architecture.Bitness._64;
        loadedLibraries = new HashSet<>();
        random = new Random();
    }

    public SharedLibraryLoader() {
    }

    public SharedLibraryLoader(String str) {
        this.nativesJar = str;
    }

    private boolean canExecute(File file) {
        try {
            Method method = File.class.getMethod(Application.s("๐"), new Class[0]);
            if (((Boolean) method.invoke(file, new Object[0])).booleanValue()) {
                return true;
            }
            String s4 = Application.s("๑");
            Class cls = Boolean.TYPE;
            File.class.getMethod(s4, cls, cls).invoke(file, Boolean.TRUE, Boolean.FALSE);
            return ((Boolean) method.invoke(file, new Object[0])).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean canWrite(File file) {
        File parentFile = file.getParentFile();
        if (!file.exists()) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                return false;
            }
        } else {
            if (!file.canWrite() || !canExecute(file)) {
                return false;
            }
            file = new File(parentFile, randomUUID().toString());
        }
        try {
            new FileOutputStream(file).close();
            if (canExecute(file)) {
                file.delete();
                return true;
            }
            file.delete();
            return false;
        } catch (Throwable unused) {
            file.delete();
            return false;
        }
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(9:(4:41|42|(9:9|10|11|12|13|14|15|(3:16|17|(1:21)(2:19|20))|22)|7)|11|12|13|14|15|(4:16|17|(0)(0)|20)|22|7)|9|10) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0041, code lost:
    
        r7 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035 A[EDGE_INSN: B:21:0x0035->B:22:0x0035 BREAK  A[LOOP:0: B:16:0x002e->B:20:0x003d], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.io.File extractFile(java.lang.String r7, java.lang.String r8, java.io.File r9) {
        /*
            r6 = this;
            boolean r0 = r9.exists()
            r1 = 0
            if (r0 == 0) goto L11
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L11
            r0.<init>(r9)     // Catch: java.io.FileNotFoundException -> L11
            java.lang.String r0 = r6.crc(r0)     // Catch: java.io.FileNotFoundException -> L11
            goto L12
        L11:
            r0 = r1
        L12:
            if (r0 == 0) goto L1a
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto L3b
        L1a:
            java.io.InputStream r8 = r6.readFile(r7)     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L51
            java.io.File r0 = r9.getParentFile()     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L49
            r0.mkdirs()     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L49
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L49
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L46 java.io.IOException -> L49
            r1 = 4096(0x1000, float:5.74E-42)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L44
        L2e:
            int r2 = r8.read(r1)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L44
            r3 = -1
            if (r2 != r3) goto L3c
            closeQuietly(r8)
            closeQuietly(r0)
        L3b:
            return r9
        L3c:
            r3 = 0
            r0.write(r1, r3, r2)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L44
            goto L2e
        L41:
            r7 = move-exception
        L42:
            r1 = r8
            goto L80
        L44:
            r1 = move-exception
            goto L55
        L46:
            r7 = move-exception
            r0 = r1
            goto L42
        L49:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L55
        L4e:
            r7 = move-exception
            r0 = r1
            goto L80
        L51:
            r8 = move-exception
            r0 = r1
            r1 = r8
            r8 = r0
        L55:
            com.badlogic.gdx.utils.SharedLibraryLoadRuntimeException r2 = new com.badlogic.gdx.utils.SharedLibraryLoadRuntimeException     // Catch: java.lang.Throwable -> L41
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L41
            r3.<init>()     // Catch: java.lang.Throwable -> L41
            java.lang.String r4 = "๒"
            java.lang.String r4 = com.google.android.play.core.common.Application.s(r4)     // Catch: java.lang.Throwable -> L41
            r3.append(r4)     // Catch: java.lang.Throwable -> L41
            r3.append(r7)     // Catch: java.lang.Throwable -> L41
            java.lang.String r7 = "๓"
            java.lang.String r7 = com.google.android.play.core.common.Application.s(r7)     // Catch: java.lang.Throwable -> L41
            r3.append(r7)     // Catch: java.lang.Throwable -> L41
            java.lang.String r7 = r9.getAbsolutePath()     // Catch: java.lang.Throwable -> L41
            r3.append(r7)     // Catch: java.lang.Throwable -> L41
            java.lang.String r7 = r3.toString()     // Catch: java.lang.Throwable -> L41
            r2.<init>(r7, r1)     // Catch: java.lang.Throwable -> L41
            throw r2     // Catch: java.lang.Throwable -> L41
        L80:
            closeQuietly(r1)
            closeQuietly(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.SharedLibraryLoader.extractFile(java.lang.String, java.lang.String, java.io.File):java.io.File");
    }

    private File getExtractedFile(String str, String str2) {
        File file = new File(System.getProperty(Application.s("๔")) + Application.s("๕") + System.getProperty(Application.s("๖")) + Application.s("๗") + str, str2);
        if (canWrite(file)) {
            return file;
        }
        try {
            File createTempFile = File.createTempFile(str, null);
            if (createTempFile.delete()) {
                File file2 = new File(createTempFile, str2);
                if (canWrite(file2)) {
                    return file2;
                }
            }
        } catch (IOException unused) {
        }
        File file3 = new File(System.getProperty(Application.s("๘")) + Application.s("๙") + str, str2);
        if (canWrite(file3)) {
            return file3;
        }
        File file4 = new File(Application.s("๚") + str, str2);
        if (canWrite(file4)) {
            return file4;
        }
        if (System.getenv(Application.s("๛")) != null) {
            return file;
        }
        return null;
    }

    public static synchronized boolean isLoaded(String str) {
        boolean contains;
        synchronized (SharedLibraryLoader.class) {
            contains = loadedLibraries.contains(str);
        }
        return contains;
    }

    private Throwable loadFile(String str, String str2, File file) {
        try {
            System.load(extractFile(str, str2, file).getAbsolutePath());
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    private void loadFile(String str) {
        String crc = crc(readFile(str));
        String name = new File(str).getName();
        Throwable loadFile = loadFile(str, crc, new File(System.getProperty(Application.s("๔")) + Application.s("๕") + System.getProperty(Application.s("๖")) + Application.s("๗") + crc, name));
        if (loadFile == null) {
            return;
        }
        try {
            File createTempFile = File.createTempFile(crc, null);
            if (createTempFile.delete()) {
                if (loadFile(str, crc, createTempFile) == null) {
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        if (loadFile(str, crc, new File(System.getProperty(Application.s("๘")) + Application.s("๙") + crc, name)) == null) {
            return;
        }
        if (loadFile(str, crc, new File(Application.s("๚") + crc, name)) == null) {
            return;
        }
        File file = new File(System.getProperty(Application.s("\u0e5c")), str);
        if (!file.exists()) {
            throw new SharedLibraryLoadRuntimeException(loadFile);
        }
        System.load(file.getAbsolutePath());
    }

    static String randomUUID() {
        Random random2 = random;
        return new UUID(random2.nextLong(), random2.nextLong()).toString();
    }

    private InputStream readFile(String str) {
        String s4 = Application.s("\u0e5d");
        if (this.nativesJar == null) {
            InputStream qEiHm = Application.qEiHm(SharedLibraryLoader.class, Application.s("๗") + str);
            if (qEiHm != null) {
                return qEiHm;
            }
            throw new SharedLibraryLoadRuntimeException(Application.s("\u0e5e") + str);
        }
        try {
            ZipFile zipFile = new ZipFile(this.nativesJar);
            ZipEntry entry = zipFile.getEntry(str);
            if (entry != null) {
                return zipFile.getInputStream(entry);
            }
            throw new SharedLibraryLoadRuntimeException(Application.s("\u0e5f") + str + s4 + this.nativesJar);
        } catch (IOException e4) {
            throw new SharedLibraryLoadRuntimeException(Application.s("\u0e60") + str + s4 + this.nativesJar, e4);
        }
    }

    public static synchronized void setLoaded(String str) {
        synchronized (SharedLibraryLoader.class) {
            loadedLibraries.add(str);
        }
    }

    public String crc(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalArgumentException(Application.s("\u0e61"));
        }
        CRC32 crc32 = new CRC32();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                crc32.update(bArr, 0, read);
            } catch (Exception unused) {
            } catch (Throwable th) {
                closeQuietly(inputStream);
                throw th;
            }
        }
        closeQuietly(inputStream);
        return Long.toString(crc32.getValue(), 16);
    }

    public File extractFile(String str, String str2) {
        try {
            String crc = crc(readFile(str));
            if (str2 == null) {
                str2 = crc;
            }
            File extractedFile = getExtractedFile(str2, new File(str).getName());
            if (extractedFile == null && (extractedFile = getExtractedFile(randomUUID(), new File(str).getName())) == null) {
                throw new SharedLibraryLoadRuntimeException(Application.s("\u0e62"));
            }
            return extractFile(str, crc, extractedFile);
        } catch (RuntimeException e4) {
            File file = new File(System.getProperty(Application.s("\u0e5c")), str);
            if (file.exists()) {
                return file;
            }
            throw e4;
        }
    }

    public void extractFileTo(String str, File file) {
        extractFile(str, crc(readFile(str)), new File(file, new File(str).getName()));
    }

    public void load(String str) {
        String str2;
        if (os == Os.IOS) {
            return;
        }
        synchronized (SharedLibraryLoader.class) {
            try {
                if (isLoaded(str)) {
                    return;
                }
                String mapLibraryName = mapLibraryName(str);
                try {
                    if (os == Os.Android) {
                        System.loadLibrary(mapLibraryName);
                    } else {
                        loadFile(mapLibraryName);
                    }
                    setLoaded(str);
                } catch (Throwable th) {
                    java.lang.StringBuilder sb = new java.lang.StringBuilder();
                    sb.append(Application.s("\u0e63"));
                    sb.append(mapLibraryName);
                    sb.append(Application.s("\u0e64"));
                    if (os == Os.Android) {
                        str2 = Application.s("\u0e65");
                    } else {
                        str2 = System.getProperty(Application.s("แ")) + Application.s("\u0e66") + architecture.name() + Application.s("\u0e66") + bitness.name().substring(1) + Application.s("\u0e67");
                    }
                    sb.append(str2);
                    throw new SharedLibraryLoadRuntimeException(sb.toString(), th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String mapLibraryName(String str) {
        if (os == Os.Android) {
            return str;
        }
        return os.getLibPrefix() + str + architecture.toSuffix() + bitness.toSuffix() + Application.s("\u0e68") + os.getLibExtension();
    }
}
