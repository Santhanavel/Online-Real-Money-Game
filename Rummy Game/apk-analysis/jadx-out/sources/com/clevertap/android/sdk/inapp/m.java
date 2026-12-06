package com.clevertap.android.sdk.inapp;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.clevertap.android.sdk.R$id;
import com.clevertap.android.sdk.R$layout;
import com.clevertap.android.sdk.customviews.CloseImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: CTInAppNativeCoverFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends d {

    /* JADX INFO: compiled from: CTInAppNativeCoverFragment.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m.this.g(null);
            m.this.getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        View viewInflate = layoutInflater.inflate(R$layout.inapp_cover, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R$id.inapp_cover_frame_layout);
        RelativeLayout relativeLayout = (RelativeLayout) frameLayout.findViewById(R$id.cover_relative_layout);
        relativeLayout.setBackgroundColor(Color.parseColor(this.f2519e.c()));
        LinearLayout linearLayout = (LinearLayout) relativeLayout.findViewById(R$id.cover_linear_layout);
        Button button = (Button) linearLayout.findViewById(R$id.cover_button1);
        arrayList.add(button);
        Button button2 = (Button) linearLayout.findViewById(R$id.cover_button2);
        arrayList.add(button2);
        ImageView imageView = (ImageView) relativeLayout.findViewById(R$id.backgroundImage);
        if (this.f2519e.q(this.d) != null) {
            u uVar = this.f2519e;
            if (uVar.p(uVar.q(this.d)) != null) {
                u uVar2 = this.f2519e;
                imageView.setImageBitmap(uVar2.p(uVar2.q(this.d)));
                imageView.setTag(0);
                imageView.setOnClickListener(new com.clevertap.android.sdk.inapp.a.ViewOnClickListenerC0148a());
            }
        }
        TextView textView = (TextView) relativeLayout.findViewById(R$id.cover_title);
        textView.setText(this.f2519e.A());
        textView.setTextColor(Color.parseColor(this.f2519e.B()));
        TextView textView2 = (TextView) relativeLayout.findViewById(R$id.cover_message);
        textView2.setText(this.f2519e.v());
        textView2.setTextColor(Color.parseColor(this.f2519e.w()));
        ArrayList<v> arrayListF = this.f2519e.f();
        if (arrayListF.size() == 1) {
            int i = this.d;
            if (i == 2) {
                button.setVisibility(8);
            } else if (i == 1) {
                button.setVisibility(4);
            }
            z(button2, arrayListF.get(0), 0);
        } else if (!arrayListF.isEmpty()) {
            for (int i2 = 0; i2 < arrayListF.size(); i2++) {
                if (i2 < 2) {
                    z((Button) arrayList.get(i2), arrayListF.get(i2), i2);
                }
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
