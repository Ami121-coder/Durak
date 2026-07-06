package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.os.a;

@SuppressLint({"\u0002"})
/* loaded from: classes.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    final boolean f1956b = false;

    /* renamed from: c, reason: collision with root package name */
    final Handler f1957c = null;

    /* renamed from: d, reason: collision with root package name */
    android.support.v4.os.a f1958d;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i4) {
            return new ResultReceiver[i4];
        }
    }

    /* loaded from: classes.dex */
    class b extends a.AbstractBinderC0001a {
        b() {
        }

        @Override // android.support.v4.os.a
        public void s(int i4, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.f1957c;
            if (handler != null) {
                handler.post(new c(i4, bundle));
            } else {
                resultReceiver.a(i4, bundle);
            }
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final int f1960b;

        /* renamed from: c, reason: collision with root package name */
        final Bundle f1961c;

        c(int i4, Bundle bundle) {
            this.f1960b = i4;
            this.f1961c = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.a(this.f1960b, this.f1961c);
        }
    }

    ResultReceiver(Parcel parcel) {
        this.f1958d = a.AbstractBinderC0001a.N(parcel.readStrongBinder());
    }

    protected void a(int i4, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        synchronized (this) {
            try {
                if (this.f1958d == null) {
                    this.f1958d = new b();
                }
                parcel.writeStrongBinder(this.f1958d.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
