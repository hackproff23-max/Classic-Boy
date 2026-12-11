package c.h.j;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public class c implements Spannable {

    public static final class a {
        public final TextPaint a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextDirectionHeuristic f1052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1054d;

        public a(PrecomputedText.Params params) {
            this.a = params.getTextPaint();
            this.f1052b = params.getTextDirection();
            this.f1053c = params.getBreakStrategy();
            this.f1054d = params.getHyphenationFrequency();
            int i = Build.VERSION.SDK_INT;
        }

        @SuppressLint({"NewApi"})
        public a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            }
            this.a = textPaint;
            this.f1052b = textDirectionHeuristic;
            this.f1053c = i;
            this.f1054d = i2;
        }

        public boolean a(a aVar) {
            if ((Build.VERSION.SDK_INT >= 23 && (this.f1053c != aVar.f1053c || this.f1054d != aVar.f1054d)) || this.a.getTextSize() != aVar.a.getTextSize() || this.a.getTextScaleX() != aVar.a.getTextScaleX() || this.a.getTextSkewX() != aVar.a.getTextSkewX()) {
                return false;
            }
            if ((Build.VERSION.SDK_INT >= 21 && (this.a.getLetterSpacing() != aVar.a.getLetterSpacing() || !TextUtils.equals(this.a.getFontFeatureSettings(), aVar.a.getFontFeatureSettings()))) || this.a.getFlags() != aVar.a.getFlags()) {
                return false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                if (!this.a.getTextLocales().equals(aVar.a.getTextLocales())) {
                    return false;
                }
            } else if (i >= 17 && !this.a.getTextLocale().equals(aVar.a.getTextLocale())) {
                return false;
            }
            if (this.a.getTypeface() == null) {
                return aVar.a.getTypeface() == null;
            }
            return this.a.getTypeface().equals(aVar.a.getTypeface());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (a(aVar)) {
                return Build.VERSION.SDK_INT < 18 || this.f1052b == aVar.f1052b;
            }
            return false;
        }

        public int hashCode() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                return b.a.a.a.a.a(Float.valueOf(this.a.getTextSize()), Float.valueOf(this.a.getTextScaleX()), Float.valueOf(this.a.getTextSkewX()), Float.valueOf(this.a.getLetterSpacing()), Integer.valueOf(this.a.getFlags()), this.a.getTextLocales(), this.a.getTypeface(), Boolean.valueOf(this.a.isElegantTextHeight()), this.f1052b, Integer.valueOf(this.f1053c), Integer.valueOf(this.f1054d));
            }
            if (i >= 21) {
                return b.a.a.a.a.a(Float.valueOf(this.a.getTextSize()), Float.valueOf(this.a.getTextScaleX()), Float.valueOf(this.a.getTextSkewX()), Float.valueOf(this.a.getLetterSpacing()), Integer.valueOf(this.a.getFlags()), this.a.getTextLocale(), this.a.getTypeface(), Boolean.valueOf(this.a.isElegantTextHeight()), this.f1052b, Integer.valueOf(this.f1053c), Integer.valueOf(this.f1054d));
            }
            if (i < 18 && i < 17) {
                return b.a.a.a.a.a(Float.valueOf(this.a.getTextSize()), Float.valueOf(this.a.getTextScaleX()), Float.valueOf(this.a.getTextSkewX()), Integer.valueOf(this.a.getFlags()), this.a.getTypeface(), this.f1052b, Integer.valueOf(this.f1053c), Integer.valueOf(this.f1054d));
            }
            return b.a.a.a.a.a(Float.valueOf(this.a.getTextSize()), Float.valueOf(this.a.getTextScaleX()), Float.valueOf(this.a.getTextSkewX()), Integer.valueOf(this.a.getFlags()), this.a.getTextLocale(), this.a.getTypeface(), this.f1052b, Integer.valueOf(this.f1053c), Integer.valueOf(this.f1054d));
        }

        /* JADX WARN: Code duplicated, block: B:14:0x00ce  */
        public String toString() {
            StringBuilder sbA;
            Object textLocale;
            StringBuilder sb = new StringBuilder("{");
            StringBuilder sbA2 = d.a.a.a.a.a("textSize=");
            sbA2.append(this.a.getTextSize());
            sb.append(sbA2.toString());
            sb.append(", textScaleX=" + this.a.getTextScaleX());
            sb.append(", textSkewX=" + this.a.getTextSkewX());
            if (Build.VERSION.SDK_INT >= 21) {
                StringBuilder sbA3 = d.a.a.a.a.a(", letterSpacing=");
                sbA3.append(this.a.getLetterSpacing());
                sb.append(sbA3.toString());
                sb.append(", elegantTextHeight=" + this.a.isElegantTextHeight());
            }
            int i = Build.VERSION.SDK_INT;
            if (i < 24) {
                if (i >= 17) {
                    sbA = d.a.a.a.a.a(", textLocale=");
                    textLocale = this.a.getTextLocale();
                }
                StringBuilder sbA4 = d.a.a.a.a.a(", typeface=");
                sbA4.append(this.a.getTypeface());
                sb.append(sbA4.toString());
                if (Build.VERSION.SDK_INT >= 26) {
                    StringBuilder sbA5 = d.a.a.a.a.a(", variationSettings=");
                    sbA5.append(this.a.getFontVariationSettings());
                    sb.append(sbA5.toString());
                }
                StringBuilder sbA6 = d.a.a.a.a.a(", textDir=");
                sbA6.append(this.f1052b);
                sb.append(sbA6.toString());
                sb.append(", breakStrategy=" + this.f1053c);
                sb.append(", hyphenationFrequency=" + this.f1054d);
                sb.append("}");
                return sb.toString();
            }
            sbA = d.a.a.a.a.a(", textLocale=");
            textLocale = this.a.getTextLocales();
            sbA.append(textLocale);
            sb.append(sbA.toString());
            StringBuilder sbA7 = d.a.a.a.a.a(", typeface=");
            sbA7.append(this.a.getTypeface());
            sb.append(sbA7.toString());
            if (Build.VERSION.SDK_INT >= 26) {
                StringBuilder sbA8 = d.a.a.a.a.a(", variationSettings=");
                sbA8.append(this.a.getFontVariationSettings());
                sb.append(sbA8.toString());
            }
            StringBuilder sbA9 = d.a.a.a.a.a(", textDir=");
            sbA9.append(this.f1052b);
            sb.append(sbA9.toString());
            sb.append(", breakStrategy=" + this.f1053c);
            sb.append(", hyphenationFrequency=" + this.f1054d);
            sb.append("}");
            return sb.toString();
        }
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        int i3 = Build.VERSION.SDK_INT;
        throw null;
    }

    @Override // java.lang.CharSequence
    public int length() {
        throw null;
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        throw null;
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        int i = Build.VERSION.SDK_INT;
        throw null;
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        int i4 = Build.VERSION.SDK_INT;
        throw null;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        throw null;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        throw null;
    }
}
