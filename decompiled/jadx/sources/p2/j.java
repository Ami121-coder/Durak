package p2;

import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class j extends d1.i implements l {

    /* renamed from: o, reason: collision with root package name */
    private final String f13095o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends p {
        a() {
        }

        @Override // d1.h
        public void o() {
            j.this.t(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public j(String str) {
        super(new o[2], new p[2]);
        this.f13095o = str;
        w(1024);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.i
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException k(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.i
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException l(o oVar, p pVar, boolean z4) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) y0.a.e(oVar.f6053e);
            pVar.p(oVar.f6055g, C(byteBuffer.array(), byteBuffer.limit(), z4), oVar.f13099k);
            pVar.f8882e = false;
            return null;
        } catch (SubtitleDecoderException e4) {
            return e4;
        }
    }

    protected abstract k C(byte[] bArr, int i4, boolean z4);

    @Override // p2.l
    public void b(long j2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.i
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final o i() {
        return new o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.i
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final p j() {
        return new a();
    }
}
