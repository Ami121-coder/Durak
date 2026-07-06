package androidx.media3.exoplayer.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.badlogic.gdx.Input;

/* loaded from: classes.dex */
final class b implements SensorEventListener {
    private final float[] a = new float[16];

    /* renamed from: b, reason: collision with root package name */
    private final float[] f7316b = new float[16];

    /* renamed from: c, reason: collision with root package name */
    private final float[] f7317c = new float[16];

    /* renamed from: d, reason: collision with root package name */
    private final float[] f7318d = new float[3];

    /* renamed from: e, reason: collision with root package name */
    private final Display f7319e;

    /* renamed from: f, reason: collision with root package name */
    private final a[] f7320f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7321g;

    /* loaded from: classes.dex */
    public interface a {
        void a(float[] fArr, float f4);
    }

    public b(Display display, a... aVarArr) {
        this.f7319e = display;
        this.f7320f = aVarArr;
    }

    private float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, Input.Keys.F1, this.f7316b);
        SensorManager.getOrientation(this.f7316b, this.f7318d);
        return this.f7318d[2];
    }

    private void b(float[] fArr, float f4) {
        for (a aVar : this.f7320f) {
            aVar.a(fArr, f4);
        }
    }

    private void c(float[] fArr) {
        if (!this.f7321g) {
            androidx.media3.exoplayer.video.spherical.a.a(this.f7317c, fArr);
            this.f7321g = true;
        }
        float[] fArr2 = this.f7316b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f7316b, 0, this.f7317c, 0);
    }

    private void d(float[] fArr, int i4) {
        if (i4 != 0) {
            int i5 = Input.Keys.CONTROL_LEFT;
            int i6 = 1;
            if (i4 == 1) {
                i6 = 129;
                i5 = 2;
            } else if (i4 == 2) {
                i6 = 130;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException();
                }
                i5 = 130;
            }
            float[] fArr2 = this.f7316b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f7316b, i5, i6, fArr);
        }
    }

    private static void e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.a, sensorEvent.values);
        d(this.a, this.f7319e.getRotation());
        float a3 = a(this.a);
        e(this.a);
        c(this.a);
        b(this.a, a3);
    }
}
