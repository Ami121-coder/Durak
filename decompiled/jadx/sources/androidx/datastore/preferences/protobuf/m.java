package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public class m {

    /* renamed from: b, reason: collision with root package name */
    private static volatile m f5072b;

    /* renamed from: c, reason: collision with root package name */
    static final m f5073c = new m(true);
    private final Map a = Collections.emptyMap();

    /* loaded from: classes.dex */
    private static final class a {
        private final Object a;

        /* renamed from: b, reason: collision with root package name */
        private final int f5074b;

        a(Object obj, int i4) {
            this.a = obj;
            this.f5074b = i4;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.f5074b == aVar.f5074b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.a) * MeshBuilder.MAX_INDEX) + this.f5074b;
        }
    }

    m(boolean z4) {
    }

    public static m b() {
        if (s0.f5085d) {
            return f5073c;
        }
        m mVar = f5072b;
        if (mVar == null) {
            synchronized (m.class) {
                try {
                    mVar = f5072b;
                    if (mVar == null) {
                        mVar = l.a();
                        f5072b = mVar;
                    }
                } finally {
                }
            }
        }
        return mVar;
    }

    public GeneratedMessageLite.c a(i0 i0Var, int i4) {
        androidx.appcompat.app.b0.a(this.a.get(new a(i0Var, i4)));
        return null;
    }
}
