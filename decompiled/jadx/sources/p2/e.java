package p2;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes.dex */
public class e {
    public final ImmutableList a;

    /* renamed from: b, reason: collision with root package name */
    public final long f13089b;

    /* renamed from: c, reason: collision with root package name */
    public final long f13090c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13091d;

    public e(List list, long j2, long j4) {
        this.a = ImmutableList.copyOf(list);
        this.f13089b = j2;
        this.f13090c = j4;
        long j5 = -9223372036854775807L;
        if (j2 != -9223372036854775807L && j4 != -9223372036854775807L) {
            j5 = j2 + j4;
        }
        this.f13091d = j5;
    }
}
