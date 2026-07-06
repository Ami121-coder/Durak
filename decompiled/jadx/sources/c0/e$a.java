package c0;

import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;

/* JADX INFO: Access modifiers changed from: private */
/* loaded from: classes.dex */
public interface e$a {
    Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

    void close();
}
