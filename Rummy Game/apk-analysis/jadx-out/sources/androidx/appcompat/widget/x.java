package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: compiled from: AppCompatTextClassifierHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class x {
    private TextView a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f1098b;

    x(TextView textView) {
        androidx.core.util.g.e(textView);
        this.a = textView;
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1098b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.a.getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public void b(TextClassifier textClassifier) {
        this.f1098b = textClassifier;
    }
}
