package d.c.a.v0;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.portableandroid.classicboy.R;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public final class l0<T> extends ArrayAdapter<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0 f2720c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(Context context, int i, int i2, List list, int i3, z0 z0Var) {
        super(context, i, i2, list);
        this.f2719b = i3;
        this.f2720c = z0Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        char c2;
        int i2;
        if (view == null) {
            view = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(this.f2719b, (ViewGroup) null);
        }
        z0 z0Var = this.f2720c;
        T item = getItem(i);
        q0 q0Var = (q0) z0Var;
        if (q0Var == null) {
            throw null;
        }
        TextView textView = (TextView) view.findViewById(R.id.text1);
        TextView textView2 = (TextView) view.findViewById(R.id.text2);
        ImageView imageView = (ImageView) view.findViewById(R.id.icon);
        r0 r0Var = (r0) q0Var.a;
        if (r0Var == null) {
            throw null;
        }
        String str = (String) item;
        if (!TextUtils.isEmpty(str)) {
            String string = ((CharSequence) r0Var.a.get(i)).toString();
            if (string.equals("..")) {
                textView.setText(R.string.pathPreference_parentFolder);
                imageView.setVisibility(0);
                i2 = R.drawable.ic_browser_up;
            } else {
                textView.setText(string);
                File file = new File(str);
                if (file.exists() && file.isDirectory()) {
                    c2 = '\b';
                } else {
                    ArrayList<String> arrayList = d.c.a.o0.c.s().b().b().h;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        String name = file.getName();
                        int iLastIndexOf = name.lastIndexOf(InstructionFileId.DOT);
                        if (iLastIndexOf < 0) {
                            c2 = 0;
                        } else {
                            String lowerCase = name.substring(iLastIndexOf + 1).toLowerCase(Locale.US);
                            if (!TextUtils.isEmpty(lowerCase) && arrayList.contains(lowerCase)) {
                                c2 = 5;
                            } else if (n.a(file.getAbsolutePath())) {
                                c2 = 4;
                            } else {
                                c2 = 0;
                            }
                        }
                    } else if (n.a(file.getAbsolutePath())) {
                        c2 = 4;
                    } else {
                        c2 = 0;
                    }
                }
                if (c2 == '\b') {
                    imageView.setVisibility(0);
                    i2 = R.drawable.ic_folder;
                } else {
                    imageView.setVisibility(0);
                    if (c2 == 4) {
                        i2 = R.drawable.ic_file_zip;
                    } else {
                        i2 = c2 == 5 ? R.drawable.ic_file_game : R.drawable.ic_file;
                    }
                }
            }
            imageView.setImageResource(i2);
            textView2.setVisibility(8);
            textView2.setText((CharSequence) null);
        }
        return view;
    }
}
