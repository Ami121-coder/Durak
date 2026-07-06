package p2;

import com.google.common.collect.ImmutableList;
import java.util.Objects;
import p2.s;

/* loaded from: classes.dex */
public abstract /* synthetic */ class r {
    public static k a(s sVar, byte[] bArr, int i4, int i5) {
        s.b bVar;
        ImmutableList.Builder builder = ImmutableList.builder();
        bVar = s.b.f13102c;
        Objects.requireNonNull(builder);
        sVar.a(bArr, i4, i5, bVar, new q(builder));
        return new g(builder.build());
    }

    public static void b(s sVar) {
    }
}
