package d.c.a.n0;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import c.b.k.i;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuMenuActivity;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.v0.g;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class a extends c.k.d.c {
    public int k0 = 0;
    public View l0 = null;
    public CheckBox m0;
    public TextView n0;
    public CheckBox o0;
    public CheckBox p0;
    public Spinner q0;
    public e r0;

    /* JADX INFO: renamed from: d.c.a.n0.a$a, reason: collision with other inner class name */
    public class C0094a implements CompoundButton.OnCheckedChangeListener {
        public C0094a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            a aVar;
            a.this.m0.isChecked();
            g.b();
            if (z) {
                a.this.o0.setEnabled(true);
                if (!EmuFunction.isFullVersion()) {
                    return;
                }
                a.this.p0.setEnabled(true);
                if (a.this.p0.isChecked()) {
                    a.this.q0.setEnabled(true);
                    return;
                }
                aVar = a.this;
            } else {
                a.this.o0.setEnabled(false);
                a.this.p0.setEnabled(false);
                aVar = a.this;
            }
            aVar.q0.setEnabled(false);
        }
    }

    public class b implements CompoundButton.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            Spinner spinner;
            boolean z2;
            a.this.m0.isChecked();
            g.b();
            a aVar = a.this;
            if (z) {
                spinner = aVar.q0;
                z2 = true;
            } else {
                spinner = aVar.q0;
                z2 = false;
            }
            spinner.setEnabled(z2);
        }
    }

    public class c implements AdapterView.OnItemSelectedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayAdapter f2499b;

        public c(a aVar, ArrayAdapter arrayAdapter) {
            this.f2499b = arrayAdapter;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            g.b();
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            boolean zIsChecked = a.this.m0.isChecked();
            boolean zIsChecked2 = a.this.o0.isChecked();
            boolean zIsChecked3 = a.this.p0.isChecked();
            int selectedItemPosition = a.this.q0.getSelectedItemPosition();
            a aVar = a.this;
            e eVar = aVar.r0;
            if (eVar == null) {
                if (!(aVar.g() instanceof e)) {
                    g.a("CBLOG_ERROR", "Activity doesn't implement onIssueReportDialogClose");
                    return;
                } else {
                    eVar = (e) a.this.g();
                    aVar = a.this;
                }
            }
            eVar.a(aVar.k0, i, zIsChecked, zIsChecked2, zIsChecked3, selectedItemPosition);
        }
    }

    public interface e {
        void a(int i, int i2, boolean z, boolean z2, boolean z3, int i3);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x018f  */
    @Override // c.k.d.c
    public Dialog g(Bundle bundle) {
        String strA;
        c(true);
        EmuMenuActivity emuMenuActivity = (EmuMenuActivity) g();
        File file = null;
        UserPrefs userPrefs = emuMenuActivity != null ? emuMenuActivity.z : null;
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        String string = this.g.getString("STATE_TITLE");
        boolean z = this.g.getBoolean("STATE_CHECKED");
        this.k0 = this.g.getInt("STATE_ID");
        i.a aVar = new i.a(g());
        View viewInflate = View.inflate(g(), R.layout.issue_report_dialog, null);
        this.l0 = viewInflate;
        viewInflate.findViewById(R.id.issueReportDataGroup);
        this.n0 = (TextView) this.l0.findViewById(R.id.issueReportSelectedGame);
        this.o0 = (CheckBox) this.l0.findViewById(R.id.issueReportCoreSettings);
        this.p0 = (CheckBox) this.l0.findViewById(R.id.issueReportGameState);
        this.q0 = (Spinner) this.l0.findViewById(R.id.issueReportGameSlots);
        this.m0 = (CheckBox) this.l0.findViewById(R.id.issueReportIfAttachData);
        if (userPrefs == null || TextUtils.isEmpty(userPrefs.f1848b)) {
            this.m0.setChecked(false);
            this.m0.setEnabled(false);
            this.n0.setVisibility(8);
        } else {
            file = new File(userPrefs.f1848b);
            this.m0.setChecked(z);
            this.n0.setText(file.getName());
        }
        this.o0.setChecked(false);
        this.p0.setChecked(false);
        this.q0.setEnabled(false);
        if (!z) {
            this.o0.setEnabled(false);
            this.p0.setEnabled(false);
        }
        if (!EmuFunction.isFullVersion()) {
            this.p0.setText(((Object) this.p0.getText()) + " (" + a(R.string.appFullVersionState_title) + ")");
            this.p0.setChecked(false);
            this.p0.setEnabled(false);
        }
        this.m0.setOnCheckedChangeListener(new C0094a());
        this.p0.setOnCheckedChangeListener(new b());
        ArrayList arrayList = new ArrayList();
        arrayList.add(a(R.string.dialog_issueReportAttachAutoSave));
        int i = 0;
        while (i < 10) {
            String strA2 = i == 0 ? a(R.string.quick_save) : o().getString(R.string.slot_title, Integer.valueOf(i));
            if (userPrefs == null || file == null) {
                strA = "";
            } else {
                File file2 = new File(userPrefs.d(cVarS.k, i));
                if (file2.exists()) {
                    long jLastModified = file2.lastModified();
                    if (jLastModified != 0) {
                        strA = SimpleDateFormat.getDateTimeInstance().format(new Date(jLastModified));
                    } else {
                        strA = "";
                    }
                } else {
                    strA = a(R.string.slot_empty);
                }
            }
            arrayList.add(strA2 + " ( " + strA + " )");
            i++;
        }
        this.q0.setSelection(0);
        ArrayAdapter arrayAdapter = new ArrayAdapter(g(), android.R.layout.simple_spinner_item, arrayList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        this.q0.setAdapter((SpinnerAdapter) arrayAdapter);
        this.q0.setOnItemSelectedListener(new c(this, arrayAdapter));
        d dVar = new d();
        AlertController.b bVar = aVar.a;
        bVar.f = string;
        bVar.w = this.l0;
        bVar.v = 0;
        bVar.x = false;
        bVar.o = true;
        aVar.b(g().getString(android.R.string.ok), dVar);
        aVar.a(g().getString(android.R.string.cancel), dVar);
        return aVar.a();
    }

    @Override // c.k.d.c, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        if (g() instanceof e) {
            ((e) g()).a(this.k0, -2, false, false, false, 0);
        } else {
            g.a("CBLOG_ERROR", "Activity doesn't implement onIssueReportDialogClose");
        }
    }

    @Override // c.k.d.c, androidx.fragment.app.Fragment
    public void x() {
        Dialog dialog = this.g0;
        if (dialog != null && this.B) {
            dialog.setDismissMessage(null);
        }
        super.x();
    }
}
