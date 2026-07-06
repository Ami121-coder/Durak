package androidx.media3.exoplayer.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* loaded from: classes.dex */
final class f {
    private final a a;

    /* renamed from: b, reason: collision with root package name */
    private int f6174b;

    /* renamed from: c, reason: collision with root package name */
    private long f6175c;

    /* renamed from: d, reason: collision with root package name */
    private long f6176d;

    /* renamed from: e, reason: collision with root package name */
    private long f6177e;

    /* renamed from: f, reason: collision with root package name */
    private long f6178f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        private final AudioTrack a;

        /* renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f6179b = new AudioTimestamp();

        /* renamed from: c, reason: collision with root package name */
        private long f6180c;

        /* renamed from: d, reason: collision with root package name */
        private long f6181d;

        /* renamed from: e, reason: collision with root package name */
        private long f6182e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f6183f;

        /* renamed from: g, reason: collision with root package name */
        private long f6184g;

        public a(AudioTrack audioTrack) {
            this.a = audioTrack;
        }

        public void a() {
            this.f6183f = true;
        }

        public long b() {
            return this.f6182e;
        }

        public long c() {
            return this.f6179b.nanoTime / 1000;
        }

        public boolean d() {
            boolean timestamp = this.a.getTimestamp(this.f6179b);
            if (timestamp) {
                long j2 = this.f6179b.framePosition;
                long j4 = this.f6181d;
                if (j4 > j2) {
                    if (this.f6183f) {
                        this.f6184g += j4;
                        this.f6183f = false;
                    } else {
                        this.f6180c++;
                    }
                }
                this.f6181d = j2;
                this.f6182e = j2 + this.f6184g + (this.f6180c << 32);
            }
            return timestamp;
        }
    }

    public f(AudioTrack audioTrack) {
        this.a = new a(audioTrack);
        h();
    }

    private void i(int i4) {
        this.f6174b = i4;
        if (i4 == 0) {
            this.f6177e = 0L;
            this.f6178f = -1L;
            this.f6175c = System.nanoTime() / 1000;
            this.f6176d = 10000L;
            return;
        }
        if (i4 == 1) {
            this.f6176d = 10000L;
            return;
        }
        if (i4 == 2 || i4 == 3) {
            this.f6176d = 10000000L;
        } else {
            if (i4 != 4) {
                throw new IllegalStateException();
            }
            this.f6176d = 500000L;
        }
    }

    public void a() {
        if (this.f6174b == 4) {
            h();
        }
    }

    public void b() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public long c() {
        a aVar = this.a;
        if (aVar != null) {
            return aVar.b();
        }
        return -1L;
    }

    public long d() {
        a aVar = this.a;
        if (aVar != null) {
            return aVar.c();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f6174b == 2;
    }

    public boolean f(long j2) {
        a aVar = this.a;
        if (aVar == null || j2 - this.f6177e < this.f6176d) {
            return false;
        }
        this.f6177e = j2;
        boolean d3 = aVar.d();
        int i4 = this.f6174b;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (d3) {
                        h();
                    }
                } else if (!d3) {
                    h();
                }
            } else if (!d3) {
                h();
            } else if (this.a.b() > this.f6178f) {
                i(2);
            }
        } else if (d3) {
            if (this.a.c() < this.f6175c) {
                return false;
            }
            this.f6178f = this.a.b();
            i(1);
        } else if (j2 - this.f6175c > 500000) {
            i(3);
        }
        return d3;
    }

    public void g() {
        i(4);
    }

    public void h() {
        if (this.a != null) {
            i(0);
        }
    }
}
