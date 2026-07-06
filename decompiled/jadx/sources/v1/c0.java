package v1;

/* loaded from: classes.dex */
public abstract class c0 implements s {
    private final s a;

    public c0(s sVar) {
        this.a = sVar;
    }

    @Override // v1.s
    public int a(int i4) {
        return this.a.a(i4);
    }

    @Override // v1.s
    public boolean b(byte[] bArr, int i4, int i5, boolean z4) {
        return this.a.b(bArr, i4, i5, z4);
    }

    @Override // v1.s
    public void c() {
        this.a.c();
    }

    @Override // v1.s
    public boolean d(byte[] bArr, int i4, int i5, boolean z4) {
        return this.a.d(bArr, i4, i5, z4);
    }

    @Override // v1.s
    public long e() {
        return this.a.e();
    }

    @Override // v1.s
    public void f(int i4) {
        this.a.f(i4);
    }

    @Override // v1.s
    public int g(byte[] bArr, int i4, int i5) {
        return this.a.g(bArr, i4, i5);
    }

    @Override // v1.s
    public long getLength() {
        return this.a.getLength();
    }

    @Override // v1.s
    public long getPosition() {
        return this.a.getPosition();
    }

    @Override // v1.s
    public void h(int i4) {
        this.a.h(i4);
    }

    @Override // v1.s
    public boolean i(int i4, boolean z4) {
        return this.a.i(i4, z4);
    }

    @Override // v1.s
    public void j(byte[] bArr, int i4, int i5) {
        this.a.j(bArr, i4, i5);
    }

    @Override // v1.s, v0.i
    public int read(byte[] bArr, int i4, int i5) {
        return this.a.read(bArr, i4, i5);
    }

    @Override // v1.s
    public void readFully(byte[] bArr, int i4, int i5) {
        this.a.readFully(bArr, i4, i5);
    }
}
