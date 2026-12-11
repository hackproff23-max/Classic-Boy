package d.c.a.t0;

import android.content.Context;
import android.graphics.drawable.Drawable;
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
    public int[] f2645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f2646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<? extends Map<String, ?>> f2647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2648e;
    public int f;
    public LayoutInflater g;
    public a h;
    public ArrayList<Map<String, ?>> i;
    public b j;
    public List<d.c.a.t0.a> k;

    public class a extends Filter {
        public /* synthetic */ a(d.c.a.t0.b bVar) {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            int size;
            Filter.FilterResults filterResults = new Filter.FilterResults();
            d dVar = d.this;
            if (dVar.i == null) {
                dVar.i = new ArrayList<>(d.this.f2647d);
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
                        int length = d.this.f2645b.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            for (String str : ((String) map.get(d.this.f2646c[i2])).split(RuntimeHttpUtils.SPACE)) {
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
            dVar.f2647d = (List) filterResults.values;
            if (filterResults.count > 0) {
                dVar.notifyDataSetChanged();
            } else {
                dVar.notifyDataSetInvalidated();
            }
        }
    }

    public interface b {
        void b(View view, int i);

        void d(View view, int i);
    }

    public d(Context context, List<? extends Map<String, ?>> list, int i, String[] strArr, int[] iArr, ArrayList<d.c.a.t0.a> arrayList) {
        this.f2647d = list;
        this.f = i;
        this.f2648e = i;
        this.f2646c = strArr;
        this.f2645b = iArr;
        this.g = (LayoutInflater) context.getSystemService("layout_inflater");
        this.k = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(int i, View view, ViewGroup viewGroup, int i2) {
        if (view == null) {
            view = this.g.inflate(i2, viewGroup, false);
        }
        Map<String, ?> map = this.f2647d.get(i);
        if (map != null) {
            String[] strArr = this.f2646c;
            int[] iArr = this.f2645b;
            int length = iArr.length;
            List<d.c.a.t0.a> list = this.k;
            d.c.a.t0.a aVar = list != null ? list.get(i) : null;
            for (int i3 = 0; i3 < length; i3++) {
                View viewFindViewById = view.findViewById(iArr[i3]);
                if (viewFindViewById != 0) {
                    Object obj = map.get(strArr[i3]);
                    String string = obj == null ? "" : obj.toString();
                    String str = string != null ? string : "";
                    if (viewFindViewById instanceof Checkable) {
                        if (obj instanceof Boolean) {
                            ((Checkable) viewFindViewById).setChecked(((Boolean) obj).booleanValue());
                            viewFindViewById.setOnClickListener(new d.c.a.t0.b(this, i));
                        } else {
                            if (!(viewFindViewById instanceof TextView)) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(viewFindViewById.getClass().getName());
                                sb.append(" should be bound to a Boolean, not a ");
                                sb.append(obj == null ? "<unknown type>" : obj.getClass());
                                throw new IllegalStateException(sb.toString());
                            }
                            ((TextView) viewFindViewById).setText(str);
                        }
                    } else if (viewFindViewById instanceof TextView) {
                        ((TextView) viewFindViewById).setText(str);
                    } else {
                        if (!(viewFindViewById instanceof ImageView)) {
                            throw new IllegalStateException(viewFindViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleAdapter");
                        }
                        if ((viewFindViewById instanceof ImageButton) && (obj instanceof Integer)) {
                            int iIntValue = ((Integer) obj).intValue();
                            if (aVar.a == 0 || aVar.i) {
                                ((ImageButton) viewFindViewById).setVisibility(4);
                            } else {
                                ImageButton imageButton = (ImageButton) viewFindViewById;
                                imageButton.setVisibility(0);
                                imageButton.setBackgroundResource(iIntValue == 0 ? R.drawable.ic_action_not_important : iIntValue == 1 ? R.drawable.ic_action_half_important : R.drawable.ic_action_important);
                                imageButton.setOnClickListener(new c(this, i));
                            }
                        } else if (obj instanceof Drawable) {
                            ImageView imageView = (ImageView) viewFindViewById;
                            if (aVar.i) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                imageView.setImageDrawable((Drawable) obj);
                                if (AppData.D) {
                                    imageView.setScaleX(aVar.h);
                                    imageView.setScaleY(1.0f);
                                }
                            }
                        } else {
                            ImageView imageView2 = (ImageView) viewFindViewById;
                            if (obj instanceof Integer) {
                                imageView2.setImageResource(((Integer) obj).intValue());
                            } else {
                                try {
                                    imageView2.setImageResource(Integer.parseInt(str));
                                } catch (NumberFormatException unused) {
                                    imageView2.setImageURI(Uri.parse(str));
                                }
                            }
                        }
                    }
                }
            }
        }
        return view;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f2647d.size();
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
        return this.f2647d.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return a(i, view, viewGroup, this.f2648e);
    }
}
