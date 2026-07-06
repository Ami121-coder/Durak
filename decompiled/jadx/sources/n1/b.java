package n1;

import v1.l0;
import v1.r;
import v1.x;
import y0.a;

/* loaded from: classes.dex */
public final class b implements androidx.media3.exoplayer.source.v {
    private final x a;

    /* renamed from: b, reason: collision with root package name */
    private r f12812b;

    /* renamed from: c, reason: collision with root package name */
    private v1.s f12813c;

    public b(x xVar) {
        this.a = xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String f(r rVar) {
        return rVar.f().getClass().getSimpleName();
    }

    @Override // androidx.media3.exoplayer.source.v
    public void a() {
        r rVar = this.f12812b;
        if (rVar == null) {
            return;
        }
        l2.f f4 = rVar.f();
        if (f4 instanceof l2.f) {
            f4.k();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
    
        if (r6.getPosition() != r11) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r6.getPosition() != r11) goto L23;
     */
    @Override // androidx.media3.exoplayer.source.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(v0.i r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, v1.t r15) {
        /*
            r7 = this;
            v1.j r6 = new v1.j
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.f12813c = r6
            v1.r r8 = r7.f12812b
            if (r8 == 0) goto L10
            return
        L10:
            v1.x r8 = r7.a
            v1.r[] r8 = r8.createExtractors(r9, r10)
            int r10 = r8.length
            com.google.common.collect.ImmutableList$Builder r10 = com.google.common.collect.ImmutableList.builderWithExpectedSize(r10)
            int r13 = r8.length
            r14 = 0
            r0 = 1
            if (r13 != r0) goto L25
            r8 = r8[r14]
            r7.f12812b = r8
            goto L82
        L25:
            int r13 = r8.length
            r1 = r14
        L27:
            if (r1 >= r13) goto L7e
            r2 = r8[r1]
            boolean r3 = r2.c(r6)     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            if (r3 == 0) goto L3c
            r7.f12812b = r2     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            y0.a.g(r0)
            r6.c()
            goto L7e
        L3a:
            r8 = move-exception
            goto L5a
        L3c:
            java.util.List r2 = r2.i()     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            r10.addAll(r2)     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            v1.r r2 = r7.f12812b
            if (r2 != 0) goto L52
            long r2 = r6.getPosition()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L50
            goto L52
        L50:
            r2 = r14
            goto L53
        L52:
            r2 = r0
        L53:
            y0.a.g(r2)
            r6.c()
            goto L7b
        L5a:
            v1.r r9 = r7.f12812b
            if (r9 != 0) goto L66
            long r9 = r6.getPosition()
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L67
        L66:
            r14 = r0
        L67:
            y0.a.g(r14)
            r6.c()
            throw r8
        L6e:
            v1.r r2 = r7.f12812b
            if (r2 != 0) goto L52
            long r2 = r6.getPosition()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L50
            goto L52
        L7b:
            int r1 = r1 + 1
            goto L27
        L7e:
            v1.r r11 = r7.f12812b
            if (r11 == 0) goto L88
        L82:
            v1.r r8 = r7.f12812b
            r8.b(r15)
            return
        L88:
            androidx.media3.exoplayer.source.UnrecognizedInputFormatException r11 = new androidx.media3.exoplayer.source.UnrecognizedInputFormatException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "None of the available extractors ("
            r12.append(r13)
            java.lang.String r13 = ", "
            com.google.common.base.Joiner r13 = com.google.common.base.Joiner.on(r13)
            com.google.common.collect.ImmutableList r8 = com.google.common.collect.ImmutableList.copyOf(r8)
            n1.a r14 = new n1.a
            r14.<init>()
            java.util.List r8 = com.google.common.collect.Lists.transform(r8, r14)
            java.lang.String r8 = r13.join(r8)
            r12.append(r8)
            java.lang.String r8 = ") could read the stream."
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            java.lang.Object r9 = y0.a.e(r9)
            android.net.Uri r9 = (android.net.Uri) r9
            com.google.common.collect.ImmutableList r10 = r10.build()
            r11.<init>(r8, r9, r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.b.b(v0.i, android.net.Uri, java.util.Map, long, long, v1.t):void");
    }

    @Override // androidx.media3.exoplayer.source.v
    public long c() {
        v1.s sVar = this.f12813c;
        if (sVar != null) {
            return sVar.getPosition();
        }
        return -1L;
    }

    @Override // androidx.media3.exoplayer.source.v
    public int d(l0 l0Var) {
        return ((r) a.e(this.f12812b)).e((v1.s) a.e(this.f12813c), l0Var);
    }

    @Override // androidx.media3.exoplayer.source.v
    public void release() {
        r rVar = this.f12812b;
        if (rVar != null) {
            rVar.release();
            this.f12812b = null;
        }
        this.f12813c = null;
    }

    @Override // androidx.media3.exoplayer.source.v
    public void seek(long j2, long j4) {
        ((r) a.e(this.f12812b)).seek(j2, j4);
    }
}
