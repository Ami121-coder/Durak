package androidx.core.view;

import android.view.MotionEvent;

/* loaded from: classes.dex */
class v0 {
    private final float[] a = new float[20];

    /* renamed from: b, reason: collision with root package name */
    private final long[] f4706b = new long[20];

    /* renamed from: c, reason: collision with root package name */
    private float f4707c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    private int f4708d = 0;

    /* renamed from: e, reason: collision with root package name */
    private int f4709e = 0;

    private void b() {
        this.f4708d = 0;
        this.f4707c = 0.0f;
    }

    private float e() {
        long[] jArr;
        long j2;
        int i4 = this.f4708d;
        if (i4 < 2) {
            return 0.0f;
        }
        int i5 = this.f4709e;
        int i6 = ((i5 + 20) - (i4 - 1)) % 20;
        long j4 = this.f4706b[i5];
        while (true) {
            jArr = this.f4706b;
            j2 = jArr[i6];
            if (j4 - j2 <= 100) {
                break;
            }
            this.f4708d--;
            i6 = (i6 + 1) % 20;
        }
        int i7 = this.f4708d;
        if (i7 < 2) {
            return 0.0f;
        }
        if (i7 == 2) {
            int i8 = (i6 + 1) % 20;
            long j5 = jArr[i8];
            if (j2 == j5) {
                return 0.0f;
            }
            return this.a[i8] / ((float) (j5 - j2));
        }
        float f4 = 0.0f;
        int i9 = 0;
        for (int i10 = 0; i10 < this.f4708d - 1; i10++) {
            int i11 = i10 + i6;
            long[] jArr2 = this.f4706b;
            long j6 = jArr2[i11 % 20];
            int i12 = (i11 + 1) % 20;
            if (jArr2[i12] != j6) {
                i9++;
                float f5 = f(f4);
                float f6 = this.a[i12] / ((float) (this.f4706b[i12] - j6));
                f4 += (f6 - f5) * Math.abs(f6);
                if (i9 == 1) {
                    f4 *= 0.5f;
                }
            }
        }
        return f(f4);
    }

    private static float f(float f4) {
        return (f4 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f4) * 2.0f));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f4708d != 0 && eventTime - this.f4706b[this.f4709e] > 40) {
            b();
        }
        int i4 = (this.f4709e + 1) % 20;
        this.f4709e = i4;
        int i5 = this.f4708d;
        if (i5 != 20) {
            this.f4708d = i5 + 1;
        }
        this.a[i4] = motionEvent.getAxisValue(26);
        this.f4706b[this.f4709e] = eventTime;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int i4, float f4) {
        float e4 = e() * i4;
        this.f4707c = e4;
        if (e4 < (-Math.abs(f4))) {
            this.f4707c = -Math.abs(f4);
        } else if (this.f4707c > Math.abs(f4)) {
            this.f4707c = Math.abs(f4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float d(int i4) {
        if (i4 != 26) {
            return 0.0f;
        }
        return this.f4707c;
    }
}
