package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.e;
import com.badlogic.gdx.net.HttpStatus;

/* loaded from: classes.dex */
public class MockView extends View {

    /* renamed from: b, reason: collision with root package name */
    private Paint f3979b;

    /* renamed from: c, reason: collision with root package name */
    private Paint f3980c;

    /* renamed from: d, reason: collision with root package name */
    private Paint f3981d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f3982e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f3983f;

    /* renamed from: g, reason: collision with root package name */
    protected String f3984g;

    /* renamed from: h, reason: collision with root package name */
    private Rect f3985h;

    /* renamed from: i, reason: collision with root package name */
    private int f3986i;

    /* renamed from: j, reason: collision with root package name */
    private int f3987j;

    /* renamed from: k, reason: collision with root package name */
    private int f3988k;

    /* renamed from: l, reason: collision with root package name */
    private int f3989l;

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3979b = new Paint();
        this.f3980c = new Paint();
        this.f3981d = new Paint();
        this.f3982e = true;
        this.f3983f = true;
        this.f3984g = null;
        this.f3985h = new Rect();
        this.f3986i = Color.argb(255, 0, 0, 0);
        this.f3987j = Color.argb(255, HttpStatus.SC_OK, HttpStatus.SC_OK, HttpStatus.SC_OK);
        this.f3988k = Color.argb(255, 50, 50, 50);
        this.f3989l = 4;
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3979b = new Paint();
        this.f3980c = new Paint();
        this.f3981d = new Paint();
        this.f3982e = true;
        this.f3983f = true;
        this.f3984g = null;
        this.f3985h = new Rect();
        this.f3986i = Color.argb(255, 0, 0, 0);
        this.f3987j = Color.argb(255, HttpStatus.SC_OK, HttpStatus.SC_OK, HttpStatus.SC_OK);
        this.f3988k = Color.argb(255, 50, 50, 50);
        this.f3989l = 4;
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.M8);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.O8) {
                    this.f3984g = obtainStyledAttributes.getString(index);
                } else if (index == e.R8) {
                    this.f3982e = obtainStyledAttributes.getBoolean(index, this.f3982e);
                } else if (index == e.N8) {
                    this.f3986i = obtainStyledAttributes.getColor(index, this.f3986i);
                } else if (index == e.P8) {
                    this.f3988k = obtainStyledAttributes.getColor(index, this.f3988k);
                } else if (index == e.Q8) {
                    this.f3987j = obtainStyledAttributes.getColor(index, this.f3987j);
                } else if (index == e.S8) {
                    this.f3983f = obtainStyledAttributes.getBoolean(index, this.f3983f);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f3984g == null) {
            try {
                this.f3984g = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.f3979b.setColor(this.f3986i);
        this.f3979b.setAntiAlias(true);
        this.f3980c.setColor(this.f3987j);
        this.f3980c.setAntiAlias(true);
        this.f3981d.setColor(this.f3988k);
        this.f3989l = Math.round(this.f3989l * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f3982e) {
            width--;
            height--;
            float f4 = width;
            float f5 = height;
            canvas.drawLine(0.0f, 0.0f, f4, f5, this.f3979b);
            canvas.drawLine(0.0f, f5, f4, 0.0f, this.f3979b);
            canvas.drawLine(0.0f, 0.0f, f4, 0.0f, this.f3979b);
            canvas.drawLine(f4, 0.0f, f4, f5, this.f3979b);
            canvas.drawLine(f4, f5, 0.0f, f5, this.f3979b);
            canvas.drawLine(0.0f, f5, 0.0f, 0.0f, this.f3979b);
        }
        String str = this.f3984g;
        if (str == null || !this.f3983f) {
            return;
        }
        this.f3980c.getTextBounds(str, 0, str.length(), this.f3985h);
        float width2 = (width - this.f3985h.width()) / 2.0f;
        float height2 = ((height - this.f3985h.height()) / 2.0f) + this.f3985h.height();
        this.f3985h.offset((int) width2, (int) height2);
        Rect rect = this.f3985h;
        int i4 = rect.left;
        int i5 = this.f3989l;
        rect.set(i4 - i5, rect.top - i5, rect.right + i5, rect.bottom + i5);
        canvas.drawRect(this.f3985h, this.f3981d);
        canvas.drawText(this.f3984g, width2, height2, this.f3980c);
    }
}
