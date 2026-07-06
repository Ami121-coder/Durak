package m2;

import com.google.common.primitives.ImmutableIntArray;
import v1.q0;

/* loaded from: classes.dex */
public final class w implements q0 {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final ImmutableIntArray f12792b;

    public w(int i4, int[] iArr) {
        this.a = i4;
        this.f12792b = iArr != null ? ImmutableIntArray.copyOf(iArr) : ImmutableIntArray.of();
    }
}
