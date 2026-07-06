package b1;

import androidx.media3.datasource.a;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class g {
    public static void a(a aVar) {
        if (aVar != null) {
            try {
                aVar.close();
            } catch (IOException unused) {
            }
        }
    }
}
