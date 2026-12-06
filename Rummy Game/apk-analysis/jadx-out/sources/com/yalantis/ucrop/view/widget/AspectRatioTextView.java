package com.yalantis.ucrop.view.widget;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.z;
import androidx.core.content.b;
import com.yalantis.ucrop.R$color;
import com.yalantis.ucrop.R$dimen;
import com.yalantis.ucrop.R$styleable;
import com.yalantis.ucrop.c.a;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class AspectRatioTextView extends z {
    private final Rect a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f5569b;
    private int c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f5570e;
    private float f;
    private float g;

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void c(int i) {
        Paint paint = this.f5569b;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[]{0}}, new int[]{i, b.d(getContext(), R$color.ucrop_color_widget)}));
    }

    private void g(TypedArray typedArray) {
        setGravity(1);
        this.f5570e = typedArray.getString(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_title);
        this.f = typedArray.getFloat(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_x, 0.0f);
        float f = typedArray.getFloat(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_y, 0.0f);
        this.g = f;
        float f3 = this.f;
        if (f3 == 0.0f || f == 0.0f) {
            this.d = 0.0f;
        } else {
            this.d = f3 / f;
        }
        this.c = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_size_dot_scale_text_view);
        Paint paint = new Paint(1);
        this.f5569b = paint;
        paint.setStyle(Paint.Style.FILL);
        h();
        c(getResources().getColor(R$color.ucrop_color_widget_active));
        typedArray.recycle();
    }

    private void h() {
        if (TextUtils.isEmpty(this.f5570e)) {
            setText(String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.f), Integer.valueOf((int) this.g)));
        } else {
            setText(this.f5570e);
        }
    }

    private void i() {
        if (this.d != 0.0f) {
            float f = this.f;
            float f3 = this.g;
            this.f = f3;
            this.g = f;
            this.d = f3 / f;
        }
    }

    public float f(boolean z) {
        if (z) {
            i();
            h();
        }
        return this.d;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.a);
            Rect rect = this.a;
            float f = (rect.right - rect.left) / 2.0f;
            float f3 = rect.bottom - (rect.top / 2.0f);
            int i = this.c;
            canvas.drawCircle(f, f3 - (i * 1.5f), i / 2.0f, this.f5569b);
        }
    }

    public void setActiveColor(int i) {
        c(i);
        invalidate();
    }

    public void setAspectRatio(a aVar) {
        this.f5570e = aVar.a();
        this.f = aVar.b();
        float fC = aVar.c();
        this.g = fC;
        float f = this.f;
        if (f == 0.0f || fC == 0.0f) {
            this.d = 0.0f;
        } else {
            this.d = f / fC;
        }
        h();
    }

    @TargetApi(21)
    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Rect();
        g(context.obtainStyledAttributes(attributeSet, R$styleable.ucrop_AspectRatioTextView));
    }
}
