package d.c.a.v0;

import android.R;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.portableandroid.classicboy.settings.AppData;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class h extends ArrayAdapter<String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<Integer> f2695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f2696c;

    public h(Context context, String[] strArr, Integer[] numArr) {
        super(context, R.layout.select_dialog_item, strArr);
        this.f2695b = Arrays.asList(numArr);
        this.f2696c = context;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        TextView textView = (TextView) view2.findViewById(R.id.text1);
        if (AppData.M) {
            textView.setTextAppearance(R.style.TextAppearance.Medium);
        } else {
            textView.setTextAppearance(this.f2696c, R.style.TextAppearance.Medium);
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(this.f2695b.get(i).intValue(), 0, 0, 0);
        textView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 12.0f, getContext().getResources().getDisplayMetrics()));
        return view2;
    }
}
