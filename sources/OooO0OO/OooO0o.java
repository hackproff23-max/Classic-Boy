package OooO0OO;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.joke.speedmenu.widget.SpeedMenu.SpeedMenuControlLayout;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;
import p001OooO0o0.OooO;
import p001OooO0o0.OooOO0;

/* JADX INFO: loaded from: classes2.dex */
public final class OooO0o implements Runnable {

    /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
    public final /* synthetic */ int f9OooO00o;

    /* JADX INFO: renamed from: OooO0O0, reason: collision with root package name */
    public final /* synthetic */ Object f10OooO0O0;

    public /* synthetic */ OooO0o(Object obj, int i) {
        this.f9OooO00o = i;
        this.f10OooO0O0 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0033 A[EXC_TOP_SPLITTER, PHI: r0 r4
      0x0033: PHI (r0v13 java.io.InputStream) = (r0v12 java.io.InputStream), (r0v42 java.io.InputStream) binds: [B:18:0x0031, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r4v4 java.lang.String) = (r4v19 java.lang.String), (r4v13 java.lang.String) binds: [B:18:0x0031, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        IOException e2;
        InputStream inputStreamOpen;
        BufferedReader bufferedReader;
        StringBuilder sb;
        ImageView imageView;
        int i = this.f9OooO00o;
        Object obj = this.f10OooO0O0;
        int i2 = 0;
        int i3 = 1;
        switch (i) {
            case 0:
                try {
                    InputStream inputStream = null;
                    strOooO00o = null;
                    String strOooO00o = null;
                    try {
                        inputStreamOpen = ((Context) obj).getAssets().open(OooO00o.OooO00o.OooO0OO("5Jkv0y+1AA==\n", "jO1C/VvNdLE=\n"));
                        try {
                            try {
                                strOooO00o = OooO00o.OooO00o.OooO00o(inputStreamOpen);
                                if (inputStreamOpen != null) {
                                    try {
                                        inputStreamOpen.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        bufferedReader.close();
                                        JSONObject jSONObject = new JSONObject(sb.toString());
                                        String strOptString = jSONObject.optString(OooO00o.OooO00o.OooO0OO("Lj8FLjrkIdIjNQ==\n", "TVBrWl+KVZ0=\n"));
                                        String strOptString2 = jSONObject.optString(OooO00o.OooO00o.OooO0OO("AfzlwYjyjDUM9t7HgQ==\n", "YpOLte2c+Ho=\n"));
                                        String strOptString3 = jSONObject.optString(OooO00o.OooO00o.OooO0OO("Ai9vNY4XsTMWLw==\n", "YUABQet5xWc=\n"));
                                        String strOptString4 = jSONObject.optString(OooO00o.OooO00o.OooO0OO("4kJx8QJiTh/2Qkr3Cw==\n", "gS0fhWcMOks=\n"));
                                        String strOptString5 = jSONObject.optString(OooO00o.OooO00o.OooO0OO("il3daMQzKGWBQNZ5\n", "6TKzHKFdXDE=\n"));
                                        String strOptString6 = jSONObject.optString(OooO00o.OooO00o.OooO0OO("pZ+WYAS28DWugp1xNKro\n", "xvD4FGHYhGE=\n"));
                                        String strOptString7 = jSONObject.optString(OooO00o.OooO00o.OooO0OO("errnh7ESeihhoQ==\n", "DtOT69RRFUQ=\n"));
                                        OooO0O0.OooO00o().f6OooO0Oo = jSONObject.optString(OooO00o.OooO00o.OooO0OO("269BSA4ImQ==\n", "sswuJlt69V0=\n"));
                                        OooO0O0.OooO00o().f7OooO0o0 = strOptString;
                                        OooO0O0.OooO00o().OooO0o = strOptString2;
                                        OooO0O0.OooO00o().OooO0oO = strOptString3;
                                        OooO0O0.OooO00o().OooO0oo = strOptString4;
                                        OooO0O0.OooO00o().OooO = strOptString5;
                                        OooO0O0.OooO00o().OooOO0 = strOptString6;
                                        OooO0O0.OooO00o().f5OooO0OO = strOptString7;
                                        if (OooO0O0.OooO00o().OooOO0O != null) {
                                            new Handler(Looper.getMainLooper()).post(new OooO0OO(i2));
                                            return;
                                        }
                                        return;
                                    }
                                    sb.append(line);
                                }
                            } catch (IOException e4) {
                                e2 = e4;
                                e2.printStackTrace();
                                if (inputStreamOpen != null) {
                                    inputStreamOpen.close();
                                }
                            }
                        } catch (Throwable th) {
                            inputStream = inputStreamOpen;
                            th = th;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                                break;
                            }
                            throw th;
                        }
                    } catch (IOException e6) {
                        e2 = e6;
                        inputStreamOpen = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (inputStream != null) {
                            inputStream.close();
                            break;
                        }
                        throw th;
                    }
                    String packageName = ((Context) obj).getPackageName();
                    PackageInfo packageInfo = ((Context) obj).getPackageManager().getPackageInfo(packageName, 0);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(OooO00o.OooO00o.OooO0OO("06mFBdZPlgvLsoFY0AWXRcu2nhjAEtgK2LKcWpdFixeL6t4YwBvMe9qtmFrIENdR5LCeEcEazkrX\nspARwxTKUJWtmQU=\n", "u93xdaV1uSQ=\n")).openConnection();
                    httpURLConnection.setConnectTimeout(60000);
                    httpURLConnection.setRequestMethod(OooO00o.OooO00o.OooO0OO("HXNBKA==\n", "TTwSfMv71cI=\n"));
                    httpURLConnection.setDoOutput(true);
                    String str = OooO00o.OooO00o.OooO0OO("X2hJ9CM+Q/9OZE+i\n", "Lwkqn0JZJrE=\n") + packageName + OooO00o.OooO00o.OooO0OO("ViqiPGouwnU+PaorJA==\n", "cFzHThlHrRs=\n") + packageInfo.versionName + OooO00o.OooO00o.OooO0OO("btOV6JhKU0ULypT/1g==\n", "SKXwmusjPCs=\n") + packageInfo.versionCode + OooO00o.OooO00o.OooO0OO("dlwhR/fwo9YxCw==\n", "UDZSKJmUwqI=\n") + strOooO00o;
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(str.getBytes());
                    outputStream.flush();
                    outputStream.close();
                    bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    sb = new StringBuilder();
                } catch (Exception unused) {
                    if (OooO0O0.OooO00o().OooOO0O != null) {
                        new Handler(Looper.getMainLooper()).post(new OooO0OO(i3));
                        return;
                    }
                    return;
                }
                break;
            default:
                OooOO0 oooOO0 = (OooOO0) obj;
                SpeedMenuControlLayout speedMenuControlLayout = oooOO0.f27OooO0O0;
                if (speedMenuControlLayout == null || (imageView = oooOO0.f29OooO0Oo) == null || speedMenuControlLayout.f1686OooO00o) {
                    return;
                }
                boolean z = oooOO0.OooO.x < (oooOO0.OooO0o / 2) - (imageView.getLayoutParams().width / 2);
                int[] iArr = new int[2];
                iArr[0] = 0;
                int width = oooOO0.f29OooO0Oo.getWidth();
                if (z) {
                    width = -width;
                }
                iArr[1] = width / 2;
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
                valueAnimatorOfInt.setDuration(800L);
                valueAnimatorOfInt.addUpdateListener(new OooO(oooOO0));
                valueAnimatorOfInt.start();
                return;
        }
    }
}
