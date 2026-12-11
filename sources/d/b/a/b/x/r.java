package d.b.a.b.x;

import android.os.Parcel;
import android.os.Parcelable;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Comparable<r>, Parcelable {
    public static final Parcelable.Creator<r> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f2223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2226e;
    public final int f;
    public final int g;
    public final long h;

    public static class a implements Parcelable.Creator<r> {
        @Override // android.os.Parcelable.Creator
        public r createFromParcel(Parcel parcel) {
            return r.a(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public r[] newArray(int i) {
            return new r[i];
        }
    }

    public r(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarA = d.b.a.a.b.l.o.a(calendar);
        this.f2223b = calendarA;
        this.f2225d = calendarA.get(2);
        this.f2226e = this.f2223b.get(1);
        this.f = this.f2223b.getMaximum(7);
        this.g = this.f2223b.getActualMaximum(5);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMMM, yyyy", Locale.getDefault());
        simpleDateFormat.setTimeZone(d.b.a.a.b.l.o.e());
        this.f2224c = simpleDateFormat.format(this.f2223b.getTime());
        this.h = this.f2223b.getTimeInMillis();
    }

    public static r a(int i, int i2) {
        Calendar calendarB = d.b.a.a.b.l.o.b();
        calendarB.set(1, i);
        calendarB.set(2, i2);
        return new r(calendarB);
    }

    public static r c(long j) {
        Calendar calendarB = d.b.a.a.b.l.o.b();
        calendarB.setTimeInMillis(j);
        return new r(calendarB);
    }

    public static r f() {
        return new r(d.b.a.a.b.l.o.f());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(r rVar) {
        return this.f2223b.compareTo(rVar.f2223b);
    }

    public r a(int i) {
        Calendar calendarA = d.b.a.a.b.l.o.a(this.f2223b);
        calendarA.add(2, i);
        return new r(calendarA);
    }

    public int b(r rVar) {
        if (!(this.f2223b instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (rVar.f2225d - this.f2225d) + ((rVar.f2226e - this.f2226e) * 12);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        int firstDayOfWeek = this.f2223b.get(7) - this.f2223b.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f : firstDayOfWeek;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f2225d == rVar.f2225d && this.f2226e == rVar.f2226e;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2225d), Integer.valueOf(this.f2226e)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2226e);
        parcel.writeInt(this.f2225d);
    }
}
