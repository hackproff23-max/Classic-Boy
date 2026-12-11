package d.b.a.b.x;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class t implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f2231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f2232c;

    public t(u uVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f2232c = uVar;
        this.f2231b = materialCalendarGridView;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        s adapter = this.f2231b.getAdapter();
        if (i >= adapter.a() && i <= adapter.b()) {
            g.e eVar = this.f2232c.f2235e;
            long jLongValue = this.f2231b.getAdapter().getItem(i).longValue();
            g.c cVar = (g.c) eVar;
            if (g.this.Z.f2189e.a(jLongValue)) {
                g.this.Y.b(jLongValue);
                Iterator it = g.this.W.iterator();
                while (it.hasNext()) {
                    ((v) it.next()).a(g.this.Y.a());
                }
                g.this.e0.getAdapter().a.b();
                RecyclerView recyclerView = g.this.d0;
                if (recyclerView != null) {
                    recyclerView.getAdapter().a.b();
                }
            }
        }
    }
}
