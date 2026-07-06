package androidx.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.media3.exoplayer.video.spherical.b;

/* loaded from: classes.dex */
final class h extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, b.a {

    /* renamed from: d, reason: collision with root package name */
    private final a f7360d;

    /* renamed from: e, reason: collision with root package name */
    private final float f7361e;

    /* renamed from: f, reason: collision with root package name */
    private final GestureDetector f7362f;

    /* renamed from: b, reason: collision with root package name */
    private final PointF f7358b = new PointF();

    /* renamed from: c, reason: collision with root package name */
    private final PointF f7359c = new PointF();

    /* renamed from: g, reason: collision with root package name */
    private volatile float f7363g = 3.1415927f;

    /* loaded from: classes.dex */
    public interface a {
        void b(PointF pointF);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    public h(Context context, a aVar, float f4) {
        this.f7360d = aVar;
        this.f7361e = f4;
        this.f7362f = new GestureDetector(context, this);
    }

    @Override // androidx.media3.exoplayer.video.spherical.b.a
    public void a(float[] fArr, float f4) {
        this.f7363g = -f4;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f7358b.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f4, float f5) {
        float x4 = (motionEvent2.getX() - this.f7358b.x) / this.f7361e;
        float y4 = motionEvent2.getY();
        PointF pointF = this.f7358b;
        float f6 = (y4 - pointF.y) / this.f7361e;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d3 = this.f7363g;
        float cos = (float) Math.cos(d3);
        float sin = (float) Math.sin(d3);
        PointF pointF2 = this.f7359c;
        pointF2.x -= (cos * x4) - (sin * f6);
        float f7 = pointF2.y + (sin * x4) + (cos * f6);
        pointF2.y = f7;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f7));
        this.f7360d.b(this.f7359c);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f7360d.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f7362f.onTouchEvent(motionEvent);
    }
}
