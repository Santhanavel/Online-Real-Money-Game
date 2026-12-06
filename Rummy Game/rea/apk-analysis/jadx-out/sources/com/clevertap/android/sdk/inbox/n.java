package com.clevertap.android.sdk.inbox;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.clevertap.android.sdk.R$id;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.j0;
import com.gameskraft.rummyculture.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTSimpleMessageViewHolder.java */
/* JADX INFO: loaded from: classes.dex */
class n extends e {
    private final Button J;
    private final Button K;
    private final Button L;
    private final TextView M;
    private final ImageView N;
    private final TextView O;
    private final TextView P;

    /* JADX INFO: compiled from: CTSimpleMessageViewHolder.java */
    class a implements Runnable {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: com.clevertap.android.sdk.inbox.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CTSimpleMessageViewHolder.java */
        class RunnableC0156a implements Runnable {
            final /* synthetic */ h a;

            RunnableC0156a(h hVar) {
                this.a = hVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (n.this.N.getVisibility() == 0) {
                    this.a.f(null, a.this.a);
                }
                n.this.N.setVisibility(8);
            }
        }

        a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentActivity activity;
            h hVarS = n.this.S();
            if (hVarS == null || (activity = hVarS.getActivity()) == null) {
                return;
            }
            activity.runOnUiThread(new RunnableC0156a(hVarS));
        }
    }

    n(View view) {
        super(view);
        view.setTag(this);
        this.P = (TextView) view.findViewById(R$id.messageTitle);
        this.M = (TextView) view.findViewById(R$id.messageText);
        this.O = (TextView) view.findViewById(R$id.timestamp);
        this.N = (ImageView) view.findViewById(R$id.read_circle);
        this.J = (Button) view.findViewById(R$id.cta_button_1);
        this.K = (Button) view.findViewById(R$id.cta_button_2);
        this.L = (Button) view.findViewById(R$id.cta_button_3);
        this.y = (ImageView) view.findViewById(R$id.media_image);
        this.C = (RelativeLayout) view.findViewById(R$id.simple_message_relative_layout);
        this.x = (FrameLayout) view.findViewById(R$id.simple_message_frame_layout);
        this.z = (ImageView) view.findViewById(R$id.square_media_image);
        this.D = (RelativeLayout) view.findViewById(R$id.click_relative_layout);
        this.v = (LinearLayout) view.findViewById(R$id.cta_linear_layout);
        this.w = (LinearLayout) view.findViewById(R$id.body_linear_layout);
        this.B = (FrameLayout) view.findViewById(R$id.simple_progress_frame_layout);
        this.A = (RelativeLayout) view.findViewById(R$id.media_layout);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x02d8  */
    @Override // com.clevertap.android.sdk.inbox.e
    void P(i iVar, h hVar, int i) {
        int i2;
        int i3;
        int iRound;
        byte b2;
        super.P(iVar, hVar, i);
        h hVarS = S();
        k kVar = iVar.e().get(0);
        this.P.setText(kVar.p());
        this.P.setTextColor(Color.parseColor(kVar.q()));
        this.M.setText(kVar.m());
        this.M.setTextColor(Color.parseColor(kVar.n()));
        this.w.setBackgroundColor(Color.parseColor(iVar.a()));
        this.O.setText(O(iVar.d()));
        this.O.setTextColor(Color.parseColor(kVar.q()));
        if (iVar.k()) {
            this.N.setVisibility(8);
        } else {
            this.N.setVisibility(0);
        }
        this.x.setVisibility(8);
        JSONArray jSONArrayJ = kVar.j();
        if (jSONArrayJ != null) {
            this.v.setVisibility(0);
            int length = jSONArrayJ.length();
            try {
                if (length == 1) {
                    JSONObject jSONObject = jSONArrayJ.getJSONObject(0);
                    this.J.setVisibility(0);
                    this.J.setText(kVar.h(jSONObject));
                    this.J.setTextColor(Color.parseColor(kVar.e(jSONObject)));
                    this.J.setBackgroundColor(Color.parseColor(kVar.d(jSONObject)));
                    U(this.J, this.K, this.L);
                    if (hVarS != null) {
                        this.J.setOnClickListener(new f(i, iVar, this.J.getText().toString(), jSONObject, hVarS));
                    }
                } else if (length != 2) {
                    if (length == 3) {
                        JSONObject jSONObject2 = jSONArrayJ.getJSONObject(0);
                        this.J.setVisibility(0);
                        this.J.setText(kVar.h(jSONObject2));
                        this.J.setTextColor(Color.parseColor(kVar.e(jSONObject2)));
                        this.J.setBackgroundColor(Color.parseColor(kVar.d(jSONObject2)));
                        JSONObject jSONObject3 = jSONArrayJ.getJSONObject(1);
                        this.K.setVisibility(0);
                        this.K.setText(kVar.h(jSONObject3));
                        this.K.setTextColor(Color.parseColor(kVar.e(jSONObject3)));
                        this.K.setBackgroundColor(Color.parseColor(kVar.d(jSONObject3)));
                        JSONObject jSONObject4 = jSONArrayJ.getJSONObject(2);
                        this.L.setVisibility(0);
                        this.L.setText(kVar.h(jSONObject4));
                        this.L.setTextColor(Color.parseColor(kVar.e(jSONObject4)));
                        this.L.setBackgroundColor(Color.parseColor(kVar.d(jSONObject4)));
                        if (hVarS != null) {
                            this.J.setOnClickListener(new f(i, iVar, this.J.getText().toString(), jSONObject2, hVarS));
                            this.K.setOnClickListener(new f(i, iVar, this.K.getText().toString(), jSONObject3, hVarS));
                            this.L.setOnClickListener(new f(i, iVar, this.L.getText().toString(), jSONObject4, hVarS));
                        }
                    }
                    i2 = 8;
                } else {
                    JSONObject jSONObject5 = jSONArrayJ.getJSONObject(0);
                    this.J.setVisibility(0);
                    this.J.setText(kVar.h(jSONObject5));
                    this.J.setTextColor(Color.parseColor(kVar.e(jSONObject5)));
                    this.J.setBackgroundColor(Color.parseColor(kVar.d(jSONObject5)));
                    JSONObject jSONObject6 = jSONArrayJ.getJSONObject(1);
                    this.K.setVisibility(0);
                    this.K.setText(kVar.h(jSONObject6));
                    this.K.setTextColor(Color.parseColor(kVar.e(jSONObject6)));
                    this.K.setBackgroundColor(Color.parseColor(kVar.d(jSONObject6)));
                    T(this.J, this.K, this.L);
                    if (hVarS != null) {
                        this.J.setOnClickListener(new f(i, iVar, this.J.getText().toString(), jSONObject5, hVarS));
                        this.K.setOnClickListener(new f(i, iVar, this.K.getText().toString(), jSONObject6, hVarS));
                    }
                }
            } catch (JSONException e2) {
                d0.a("Error parsing CTA JSON - " + e2.getLocalizedMessage());
            }
            i2 = 8;
        } else {
            i2 = 8;
            this.v.setVisibility(8);
        }
        this.y.setVisibility(i2);
        this.y.setBackgroundColor(Color.parseColor(iVar.a()));
        this.z.setVisibility(i2);
        this.z.setBackgroundColor(Color.parseColor(iVar.a()));
        this.A.setVisibility(i2);
        this.B.setVisibility(i2);
        try {
            String strG = iVar.g();
            int iHashCode = strG.hashCode();
            if (iHashCode != 108) {
                if (iHashCode == 112 && strG.equals(BuildConfig.SERVICE_USED)) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (strG.equals("l")) {
                b2 = 0;
            } else {
                b2 = -1;
            }
            if (b2 != 0) {
                if (b2 == 1) {
                    if (kVar.u()) {
                        this.A.setVisibility(0);
                        this.z.setVisibility(0);
                        this.z.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        try {
                            com.bumptech.glide.c.C(this.z.getContext()).mo16load(kVar.l()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_image")).error(j0.q(this.f2550u, "ct_image"))).into(this.z);
                        } catch (NoSuchMethodError unused) {
                            d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                            com.bumptech.glide.c.C(this.z.getContext()).mo16load(kVar.l()).into(this.z);
                        }
                    } else if (kVar.t()) {
                        this.A.setVisibility(0);
                        this.z.setVisibility(0);
                        this.z.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        try {
                            com.bumptech.glide.c.C(this.z.getContext()).asGif().mo7load(kVar.l()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_image")).error(j0.q(this.f2550u, "ct_image"))).into(this.z);
                        } catch (NoSuchMethodError unused2) {
                            d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                            com.bumptech.glide.c.C(this.z.getContext()).asGif().mo7load(kVar.l()).into(this.z);
                        }
                    } else if (kVar.v()) {
                        if (kVar.o().isEmpty()) {
                            this.A.setVisibility(0);
                            this.z.setVisibility(0);
                            if (CTInboxActivity.g == 2) {
                                this.z.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            } else {
                                this.z.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            }
                            int iQ = j0.q(this.f2550u, "ct_video_1");
                            if (iQ != -1) {
                                com.bumptech.glide.c.C(this.z.getContext()).mo14load(Integer.valueOf(iQ)).into(this.z);
                            }
                        } else {
                            this.A.setVisibility(0);
                            this.z.setVisibility(0);
                            if (CTInboxActivity.g == 2) {
                                this.z.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            } else {
                                this.z.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            }
                            try {
                                com.bumptech.glide.c.C(this.z.getContext()).mo16load(kVar.o()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_video_1")).error(j0.q(this.f2550u, "ct_video_1"))).into(this.z);
                            } catch (NoSuchMethodError unused3) {
                                d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                                com.bumptech.glide.c.C(this.z.getContext()).mo16load(kVar.o()).into(this.z);
                            }
                        }
                    } else if (kVar.s()) {
                        this.A.setVisibility(0);
                        this.z.setVisibility(0);
                        this.z.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        this.z.setBackgroundColor(Q());
                        int iQ2 = j0.q(this.f2550u, "ct_audio");
                        if (iQ2 != -1) {
                            com.bumptech.glide.c.C(this.z.getContext()).mo14load(Integer.valueOf(iQ2)).into(this.z);
                        }
                    }
                }
            } else if (kVar.u()) {
                this.A.setVisibility(0);
                this.y.setVisibility(0);
                this.y.setScaleType(ImageView.ScaleType.CENTER_CROP);
                try {
                    com.bumptech.glide.c.C(this.y.getContext()).mo16load(kVar.l()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_image")).error(j0.q(this.f2550u, "ct_image"))).into(this.y);
                } catch (NoSuchMethodError unused4) {
                    d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                    com.bumptech.glide.c.C(this.y.getContext()).mo16load(kVar.l()).into(this.y);
                }
            } else if (kVar.t()) {
                this.A.setVisibility(0);
                this.y.setVisibility(0);
                this.y.setScaleType(ImageView.ScaleType.FIT_CENTER);
                try {
                    com.bumptech.glide.c.C(this.y.getContext()).asGif().mo7load(kVar.l()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_image")).error(j0.q(this.f2550u, "ct_image"))).into(this.y);
                } catch (NoSuchMethodError unused5) {
                    d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                    com.bumptech.glide.c.C(this.y.getContext()).asGif().mo7load(kVar.l()).into(this.y);
                }
            } else if (kVar.v()) {
                if (kVar.o().isEmpty()) {
                    this.A.setVisibility(0);
                    this.y.setVisibility(0);
                    this.y.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    int iQ3 = j0.q(this.f2550u, "ct_video_1");
                    if (iQ3 != -1) {
                        com.bumptech.glide.c.C(this.y.getContext()).mo14load(Integer.valueOf(iQ3)).into(this.y);
                    }
                } else {
                    this.A.setVisibility(0);
                    this.y.setVisibility(0);
                    this.y.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    try {
                        com.bumptech.glide.c.C(this.y.getContext()).mo16load(kVar.o()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_video_1")).error(j0.q(this.f2550u, "ct_video_1"))).into(this.y);
                    } catch (NoSuchMethodError unused6) {
                        d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                        com.bumptech.glide.c.C(this.y.getContext()).mo16load(kVar.o()).into(this.y);
                    }
                }
            } else if (kVar.s()) {
                this.A.setVisibility(0);
                this.y.setVisibility(0);
                this.y.setScaleType(ImageView.ScaleType.CENTER_CROP);
                this.y.setBackgroundColor(Q());
                int iQ4 = j0.q(this.f2550u, "ct_audio");
                if (iQ4 != -1) {
                    com.bumptech.glide.c.C(this.y.getContext()).mo14load(Integer.valueOf(iQ4)).into(this.y);
                }
            }
        } catch (NoClassDefFoundError unused7) {
            d0.a("CleverTap SDK requires Glide dependency. Please refer CleverTap Documentation for more info");
        }
        Resources resources = this.f2550u.getResources();
        if (CTInboxActivity.g == 2) {
            iRound = resources.getDisplayMetrics().heightPixels / 2;
            i3 = resources.getDisplayMetrics().widthPixels / 2;
        } else {
            i3 = resources.getDisplayMetrics().widthPixels;
            iRound = iVar.g().equalsIgnoreCase("l") ? Math.round(i3 * 0.5625f) : i3;
        }
        this.B.setLayoutParams(new RelativeLayout.LayoutParams(i3, iRound));
        new Handler().postDelayed(new a(i), 2000L);
        if (hVarS != null) {
            this.D.setOnClickListener(new f(i, iVar, (String) null, (JSONObject) null, hVarS));
        }
    }
}
