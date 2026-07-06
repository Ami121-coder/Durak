package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.y;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"\u0002"})
/* loaded from: classes.dex */
public final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    final int[] f5240b;

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f5241c;

    /* renamed from: d, reason: collision with root package name */
    final int[] f5242d;

    /* renamed from: e, reason: collision with root package name */
    final int[] f5243e;

    /* renamed from: f, reason: collision with root package name */
    final int f5244f;

    /* renamed from: g, reason: collision with root package name */
    final String f5245g;

    /* renamed from: h, reason: collision with root package name */
    final int f5246h;

    /* renamed from: i, reason: collision with root package name */
    final int f5247i;

    /* renamed from: j, reason: collision with root package name */
    final CharSequence f5248j;

    /* renamed from: k, reason: collision with root package name */
    final int f5249k;

    /* renamed from: l, reason: collision with root package name */
    final CharSequence f5250l;

    /* renamed from: m, reason: collision with root package name */
    final ArrayList f5251m;

    /* renamed from: n, reason: collision with root package name */
    final ArrayList f5252n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f5253o;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i4) {
            return new BackStackRecordState[i4];
        }
    }

    BackStackRecordState(Parcel parcel) {
        this.f5240b = parcel.createIntArray();
        this.f5241c = parcel.createStringArrayList();
        this.f5242d = parcel.createIntArray();
        this.f5243e = parcel.createIntArray();
        this.f5244f = parcel.readInt();
        this.f5245g = parcel.readString();
        this.f5246h = parcel.readInt();
        this.f5247i = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f5248j = (CharSequence) creator.createFromParcel(parcel);
        this.f5249k = parcel.readInt();
        this.f5250l = (CharSequence) creator.createFromParcel(parcel);
        this.f5251m = parcel.createStringArrayList();
        this.f5252n = parcel.createStringArrayList();
        this.f5253o = parcel.readInt() != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BackStackRecordState(androidx.fragment.app.a aVar) {
        int size = aVar.f5501c.size();
        this.f5240b = new int[size * 6];
        if (!aVar.f5507i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f5241c = new ArrayList(size);
        this.f5242d = new int[size];
        this.f5243e = new int[size];
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            y.a aVar2 = (y.a) aVar.f5501c.get(i5);
            int i6 = i4 + 1;
            this.f5240b[i4] = aVar2.a;
            ArrayList arrayList = this.f5241c;
            Fragment fragment = aVar2.f5518b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f5240b;
            iArr[i6] = aVar2.f5519c ? 1 : 0;
            iArr[i4 + 2] = aVar2.f5520d;
            iArr[i4 + 3] = aVar2.f5521e;
            int i7 = i4 + 5;
            iArr[i4 + 4] = aVar2.f5522f;
            i4 += 6;
            iArr[i7] = aVar2.f5523g;
            this.f5242d[i5] = aVar2.f5524h.ordinal();
            this.f5243e[i5] = aVar2.f5525i.ordinal();
        }
        this.f5244f = aVar.f5506h;
        this.f5245g = aVar.f5509k;
        this.f5246h = aVar.f5385v;
        this.f5247i = aVar.f5510l;
        this.f5248j = aVar.f5511m;
        this.f5249k = aVar.f5512n;
        this.f5250l = aVar.f5513o;
        this.f5251m = aVar.f5514p;
        this.f5252n = aVar.f5515q;
        this.f5253o = aVar.f5516r;
    }

    private void a(androidx.fragment.app.a aVar) {
        int i4 = 0;
        int i5 = 0;
        while (true) {
            boolean z4 = true;
            if (i4 >= this.f5240b.length) {
                aVar.f5506h = this.f5244f;
                aVar.f5509k = this.f5245g;
                aVar.f5507i = true;
                aVar.f5510l = this.f5247i;
                aVar.f5511m = this.f5248j;
                aVar.f5512n = this.f5249k;
                aVar.f5513o = this.f5250l;
                aVar.f5514p = this.f5251m;
                aVar.f5515q = this.f5252n;
                aVar.f5516r = this.f5253o;
                return;
            }
            y.a aVar2 = new y.a();
            int i6 = i4 + 1;
            aVar2.a = this.f5240b[i4];
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i5 + " base fragment #" + this.f5240b[i6]);
            }
            aVar2.f5524h = Lifecycle.State.values()[this.f5242d[i5]];
            aVar2.f5525i = Lifecycle.State.values()[this.f5243e[i5]];
            int[] iArr = this.f5240b;
            int i7 = i4 + 2;
            if (iArr[i6] == 0) {
                z4 = false;
            }
            aVar2.f5519c = z4;
            int i8 = iArr[i7];
            aVar2.f5520d = i8;
            int i9 = iArr[i4 + 3];
            aVar2.f5521e = i9;
            int i10 = i4 + 5;
            int i11 = iArr[i4 + 4];
            aVar2.f5522f = i11;
            i4 += 6;
            int i12 = iArr[i10];
            aVar2.f5523g = i12;
            aVar.f5502d = i8;
            aVar.f5503e = i9;
            aVar.f5504f = i11;
            aVar.f5505g = i12;
            aVar.e(aVar2);
            i5++;
        }
    }

    public androidx.fragment.app.a b(FragmentManager fragmentManager) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(fragmentManager);
        a(aVar);
        aVar.f5385v = this.f5246h;
        for (int i4 = 0; i4 < this.f5241c.size(); i4++) {
            String str = (String) this.f5241c.get(i4);
            if (str != null) {
                ((y.a) aVar.f5501c.get(i4)).f5518b = fragmentManager.g0(str);
            }
        }
        aVar.n(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeIntArray(this.f5240b);
        parcel.writeStringList(this.f5241c);
        parcel.writeIntArray(this.f5242d);
        parcel.writeIntArray(this.f5243e);
        parcel.writeInt(this.f5244f);
        parcel.writeString(this.f5245g);
        parcel.writeInt(this.f5246h);
        parcel.writeInt(this.f5247i);
        TextUtils.writeToParcel(this.f5248j, parcel, 0);
        parcel.writeInt(this.f5249k);
        TextUtils.writeToParcel(this.f5250l, parcel, 0);
        parcel.writeStringList(this.f5251m);
        parcel.writeStringList(this.f5252n);
        parcel.writeInt(this.f5253o ? 1 : 0);
    }
}
