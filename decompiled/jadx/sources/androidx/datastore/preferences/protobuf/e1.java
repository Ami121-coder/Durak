package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
class e1 extends c1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public d1 g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(d1 d1Var) {
        return d1Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(d1 d1Var) {
        return d1Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public d1 k(d1 d1Var, d1 d1Var2) {
        return d1.c().equals(d1Var2) ? d1Var : d1.c().equals(d1Var) ? d1.j(d1Var, d1Var2) : d1Var.i(d1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public d1 n() {
        return d1.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, d1 d1Var) {
        p(obj, d1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, d1 d1Var) {
        ((GeneratedMessageLite) obj).unknownFields = d1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public d1 r(d1 d1Var) {
        d1Var.h();
        return d1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(d1 d1Var, Writer writer) {
        d1Var.p(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(d1 d1Var, Writer writer) {
        d1Var.r(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    public void j(Object obj) {
        g(obj).h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    public boolean q(v0 v0Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(d1 d1Var, int i4, int i5) {
        d1Var.n(WireFormat.c(i4, 5), Integer.valueOf(i5));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(d1 d1Var, int i4, long j2) {
        d1Var.n(WireFormat.c(i4, 1), Long.valueOf(j2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(d1 d1Var, int i4, d1 d1Var2) {
        d1Var.n(WireFormat.c(i4, 3), d1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(d1 d1Var, int i4, ByteString byteString) {
        d1Var.n(WireFormat.c(i4, 2), byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(d1 d1Var, int i4, long j2) {
        d1Var.n(WireFormat.c(i4, 0), Long.valueOf(j2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c1
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public d1 f(Object obj) {
        d1 g4 = g(obj);
        if (g4 != d1.c()) {
            return g4;
        }
        d1 k4 = d1.k();
        p(obj, k4);
        return k4;
    }
}
