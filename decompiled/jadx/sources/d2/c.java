package d2;

import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* loaded from: classes.dex */
final class c {
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final List f8897b;

    /* loaded from: classes.dex */
    public static final class a {
        public final String a;

        /* renamed from: b, reason: collision with root package name */
        public final String f8898b;

        /* renamed from: c, reason: collision with root package name */
        public final long f8899c;

        /* renamed from: d, reason: collision with root package name */
        public final long f8900d;

        public a(String str, String str2, long j2, long j4) {
            this.a = str;
            this.f8898b = str2;
            this.f8899c = j2;
            this.f8900d = j4;
        }
    }

    public c(long j2, List list) {
        this.a = j2;
        this.f8897b = list;
    }

    public MotionPhotoMetadata a(long j2) {
        long j4;
        if (this.f8897b.size() < 2) {
            return null;
        }
        long j5 = j2;
        long j6 = -1;
        long j7 = -1;
        long j8 = -1;
        long j9 = -1;
        boolean z4 = false;
        for (int size = this.f8897b.size() - 1; size >= 0; size--) {
            a aVar = (a) this.f8897b.get(size);
            boolean equals = "video/mp4".equals(aVar.a) | z4;
            if (size == 0) {
                j5 -= aVar.f8900d;
                j4 = 0;
            } else {
                j4 = j5 - aVar.f8899c;
            }
            long j10 = j5;
            j5 = j4;
            if (!equals || j5 == j10) {
                z4 = equals;
            } else {
                j9 = j10 - j5;
                j8 = j5;
                z4 = false;
            }
            if (size == 0) {
                j6 = j5;
                j7 = j10;
            }
        }
        if (j8 == -1 || j9 == -1 || j6 == -1 || j7 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j6, j7, this.a, j8, j9);
    }
}
