package androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.b;
import com.google.common.base.Charsets;
import java.util.Arrays;
import v0.t;
import v0.u;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final int f7495b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7496c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7497d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7498e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7499f;

    /* renamed from: g, reason: collision with root package name */
    public final int f7500g;

    /* renamed from: h, reason: collision with root package name */
    public final int f7501h;

    /* renamed from: i, reason: collision with root package name */
    public final byte[] f7502i;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PictureFrame[] newArray(int i4) {
            return new PictureFrame[i4];
        }
    }

    public PictureFrame(int i4, String str, String str2, int i5, int i6, int i7, int i8, byte[] bArr) {
        this.f7495b = i4;
        this.f7496c = str;
        this.f7497d = str2;
        this.f7498e = i5;
        this.f7499f = i6;
        this.f7500g = i7;
        this.f7501h = i8;
        this.f7502i = bArr;
    }

    PictureFrame(Parcel parcel) {
        this.f7495b = parcel.readInt();
        this.f7496c = (String) n0.h(parcel.readString());
        this.f7497d = (String) n0.h(parcel.readString());
        this.f7498e = parcel.readInt();
        this.f7499f = parcel.readInt();
        this.f7500g = parcel.readInt();
        this.f7501h = parcel.readInt();
        this.f7502i = (byte[]) n0.h(parcel.createByteArray());
    }

    public static PictureFrame a(b0 b0Var) {
        int q4 = b0Var.q();
        String r4 = u.r(b0Var.F(b0Var.q(), Charsets.US_ASCII));
        String E = b0Var.E(b0Var.q());
        int q5 = b0Var.q();
        int q6 = b0Var.q();
        int q7 = b0Var.q();
        int q8 = b0Var.q();
        int q9 = b0Var.q();
        byte[] bArr = new byte[q9];
        b0Var.l(bArr, 0, q9);
        return new PictureFrame(q4, r4, E, q5, q6, q7, q8, bArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.f7495b == pictureFrame.f7495b && this.f7496c.equals(pictureFrame.f7496c) && this.f7497d.equals(pictureFrame.f7497d) && this.f7498e == pictureFrame.f7498e && this.f7499f == pictureFrame.f7499f && this.f7500g == pictureFrame.f7500g && this.f7501h == pictureFrame.f7501h && Arrays.equals(this.f7502i, pictureFrame.f7502i);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f7495b) * 31) + this.f7496c.hashCode()) * 31) + this.f7497d.hashCode()) * 31) + this.f7498e) * 31) + this.f7499f) * 31) + this.f7500g) * 31) + this.f7501h) * 31) + Arrays.hashCode(this.f7502i);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ androidx.media3.common.a q() {
        return t.b(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public void s(b.C0047b c0047b) {
        c0047b.J(this.f7502i, this.f7495b);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ byte[] t() {
        return t.a(this);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f7496c + ", description=" + this.f7497d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f7495b);
        parcel.writeString(this.f7496c);
        parcel.writeString(this.f7497d);
        parcel.writeInt(this.f7498e);
        parcel.writeInt(this.f7499f);
        parcel.writeInt(this.f7500g);
        parcel.writeInt(this.f7501h);
        parcel.writeByteArray(this.f7502i);
    }
}
