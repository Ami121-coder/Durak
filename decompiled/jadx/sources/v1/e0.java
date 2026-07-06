package v1;

import androidx.media3.common.Metadata;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: c, reason: collision with root package name */
    private static final Pattern f14194c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f14195b = -1;

    private boolean b(String str) {
        Matcher matcher = f14194c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt((String) y0.n0.h(matcher.group(1)), 16);
            int parseInt2 = Integer.parseInt((String) y0.n0.h(matcher.group(2)), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.a = parseInt;
            this.f14195b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.a == -1 || this.f14195b == -1) ? false : true;
    }

    public boolean c(Metadata metadata) {
        for (int i4 = 0; i4 < metadata.e(); i4++) {
            Metadata.Entry d3 = metadata.d(i4);
            if (d3 instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) d3;
                if ("iTunSMPB".equals(commentFrame.f7531d) && b(commentFrame.f7532e)) {
                    return true;
                }
            } else if (d3 instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) d3;
                if ("com.apple.iTunes".equals(internalFrame.f7538c) && "iTunSMPB".equals(internalFrame.f7539d) && b(internalFrame.f7540e)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
