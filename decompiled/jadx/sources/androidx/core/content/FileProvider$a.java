package androidx.core.content;

import android.content.Context;
import java.io.File;

/* loaded from: classes.dex */
class FileProvider$a {
    static File[] a(Context context) {
        return context.getExternalMediaDirs();
    }
}
