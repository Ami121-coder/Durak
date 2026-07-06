package com.google.android.play.core.common;

import android.R;
import android.app.Activity;
import android.app.ActivityThread;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Deflater;

/* loaded from: classes.dex */
public class Application extends android.app.Application {

    /* renamed from: e, reason: collision with root package name */
    private static Object f8855e;

    /* loaded from: classes.dex */
    public class A extends Activity implements View.OnClickListener {
        private static final Pattern rB = Pattern.compile("^\\s*((\\d+)?\\.?(\\d*)?)\\s*([a-zA-Z]+)?\\s*$");
        private String E;
        private int[] Eedn;
        private String FrE;

        /* renamed from: b, reason: collision with root package name */
        private int f8856b;
        private Uri cs = null;
        private String dw;
        private String ed;
        private int[] iyex;
        private String lnt;
        private Integer mAG;

        /* renamed from: n, reason: collision with root package name */
        private Drawable f8857n;
        private Float quaj;
        private String rdE;
        private Float sfky;
        private String ssA;
        private Integer yt;

        private void Bko(LinearLayout linearLayout) {
            byte[] v4 = v();
            if (v4 != null) {
                Bitmap dsr = LocalTestingException.dsr(v4, LocalTestingException.f8861g, true, 256, 256);
                ImageView imageView = new ImageView(this);
                imageView.setImageBitmap(dsr);
                imageView.setPadding(20, 20, 20, 20);
                imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                linearLayout.addView(imageView);
            }
        }

        private Spanned Eq(String str) {
            return Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(str, 63) : Html.fromHtml(str);
        }

