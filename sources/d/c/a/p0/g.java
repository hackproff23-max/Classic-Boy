package d.c.a.p0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Checkable;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import com.amazonaws.util.RuntimeHttpUtils;
import com.portableandroid.classicboy.settings.AppData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f2565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f2566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<? extends Map<String, ?>> f2567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f2568e;
    public int f;
    public int g;
    public LayoutInflater h;
    public b i;
    public ArrayList<Map<String, ?>> j;
    public List<h> k;

    public class b extends Filter {
        public /* synthetic */ b(a aVar) {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            int size;
            Filter.FilterResults filterResults = new Filter.FilterResults();
            g gVar = g.this;
            if (gVar.j == null) {
                gVar.j = new ArrayList<>(g.this.f2567d);
            }
            if (charSequence == null || charSequence.length() == 0) {
                ArrayList<Map<String, ?>> arrayList = g.this.j;
                filterResults.values = arrayList;
                size = arrayList.size();
            } else {
                String lowerCase = charSequence.toString().toLowerCase();
                ArrayList<Map<String, ?>> arrayList2 = g.this.j;
                int size2 = arrayList2.size();
                ArrayList arrayList3 = new ArrayList(size2);
                for (int i = 0; i < size2; i++) {
                    Map<String, ?> map = arrayList2.get(i);
                    if (map != null) {
                        int length = g.this.f2565b.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            for (String str : ((String) map.get(g.this.f2566c[i2])).split(RuntimeHttpUtils.SPACE)) {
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
            g gVar = g.this;
            gVar.f2567d = (List) filterResults.values;
            if (filterResults.count > 0) {
                gVar.notifyDataSetChanged();
            } else {
                gVar.notifyDataSetInvalidated();
            }
        }
    }

    public g(Context context, List<? extends Map<String, ?>> list, int i, String[] strArr, int[] iArr, ArrayList<h> arrayList) {
        this.f2567d = list;
        this.g = i;
        this.f = i;
        this.f2566c = strArr;
        this.f2565b = iArr;
        this.h = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f2568e = context;
        this.k = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c2 A[PHI: r8
      0x00c2: PHI (r8v9 android.widget.ImageView) = (r8v8 android.widget.ImageView), (r8v10 android.widget.ImageView) binds: [B:48:0x00c0, B:43:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    public final View a(int i, View view, ViewGroup viewGroup, int i2) {
        ImageView imageView;
        if (view == null) {
            view = this.h.inflate(i2, viewGroup, false);
        }
        Map<String, ?> map = this.f2567d.get(i);
        if (map != null) {
            String[] strArr = this.f2566c;
            int[] iArr = this.f2565b;
            int length = iArr.length;
            List<h> list = this.k;
            if (list != null) {
                list.get(i);
            }
            for (int i3 = 0; i3 < length; i3++) {
                KeyEvent.Callback callbackFindViewById = view.findViewById(iArr[i3]);
                if (callbackFindViewById != null) {
                    Object obj = map.get(strArr[i3]);
                    String string = obj == null ? "" : obj.toString();
                    String str = string != null ? string : "";
                    if (callbackFindViewById instanceof Checkable) {
                        if (obj instanceof Boolean) {
                            ((Checkable) callbackFindViewById).setChecked(((Boolean) obj).booleanValue());
                        } else {
                            if (!(callbackFindViewById instanceof TextView)) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(callbackFindViewById.getClass().getName());
                                sb.append(" should be bound to a Boolean, not a ");
                                sb.append(obj == null ? "<unknown type>" : obj.getClass());
                                throw new IllegalStateException(sb.toString());
                            }
                            ((TextView) callbackFindViewById).setText(str);
                        }
                    } else if (callbackFindViewById instanceof TextView) {
                        ((TextView) callbackFindViewById).setText(str);
                    } else {
                        if (!(callbackFindViewById instanceof ImageView)) {
                            throw new IllegalStateException(callbackFindViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleAdapter");
                        }
                        if (obj instanceof Bitmap) {
                            imageView = (ImageView) callbackFindViewById;
                            imageView.setImageDrawable(new BitmapDrawable(this.f2568e.getResources(), (Bitmap) obj));
                            if (AppData.D) {
                                imageView.setScaleX(1.0f);
                                imageView.setScaleY(1.0f);
                            }
                        } else if (obj instanceof Drawable) {
                            imageView = (ImageView) callbackFindViewById;
                            imageView.setImageDrawable((Drawable) obj);
                            if (AppData.D) {
                                imageView.setScaleX(1.0f);
                                imageView.setScaleY(1.0f);
                            }
                        } else {
                            ImageView imageView2 = (ImageView) callbackFindViewById;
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
        return this.f2567d.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        return a(i, view, viewGroup, this.g);
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.i == null) {
            this.i = new b(null);
        }
        return this.i;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f2567d.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return a(i, view, viewGroup, this.f);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        List<h> list = this.k;
        if (list != null) {
            return list.get(i).f();
        }
        return true;
    }
}
