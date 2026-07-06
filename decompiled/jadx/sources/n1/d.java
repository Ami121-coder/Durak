package n1;

import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.f0;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes.dex */
public final class d implements f0 {

    /* renamed from: b, reason: collision with root package name */
    private final ImmutableList f12814b;

    /* renamed from: c, reason: collision with root package name */
    private long f12815c;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a implements f0 {

        /* renamed from: b, reason: collision with root package name */
        private final f0 f12816b;

        /* renamed from: c, reason: collision with root package name */
        private final ImmutableList f12817c;

        public a(f0 f0Var, List list) {
            this.f12816b = f0Var;
            this.f12817c = ImmutableList.copyOf(list);
        }

        public ImmutableList a() {
            return this.f12817c;
        }

        @Override // androidx.media3.exoplayer.source.f0
        public boolean b(q1 q1Var) {
            return this.f12816b.b(q1Var);
        }

        @Override // androidx.media3.exoplayer.source.f0
        public long getBufferedPositionUs() {
            return this.f12816b.getBufferedPositionUs();
        }

        @Override // androidx.media3.exoplayer.source.f0
        public long getNextLoadPositionUs() {
            return this.f12816b.getNextLoadPositionUs();
        }

        @Override // androidx.media3.exoplayer.source.f0
        public boolean isLoading() {
            return this.f12816b.isLoading();
        }

        @Override // androidx.media3.exoplayer.source.f0
        public void reevaluateBuffer(long j2) {
            this.f12816b.reevaluateBuffer(j2);
        }
    }

    public d(List list, List list2) {
        ImmutableList.Builder builder = ImmutableList.builder();
        y0.a.a(list.size() == list2.size());
        for (int i4 = 0; i4 < list.size(); i4++) {
            builder.add(new a((f0) list.get(i4), (List) list2.get(i4)));
        }
        this.f12814b = builder.build();
        this.f12815c = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.f0
    public boolean b(q1 q1Var) {
        boolean z4;
        boolean z5 = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                break;
            }
            z4 = false;
            for (int i4 = 0; i4 < this.f12814b.size(); i4++) {
                long nextLoadPositionUs2 = ((a) this.f12814b.get(i4)).getNextLoadPositionUs();
                boolean z6 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= q1Var.a;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z6) {
                    z4 |= ((a) this.f12814b.get(i4)).b(q1Var);
                }
            }
            z5 |= z4;
        } while (z4);
        return z5;
    }

    @Override // androidx.media3.exoplayer.source.f0
    public long getBufferedPositionUs() {
        long j2 = Long.MAX_VALUE;
        long j4 = Long.MAX_VALUE;
        for (int i4 = 0; i4 < this.f12814b.size(); i4++) {
            a aVar = (a) this.f12814b.get(i4);
            long bufferedPositionUs = aVar.getBufferedPositionUs();
            if ((aVar.a().contains(1) || aVar.a().contains(2) || aVar.a().contains(4)) && bufferedPositionUs != Long.MIN_VALUE) {
                j2 = Math.min(j2, bufferedPositionUs);
            }
            if (bufferedPositionUs != Long.MIN_VALUE) {
                j4 = Math.min(j4, bufferedPositionUs);
            }
        }
        if (j2 != Long.MAX_VALUE) {
            this.f12815c = j2;
            return j2;
        }
        if (j4 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j5 = this.f12815c;
        return j5 != -9223372036854775807L ? j5 : j4;
    }

    @Override // androidx.media3.exoplayer.source.f0
    public long getNextLoadPositionUs() {
        long j2 = Long.MAX_VALUE;
        for (int i4 = 0; i4 < this.f12814b.size(); i4++) {
            long nextLoadPositionUs = ((a) this.f12814b.get(i4)).getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                j2 = Math.min(j2, nextLoadPositionUs);
            }
        }
        if (j2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.f0
    public boolean isLoading() {
        for (int i4 = 0; i4 < this.f12814b.size(); i4++) {
            if (((a) this.f12814b.get(i4)).isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.f0
    public void reevaluateBuffer(long j2) {
        for (int i4 = 0; i4 < this.f12814b.size(); i4++) {
            ((a) this.f12814b.get(i4)).reevaluateBuffer(j2);
        }
    }
}
