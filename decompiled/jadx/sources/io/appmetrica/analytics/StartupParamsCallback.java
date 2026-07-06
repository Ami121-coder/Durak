package io.appmetrica.analytics;

import com.google.android.play.core.common.Application;
import java.util.Map;

/* loaded from: classes4.dex */
public interface StartupParamsCallback {
    public static final String APPMETRICA_DEVICE_ID = Application.s("\uec13");
    public static final String APPMETRICA_DEVICE_ID_HASH = Application.s("\uec14");
    public static final String APPMETRICA_UUID = Application.s("\uec15");

    /* loaded from: classes4.dex */
    public static final class Reason {
        public final String value;
        public static Reason UNKNOWN = new Reason(Application.s("\uf496"));
        public static Reason NETWORK = new Reason(Application.s("\uf497"));
        public static Reason INVALID_RESPONSE = new Reason(Application.s("\uf498"));

        public Reason(String str) {
            this.value = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Reason.class != obj.getClass()) {
                return false;
            }
            return this.value.equals(((Reason) obj).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return Application.s("\uf499") + this.value + Application.s("\uf49a");
        }
    }

    /* loaded from: classes4.dex */
    public static final class Result {
        public final Map<String, StartupParamsItem> parameters;
        public final String uuid = parameterForKey(Application.s("\uf49b"));
        public final String deviceId = parameterForKey(Application.s("\uf49c"));
        public final String deviceIdHash = parameterForKey(Application.s("\uf49d"));

        public Result(Map<String, StartupParamsItem> map) {
            this.parameters = map;
        }

        public String parameterForKey(String str) {
            StartupParamsItem startupParamsItem = this.parameters.get(str);
            if (startupParamsItem != null) {
                return startupParamsItem.getId();
            }
            return null;
        }
    }

    void onReceive(Result result);

    void onRequestError(Reason reason, Result result);
}
