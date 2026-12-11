package d.c.a;

import android.content.DialogInterface;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.portableandroid.classicboy.MainMenuActivity;
import com.portableandroid.classicboy.R;
import d.c.a.v0.b1;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class y implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f2785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainMenuActivity f2787d;

    public class a implements b1 {
        public final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f2788b;

        public a(String str, int i) {
            this.a = str;
            this.f2788b = i;
        }

        @Override // d.c.a.v0.b1
        public void a(int i) {
            StringBuilder sb;
            String string;
            if (i == -1) {
                String name = y.this.f2785b.getName();
                File file = new File(this.a, name);
                int i2 = 1;
                while (file.exists() && file.isFile()) {
                    int iIndexOf = name.indexOf(InstructionFileId.DOT);
                    if (iIndexOf > 0) {
                        string = name.substring(0, iIndexOf) + "(" + i2 + ")" + name.substring(iIndexOf);
                    } else {
                        if (iIndexOf == 0) {
                            sb = new StringBuilder();
                            sb.append("(");
                            sb.append(i2);
                            sb.append(")");
                            sb.append(name);
                        } else {
                            sb = new StringBuilder();
                            sb.append(name);
                            sb.append("(");
                            sb.append(i2);
                            sb.append(")");
                        }
                        string = sb.toString();
                    }
                    i2++;
                    file = new File(this.a, string);
                }
                if (Boolean.valueOf(y.this.f2785b.renameTo(file)).booleanValue()) {
                    MainMenuActivity.a(y.this.f2787d, this.f2788b, this.a, file.getAbsolutePath());
                    return;
                } else {
                    MainMenuActivity mainMenuActivity = y.this.f2787d;
                    d.c.a.v0.a0.a(mainMenuActivity, mainMenuActivity.getString(R.string.toast_operationFailed));
                }
            }
            y yVar = y.this;
            MainMenuActivity.a(yVar.f2787d, this.f2788b, yVar.f2785b.getParent(), y.this.f2785b.getAbsolutePath());
        }
    }

    public y(MainMenuActivity mainMenuActivity, File file, ArrayList arrayList) {
        this.f2787d = mainMenuActivity;
        this.f2785b = file;
        this.f2786c = arrayList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i >= 0) {
            MainMenuActivity mainMenuActivity = this.f2787d;
            if (i < mainMenuActivity.q.h) {
                if (!mainMenuActivity.r.k) {
                    MainMenuActivity.a(mainMenuActivity, i, this.f2785b.getParent(), this.f2785b.getAbsolutePath());
                    dialogInterface.dismiss();
                }
                String strE = this.f2787d.t.e(i);
                boolean z = new File(strE).getFreeSpace() > this.f2785b.length();
                if (this.f2785b.getParent().equalsIgnoreCase(strE) || !z) {
                    MainMenuActivity.a(this.f2787d, i, this.f2785b.getParent(), this.f2785b.getAbsolutePath());
                } else {
                    String string = this.f2787d.getString(R.string.confirmMoveToWorkingDir, new Object[]{this.f2786c.get(i)});
                    MainMenuActivity mainMenuActivity2 = this.f2787d;
                    d.b.a.a.b.l.o.a(mainMenuActivity2, mainMenuActivity2.getString(R.string.confirm_title), string, new a(strE, i));
                }
                dialogInterface.dismiss();
            }
        }
    }
}
