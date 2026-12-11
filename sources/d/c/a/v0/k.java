package d.c.a.v0;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.AssetManager;
import android.text.TextUtils;
import android.util.SparseArray;
import com.portableandroid.classicboy.R;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class k {
    public final SparseArray<a> a = new SparseArray<>();

    public class a {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2711b;

        public a(k kVar, int i, String str, String str2) {
            this.a = str;
            this.f2711b = str2;
        }

        public String toString() {
            return this.a + "\n" + this.f2711b;
        }
    }

    public k(AssetManager assetManager) throws Throwable {
        Throwable th;
        InputStream inputStreamOpen;
        byte[] bArr;
        InputStream inputStream = null;
        byte[] bArr2 = null;
        try {
            inputStreamOpen = assetManager.open("changelog.txt");
            try {
                bArr2 = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr2);
                try {
                    inputStreamOpen.close();
                } catch (IOException unused) {
                }
            } catch (IOException unused2) {
                byte[] bArr3 = bArr2;
                inputStream = inputStreamOpen;
                bArr = bArr3;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                bArr2 = bArr;
            } catch (Throwable th2) {
                th = th2;
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            bArr = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpen = null;
        }
        if (bArr2 != null) {
            Matcher matcher = Pattern.compile("\\[(\\d+?):(.*?)\\]([^\\[]*)", 32).matcher(new String(bArr2));
            while (matcher.find()) {
                int i = Integer.parseInt(matcher.group(1));
                this.a.put(i, new a(this, i, matcher.group(2).trim(), matcher.group(3).trim()));
            }
        }
    }

    public boolean a(Context context, int i, int i2) {
        String string = "";
        while (i2 >= i) {
            a aVar = this.a.get(i2);
            if (aVar != null) {
                StringBuilder sbA = d.a.a.a.a.a(string);
                sbA.append(aVar.toString());
                sbA.append("\n\n");
                string = sbA.toString();
            }
            i2--;
        }
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        new AlertDialog.Builder(context).setTitle(context.getString(R.string.changeLog_dialogTitle)).setMessage(string).setCancelable(true).setPositiveButton(context.getString(android.R.string.ok), (DialogInterface.OnClickListener) null).create().show();
        return true;
    }
}
