package c.m.n.b0;

import android.content.res.Resources;
import android.os.Build;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final boolean a;

    public static class a {
        public final Locale a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f1282b;

        public a(Locale locale) {
            this.a = locale;
            this.f1282b = DateFormatSymbols.getInstance(locale).getShortMonths();
            Calendar calendar = Calendar.getInstance(locale);
            int minimum = calendar.getMinimum(5);
            int maximum = calendar.getMaximum(5);
            String[] strArr = new String[(maximum - minimum) + 1];
            for (int i = minimum; i <= maximum; i++) {
                strArr[i - minimum] = String.format("%02d", Integer.valueOf(i));
            }
        }
    }

    static {
        a = Build.VERSION.SDK_INT >= 18;
    }

    public static a a(Locale locale, Resources resources) {
        return new a(locale);
    }

    public static Calendar a(Calendar calendar, Locale locale) {
        if (calendar == null) {
            return Calendar.getInstance(locale);
        }
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance(locale);
        calendar2.setTimeInMillis(timeInMillis);
        return calendar2;
    }
}
