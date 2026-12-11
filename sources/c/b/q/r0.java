package c.b.q;

import android.R;
import android.annotation.SuppressLint;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.amazonaws.util.RuntimeHttpUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public class r0 extends c.i.a.c implements View.OnClickListener {
    public final SearchView m;
    public final SearchableInfo n;
    public final Context o;
    public final WeakHashMap<String, Drawable.ConstantState> p;
    public final int q;
    public boolean r;
    public int s;
    public ColorStateList t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public static final class a {
        public final TextView a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f733c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f734d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f735e;

        public a(View view) {
            this.a = (TextView) view.findViewById(R.id.text1);
            this.f732b = (TextView) view.findViewById(R.id.text2);
            this.f733c = (ImageView) view.findViewById(R.id.icon1);
            this.f734d = (ImageView) view.findViewById(R.id.icon2);
            this.f735e = (ImageView) view.findViewById(c.b.f.edit_query);
        }
    }

    public r0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.r = false;
        this.s = 1;
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.z = -1;
        this.m = searchView;
        this.n = searchableInfo;
        this.q = searchView.getSuggestionCommitIconResId();
        this.o = context;
        this.p = weakHashMap;
    }

    public static String a(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e2) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e2);
            return null;
        }
    }

    public static String a(Cursor cursor, String str) {
        return a(cursor, cursor.getColumnIndex(str));
    }

    public Cursor a(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i));
        }
        return this.f1127e.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public Drawable a(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f1127e.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0132  */
    public final Drawable a(String str) throws FileNotFoundException {
        Drawable drawableA = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i = Integer.parseInt(str);
                String str2 = "android.resource://" + this.o.getPackageName() + "/" + i;
                Drawable.ConstantState constantState = this.p.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Drawable drawableC = c.h.e.a.c(this.o, i);
                if (drawableC != null) {
                    this.p.put(str2, drawableC.getConstantState());
                }
                return drawableC;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = this.p.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableA = a(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = this.o.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e2) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e2);
                            }
                            drawableA = drawableCreateFromStream;
                        } catch (Throwable th) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e3) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e3);
                            }
                            throw th;
                        }
                    }
                } catch (FileNotFoundException e4) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + uri + RuntimeHttpUtils.COMMA + e4.getMessage());
                    if (drawableA != null) {
                        this.p.put(str, drawableA.getConstantState());
                    }
                    return drawableA;
                }
                if (drawableA != null) {
                    this.p.put(str, drawableA.getConstantState());
                }
            }
        }
        return drawableA;
    }

    @Override // c.i.a.c, c.i.a.a
    public View a(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewInflate = this.l.inflate(this.j, viewGroup, false);
        viewInflate.setTag(new a(viewInflate));
        ((ImageView) viewInflate.findViewById(c.b.f.edit_query)).setImageResource(this.q);
        return viewInflate;
    }

    @Override // c.i.a.a
    public void a(Cursor cursor) {
        if (this.r) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.u = cursor.getColumnIndex("suggest_text_1");
                this.v = cursor.getColumnIndex("suggest_text_2");
                this.w = cursor.getColumnIndex("suggest_text_2_url");
                this.x = cursor.getColumnIndex("suggest_icon_1");
                this.y = cursor.getColumnIndex("suggest_icon_2");
                this.z = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e2) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e2);
        }
    }

    @Override // c.i.a.a
    public void a(View view, Context context, Cursor cursor) throws FileNotFoundException {
        Drawable drawableA;
        String string;
        Drawable drawable;
        CharSequence charSequenceA;
        a aVar = (a) view.getTag();
        int i = this.z;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (aVar.a != null) {
            String strA = a(cursor, this.u);
            TextView textView = aVar.a;
            textView.setText(strA);
            textView.setVisibility(TextUtils.isEmpty(strA) ? 8 : 0);
        }
        if (aVar.f732b != null) {
            String strA2 = a(cursor, this.w);
            if (strA2 != null) {
                if (this.t == null) {
                    TypedValue typedValue = new TypedValue();
                    this.f1127e.getTheme().resolveAttribute(c.b.a.textColorSearchUrl, typedValue, true);
                    this.t = this.f1127e.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strA2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.t, null), 0, strA2.length(), 33);
                charSequenceA = spannableString;
            } else {
                charSequenceA = a(cursor, this.v);
            }
            if (TextUtils.isEmpty(charSequenceA)) {
                TextView textView2 = aVar.a;
                if (textView2 != null) {
                    textView2.setSingleLine(false);
                    aVar.a.setMaxLines(2);
                }
            } else {
                TextView textView3 = aVar.a;
                if (textView3 != null) {
                    textView3.setSingleLine(true);
                    aVar.a.setMaxLines(1);
                }
            }
            TextView textView4 = aVar.f732b;
            textView4.setText(charSequenceA);
            textView4.setVisibility(TextUtils.isEmpty(charSequenceA) ? 8 : 0);
        }
        ImageView imageView = aVar.f733c;
        if (imageView != null) {
            int i3 = this.x;
            if (i3 == -1) {
                drawableA = null;
            } else {
                drawableA = a(cursor.getString(i3));
                if (drawableA == null) {
                    ComponentName searchActivity = this.n.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    if (this.p.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = this.p.get(strFlattenToShortString);
                        drawableA = constantState == null ? null : constantState.newDrawable(this.o.getResources());
                    } else {
                        PackageManager packageManager = this.f1127e.getPackageManager();
                        try {
                            ActivityInfo activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            int iconResource = activityInfo.getIconResource();
                            if (iconResource != 0) {
                                drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                                if (drawable == null) {
                                    string = "Invalid icon resource " + iconResource + " for " + searchActivity.flattenToShortString();
                                    Log.w("SuggestionsAdapter", string);
                                    drawable = null;
                                }
                            } else {
                                drawable = null;
                            }
                        } catch (PackageManager.NameNotFoundException e2) {
                            string = e2.toString();
                        }
                        this.p.put(strFlattenToShortString, drawable == null ? null : drawable.getConstantState());
                        drawableA = drawable;
                    }
                    if (drawableA == null) {
                        drawableA = this.f1127e.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(drawableA);
            if (drawableA == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableA.setVisible(false, false);
                drawableA.setVisible(true, false);
            }
        }
        ImageView imageView2 = aVar.f734d;
        if (imageView2 != null) {
            int i4 = this.y;
            Drawable drawableA2 = i4 != -1 ? a(cursor.getString(i4)) : null;
            imageView2.setImageDrawable(drawableA2);
            if (drawableA2 == null) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                drawableA2.setVisible(false, false);
                drawableA2.setVisible(true, false);
            }
        }
        int i5 = this.s;
        if (i5 != 2 && (i5 != 1 || (i2 & 1) == 0)) {
            aVar.f735e.setVisibility(8);
            return;
        }
        aVar.f735e.setVisibility(0);
        aVar.f735e.setTag(aVar.a.getText());
        aVar.f735e.setOnClickListener(this);
    }

    @Override // c.i.a.a
    public CharSequence b(Cursor cursor) {
        String strA;
        String strA2;
        if (cursor == null) {
            return null;
        }
        String strA3 = a(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strA3 != null) {
            return strA3;
        }
        if (this.n.shouldRewriteQueryFromData() && (strA2 = a(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strA2;
        }
        if (!this.n.shouldRewriteQueryFromText() || (strA = a(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strA;
    }

    public final void c(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras == null || extras.getBoolean("in_progress")) {
        }
    }

    @Override // c.i.a.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            if (!this.f1124b) {
                return null;
            }
            this.f1126d.moveToPosition(i);
            if (view == null) {
                view = this.l.inflate(this.k, viewGroup, false);
            }
            a(view, this.f1127e, this.f1126d);
            return view;
        } catch (RuntimeException e2) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e2);
            View viewInflate = this.l.inflate(this.k, viewGroup, false);
            if (viewInflate != null) {
                ((a) viewInflate.getTag()).a.setText(e2.toString());
            }
            return viewInflate;
        }
    }

    @Override // c.i.a.a, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e2) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e2);
            View viewA = a(this.f1127e, this.f1126d, viewGroup);
            if (viewA != null) {
                ((a) viewA.getTag()).a.setText(e2.toString());
            }
            return viewA;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        c(this.f1126d);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        c(this.f1126d);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.m.a((CharSequence) tag);
        }
    }
}
