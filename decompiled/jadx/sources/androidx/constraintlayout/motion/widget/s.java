package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.p;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class s {
    private int a;

    /* renamed from: e, reason: collision with root package name */
    int f3898e;

    /* renamed from: f, reason: collision with root package name */
    g f3899f;

    /* renamed from: g, reason: collision with root package name */
    b.a f3900g;

    /* renamed from: j, reason: collision with root package name */
    private int f3903j;

    /* renamed from: k, reason: collision with root package name */
    private String f3904k;

    /* renamed from: o, reason: collision with root package name */
    Context f3908o;

    /* renamed from: b, reason: collision with root package name */
    private int f3895b = -1;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3896c = false;

    /* renamed from: d, reason: collision with root package name */
    private int f3897d = 0;

    /* renamed from: h, reason: collision with root package name */
    private int f3901h = -1;

    /* renamed from: i, reason: collision with root package name */
    private int f3902i = -1;

    /* renamed from: l, reason: collision with root package name */
    private int f3905l = 0;

    /* renamed from: m, reason: collision with root package name */
    private String f3906m = null;

    /* renamed from: n, reason: collision with root package name */
    private int f3907n = -1;

    /* renamed from: p, reason: collision with root package name */
    private int f3909p = -1;

    /* renamed from: q, reason: collision with root package name */
    private int f3910q = -1;

    /* renamed from: r, reason: collision with root package name */
    private int f3911r = -1;

    /* renamed from: s, reason: collision with root package name */
    private int f3912s = -1;

    /* renamed from: t, reason: collision with root package name */
    private int f3913t = -1;

    /* renamed from: u, reason: collision with root package name */
    private int f3914u = -1;

    /* renamed from: v, reason: collision with root package name */
    private int f3915v = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Interpolator {
        final /* synthetic */ s.c a;

        a(s.c cVar) {
            this.a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f4) {
            return (float) this.a.a(f4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3917b;

        /* renamed from: c, reason: collision with root package name */
        long f3918c;

        /* renamed from: d, reason: collision with root package name */
        m f3919d;

        /* renamed from: e, reason: collision with root package name */
        int f3920e;

        /* renamed from: f, reason: collision with root package name */
        int f3921f;

        /* renamed from: h, reason: collision with root package name */
        t f3923h;

        /* renamed from: i, reason: collision with root package name */
        Interpolator f3924i;

        /* renamed from: k, reason: collision with root package name */
        float f3926k;

        /* renamed from: l, reason: collision with root package name */
        float f3927l;

        /* renamed from: m, reason: collision with root package name */
        long f3928m;

        /* renamed from: o, reason: collision with root package name */
        boolean f3930o;

        /* renamed from: g, reason: collision with root package name */
        s.d f3922g = new s.d();

        /* renamed from: j, reason: collision with root package name */
        boolean f3925j = false;

        /* renamed from: n, reason: collision with root package name */
        Rect f3929n = new Rect();

        b(t tVar, m mVar, int i4, int i5, int i6, Interpolator interpolator, int i7, int i8) {
            this.f3930o = false;
            this.f3923h = tVar;
            this.f3919d = mVar;
            this.f3920e = i4;
            this.f3921f = i5;
            long nanoTime = System.nanoTime();
            this.f3918c = nanoTime;
            this.f3928m = nanoTime;
            this.f3923h.b(this);
            this.f3924i = interpolator;
            this.a = i7;
            this.f3917b = i8;
            if (i6 == 3) {
                this.f3930o = true;
            }
            this.f3927l = i4 == 0 ? Float.MAX_VALUE : 1.0f / i4;
            a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            if (this.f3925j) {
                c();
            } else {
                b();
            }
        }

        void b() {
            long nanoTime = System.nanoTime();
            long j2 = nanoTime - this.f3928m;
            this.f3928m = nanoTime;
            float f4 = this.f3926k + (((float) (j2 * 1.0E-6d)) * this.f3927l);
            this.f3926k = f4;
            if (f4 >= 1.0f) {
                this.f3926k = 1.0f;
            }
            Interpolator interpolator = this.f3924i;
            float interpolation = interpolator == null ? this.f3926k : interpolator.getInterpolation(this.f3926k);
            m mVar = this.f3919d;
            boolean x4 = mVar.x(mVar.f3782b, interpolation, nanoTime, this.f3922g);
            if (this.f3926k >= 1.0f) {
                if (this.a != -1) {
                    this.f3919d.v().setTag(this.a, Long.valueOf(System.nanoTime()));
                }
                if (this.f3917b != -1) {
                    this.f3919d.v().setTag(this.f3917b, null);
                }
                if (!this.f3930o) {
                    this.f3923h.g(this);
                }
            }
            if (this.f3926k < 1.0f || x4) {
                this.f3923h.e();
            }
        }

        void c() {
            long nanoTime = System.nanoTime();
            long j2 = nanoTime - this.f3928m;
            this.f3928m = nanoTime;
            float f4 = this.f3926k - (((float) (j2 * 1.0E-6d)) * this.f3927l);
            this.f3926k = f4;
            if (f4 < 0.0f) {
                this.f3926k = 0.0f;
            }
            Interpolator interpolator = this.f3924i;
            float interpolation = interpolator == null ? this.f3926k : interpolator.getInterpolation(this.f3926k);
            m mVar = this.f3919d;
            boolean x4 = mVar.x(mVar.f3782b, interpolation, nanoTime, this.f3922g);
            if (this.f3926k <= 0.0f) {
                if (this.a != -1) {
                    this.f3919d.v().setTag(this.a, Long.valueOf(System.nanoTime()));
                }
                if (this.f3917b != -1) {
                    this.f3919d.v().setTag(this.f3917b, null);
                }
                this.f3923h.g(this);
            }
            if (this.f3926k > 0.0f || x4) {
                this.f3923h.e();
            }
        }

        public void d(int i4, float f4, float f5) {
            if (i4 == 1) {
                if (this.f3925j) {
                    return;
                }
                e(true);
            } else {
                if (i4 != 2) {
                    return;
                }
                this.f3919d.v().getHitRect(this.f3929n);
                if (this.f3929n.contains((int) f4, (int) f5) || this.f3925j) {
                    return;
                }
                e(true);
            }
        }

        void e(boolean z4) {
            int i4;
            this.f3925j = z4;
            if (z4 && (i4 = this.f3921f) != -1) {
                this.f3927l = i4 == 0 ? Float.MAX_VALUE : 1.0f / i4;
            }
            this.f3923h.e();
            this.f3928m = System.nanoTime();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(Context context, XmlPullParser xmlPullParser) {
        char c2;
        this.f3908o = context;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (name.equals("ConstraintOverride")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 366511058:
                            if (name.equals("CustomMethod")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 1791837707:
                            if (name.equals("CustomAttribute")) {
                                c2 = 3;
                                break;
                            }
                            break;
                    }
                    c2 = 65535;
                    if (c2 == 0) {
                        l(context, xmlPullParser);
                    } else if (c2 == 1) {
                        this.f3899f = new g(context, xmlPullParser);
                    } else if (c2 == 2) {
                        this.f3900g = androidx.constraintlayout.widget.b.m(context, xmlPullParser);
                    } else if (c2 == 3 || c2 == 4) {
                        ConstraintAttribute.i(context, xmlPullParser, this.f3900g.f4176g);
                    } else {
                        Log.e("ViewTransition", androidx.constraintlayout.motion.widget.a.a() + " unknown tag " + name);
                        StringBuilder sb = new StringBuilder();
                        sb.append(".xml:");
                        sb.append(xmlPullParser.getLineNumber());
                        Log.e("ViewTransition", sb.toString());
                    }
                } else if (eventType == 3 && "ViewTransition".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e4) {
            Log.e("ViewTransition", "Error parsing XML resource", e4);
        } catch (XmlPullParserException e5) {
            Log.e("ViewTransition", "Error parsing XML resource", e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(View[] viewArr) {
        if (this.f3909p != -1) {
            for (View view : viewArr) {
                view.setTag(this.f3909p, Long.valueOf(System.nanoTime()));
            }
        }
        if (this.f3910q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(this.f3910q, null);
            }
        }
    }

    private void l(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.e.pb);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = obtainStyledAttributes.getIndex(i4);
            if (index == androidx.constraintlayout.widget.e.qb) {
                this.a = obtainStyledAttributes.getResourceId(index, this.a);
            } else if (index == androidx.constraintlayout.widget.e.yb) {
                if (MotionLayout.f3581e1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.f3903j);
                    this.f3903j = resourceId;
                    if (resourceId == -1) {
                        this.f3904k = obtainStyledAttributes.getString(index);
                    }
                } else if (obtainStyledAttributes.peekValue(index).type == 3) {
                    this.f3904k = obtainStyledAttributes.getString(index);
                } else {
                    this.f3903j = obtainStyledAttributes.getResourceId(index, this.f3903j);
                }
            } else if (index == androidx.constraintlayout.widget.e.zb) {
                this.f3895b = obtainStyledAttributes.getInt(index, this.f3895b);
            } else if (index == androidx.constraintlayout.widget.e.Cb) {
                this.f3896c = obtainStyledAttributes.getBoolean(index, this.f3896c);
            } else if (index == androidx.constraintlayout.widget.e.Ab) {
                this.f3897d = obtainStyledAttributes.getInt(index, this.f3897d);
            } else if (index == androidx.constraintlayout.widget.e.ub) {
                this.f3901h = obtainStyledAttributes.getInt(index, this.f3901h);
            } else if (index == androidx.constraintlayout.widget.e.Db) {
                this.f3902i = obtainStyledAttributes.getInt(index, this.f3902i);
            } else if (index == androidx.constraintlayout.widget.e.Eb) {
                this.f3898e = obtainStyledAttributes.getInt(index, this.f3898e);
            } else if (index == androidx.constraintlayout.widget.e.xb) {
                int i5 = obtainStyledAttributes.peekValue(index).type;
                if (i5 == 1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                    this.f3907n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f3905l = -2;
                    }
                } else if (i5 == 3) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f3906m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f3905l = -1;
                    } else {
                        this.f3907n = obtainStyledAttributes.getResourceId(index, -1);
                        this.f3905l = -2;
                    }
                } else {
                    this.f3905l = obtainStyledAttributes.getInteger(index, this.f3905l);
                }
            } else if (index == androidx.constraintlayout.widget.e.Bb) {
                this.f3909p = obtainStyledAttributes.getResourceId(index, this.f3909p);
            } else if (index == androidx.constraintlayout.widget.e.tb) {
                this.f3910q = obtainStyledAttributes.getResourceId(index, this.f3910q);
            } else if (index == androidx.constraintlayout.widget.e.wb) {
                this.f3911r = obtainStyledAttributes.getResourceId(index, this.f3911r);
            } else if (index == androidx.constraintlayout.widget.e.vb) {
                this.f3912s = obtainStyledAttributes.getResourceId(index, this.f3912s);
            } else if (index == androidx.constraintlayout.widget.e.sb) {
                this.f3914u = obtainStyledAttributes.getResourceId(index, this.f3914u);
            } else if (index == androidx.constraintlayout.widget.e.rb) {
                this.f3913t = obtainStyledAttributes.getInteger(index, this.f3913t);
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void n(p.b bVar, View view) {
        int i4 = this.f3901h;
        if (i4 != -1) {
            bVar.E(i4);
        }
        bVar.H(this.f3897d);
        bVar.F(this.f3905l, this.f3906m, this.f3907n);
        int id = view.getId();
        g gVar = this.f3899f;
        if (gVar != null) {
            ArrayList d3 = gVar.d(-1);
            g gVar2 = new g();
            Iterator it = d3.iterator();
            while (it.hasNext()) {
                gVar2.c(((d) it.next()).clone().i(id));
            }
            bVar.t(gVar2);
        }
    }

    void b(t tVar, MotionLayout motionLayout, View view) {
        m mVar = new m(view);
        mVar.B(view);
        this.f3899f.a(mVar);
        mVar.I(motionLayout.getWidth(), motionLayout.getHeight(), this.f3901h, System.nanoTime());
        new b(tVar, mVar, this.f3901h, this.f3902i, this.f3895b, f(motionLayout.getContext()), this.f3909p, this.f3910q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(t tVar, MotionLayout motionLayout, int i4, androidx.constraintlayout.widget.b bVar, final View... viewArr) {
        if (this.f3896c) {
            return;
        }
        int i5 = this.f3898e;
        if (i5 == 2) {
            b(tVar, motionLayout, viewArr[0]);
            return;
        }
        if (i5 == 1) {
            for (int i6 : motionLayout.getConstraintSetIds()) {
                if (i6 != i4) {
                    androidx.constraintlayout.widget.b o02 = motionLayout.o0(i6);
                    for (View view : viewArr) {
                        b.a u2 = o02.u(view.getId());
                        b.a aVar = this.f3900g;
                        if (aVar != null) {
                            aVar.d(u2);
                            u2.f4176g.putAll(this.f3900g.f4176g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
        bVar2.p(bVar);
        for (View view2 : viewArr) {
            b.a u4 = bVar2.u(view2.getId());
            b.a aVar2 = this.f3900g;
            if (aVar2 != null) {
                aVar2.d(u4);
                u4.f4176g.putAll(this.f3900g.f4176g);
            }
        }
        motionLayout.M0(i4, bVar2);
        int i7 = androidx.constraintlayout.widget.d.f4263b;
        motionLayout.M0(i7, bVar);
        motionLayout.A0(i7, -1, -1);
        p.b bVar3 = new p.b(-1, motionLayout.A, i7, i4);
        for (View view3 : viewArr) {
            n(bVar3, view3);
        }
        motionLayout.setTransition(bVar3);
        motionLayout.G0(new Runnable() { // from class: androidx.constraintlayout.motion.widget.r
            @Override // java.lang.Runnable
            public final void run() {
                s.this.j(viewArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(View view) {
        int i4 = this.f3911r;
        boolean z4 = i4 == -1 || view.getTag(i4) != null;
        int i5 = this.f3912s;
        return z4 && (i5 == -1 || view.getTag(i5) == null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.a;
    }

    Interpolator f(Context context) {
        int i4 = this.f3905l;
        if (i4 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f3907n);
        }
        if (i4 == -1) {
            return new a(s.c.c(this.f3906m));
        }
        if (i4 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i4 == 1) {
            return new AccelerateInterpolator();
        }
        if (i4 == 2) {
            return new DecelerateInterpolator();
        }
        if (i4 == 4) {
            return new BounceInterpolator();
        }
        if (i4 == 5) {
            return new OvershootInterpolator();
        }
        if (i4 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public int g() {
        return this.f3913t;
    }

    public int h() {
        return this.f3914u;
    }

    public int i() {
        return this.f3895b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean k(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f3903j == -1 && this.f3904k == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.f3903j) {
            return true;
        }
        return this.f3904k != null && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (str = ((ConstraintLayout.LayoutParams) view.getLayoutParams()).f4084c0) != null && str.matches(this.f3904k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean m(int i4) {
        int i5 = this.f3895b;
        return i5 == 1 ? i4 == 0 : i5 == 2 ? i4 == 1 : i5 == 3 && i4 == 0;
    }

    public String toString() {
        return "ViewTransition(" + androidx.constraintlayout.motion.widget.a.c(this.f3908o, this.a) + ")";
    }
}
