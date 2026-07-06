package androidx.datastore.preferences;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import java.io.InputStream;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public abstract class b {
    public static final a a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final d a(InputStream inputStream) {
            p.i(inputStream, "input");
            try {
                d R = d.R(inputStream);
                p.h(R, "{\n                Prefer…From(input)\n            }");
                return R;
            } catch (InvalidProtocolBufferException e4) {
                throw new CorruptionException("Unable to parse preferences proto.", e4);
            }
        }
    }
}
