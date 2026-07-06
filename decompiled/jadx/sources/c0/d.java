package c0;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static e$a a(final Context context, final Uri uri) {
        return Build.VERSION.SDK_INT < 24 ? new e$a(context, uri) { // from class: c0.e$b
            private final ContentProviderClient a;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
            }

            @Override // c0.e$a
            public Cursor a(Uri uri2, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
                ContentProviderClient contentProviderClient = this.a;
                if (contentProviderClient == null) {
                    return null;
                }
                try {
                    return contentProviderClient.query(uri2, strArr, str, strArr2, str2, cancellationSignal);
                } catch (RemoteException e4) {
                    Log.w("FontsProvider", "Unable to query the content provider", e4);
                    return null;
                }
            }

            @Override // c0.e$a
            public void close() {
                ContentProviderClient contentProviderClient = this.a;
                if (contentProviderClient != null) {
                    contentProviderClient.release();
                }
            }
        } : new e$a(context, uri) { // from class: c0.e$c
            private final ContentProviderClient a;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
            }

            @Override // c0.e$a
            public Cursor a(Uri uri2, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
                ContentProviderClient contentProviderClient = this.a;
                if (contentProviderClient == null) {
                    return null;
                }
                try {
                    return contentProviderClient.query(uri2, strArr, str, strArr2, str2, cancellationSignal);
                } catch (RemoteException e4) {
                    Log.w("FontsProvider", "Unable to query the content provider", e4);
                    return null;
                }
            }

            @Override // c0.e$a
            public void close() {
                ContentProviderClient contentProviderClient = this.a;
                if (contentProviderClient != null) {
                    contentProviderClient.release();
                }
            }
        };
    }
}
