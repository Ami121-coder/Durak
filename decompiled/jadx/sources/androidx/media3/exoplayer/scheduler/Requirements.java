package androidx.media3.exoplayer.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import y0.n0;

/* loaded from: classes.dex */
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    private final int f6802b;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Requirements createFromParcel(Parcel parcel) {
            return new Requirements(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Requirements[] newArray(int i4) {
            return new Requirements[i4];
        }
    }

    public Requirements(int i4) {
        this.f6802b = (i4 & 2) != 0 ? i4 | 1 : i4;
    }

    private int a(Context context) {
        if (!h()) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) y0.a.e(context.getSystemService("connectivity"));
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo != null && activeNetworkInfo.isConnected() && g(connectivityManager)) ? (k() && connectivityManager.isActiveNetworkMetered()) ? 2 : 0 : this.f6802b & 3;
    }

    private boolean d(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return false;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    private boolean e(Context context) {
        PowerManager powerManager = (PowerManager) y0.a.e(context.getSystemService("power"));
        int i4 = n0.a;
        return i4 >= 23 ? powerManager.isDeviceIdleMode() : i4 < 20 ? !powerManager.isScreenOn() : !powerManager.isInteractive();
    }

    private static boolean g(ConnectivityManager connectivityManager) {
        if (n0.a < 24) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException unused) {
            return true;
        }
    }

    private boolean i(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null;
    }

    public int b(Context context) {
        int a3 = a(context);
        if (c() && !d(context)) {
            a3 |= 8;
        }
        if (f() && !e(context)) {
            a3 |= 4;
        }
        return (!j() || i(context)) ? a3 : a3 | 16;
    }

    public boolean c() {
        return (this.f6802b & 8) != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Requirements.class == obj.getClass() && this.f6802b == ((Requirements) obj).f6802b;
    }

    public boolean f() {
        return (this.f6802b & 4) != 0;
    }

    public boolean h() {
        return (this.f6802b & 1) != 0;
    }

    public int hashCode() {
        return this.f6802b;
    }

    public boolean j() {
        return (this.f6802b & 16) != 0;
    }

    public boolean k() {
        return (this.f6802b & 2) != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f6802b);
    }
}
