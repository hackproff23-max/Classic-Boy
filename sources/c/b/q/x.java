package c.b.q;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public TextView a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextClassifier f767b;

    public x(TextView textView) {
        if (textView == null) {
            throw null;
        }
        this.a = textView;
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f767b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.a.getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }
}
