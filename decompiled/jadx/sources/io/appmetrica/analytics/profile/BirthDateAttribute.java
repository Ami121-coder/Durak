package io.appmetrica.analytics.profile;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.impl.Ai;
import io.appmetrica.analytics.impl.C0167a8;
import io.appmetrica.analytics.impl.C0193b8;
import io.appmetrica.analytics.impl.C0644t4;
import io.appmetrica.analytics.impl.C0671u6;
import io.appmetrica.analytics.impl.C0761xl;
import io.appmetrica.analytics.impl.Cdo;
import io.appmetrica.analytics.impl.K2;
import io.appmetrica.analytics.impl.Wk;
import io.appmetrica.analytics.impl.Xm;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* loaded from: classes4.dex */
public class BirthDateAttribute {
    private final C0671u6 a = new C0671u6(Application.s("２"), new C0193b8(), new C0761xl());

    final UserProfileUpdate a(Calendar calendar, String str, K2 k22) {
        return new UserProfileUpdate(new Xm(this.a.f12029c, new SimpleDateFormat(str).format(calendar.getTime()), new C0167a8(), new C0193b8(), k22));
    }

    public UserProfileUpdate<? extends Cdo> withAge(int i4) {
        int i5 = Calendar.getInstance(Locale.US).get(1) - i4;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i5);
        return a(gregorianCalendar, Application.s("３"), new C0644t4(this.a.f12028b));
    }

    public UserProfileUpdate<? extends Cdo> withAgeIfUndefined(int i4) {
        int i5 = Calendar.getInstance(Locale.US).get(1) - i4;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i5);
        return a(gregorianCalendar, Application.s("３"), new Wk(this.a.f12028b));
    }

    public UserProfileUpdate<? extends Cdo> withBirthDate(int i4) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i4);
        return a(gregorianCalendar, Application.s("３"), new C0644t4(this.a.f12028b));
    }

    public UserProfileUpdate<? extends Cdo> withBirthDate(int i4, int i5) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i4);
        gregorianCalendar.set(2, i5 - 1);
        gregorianCalendar.set(5, 1);
        return a(gregorianCalendar, Application.s("４"), new C0644t4(this.a.f12028b));
    }

    public UserProfileUpdate<? extends Cdo> withBirthDate(int i4, int i5, int i6) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i4);
        gregorianCalendar.set(2, i5 - 1);
        gregorianCalendar.set(5, i6);
        return a(gregorianCalendar, Application.s("５"), new C0644t4(this.a.f12028b));
    }

    public UserProfileUpdate<? extends Cdo> withBirthDate(Calendar calendar) {
        return a(calendar, Application.s("５"), new C0644t4(this.a.f12028b));
    }

    public UserProfileUpdate<? extends Cdo> withBirthDateIfUndefined(int i4) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i4);
        return a(gregorianCalendar, Application.s("３"), new Wk(this.a.f12028b));
    }

    public UserProfileUpdate<? extends Cdo> withBirthDateIfUndefined(int i4, int i5) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i4);
        gregorianCalendar.set(2, i5 - 1);
        gregorianCalendar.set(5, 1);
        return a(gregorianCalendar, Application.s("４"), new Wk(this.a.f12028b));
    }

    public UserProfileUpdate<? extends Cdo> withBirthDateIfUndefined(int i4, int i5, int i6) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i4);
        gregorianCalendar.set(2, i5 - 1);
        gregorianCalendar.set(5, i6);
        return a(gregorianCalendar, Application.s("５"), new Wk(this.a.f12028b));
    }

    public UserProfileUpdate<? extends Cdo> withBirthDateIfUndefined(Calendar calendar) {
        return a(calendar, Application.s("５"), new Wk(this.a.f12028b));
    }

    public UserProfileUpdate<? extends Cdo> withValueReset() {
        return new UserProfileUpdate<>(new Ai(0, this.a.f12029c, new C0193b8(), new C0761xl()));
    }
}
