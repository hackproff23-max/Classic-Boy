package c.i.a;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, c.i.a.b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Cursor f1126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f1127e;
    public int f;
    public C0031a g;
    public DataSetObserver h;
    public c.i.a.b i;

    /* JADX INFO: renamed from: c.i.a.a$a, reason: collision with other inner class name */
    public class C0031a extends ContentObserver {
        public C0031a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            Cursor cursor;
            a aVar = a.this;
            if (!aVar.f1125c || (cursor = aVar.f1126d) == null || cursor.isClosed()) {
                return;
            }
            aVar.f1124b = aVar.f1126d.requery();
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f1124b = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f1124b = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z) {
        b bVar;
        int i = z ? 1 : 2;
        if ((i & 1) == 1) {
            i |= 2;
            this.f1125c = true;
        } else {
            this.f1125c = false;
        }
        boolean z2 = cursor != null;
        this.f1126d = cursor;
        this.f1124b = z2;
        this.f1127e = context;
        this.f = z2 ? cursor.getColumnIndexOrThrow(TransferTable.COLUMN_ID) : -1;
        if ((i & 2) == 2) {
            this.g = new C0031a();
            bVar = new b();
        } else {
            bVar = null;
            this.g = null;
        }
        this.h = bVar;
        if (z2) {
            C0031a c0031a = this.g;
            if (c0031a != null) {
                cursor.registerContentObserver(c0031a);
            }
            DataSetObserver dataSetObserver = this.h;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View a(Context context, Cursor cursor, ViewGroup viewGroup);

    public void a(Cursor cursor) {
        Cursor cursor2 = this.f1126d;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0031a c0031a = this.g;
                if (c0031a != null) {
                    cursor2.unregisterContentObserver(c0031a);
                }
                DataSetObserver dataSetObserver = this.h;
                if (dataSetObserver != null) {
                    cursor2.unregisterDataSetObserver(dataSetObserver);
                }
            }
            this.f1126d = cursor;
            if (cursor != null) {
                C0031a c0031a2 = this.g;
                if (c0031a2 != null) {
                    cursor.registerContentObserver(c0031a2);
                }
                DataSetObserver dataSetObserver2 = this.h;
                if (dataSetObserver2 != null) {
                    cursor.registerDataSetObserver(dataSetObserver2);
                }
                this.f = cursor.getColumnIndexOrThrow(TransferTable.COLUMN_ID);
                this.f1124b = true;
                notifyDataSetChanged();
            } else {
                this.f = -1;
                this.f1124b = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract void a(View view, Context context, Cursor cursor);

    public abstract CharSequence b(Cursor cursor);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f1124b || (cursor = this.f1126d) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f1124b) {
            return null;
        }
        this.f1126d.moveToPosition(i);
        if (view == null) {
            c cVar = (c) this;
            view = cVar.l.inflate(cVar.k, viewGroup, false);
        }
        a(view, this.f1127e, this.f1126d);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.i == null) {
            this.i = new c.i.a.b(this);
        }
        return this.i;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f1124b || (cursor = this.f1126d) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f1126d;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.f1124b && (cursor = this.f1126d) != null && cursor.moveToPosition(i)) {
            return this.f1126d.getLong(this.f);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f1124b) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f1126d.moveToPosition(i)) {
            throw new IllegalStateException(d.a.a.a.a.a("couldn't move cursor to position ", i));
        }
        if (view == null) {
            view = a(this.f1127e, this.f1126d, viewGroup);
        }
        a(view, this.f1127e, this.f1126d);
        return view;
    }
}
