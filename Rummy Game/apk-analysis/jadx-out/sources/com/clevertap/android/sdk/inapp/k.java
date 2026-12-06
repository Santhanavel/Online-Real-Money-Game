package com.clevertap.android.sdk.inapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.clevertap.android.sdk.R$id;
import com.clevertap.android.sdk.R$layout;

/* JADX INFO: compiled from: CTInAppHtmlHeaderFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends f {
    @Override // com.clevertap.android.sdk.inapp.f
    ViewGroup q(View view) {
        return (ViewGroup) view.findViewById(R$id.inapp_html_header_frame_layout);
    }

    @Override // com.clevertap.android.sdk.inapp.f
    View r(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R$layout.inapp_html_header, viewGroup, false);
    }
}
