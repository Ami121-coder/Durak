package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class h implements v0 {
    private final g a;

    /* renamed from: b, reason: collision with root package name */
    private int f5051b;

    /* renamed from: c, reason: collision with root package name */
    private int f5052c;

    /* renamed from: d, reason: collision with root package name */
    private int f5053d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.f4967i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.f4971m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.f4960b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.f4973o.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.f4966h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.f4965g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.f4961c.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.f4964f.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.f4962d.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.f4970l.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.f4974p.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.f4975q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.f4976r.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.f4977s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.f4968j.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.f4972n.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.f4963e.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private h(g gVar) {
        g gVar2 = (g) u.b(gVar, "input");
        this.a = gVar2;
        gVar2.f5032d = this;
    }

    public static h f(g gVar) {
        h hVar = gVar.f5032d;
        return hVar != null ? hVar : new h(gVar);
    }

    private void g(Object obj, w0 w0Var, m mVar) {
        int i4 = this.f5052c;
        this.f5052c = WireFormat.c(WireFormat.a(this.f5051b), 4);
        try {
            w0Var.a(obj, this, mVar);
            if (this.f5051b == this.f5052c) {
            } else {
                throw InvalidProtocolBufferException.h();
            }
        } finally {
            this.f5052c = i4;
        }
    }

    private void h(Object obj, w0 w0Var, m mVar) {
        int D = this.a.D();
        g gVar = this.a;
        if (gVar.a >= gVar.f5030b) {
            throw InvalidProtocolBufferException.i();
        }
        int m4 = gVar.m(D);
        this.a.a++;
        w0Var.a(obj, this, mVar);
        this.a.a(0);
        r5.a--;
        this.a.l(m4);
    }

    private Object i(WireFormat.FieldType fieldType, Class cls, m mVar) {
        switch (a.a[fieldType.ordinal()]) {
            case 1:
                return Boolean.valueOf(readBool());
            case 2:
                return readBytes();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(readEnum());
            case 5:
                return Integer.valueOf(readFixed32());
            case 6:
                return Long.valueOf(readFixed64());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(readInt32());
            case 9:
                return Long.valueOf(readInt64());
            case 10:
                return l(cls, mVar);
            case 11:
                return Integer.valueOf(readSFixed32());
            case 12:
                return Long.valueOf(readSFixed64());
            case 13:
                return Integer.valueOf(readSInt32());
            case 14:
                return Long.valueOf(readSInt64());
            case 15:
                return readStringRequireUtf8();
            case 16:
                return Integer.valueOf(readUInt32());
            case 17:
                return Long.valueOf(readUInt64());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private Object j(w0 w0Var, m mVar) {
        Object newInstance = w0Var.newInstance();
        g(newInstance, w0Var, mVar);
        w0Var.makeImmutable(newInstance);
        return newInstance;
    }

    private Object k(w0 w0Var, m mVar) {
        Object newInstance = w0Var.newInstance();
        h(newInstance, w0Var, mVar);
        w0Var.makeImmutable(newInstance);
        return newInstance;
    }

    private void n(int i4) {
        if (this.a.e() != i4) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void o(int i4) {
        if (WireFormat.b(this.f5051b) != i4) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void p(int i4) {
        if ((i4 & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void q(int i4) {
        if ((i4 & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void a(Object obj, w0 w0Var, m mVar) {
        o(2);
        h(obj, w0Var, mVar);
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void b(List list, w0 w0Var, m mVar) {
        int C;
        if (WireFormat.b(this.f5051b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i4 = this.f5051b;
        do {
            list.add(k(w0Var, mVar));
            if (this.a.f() || this.f5053d != 0) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == i4);
        this.f5053d = C;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0061, code lost:
    
        r7.a.l(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0066, code lost:
    
        return;
     */
    @Override // androidx.datastore.preferences.protobuf.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(java.util.Map r8, androidx.datastore.preferences.protobuf.c0.a r9, androidx.datastore.preferences.protobuf.m r10) {
        /*
            r7 = this;
            r0 = 2
            r7.o(r0)
            androidx.datastore.preferences.protobuf.g r1 = r7.a
            int r1 = r1.D()
            androidx.datastore.preferences.protobuf.g r2 = r7.a
            int r1 = r2.m(r1)
            java.lang.Object r2 = r9.f4996b
            java.lang.Object r3 = r9.f4998d
        L14:
            int r4 = r7.getFieldNumber()     // Catch: java.lang.Throwable -> L3a
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5e
            androidx.datastore.preferences.protobuf.g r5 = r7.a     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.f()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L26
            goto L5e
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L49
            if (r4 == r0) goto L3c
            boolean r4 = r7.skipField()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            if (r4 == 0) goto L34
            goto L14
        L34:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            throw r4     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
        L3a:
            r8 = move-exception
            goto L67
        L3c:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r9.f4997c     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Object r5 = r9.f4998d     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Object r3 = r7.i(r4, r5, r10)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L49:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r9.a     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r5 = 0
            java.lang.Object r2 = r7.i(r4, r5, r5)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L51:
            boolean r4 = r7.skipField()     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L58
            goto L14
        L58:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r8 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            throw r8     // Catch: java.lang.Throwable -> L3a
        L5e:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L3a
            androidx.datastore.preferences.protobuf.g r8 = r7.a
            r8.l(r1)
            return
        L67:
            androidx.datastore.preferences.protobuf.g r9 = r7.a
            r9.l(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.h.c(java.util.Map, androidx.datastore.preferences.protobuf.c0$a, androidx.datastore.preferences.protobuf.m):void");
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void d(Object obj, w0 w0Var, m mVar) {
        o(3);
        g(obj, w0Var, mVar);
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void e(List list, w0 w0Var, m mVar) {
        int C;
        if (WireFormat.b(this.f5051b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i4 = this.f5051b;
        do {
            list.add(j(w0Var, mVar));
            if (this.a.f() || this.f5053d != 0) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == i4);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public int getFieldNumber() {
        int i4 = this.f5053d;
        if (i4 != 0) {
            this.f5051b = i4;
            this.f5053d = 0;
        } else {
            this.f5051b = this.a.C();
        }
        int i5 = this.f5051b;
        if (i5 == 0 || i5 == this.f5052c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.a(i5);
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public int getTag() {
        return this.f5051b;
    }

    public Object l(Class cls, m mVar) {
        o(2);
        return k(s0.a().c(cls), mVar);
    }

    public void m(List list, boolean z4) {
        int C;
        int C2;
        if (WireFormat.b(this.f5051b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        if (!(list instanceof w) || z4) {
            do {
                list.add(z4 ? readStringRequireUtf8() : readString());
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.f5051b);
            this.f5053d = C;
            return;
        }
        w wVar = (w) list;
        do {
            wVar.c(readBytes());
            if (this.a.f()) {
                return;
            } else {
                C2 = this.a.C();
            }
        } while (C2 == this.f5051b);
        this.f5053d = C2;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public boolean readBool() {
        o(0);
        return this.a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readBoolList(List list) {
        int C;
        if (list instanceof e) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 == 0) {
                this.a.n();
                throw null;
            }
            if (b2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            this.a.D();
            this.a.e();
            this.a.n();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 != 0) {
            if (b5 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int e4 = this.a.e() + this.a.D();
            do {
                list.add(Boolean.valueOf(this.a.n()));
            } while (this.a.e() < e4);
            n(e4);
            return;
        }
        do {
            list.add(Boolean.valueOf(this.a.n()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public ByteString readBytes() {
        o(2);
        return this.a.o();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readBytesList(List list) {
        int C;
        if (WireFormat.b(this.f5051b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(readBytes());
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public double readDouble() {
        o(1);
        return this.a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readDoubleList(List list) {
        int C;
        if (list instanceof j) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 == 1) {
                this.a.p();
                throw null;
            }
            if (b2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            q(this.a.D());
            this.a.e();
            this.a.p();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 != 1) {
            if (b5 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int D = this.a.D();
            q(D);
            int e4 = this.a.e() + D;
            do {
                list.add(Double.valueOf(this.a.p()));
            } while (this.a.e() < e4);
            return;
        }
        do {
            list.add(Double.valueOf(this.a.p()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public int readEnum() {
        o(0);
        return this.a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readEnumList(List list) {
        int C;
        if (list instanceof t) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 == 0) {
                this.a.q();
                throw null;
            }
            if (b2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            this.a.D();
            this.a.e();
            this.a.q();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 != 0) {
            if (b5 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int e4 = this.a.e() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.q()));
            } while (this.a.e() < e4);
            n(e4);
            return;
        }
        do {
            list.add(Integer.valueOf(this.a.q()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public int readFixed32() {
        o(5);
        return this.a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readFixed32List(List list) {
        int C;
        if (list instanceof t) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 != 2) {
                if (b2 != 5) {
                    throw InvalidProtocolBufferException.e();
                }
                this.a.r();
                throw null;
            }
            p(this.a.D());
            this.a.e();
            this.a.r();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 == 2) {
            int D = this.a.D();
            p(D);
            int e4 = this.a.e() + D;
            do {
                list.add(Integer.valueOf(this.a.r()));
            } while (this.a.e() < e4);
            return;
        }
        if (b5 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Integer.valueOf(this.a.r()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public long readFixed64() {
        o(1);
        return this.a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readFixed64List(List list) {
        int C;
        if (list instanceof a0) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 == 1) {
                this.a.s();
                throw null;
            }
            if (b2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            q(this.a.D());
            this.a.e();
            this.a.s();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 != 1) {
            if (b5 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int D = this.a.D();
            q(D);
            int e4 = this.a.e() + D;
            do {
                list.add(Long.valueOf(this.a.s()));
            } while (this.a.e() < e4);
            return;
        }
        do {
            list.add(Long.valueOf(this.a.s()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public float readFloat() {
        o(5);
        return this.a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readFloatList(List list) {
        int C;
        if (list instanceof r) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 != 2) {
                if (b2 != 5) {
                    throw InvalidProtocolBufferException.e();
                }
                this.a.t();
                throw null;
            }
            p(this.a.D());
            this.a.e();
            this.a.t();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 == 2) {
            int D = this.a.D();
            p(D);
            int e4 = this.a.e() + D;
            do {
                list.add(Float.valueOf(this.a.t()));
            } while (this.a.e() < e4);
            return;
        }
        if (b5 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Float.valueOf(this.a.t()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public int readInt32() {
        o(0);
        return this.a.u();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readInt32List(List list) {
        int C;
        if (list instanceof t) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 == 0) {
                this.a.u();
                throw null;
            }
            if (b2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            this.a.D();
            this.a.e();
            this.a.u();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 != 0) {
            if (b5 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int e4 = this.a.e() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.u()));
            } while (this.a.e() < e4);
            n(e4);
            return;
        }
        do {
            list.add(Integer.valueOf(this.a.u()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public long readInt64() {
        o(0);
        return this.a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readInt64List(List list) {
        int C;
        if (list instanceof a0) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 == 0) {
                this.a.v();
                throw null;
            }
            if (b2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            this.a.D();
            this.a.e();
            this.a.v();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 != 0) {
            if (b5 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int e4 = this.a.e() + this.a.D();
            do {
                list.add(Long.valueOf(this.a.v()));
            } while (this.a.e() < e4);
            n(e4);
            return;
        }
        do {
            list.add(Long.valueOf(this.a.v()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public int readSFixed32() {
        o(5);
        return this.a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readSFixed32List(List list) {
        int C;
        if (list instanceof t) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 != 2) {
                if (b2 != 5) {
                    throw InvalidProtocolBufferException.e();
                }
                this.a.w();
                throw null;
            }
            p(this.a.D());
            this.a.e();
            this.a.w();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 == 2) {
            int D = this.a.D();
            p(D);
            int e4 = this.a.e() + D;
            do {
                list.add(Integer.valueOf(this.a.w()));
            } while (this.a.e() < e4);
            return;
        }
        if (b5 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Integer.valueOf(this.a.w()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public long readSFixed64() {
        o(1);
        return this.a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readSFixed64List(List list) {
        int C;
        if (list instanceof a0) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 == 1) {
                this.a.x();
                throw null;
            }
            if (b2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            q(this.a.D());
            this.a.e();
            this.a.x();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 != 1) {
            if (b5 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int D = this.a.D();
            q(D);
            int e4 = this.a.e() + D;
            do {
                list.add(Long.valueOf(this.a.x()));
            } while (this.a.e() < e4);
            return;
        }
        do {
            list.add(Long.valueOf(this.a.x()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public int readSInt32() {
        o(0);
        return this.a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readSInt32List(List list) {
        int C;
        if (list instanceof t) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 == 0) {
                this.a.y();
                throw null;
            }
            if (b2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            this.a.D();
            this.a.e();
            this.a.y();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 != 0) {
            if (b5 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int e4 = this.a.e() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.y()));
            } while (this.a.e() < e4);
            n(e4);
            return;
        }
        do {
            list.add(Integer.valueOf(this.a.y()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public long readSInt64() {
        o(0);
        return this.a.z();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readSInt64List(List list) {
        int C;
        if (list instanceof a0) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 == 0) {
                this.a.z();
                throw null;
            }
            if (b2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            this.a.D();
            this.a.e();
            this.a.z();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 != 0) {
            if (b5 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int e4 = this.a.e() + this.a.D();
            do {
                list.add(Long.valueOf(this.a.z()));
            } while (this.a.e() < e4);
            n(e4);
            return;
        }
        do {
            list.add(Long.valueOf(this.a.z()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public String readString() {
        o(2);
        return this.a.A();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readStringList(List list) {
        m(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readStringListRequireUtf8(List list) {
        m(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public String readStringRequireUtf8() {
        o(2);
        return this.a.B();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public int readUInt32() {
        o(0);
        return this.a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readUInt32List(List list) {
        int C;
        if (list instanceof t) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 == 0) {
                this.a.D();
                throw null;
            }
            if (b2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            this.a.D();
            this.a.e();
            this.a.D();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 != 0) {
            if (b5 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int e4 = this.a.e() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.D()));
            } while (this.a.e() < e4);
            n(e4);
            return;
        }
        do {
            list.add(Integer.valueOf(this.a.D()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public long readUInt64() {
        o(0);
        return this.a.E();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public void readUInt64List(List list) {
        int C;
        if (list instanceof a0) {
            androidx.appcompat.app.b0.a(list);
            int b2 = WireFormat.b(this.f5051b);
            if (b2 == 0) {
                this.a.E();
                throw null;
            }
            if (b2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            this.a.D();
            this.a.e();
            this.a.E();
            throw null;
        }
        int b5 = WireFormat.b(this.f5051b);
        if (b5 != 0) {
            if (b5 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int e4 = this.a.e() + this.a.D();
            do {
                list.add(Long.valueOf(this.a.E()));
            } while (this.a.e() < e4);
            n(e4);
            return;
        }
        do {
            list.add(Long.valueOf(this.a.E()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.f5051b);
        this.f5053d = C;
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    public boolean skipField() {
        int i4;
        if (this.a.f() || (i4 = this.f5051b) == this.f5052c) {
            return false;
        }
        return this.a.F(i4);
    }
}
