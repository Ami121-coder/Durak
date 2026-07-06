package n0;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class c {
    protected int a;

    /* renamed from: b, reason: collision with root package name */
    protected ByteBuffer f12808b;

    /* renamed from: c, reason: collision with root package name */
    private int f12809c;

    /* renamed from: d, reason: collision with root package name */
    private int f12810d;

    /* renamed from: e, reason: collision with root package name */
    d f12811e = d.a();

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(int i4) {
        return i4 + this.f12808b.getInt(i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int b(int i4) {
        if (i4 < this.f12810d) {
            return this.f12808b.getShort(this.f12809c + i4);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(int i4, ByteBuffer byteBuffer) {
        this.f12808b = byteBuffer;
        if (byteBuffer == null) {
            this.a = 0;
            this.f12809c = 0;
            this.f12810d = 0;
        } else {
            this.a = i4;
            int i5 = i4 - byteBuffer.getInt(i4);
            this.f12809c = i5;
            this.f12810d = this.f12808b.getShort(i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int d(int i4) {
        int i5 = i4 + this.a;
        return i5 + this.f12808b.getInt(i5) + 4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e(int i4) {
        int i5 = i4 + this.a;
        return this.f12808b.getInt(i5 + this.f12808b.getInt(i5));
    }
}
