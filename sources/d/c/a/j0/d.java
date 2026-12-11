package d.c.a.j0;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Checkable;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.amazonaws.util.RuntimeHttpUtils;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f2385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f2386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<? extends Map<String, ?>> f2387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2388e;
    public int f;
    public LayoutInflater g;
    public a h;
    public ArrayList<Map<String, ?>> i;
    public b j;
    public List<e> k;

    public class a extends Filter {
        public /* synthetic */ a(d.c.a.j0.a aVar) {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            int size;
            Filter.FilterResults filterResults = new Filter.FilterResults();
            d dVar = d.this;
            if (dVar.i == null) {
                dVar.i = new ArrayList<>(d.this.f2387d);
            }
            if (charSequence == null || charSequence.length() == 0) {
                ArrayList<Map<String, ?>> arrayList = d.this.i;
                filterResults.values = arrayList;
                size = arrayList.size();
            } else {
                String lowerCase = charSequence.toString().toLowerCase();
                ArrayList<Map<String, ?>> arrayList2 = d.this.i;
                int size2 = arrayList2.size();
                ArrayList arrayList3 = new ArrayList(size2);
                for (int i = 0; i < size2; i++) {
                    Map<String, ?> map = arrayList2.get(i);
                    if (map != null) {
                        int length = d.this.f2385b.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            for (String str : ((String) map.get(d.this.f2386c[i2])).split(RuntimeHttpUtils.SPACE)) {
                                if (str.toLowerCase().startsWith(lowerCase)) {
                                    arrayList3.add(map);
                                    break;
                                }
                            }
                        }
                    }
                }
                filterResults.values = arrayList3;
                size = arrayList3.size();
            }
            filterResults.count = size;
            return filterResults;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            d dVar = d.this;
            dVar.f2387d = (List) filterResults.values;
            if (filterResults.count > 0) {
                dVar.notifyDataSetChanged();
            } else {
                dVar.notifyDataSetInvalidated();
            }
        }
    }

    public interface b {
        void a(View view, int i);

        void c(View view, int i);
    }

    public d(Context context, List<? extends Map<String, ?>> list, int i, String[] strArr, int[] iArr, ArrayList<e> arrayList) {
        this.f2387d = list;
        this.f = i;
        this.f2388e = i;
        this.f2386c = strArr;
        this.f2385b = iArr;
        this.g = (LayoutInflater) context.getSystemService("layout_inflater");
        this.k = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(int i, View view, ViewGroup viewGroup, int i2) {
        View.OnClickListener cVar;
        View viewInflate = view == null ? this.g.inflate(i2, viewGroup, false) : view;
        Map<String, ?> map = this.f2387d.get(i);
        if (map != null) {
            String[] strArr = this.f2386c;
            int[] iArr = this.f2385b;
            int length = iArr.length;
            List<e> list = this.k;
            e eVar = list != null ? list.get(i) : null;
            boolean zBooleanValue = false;
            for (int i3 = 0; i3 < length; i3++) {
                View viewFindViewById = viewInflate.findViewById(iArr[i3]);
                if (viewFindViewById != 0) {
                    Object obj = map.get(strArr[i3]);
                    String string = obj == null ? "" : obj.toString();
                    if (string == null) {
                        string = "";
                    }
                    if (viewFindViewById instanceof Checkable) {
                        if (obj instanceof Boolean) {
                            ((Checkable) viewFindViewById).setChecked(((Boolean) obj).booleanValue());
                            cVar = new d.c.a.j0.a(this, i);
                            viewFindViewById.setOnClickListener(cVar);
                        } else {
                            if (!(viewFindViewById instanceof TextView)) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(viewFindViewById.getClass().getName());
                                sb.append(" should be bound to a Boolean, not a ");
                                sb.append(obj == null ? "<unknown type>" : obj.getClass());
                                throw new IllegalStateException(sb.toString());
                            }
                            ((TextView) viewFindViewById).setText(string);
                        }
                    } else if (viewFindViewById instanceof TextView) {
                        ((TextView) viewFindViewById).setText(string);
                        TextView textView = (TextView) viewInflate.findViewById(R.id.cheatSummary);
                        if (zBooleanValue) {
                            String str = eVar.m;
                            if (str != null) {
                                textView.setVisibility(0);
                                String[] strArrSplit = str.split(",");
                                int i4 = eVar.o & 65535;
                                if (strArrSplit == null || i4 >= strArrSplit.length) {
                                    textView.setText("");
                                } else {
                                    textView.setText(strArrSplit[i4]);
                                    textView.setTypeface(null, 2);
                                }
                            } else {
                                textView.setText("");
                            }
                        }
                        textView.setVisibility(8);
                    } else {
                        if (!(viewFindViewById instanceof ImageView)) {
                            throw new IllegalStateException(viewFindViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleAdapter");
                        }
                        if ((viewFindViewById instanceof ImageButton) && (obj instanceof Boolean)) {
                            zBooleanValue = ((Boolean) obj).booleanValue();
                            if (zBooleanValue) {
                                ImageButton imageButton = (ImageButton) viewFindViewById;
                                imageButton.setImageResource(R.drawable.ic_about);
                                if (eVar.l != null) {
                                    imageButton.setEnabled(true);
                                    if (AppData.D) {
                                        imageButton.setAlpha(0.8f);
                                    }
                                    cVar = new d.c.a.j0.b(this, i);
                                } else {
                                    imageButton.setEnabled(false);
                                    if (AppData.D) {
                                        imageButton.setAlpha(0.4f);
                                    }
                                }
                            } else {
                                ImageButton imageButton2 = (ImageButton) viewFindViewById;
                                imageButton2.setImageResource(R.drawable.ic_action_remove);
                                imageButton2.setEnabled(true);
                                if (AppData.D) {
                                    imageButton2.setAlpha(0.8f);
                                }
                                cVar = new c(this, i);
                            }
                            viewFindViewById.setOnClickListener(cVar);
                        } else {
                            ImageView imageView = (ImageView) viewFindViewById;
                            if (obj instanceof Integer) {
                                imageView.setImageResource(((Integer) obj).intValue());
                            } else {
                                try {
                                    imageView.setImageResource(Integer.parseInt(string));
                                } catch (NumberFormatException unused) {
                                    imageView.setImageURI(Uri.parse(string));
                                }
                            }
                        }
                    }
                }
            }
        }
        return viewInflate;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f2387d.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        return a(i, view, viewGroup, this.f);
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.h == null) {
            this.h = new a(null);
        }
        return this.h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f2387d.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return a(i, view, viewGroup, this.f2388e);
    }
}
