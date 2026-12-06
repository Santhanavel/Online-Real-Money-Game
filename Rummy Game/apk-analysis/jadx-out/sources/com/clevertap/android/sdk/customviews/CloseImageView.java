package com.clevertap.android.sdk.customviews;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatImageView;
import com.clevertap.android.sdk.d0;

/* JADX INFO: loaded from: classes.dex */
public final class CloseImageView extends AppCompatImageView {
    private final int c;

    @SuppressLint({"ResourceType"})
    public CloseImageView(Context context) {
        super(context);
        this.c = c(40);
        setId(199272);
    }

    private int c(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        try {
            Context context = getContext();
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), context.getResources().getIdentifier("ct_close", "drawable", context.getPackageName()), null);
            if (bitmapDecodeResource != null) {
                canvas.drawBitmap(Bitmap.createScaledBitmap(bitmapDecodeResource, this.c, this.c, true), 0.0f, 0.0f, new Paint());
            } else {
                d0.n("Unable to find inapp notif close button image");
            }
        } catch (Throwable th) {
            d0.q("Error displaying the inapp notif close button image:", th);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.c;
        setMeasuredDimension(i3, i3);
    }

    @SuppressLint({"ResourceType"})
    public CloseImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = c(40);
        setId(199272);
    }
}
