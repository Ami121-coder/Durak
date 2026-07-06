package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
abstract class e implements Iterator {

    /* renamed from: b, reason: collision with root package name */
    private int f3147b;

    /* renamed from: c, reason: collision with root package name */
    private int f3148c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3149d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(int i4) {
        this.f3147b = i4;
    }

    protected abstract Object a(int i4);

    protected abstract void b(int i4);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3148c < this.f3147b;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object a = a(this.f3148c);
        this.f3148c++;
        this.f3149d = true;
        return a;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f3149d) {
            throw new IllegalStateException();
        }
        int i4 = this.f3148c - 1;
        this.f3148c = i4;
        b(i4);
        this.f3147b--;
        this.f3149d = false;
    }
}
