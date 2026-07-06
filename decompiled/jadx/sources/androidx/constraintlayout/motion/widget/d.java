package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: f, reason: collision with root package name */
    public static int f3663f = -1;
    int a;

    /* renamed from: b, reason: collision with root package name */
    int f3664b;

    /* renamed from: c, reason: collision with root package name */
    String f3665c;

    /* renamed from: d, reason: collision with root package name */
    protected int f3666d;

    /* renamed from: e, reason: collision with root package name */
    HashMap f3667e;

    public d() {
        int i4 = f3663f;
        this.a = i4;
        this.f3664b = i4;
        this.f3665c = null;
    }

    public abstract void a(HashMap hashMap);

    public abstract d b();

    public d c(d dVar) {
        this.a = dVar.a;
        this.f3664b = dVar.f3664b;
        this.f3665c = dVar.f3665c;
        this.f3666d = dVar.f3666d;
        this.f3667e = dVar.f3667e;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void d(HashSet hashSet);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void e(Context context, AttributeSet attributeSet);

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f(String str) {
        String str2 = this.f3665c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void g(int i4) {
        this.a = i4;
    }

    public void h(HashMap hashMap) {
    }

    public d i(int i4) {
        this.f3664b = i4;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float k(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int l(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }
}
