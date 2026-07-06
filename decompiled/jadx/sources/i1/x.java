package i1;

import android.util.Pair;
import androidx.media3.exoplayer.drm.DrmSession;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class x {
    private static long a(Map map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = (String) map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    public static Pair b(DrmSession drmSession) {
        Map e4 = drmSession.e();
        if (e4 == null) {
            return null;
        }
        return new Pair(Long.valueOf(a(e4, "LicenseDurationRemaining")), Long.valueOf(a(e4, "PlaybackDurationRemaining")));
    }
}
