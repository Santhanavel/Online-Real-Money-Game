package com.reactnativehmssdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Map;
import kotlin.u.d.l;
import live.hms.video.media.tracks.k;
import live.hms.video.sdk.models.q;
import live.hms.video.utils.n;
import live.hms.video.utils.r;
import org.webrtc.RendererCommon;
import org.webrtc.SurfaceViewRenderer;

/* JADX INFO: compiled from: HMSView.kt */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public final class g extends FrameLayout {
    private SurfaceViewRenderer a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f5154b;
    private boolean c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RendererCommon.ScalingType f5155e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ReactContext reactContext) {
        super(reactContext);
        l.e(reactContext, PaymentConstants.LogCategory.CONTEXT);
        this.a = new SurfaceViewRenderer(reactContext);
        this.d = "12345";
        this.f5155e = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        Object systemService = getContext().getSystemService("layout_inflater");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.LayoutInflater");
        }
        View viewFindViewById = ((LayoutInflater) systemService).inflate(R$layout.hms_view, this).findViewById(R$id.surfaceView);
        l.d(viewFindViewById, "view.findViewById(R.id.surfaceView)");
        SurfaceViewRenderer surfaceViewRenderer = (SurfaceViewRenderer) viewFindViewById;
        this.a = surfaceViewRenderer;
        surfaceViewRenderer.setEnableHardwareScaler(true);
    }

    private final void b() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        writableMapCreateMap.putString("message", "MyMessage");
        Context context = getContext();
        if (context == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        }
        ((RCTEventEmitter) ((ReactContext) context).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "topChange", writableMapCreateMap);
    }

    public final void a(ReadableArray readableArray) {
        e eVar = e.a;
        SurfaceViewRenderer surfaceViewRenderer = this.a;
        String str = this.d;
        Context context = getContext();
        l.d(context, PaymentConstants.LogCategory.CONTEXT);
        eVar.b(surfaceViewRenderer, str, readableArray, context, getId());
    }

    public final void c(String str, String str2, Map<String, f> map, Boolean bool) {
        l.e(map, "hmsCollection");
        if (str != null) {
            this.d = str;
        }
        f fVar = map.get(this.d);
        live.hms.video.e.h hVarR = fVar == null ? null : fVar.r();
        if (str2 == null || hVarR == null) {
            return;
        }
        if (bool != null) {
            this.a.setMirror(bool.booleanValue());
        }
        q qVarN = hVarR.n();
        this.f5154b = qVarN != null ? n.a.f(str2, qVarN) : null;
    }

    public final void d(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == -2001311473) {
                if (str.equals("ASPECT_BALANCED")) {
                    this.a.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_BALANCED);
                    this.f5155e = RendererCommon.ScalingType.SCALE_ASPECT_BALANCED;
                    return;
                }
                return;
            }
            if (iHashCode == -1008134902) {
                if (str.equals("ASPECT_FILL")) {
                    this.a.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FILL);
                    this.f5155e = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
                    return;
                }
                return;
            }
            if (iHashCode == 1214405514 && str.equals("ASPECT_FIT")) {
                this.a.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
                this.f5155e = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
            }
        }
    }

    public final void e(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        this.a.setZOrderMediaOverlay(bool.booleanValue());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.d(r.a.a(), null);
        k kVar = this.f5154b;
        if (kVar != null) {
            kVar.o(this.a);
        }
        if (this.c) {
            return;
        }
        if (this.f5155e != RendererCommon.ScalingType.SCALE_ASPECT_FILL) {
            b();
        }
        this.c = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.f5154b;
        if (kVar != null) {
            kVar.q(this.a);
        }
        this.a.i();
    }
}
