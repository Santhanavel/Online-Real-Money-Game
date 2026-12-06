package com.clevertap.android.sdk.inapp;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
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
import java.util.ArrayList;

/* JADX INFO: compiled from: CTInAppNativeHeaderFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class r extends g {

    /* JADX INFO: compiled from: CTInAppNativeHeaderFragment.java */
    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            r.this.h.onTouchEvent(motionEvent);
            return true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        View viewInflate = layoutInflater.inflate(R$layout.inapp_header, viewGroup, false);
        this.i = viewInflate;
        RelativeLayout relativeLayout = (RelativeLayout) ((FrameLayout) viewInflate.findViewById(R$id.header_frame_layout)).findViewById(R$id.header_relative_layout);
        relativeLayout.setBackgroundColor(Color.parseColor(this.f2519e.c()));
        LinearLayout linearLayout = (LinearLayout) relativeLayout.findViewById(R$id.header_linear_layout_1);
        LinearLayout linearLayout2 = (LinearLayout) relativeLayout.findViewById(R$id.header_linear_layout_2);
        LinearLayout linearLayout3 = (LinearLayout) relativeLayout.findViewById(R$id.header_linear_layout_3);
        Button button = (Button) linearLayout3.findViewById(R$id.header_button_1);
        arrayList.add(button);
        Button button2 = (Button) linearLayout3.findViewById(R$id.header_button_2);
        arrayList.add(button2);
        ImageView imageView = (ImageView) linearLayout.findViewById(R$id.header_icon);
        if (this.f2519e.u().isEmpty()) {
            imageView.setVisibility(8);
        } else {
            u uVar = this.f2519e;
            Bitmap bitmapP = uVar.p(uVar.u().get(0));
            if (bitmapP != null) {
                imageView.setImageBitmap(bitmapP);
            } else {
                imageView.setVisibility(8);
            }
        }
        TextView textView = (TextView) linearLayout2.findViewById(R$id.header_title);
        textView.setText(this.f2519e.A());
        textView.setTextColor(Color.parseColor(this.f2519e.B()));
        TextView textView2 = (TextView) linearLayout2.findViewById(R$id.header_message);
        textView2.setText(this.f2519e.v());
        textView2.setTextColor(Color.parseColor(this.f2519e.w()));
        ArrayList<v> arrayListF = this.f2519e.f();
        if (arrayListF != null && !arrayListF.isEmpty()) {
            for (int i = 0; i < arrayListF.size(); i++) {
                if (i < 2) {
                    p((Button) arrayList.get(i), arrayListF.get(i), i);
                }
            }
        }
        if (this.f2519e.e() == 1) {
            o(button, button2);
        }
        this.i.setOnTouchListener(new a());
        return this.i;
    }
}
