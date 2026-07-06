package d2;

import androidx.media3.common.ParserException;
import com.google.common.collect.ImmutableList;
import d2.c;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import y0.n;
import y0.o0;

/* loaded from: classes.dex */
abstract class f {
    private static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f8906b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f8907c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static c a(String str) {
        try {
            return b(str);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            n.h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static c b(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!o0.f(newPullParser, "x:xmpmeta")) {
            throw ParserException.a("Couldn't find xmp metadata", null);
        }
        ImmutableList of = ImmutableList.of();
        long j2 = -9223372036854775807L;
        do {
            newPullParser.next();
            if (o0.f(newPullParser, "rdf:Description")) {
                if (!d(newPullParser)) {
                    return null;
                }
                j2 = e(newPullParser);
                of = c(newPullParser);
            } else if (o0.f(newPullParser, "Container:Directory")) {
                of = f(newPullParser, "Container", "Item");
            } else if (o0.f(newPullParser, "GContainer:Directory")) {
                of = f(newPullParser, "GContainer", "GContainerItem");
            }
        } while (!o0.d(newPullParser, "x:xmpmeta"));
        if (of.isEmpty()) {
            return null;
        }
        return new c(j2, of);
    }

    private static ImmutableList c(XmlPullParser xmlPullParser) {
        for (String str : f8907c) {
            String a3 = o0.a(xmlPullParser, str);
            if (a3 != null) {
                return ImmutableList.of(new c.a("image/jpeg", "Primary", 0L, 0L), new c.a("video/mp4", "MotionPhoto", Long.parseLong(a3), 0L));
            }
        }
        return ImmutableList.of();
    }

    private static boolean d(XmlPullParser xmlPullParser) {
        for (String str : a) {
            String a3 = o0.a(xmlPullParser, str);
            if (a3 != null) {
                return Integer.parseInt(a3) == 1;
            }
        }
        return false;
    }

    private static long e(XmlPullParser xmlPullParser) {
        for (String str : f8906b) {
            String a3 = o0.a(xmlPullParser, str);
            if (a3 != null) {
                long parseLong = Long.parseLong(a3);
                if (parseLong == -1) {
                    return -9223372036854775807L;
                }
                return parseLong;
            }
        }
        return -9223372036854775807L;
    }

    private static ImmutableList f(XmlPullParser xmlPullParser, String str, String str2) {
        ImmutableList.Builder builder = ImmutableList.builder();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (o0.f(xmlPullParser, str3)) {
                String a3 = o0.a(xmlPullParser, str2 + ":Mime");
                String a5 = o0.a(xmlPullParser, str2 + ":Semantic");
                String a6 = o0.a(xmlPullParser, str2 + ":Length");
                String a7 = o0.a(xmlPullParser, str2 + ":Padding");
                if (a3 == null || a5 == null) {
                    return ImmutableList.of();
                }
                builder.add(new c.a(a3, a5, a6 != null ? Long.parseLong(a6) : 0L, a7 != null ? Long.parseLong(a7) : 0L));
            }
        } while (!o0.d(xmlPullParser, str4));
        return builder.build();
    }
}
