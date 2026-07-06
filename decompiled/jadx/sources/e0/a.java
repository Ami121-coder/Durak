package e0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: b, reason: collision with root package name */
    private final int f8912b;

    /* renamed from: c, reason: collision with root package name */
    private final w f8913c;

    /* renamed from: d, reason: collision with root package name */
    private final int f8914d;

    public a(int i4, w wVar, int i5) {
        this.f8912b = i4;
        this.f8913c = wVar;
        this.f8914d = i5;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f8912b);
        this.f8913c.b0(this.f8914d, bundle);
    }
}
