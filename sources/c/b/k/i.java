package c.b.k;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.core.widget.NestedScrollView;
import c.b.q.i0;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;

/* JADX INFO: loaded from: classes.dex */
public class i extends s implements DialogInterface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AlertController f459d;

    public static class a {
        public final AlertController.b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f460b;

        public a(Context context) {
            int iA = i.a(context, 0);
            this.a = new AlertController.b(new ContextThemeWrapper(context, i.a(context, iA)));
            this.f460b = iA;
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.a;
            bVar.t = listAdapter;
            bVar.u = onClickListener;
            return this;
        }

        public a a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.a;
            bVar.k = charSequence;
            bVar.l = onClickListener;
            return this;
        }

        public a a(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.b bVar = this.a;
            bVar.s = charSequenceArr;
            bVar.C = onMultiChoiceClickListener;
            bVar.y = zArr;
            bVar.z = true;
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:62:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:63:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:65:0x00ed  */
        /* JADX WARN: Instruction removed from duplicated block: B:62:0x00e7, please report this as an issue */
        public i a() {
            ListAdapter dVar;
            AdapterView.OnItemClickListener hVar;
            int i;
            i iVar = new i(this.a.a, this.f460b);
            AlertController.b bVar = this.a;
            AlertController alertController = iVar.f459d;
            View view = bVar.g;
            if (view != null) {
                alertController.G = view;
            } else {
                CharSequence charSequence = bVar.f;
                if (charSequence != null) {
                    alertController.f74e = charSequence;
                    TextView textView = alertController.E;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.f80d;
                if (drawable != null) {
                    alertController.a(drawable);
                }
                int i2 = bVar.f79c;
                if (i2 != 0) {
                    alertController.a(i2);
                }
                int i3 = bVar.f81e;
                if (i3 != 0) {
                    if (alertController == null) {
                        throw null;
                    }
                    TypedValue typedValue = new TypedValue();
                    alertController.a.getTheme().resolveAttribute(i3, typedValue, true);
                    alertController.a(typedValue.resourceId);
                }
            }
            CharSequence charSequence2 = bVar.h;
            if (charSequence2 != null) {
                alertController.f = charSequence2;
                TextView textView2 = alertController.F;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = bVar.i;
            if (charSequence3 != null) {
                alertController.a(-1, charSequence3, bVar.j, null, null);
            }
            CharSequence charSequence4 = bVar.k;
            if (charSequence4 != null) {
                alertController.a(-2, charSequence4, bVar.l, null, null);
            }
            CharSequence charSequence5 = bVar.m;
            if (charSequence5 != null) {
                alertController.a(-3, charSequence5, bVar.n, null, null);
            }
            if (bVar.s != null || bVar.t != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.f78b.inflate(alertController.L, (ViewGroup) null);
                if (bVar.z) {
                    dVar = new f(bVar, bVar.a, alertController.M, R.id.text1, bVar.s, recycleListView);
                } else {
                    int i4 = bVar.A ? alertController.N : alertController.O;
                    dVar = bVar.t;
                    if (dVar == null) {
                        dVar = new AlertController.d(bVar.a, i4, R.id.text1, bVar.s);
                    }
                }
                alertController.H = dVar;
                alertController.I = bVar.B;
                if (bVar.u != null) {
                    hVar = new g(bVar, alertController);
                } else {
                    if (bVar.C != null) {
                        hVar = new h(bVar, recycleListView, alertController);
                    }
                    if (bVar.A) {
                        i = bVar.z ? 2 : 1;
                        alertController.g = recycleListView;
                    }
                    recycleListView.setChoiceMode(i);
                    alertController.g = recycleListView;
                }
                recycleListView.setOnItemClickListener(hVar);
                if (bVar.A) {
                    if (bVar.z) {
                    }
                    alertController.g = recycleListView;
                }
                recycleListView.setChoiceMode(i);
                alertController.g = recycleListView;
            }
            View view2 = bVar.w;
            if (view2 == null) {
                int i5 = bVar.v;
                if (i5 != 0) {
                    alertController.h = null;
                    alertController.i = i5;
                    alertController.n = false;
                }
            } else if (bVar.x) {
                alertController.h = view2;
                alertController.i = 0;
                alertController.n = true;
                alertController.j = 0;
                alertController.k = 0;
                alertController.l = 0;
                alertController.m = 0;
            } else {
                alertController.h = view2;
                alertController.i = 0;
                alertController.n = false;
            }
            iVar.setCancelable(this.a.o);
            if (this.a.o) {
                iVar.setCanceledOnTouchOutside(true);
            }
            iVar.setOnCancelListener(this.a.p);
            iVar.setOnDismissListener(this.a.q);
            DialogInterface.OnKeyListener onKeyListener = this.a.r;
            if (onKeyListener != null) {
                iVar.setOnKeyListener(onKeyListener);
            }
            return iVar;
        }

        public a b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.a;
            bVar.i = charSequence;
            bVar.j = onClickListener;
            return this;
        }

        public i b() {
            i iVarA = a();
            iVarA.show();
            return iVarA;
        }
    }

    public i(Context context, int i) {
        super(context, a(context, i));
        this.f459d = new AlertController(getContext(), this, getWindow());
    }

    public static int a(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(c.b.a.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x02ea A[PHI: r4
      0x02ea: PHI (r4v7 android.view.View) = (r4v6 android.view.View), (r4v18 android.view.View) binds: [B:134:0x02e8, B:131:0x02df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // c.b.k.s, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        Button button;
        super.onCreate(bundle);
        AlertController alertController = this.f459d;
        int i2 = alertController.K;
        if (i2 == 0 || alertController.Q != 1) {
            i2 = alertController.J;
        }
        alertController.f71b.setContentView(i2);
        View viewFindViewById3 = alertController.f72c.findViewById(c.b.f.parentPanel);
        View viewFindViewById4 = viewFindViewById3.findViewById(c.b.f.topPanel);
        View viewFindViewById5 = viewFindViewById3.findViewById(c.b.f.contentPanel);
        View viewFindViewById6 = viewFindViewById3.findViewById(c.b.f.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(c.b.f.customPanel);
        View viewInflate = alertController.h;
        View view = null;
        if (viewInflate == null) {
            viewInflate = alertController.i != 0 ? LayoutInflater.from(alertController.a).inflate(alertController.i, viewGroup, false) : null;
        }
        boolean z = viewInflate != null;
        if (!z || !AlertController.a(viewInflate)) {
            alertController.f72c.setFlags(AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE, AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) alertController.f72c.findViewById(c.b.f.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.n) {
                frameLayout.setPadding(alertController.j, alertController.k, alertController.l, alertController.m);
            }
            if (alertController.g != null) {
                ((i0.a) viewGroup.getLayoutParams()).a = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById7 = viewGroup.findViewById(c.b.f.topPanel);
        View viewFindViewById8 = viewGroup.findViewById(c.b.f.contentPanel);
        View viewFindViewById9 = viewGroup.findViewById(c.b.f.buttonPanel);
        ViewGroup viewGroupA = alertController.a(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupA2 = alertController.a(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupA3 = alertController.a(viewFindViewById9, viewFindViewById6);
        NestedScrollView nestedScrollView = (NestedScrollView) alertController.f72c.findViewById(c.b.f.scrollView);
        alertController.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupA2.findViewById(R.id.message);
        alertController.F = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.A.removeView(alertController.F);
                if (alertController.g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.A.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.A);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupA2.setVisibility(8);
                }
            }
        }
        Button button2 = (Button) viewGroupA3.findViewById(R.id.button1);
        alertController.o = button2;
        button2.setOnClickListener(alertController.S);
        if (TextUtils.isEmpty(alertController.p) && alertController.r == null) {
            alertController.o.setVisibility(8);
            i = 0;
        } else {
            alertController.o.setText(alertController.p);
            Drawable drawable = alertController.r;
            if (drawable != null) {
                int i3 = alertController.f73d;
                drawable.setBounds(0, 0, i3, i3);
                alertController.o.setCompoundDrawables(alertController.r, null, null, null);
            }
            alertController.o.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) viewGroupA3.findViewById(R.id.button2);
        alertController.s = button3;
        button3.setOnClickListener(alertController.S);
        if (TextUtils.isEmpty(alertController.t) && alertController.v == null) {
            alertController.s.setVisibility(8);
        } else {
            alertController.s.setText(alertController.t);
            Drawable drawable2 = alertController.v;
            if (drawable2 != null) {
                int i4 = alertController.f73d;
                drawable2.setBounds(0, 0, i4, i4);
                alertController.s.setCompoundDrawables(alertController.v, null, null, null);
            }
            alertController.s.setVisibility(0);
            i |= 2;
        }
        Button button4 = (Button) viewGroupA3.findViewById(R.id.button3);
        alertController.w = button4;
        button4.setOnClickListener(alertController.S);
        if (TextUtils.isEmpty(alertController.x) && alertController.z == null) {
            alertController.w.setVisibility(8);
        } else {
            alertController.w.setText(alertController.x);
            Drawable drawable3 = alertController.z;
            if (drawable3 != null) {
                int i5 = alertController.f73d;
                drawable3.setBounds(0, 0, i5, i5);
                alertController.w.setCompoundDrawables(alertController.z, null, null, null);
            }
            alertController.w.setVisibility(0);
            i |= 4;
        }
        Context context = alertController.a;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(c.b.a.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                button = alertController.o;
            } else if (i == 2) {
                button = alertController.s;
            } else if (i == 4) {
                button = alertController.w;
            }
            alertController.a(button);
        }
        if (!(i != 0)) {
            viewGroupA3.setVisibility(8);
        }
        if (alertController.G != null) {
            viewGroupA.addView(alertController.G, 0, new ViewGroup.LayoutParams(-1, -2));
            alertController.f72c.findViewById(c.b.f.title_template).setVisibility(8);
        } else {
            alertController.D = (ImageView) alertController.f72c.findViewById(R.id.icon);
            if ((!TextUtils.isEmpty(alertController.f74e)) && alertController.P) {
                TextView textView2 = (TextView) alertController.f72c.findViewById(c.b.f.alertTitle);
                alertController.E = textView2;
                textView2.setText(alertController.f74e);
                int i6 = alertController.B;
                if (i6 != 0) {
                    alertController.D.setImageResource(i6);
                } else {
                    Drawable drawable4 = alertController.C;
                    if (drawable4 != null) {
                        alertController.D.setImageDrawable(drawable4);
                    } else {
                        alertController.E.setPadding(alertController.D.getPaddingLeft(), alertController.D.getPaddingTop(), alertController.D.getPaddingRight(), alertController.D.getPaddingBottom());
                        alertController.D.setVisibility(8);
                    }
                }
            } else {
                alertController.f72c.findViewById(c.b.f.title_template).setVisibility(8);
                alertController.D.setVisibility(8);
                viewGroupA.setVisibility(8);
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i7 = (viewGroupA == null || viewGroupA.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupA3.getVisibility() != 8;
        if (!z3 && (viewFindViewById2 = viewGroupA2.findViewById(c.b.f.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (i7 != 0) {
            NestedScrollView nestedScrollView2 = alertController.A;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            viewFindViewById = (alertController.f == null && alertController.g == null) ? null : viewGroupA.findViewById(c.b.f.titleDividerNoCustom);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } else {
            viewFindViewById = viewGroupA2.findViewById(c.b.f.textSpacerNoTitle);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        }
        ListView listView = alertController.g;
        if (listView instanceof AlertController.RecycleListView) {
            AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) listView;
            if (recycleListView == null) {
                throw null;
            }
            if (!z3 || i7 == 0) {
                recycleListView.setPadding(recycleListView.getPaddingLeft(), i7 != 0 ? recycleListView.getPaddingTop() : recycleListView.f75b, recycleListView.getPaddingRight(), z3 ? recycleListView.getPaddingBottom() : recycleListView.f76c);
            }
        }
        if (!z2) {
            View view2 = alertController.g;
            if (view2 == null) {
                view2 = alertController.A;
            }
            if (view2 != null) {
                int i8 = i7 | (z3 ? 2 : 0);
                View viewFindViewById10 = alertController.f72c.findViewById(c.b.f.scrollIndicatorUp);
                View viewFindViewById11 = alertController.f72c.findViewById(c.b.f.scrollIndicatorDown);
                if (Build.VERSION.SDK_INT >= 23) {
                    c.h.l.p.a(view2, i8, 3);
                    if (viewFindViewById10 != null) {
                        viewGroupA2.removeView(viewFindViewById10);
                    }
                    if (viewFindViewById11 != null) {
                        viewGroupA2.removeView(viewFindViewById11);
                    }
                } else {
                    if (viewFindViewById10 != null && (i8 & 1) == 0) {
                        viewGroupA2.removeView(viewFindViewById10);
                        viewFindViewById10 = null;
                    }
                    if (viewFindViewById11 == null || (i8 & 2) != 0) {
                        view = viewFindViewById11;
                    } else {
                        viewGroupA2.removeView(viewFindViewById11);
                    }
                    if (viewFindViewById10 != null || view != null) {
                        if (alertController.f != null) {
                            alertController.A.setOnScrollChangeListener(new b(alertController, viewFindViewById10, view));
                            alertController.A.post(new c(alertController, viewFindViewById10, view));
                        } else {
                            ListView listView2 = alertController.g;
                            if (listView2 != null) {
                                listView2.setOnScrollListener(new d(alertController, viewFindViewById10, view));
                                alertController.g.post(new e(alertController, viewFindViewById10, view));
                            } else {
                                if (viewFindViewById10 != null) {
                                    viewGroupA2.removeView(viewFindViewById10);
                                }
                                if (view != null) {
                                    viewFindViewById11 = view;
                                    viewGroupA2.removeView(viewFindViewById11);
                                }
                            }
                        }
                    }
                }
            }
        }
        ListView listView3 = alertController.g;
        if (listView3 == null || (listAdapter = alertController.H) == null) {
            return;
        }
        listView3.setAdapter(listAdapter);
        int i9 = alertController.I;
        if (i9 > -1) {
            listView3.setItemChecked(i9, true);
            listView3.setSelection(i9);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f459d.A;
        if (nestedScrollView != null && nestedScrollView.a(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f459d.A;
        if (nestedScrollView != null && nestedScrollView.a(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // c.b.k.s, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f459d;
        alertController.f74e = charSequence;
        TextView textView = alertController.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
