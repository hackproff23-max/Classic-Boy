package d.b.a.b.x;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class f extends BaseAdapter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2203e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f2204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2206d;

    static {
        f2203e = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public f() {
        Calendar calendarB = d.b.a.a.b.l.o.b();
        this.f2204b = calendarB;
        this.f2205c = calendarB.getMaximum(7);
        this.f2206d = this.f2204b.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f2205c;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        int i2 = this.f2205c;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.f2206d;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(d.b.a.b.h.mtrl_calendar_day_of_week, viewGroup, false);
        }
        Calendar calendar = this.f2204b;
        int i2 = i + this.f2206d;
        int i3 = this.f2205c;
        if (i2 > i3) {
            i2 -= i3;
        }
        calendar.set(7, i2);
        textView.setText(this.f2204b.getDisplayName(7, f2203e, Locale.getDefault()));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(d.b.a.b.j.mtrl_picker_day_of_week_column_header), this.f2204b.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
