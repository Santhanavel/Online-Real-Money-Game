package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yalantis.ucrop.R$id;
import com.yalantis.ucrop.R$layout;
import com.yalantis.ucrop.R$styleable;
import com.yalantis.ucrop.b.c;
import com.yalantis.ucrop.b.d;

/* JADX INFO: loaded from: classes3.dex */
public class UCropView extends FrameLayout {
    private GestureCropImageView a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OverlayView f5561b;

    class a implements c {
        a() {
        }

        @Override // com.yalantis.ucrop.b.c
        public void a(float f) {
            UCropView.this.f5561b.setTargetAspectRatio(f);
        }
    }

    class b implements d {
        b() {
        }

        @Override // com.yalantis.ucrop.b.d
        public void a(RectF rectF) {
            UCropView.this.a.setCropRect(rectF);
        }
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void c() {
        this.a.setCropBoundsChangeListener(new a());
        this.f5561b.setOverlayViewChangeListener(new b());
    }

    public GestureCropImageView getCropImageView() {
        return this.a;
    }

    public OverlayView getOverlayView() {
        return this.f5561b;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public UCropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R$layout.ucrop_view, (ViewGroup) this, true);
        this.a = (GestureCropImageView) findViewById(R$id.image_view_crop);
        this.f5561b = (OverlayView) findViewById(R$id.view_overlay);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ucrop_UCropView);
        this.f5561b.g(typedArrayObtainStyledAttributes);
        this.a.y(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        c();
    }
}
