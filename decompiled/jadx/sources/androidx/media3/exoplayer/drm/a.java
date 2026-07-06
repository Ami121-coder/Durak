package androidx.media3.exoplayer.drm;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y0.n0;

/* loaded from: classes.dex */
abstract class a {
    public static byte[] a(byte[] bArr) {
        return n0.a >= 27 ? bArr : n0.o0(c(n0.G(bArr)));
    }

    public static byte[] b(byte[] bArr) {
        if (n0.a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(n0.G(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                if (i4 != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                sb.append("{\"k\":\"");
                sb.append(d(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(d(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return n0.o0(sb.toString());
        } catch (JSONException e4) {
            y0.n.d("ClearKeyUtil", "Failed to adjust response data: " + n0.G(bArr), e4);
            return bArr;
        }
    }

    private static String c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    private static String d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