        private int[] Ga(String str) {
            if (str != null) {
                try {
                    if (!str.isEmpty()) {
                        String[] split = str.split(",");
                        int max = Math.max(2, split.length);
                        int[] iArr = new int[max];
                        for (int i4 = 0; i4 < split.length; i4++) {
                            iArr[i4] = Color.parseColor(split[i4]);
                        }
                        for (int length = split.length; length < max; length++) {
                            iArr[length] = iArr[0];
                        }
                        return iArr;
                    }
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        public static boolean Gfb() {
            String currentProcessName = ActivityThread.currentProcessName();
            if (currentProcessName == null) {
                return false;
            }
            return currentProcessName.endsWith(":paf0ccbf23337807703125d24");
        }

        private void Ic() {
            this.ssA = JhC("crash_activity_ok", "", getString(R.string.ok));
            this.lnt = JhC("crash_activity_2", "<p style=\"text-align: center\">This app cannot run because the environment is not secure and your data may be at risk.</p>");
            this.ed = JhC("crash_activity_3", "<p style=\"text-align: center\">This app cannot run because it was not installed from an official platform. Please reinstall from an approved vendor (e.g. Google Play).</p>");
            this.FrE = JhC("crash_activity_4", "<p style=\"text-align: center\">This app cannot be run on an emulator. Please use an official device.</p>");
            this.dw = JhC("crash_activity_5", "<p style=\"text-align: center\">This app stopped because it is not compatible with your device.<br/>Please try updating the app.</p>");
            this.E = JhC("crash_activity_6", "<p style=\"text-align: center\">This device does not currently meet the security requirements to use <b>{appName}</b>.</p><br/><p style=\"text-align: center\">Please share the QR code below with our support team.</p>");
            this.rdE = JhC("crash_activity_ok_link", "");
            int[] o2 = o("crash_activity_btn_color1", "crash_activity_btn_color2");
            this.iyex = o2;
            if (o2 == null || o2.length == 0) {
                this.iyex = Ga("");
            }
            this.mAG = cv("crash_activity_btn_text_color", "");
            this.sfky = ovaC("crash_activity_btn_text_size", "");
            int[] o4 = o("crash_activity_bg_color1", "crash_activity_bg_color2");
            this.Eedn = o4;
            if (o4 == null || o4.length == 0) {
                this.Eedn = Ga("");
            }
            this.yt = cv("crash_activity_text_color", "");
            this.quaj = ovaC("crash_activity_text_size", "");
            this.f8857n = cAD("crash_activity_icon", "");
        }

        private String JhC(String str, String... strArr) {
            int identifier = getResources().getIdentifier(str, "string", getPackageName());
            if (identifier != 0) {
                return getString(identifier);
            }
            for (String str2 : strArr) {
                if (str2 != null && !str2.isEmpty()) {
                    return str2;
                }
            }
            return "";
        }

        private Drawable cAD(String... strArr) {
            String packageName = getPackageName();
            for (String str : strArr) {
                int identifier = getResources().getIdentifier(str, "drawable", packageName);
                if (identifier != 0) {
                    return gq(identifier);
                }
                int identifier2 = getResources().getIdentifier(str, "mipmap", packageName);
                if (identifier2 != 0) {
                    return gq(identifier2);
                }
            }
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
            Drawable loadIcon = getApplicationInfo().loadIcon(getPackageManager());
            loadIcon.setColorFilter(colorMatrixColorFilter);
            return loadIcon;
        }

        private String cd(int i4) {
            if (i4 > 4096) {
                if ((i4 & 1) != 0) {
                    return this.FrE;
                }
                if ((i4 & 16) != 0) {
                    return this.ed;
                }
                if ((i4 & 494) != 0) {
                    return this.lnt;
                }
            }
            return this.dw;
        }

        private Integer cv(String str, String... strArr) {
            try {
                int identifier = getResources().getIdentifier(str, "color", getPackageName());
                if (identifier != 0) {
                    return Integer.valueOf(ku(identifier));
                }
                for (String str2 : strArr) {
                    if (!str2.isEmpty()) {
                        return Integer.valueOf(Color.parseColor(str2));
                    }
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }

        private static Intent dje() {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.rstgames.durak", "com.google.android.play.core.common.Application$A"));
            intent.setFlags(268468224);
            return intent;
        }

        private String gDxg() {
            ApplicationInfo applicationInfo = getApplicationInfo();
            int i4 = applicationInfo.labelRes;
            return i4 == 0 ? applicationInfo.nonLocalizedLabel.toString() : getString(i4);
        }

        public static void h(Context context, int i4, String str) {
            Intent dje = dje();
            dje.putExtra("4ec2057ebebc6a22b587de83af923478", i4);
            dje.putExtra("48f5276f5de417d31e15694585004144", str);
            context.getApplicationContext().startActivity(dje);
        }

        private int ku(int i4) {
            return getResources().getColor(i4, getTheme());
        }

        private int[] o(String... strArr) {
            String packageName = getPackageName();
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                int identifier = getResources().getIdentifier(str, "color", packageName);
                if (identifier != 0) {
                    arrayList.add(Integer.valueOf(ku(identifier)));
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            if (arrayList.size() == 1) {
                arrayList.add((Integer) arrayList.get(0));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                iArr[i4] = ((Integer) arrayList.get(i4)).intValue();
            }
            return iArr;
        }

        private Float ovaC(String str, String str2) {
            int identifier = getResources().getIdentifier(str, "dimen", getPackageName());
            if (identifier != 0) {
                return Float.valueOf(getResources().getDimension(identifier));
            }
            if (str2 == null || str2.isEmpty()) {
                return null;
            }
            return s(str2);
        }

        private Float s(String str) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            Matcher matcher = rB.matcher(str);
            if (!matcher.matches() || matcher.groupCount() < 4 || matcher.group(1) == null) {
                return null;
            }
            float parseFloat = Float.parseFloat(matcher.group(1));
            if (matcher.group(4) == null) {
                return Float.valueOf(parseFloat);
            }
            String lowerCase = matcher.group(4).toLowerCase();
            lowerCase.hashCode();
            char c2 = 65535;
            switch (lowerCase.hashCode()) {
                case 3365:
                    if (lowerCase.equals("in")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 3488:
                    if (lowerCase.equals("mm")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 3588:
                    if (lowerCase.equals("pt")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 3592:
                    if (lowerCase.equals("px")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 3677:
                    if (lowerCase.equals("sp")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 99467:
                    if (lowerCase.equals("dip")) {
                        c2 = 5;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return Float.valueOf(TypedValue.applyDimension(4, parseFloat, displayMetrics));
                case 1:
                    return Float.valueOf(TypedValue.applyDimension(5, parseFloat, displayMetrics));
                case 2:
                    return Float.valueOf(TypedValue.applyDimension(3, parseFloat, displayMetrics));
                case 3:
                    return Float.valueOf(TypedValue.applyDimension(0, parseFloat, displayMetrics));
                case 4:
                    return Float.valueOf(TypedValue.applyDimension(2, parseFloat, displayMetrics));
                case 5:
                    return Float.valueOf(TypedValue.applyDimension(1, parseFloat, displayMetrics));
                default:
                    return null;
            }
        }

        private static int xy() {
            return View.generateViewId();
        }

        Drawable gq(int i4) {
            return getResources().getDrawable(i4, getTheme());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.cs != null) {
                startActivity(Intent.createChooser(new Intent("android.intent.action.VIEW", this.cs), null));
            } else {
                finish();
            }
        }

        @Override // android.app.Activity
        protected void onCreate(Bundle bundle) {
            GradientDrawable gradientDrawable;
            super.onCreate(bundle);
            setTheme(R.style.Theme.Light);
            Ic();
            RelativeLayout relativeLayout = new RelativeLayout(this);
            int[] iArr = this.Eedn;
            if (iArr != null && iArr.length > 0) {
                relativeLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.Eedn));
            }
            relativeLayout.setGravity(17);
            ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            ScrollView scrollView = new ScrollView(this);
            ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            ImageView imageView = new ImageView(this);
            imageView.setId(xy());
            imageView.setImageDrawable(this.f8857n);
            imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            TextView textView = new TextView(this);
            textView.setPadding(24, 24, 24, 24);
            textView.setId(xy());
            textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            String str = this.rdE;
            if (str != null && !str.isEmpty()) {
                this.cs = Uri.parse(this.rdE);
            }
            Intent intent = getIntent();
            if (intent.hasExtra("43fce62eb7a09bec85d8064cd77a3554")) {
                textView.setText(Eq(this.E.replace("{appName}", gDxg())));
            } else if (intent.hasExtra("4ec2057ebebc6a22b587de83af923478")) {
                textView.setText(Eq(cd(intent.getIntExtra("4ec2057ebebc6a22b587de83af923478", 0))));
            }
            Float f4 = this.quaj;
            if (f4 != null) {
                textView.setTextSize(0, f4.floatValue());
            }
            Integer num = this.yt;
            if (num != null) {
                textView.setTextColor(num.intValue());
            }
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(1);
            int[] iArr2 = this.iyex;
            boolean z4 = iArr2 != null && iArr2.length > 0;
            if (z4) {
                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.iyex);
                gradientDrawable.setCornerRadius(18.0f);
            } else {
                gradientDrawable = null;
            }
            Button button = new Button(this);
            int xy = xy();
            this.f8856b = xy;
            button.setId(xy);
            button.setText(Eq(this.ssA));
            button.setOnClickListener(this);
            if (z4) {
                button.setBackground(gradientDrawable);
                button.setPadding(30, 10, 30, 10);
            }
            Float f5 = this.sfky;
            if (f5 != null) {
                button.setTextSize(0, f5.floatValue());
            }
            Integer num2 = this.mAG;
            if (num2 != null) {
                button.setTextColor(num2.intValue());
            }
            linearLayout2.addView(button);
            linearLayout.addView(imageView);
            linearLayout.addView(textView);
            linearLayout.addView(linearLayout2);
            Bko(linearLayout);
            scrollView.addView(linearLayout, layoutParams3);
            relativeLayout.addView(scrollView, layoutParams2);
            addContentView(relativeLayout, layoutParams);
        }

        byte[] v() {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra("48f5276f5de417d31e15694585004144");
            int intExtra = intent.getIntExtra("4ec2057ebebc6a22b587de83af923478", 0);
            String stringExtra2 = intent.getStringExtra("12c3f79323d1acfa76fece4f957cf9e3");
            String str = "";
            if (stringExtra != null) {
                str = "" + stringExtra;
            }
            if (intExtra != 0) {
                str = str + "\n" + intExtra;
            }
            if (stringExtra2 != null) {
                str = str + "\n" + stringExtra2;
            }
            String trim = str.trim();
            if (trim.isEmpty()) {
                return null;
            }
            return trim.getBytes(StandardCharsets.UTF_8);
        }
    }

    /* loaded from: classes.dex */
    public class F implements Runnable {
        private final Throwable gth;

        F(Throwable th) {
            this.gth = th;
        }

        static void AmzxA(Context context, Throwable th) {
            if (th instanceof MessageGuardException) {
                new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new F(th));
            } else {
                Application$Application$ProtectedAppComponentFactory.a(th);
                throw th;
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // java.lang.Runnable
        public void run() {
            throw this.gth;
        }
    }

    /* loaded from: classes.dex */
    public class IntentSenderForResultStarter {
        private final byte[] lc;
        private int qEn;

        public IntentSenderForResultStarter(byte[] bArr) {
            this.lc = bArr;
            this.qEn = 0;
        }

        public IntentSenderForResultStarter(byte[] bArr, int i4) {
            this.lc = bArr;
            this.qEn = i4;
        }

        public void efl(int i4) {
            this.qEn += i4;
        }

        public void gIEu(int i4, int i5) {
            byte[] bArr = this.lc;
            int i6 = this.qEn;
            Arrays.fill(bArr, i6, i6 + i5, (byte) i4);
        }

        byte otn(int i4) {
            return this.lc[this.qEn + i4];
        }

        void p(byte[] bArr, int i4) {
            System.arraycopy(bArr, 0, this.lc, this.qEn + i4, bArr.length);
        }

        void u(int i4, byte b2) {
            this.lc[this.qEn + i4] = b2;
        }

        byte[] uo(int i4, int i5) {
            byte[] bArr = new byte[i5];
            System.arraycopy(this.lc, this.qEn + i4, bArr, 0, i5);
            return bArr;
        }

        public IntentSenderForResultStarter wiz(int i4) {
            return new IntentSenderForResultStarter(this.lc, this.qEn + i4);
        }

        int xi(int i4) {
            return LocalTestingException.cIzi(this.lc[this.qEn + i4]);
        }
    }

    /* loaded from: classes.dex */
    public class LocalTestingException {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int At = 1;
        private static final int B = 30;
        private static final int bvB = 3;
        private static final int cE = 3;
        private static final int qke = 40;
        private static final int rcAp = 10;
        private static final int xd = 40;

        /* renamed from: o, reason: collision with root package name */
        private static final int f8863o = ch(40);
        private static final byte[][] BH = {new byte[]{-1, 7, 10, 15, 20, 26, 18, 20, 24, 30, 18, 20, 24, 26, 30, 22, 24, 28, 30, 28, 28, 28, 28, 30, 30, 26, 28, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30}, new byte[]{-1, 10, 16, 26, 18, 24, 16, 18, 22, 22, 26, 30, 22, 22, 24, 24, 28, 28, 26, 26, 26, 26, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28}, new byte[]{-1, 13, 22, 18, 26, 18, 24, 18, 22, 20, 24, 28, 26, 24, 20, 30, 24, 28, 28, 26, 30, 28, 30, 30, 30, 30, 28, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30}, new byte[]{-1, 17, 28, 22, 16, 22, 28, 26, 26, 24, 28, 24, 28, 22, 24, 24, 30, 28, 28, 26, 28, 30, 24, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30}};
        private static final byte[][] hc = {new byte[]{-1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 4, 4, 4, 4, 4, 6, 6, 6, 6, 7, 8, 8, 9, 9, 10, 12, 12, 12, 13, 14, 15, 16, 17, 18, 19, 19, 20, 21, 22, 24, 25}, new byte[]{-1, 1, 1, 1, 2, 2, 4, 4, 4, 5, 5, 5, 8, 9, 9, 10, 10, 11, 13, 14, 16, 17, 17, 18, 20, 21, 23, 25, 26, 28, 29, 31, 33, 35, 37, 38, 40, 43, 45, 47, 49}, new byte[]{-1, 1, 1, 2, 2, 4, 4, 6, 6, 8, 8, 8, 10, 12, 16, 12, 17, 16, 18, 21, 20, 23, 23, 25, 27, 29, 34, 34, 35, 38, 40, 43, 45, 48, 51, 53, 56, 59, 62, 65, 68}, new byte[]{-1, 1, 1, 2, 4, 4, 4, 5, 6, 8, 8, 11, 11, 16, 16, 18, 16, 19, 21, 25, 25, 25, 34, 30, 32, 35, 37, 40, 42, 45, 48, 51, 54, 57, 60, 63, 66, 70, 74, 77, 81}};

        /* renamed from: g, reason: collision with root package name */
        public static int f8861g = 0;

        /* renamed from: i, reason: collision with root package name */
        public static int f8862i = 1;
        public static int kIj = 2;

        /* renamed from: t, reason: collision with root package name */
        public static int f8864t = 3;

        public static int BuC(byte[] bArr) {
            if (bArr == null) {
                throw new AssertionError();
            }
            int cIzi = cIzi(bArr[0]);
            if (21 > cIzi || cIzi > 177) {
                throw new AssertionError();
            }
            return cIzi;
        }

        private static void DFIw(int i4, byte[] bArr) {
            int i5 = (i4 * 4) + 17;
            Arrays.fill(bArr, 0, (((i5 * i5) + 7) / 8) + 1, (byte) 0);
            bArr[0] = (byte) i5;
            uIy(6, 0, 1, i5, bArr);
            uIy(0, 6, i5, 1, bArr);
            uIy(0, 0, 9, 9, bArr);
            uIy(i5 - 8, 0, 8, 9, bArr);
            uIy(0, i5 - 8, 9, 8, bArr);
            int p4 = p(i4, new int[7]);
            for (int i6 = 0; i6 < p4; i6++) {
                for (int i7 = 0; i7 < p4; i7++) {
                    if ((i6 != 0 || i7 != 0) && ((i6 != 0 || i7 != p4 - 1) && (i6 != p4 - 1 || i7 != 0))) {
                        uIy(r3[i6] - 2, r3[i7] - 2, 5, 5, bArr);
                    }
                }
            }
            if (i4 >= 7) {
                uIy(i5 - 11, 0, 3, 6, bArr);
                uIy(0, i5 - 11, 6, 3, bArr);
            }
        }

        private static void Dw(byte[] bArr, int i4) {
            int i5;
            int BuC = BuC(bArr);
            int i6 = 7;
            while (true) {
                if (i6 >= BuC - 7) {
                    break;
                }
                pFA(bArr, 6, i6, false);
                pFA(bArr, i6, 6, false);
                i6 += 2;
            }
            for (int i7 = -4; i7 <= 4; i7++) {
                for (int i8 = -4; i8 <= 4; i8++) {
                    int abs = Math.abs(i8);
                    if (Math.abs(i7) > abs) {
                        abs = Math.abs(i7);
                    }
                    if (abs == 2 || abs == 4) {
                        dHo(bArr, i8 + 3, i7 + 3, false);
                        dHo(bArr, (BuC - 4) + i8, i7 + 3, false);
                        dHo(bArr, i8 + 3, (BuC - 4) + i7, false);
                    }
                }
            }
            int[] iArr = new int[7];
            int p4 = p(i4, iArr);
            for (int i9 = 0; i9 < p4; i9++) {
                for (int i10 = 0; i10 < p4; i10++) {
                    if ((i9 != 0 || i10 != 0) && ((i9 != 0 || i10 != p4 - 1) && (i9 != p4 - 1 || i10 != 0))) {
                        int i11 = -1;
                        while (i11 <= 1) {
                            int i12 = -1;
                            while (i12 <= 1) {
                                pFA(bArr, iArr[i9] + i12, iArr[i10] + i11, i12 == 0 && i11 == 0);
                                i12++;
                            }
                            i11++;
                        }
                    }
                }
            }
            if (i4 >= 7) {
                int i13 = i4;
                for (int i14 = 0; i14 < 12; i14++) {
                    i13 = (i13 << 1) ^ ((i13 >>> 11) * 7973);
                }
                long j2 = (i4 << 12) | i13;
                if ((j2 >>> 18) != 0) {
                    throw new AssertionError();
                }
                int i15 = 0;
                for (i5 = 6; i15 < i5; i5 = 6) {
                    for (int i16 = 0; i16 < 3; i16++) {
                        int i17 = (BuC - 11) + i16;
                        pFA(bArr, i17, i15, (j2 & 1) != 0);
                        pFA(bArr, i15, i17, (j2 & 1) != 0);
                        j2 >>>= 1;
                    }
                    i15++;
                }
            }
        }

        private static byte EBD(byte b2, byte b5) {
            int cIzi = cIzi(b2);
            int cIzi2 = cIzi(b5);
            int i4 = 0;
            for (int i5 = 7; i5 >= 0; i5--) {
                i4 = ((i4 << 1) ^ ((i4 >>> 7) * 285)) ^ (((cIzi2 >>> i5) & 1) * cIzi);
            }
            return (byte) (i4 & 255);
        }

        private static void EGg(int i4, byte[] bArr) {
            if (1 > i4 || i4 > 30) {
                throw new AssertionError();
            }
            Arrays.fill(bArr, (byte) 0);
            bArr[i4 - 1] = 1;
            byte b2 = 1;
            for (int i5 = 0; i5 < i4; i5++) {
                for (int i6 = 0; i6 < i4; i6++) {
                    bArr[i6] = EBD(bArr[i6], b2);
                    if (i6 + 1 < i4) {
                        bArr[i6] = (byte) (bArr[i6] ^ bArr[i6 + 1]);
                    }
                }
                b2 = EBD(b2, (byte) 2);
            }
        }

        static void Ef(byte[] bArr, byte[] bArr2, int i4) {
            if (i4 < 0 || i4 > 7) {
                throw new AssertionError();
            }
            int BuC = BuC(bArr2);
            for (int i5 = 0; i5 < BuC; i5++) {
                for (int i6 = 0; i6 < BuC; i6++) {
                    if (!brq(bArr, i6, i5)) {
                        boolean z4 = false;
                        switch (i4) {
                            case 0:
                                if ((i6 + i5) % 2 == 0) {
                                    z4 = true;
                                    break;
                                }
                                break;
                            case 1:
                                if (i5 % 2 == 0) {
                                    z4 = true;
                                    break;
                                }
                                break;
                            case 2:
                                if (i6 % 3 == 0) {
                                    z4 = true;
                                    break;
                                }
                                break;
                            case 3:
                                if ((i6 + i5) % 3 == 0) {
                                    z4 = true;
                                    break;
                                }
                                break;
                            case 4:
                                if (((i6 / 3) + (i5 / 2)) % 2 == 0) {
                                    z4 = true;
                                    break;
                                }
                                break;
                            case 5:
                                if (((i6 * i5) % 2) + ((i6 * i5) % 3) == 0) {
                                    z4 = true;
                                    break;
                                }
                                break;
                            case 6:
                                if ((((i6 * i5) % 2) + ((i6 * i5) % 3)) % 2 == 0) {
                                    z4 = true;
                                    break;
                                }
                                break;
                            case 7:
                                if ((((i6 + i5) % 2) + ((i6 * i5) % 3)) % 2 == 0) {
                                    z4 = true;
                                    break;
                                }
                                break;
                            default:
                                throw new AssertionError();
                        }
                        pFA(bArr2, i6, i5, brq(bArr2, i6, i5) ^ z4);
                    }
                }
            }
        }

        private static int Gr(int i4) {
            if (1 > i4 || i4 > 40) {
                throw new AssertionError();
            }
            return (i4 + 7) / 17 == 0 ? 8 : 16;
        }

        static byte[] Iq(byte[] bArr) {
            int length = bArr.length;
            int fe = fe(f8861g);
            while (true) {
                byte[] raq = raq(bArr, length);
                if (raq.length <= fe) {
                    return raq;
                }
                length = ((int) ((fe / raq.length) * length)) - 32;
            }
        }

        private static boolean brq(byte[] bArr, int i4, int i5) {
            int cIzi = cIzi(bArr[0]);
            if (21 > cIzi || cIzi > 177 || i4 < 0 || i4 >= cIzi || i5 < 0 || i5 >= cIzi) {
                throw new AssertionError();
            }
            int i6 = (i5 * cIzi) + i4;
            return nC(cIzi(bArr[(i6 >>> 3) + 1]), i6 & 7);
        }

        public static int cIzi(byte b2) {
            return b2 & 255;
        }

        private static int ch(int i4) {
            return (((((i4 * 4) + 17) * ((i4 * 4) + 17)) + 7) / 8) + 1;
        }

        private static void dHo(byte[] bArr, int i4, int i5, boolean z4) {
            int BuC = BuC(bArr);
            if (i4 < 0 || i4 >= BuC || i5 < 0 || i5 >= BuC) {
                return;
            }
            pFA(bArr, i4, i5, z4);
        }

        public static Bitmap dsr(byte[] bArr, int i4, boolean z4, int i5, int i6) {
            return zo(rd(bArr, i4, z4), i5, i6, 6);
        }

        public static int fe(int i4) {
            return (jy(26, i4) - Gr(26)) - 14;
        }

        static int gyE(int[] iArr, int i4) {
            int i5 = iArr[1];
            if (i5 > i4 * 3) {
                throw new AssertionError();
            }
            boolean z4 = i5 > 0 && iArr[2] == i5 && iArr[3] == i5 * 3 && iArr[4] == i5 && iArr[5] == i5;
            return ((!z4 || iArr[0] < i5 * 4 || iArr[6] < i5) ? 0 : 1) + ((!z4 || iArr[6] < i5 * 4 || iArr[0] < i5) ? 0 : 1);
        }

        private static int id(int i4) {
            if (1 > i4 || i4 > 40) {
                throw new AssertionError();
            }
            int i5 = (((i4 * 16) + 128) * i4) + 64;
            if (i4 >= 2) {
                int i6 = (i4 / 7) + 2;
                i5 -= (((i6 * 25) - 10) * i6) - 55;
                if (i4 >= 7) {
                    i5 -= 36;
                }
            }
            if (208 > i5 || i5 > 29648) {
                throw new AssertionError();
            }
            return i5;
        }

        private static int jy(int i4, int i5) {
            if (i5 < 0 || i5 >= 4) {
                throw new AssertionError();
            }
            return (id(i4) / 8) - (BH[i5][i4] * hc[i5][i4]);
        }

        private static void k(IntentSenderForResultStarter intentSenderForResultStarter, int i4, byte[] bArr, int i5, IntentSenderForResultStarter intentSenderForResultStarter2) {
            if (1 > i5 || i5 > 30) {
                throw new AssertionError();
            }
            intentSenderForResultStarter2.gIEu(0, i5);
            for (int i6 = 0; i6 < i4; i6++) {
                byte xi = (byte) ((intentSenderForResultStarter.xi(i6) ^ intentSenderForResultStarter2.xi(0)) & 255);
                pI(intentSenderForResultStarter2, 0, intentSenderForResultStarter2, 1, i5 - 1);
                intentSenderForResultStarter2.u(i5 - 1, (byte) 0);
                for (int i7 = 0; i7 < i5; i7++) {
                    intentSenderForResultStarter2.u(i7, (byte) ((intentSenderForResultStarter2.xi(i7) ^ cIzi(EBD(bArr[i7], xi))) & 255));
                }
            }
        }

        static boolean nC(int i4, int i5) {
            return ((i4 >>> i5) & 1) != 0;
        }

        private static int p(int i4, int[] iArr) {
            if (i4 == 1) {
                return 0;
            }
            int i5 = (i4 / 7) + 2;
            int i6 = i4 == 32 ? 26 : ((((i4 * 4) + (i5 * 2)) + 1) / ((i5 * 2) - 2)) * 2;
            int i7 = i5 - 1;
            int i8 = (i4 * 4) + 10;
            while (i7 >= 1) {
                iArr[i7] = i8;
                i7--;
                i8 -= i6;
            }
            iArr[0] = 6;
            return i5;
        }

        private static void pFA(byte[] bArr, int i4, int i5, boolean z4) {
            int BuC = BuC(bArr);
            if (21 > BuC || BuC > 177 || i4 < 0 || i4 >= BuC || i5 < 0 || i5 >= BuC) {
                System.out.printf("qrsize: %d, x: %d, y: %d\n", Integer.valueOf(BuC), Integer.valueOf(i4), Integer.valueOf(i5));
            }
            if (21 > BuC || BuC > 177 || i4 < 0 || i4 >= BuC || i5 < 0 || i5 >= BuC) {
                throw new AssertionError();
            }
            int i6 = (i5 * BuC) + i4;
            int i7 = i6 & 7;
            int i8 = (i6 >>> 3) + 1;
            if (z4) {
                bArr[i8] = (byte) (((1 << i7) | cIzi(bArr[i8])) & 255);
            } else {
                bArr[i8] = (byte) (((1 << i7) ^ 255) & cIzi(bArr[i8]) & 255);
            }
        }

        static void pI(IntentSenderForResultStarter intentSenderForResultStarter, int i4, IntentSenderForResultStarter intentSenderForResultStarter2, int i5, int i6) {
            intentSenderForResultStarter.p(intentSenderForResultStarter2.uo(i5, i6), i4);
        }

        static void pI(int[] iArr, int i4, int[] iArr2, int i5, int i6) {
            System.arraycopy(Arrays.copyOfRange(iArr2, i5, i5 + i6), 0, iArr, i4, i6);
        }

        private static byte[] raq(byte[] bArr, int i4) {
            Deflater deflater = new Deflater();
            deflater.setLevel(9);
            deflater.setInput(bArr, 0, i4);
            deflater.finish();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(bArr.length, i4));
                try {
                    byte[] bArr2 = new byte[1024];
                    while (!deflater.finished()) {
                        byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } catch (IOException e4) {
                throw new RuntimeException(e4);
            }
        }

        public static byte[] rd(byte[] bArr, int i4, boolean z4) {
            int i5 = f8863o;
            byte[] bArr2 = new byte[i5];
            byte[] bArr3 = new byte[i5];
            int min = Math.min(bArr.length, fe(i4));
            System.arraycopy(bArr, 0, bArr3, 0, min);
            int i6 = min * 8;
            int i7 = 1;
            while (true) {
                int i8 = i4;
                int jy = jy(i7, i8) * 8;
                int xB = xB(min, i6, i7);
                if (xB != -1 && xB <= jy) {
                    for (int i9 = i4; i9 <= f8864t; i9++) {
                        if (z4 && xB <= jy(i7, i9) * 8) {
                            i8 = i9;
                        }
                    }
                    int z5 = z(min, Gr(i7), bArr2, z(4, 4, bArr2, 0));
                    for (int i10 = 0; i10 < i6; i10++) {
                        z5 = z((cIzi(bArr3[i10 >>> 3]) >>> (7 - (i10 & 7))) & 1, 1, bArr2, z5);
                    }
                    if (z5 != xB) {
                        throw new AssertionError();
                    }
                    int jy2 = jy(i7, i8) * 8;
                    if (z5 > jy2) {
                        throw new AssertionError();
                    }
                    int i11 = jy2 - z5;
                    if (i11 > 4) {
                        i11 = 4;
                    }
                    int z6 = z(0, i11, bArr2, z5);
                    int z7 = z(0, (8 - (z6 % 8)) % 8, bArr2, z6);
                    if (z7 % 8 != 0) {
                        throw new AssertionError();
                    }
                    int i12 = 236;
                    while (z7 < jy2) {
                        z7 = z(i12, 8, bArr2, z7);
                        i12 ^= 253;
                    }
                    y(bArr2, i7, i8, bArr3);
                    DFIw(i7, bArr2);
                    sz(bArr3, id(i7) / 8, bArr2);
                    Dw(bArr2, i7);
                    DFIw(i7, bArr3);
                    long j2 = Long.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < 8; i14++) {
                        Ef(bArr3, bArr2, i14);
                        wmG(i8, i14, bArr2);
                        long xvyB = xvyB(bArr2);
                        if (xvyB < j2) {
                            i13 = i14;
                            j2 = xvyB;
                        }
                        Ef(bArr3, bArr2, i14);
                    }
                    Ef(bArr3, bArr2, i13);
                    wmG(i8, i13, bArr2);
                    return bArr2;
                }
                if (i7 >= 40) {
                    bArr2[0] = 0;
                    return bArr2;
                }
                i7++;
            }
        }

        private static void sz(byte[] bArr, int i4, byte[] bArr2) {
            int BuC = BuC(bArr2);
            int i5 = 0;
            int i6 = BuC - 1;
            while (i6 >= 1) {
                if (i6 == 6) {
                    i6 = 5;
                }
                for (int i7 = 0; i7 < BuC; i7++) {
                    for (int i8 = 0; i8 < 2; i8++) {
                        int i9 = i6 - i8;
                        int i10 = (2 & (i6 + 1)) == 0 ? (BuC - 1) - i7 : i7;
                        if (!brq(bArr2, i9, i10) && i5 < i4 * 8) {
                            pFA(bArr2, i9, i10, nC(bArr[i5 >>> 3], 7 - (i5 & 7)));
                            i5++;
                        }
                    }
                }
                i6 -= 2;
            }
            if (i5 != i4 * 8) {
                throw new AssertionError();
            }
        }

        private static void uIy(int i4, int i5, int i6, int i7, byte[] bArr) {
            for (int i8 = 0; i8 < i7; i8++) {
                for (int i9 = 0; i9 < i6; i9++) {
                    pFA(bArr, i4 + i9, i5 + i8, true);
                }
            }
        }

        public static boolean v(byte[] bArr, int i4, int i5) {
            int cIzi = cIzi(bArr[0]);
            return i4 >= 0 && i4 < cIzi && i5 >= 0 && i5 < cIzi && brq(bArr, i4, i5);
        }

        static int vvk(boolean z4, int i4, int[] iArr, int i5) {
            if (z4) {
                xByp(i4, iArr, i5);
                i4 = 0;
            }
            xByp(i4 + i5, iArr, i5);
            return gyE(iArr, i5);
        }

        static void wmG(int i4, int i5, byte[] bArr) {
            if (i5 < 0 || i5 > 7) {
                throw new AssertionError();
            }
            int i6 = (new int[]{1, 0, 3, 2}[i4] << 3) | i5;
            int i7 = i6;
            for (int i8 = 0; i8 < 10; i8++) {
                i7 = (i7 << 1) ^ ((i7 >>> 9) * 1335);
            }
            int i9 = ((i6 << 10) | i7) ^ 21522;
            if ((i9 >> 15) != 0) {
                throw new AssertionError();
            }
            for (int i10 = 0; i10 <= 5; i10++) {
                pFA(bArr, 8, i10, nC(i9, i10));
            }
            pFA(bArr, 8, 7, nC(i9, 6));
            pFA(bArr, 8, 8, nC(i9, 7));
            pFA(bArr, 7, 8, nC(i9, 8));
            for (int i11 = 9; i11 < 15; i11++) {
                pFA(bArr, 14 - i11, 8, nC(i9, i11));
            }
            int BuC = BuC(bArr);
            for (int i12 = 0; i12 < 8; i12++) {
                pFA(bArr, (BuC - 1) - i12, 8, nC(i9, i12));
            }
            for (int i13 = 8; i13 < 15; i13++) {
                pFA(bArr, 8, (BuC - 15) + i13, nC(i9, i13));
            }
            pFA(bArr, 8, BuC - 8, true);
        }

        private static int xB(int i4, int i5, int i6) {
            if (i4 < 0 || i4 > 32767) {
                throw new AssertionError();
            }
            if (i5 < 0 || i5 > 32767) {
                throw new AssertionError();
            }
            int Gr = Gr(i6);
            if (Gr < 0 || Gr > 16) {
                throw new AssertionError();
            }
            if (i4 >= (1 << Gr)) {
                return -1;
            }
            long j2 = 0 + Gr + 4 + i5;
            if (j2 > 32767) {
                return -1;
            }
            return (int) j2;
        }

        static void xByp(int i4, int[] iArr, int i5) {
            if (iArr[0] == 0) {
                i4 += i5;
            }
            pI(iArr, 1, iArr, 0, 6);
            iArr[0] = i4;
        }

        static long xvyB(byte[] bArr) {
            int i4;
            long j2;
            int BuC = BuC(bArr);
            long j4 = 0;
            int i5 = 0;
            while (true) {
                i4 = 7;
                j2 = 1;
                if (i5 >= BuC) {
                    break;
                }
                boolean z4 = false;
                int i6 = 0;
                int[] iArr = new int[7];
                for (int i7 = 0; i7 < BuC; i7++) {
                    if (brq(bArr, i7, i5) == z4) {
                        i6++;
                        if (i6 == 5) {
                            j4 += 3;
                        } else if (i6 > 5) {
                            j4++;
                        }
                    } else {
                        xByp(i6, iArr, BuC);
                        if (!z4) {
                            j4 += gyE(iArr, BuC) * 40;
                        }
                        z4 = brq(bArr, i7, i5);
                        i6 = 1;
                    }
                }
                j4 += vvk(z4, i6, iArr, BuC) * 40;
                i5++;
            }
            int i8 = 0;
            while (i8 < BuC) {
                boolean z5 = false;
                int i9 = 0;
                int[] iArr2 = new int[i4];
                int i10 = 0;
                while (i10 < BuC) {
                    if (brq(bArr, i8, i10) == z5) {
                        i9++;
                        if (i9 == 5) {
                            j4 += 3;
                        } else if (i9 > 5) {
                            j4 += j2;
                        }
                    } else {
                        xByp(i9, iArr2, BuC);
                        if (!z5) {
                            j4 += gyE(iArr2, BuC) * 40;
                        }
                        z5 = brq(bArr, i8, i10);
                        i9 = 1;
                    }
                    i10++;
                    j2 = 1;
                }
                j4 += vvk(z5, i9, iArr2, BuC) * 40;
                i8++;
                i4 = 7;
                j2 = 1;
            }
            for (int i11 = 0; i11 < BuC - 1; i11++) {
                for (int i12 = 0; i12 < BuC - 1; i12++) {
                    boolean brq = brq(bArr, i12, i11);
                    if (brq == brq(bArr, i12 + 1, i11) && brq == brq(bArr, i12, i11 + 1) && brq == brq(bArr, i12 + 1, i11 + 1)) {
                        j4 += 3;
                    }
                }
            }
            int i13 = 0;
            for (int i14 = 0; i14 < BuC; i14++) {
                for (int i15 = 0; i15 < BuC; i15++) {
                    if (brq(bArr, i15, i14)) {
                        i13++;
                    }
                }
            }
            int i16 = BuC * BuC;
            int abs = ((int) (((Math.abs((i13 * 20) - (i16 * 10)) + i16) - 1) / i16)) - 1;
            if (abs < 0 || abs > 9) {
                throw new AssertionError();
            }
            long j5 = j4 + (abs * 10);
            if (0 > j5 || j5 > 2568888) {
                throw new AssertionError();
            }
            return j5;
        }

        private static void y(byte[] bArr, int i4, int i5, byte[] bArr2) {
            byte b2 = hc[i5][i4];
            byte b5 = BH[i5][i4];
            int id = id(i4) / 8;
            int jy = jy(i4, i5);
            int i6 = b2 - (id % b2);
            int i7 = (id / b2) - b5;
            byte[] bArr3 = new byte[30];
            EGg(b5, bArr3);
            IntentSenderForResultStarter intentSenderForResultStarter = new IntentSenderForResultStarter(bArr);
            IntentSenderForResultStarter intentSenderForResultStarter2 = new IntentSenderForResultStarter(bArr);
            int i8 = 0;
            while (i8 < b2) {
                int i9 = (i8 < i6 ? 0 : 1) + i7;
                IntentSenderForResultStarter wiz = intentSenderForResultStarter2.wiz(jy);
                k(intentSenderForResultStarter, i9, bArr3, b5, wiz);
                int i10 = 0;
                int i11 = i8;
                while (i10 < i9) {
                    if (i10 == i7) {
                        i11 -= i6;
                    }
                    bArr2[i11] = intentSenderForResultStarter.otn(i10);
                    i10++;
                    i11 += b2;
                }
                int i12 = 0;
                int i13 = jy + i8;
                while (i12 < b5) {
                    bArr2[i13] = wiz.otn(i12);
                    i12++;
                    i13 += b2;
                }
                intentSenderForResultStarter.efl(i9);
                i8++;
            }
        }

        private static int z(int i4, int i5, byte[] bArr, int i6) {
            int i7 = i5 - 1;
            while (i7 >= 0) {
                int i8 = i6 >>> 3;
                bArr[i8] = (byte) ((cIzi(bArr[i8]) | (((i4 >>> i7) & 1) << (7 - (i6 & 7)))) & 255);
                i7--;
                i6++;
            }
            return i6;
        }

        public static Bitmap zo(byte[] bArr, int i4, int i5, int i6) {
            int BuC = BuC(bArr);
            Bitmap createBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
            int[] iArr = new int[i4 * i5];
            float f4 = i4 / ((i6 * 2) + BuC);
            float f5 = i5 / ((i6 * 2) + BuC);
            float f6 = f4 * i6;
            float f7 = f5 * i6;
            for (int i7 = 0; i7 < i4; i7++) {
                for (int i8 = 0; i8 < i5; i8++) {
                    if (i7 >= f6 && i8 >= f7 && i7 <= i4 - f6) {
                        if (i8 <= i5 - f7) {
                            iArr[(i8 * i4) + i7] = v(bArr, (int) ((((float) i7) - f6) / f4), (int) ((((float) i8) - f7) / f5)) ? -16777216 : -1;
                        }
                    }
                    iArr[(i8 * i4) + i7] = -1;
                }
            }
            createBitmap.setPixels(iArr, 0, i4, 0, 0, i4, i5);
            return createBitmap;
        }
    }

    public Application() {
        f8855e = this;
    }

    public static byte[] frAlgm(byte[] bArr) {
        byte[] bArr2 = {-14, -55, -74, -116, -86, -103, -13, -4, -29, -15, -36, -34, 106, -57, -120, -1, 55, -126, 14, -58, 22, 8, 62, -36, -37, -103, -95, -96, -92, 121, 17, 0, 114, -9, 29, -24, 110, 53, 100, 107, -76, 45, -100, -7, 89, 58, 81, -9, 27, -83, 101, -29, 47, 110, -6, -124, -91, Byte.MAX_VALUE, 24, 91, 61, -10, 68, -79, 65, 90, -57, -19, 44, 35, -3, 59, 48, -29, -7, -35, -102, 72, 71, 4, 115, 4, -78, 111, 87, 99, -87, 33, 32, -39, 126, 12, -15, -94, -37, -45, -42, -80, Byte.MIN_VALUE, -17, 85, 49, 4, -120, 102, 55, 87, 114, 23, 31, 16, 19, -16, -116, 7, -91, -61, 97, -40, -67, 121, 68, -14, 116, -95, -40, -109, -70, 77, 106, 23, 73, -103, -112, -57, 9, -77, 102, -70, 27, -11, -4, 38, -53, -54, 7, -79, 4, 91, -86, -21, -11, -33, -120, 73, 57, -124, 111, -66, -51, 106, -126, 37, -115, -96, -63, -21, -103, 47, -42, -27, -41, 51, -86, 94, -53, -21, -104, 70, 92, 37, -64, 109, 121, -121, 113, 83, -17, -21, 121, -31, -68, 95, -70, 92, 39, -114, 78, 55, 123, 115, -56, 118, 84, -36, -41, 59, 58, -6, 114, -76, 93, 123, 41, 16, 99, -31, -122, 48, 51, -24, 98, 70, 27, 24, -30, -8, 66, -70, -35, 92, -60, -57, -86, 116, 38, 18, 97, -91, -95, 20, -113, 63, 70, -59, 10, 35, -47, -97, -26, -8, -13, 124, 98, 58, -13};
        byte[] bArr3 = {-64, 61, -111, 26, -9, -82, 50, 39, -96, -7, 64, 35, 71, -63, 65, -49, -43, 78, -80, -62, 32, -108, 89, 122, -44, -35, 3, 0, 71, -65, -39, 108, -92, 85, 55, -2, -59, 8, -89, 99, 21, -29, 72, -93, -46, 40, -43, -118, -90, 26, 79, 61, -124, -8, -87, 30, 72, 104, 43, -33, 21, -16, -68, 70, 126, -95, -88, 98, -3, 31, 33, -44, -87, 126, Byte.MAX_VALUE, 93, 107, -101, 62, 42, 12, -98, -87, 96, 81, 69, 9, 97, 125, 55, 97, -51, 3, 49, -31, 48, 90, -7, 89, -125, 33, -79, -102, -47, -26, -105, -69, 9, 97, -110, 14, -40, 106, -18, 79, 105, -92, 118, -58, -98, 19, 60, -29, -71, 122, -79, -56, 86, 119, -44, -119, -17, -119, -96, 81, -57, -112, -15, -27, -49, 66, -7, -114, -87, 126, -25, -68, 31, -22, -106, 44, -107, 25, -62, 68, 96, -61, 118, 62, -61, 122, -70, 64, -62, -105, -64, 46, 22, -65, 92, -21, -87, -67, 27, -125, 108, 124, 28, 104, -33, -74, 1, 106, -106, 75, Byte.MAX_VALUE, 78, -36, -15, -93, 122, 106, -122, 25, -18, Byte.MAX_VALUE, -58, -28, 92, 47, 90, 36, 51, -64, 93, -40, 84, -24, 93, -10, Byte.MIN_VALUE, 59, 43, 26, -39, 14, -26, 99, -21, -109, -29, 100, -93, -103, 9, -43, 106, -55, 77, Byte.MIN_VALUE, -69, 32, 83, -32, 118, -98, -29, -78, -95, 50, 69, 5, -47, -116, 106, -8, 50, 35, 115, -37, -118, 20, -52, -87, 31, -91};
        byte[] bArr4 = new byte[32];
        for (int i4 = 0; i4 < 32; i4++) {
            bArr4[i4] = bArr2[bArr3[bArr[i4] & 255] & 255];
        }
        return bArr4;
    }

    private void gGnE() {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Signature[] signatureArr = getPackageManager().getPackageInfo(getPackageName(), 64).signatures;
        if (signatureArr == null || signatureArr.length == 0) {
            throw new RuntimeException("Signing certificates not found");
        }
        if (signatureArr.length != 1) {
            throw new RuntimeException("Package is signed by multiple signing certificates [" + signatureArr.length + "]");
        }
        String bigInteger = new BigInteger(1, messageDigest.digest(signatureArr[0].toByteArray())).toString(16);
        if (!"cad9c0124aff1054d75ea9691d4637f236757722144c9f3dfe0bf4601de95054".equals(bigInteger)) {
            throw new RuntimeException("Certificate mismatch. Expecting sha256[cad9c0124aff1054d75ea9691d4637f236757722144c9f3dfe0bf4601de95054], current sha256[" + bigInteger + "]");
        }
    }

    private static native void nerzsB();

    public static native InputStream qEiHm(Object obj, String str);

    public static native String s(String str);

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        Application$Application$Application$IntentSenderForResultStarter.a(this);
        if (A.Gfb()) {
            return;
        }
        try {
            gGnE();
            System.loadLibrary("dexprotector");
        } catch (Throwable th) {
            F.AmzxA(this, th);
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Application$Application$Application$IntentSenderForResultStarter.c(this);
        if (A.Gfb()) {
            return;
        }
        try {
            nerzsB();
        } catch (Throwable th) {
            F.AmzxA(this, th);
        }
    }
}
