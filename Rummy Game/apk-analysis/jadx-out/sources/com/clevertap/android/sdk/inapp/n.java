package com.clevertap.android.sdk.inapp;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.clevertap.android.sdk.R$id;
import com.clevertap.android.sdk.R$layout;
import com.clevertap.android.sdk.customviews.CloseImageView;

/* JADX INFO: compiled from: CTInAppNativeCoverImageFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends b {

    /* JADX INFO: compiled from: CTInAppNativeCoverImageFragment.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n.this.g(null);
            n.this.getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.inapp_cover_image, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R$id.inapp_cover_image_frame_layout);
        frameLayout.setBackgroundColor(Color.parseColor(this.f2519e.c()));
        ImageView imageView = (ImageView) ((RelativeLayout) frameLayout.findViewById(R$id.cover_image_relative_layout)).findViewById(R$id.cover_image);
        if (this.f2519e.q(this.d) != null) {
            u uVar = this.f2519e;
            if (uVar.p(uVar.q(this.d)) != null) {
                u uVar2 = this.f2519e;
                imageView.setImageBitmap(uVar2.p(uVar2.q(this.d)));
                imageView.setTag(0);
                imageView.setOnClickListener(new com.clevertap.android.sdk.inapp.a.ViewOnClickListenerC0148a());
            }
        }
        CloseImageView closeImageView = (CloseImageView) frameLayout.findViewById(199272);
        closeImageView.setOnClickListener(new a());
        if (this.f2519e.L()) {
            closeImageView.setVisibility(0);
        } else {
            closeImageView.setVisibility(8);
        }
        return viewInflate;
    }
}
