package hm.mod.update;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Log;
import com.amazonaws.services.s3.internal.Constants;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class up1 implements Runnable {
    private final Context context;

    public up1(Context context) {
        this.context = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        JSONArray jSONArray;
        up1 up1Var = this;
        String str2 = "zjx";
        try {
            if (up5.getInstallTime(up1Var.context) == 0) {
                up5.setInstallTime(up1Var.context);
            }
            String packageName = up1Var.context.getPackageName();
            PackageInfo packageInfo = up1Var.context.getPackageManager().getPackageInfo(packageName, 0);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://pop-up.apkomega.com/202307/api/popup.php?packageName=" + packageName + "&versionName=" + packageInfo.versionName + "&versionCode=" + packageInfo.versionCode + "&lang=" + up5.getLang() + "&country=" + up5.getCountry()).openConnection();
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setRequestMethod("GET");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                try {
                    String str3 = packageName;
                    str = str2;
                    up1 up1Var2 = up1Var;
                    sb.append(line);
                    up1Var = up1Var2;
                    packageName = str3;
                    str2 = str;
                } catch (Exception e2) {
                    e = e2;
                }
                e = e2;
                Log.e(str, "update: " + e);
            }
            bufferedReader.close();
            Log.e(str2, "data: " + sb.toString());
            JSONObject jSONObject = new JSONObject(sb.toString());
            try {
                if (jSONObject.optBoolean("hasNewVersion", false)) {
                    try {
                        final String strOptString = jSONObject.optString("title");
                        final String strOptString2 = jSONObject.optString("icon");
                        final String strOptString3 = jSONObject.optString("author");
                        final String strOptString4 = jSONObject.optString("content");
                        final boolean zOptBoolean = jSONObject.optBoolean("canClose", true);
                        final boolean zOptBoolean2 = jSONObject.optBoolean("closeButtonShow", true);
                        final String strOptString5 = jSONObject.optString(Constants.URL_ENCODING);
                        final String strOptString6 = jSONObject.optString("dialog_bg");
                        final String strOptString7 = jSONObject.optString("close_bt_bg");
                        final String strOptString8 = jSONObject.optString("dialog_title");
                        final String strOptString9 = jSONObject.optString("dialog_title_corlor");
                        final String strOptString10 = jSONObject.optString("content_corlor");
                        final String strOptString11 = jSONObject.optString("button_text");
                        final String strOptString12 = jSONObject.optString("button_corlor");
                        final String strOptString13 = jSONObject.optString("button_bg_corlor");
                        final String str4 = packageName;
                        ((Activity) up1Var.context).runOnUiThread(new Runnable() { // from class: hm.mod.update.up1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                up2.show(up1.this.context, strOptString6, strOptString7, strOptString8, strOptString9, strOptString10, strOptString11, strOptString12, strOptString13, Uri.encode(strOptString), Uri.encode(strOptString2), Uri.encode(strOptString3), str4, strOptString4, strOptString5, zOptBoolean, zOptBoolean2);
                            }
                        });
                    } catch (Exception e3) {
                        e = e3;
                        str = str2;
                        Log.e(str, "update: " + e);
                    }
                } else {
                    str = str2;
                    if (jSONObject.has("ad_info")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("ad_info");
                        if (jSONObject2 != null && jSONObject2.has("ad_list")) {
                            long jOptLong = jSONObject2.optLong("interval", 3600L);
                            int showTimes = up5.getShowTimes(this.context);
                            long lastShow = up5.getLastShow(this.context);
                            if ((showTimes < 2 || (System.currentTimeMillis() / 1000) - lastShow > jOptLong) && (jSONArray = jSONObject2.getJSONArray("ad_list")) != null && jSONArray.length() != 0) {
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                                    if (!isAppInstalled(jSONObject3.optString("packageName"))) {
                                        final String strOptString14 = jSONObject3.optString("title");
                                        final String strOptString15 = jSONObject3.optString("icon");
                                        final String strOptString16 = jSONObject3.optString("banner");
                                        final String strOptString17 = jSONObject3.optString("desc");
                                        final String strOptString18 = jSONObject3.optString(Constants.URL_ENCODING);
                                        final String strOptString19 = jSONObject3.optString("action", "INSTALL");
                                        ((Activity) this.context).runOnUiThread(new Runnable() { // from class: hm.mod.update.up1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                up2.showAd(up1.this.context, strOptString14, strOptString15, strOptString16, strOptString17, strOptString18, strOptString19);
                                                up5.setLastShow(up1.this.context);
                                                up5.setShowTimes(up1.this.context);
                                            }
                                        });
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Exception e5) {
            e = e5;
            str = str2;
        }
    }

    private boolean isAppInstalled(String str) throws PackageManager.NameNotFoundException {
        return this.context.getPackageManager().getPackageInfo(str, 0) != null;
    }
}
