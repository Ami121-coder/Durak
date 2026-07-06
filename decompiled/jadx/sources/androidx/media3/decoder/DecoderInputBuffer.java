package androidx.media3.decoder;

import d1.a;
import d1.c;
import java.nio.ByteBuffer;
import v0.s;

/* loaded from: classes.dex */
public class DecoderInputBuffer extends a {

    /* renamed from: c, reason: collision with root package name */
    public androidx.media3.common.a f6051c;

    /* renamed from: d, reason: collision with root package name */
    public final c f6052d;

    /* renamed from: e, reason: collision with root package name */
    public ByteBuffer f6053e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6054f;

    /* renamed from: g, reason: collision with root package name */
    public long f6055g;

    /* renamed from: h, reason: collision with root package name */
    public ByteBuffer f6056h;

    /* renamed from: i, reason: collision with root package name */
    private final int f6057i;

    /* renamed from: j, reason: collision with root package name */
    private final int f6058j;

    /* loaded from: classes.dex */
    public static final class InsufficientCapacityException extends IllegalStateException {
        public final int currentCapacity;
        public final int requiredCapacity;

        public InsufficientCapacityException(int i4, int i5) {
            super("Buffer too small (" + i4 + " < " + i5 + ")");
            this.currentCapacity = i4;
            this.requiredCapacity = i5;
        }
    }

    static {
        s.a("media3.decoder");
    }

    public DecoderInputBuffer(int i4) {
        this(i4, 0);
    }

    public DecoderInputBuffer(int i4, int i5) {
        this.f6052d = new c();
        this.f6057i = i4;
        this.f6058j = i5;
    }

    private ByteBuffer o(int i4) {
        int i5 = this.f6057i;
        if (i5 == 1) {
            return ByteBuffer.allocate(i4);
        }
        if (i5 == 2) {
            return ByteBuffer.allocateDirect(i4);
        }
        ByteBuffer byteBuffer = this.f6053e;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i4);
    }

    public static DecoderInputBuffer s() {
        return new DecoderInputBuffer(0);
    }

    @Override // d1.a
    public void g() {
        super.g();
        ByteBuffer byteBuffer = this.f6053e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f6056h;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f6054f = false;
    }

    public void p(int i4) {
        int i5 = i4 + this.f6058j;
        ByteBuffer byteBuffer = this.f6053e;
        if (byteBuffer == null) {
            this.f6053e = o(i5);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i6 = i5 + position;
        if (capacity >= i6) {
            this.f6053e = byteBuffer;
            return;
        }
        ByteBuffer o2 = o(i6);
        o2.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            o2.put(byteBuffer);
        }
        this.f6053e = o2;
    }

    public final void q() {
        ByteBuffer byteBuffer = this.f6053e;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f6056h;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean r() {
        return h(1073741824);
    }

    public void t(int i4) {
        ByteBuffer byteBuffer = this.f6056h;
        if (byteBuffer == null || byteBuffer.capacity() < i4) {
            this.f6056h = ByteBuffer.allocate(i4);
        } else {
            this.f6056h.clear();
        }
    }
}
