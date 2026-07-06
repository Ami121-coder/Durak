package androidx.datastore.preferences.protobuf;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class u0 implements g0 {
    private final i0 a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5095b;

    /* renamed from: c, reason: collision with root package name */
    private final Object[] f5096c;

    /* renamed from: d, reason: collision with root package name */
    private final int f5097d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u0(i0 i0Var, String str, Object[] objArr) {
        this.a = i0Var;
        this.f5095b = str;
        this.f5096c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f5097d = charAt;
            return;
        }
        int i4 = charAt & 8191;
        int i5 = 13;
        int i6 = 1;
        while (true) {
            int i7 = i6 + 1;
            char charAt2 = str.charAt(i6);
            if (charAt2 < 55296) {
                this.f5097d = i4 | (charAt2 << i5);
                return;
            } else {
                i4 |= (charAt2 & 8191) << i5;
                i5 += 13;
                i6 = i7;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object[] a() {
        return this.f5096c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String b() {
        return this.f5095b;
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public i0 getDefaultInstance() {
        return this.a;
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public ProtoSyntax getSyntax() {
        int i4 = this.f5097d;
        return (i4 & 1) != 0 ? ProtoSyntax.PROTO2 : (i4 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public boolean isMessageSetWireFormat() {
        return (this.f5097d & 2) == 2;
    }
}
