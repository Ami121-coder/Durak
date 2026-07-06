package i0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: j, reason: collision with root package name */
    private int f9473j;

    /* renamed from: k, reason: collision with root package name */
    private int f9474k;

    /* renamed from: l, reason: collision with root package name */
    private LayoutInflater f9475l;

    public c(Context context, int i4, Cursor cursor, boolean z4) {
        super(context, cursor, z4);
        this.f9474k = i4;
        this.f9473j = i4;
        this.f9475l = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // i0.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f9475l.inflate(this.f9474k, viewGroup, false);
    }

    @Override // i0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f9475l.inflate(this.f9473j, viewGroup, false);
    }
}
