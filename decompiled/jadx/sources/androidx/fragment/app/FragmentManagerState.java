package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"\u0002"})
/* loaded from: classes.dex */
public final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    ArrayList f5331b;

    /* renamed from: c, reason: collision with root package name */
    ArrayList f5332c;

    /* renamed from: d, reason: collision with root package name */
    BackStackRecordState[] f5333d;

    /* renamed from: e, reason: collision with root package name */
    int f5334e;

    /* renamed from: f, reason: collision with root package name */
    String f5335f;

    /* renamed from: g, reason: collision with root package name */
    ArrayList f5336g;

    /* renamed from: h, reason: collision with root package name */
    ArrayList f5337h;

    /* renamed from: i, reason: collision with root package name */
    ArrayList f5338i;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i4) {
            return new FragmentManagerState[i4];
        }
    }

    public FragmentManagerState() {
        this.f5335f = null;
        this.f5336g = new ArrayList();
        this.f5337h = new ArrayList();
    }

    public FragmentManagerState(Parcel parcel) {
        this.f5335f = null;
        this.f5336g = new ArrayList();
        this.f5337h = new ArrayList();
        this.f5331b = parcel.createStringArrayList();
        this.f5332c = parcel.createStringArrayList();
        this.f5333d = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f5334e = parcel.readInt();
        this.f5335f = parcel.readString();
        this.f5336g = parcel.createStringArrayList();
        this.f5337h = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f5338i = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeStringList(this.f5331b);
        parcel.writeStringList(this.f5332c);
        parcel.writeTypedArray(this.f5333d, i4);
        parcel.writeInt(this.f5334e);
        parcel.writeString(this.f5335f);
        parcel.writeStringList(this.f5336g);
        parcel.writeTypedList(this.f5337h);
        parcel.writeTypedList(this.f5338i);
    }
}
