package d.b.a.b.x;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class s extends BaseAdapter {
    public static final int f = d.b.a.a.b.l.o.b().getMaximum(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f2227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d<?> f2228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f2229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f2230e;

    public s(r rVar, d<?> dVar, a aVar) {
        this.f2227b = rVar;
        this.f2228c = dVar;
        this.f2230e = aVar;
    }

    public int a() {
        return this.f2227b.e();
    }

    public int b() {
        return (this.f2227b.e() + this.f2227b.g) - 1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return a() + this.f2227b.g;
    }

    @Override // android.widget.Adapter
    public Long getItem(int i) {
        if (i < this.f2227b.e() || i > b()) {
            return null;
        }
        r rVar = this.f2227b;
        int iE = (i - rVar.e()) + 1;
        Calendar calendarA = d.b.a.a.b.l.o.a(rVar.f2223b);
        calendarA.set(5, iE);
        return Long.valueOf(calendarA.getTimeInMillis());
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f2227b.f;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00d3  */
    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        b bVar;
        String str;
        Context context = viewGroup.getContext();
        if (this.f2229d == null) {
            this.f2229d = new c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(d.b.a.b.h.mtrl_calendar_day, viewGroup, false);
        }
        int iA = i - a();
        if (iA >= 0) {
            r rVar = this.f2227b;
            if (iA >= rVar.g) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i2 = iA + 1;
                textView.setTag(rVar);
                textView.setText(String.valueOf(i2));
                Calendar calendarA = d.b.a.a.b.l.o.a(this.f2227b.f2223b);
                calendarA.set(5, i2);
                long timeInMillis = calendarA.getTimeInMillis();
                if (this.f2227b.f2226e == r.f().f2226e) {
                    Locale locale = Locale.getDefault();
                    if (Build.VERSION.SDK_INT >= 24) {
                        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMEd", locale);
                        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                        str = instanceForSkeleton.format(new Date(timeInMillis));
                    } else {
                        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(0, locale);
                        dateInstance.setTimeZone(d.b.a.a.b.l.o.e());
                        str = dateInstance.format(new Date(timeInMillis));
                    }
                } else {
                    Locale locale2 = Locale.getDefault();
                    if (Build.VERSION.SDK_INT >= 24) {
                        DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMEd", locale2);
                        instanceForSkeleton2.setTimeZone(TimeZone.getTimeZone("UTC"));
                        str = instanceForSkeleton2.format(new Date(timeInMillis));
                    } else {
                        java.text.DateFormat dateInstance2 = java.text.DateFormat.getDateInstance(0, locale2);
                        dateInstance2.setTimeZone(d.b.a.a.b.l.o.e());
                        str = dateInstance2.format(new Date(timeInMillis));
                    }
                }
                textView.setContentDescription(str);
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i);
        if (item != null) {
            if (this.f2230e.f2189e.a(item.longValue())) {
                textView.setEnabled(true);
                Iterator<Long> it = this.f2228c.d().iterator();
                while (it.hasNext()) {
                    if (d.b.a.a.b.l.o.a(item.longValue()) == d.b.a.a.b.l.o.a(it.next().longValue())) {
                        bVar = this.f2229d.f2198b;
                    }
                }
                bVar = d.b.a.a.b.l.o.f().getTimeInMillis() == item.longValue() ? this.f2229d.f2199c : this.f2229d.a;
            } else {
                textView.setEnabled(false);
                bVar = this.f2229d.g;
            }
            bVar.a(textView);
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
