package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.p;
import androidx.constraintlayout.widget.e;
import com.badlogic.gdx.net.HttpStatus;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class Carousel extends MotionHelper {
    private int A;
    private int B;
    private float C;
    private int D;
    private int E;
    int F;
    Runnable G;

    /* renamed from: o, reason: collision with root package name */
    private final ArrayList f3512o;

    /* renamed from: p, reason: collision with root package name */
    private int f3513p;

    /* renamed from: q, reason: collision with root package name */
    private int f3514q;

    /* renamed from: r, reason: collision with root package name */
    private MotionLayout f3515r;

    /* renamed from: s, reason: collision with root package name */
    private int f3516s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f3517t;

    /* renamed from: u, reason: collision with root package name */
    private int f3518u;

    /* renamed from: v, reason: collision with root package name */
    private int f3519v;

    /* renamed from: w, reason: collision with root package name */
    private int f3520w;

    /* renamed from: x, reason: collision with root package name */
    private int f3521x;

    /* renamed from: y, reason: collision with root package name */
    private float f3522y;

    /* renamed from: z, reason: collision with root package name */
    private int f3523z;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Carousel.this.f3515r.setProgress(0.0f);
            Carousel.this.K();
            Carousel.I(Carousel.this);
            int unused = Carousel.this.f3514q;
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3512o = new ArrayList();
        this.f3513p = 0;
        this.f3514q = 0;
        this.f3516s = -1;
        this.f3517t = false;
        this.f3518u = -1;
        this.f3519v = -1;
        this.f3520w = -1;
        this.f3521x = -1;
        this.f3522y = 0.9f;
        this.f3523z = 0;
        this.A = 4;
        this.B = 1;
        this.C = 2.0f;
        this.D = -1;
        this.E = HttpStatus.SC_OK;
        this.F = -1;
        this.G = new a();
        J(context, attributeSet);
    }

    public Carousel(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3512o = new ArrayList();
        this.f3513p = 0;
        this.f3514q = 0;
        this.f3516s = -1;
        this.f3517t = false;
        this.f3518u = -1;
        this.f3519v = -1;
        this.f3520w = -1;
        this.f3521x = -1;
        this.f3522y = 0.9f;
        this.f3523z = 0;
        this.A = 4;
        this.B = 1;
        this.C = 2.0f;
        this.D = -1;
        this.E = HttpStatus.SC_OK;
        this.F = -1;
        this.G = new a();
        J(context, attributeSet);
    }

    static /* synthetic */ b I(Carousel carousel) {
        carousel.getClass();
        return null;
    }

    private void J(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.f4277d) {
                    this.f3516s = obtainStyledAttributes.getResourceId(index, this.f3516s);
                } else if (index == e.f4268b) {
                    this.f3518u = obtainStyledAttributes.getResourceId(index, this.f3518u);
                } else if (index == e.f4281e) {
                    this.f3519v = obtainStyledAttributes.getResourceId(index, this.f3519v);
                } else if (index == e.f4273c) {
                    this.A = obtainStyledAttributes.getInt(index, this.A);
                } else if (index == e.f4296h) {
                    this.f3520w = obtainStyledAttributes.getResourceId(index, this.f3520w);
                } else if (index == e.f4291g) {
                    this.f3521x = obtainStyledAttributes.getResourceId(index, this.f3521x);
                } else if (index == e.f4306j) {
                    this.f3522y = obtainStyledAttributes.getFloat(index, this.f3522y);
                } else if (index == e.f4301i) {
                    this.B = obtainStyledAttributes.getInt(index, this.B);
                } else if (index == e.f4310k) {
                    this.C = obtainStyledAttributes.getFloat(index, this.C);
                } else if (index == e.f4286f) {
                    this.f3517t = obtainStyledAttributes.getBoolean(index, this.f3517t);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.i
    public void a(MotionLayout motionLayout, int i4, int i5, float f4) {
        this.F = i4;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.i
    public void b(MotionLayout motionLayout, int i4) {
        int i5 = this.f3514q;
        this.f3513p = i5;
        if (i4 == this.f3521x) {
            this.f3514q = i5 + 1;
        } else if (i4 == this.f3520w) {
            this.f3514q = i5 - 1;
        }
        if (!this.f3517t) {
            throw null;
        }
        throw null;
    }

    public int getCount() {
        return 0;
    }

    public int getCurrentIndex() {
        return this.f3514q;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            this.f3512o.clear();
            for (int i4 = 0; i4 < this.f4047c; i4++) {
                int i5 = this.f4046b[i4];
                View p4 = motionLayout.p(i5);
                if (this.f3516s == i5) {
                    this.f3523z = i4;
                }
                this.f3512o.add(p4);
            }
            this.f3515r = motionLayout;
            if (this.B == 2) {
                p.b q02 = motionLayout.q0(this.f3519v);
                if (q02 != null) {
                    q02.G(5);
                }
                p.b q03 = this.f3515r.q0(this.f3518u);
                if (q03 != null) {
                    q03.G(5);
                }
            }
            K();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3512o.clear();
    }

    public void setAdapter(b bVar) {
    }

    public void setInfinite(boolean z4) {
        this.f3517t = z4;
    }
}
