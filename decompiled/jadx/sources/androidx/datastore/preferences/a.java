package androidx.datastore.preferences;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public abstract class a {
    public static final File a(Context context, String str) {
        p.i(context, "<this>");
        p.i(str, "name");
        return l0.a.a(context, str + ".preferences_pb");
    }
}
