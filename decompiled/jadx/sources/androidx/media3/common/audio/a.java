package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class a {
    private final ImmutableList a;

    /* renamed from: b, reason: collision with root package name */
    private final List f5768b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f5769c = new ByteBuffer[0];

    /* renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f5770d;

    /* renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f5771e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f5772f;

    public a(ImmutableList immutableList) {
        this.a = immutableList;
        AudioProcessor.a aVar = AudioProcessor.a.f5764e;
        this.f5770d = aVar;
        this.f5771e = aVar;
        this.f5772f = false;
    }

    private int c() {
        return this.f5769c.length - 1;
    }

    private void g(ByteBuffer byteBuffer) {
        boolean z4;
        for (boolean z5 = true; z5; z5 = z4) {
            z4 = false;
            int i4 = 0;
            while (i4 <= c()) {
                if (!this.f5769c[i4].hasRemaining()) {
                    AudioProcessor audioProcessor = (AudioProcessor) this.f5768b.get(i4);
                    if (!audioProcessor.isEnded()) {
                        ByteBuffer byteBuffer2 = i4 > 0 ? this.f5769c[i4 - 1] : byteBuffer.hasRemaining() ? byteBuffer : AudioProcessor.a;
                        long remaining = byteBuffer2.remaining();
                        audioProcessor.b(byteBuffer2);
                        this.f5769c[i4] = audioProcessor.a();
                        z4 |= remaining - ((long) byteBuffer2.remaining()) > 0 || this.f5769c[i4].hasRemaining();
                    } else if (!this.f5769c[i4].hasRemaining() && i4 < c()) {
                        ((AudioProcessor) this.f5768b.get(i4 + 1)).c();
                    }
                }
                i4++;
            }
        }
    }

    public AudioProcessor.a a(AudioProcessor.a aVar) {
        if (aVar.equals(AudioProcessor.a.f5764e)) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        for (int i4 = 0; i4 < this.a.size(); i4++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.a.get(i4);
            AudioProcessor.a d3 = audioProcessor.d(aVar);
            if (audioProcessor.isActive()) {
                y0.a.g(!d3.equals(AudioProcessor.a.f5764e));
                aVar = d3;
            }
        }
        this.f5771e = aVar;
        return aVar;
    }

    public void b() {
        this.f5768b.clear();
        this.f5770d = this.f5771e;
        this.f5772f = false;
        for (int i4 = 0; i4 < this.a.size(); i4++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.a.get(i4);
            audioProcessor.flush();
            if (audioProcessor.isActive()) {
                this.f5768b.add(audioProcessor);
            }
        }
        this.f5769c = new ByteBuffer[this.f5768b.size()];
        for (int i5 = 0; i5 <= c(); i5++) {
            this.f5769c[i5] = ((AudioProcessor) this.f5768b.get(i5)).a();
        }
    }

    public ByteBuffer d() {
        if (!f()) {
            return AudioProcessor.a;
        }
        ByteBuffer byteBuffer = this.f5769c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(AudioProcessor.a);
        return this.f5769c[c()];
    }

    public boolean e() {
        return this.f5772f && ((AudioProcessor) this.f5768b.get(c())).isEnded() && !this.f5769c[c()].hasRemaining();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.a.size() != aVar.a.size()) {
            return false;
        }
        for (int i4 = 0; i4 < this.a.size(); i4++) {
            if (this.a.get(i4) != aVar.a.get(i4)) {
                return false;
            }
        }
        return true;
    }

    public boolean f() {
        return !this.f5768b.isEmpty();
    }

    public void h() {
        if (!f() || this.f5772f) {
            return;
        }
        this.f5772f = true;
        ((AudioProcessor) this.f5768b.get(0)).c();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void i(ByteBuffer byteBuffer) {
        if (!f() || this.f5772f) {
            return;
        }
        g(byteBuffer);
    }

    public void j() {
        for (int i4 = 0; i4 < this.a.size(); i4++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.a.get(i4);
            audioProcessor.flush();
            audioProcessor.reset();
        }
        this.f5769c = new ByteBuffer[0];
        AudioProcessor.a aVar = AudioProcessor.a.f5764e;
        this.f5770d = aVar;
        this.f5771e = aVar;
        this.f5772f = false;
    }
}
