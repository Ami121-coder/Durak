package androidx.media3.common.audio;

import com.google.common.base.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import y0.n0;

/* loaded from: classes.dex */
public interface AudioProcessor {
    public static final ByteBuffer a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* loaded from: classes.dex */
    public static final class UnhandledAudioFormatException extends Exception {
        public final a inputAudioFormat;

        public UnhandledAudioFormatException(a aVar) {
            this("Unhandled input format:", aVar);
        }

        public UnhandledAudioFormatException(String str, a aVar) {
            super(str + " " + aVar);
            this.inputAudioFormat = aVar;
        }
    }

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: e, reason: collision with root package name */
        public static final a f5764e = new a(-1, -1, -1);
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f5765b;

        /* renamed from: c, reason: collision with root package name */
        public final int f5766c;

        /* renamed from: d, reason: collision with root package name */
        public final int f5767d;

        public a(int i4, int i5, int i6) {
            this.a = i4;
            this.f5765b = i5;
            this.f5766c = i6;
            this.f5767d = n0.x0(i6) ? n0.e0(i6, i5) : -1;
        }

        public a(androidx.media3.common.a aVar) {
            this(aVar.C, aVar.B, aVar.D);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.f5765b == aVar.f5765b && this.f5766c == aVar.f5766c;
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.f5765b), Integer.valueOf(this.f5766c)});
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.a + ", channelCount=" + this.f5765b + ", encoding=" + this.f5766c + ']';
        }
    }

    ByteBuffer a();

    void b(ByteBuffer byteBuffer);

    void c();

    a d(a aVar);

    void flush();

    boolean isActive();

    boolean isEnded();

    void reset();
}
