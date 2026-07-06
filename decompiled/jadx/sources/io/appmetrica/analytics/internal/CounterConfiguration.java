package io.appmetrica.analytics.internal;

import android.content.ContentValues;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.LocationUtils;
import io.appmetrica.analytics.impl.ko;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class CounterConfiguration implements Parcelable {
    public static final Parcelable.Creator<CounterConfiguration> CREATOR = new a();
    private final ContentValues a;

    public CounterConfiguration() {
        this.a = new ContentValues();
    }

    private CounterConfiguration(ContentValues contentValues) {
        this.a = contentValues;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ CounterConfiguration(ContentValues contentValues, int i4) {
        this(contentValues);
    }

    public CounterConfiguration(AppMetricaConfig appMetricaConfig, CounterConfigurationReporterType counterConfigurationReporterType) {
        this();
        synchronized (this) {
            applyFromConfig(appMetricaConfig);
            setReporterType(counterConfigurationReporterType);
        }
    }

    public CounterConfiguration(ReporterConfig reporterConfig) {
        this();
        synchronized (this) {
            a(reporterConfig.apiKey);
            d(reporterConfig.sessionTimeout);
            a(reporterConfig.dispatchPeriodSeconds);
            b(reporterConfig.maxReportsCount);
            b(reporterConfig.logs);
            a(reporterConfig.dataSendingEnabled);
            c(reporterConfig.maxReportsInDatabaseCount);
            b(reporterConfig.apiKey);
        }
    }

    public CounterConfiguration(CounterConfiguration counterConfiguration) {
        synchronized (counterConfiguration) {
            this.a = new ContentValues(counterConfiguration.a);
        }
    }

    public CounterConfiguration(CounterConfigurationReporterType counterConfigurationReporterType) {
        this();
        synchronized (this) {
            setReporterType(counterConfigurationReporterType);
        }
    }

    public CounterConfiguration(String str) {
        this();
        synchronized (this) {
            setApiKey(str);
        }
    }

    private void a(Boolean bool) {
        if (ko.a(bool)) {
            setDataSendingEnabled(bool.booleanValue());
        }
    }

    private void a(Integer num) {
        if (ko.a(num)) {
            setDispatchPeriod(num.intValue());
        }
    }

    private void a(String str) {
        if (ko.a(str)) {
            setApiKey(str);
        }
    }

    private void b(Boolean bool) {
        if (ko.a(bool)) {
            setLogEnabled(bool.booleanValue());
        }
    }

    private void b(Integer num) {
        if (ko.a(num)) {
            setMaxReportsCount(num.intValue());
        }
    }

    private void b(String str) {
        if (Application.s("️").equals(str)) {
            setReporterType(CounterConfigurationReporterType.SELF_SDK);
        } else {
            setReporterType(CounterConfigurationReporterType.MANUAL);
        }
    }

    private void c(Integer num) {
        if (ko.a(num)) {
            this.a.put(Application.s("︐"), num);
        }
    }

    private void d(Integer num) {
        if (ko.a(num)) {
            setSessionTimeout(num.intValue());
        }
    }

    public static CounterConfiguration fromBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        try {
            return (CounterConfiguration) bundle.getParcelable(Application.s("︑"));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final synchronized void addAutoCollectedDataSubscriber(String str) {
        addAutoCollectedDataSubscribers(Collections.singletonList(str));
    }

    public final synchronized void addAutoCollectedDataSubscribers(List<String> list) {
        getAutoCollectedDataSubscribers().addAll(list);
        ContentValues contentValues = this.a;
        String s4 = Application.s("︒");
        if (list != null) {
            Parcel obtain = Parcel.obtain();
            try {
                obtain.writeStringList(list);
                contentValues.put(s4, obtain.marshall());
            } catch (Throwable unused) {
            }
            obtain.recycle();
        }
    }

    public synchronized void applyFromAnonymousConfig(AppMetricaConfig appMetricaConfig) {
        try {
            a(appMetricaConfig.apiKey);
            d(appMetricaConfig.sessionTimeout);
            if (ko.a(appMetricaConfig.location)) {
                setManualLocation(appMetricaConfig.location);
            }
            if (ko.a(appMetricaConfig.locationTracking)) {
                setLocationTracking(appMetricaConfig.locationTracking.booleanValue());
            }
            if (ko.a(appMetricaConfig.advIdentifiersTracking)) {
                setAdvIdentifiersTracking(appMetricaConfig.advIdentifiersTracking.booleanValue(), false);
            }
            if (ko.a(appMetricaConfig.deviceType)) {
                setDeviceType(appMetricaConfig.deviceType);
            }
            a(appMetricaConfig.dispatchPeriodSeconds);
            b(appMetricaConfig.maxReportsCount);
            b(appMetricaConfig.logs);
            if (!TextUtils.isEmpty(appMetricaConfig.appVersion)) {
                setCustomAppVersion(appMetricaConfig.appVersion);
            }
            if (ko.a(appMetricaConfig.appBuildNumber)) {
                setAppBuildNumber(appMetricaConfig.appBuildNumber.intValue());
            }
            if (ko.a(appMetricaConfig.firstActivationAsUpdate)) {
                setFirstActivationAsUpdate(appMetricaConfig.firstActivationAsUpdate.booleanValue());
            }
            a(appMetricaConfig.dataSendingEnabled);
            c(appMetricaConfig.maxReportsInDatabaseCount);
            Boolean bool = appMetricaConfig.nativeCrashReporting;
            if (ko.a(bool)) {
                this.a.put(Application.s("︓"), bool);
            }
            if (ko.a(appMetricaConfig.revenueAutoTrackingEnabled)) {
                setRevenueAutoTrackingEnabled(appMetricaConfig.revenueAutoTrackingEnabled.booleanValue());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void applyFromConfig(AppMetricaConfig appMetricaConfig) {
        try {
            a(appMetricaConfig.apiKey);
            d(appMetricaConfig.sessionTimeout);
            if (ko.a(appMetricaConfig.location)) {
                setManualLocation(appMetricaConfig.location);
            }
            if (ko.a(appMetricaConfig.locationTracking)) {
                setLocationTracking(appMetricaConfig.locationTracking.booleanValue());
            }
            if (ko.a(appMetricaConfig.advIdentifiersTracking)) {
                setAdvIdentifiersTracking(appMetricaConfig.advIdentifiersTracking.booleanValue(), true);
            }
            if (ko.a(appMetricaConfig.deviceType)) {
                setDeviceType(appMetricaConfig.deviceType);
            }
            a(appMetricaConfig.dispatchPeriodSeconds);
            b(appMetricaConfig.maxReportsCount);
            b(appMetricaConfig.logs);
            if (!TextUtils.isEmpty(appMetricaConfig.appVersion)) {
                setCustomAppVersion(appMetricaConfig.appVersion);
            }
            if (ko.a(appMetricaConfig.appBuildNumber)) {
                setAppBuildNumber(appMetricaConfig.appBuildNumber.intValue());
            }
            if (ko.a(appMetricaConfig.firstActivationAsUpdate)) {
                setFirstActivationAsUpdate(appMetricaConfig.firstActivationAsUpdate.booleanValue());
            }
            a(appMetricaConfig.dataSendingEnabled);
            c(appMetricaConfig.maxReportsInDatabaseCount);
            Boolean bool = appMetricaConfig.nativeCrashReporting;
            if (ko.a(bool)) {
                this.a.put(Application.s("︓"), bool);
            }
            if (ko.a(appMetricaConfig.revenueAutoTrackingEnabled)) {
                setRevenueAutoTrackingEnabled(appMetricaConfig.revenueAutoTrackingEnabled.booleanValue());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getApiKey() {
        return this.a.getAsString(Application.s("︔"));
    }

    public String getAppBuildNumber() {
        return this.a.getAsString(Application.s("︕"));
    }

    public String getAppVersion() {
        return this.a.getAsString(Application.s("︖"));
    }

    public List<String> getAutoCollectedDataSubscribers() {
        ContentValues contentValues = this.a;
        ArrayList arrayList = new ArrayList();
        byte[] asByteArray = contentValues.getAsByteArray(Application.s("︒"));
        if (asByteArray != null) {
            Parcel obtain = Parcel.obtain();
            try {
                obtain.unmarshall(asByteArray, 0, asByteArray.length);
                obtain.setDataPosition(0);
                obtain.readStringList(arrayList);
            } catch (Throwable unused) {
            }
            obtain.recycle();
        }
        return arrayList;
    }

    public Boolean getDataSendingEnabled() {
        return this.a.getAsBoolean(Application.s("︗"));
    }

    public String getDeviceType() {
        return this.a.getAsString(Application.s("︘"));
    }

    public Integer getDispatchPeriod() {
        return this.a.getAsInteger(Application.s("︙"));
    }

    public Location getManualLocation() {
        ContentValues contentValues = this.a;
        String s4 = Application.s("\ufe1a");
        if (contentValues.containsKey(s4)) {
            return LocationUtils.bytesToLocation(this.a.getAsByteArray(s4));
        }
        return null;
    }

    public Integer getMaxReportsCount() {
        return this.a.getAsInteger(Application.s("\ufe1b"));
    }

    public Integer getMaxReportsInDbCount() {
        return this.a.getAsInteger(Application.s("︐"));
    }

    public Boolean getReportNativeCrashesEnabled() {
        return this.a.getAsBoolean(Application.s("︓"));
    }

    public CounterConfigurationReporterType getReporterType() {
        return CounterConfigurationReporterType.fromStringValue(this.a.getAsString(Application.s("\ufe1c")));
    }

    public Integer getSessionTimeout() {
        return this.a.getAsInteger(Application.s("\ufe1d"));
    }

    public String getUuid() {
        return this.a.getAsString(Application.s("\ufe1e"));
    }

    public Boolean isAdvIdentifiersTrackingEnabled() {
        return this.a.getAsBoolean(Application.s("\ufe1f"));
    }

    public Boolean isFirstActivationAsUpdate() {
        return this.a.getAsBoolean(Application.s("︠"));
    }

    public Boolean isLocationTrackingEnabled() {
        return this.a.getAsBoolean(Application.s("︡"));
    }

    public Boolean isLogEnabled() {
        return this.a.getAsBoolean(Application.s("︢"));
    }

    public synchronized Boolean isRevenueAutoTrackingEnabled() {
        return this.a.getAsBoolean(Application.s("︣"));
    }

    public synchronized void setAdvIdentifiersTracking(boolean z4, boolean z5) {
        boolean z6 = isAdvIdentifiersTrackingEnabled() == null;
        boolean equals = Boolean.TRUE.equals(this.a.getAsBoolean(Application.s("︤")));
        if (z5 || z6 || !equals) {
            this.a.put(Application.s("\ufe1f"), Boolean.valueOf(z4));
            this.a.put(Application.s("︤"), Boolean.valueOf(z5));
        }
    }

    public synchronized void setApiKey(String str) {
        this.a.put(Application.s("︔"), str);
    }

    public synchronized void setAppBuildNumber(int i4) {
        this.a.put(Application.s("︕"), String.valueOf(i4));
    }

    public final synchronized void setCustomAppVersion(String str) {
        this.a.put(Application.s("︖"), str);
    }

    public final synchronized void setDataSendingEnabled(boolean z4) {
        this.a.put(Application.s("︗"), Boolean.valueOf(z4));
    }

    public final synchronized void setDeviceType(String str) {
        ContentValues contentValues = this.a;
        String s4 = Application.s("︘");
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        contentValues.put(s4, str);
    }

    public synchronized void setDispatchPeriod(int i4) {
        this.a.put(Application.s("︙"), Integer.valueOf(i4));
    }

    public final synchronized void setFirstActivationAsUpdate(boolean z4) {
        this.a.put(Application.s("︠"), Boolean.valueOf(z4));
    }

    public synchronized void setLocationTracking(boolean z4) {
        this.a.put(Application.s("︡"), Boolean.valueOf(z4));
    }

    public synchronized void setLogEnabled(boolean z4) {
        this.a.put(Application.s("︢"), Boolean.valueOf(z4));
    }

    public final synchronized void setManualLocation(Location location) {
        this.a.put(Application.s("\ufe1a"), LocationUtils.locationToBytes(location));
    }

    public synchronized void setMaxReportsCount(int i4) {
        ContentValues contentValues = this.a;
        String s4 = Application.s("\ufe1b");
        if (i4 <= 0) {
            i4 = Integer.MAX_VALUE;
        }
        contentValues.put(s4, Integer.valueOf(i4));
    }

    public void setMaxReportsInDbCount(int i4) {
        this.a.put(Application.s("︐"), Integer.valueOf(i4));
    }

    public synchronized void setReporterType(CounterConfigurationReporterType counterConfigurationReporterType) {
        this.a.put(Application.s("\ufe1c"), counterConfigurationReporterType.getStringValue());
    }

    public synchronized void setRevenueAutoTrackingEnabled(boolean z4) {
        this.a.put(Application.s("︣"), Boolean.valueOf(z4));
    }

    public synchronized void setSessionTimeout(int i4) {
        this.a.put(Application.s("\ufe1d"), Integer.valueOf(i4));
    }

    public synchronized void setUuid(String str) {
        this.a.put(Application.s("\ufe1e"), str);
    }

    public synchronized void toBundle(Bundle bundle) {
        bundle.putParcelable(Application.s("︑"), this);
    }

    public synchronized String toString() {
        return Application.s("︥") + this.a + '}';
    }

    @Override // android.os.Parcelable
    public synchronized void writeToParcel(Parcel parcel, int i4) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(Application.s("︦"), this.a);
        parcel.writeBundle(bundle);
    }
}
