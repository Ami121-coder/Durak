package h1;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Xml;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import androidx.media3.exoplayer.upstream.c;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import androidx.recyclerview.widget.RecyclerView;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL31;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import h1.k;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import v0.q;
import v0.u;
import y0.i0;
import y0.n0;
import y0.o0;

/* loaded from: classes.dex */
public class d extends DefaultHandler implements c.a {

    /* renamed from: b, reason: collision with root package name */
    private static final Pattern f9326b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: c, reason: collision with root package name */
    private static final Pattern f9327c = Pattern.compile("CC([1-4])=.*");

    /* renamed from: d, reason: collision with root package name */
    private static final Pattern f9328d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f9329e = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};
    private final XmlPullParserFactory a;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class a {
        public final androidx.media3.common.a a;

        /* renamed from: b, reason: collision with root package name */
        public final ImmutableList f9330b;

        /* renamed from: c, reason: collision with root package name */
        public final k f9331c;

        /* renamed from: d, reason: collision with root package name */
        public final String f9332d;

        /* renamed from: e, reason: collision with root package name */
        public final ArrayList f9333e;

        /* renamed from: f, reason: collision with root package name */
        public final ArrayList f9334f;

        /* renamed from: g, reason: collision with root package name */
        public final long f9335g;

        /* renamed from: h, reason: collision with root package name */
        public final List f9336h;

        /* renamed from: i, reason: collision with root package name */
        public final List f9337i;

        public a(androidx.media3.common.a aVar, List list, k kVar, String str, ArrayList arrayList, ArrayList arrayList2, List list2, List list3, long j2) {
            this.a = aVar;
            this.f9330b = ImmutableList.copyOf(list);
            this.f9331c = kVar;
            this.f9332d = str;
            this.f9333e = arrayList;
            this.f9334f = arrayList2;
            this.f9336h = list2;
            this.f9337i = list3;
            this.f9335g = j2;
        }
    }

    public d() {
        try {
            this.a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e4) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e4);
        }
    }

    protected static int D(List list) {
        String str;
        for (int i4 = 0; i4 < list.size(); i4++) {
            e eVar = (e) list.get(i4);
            if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.a) && (str = eVar.f9338b) != null) {
                Matcher matcher = f9327c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                y0.n.h("MpdParser", "Unable to parse CEA-608 channel number from: " + eVar.f9338b);
            }
        }
        return -1;
    }

    protected static int E(List list) {
        String str;
        for (int i4 = 0; i4 < list.size(); i4++) {
            e eVar = (e) list.get(i4);
            if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.a) && (str = eVar.f9338b) != null) {
                Matcher matcher = f9328d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                y0.n.h("MpdParser", "Unable to parse CEA-708 service block number from: " + eVar.f9338b);
            }
        }
        return -1;
    }

    protected static long H(XmlPullParser xmlPullParser, String str, long j2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j2 : n0.M0(attributeValue);
    }

    protected static e I(XmlPullParser xmlPullParser, String str) {
        String r0 = r0(xmlPullParser, "schemeIdUri", "");
        String r02 = r0(xmlPullParser, "value", null);
        String r03 = r0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!o0.d(xmlPullParser, str));
        return new e(r0, r02, r03);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    protected static int J(XmlPullParser xmlPullParser) {
        char c2;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null) {
            return -1;
        }
        String lowerCase = Ascii.toLowerCase(attributeValue);
        lowerCase.hashCode();
        switch (lowerCase.hashCode()) {
            case 1596796:
                if (lowerCase.equals("4000")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 2937391:
                if (lowerCase.equals("a000")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 3094034:
                if (lowerCase.equals("f800")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 3094035:
                if (lowerCase.equals("f801")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 3133436:
                if (lowerCase.equals("fa01")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 5;
            case 3:
                return 6;
            case 4:
                return 8;
            default:
                return -1;
        }
    }

    protected static int K(XmlPullParser xmlPullParser) {
        int U = U(xmlPullParser, "value", -1);
        if (U <= 0 || U >= 33) {
            return -1;
        }
        return U;
    }

    protected static int L(XmlPullParser xmlPullParser) {
        int bitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || (bitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) == 0) {
            return -1;
        }
        return bitCount;
    }

    protected static long M(XmlPullParser xmlPullParser, String str, long j2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j2 : n0.N0(attributeValue);
    }

    protected static String N(List list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            e eVar = (e) list.get(i4);
            String str = eVar.a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(eVar.f9338b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(eVar.f9338b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    protected static float R(XmlPullParser xmlPullParser, String str, float f4) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f4 : Float.parseFloat(attributeValue);
    }

    protected static float S(XmlPullParser xmlPullParser, float f4) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f4;
        }
        Matcher matcher = f9326b.matcher(attributeValue);
        if (!matcher.matches()) {
            return f4;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        return !TextUtils.isEmpty(matcher.group(2)) ? parseInt / Integer.parseInt(r2) : parseInt;
    }

    protected static int U(XmlPullParser xmlPullParser, String str, int i4) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i4 : Integer.parseInt(attributeValue);
    }

    protected static long W(List list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            e eVar = (e) list.get(i4);
            if (Ascii.equalsIgnoreCase("http://dashif.org/guidelines/last-segment-number", eVar.a)) {
                return Long.parseLong(eVar.f9338b);
            }
        }
        return -1L;
    }

    protected static long X(XmlPullParser xmlPullParser, String str, long j2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j2 : Long.parseLong(attributeValue);
    }

    protected static int Z(XmlPullParser xmlPullParser) {
        int U = U(xmlPullParser, "value", -1);
        if (U < 0) {
            return -1;
        }
        int[] iArr = f9329e;
        if (U < iArr.length) {
            return iArr[U];
        }
        return -1;
    }

    private long b(List list, long j2, long j4, int i4, long j5) {
        int k4 = i4 >= 0 ? i4 + 1 : (int) n0.k(j5 - j2, j4);
        for (int i5 = 0; i5 < k4; i5++) {
            list.add(m(j2, j4));
            j2 += j4;
        }
        return j2;
    }

    private static int p(int i4, int i5) {
        if (i4 == -1) {
            return i5;
        }
        if (i5 == -1) {
            return i4;
        }
        y0.a.g(i4 == i5);
        return i4;
    }

    private static String q(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        y0.a.g(str.equals(str2));
        return str;
    }

    private static void r(ArrayList arrayList) {
        String str;
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                str = null;
                break;
            }
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(i4);
            if (v0.g.f13926c.equals(schemeData.f5677c) && (str = schemeData.f5678d) != null) {
                arrayList.remove(i4);
                break;
            }
            i4++;
        }
        if (str == null) {
            return;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) arrayList.get(i5);
            if (v0.g.f13925b.equals(schemeData2.f5677c) && schemeData2.f5678d == null) {
                arrayList.set(i5, new DrmInitData.SchemeData(v0.g.f13926c, str, schemeData2.f5679e, schemeData2.f5680f));
            }
        }
    }

    protected static String r0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    private static void s(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(size);
            if (!schemeData.c()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    if (((DrmInitData.SchemeData) arrayList.get(i4)).a(schemeData)) {
                        arrayList.remove(size);
                        break;
                    }
                    i4++;
                }
            }
        }
    }

    protected static String s0(XmlPullParser xmlPullParser, String str) {
        String str2 = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str2 = xmlPullParser.getText();
            } else {
                w(xmlPullParser);
            }
        } while (!o0.d(xmlPullParser, str));
        return str2;
    }

    private static long t(long j2, long j4) {
        if (j4 != -9223372036854775807L) {
            j2 = j4;
        }
        if (j2 == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j2;
    }

    private static String u(String str, String str2) {
        if (u.m(str)) {
            return u.b(str2);
        }
        if (u.q(str)) {
            return u.l(str2);
        }
        if (u.p(str) || u.n(str)) {
            return str;
        }
        if (!"application/mp4".equals(str)) {
            return null;
        }
        String e4 = u.e(str2);
        return "text/vtt".equals(e4) ? "application/x-mp4-vtt" : e4;
    }

    private boolean v(String[] strArr) {
        for (String str : strArr) {
            if (str.startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                return true;
            }
        }
        return false;
    }

    public static void w(XmlPullParser xmlPullParser) {
        if (o0.e(xmlPullParser)) {
            int i4 = 1;
            while (i4 != 0) {
                xmlPullParser.next();
                if (o0.e(xmlPullParser)) {
                    i4++;
                } else if (o0.c(xmlPullParser)) {
                    i4--;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    protected int A(XmlPullParser xmlPullParser) {
        char c2;
        String r0 = r0(xmlPullParser, "schemeIdUri", null);
        r0.hashCode();
        int i4 = -1;
        switch (r0.hashCode()) {
            case -2128649360:
                if (r0.equals("urn:dts:dash:audio_channel_configuration:2012")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -1352850286:
                if (r0.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -1138141449:
                if (r0.equals("tag:dolby.com,2014:dash:audio_channel_configuration:2011")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -986633423:
                if (r0.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -79006963:
                if (r0.equals("tag:dts.com,2014:dash:audio_channel_configuration:2012")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 312179081:
                if (r0.equals("tag:dts.com,2018:uhd:audio_channel_configuration")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 2036691300:
                if (r0.equals("urn:dolby:dash:audio_channel_configuration:2011")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
            case 4:
                i4 = K(xmlPullParser);
                break;
            case 1:
                i4 = U(xmlPullParser, "value", -1);
                break;
            case 2:
            case 6:
                i4 = J(xmlPullParser);
                break;
            case 3:
                i4 = Z(xmlPullParser);
                break;
            case 5:
                i4 = L(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!o0.d(xmlPullParser, "AudioChannelConfiguration"));
        return i4;
    }

    protected long B(XmlPullParser xmlPullParser, long j2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j2;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return Float.parseFloat(attributeValue) * 1000000.0f;
    }

    protected List C(XmlPullParser xmlPullParser, List list, boolean z4) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : z4 ? 1 : RecyclerView.UNDEFINED_DURATION;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int parseInt2 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String s02 = s0(xmlPullParser, "BaseURL");
        if (i0.c(s02)) {
            if (attributeValue3 == null) {
                attributeValue3 = s02;
            }
            return Lists.newArrayList(new b[]{new b(s02, attributeValue3, parseInt, parseInt2)});
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            b bVar = (b) list.get(i4);
            String e4 = i0.e(bVar.a, s02);
            String str = attributeValue3 == null ? e4 : attributeValue3;
            if (z4) {
                parseInt = bVar.f9312c;
                parseInt2 = bVar.f9313d;
                str = bVar.f9311b;
            }
            arrayList.add(new b(e4, str, parseInt, parseInt2));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0126  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected android.util.Pair F(org.xmlpull.v1.XmlPullParser r12) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.d.F(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    protected int G(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    protected Pair O(XmlPullParser xmlPullParser, String str, String str2, long j2, long j4, ByteArrayOutputStream byteArrayOutputStream) {
        long X = X(xmlPullParser, "id", 0L);
        long X2 = X(xmlPullParser, "duration", -9223372036854775807L);
        long X3 = X(xmlPullParser, "presentationTime", 0L);
        long S0 = n0.S0(X2, 1000L, j2);
        long S02 = n0.S0(X3 - j4, 1000000L, j2);
        String r0 = r0(xmlPullParser, "messageData", null);
        byte[] P = P(xmlPullParser, byteArrayOutputStream);
        Long valueOf = Long.valueOf(S02);
        if (r0 != null) {
            P = n0.o0(r0);
        }
        return Pair.create(valueOf, d(str, str2, X, S0, P));
    }

    protected byte[] P(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, Charsets.UTF_8.name());
        xmlPullParser.nextToken();
        while (!o0.d(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    newSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    newSerializer.endDocument();
                    break;
                case 2:
                    newSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i4 = 0; i4 < xmlPullParser.getAttributeCount(); i4++) {
                        newSerializer.attribute(xmlPullParser.getAttributeNamespace(i4), xmlPullParser.getAttributeName(i4), xmlPullParser.getAttributeValue(i4));
                    }
                    break;
                case 3:
                    newSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    newSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    newSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    newSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    newSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    newSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    newSerializer.comment(xmlPullParser.getText());
                    break;
                case 10:
                    newSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
            xmlPullParser.nextToken();
        }
        newSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    protected f Q(XmlPullParser xmlPullParser) {
        ByteArrayOutputStream byteArrayOutputStream;
        long j2;
        ArrayList arrayList;
        String r0 = r0(xmlPullParser, "schemeIdUri", "");
        String r02 = r0(xmlPullParser, "value", "");
        long X = X(xmlPullParser, "timescale", 1L);
        long X2 = X(xmlPullParser, "presentationTimeOffset", 0L);
        ArrayList arrayList2 = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(512);
        while (true) {
            xmlPullParser.next();
            if (o0.f(xmlPullParser, "Event")) {
                byteArrayOutputStream = byteArrayOutputStream2;
                long j4 = X2;
                j2 = X2;
                arrayList = arrayList2;
                arrayList.add(O(xmlPullParser, r0, r02, X, j4, byteArrayOutputStream));
            } else {
                byteArrayOutputStream = byteArrayOutputStream2;
                j2 = X2;
                arrayList = arrayList2;
                w(xmlPullParser);
            }
            if (o0.d(xmlPullParser, "EventStream")) {
                break;
            }
            arrayList2 = arrayList;
            byteArrayOutputStream2 = byteArrayOutputStream;
            X2 = j2;
        }
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            Pair pair = (Pair) arrayList.get(i4);
            jArr[i4] = ((Long) pair.first).longValue();
            eventMessageArr[i4] = (EventMessage) pair.second;
        }
        return e(r0, r02, X, jArr, eventMessageArr);
    }

    protected i T(XmlPullParser xmlPullParser) {
        return d0(xmlPullParser, "sourceURL", "range");
    }

    protected q V(XmlPullParser xmlPullParser) {
        return new q(xmlPullParser.getAttributeValue(null, "lang"), s0(xmlPullParser, "Label"));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x01dc A[LOOP:0: B:18:0x00a0->B:26:0x01dc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected h1.c Y(org.xmlpull.v1.XmlPullParser r47, android.net.Uri r48) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.d.Y(org.xmlpull.v1.XmlPullParser, android.net.Uri):h1.c");
    }

    protected Pair a0(XmlPullParser xmlPullParser, List list, long j2, long j4, long j5, long j6, boolean z4) {
        long j7;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object obj;
        long j8;
        k l02;
        d dVar = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        Object obj2 = null;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        long M = M(xmlPullParser2, "start", j2);
        long j9 = -9223372036854775807L;
        long j10 = j5 != -9223372036854775807L ? j5 + M : -9223372036854775807L;
        long M2 = M(xmlPullParser2, "duration", -9223372036854775807L);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        long j11 = j4;
        boolean z5 = false;
        long j12 = -9223372036854775807L;
        k kVar = null;
        e eVar = null;
        while (true) {
            xmlPullParser.next();
            if (o0.f(xmlPullParser2, "BaseURL")) {
                if (!z5) {
                    j11 = dVar.B(xmlPullParser2, j11);
                    z5 = true;
                }
                arrayList6.addAll(dVar.C(xmlPullParser2, list, z4));
                arrayList3 = arrayList5;
                arrayList = arrayList6;
                j8 = j9;
                obj = obj2;
                arrayList2 = arrayList4;
            } else {
                if (o0.f(xmlPullParser2, "AdaptationSet")) {
                    j7 = j11;
                    arrayList = arrayList6;
                    arrayList2 = arrayList4;
                    arrayList2.add(y(xmlPullParser, !arrayList6.isEmpty() ? arrayList6 : list, kVar, M2, j11, j12, j10, j6, z4));
                    xmlPullParser2 = xmlPullParser;
                    arrayList3 = arrayList5;
                } else {
                    j7 = j11;
                    ArrayList arrayList7 = arrayList5;
                    arrayList = arrayList6;
                    arrayList2 = arrayList4;
                    xmlPullParser2 = xmlPullParser;
                    if (o0.f(xmlPullParser2, "EventStream")) {
                        arrayList7.add(Q(xmlPullParser));
                        arrayList3 = arrayList7;
                    } else if (o0.f(xmlPullParser2, "SegmentBase")) {
                        arrayList3 = arrayList7;
                        kVar = j0(xmlPullParser2, null);
                        obj = null;
                        j11 = j7;
                        j8 = -9223372036854775807L;
                    } else {
                        arrayList3 = arrayList7;
                        if (o0.f(xmlPullParser2, "SegmentList")) {
                            long B = B(xmlPullParser2, -9223372036854775807L);
                            obj = null;
                            l02 = k0(xmlPullParser, null, j10, M2, j7, B, j6);
                            j12 = B;
                            j11 = j7;
                            j8 = -9223372036854775807L;
                        } else {
                            obj = null;
                            if (o0.f(xmlPullParser2, "SegmentTemplate")) {
                                long B2 = B(xmlPullParser2, -9223372036854775807L);
                                j8 = -9223372036854775807L;
                                l02 = l0(xmlPullParser, null, ImmutableList.of(), j10, M2, j7, B2, j6);
                                j12 = B2;
                                j11 = j7;
                            } else {
                                j8 = -9223372036854775807L;
                                if (o0.f(xmlPullParser2, "AssetIdentifier")) {
                                    eVar = I(xmlPullParser2, "AssetIdentifier");
                                } else {
                                    w(xmlPullParser);
                                }
                                j11 = j7;
                            }
                        }
                        kVar = l02;
                    }
                }
                obj = null;
                j8 = -9223372036854775807L;
                j11 = j7;
            }
            if (o0.d(xmlPullParser2, "Period")) {
                return Pair.create(h(attributeValue, M, arrayList2, arrayList3, eVar), Long.valueOf(M2));
            }
            arrayList4 = arrayList2;
            arrayList6 = arrayList;
            obj2 = obj;
            arrayList5 = arrayList3;
            j9 = j8;
            dVar = this;
        }
    }

    protected String[] b0(XmlPullParser xmlPullParser, String str, String[] strArr) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? strArr : attributeValue.split(",");
    }

    protected h1.a c(long j2, int i4, List list, List list2, List list3, List list4) {
        return new h1.a(j2, i4, list, list2, list3, list4);
    }

    protected h c0(XmlPullParser xmlPullParser) {
        String str = null;
        String r0 = r0(xmlPullParser, "moreInformationURL", null);
        String r02 = r0(xmlPullParser, "lang", null);
        String str2 = null;
        String str3 = null;
        while (true) {
            xmlPullParser.next();
            if (o0.f(xmlPullParser, "Title")) {
                str = xmlPullParser.nextText();
            } else if (o0.f(xmlPullParser, "Source")) {
                str2 = xmlPullParser.nextText();
            } else if (o0.f(xmlPullParser, "Copyright")) {
                str3 = xmlPullParser.nextText();
            } else {
                w(xmlPullParser);
            }
            String str4 = str3;
            if (o0.d(xmlPullParser, "ProgramInformation")) {
                return new h(str, str2, str4, r0, r02);
            }
            str3 = str4;
        }
    }

    protected EventMessage d(String str, String str2, long j2, long j4, byte[] bArr) {
        return new EventMessage(str, str2, j4, j2, bArr);
    }

    protected i d0(XmlPullParser xmlPullParser, String str, String str2) {
        long j2;
        long j4;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j2 = Long.parseLong(split[0]);
            if (split.length == 2) {
                j4 = (Long.parseLong(split[1]) - j2) + 1;
                return i(attributeValue, j2, j4);
            }
        } else {
            j2 = 0;
        }
        j4 = -1;
        return i(attributeValue, j2, j4);
    }

    protected f e(String str, String str2, long j2, long[] jArr, EventMessage[] eventMessageArr) {
        return new f(str, str2, j2, jArr, eventMessageArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x01ee A[LOOP:0: B:2:0x006a->B:11:0x01ee, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0198 A[EDGE_INSN: B:12:0x0198->B:13:0x0198 BREAK  A[LOOP:0: B:2:0x006a->B:11:0x01ee], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected h1.d.a e0(org.xmlpull.v1.XmlPullParser r36, java.util.List r37, java.lang.String r38, java.lang.String r39, int r40, int r41, float r42, int r43, int r44, java.lang.String r45, java.util.List r46, java.util.List r47, java.util.List r48, java.util.List r49, h1.k r50, long r51, long r53, long r55, long r57, long r59, boolean r61) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.d.e0(org.xmlpull.v1.XmlPullParser, java.util.List, java.lang.String, java.lang.String, int, int, float, int, int, java.lang.String, java.util.List, java.util.List, java.util.List, java.util.List, h1.k, long, long, long, long, long, boolean):h1.d$a");
    }

    protected androidx.media3.common.a f(String str, String str2, int i4, int i5, float f4, int i6, int i7, int i8, String str3, List list, List list2, String str4, List list3, List list4) {
        String str5 = str4;
        String u2 = u(str2, str5);
        if ("audio/eac3".equals(u2)) {
            u2 = N(list4);
            if ("audio/eac3-joc".equals(u2)) {
                str5 = "ec+3";
            }
        }
        int p02 = p0(list);
        int i02 = i0(list) | f0(list2) | h0(list3) | h0(list4);
        Pair t02 = t0(list3);
        a.b e02 = new a.b().a0(str).Q(str2).o0(u2).O(str5).j0(i8).q0(p02).m0(i02).e0(str3);
        int i9 = -1;
        a.b u02 = e02.t0(t02 != null ? ((Integer) t02.first).intValue() : -1).u0(t02 != null ? ((Integer) t02.second).intValue() : -1);
        if (u.q(u2)) {
            u02.v0(i4).Y(i5).X(f4);
        } else if (u.m(u2)) {
            u02.N(i6).p0(i7);
        } else if (u.p(u2)) {
            if ("application/cea-608".equals(u2)) {
                i9 = D(list2);
            } else if ("application/cea-708".equals(u2)) {
                i9 = E(list2);
            }
            u02.L(i9);
        } else if (u.n(u2)) {
            u02.v0(i4).Y(i5);
        }
        return u02.K();
    }

    protected int f0(List list) {
        int u02;
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            e eVar = (e) list.get(i5);
            if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", eVar.a)) {
                u02 = g0(eVar.f9338b);
            } else if (Ascii.equalsIgnoreCase("urn:tva:metadata:cs:AudioPurposeCS:2007", eVar.a)) {
                u02 = u0(eVar.f9338b);
            }
            i4 |= u02;
        }
        return i4;
    }

    protected c g(long j2, long j4, long j5, boolean z4, long j6, long j7, long j8, long j9, h hVar, o oVar, l lVar, Uri uri, List list) {
        return new c(j2, j4, j5, z4, j6, j7, j8, j9, hVar, oVar, lVar, uri, list);
    }

    protected int g0(String str) {
        if (str == null) {
            return 0;
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case -2060497896:
                if (str.equals("subtitle")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1724546052:
                if (str.equals("description")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1580883024:
                if (str.equals("enhanced-audio-intelligibility")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1574842690:
                if (str.equals("forced_subtitle")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1408024454:
                if (str.equals("alternate")) {
                    c2 = 4;
                    break;
                }
                break;
            case -1396432756:
                if (str.equals("forced-subtitle")) {
                    c2 = 5;
                    break;
                }
                break;
            case 99825:
                if (str.equals("dub")) {
                    c2 = 6;
                    break;
                }
                break;
            case 3343801:
                if (str.equals("main")) {
                    c2 = 7;
                    break;
                }
                break;
            case 3530173:
                if (str.equals("sign")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 552573414:
                if (str.equals("caption")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 899152809:
                if (str.equals("commentary")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 1629013393:
                if (str.equals("emergency")) {
                    c2 = 11;
                    break;
                }
                break;
            case 1855372047:
                if (str.equals("supplementary")) {
                    c2 = '\f';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 3:
            case 5:
                return 128;
            case 1:
                return 512;
            case 2:
                return GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT;
            case 4:
                return 2;
            case 6:
                return 16;
            case 7:
                return 1;
            case '\b':
                return 256;
            case '\t':
                return 64;
            case '\n':
                return 8;
            case 11:
                return 32;
            case '\f':
                return 4;
            default:
                return 0;
        }
    }

    protected g h(String str, long j2, List list, List list2, e eVar) {
        return new g(str, j2, list, list2, eVar);
    }

    protected int h0(List list) {
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (Ascii.equalsIgnoreCase("http://dashif.org/guidelines/trickmode", ((e) list.get(i5)).a)) {
                i4 = GL20.GL_COLOR_BUFFER_BIT;
            }
        }
        return i4;
    }

    protected i i(String str, long j2, long j4) {
        return new i(str, j2, j4);
    }

    protected int i0(List list) {
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            e eVar = (e) list.get(i5);
            if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", eVar.a)) {
                i4 |= g0(eVar.f9338b);
            }
        }
        return i4;
    }

    protected j j(a aVar, String str, List list, String str2, ArrayList arrayList, ArrayList arrayList2) {
        a.b a3 = aVar.a.a();
        if (str == null || !list.isEmpty()) {
            a3.d0(list);
        } else {
            a3.c0(str);
        }
        String str3 = aVar.f9332d;
        if (str3 == null) {
            str3 = str2;
        }
        ArrayList arrayList3 = aVar.f9333e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            r(arrayList3);
            s(arrayList3);
            a3.U(new DrmInitData(str3, arrayList3));
        }
        ArrayList arrayList4 = aVar.f9334f;
        arrayList4.addAll(arrayList2);
        return j.o(aVar.f9335g, a3.K(), aVar.f9330b, aVar.f9331c, arrayList4, aVar.f9336h, aVar.f9337i, null);
    }

    protected k.e j0(XmlPullParser xmlPullParser, k.e eVar) {
        long j2;
        long j4;
        long X = X(xmlPullParser, "timescale", eVar != null ? eVar.f9368b : 1L);
        long X2 = X(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f9369c : 0L);
        long j5 = eVar != null ? eVar.f9381d : 0L;
        long j6 = eVar != null ? eVar.f9382e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split("-");
            j4 = Long.parseLong(split[0]);
            j2 = (Long.parseLong(split[1]) - j4) + 1;
        } else {
            j2 = j6;
            j4 = j5;
        }
        i iVar = eVar != null ? eVar.a : null;
        do {
            xmlPullParser.next();
            if (o0.f(xmlPullParser, "Initialization")) {
                iVar = T(xmlPullParser);
            } else {
                w(xmlPullParser);
            }
        } while (!o0.d(xmlPullParser, "SegmentBase"));
        return n(iVar, X, X2, j4, j2);
    }

    protected k.b k(i iVar, long j2, long j4, long j5, long j6, List list, long j7, List list2, long j8, long j9) {
        return new k.b(iVar, j2, j4, j5, j6, list, j7, list2, n0.G0(j8), n0.G0(j9));
    }

    protected k.b k0(XmlPullParser xmlPullParser, k.b bVar, long j2, long j4, long j5, long j6, long j7) {
        long X = X(xmlPullParser, "timescale", bVar != null ? bVar.f9368b : 1L);
        long X2 = X(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f9369c : 0L);
        long X3 = X(xmlPullParser, "duration", bVar != null ? bVar.f9371e : -9223372036854775807L);
        long X4 = X(xmlPullParser, "startNumber", bVar != null ? bVar.f9370d : 1L);
        long t4 = t(j5, j6);
        List list = null;
        List list2 = null;
        i iVar = null;
        do {
            xmlPullParser.next();
            if (o0.f(xmlPullParser, "Initialization")) {
                iVar = T(xmlPullParser);
            } else if (o0.f(xmlPullParser, "SegmentTimeline")) {
                list = m0(xmlPullParser, X, j4);
            } else if (o0.f(xmlPullParser, "SegmentURL")) {
                if (list2 == null) {
                    list2 = new ArrayList();
                }
                list2.add(n0(xmlPullParser));
            } else {
                w(xmlPullParser);
            }
        } while (!o0.d(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (iVar == null) {
                iVar = bVar.a;
            }
            if (list == null) {
                list = bVar.f9372f;
            }
            if (list2 == null) {
                list2 = bVar.f9376j;
            }
        }
        return k(iVar, X, X2, X4, X3, list, t4, list2, j7, j2);
    }

    protected k.c l(i iVar, long j2, long j4, long j5, long j6, long j7, List list, long j8, n nVar, n nVar2, long j9, long j10) {
        return new k.c(iVar, j2, j4, j5, j6, j7, list, j8, nVar, nVar2, n0.G0(j9), n0.G0(j10));
    }

    protected k.c l0(XmlPullParser xmlPullParser, k.c cVar, List list, long j2, long j4, long j5, long j6, long j7) {
        long X = X(xmlPullParser, "timescale", cVar != null ? cVar.f9368b : 1L);
        long X2 = X(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f9369c : 0L);
        long X3 = X(xmlPullParser, "duration", cVar != null ? cVar.f9371e : -9223372036854775807L);
        long X4 = X(xmlPullParser, "startNumber", cVar != null ? cVar.f9370d : 1L);
        long W = W(list);
        long t4 = t(j5, j6);
        List list2 = null;
        n v02 = v0(xmlPullParser, "media", cVar != null ? cVar.f9378k : null);
        n v03 = v0(xmlPullParser, "initialization", cVar != null ? cVar.f9377j : null);
        i iVar = null;
        do {
            xmlPullParser.next();
            if (o0.f(xmlPullParser, "Initialization")) {
                iVar = T(xmlPullParser);
            } else if (o0.f(xmlPullParser, "SegmentTimeline")) {
                list2 = m0(xmlPullParser, X, j4);
            } else {
                w(xmlPullParser);
            }
        } while (!o0.d(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (iVar == null) {
                iVar = cVar.a;
            }
            if (list2 == null) {
                list2 = cVar.f9372f;
            }
        }
        return l(iVar, X, X2, X4, W, X3, list2, t4, v03, v02, j7, j2);
    }

    protected k.d m(long j2, long j4) {
        return new k.d(j2, j4);
    }

    protected List m0(XmlPullParser xmlPullParser, long j2, long j4) {
        ArrayList arrayList = new ArrayList();
        long j5 = 0;
        long j6 = -9223372036854775807L;
        boolean z4 = false;
        int i4 = 0;
        do {
            xmlPullParser.next();
            if (o0.f(xmlPullParser, "S")) {
                long X = X(xmlPullParser, "t", -9223372036854775807L);
                if (z4) {
                    j5 = b(arrayList, j5, j6, i4, X);
                }
                if (X == -9223372036854775807L) {
                    X = j5;
                }
                j6 = X(xmlPullParser, "d", -9223372036854775807L);
                i4 = U(xmlPullParser, "r", 0);
                z4 = true;
                j5 = X;
            } else {
                w(xmlPullParser);
            }
        } while (!o0.d(xmlPullParser, "SegmentTimeline"));
        if (z4) {
            b(arrayList, j5, j6, i4, n0.S0(j4, j2, 1000L));
        }
        return arrayList;
    }

    protected k.e n(i iVar, long j2, long j4, long j5, long j6) {
        return new k.e(iVar, j2, j4, j5, j6);
    }

    protected i n0(XmlPullParser xmlPullParser) {
        return d0(xmlPullParser, "media", "mediaRange");
    }

    protected o o(String str, String str2) {
        return new o(str, str2);
    }

    protected int o0(String str) {
        if (str == null) {
            return 0;
        }
        return (str.equals("forced_subtitle") || str.equals("forced-subtitle")) ? 2 : 0;
    }

    protected int p0(List list) {
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            e eVar = (e) list.get(i5);
            if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", eVar.a)) {
                i4 |= o0(eVar.f9338b);
            }
        }
        return i4;
    }

    protected l q0(XmlPullParser xmlPullParser) {
        long j2 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        long j5 = -9223372036854775807L;
        float f4 = -3.4028235E38f;
        float f5 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (o0.f(xmlPullParser, "Latency")) {
                j2 = X(xmlPullParser, "target", -9223372036854775807L);
                j4 = X(xmlPullParser, "min", -9223372036854775807L);
                j5 = X(xmlPullParser, "max", -9223372036854775807L);
            } else if (o0.f(xmlPullParser, "PlaybackRate")) {
                f4 = R(xmlPullParser, "min", -3.4028235E38f);
                f5 = R(xmlPullParser, "max", -3.4028235E38f);
            }
            long j6 = j2;
            long j7 = j4;
            long j8 = j5;
            float f6 = f4;
            float f7 = f5;
            if (o0.d(xmlPullParser, "ServiceDescription")) {
                return new l(j6, j7, j8, f6, f7);
            }
            j2 = j6;
            j4 = j7;
            j5 = j8;
            f4 = f6;
            f5 = f7;
        }
    }

    protected Pair t0(List list) {
        String str;
        for (int i4 = 0; i4 < list.size(); i4++) {
            e eVar = (e) list.get(i4);
            if ((Ascii.equalsIgnoreCase("http://dashif.org/thumbnail_tile", eVar.a) || Ascii.equalsIgnoreCase("http://dashif.org/guidelines/thumbnail_tile", eVar.a)) && (str = eVar.f9338b) != null) {
                String[] Z0 = n0.Z0(str, "x");
                if (Z0.length == 2) {
                    try {
                        return Pair.create(Integer.valueOf(Integer.parseInt(Z0[0])), Integer.valueOf(Integer.parseInt(Z0[1])));
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    protected int u0(String str) {
        if (str == null) {
            return 0;
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c2 = 0;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c2 = 1;
                    break;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    c2 = 2;
                    break;
                }
                break;
            case 52:
                if (str.equals("4")) {
                    c2 = 3;
                    break;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    c2 = 4;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return 512;
            case 1:
                return GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 1;
            default:
                return 0;
        }
    }

    protected n v0(XmlPullParser xmlPullParser, String str, n nVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? n.b(attributeValue) : nVar;
    }

    protected o w0(XmlPullParser xmlPullParser) {
        return o(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    @Override // androidx.media3.exoplayer.upstream.c.a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public c a(Uri uri, InputStream inputStream) {
        try {
            XmlPullParser newPullParser = this.a.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return Y(newPullParser, uri);
            }
            throw ParserException.c("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e4) {
            throw ParserException.c(null, e4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0352 A[LOOP:0: B:2:0x007f->B:10:0x0352, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0310 A[EDGE_INSN: B:11:0x0310->B:12:0x0310 BREAK  A[LOOP:0: B:2:0x007f->B:10:0x0352], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected h1.a y(org.xmlpull.v1.XmlPullParser r57, java.util.List r58, h1.k r59, long r60, long r62, long r64, long r66, long r68, boolean r70) {
        /*
            Method dump skipped, instructions count: 877
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.d.y(org.xmlpull.v1.XmlPullParser, java.util.List, h1.k, long, long, long, long, long, boolean):h1.a");
    }

    protected void z(XmlPullParser xmlPullParser) {
        w(xmlPullParser);
    }
}
