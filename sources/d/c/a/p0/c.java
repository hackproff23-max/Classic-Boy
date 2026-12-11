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
import android.widget.CheckBox;
import android.widget.Checkable;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import com.amazonaws.util.RuntimeHttpUtils;
import com.portableandroid.classicboy.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f2558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f2559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<? extends Map<String, ?>> f2560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f2561e;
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
            c cVar = c.this;
            if (cVar.j == null) {
                cVar.j = new ArrayList<>(c.this.f2560d);
            }
            if (charSequence == null || charSequence.length() == 0) {
                ArrayList<Map<String, ?>> arrayList = c.this.j;
                filterResults.values = arrayList;
                size = arrayList.size();
            } else {
                String lowerCase = charSequence.toString().toLowerCase();
                ArrayList<Map<String, ?>> arrayList2 = c.this.j;
                int size2 = arrayList2.size();
                ArrayList arrayList3 = new ArrayList(size2);
                for (int i = 0; i < size2; i++) {
                    Map<String, ?> map = arrayList2.get(i);
                    if (map != null) {
                        int length = c.this.f2558b.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            for (String str : ((String) map.get(c.this.f2559c[i2])).split(RuntimeHttpUtils.SPACE)) {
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
            c cVar = c.this;
            cVar.f2560d = (List) filterResults.values;
            if (filterResults.count > 0) {
                cVar.notifyDataSetChanged();
            } else {
                cVar.notifyDataSetInvalidated();
            }
        }
    }

    public c(Context context, List<? extends Map<String, ?>> list, int i, String[] strArr, int[] iArr, ArrayList<h> arrayList) {
        this.f2560d = list;
        this.g = i;
        this.f = i;
        this.f2559c = strArr;
        this.f2558b = iArr;
        this.h = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f2561e = context;
        this.k = arrayList;
    }

    public final View a(int i, View view, ViewGroup viewGroup, int i2) {
        TextView textView;
        Context context;
        int i3;
        if (view == null) {
            view = this.h.inflate(i2, viewGroup, false);
        }
        Map<String, ?> map = this.f2560d.get(i);
        if (map != null) {
            String[] strArr = this.f2559c;
            int[] iArr = this.f2558b;
            int length = iArr.length;
            List<h> list = this.k;
            h hVar = list != null ? list.get(i) : null;
            for (int i4 = 0; i4 < length; i4++) {
                KeyEvent.Callback callbackFindViewById = view.findViewById(iArr[i4]);
                if (callbackFindViewById != null) {
                    Object obj = map.get(strArr[i4]);
                    String string = obj == null ? "" : obj.toString();
                    String str = string != null ? string : "";
                    if (callbackFindViewById instanceof Checkable) {
                        if (callbackFindViewById instanceof CheckBox) {
                            if (!hVar.f() || hVar.l) {
                                ((CheckBox) callbackFindViewById).setEnabled(false);
                            } else {
                                ((CheckBox) callbackFindViewById).setEnabled(true);
                            }
                        }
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
                        if (hVar.f()) {
                            if (iArr[i4] == R.id.pluginUpdate) {
                                if (hVar.l) {
                                    textView = (TextView) callbackFindViewById;
                                    context = this.f2561e;
                                    i3 = android.R.color.holo_orange_dark;
                                } else {
                                    textView = (TextView) callbackFindViewById;
                                    context = this.f2561e;
                                    i3 = android.R.color.holo_green_light;
                                }
                                textView.setTextColor(c.h.e.a.a(context, i3));
                            }
                            ((TextView) callbackFindViewById).setEnabled(true);
                        } else {
                            if (iArr[i4] == R.id.pluginUpdate) {
                                ((TextView) callbackFindViewById).setTextColor(c.h.e.a.a(this.f2561e, R.color.gray3));
                            }
                            ((TextView) callbackFindViewById).setEnabled(false);
                        }
                        ((TextView) callbackFindViewById).setText(str);
                    } else {
                        if (!(callbackFindViewById instanceof ImageView)) {
                            throw new IllegalStateException(callbackFindViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleAdapter");
                        }
                        if (obj instanceof Bitmap) {
                            ImageView imageView = (ImageView) callbackFindViewById;
                            imageView.setImageDrawable(new BitmapDrawable(this.f2561e.getResources(), (Bitmap) obj));
                            imageView.setAlpha(hVar.f() ? 1.0f : 0.5f);
                        } else if (obj instanceof Drawable) {
                            ((ImageView) callbackFindViewById).setImageDrawable((Drawable) obj);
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
        return this.f2560d.size();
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
        return this.f2560d.get(i);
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
