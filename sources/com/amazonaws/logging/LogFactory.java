package com.amazonaws.logging;

import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class LogFactory {
    public static final String APACHE_COMMONS_LOGGING_LOGFACTORY = "org.apache.commons.logging.LogFactory";
    public static final String TAG = "LogFactory";
    public static Level globalLogLevel;
    public static Map<String, Log> logMap = new HashMap();

    public enum Level {
        ALL(RecyclerView.UNDEFINED_DURATION),
        TRACE(0),
        DEBUG(1),
        INFO(2),
        WARN(3),
        ERROR(4),
        OFF(Integer.MAX_VALUE);

        public int value;

        Level(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static boolean checkApacheCommonsLoggingExists() {
        try {
            Class.forName(APACHE_COMMONS_LOGGING_LOGFACTORY);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Exception e2) {
            android.util.Log.e(TAG, e2.getMessage());
            return false;
        }
    }

    public static Level getLevel() {
        return globalLogLevel;
    }

    public static synchronized Log getLog(Class cls) {
        return getLog(getTruncatedLogTag(cls.getSimpleName()));
    }

    public static synchronized Log getLog(String str) {
        Log androidLog;
        Log apacheCommonsLogging;
        Exception e2;
        String truncatedLogTag = getTruncatedLogTag(str);
        androidLog = logMap.get(truncatedLogTag);
        if (androidLog == null) {
            if (checkApacheCommonsLoggingExists()) {
                try {
                    apacheCommonsLogging = new ApacheCommonsLogging(truncatedLogTag);
                    try {
                        logMap.put(truncatedLogTag, apacheCommonsLogging);
                    } catch (Exception e3) {
                        e2 = e3;
                        android.util.Log.w(TAG, "Could not create log from org.apache.commons.logging.LogFactory", e2);
                    }
                } catch (Exception e4) {
                    apacheCommonsLogging = androidLog;
                    e2 = e4;
                }
                androidLog = apacheCommonsLogging;
            }
            if (androidLog == null) {
                androidLog = new AndroidLog(truncatedLogTag);
                logMap.put(truncatedLogTag, androidLog);
            }
        }
        return androidLog;
    }

    public static String getTruncatedLogTag(String str) {
        if (str.length() <= 23) {
            return str;
        }
        if (checkApacheCommonsLoggingExists()) {
            new ApacheCommonsLogging(TAG).warn("Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        } else {
            android.util.Log.w(TAG, "Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        }
        return str.substring(0, 23);
    }

    public static void setLevel(Level level) {
        globalLogLevel = level;
    }
}
