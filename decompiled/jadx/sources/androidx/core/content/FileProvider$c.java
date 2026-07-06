package androidx.core.content;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
class FileProvider$c implements FileProvider$b {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f4528b = new HashMap();

    FileProvider$c(String str) {
        this.a = str;
    }

    private boolean d(String str, String str2) {
        String access$000 = FileProvider.access$000(str);
        String access$0002 = FileProvider.access$000(str2);
        if (!access$000.equals(access$0002)) {
            if (!access$000.startsWith(access$0002 + '/')) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.content.FileProvider$b
    public Uri a(File file) {
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry entry = null;
            for (Map.Entry entry2 : this.f4528b.entrySet()) {
                String path = ((File) entry2.getValue()).getPath();
                if (d(canonicalPath, path) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                    entry = entry2;
                }
            }
            if (entry == null) {
                throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
            }
            String path2 = ((File) entry.getValue()).getPath();
            return new Uri.Builder().scheme("content").authority(this.a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
        } catch (IOException unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
        }
    }

    @Override // androidx.core.content.FileProvider$b
    public File b(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        int indexOf = encodedPath.indexOf(47, 1);
        String decode = Uri.decode(encodedPath.substring(1, indexOf));
        String decode2 = Uri.decode(encodedPath.substring(indexOf + 1));
        File file = (File) this.f4528b.get(decode);
        if (file == null) {
            throw new IllegalArgumentException("Unable to find configured root for " + uri);
        }
        File file2 = new File(file, decode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            if (d(canonicalFile.getPath(), file.getPath())) {
                return canonicalFile;
            }
            throw new SecurityException("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
        }
    }

    void c(String str, File file) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        try {
            this.f4528b.put(str, file.getCanonicalFile());
        } catch (IOException e4) {
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e4);
        }
    }
}
