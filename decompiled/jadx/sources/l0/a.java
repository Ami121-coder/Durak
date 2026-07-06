package l0;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public abstract class a {
    public static final File a(Context context, String str) {
        p.i(context, "<this>");
        p.i(str, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), "datastore/" + str);
    }
}
