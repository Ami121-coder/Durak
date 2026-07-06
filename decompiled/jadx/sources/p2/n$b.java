package p2;

/* loaded from: classes.dex */
class n$b implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    private final long f13097b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13098c;

    private n$b(long j2, byte[] bArr) {
        this.f13097b = j2;
        this.f13098c = bArr;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(n$b n_b) {
        return Long.compare(this.f13097b, n_b.f13097b);
    }
}
