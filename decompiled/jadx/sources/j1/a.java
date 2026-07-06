package j1;

import android.graphics.Bitmap;
import androidx.media3.common.ParserException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.image.ImageDecoderException;
import d1.i;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class a extends i implements c {

    /* renamed from: o, reason: collision with root package name */
    private final b f12520o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0105a extends e {
        C0105a() {
        }

        @Override // d1.h
        public void o() {
            a.this.t(this);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        Bitmap a(byte[] bArr, int i4);
    }

    private a(b bVar) {
        super(new DecoderInputBuffer[1], new e[1]);
        this.f12520o = bVar;
    }

    /* synthetic */ a(b bVar, C0105a c0105a) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap B(byte[] bArr, int i4) {
        try {
            return b1.b.a(bArr, i4, null);
        } catch (ParserException e4) {
            throw new ImageDecoderException("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i4 + ")", e4);
        } catch (IOException e5) {
            throw new ImageDecoderException(e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.i
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException k(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.i
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException l(DecoderInputBuffer decoderInputBuffer, e eVar, boolean z4) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) y0.a.e(decoderInputBuffer.f6053e);
            y0.a.g(byteBuffer.hasArray());
            y0.a.a(byteBuffer.arrayOffset() == 0);
            eVar.f12522f = this.f12520o.a(byteBuffer.array(), byteBuffer.remaining());
            eVar.f8880c = decoderInputBuffer.f6055g;
            return null;
        } catch (ImageDecoderException e4) {
            return e4;
        }
    }

    @Override // d1.i, d1.g
    public /* bridge */ /* synthetic */ e a() {
        return (e) super.a();
    }

    @Override // d1.i
    protected DecoderInputBuffer i() {
        return new DecoderInputBuffer(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.i
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public e j() {
        return new C0105a();
    }
}
