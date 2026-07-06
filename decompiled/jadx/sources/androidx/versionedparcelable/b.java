package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* loaded from: classes.dex */
class b extends a {

    /* renamed from: d, reason: collision with root package name */
    private final SparseIntArray f8352d;

    /* renamed from: e, reason: collision with root package name */
    private final Parcel f8353e;

    /* renamed from: f, reason: collision with root package name */
    private final int f8354f;

    /* renamed from: g, reason: collision with root package name */
    private final int f8355g;

    /* renamed from: h, reason: collision with root package name */
    private final String f8356h;

    /* renamed from: i, reason: collision with root package name */
    private int f8357i;

    /* renamed from: j, reason: collision with root package name */
    private int f8358j;

    /* renamed from: k, reason: collision with root package name */
    private int f8359k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new androidx.collection.a(), new androidx.collection.a(), new androidx.collection.a());
    }

    private b(Parcel parcel, int i4, int i5, String str, androidx.collection.a aVar, androidx.collection.a aVar2, androidx.collection.a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f8352d = new SparseIntArray();
        this.f8357i = -1;
        this.f8359k = -1;
        this.f8353e = parcel;
        this.f8354f = i4;
        this.f8355g = i5;
        this.f8358j = i4;
        this.f8356h = str;
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f8353e.writeInt(-1);
        } else {
            this.f8353e.writeInt(bArr.length);
            this.f8353e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f8353e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i4) {
        this.f8353e.writeInt(i4);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f8353e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f8353e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i4 = this.f8357i;
        if (i4 >= 0) {
            int i5 = this.f8352d.get(i4);
            int dataPosition = this.f8353e.dataPosition();
            this.f8353e.setDataPosition(i5);
            this.f8353e.writeInt(dataPosition - i5);
            this.f8353e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f8353e;
        int dataPosition = parcel.dataPosition();
        int i4 = this.f8358j;
        if (i4 == this.f8354f) {
            i4 = this.f8355g;
        }
        return new b(parcel, dataPosition, i4, this.f8356h + "  ", this.a, this.f8350b, this.f8351c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f8353e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int readInt = this.f8353e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f8353e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f8353e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i4) {
        while (this.f8358j < this.f8355g) {
            int i5 = this.f8359k;
            if (i5 == i4) {
                return true;
            }
            if (String.valueOf(i5).compareTo(String.valueOf(i4)) > 0) {
                return false;
            }
            this.f8353e.setDataPosition(this.f8358j);
            int readInt = this.f8353e.readInt();
            this.f8359k = this.f8353e.readInt();
            this.f8358j += readInt;
        }
        return this.f8359k == i4;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f8353e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public Parcelable q() {
        return this.f8353e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f8353e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i4) {
        a();
        this.f8357i = i4;
        this.f8352d.put(i4, this.f8353e.dataPosition());
        E(0);
        E(i4);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z4) {
        this.f8353e.writeInt(z4 ? 1 : 0);
    }
}
