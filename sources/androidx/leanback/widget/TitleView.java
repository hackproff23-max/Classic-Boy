package androidx.leanback.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import c.m.f;
import c.m.h;
import c.m.n.y;

/* JADX INFO: loaded from: classes.dex */
public class TitleView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SearchOrbView f287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f288e;
    public boolean f;
    public final y g;

    public class a extends y {
        public a(TitleView titleView) {
        }
    }

    public TitleView(Context context) {
        this(context, null);
    }

    public TitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.m.a.browseTitleViewStyle);
    }

    public TitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f288e = 6;
        this.f = false;
        this.g = new a(this);
        View viewInflate = LayoutInflater.from(context).inflate(h.lb_title_view, this);
        this.f285b = (ImageView) viewInflate.findViewById(f.title_badge);
        this.f286c = (TextView) viewInflate.findViewById(f.title_text);
        this.f287d = (SearchOrbView) viewInflate.findViewById(f.title_orb);
        setClipToPadding(false);
        setClipChildren(false);
    }

    public final void a() {
        if (this.f285b.getDrawable() != null) {
            this.f285b.setVisibility(0);
            this.f286c.setVisibility(8);
        } else {
            this.f285b.setVisibility(8);
            this.f286c.setVisibility(0);
        }
    }

    public Drawable getBadgeDrawable() {
        return this.f285b.getDrawable();
    }

    public SearchOrbView.c getSearchAffordanceColors() {
        return this.f287d.getOrbColors();
    }

    public View getSearchAffordanceView() {
        return this.f287d;
    }

    public CharSequence getTitle() {
        return this.f286c.getText();
    }

    public y getTitleViewAdapter() {
        return this.g;
    }

    public void setBadgeDrawable(Drawable drawable) {
        this.f285b.setImageDrawable(drawable);
        a();
    }

    public void setOnSearchClickedListener(View.OnClickListener onClickListener) {
        this.f = onClickListener != null;
        this.f287d.setOnOrbClickedListener(onClickListener);
        this.f287d.setVisibility((this.f && (this.f288e & 4) == 4) ? 0 : 4);
    }

    public void setSearchAffordanceColors(SearchOrbView.c cVar) {
        this.f287d.setOrbColors(cVar);
    }

    public void setTitle(CharSequence charSequence) {
        this.f286c.setText(charSequence);
        a();
    }
}
