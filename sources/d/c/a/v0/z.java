package d.c.a.v0;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import android.text.TextUtils;
import com.portableandroid.classicboy.settings.AppData;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class z extends ContextWrapper {
    public static String a;

    public z(Context context) {
        super(context);
    }

    public static ContextWrapper a(Context context) {
        String str = a;
        Resources resources = context.getResources();
        Locale localeB = q1.b(str);
        Configuration configuration = resources.getConfiguration();
        if (!AppData.N) {
            if (AppData.I) {
                configuration.setLocale(localeB);
            } else {
                configuration.locale = localeB;
                resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            }
            return new z(context);
        }
        configuration.setLocale(localeB);
        LocaleList localeList = new LocaleList(localeB);
        LocaleList.setDefault(localeList);
        configuration.setLocales(localeList);
        context = context.createConfigurationContext(configuration);
        return new z(context);
    }

    public static void a(String str) {
        a = str;
    }

    public static boolean a() {
        return !TextUtils.isEmpty(a);
    }
}
