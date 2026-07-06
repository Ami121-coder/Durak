package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* loaded from: classes.dex */
public abstract class j extends ReplacementSpan {

    /* renamed from: c, reason: collision with root package name */
    private final p f5209c;

    /* renamed from: b, reason: collision with root package name */
    private final Paint.FontMetricsInt f5208b = new Paint.FontMetricsInt();

    /* renamed from: d, reason: collision with root package name */
    private short f5210d = -1;

    /* renamed from: e, reason: collision with root package name */
    private short f5211e = -1;

    /* renamed from: f, reason: collision with root package name */
    private float f5212f = 1.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(p pVar) {
        d0.g.g(pVar, "rasterizer cannot be null");
        this.f5209c = pVar;
    }

    public final p a() {
        return this.f5209c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b() {
        return this.f5210d;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f5208b);
        Paint.FontMetricsInt fontMetricsInt2 = this.f5208b;
        this.f5212f = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f5209c.e();
        this.f5211e = (short) (this.f5209c.e() * this.f5212f);
        short i6 = (short) (this.f5209c.i() * this.f5212f);
        this.f5210d = i6;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f5208b;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return i6;
    }
}
