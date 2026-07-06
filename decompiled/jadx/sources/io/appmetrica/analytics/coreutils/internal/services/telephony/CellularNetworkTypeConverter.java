package io.appmetrica.analytics.coreutils.internal.services.telephony;

import android.util.SparseArray;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;

/* loaded from: classes4.dex */
public final class CellularNetworkTypeConverter {
    public static final CellularNetworkTypeConverter INSTANCE = new CellularNetworkTypeConverter();
    private static final SparseArray a;

    static {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, Application.s("\uf5f3"));
        sparseArray.put(7, Application.s("\uf5f4"));
        sparseArray.put(4, Application.s("\uf5f5"));
        sparseArray.put(2, Application.s("\uf5f6"));
        sparseArray.put(14, Application.s("\uf5f7"));
        sparseArray.put(5, Application.s("\uf5f8"));
        sparseArray.put(6, Application.s("\uf5f9"));
        sparseArray.put(1, Application.s("\uf5fa"));
        sparseArray.put(8, Application.s("\uf5fb"));
        sparseArray.put(10, Application.s("\uf5fc"));
        sparseArray.put(15, Application.s("\uf5fd"));
        sparseArray.put(9, Application.s("\uf5fe"));
        sparseArray.put(11, Application.s("\uf5ff"));
        sparseArray.put(3, Application.s("\uf600"));
        sparseArray.put(13, Application.s("\uf601"));
        sparseArray.put(16, Application.s("\uf602"));
        sparseArray.put(17, Application.s("\uf603"));
        sparseArray.put(18, Application.s("\uf604"));
        if (AndroidUtils.isApiAchieved(29)) {
            sparseArray.put(20, Application.s("\uf605"));
        }
        a = sparseArray;
    }

    private CellularNetworkTypeConverter() {
    }

    public static final String convert(Integer num) {
        String str;
        return (num == null || (str = (String) a.get(num.intValue())) == null) ? Application.s("\uf5f3") : str;
    }
}
