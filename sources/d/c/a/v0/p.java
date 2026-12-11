package d.c.a.v0;

import android.text.TextUtils;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.portableandroid.classicboy.settings.UserPrefs;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class p {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f2753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f2754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<File> f2755d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<File> f2756e = new ArrayList<>();

    public p(int i, File file, File file2) {
        this.a = i;
        this.f2753b = file;
        this.f2754c = file2;
    }

    public int a(UserPrefs userPrefs, int i) {
        if (this.f2753b.exists() && this.f2753b.isDirectory()) {
            return 0;
        }
        String strB = c.h.e.b.a.b(this.f2753b);
        String strB2 = c.h.e.b.a.b(this.f2754c);
        String strB3 = d.c.a.o0.c.s().b(i);
        StringBuilder sb = new StringBuilder();
        d.a.a.a.a.a(sb, userPrefs.K0, "/", strB, InstructionFileId.DOT);
        String strA = d.a.a.a.a.a(sb, strB3, ".sta");
        File file = new File(strA);
        File file2 = new File(d.a.a.a.a.b(strA, ".png"));
        if (file.exists()) {
            this.f2755d.add(file);
            this.f2755d.add(file2);
            if (this.a == 2 && this.f2754c != null) {
                StringBuilder sb2 = new StringBuilder();
                d.a.a.a.a.a(sb2, userPrefs.K0, "/", strB2, InstructionFileId.DOT);
                String strA2 = d.a.a.a.a.a(sb2, strB3, ".sta");
                File file3 = new File(strA2);
                File file4 = new File(d.a.a.a.a.b(strA2, ".png"));
                this.f2756e.add(file3);
                this.f2756e.add(file4);
            }
        }
        String str = userPrefs.J0;
        for (int i2 = 0; i2 < 10; i2++) {
            String str2 = str + "/" + strB + InstructionFileId.DOT + userPrefs.R0 + ".sta" + i2;
            File file5 = new File(str2);
            File file6 = new File(d.a.a.a.a.b(str2, ".png"));
            if (file5.isFile() && file5.exists()) {
                this.f2755d.add(file5);
                this.f2755d.add(file6);
                if (this.a == 2 && this.f2754c != null) {
                    String str3 = str + "/" + strB2 + InstructionFileId.DOT + userPrefs.R0 + ".sta" + i2;
                    File file7 = new File(str3);
                    File file8 = new File(d.a.a.a.a.b(str3, ".png"));
                    this.f2756e.add(file7);
                    this.f2756e.add(file8);
                }
            }
        }
        StringBuilder sb3 = new StringBuilder();
        d.a.a.a.a.a(sb3, userPrefs.H0, "/", "manual", "/");
        sb3.append(strB);
        File file9 = new File(sb3.toString());
        if (file9.exists()) {
            this.f2755d.add(file9);
            if (this.a == 2 && this.f2754c != null) {
                StringBuilder sb4 = new StringBuilder();
                d.a.a.a.a.a(sb4, userPrefs.H0, "/", "manual", "/");
                sb4.append(strB2);
                this.f2756e.add(new File(sb4.toString()));
            }
        }
        return 0;
    }

    public boolean a() {
        File file = this.f2753b;
        if (file == null) {
            return false;
        }
        int i = this.a;
        if (i == 1) {
            boolean zDelete = file.delete();
            this.f2753b.getAbsolutePath();
            g.b();
            for (File file2 : this.f2755d) {
                if (file2.isDirectory()) {
                    c.h.e.b.a.a(file2);
                } else {
                    file2.delete();
                }
                file2.getAbsolutePath();
            }
            return zDelete;
        }
        if (i != 2) {
            if (i != 3 && i != 4) {
                return false;
            }
            file.getAbsolutePath();
            g.b();
            return false;
        }
        if (TextUtils.isEmpty(this.f2754c.getName()) || this.f2753b.getName().equals(this.f2754c.getName())) {
            return false;
        }
        boolean zRenameTo = this.f2753b.renameTo(this.f2754c);
        this.f2753b.getAbsolutePath();
        g.b();
        if (zRenameTo) {
            for (int i2 = 0; i2 < this.f2755d.size(); i2++) {
                try {
                    File file3 = this.f2755d.get(i2);
                    file3.renameTo(this.f2756e.get(i2));
                    file3.getAbsolutePath();
                } catch (Exception unused) {
                    g.a("CBLOG_ERROR", "[FileOperate] rename ass exception!");
                }
            }
        }
        return zRenameTo;
    }
}
