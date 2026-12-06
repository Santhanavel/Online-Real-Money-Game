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

/* JADX INFO: compiled from: CTIconMessageViewHolder.java */
/* JADX INFO: loaded from: classes.dex */
class d extends e {
    private final RelativeLayout J;
    private final Button K;
    private final Button L;
    private final Button M;
    private final LinearLayout N;
    private final ImageView O;
    private final ImageView P;
    private final TextView Q;
    private final TextView R;
    private final TextView S;

    /* JADX INFO: compiled from: CTIconMessageViewHolder.java */
    class a implements Runnable {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: com.clevertap.android.sdk.inbox.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CTIconMessageViewHolder.java */
        class RunnableC0155a implements Runnable {
            final /* synthetic */ h a;

            RunnableC0155a(h hVar) {
                this.a = hVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.O.getVisibility() == 0) {
                    this.a.f(null, a.this.a);
                }
                d.this.O.setVisibility(8);
            }
        }

        a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentActivity activity;
            h hVarS = d.this.S();
            if (hVarS == null || (activity = hVarS.getActivity()) == null) {
                return;
            }
            activity.runOnUiThread(new RunnableC0155a(hVarS));
        }
    }

    d(View view) {
        super(view);
        view.setTag(this);
        this.Q = (TextView) view.findViewById(R$id.messageTitle);
        this.R = (TextView) view.findViewById(R$id.messageText);
        this.y = (ImageView) view.findViewById(R$id.media_image);
        this.P = (ImageView) view.findViewById(R$id.image_icon);
        this.O = (ImageView) view.findViewById(R$id.read_circle);
        this.S = (TextView) view.findViewById(R$id.timestamp);
        this.K = (Button) view.findViewById(R$id.cta_button_1);
        this.L = (Button) view.findViewById(R$id.cta_button_2);
        this.M = (Button) view.findViewById(R$id.cta_button_3);
        this.x = (FrameLayout) view.findViewById(R$id.icon_message_frame_layout);
        this.z = (ImageView) view.findViewById(R$id.square_media_image);
        this.J = (RelativeLayout) view.findViewById(R$id.click_relative_layout);
        this.N = (LinearLayout) view.findViewById(R$id.cta_linear_layout);
        this.B = (FrameLayout) view.findViewById(R$id.icon_progress_frame_layout);
        this.A = (RelativeLayout) view.findViewById(R$id.media_layout);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x02ec  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3, types: [int] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // com.clevertap.android.sdk.inbox.e
    void P(i iVar, h hVar, int i) {
        int i2;
        ?? r8;
        ?? r9;
        int i3;
        int iRound;
        byte b2;
        super.P(iVar, hVar, i);
        h hVarS = S();
        k kVar = iVar.e().get(0);
        this.Q.setText(kVar.p());
        this.Q.setTextColor(Color.parseColor(kVar.q()));
        this.R.setText(kVar.m());
        this.R.setTextColor(Color.parseColor(kVar.n()));
        this.J.setBackgroundColor(Color.parseColor(iVar.a()));
        this.S.setText(O(iVar.d()));
        this.S.setTextColor(Color.parseColor(kVar.q()));
        if (iVar.k()) {
            this.O.setVisibility(8);
        } else {
            this.O.setVisibility(0);
        }
        this.x.setVisibility(8);
        JSONArray jSONArrayJ = kVar.j();
        if (jSONArrayJ != null) {
            this.N.setVisibility(0);
            int length = jSONArrayJ.length();
            try {
                if (length == 1) {
                    JSONObject jSONObject = jSONArrayJ.getJSONObject(0);
                    this.K.setVisibility(0);
                    this.K.setText(kVar.h(jSONObject));
                    this.K.setTextColor(Color.parseColor(kVar.e(jSONObject)));
                    this.K.setBackgroundColor(Color.parseColor(kVar.d(jSONObject)));
                    U(this.K, this.L, this.M);
                    if (hVarS != null) {
                        i iVar2 = iVar;
                        this.K.setOnClickListener(new f(i, iVar2, this.K.getText().toString(), jSONObject, hVarS));
                        r8 = iVar2;
                    }
                } else if (length != 2) {
                    if (length == 3) {
                        JSONObject jSONObject2 = jSONArrayJ.getJSONObject(0);
                        this.K.setVisibility(0);
                        this.K.setText(kVar.h(jSONObject2));
                        this.K.setTextColor(Color.parseColor(kVar.e(jSONObject2)));
                        this.K.setBackgroundColor(Color.parseColor(kVar.d(jSONObject2)));
                        JSONObject jSONObject3 = jSONArrayJ.getJSONObject(1);
                        this.L.setVisibility(0);
                        this.L.setText(kVar.h(jSONObject3));
                        this.L.setTextColor(Color.parseColor(kVar.e(jSONObject3)));
                        this.L.setBackgroundColor(Color.parseColor(kVar.d(jSONObject3)));
                        JSONObject jSONObject4 = jSONArrayJ.getJSONObject(2);
                        this.M.setVisibility(0);
                        this.M.setText(kVar.h(jSONObject4));
                        this.M.setTextColor(Color.parseColor(kVar.e(jSONObject4)));
                        this.M.setBackgroundColor(Color.parseColor(kVar.d(jSONObject4)));
                        r8 = jSONObject3;
                        if (hVarS != null) {
                            this.K.setOnClickListener(new f(i, iVar, this.K.getText().toString(), jSONObject2, hVarS));
                            this.L.setOnClickListener(new f(i, iVar, this.L.getText().toString(), jSONObject3, hVarS));
                            i iVar3 = iVar;
                            this.M.setOnClickListener(new f(i, iVar3, this.M.getText().toString(), jSONObject4, hVarS));
                            r8 = iVar3;
                        }
                    }
                    i2 = 8;
                } else {
                    JSONObject jSONObject5 = jSONArrayJ.getJSONObject(0);
                    this.K.setVisibility(0);
                    this.K.setText(kVar.h(jSONObject5));
                    this.K.setTextColor(Color.parseColor(kVar.e(jSONObject5)));
                    this.K.setBackgroundColor(Color.parseColor(kVar.d(jSONObject5)));
                    JSONObject jSONObject6 = jSONArrayJ.getJSONObject(1);
                    this.L.setVisibility(0);
                    this.L.setText(kVar.h(jSONObject6));
                    this.L.setTextColor(Color.parseColor(kVar.e(jSONObject6)));
                    this.L.setBackgroundColor(Color.parseColor(kVar.d(jSONObject6)));
                    Button button = this.K;
                    Button button2 = this.L;
                    Button button3 = this.M;
                    T(button, button2, button3);
                    r8 = button3;
                    if (hVarS != null) {
                        this.K.setOnClickListener(new f(i, iVar, this.K.getText().toString(), jSONObject5, hVarS));
                        i iVar4 = iVar;
                        this.L.setOnClickListener(new f(i, iVar4, this.L.getText().toString(), jSONObject6, hVarS));
                        r8 = iVar4;
                    }
                }
            } catch (JSONException e2) {
                d0.a("Error parsing CTA JSON - " + e2.getLocalizedMessage());
            }
            i2 = 8;
        } else {
            i2 = 8;
            this.N.setVisibility(8);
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
            try {
                if (b2 == 0) {
                    r9 = 2;
                    r8 = 2;
                    r9 = 2;
                    r9 = 2;
                    r8 = 2;
                    r8 = 2;
                    r9 = 2;
                    r9 = 2;
                    r8 = 2;
                    r8 = 2;
                    r9 = 2;
                    r9 = 2;
                    r8 = 2;
                    r9 = 2;
                    r9 = 2;
                    r9 = 2;
                    r9 = 2;
                    if (kVar.u()) {
                        this.A.setVisibility(0);
                        this.y.setVisibility(0);
                        this.y.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        try {
                            com.bumptech.glide.c.C(this.y.getContext()).mo16load(kVar.l()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_image")).error(j0.q(this.f2550u, "ct_image"))).into(this.y);
                        } catch (NoSuchMethodError unused) {
                            d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                            com.bumptech.glide.c.C(this.y.getContext()).mo16load(kVar.l()).into(this.y);
                        }
                    } else if (kVar.t()) {
                        this.A.setVisibility(0);
                        this.y.setVisibility(0);
                        this.y.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        try {
                            com.bumptech.glide.c.C(this.y.getContext()).asGif().mo7load(kVar.l()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_image")).error(j0.q(this.f2550u, "ct_image"))).into(this.y);
                        } catch (NoSuchMethodError unused2) {
                            d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                            com.bumptech.glide.c.C(this.y.getContext()).asGif().mo7load(kVar.l()).into(this.y);
                        }
                    } else if (kVar.v()) {
                        this.A.setVisibility(0);
                        if (kVar.o().isEmpty()) {
                            this.A.setVisibility(0);
                            this.y.setVisibility(0);
                            this.y.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            int iQ = j0.q(this.f2550u, "ct_video_1");
                            if (iQ != -1) {
                                com.bumptech.glide.c.C(this.y.getContext()).mo14load(Integer.valueOf(iQ)).into(this.y);
                            }
                        } else {
                            this.y.setVisibility(0);
                            this.y.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            try {
                                com.bumptech.glide.c.C(this.y.getContext()).mo16load(kVar.o()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_video_1")).error(j0.q(this.f2550u, "ct_video_1"))).into(this.y);
                            } catch (NoSuchMethodError unused3) {
                                d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                                com.bumptech.glide.c.C(this.y.getContext()).mo16load(kVar.o()).into(this.y);
                            }
                        }
                    } else if (kVar.s()) {
                        this.A.setVisibility(0);
                        this.y.setVisibility(0);
                        this.y.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        this.y.setBackgroundColor(Q());
                        int iQ2 = j0.q(this.f2550u, "ct_audio");
                        if (iQ2 != -1) {
                            com.bumptech.glide.c.C(this.y.getContext()).mo14load(Integer.valueOf(iQ2)).into(this.y);
                        }
                    }
                } else if (b2 != 1) {
                    r9 = 2;
                } else if (kVar.u()) {
                    this.A.setVisibility(0);
                    this.z.setVisibility(0);
                    this.z.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    try {
                        com.bumptech.glide.c.C(this.z.getContext()).mo16load(kVar.l()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_image")).error(j0.q(this.f2550u, "ct_image"))).into(this.z);
                    } catch (NoSuchMethodError unused4) {
                        d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                        com.bumptech.glide.c.C(this.z.getContext()).mo16load(kVar.l()).into(this.z);
                    }
                    r9 = 2;
                } else if (kVar.t()) {
                    this.A.setVisibility(0);
                    this.z.setVisibility(0);
                    this.z.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    try {
                        com.bumptech.glide.c.C(this.z.getContext()).asGif().mo7load(kVar.l()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_image")).error(j0.q(this.f2550u, "ct_image"))).into(this.z);
                    } catch (NoSuchMethodError unused5) {
                        d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                        com.bumptech.glide.c.C(this.z.getContext()).asGif().mo7load(kVar.l()).into(this.z);
                    }
                    r9 = 2;
                } else if (kVar.v()) {
                    this.A.setVisibility(0);
                    if (kVar.o().isEmpty()) {
                        r9 = 2;
                        r9 = 2;
                        this.A.setVisibility(0);
                        this.z.setVisibility(0);
                        if (CTInboxActivity.g == 2) {
                            this.z.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        } else {
                            this.z.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        }
                        this.z.setBackgroundColor(Q());
                        int iQ3 = j0.q(this.f2550u, "ct_video_1");
                        if (iQ3 != -1) {
                            com.bumptech.glide.c.C(this.z.getContext()).mo14load(Integer.valueOf(iQ3)).into(this.z);
                        }
                    } else {
                        this.z.setVisibility(0);
                        r8 = 2;
                        r8 = 2;
                        r9 = 2;
                        r9 = 2;
                        if (CTInboxActivity.g == 2) {
                            this.z.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        } else {
                            this.z.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        }
                        try {
                            d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                            com.bumptech.glide.c.C(this.z.getContext()).mo16load(kVar.o()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_video_1")).error(j0.q(this.f2550u, "ct_video_1"))).into(this.z);
                        } catch (NoSuchMethodError unused6) {
                            com.bumptech.glide.c.C(this.z.getContext()).mo16load(kVar.o()).into(this.z);
                        }
                    }
                } else {
                    r9 = 2;
                    r9 = 2;
                    r9 = 2;
                    if (kVar.s()) {
                        this.A.setVisibility(0);
                        this.z.setVisibility(0);
                        this.z.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        this.z.setBackgroundColor(Q());
                        int iQ4 = j0.q(this.f2550u, "ct_audio");
                        if (iQ4 != -1) {
                            com.bumptech.glide.c.C(this.z.getContext()).mo14load(Integer.valueOf(iQ4)).into(this.z);
                        }
                    }
                }
            } catch (NoClassDefFoundError unused7) {
                d0.a("CleverTap SDK requires Glide dependency. Please refer CleverTap Documentation for more info");
                r9 = r8;
            }
        } catch (NoClassDefFoundError unused8) {
            r8 = 2;
        }
        Resources resources = this.f2550u.getResources();
        if (CTInboxActivity.g == r9) {
            iRound = resources.getDisplayMetrics().heightPixels / r9;
            i3 = resources.getDisplayMetrics().widthPixels / r9;
        } else {
            i3 = resources.getDisplayMetrics().widthPixels;
            iRound = iVar.g().equalsIgnoreCase("l") ? Math.round(i3 * 0.5625f) : i3;
        }
        this.B.setLayoutParams(new RelativeLayout.LayoutParams(i3, iRound));
        new Handler().postDelayed(new a(i), 2000L);
        try {
            if (kVar.c().isEmpty()) {
                this.P.setVisibility(8);
            } else {
                this.P.setVisibility(0);
                try {
                    com.bumptech.glide.c.C(this.P.getContext()).mo16load(kVar.c()).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.f2550u, "ct_image")).error(j0.q(this.f2550u, "ct_image"))).into(this.P);
                } catch (NoSuchMethodError unused9) {
                    d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
                    com.bumptech.glide.c.C(this.P.getContext()).mo16load(kVar.c()).into(this.P);
                }
            }
        } catch (NoClassDefFoundError unused10) {
            d0.a("CleverTap SDK requires Glide dependency. Please refer CleverTap Documentation for more info");
        }
        if (hVarS != null) {
            this.J.setOnClickListener(new f(i, iVar, (String) null, (JSONObject) null, hVarS));
        }
    }
}
