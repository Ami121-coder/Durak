package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import io.appmetrica.analytics.AppMetricaDefaultValues;

/* loaded from: classes.dex */
public class o {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final p f4691b;

    /* renamed from: c, reason: collision with root package name */
    private final b f4692c;

    /* renamed from: d, reason: collision with root package name */
    private final a f4693d;

    /* renamed from: e, reason: collision with root package name */
    private VelocityTracker f4694e;

    /* renamed from: f, reason: collision with root package name */
    private float f4695f;

    /* renamed from: g, reason: collision with root package name */
    private int f4696g;

    /* renamed from: h, reason: collision with root package name */
    private int f4697h;

    /* renamed from: i, reason: collision with root package name */
    private int f4698i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f4699j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i4);
    }

    public o(Context context, p pVar) {
        this(context, pVar, new b() { // from class: androidx.core.view.m
            @Override // androidx.core.view.o.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i4) {
                o.c(context2, iArr, motionEvent, i4);
            }
        }, new a() { // from class: androidx.core.view.n
            @Override // androidx.core.view.o.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i4) {
                float f4;
                f4 = o.f(velocityTracker, motionEvent, i4);
                return f4;
            }
        });
    }

    o(Context context, p pVar, b bVar, a aVar) {
        this.f4696g = -1;
        this.f4697h = -1;
        this.f4698i = -1;
        this.f4699j = new int[]{Integer.MAX_VALUE, 0};
        this.a = context;
        this.f4691b = pVar;
        this.f4692c = bVar;
        this.f4693d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i4) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = b1.i(context, viewConfiguration, motionEvent.getDeviceId(), i4, motionEvent.getSource());
        iArr[1] = b1.h(context, viewConfiguration, motionEvent.getDeviceId(), i4, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i4) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f4697h == source && this.f4698i == deviceId && this.f4696g == i4) {
            return false;
        }
        this.f4692c.a(this.a, this.f4699j, motionEvent, i4);
        this.f4697h = source;
        this.f4698i = deviceId;
        this.f4696g = i4;
        return true;
    }

    private float e(MotionEvent motionEvent, int i4) {
        if (this.f4694e == null) {
            this.f4694e = VelocityTracker.obtain();
        }
        return this.f4693d.a(this.f4694e, motionEvent, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i4) {
        u0.a(velocityTracker, motionEvent);
        u0.b(velocityTracker, AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT);
        return u0.d(velocityTracker, i4);
    }

    public void g(MotionEvent motionEvent, int i4) {
        boolean d3 = d(motionEvent, i4);
        if (this.f4699j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f4694e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f4694e = null;
                return;
            }
            return;
        }
        float e4 = e(motionEvent, i4) * this.f4691b.b();
        float signum = Math.signum(e4);
        if (d3 || (signum != Math.signum(this.f4695f) && signum != 0.0f)) {
            this.f4691b.c();
        }
        float abs = Math.abs(e4);
        int[] iArr = this.f4699j;
        if (abs < iArr[0]) {
            return;
        }
        float max = Math.max(-r6, Math.min(e4, iArr[1]));
        this.f4695f = this.f4691b.a(max) ? max : 0.0f;
    }
}
