package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: b, reason: collision with root package name */
    private TypedValue f2680b;

    /* renamed from: c, reason: collision with root package name */
    private TypedValue f2681c;

    /* renamed from: d, reason: collision with root package name */
    private TypedValue f2682d;

    /* renamed from: e, reason: collision with root package name */
    private TypedValue f2683e;

    /* renamed from: f, reason: collision with root package name */
    private TypedValue f2684f;

    /* renamed from: g, reason: collision with root package name */
    private TypedValue f2685g;

    /* renamed from: h, reason: collision with root package name */
    private final Rect f2686h;

    /* renamed from: i, reason: collision with root package name */
    private a f2687i;

    /* loaded from: classes.dex */
    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f2686h = new Rect();
    }

    public void a(int i4, int i5, int i6, int i7) {
        this.f2686h.set(i4, i5, i6, i7);
        if (isLaidOut()) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f2684f == null) {
            this.f2684f = new TypedValue();
        }
        return this.f2684f;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f2685g == null) {
            this.f2685g = new TypedValue();
        }
        return this.f2685g;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f2682d == null) {
            this.f2682d = new TypedValue();
        }
        return this.f2682d;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f2683e == null) {
            this.f2683e = new TypedValue();
        }
        return this.f2683e;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f2680b == null) {
            this.f2680b = new TypedValue();
        }
        return this.f2680b;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f2681c == null) {
            this.f2681c = new TypedValue();
        }
        return this.f2681c;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f2687i;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f2687i;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ae  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(a aVar) {
        this.f2687i = aVar;
    }
}
