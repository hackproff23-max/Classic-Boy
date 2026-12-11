package d.c.a.v0;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.SectionIndexer;
import android.widget.TextView;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.portableandroid.classicboy.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class i extends ArrayAdapter<j> implements SectionIndexer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap<String, Integer> f2699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f2700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f2701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2702e;
    public List<j> f;
    public int g;

    public i(Context context, int i, List<j> list, int i2) {
        super(context, i, list);
        this.f2701d = context;
        this.f2702e = i;
        this.f = list;
        this.g = i2;
        this.f2699b = new HashMap<>();
        int size = this.f.size();
        for (int i3 = 0; i3 < size; i3++) {
            String upperCase = this.f.get(i3).f2706b.substring(0, 1).toUpperCase();
            if (!this.f2699b.containsKey(upperCase)) {
                this.f2699b.put(upperCase, Integer.valueOf(i3));
            }
        }
        ArrayList arrayList = new ArrayList(this.f2699b.keySet());
        Collections.sort(arrayList);
        String[] strArr = new String[arrayList.size()];
        this.f2700c = strArr;
        arrayList.toArray(strArr);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public j getItem(int i) {
        return this.f.get(i);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public Object getItem(int i) {
        return this.f.get(i);
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int i) {
        String[] strArr = this.f2700c;
        if (i >= strArr.length) {
            return 0;
        }
        return this.f2699b.get(strArr[i]).intValue();
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int i) {
        return 1;
    }

    @Override // android.widget.SectionIndexer
    public Object[] getSections() {
        return this.f2700c;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:58:0x0135  */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        String string;
        char c2;
        ArrayList<String> arrayList;
        Context context;
        Context context2;
        int i2;
        if (view == null) {
            view = ((LayoutInflater) this.f2701d.getSystemService("layout_inflater")).inflate(this.f2702e, (ViewGroup) null);
        }
        j jVar = this.f.get(i);
        if (jVar != null) {
            TextView textView = (TextView) view.findViewById(R.id.BrowserTextView01);
            TextView textView2 = (TextView) view.findViewById(R.id.BrowserTextView02);
            ImageView imageView = (ImageView) view.findViewById(R.id.fileIcon);
            if (jVar.f2707c.equals("Parent Directory")) {
                if (imageView != null) {
                    imageView.setImageDrawable(c.h.e.a.c(this.f2701d, R.drawable.ic_browser_up));
                }
                context2 = this.f2701d;
                i2 = R.string.browser_parentDirectory;
            } else {
                boolean zEquals = jVar.f2707c.equals("Folder");
                int i3 = R.drawable.ic_folder;
                if (zEquals) {
                    if (imageView != null) {
                        imageView.setImageDrawable(c.h.e.a.c(this.f2701d, R.drawable.ic_folder));
                    }
                    context2 = this.f2701d;
                    i2 = R.string.browser_folder;
                } else {
                    if (imageView != null) {
                        File file = new File(jVar.f2708d);
                        int i4 = this.g;
                        if (file.exists() && file.isDirectory()) {
                            c2 = '\b';
                        } else {
                            d.c.a.o0.c cVarS = d.c.a.o0.c.s();
                            c2 = 0;
                            if (i4 >= 0 && i4 < cVarS.h && (arrayList = cVarS.a(i4).b().h) != null && !arrayList.isEmpty()) {
                                String name = file.getName();
                                int iLastIndexOf = name.lastIndexOf(InstructionFileId.DOT);
                                if (iLastIndexOf >= 0) {
                                    String lowerCase = name.substring(iLastIndexOf + 1).toLowerCase(Locale.US);
                                    if (!TextUtils.isEmpty(lowerCase) && (lowerCase.equals("bin") || lowerCase.equals("rom") || arrayList.contains(lowerCase))) {
                                        c2 = 5;
                                    } else if (n.a(file.getAbsolutePath())) {
                                        c2 = 4;
                                    }
                                }
                            } else if (n.a(file.getAbsolutePath())) {
                                c2 = 4;
                            }
                        }
                        if (c2 == '\b') {
                            context = this.f2701d;
                        } else {
                            context = this.f2701d;
                            if (c2 == 4) {
                                i3 = R.drawable.ic_file_zip;
                            } else {
                                i3 = c2 == 5 ? R.drawable.ic_file_game : R.drawable.ic_file;
                            }
                        }
                        imageView.setImageDrawable(c.h.e.a.c(context, i3));
                    }
                    string = this.f2701d.getString(R.string.browser_fileSize) + jVar.f2707c;
                }
                textView2.setText(string);
                if (textView != null) {
                    textView.setText(jVar.f2706b);
                }
            }
            string = context2.getString(i2);
            textView2.setText(string);
            if (textView != null) {
                textView.setText(jVar.f2706b);
            }
        }
        return view;
    }
}
