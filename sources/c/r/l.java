package c.r;

import android.R;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class l extends RecyclerView.d0 {
    public final SparseArray<View> t;
    public boolean u;
    public boolean v;

    public l(View view) {
        super(view);
        SparseArray<View> sparseArray = new SparseArray<>(4);
        this.t = sparseArray;
        sparseArray.put(R.id.title, view.findViewById(R.id.title));
        this.t.put(R.id.summary, view.findViewById(R.id.summary));
        this.t.put(R.id.icon, view.findViewById(R.id.icon));
        SparseArray<View> sparseArray2 = this.t;
        int i = p.icon_frame;
        sparseArray2.put(i, view.findViewById(i));
        this.t.put(R.id.icon_frame, view.findViewById(R.id.icon_frame));
    }

    public View c(int i) {
        View view = this.t.get(i);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.a.findViewById(i);
        if (viewFindViewById != null) {
            this.t.put(i, viewFindViewById);
        }
        return viewFindViewById;
    }
}
