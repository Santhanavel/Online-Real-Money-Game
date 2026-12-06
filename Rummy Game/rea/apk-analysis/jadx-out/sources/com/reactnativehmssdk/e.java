package com.reactnativehmssdk;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import android.view.PixelCopy;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.w;
import kotlin.k;
import kotlin.u.d.l;
import live.hms.video.error.HMSException;
import live.hms.video.media.codec.HMSAudioCodec;
import live.hms.video.media.codec.HMSVideoCodec;
import live.hms.video.media.settings.HMSVideoTrackSettings;
import live.hms.video.media.tracks.i;
import live.hms.video.sdk.models.q;
import live.hms.video.utils.n;
import org.webrtc.SurfaceViewRenderer;

/* JADX INFO: compiled from: HMSHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final e a = new e();

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Bitmap bitmap, WritableMap writableMap, ReactContext reactContext, int i, String str, int i2) {
        l.e(bitmap, "$bitmap");
        l.e(reactContext, "$reactContext");
        l.e(str, "$sdkId");
        if (i2 != 0) {
            Log.e("captureSurfaceView", l.l("copyResult: ", Integer.valueOf(i2)));
            f fVar = HMSManager.Companion.a().get(str);
            if (fVar != null) {
                fVar.l(new HMSException(103, String.valueOf(i2), String.valueOf(i2), String.valueOf(i2), String.valueOf(i2), null, false, null, 224, null));
            }
            writableMap.putString("error", String.valueOf(i2));
            ((RCTEventEmitter) reactContext.getJSModule(RCTEventEmitter.class)).receiveEvent(i, "captureFrame", writableMap);
            return;
        }
        Log.d("captureSurfaceView", l.l("bitmap: ", bitmap));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        l.d(strEncodeToString, "encodeToString(byteArray, Base64.DEFAULT)");
        Log.d("captureSurfaceView", l.l("Base64: ", strEncodeToString));
        writableMap.putString("result", strEncodeToString);
        ((RCTEventEmitter) reactContext.getJSModule(RCTEventEmitter.class)).receiveEvent(i, "captureFrame", writableMap);
    }

    private final HMSAudioCodec d(String str) {
        return l.a(str, "opus") ? HMSAudioCodec.OPUS : HMSAudioCodec.OPUS;
    }

    private final live.hms.video.media.settings.b e(ReadableMap readableMap, boolean z) {
        live.hms.video.media.settings.b.a aVar = new live.hms.video.media.settings.b.a();
        aVar.d(z);
        if (readableMap != null) {
            int i = readableMap.getInt("maxBitrate");
            HMSAudioCodec hMSAudioCodecD = d(readableMap.getString("codec"));
            aVar.c(i);
            aVar.b(hMSAudioCodecD);
        }
        return aVar.a();
    }

    private final HMSVideoTrackSettings.CameraFacing f(String str) {
        if (l.a(str, "FRONT")) {
            return HMSVideoTrackSettings.CameraFacing.FRONT;
        }
        return l.a(str, "BACK") ? HMSVideoTrackSettings.CameraFacing.BACK : HMSVideoTrackSettings.CameraFacing.FRONT;
    }

    private final live.hms.video.sdk.models.d g(HashMap<String, String> map) {
        live.hms.video.sdk.models.d dVar = new live.hms.video.sdk.models.d("", "");
        if (map == null) {
            return dVar;
        }
        String str = map.get("meetingUrl");
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String str2 = str;
        String str3 = map.get("metadata");
        if (str3 != null) {
            return new live.hms.video.sdk.models.d(str2, str3);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final HMSVideoCodec v(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case 85182:
                    if (str.equals("VP8")) {
                        return HMSVideoCodec.VP8;
                    }
                    break;
                case 85183:
                    if (str.equals("VP9")) {
                        return HMSVideoCodec.VP9;
                    }
                    break;
                case 2194728:
                    if (str.equals("H264")) {
                        return HMSVideoCodec.H264;
                    }
                    break;
            }
        }
        return HMSVideoCodec.H264;
    }

    private final live.hms.video.media.settings.f w(ReadableMap readableMap) {
        Double dValueOf = readableMap == null ? null : Double.valueOf(readableMap.getDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH));
        Double dValueOf2 = readableMap == null ? null : Double.valueOf(readableMap.getDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT));
        if (dValueOf == null || dValueOf2 == null) {
            return null;
        }
        return new live.hms.video.media.settings.f((int) dValueOf.doubleValue(), (int) dValueOf2.doubleValue());
    }

    private final HMSVideoTrackSettings x(ReadableMap readableMap) {
        HMSVideoTrackSettings.a aVar = new HMSVideoTrackSettings.a();
        if (readableMap != null) {
            HMSVideoCodec hMSVideoCodecV = v(readableMap.getString("codec"));
            live.hms.video.media.settings.f fVarW = w(readableMap.getMap("resolution"));
            int i = readableMap.getInt("maxBitrate");
            int i2 = readableMap.getInt("maxFrameRate");
            HMSVideoTrackSettings.CameraFacing cameraFacingF = f(readableMap.getString("cameraFacing"));
            aVar.c(hMSVideoCodecV);
            aVar.b(cameraFacingF);
            if (fVarW != null) {
                aVar.f(fVarW);
            }
            aVar.d(i);
            aVar.e(i2);
        }
        return aVar.a();
    }

    public final boolean a(ReadableMap readableMap, k<String, String>[] kVarArr) {
        l.e(kVarArr, "requiredKeys");
        if (readableMap == null) {
            return false;
        }
        int length = kVarArr.length;
        int i = 0;
        while (i < length) {
            k<String, String> kVar = kVarArr[i];
            i++;
            String strA = kVar.a();
            String strB = kVar.b();
            if (readableMap.hasKey(strA)) {
                int iHashCode = strB.hashCode();
                if (iHashCode != -1808118735) {
                    if (iHashCode != 77116) {
                        if (iHashCode == 63537721 && strB.equals("Array") && readableMap.getArray(strA) == null) {
                            return false;
                        }
                    } else if (strB.equals("Map") && readableMap.getMap(strA) == null) {
                        return false;
                    }
                } else if (strB.equals("String") && readableMap.getString(strA) == null) {
                }
            }
            return false;
        }
        return true;
    }

    public final void b(SurfaceViewRenderer surfaceViewRenderer, final String str, ReadableArray readableArray, Context context, final int i) {
        l.e(surfaceViewRenderer, "surfaceView");
        l.e(str, "sdkId");
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        final WritableMap writableMapCreateMap = Arguments.createMap();
        if (readableArray != null) {
            writableMapCreateMap.putInt("requestId", readableArray.getInt(0));
        } else {
            writableMapCreateMap.putInt("requestId", -1);
        }
        final ReactContext reactContext = (ReactContext) context;
        try {
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(surfaceViewRenderer.getWidth(), surfaceViewRenderer.getHeight(), Bitmap.Config.ARGB_8888);
            l.d(bitmapCreateBitmap, "createBitmap(surfaceView… Bitmap.Config.ARGB_8888)");
            PixelCopy.request(surfaceViewRenderer, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.reactnativehmssdk.a
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i2) {
                    e.c(bitmapCreateBitmap, writableMapCreateMap, reactContext, i, str, i2);
                }
            }, new Handler());
        } catch (Exception e2) {
            Log.e("captureSurfaceView", l.l("error: ", e2));
            f fVar = HMSManager.Companion.a().get(str);
            if (fVar != null) {
                fVar.l((HMSException) e2);
            }
            writableMapCreateMap.putString("error", e2.getMessage());
            ((RCTEventEmitter) reactContext.getJSModule(RCTEventEmitter.class)).receiveEvent(i, "captureFrame", writableMapCreateMap);
        }
    }

    public final List<live.hms.video.sdk.models.d> h(ArrayList<HashMap<String, String>> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator<HashMap<String, String>> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(g(it.next()));
            }
        }
        return arrayList2;
    }

    public final live.hms.video.sdk.models.g i(ReadableMap readableMap) {
        ReadableMap map;
        l.e(readableMap, Labels.Device.DATA);
        if (!a(readableMap, new k[]{new k<>("hlsRecordingConfig", "Map")}) || (map = readableMap.getMap("hlsRecordingConfig")) == null) {
            return null;
        }
        return new live.hms.video.sdk.models.g(a(map, new k[]{new k<>("singleFilePerLayer", "Boolean")}) ? map.getBoolean("singleFilePerLayer") : false, a(map, new k[]{new k<>("videoOnDemand", "Boolean")}) ? map.getBoolean("videoOnDemand") : false);
    }

    public final f j(ReadableMap readableMap, Map<String, f> map) {
        l.e(readableMap, "credentials");
        l.e(map, "hmsCollection");
        String string = readableMap.getString("id");
        if (string != null) {
            return map.get(string);
        }
        return null;
    }

    public final live.hms.video.sdk.models.b k(ReadableMap readableMap) {
        l.e(readableMap, "credentials");
        String string = readableMap.getString("username");
        if (string == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String string2 = readableMap.getString("authToken");
        if (string2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        live.hms.video.sdk.models.b bVar = new live.hms.video.sdk.models.b(string, string2, null, false, null, 28, null);
        if (a(readableMap, new k[]{new k<>("endpoint", "String"), new k<>("metadata", "String"), new k<>("captureNetworkQualityInPreview", "Boolean")})) {
            String string3 = readableMap.getString("username");
            if (string3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string4 = readableMap.getString("authToken");
            if (string4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string5 = readableMap.getString("endpoint");
            if (string5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string6 = readableMap.getString("metadata");
            if (string6 != null) {
                return new live.hms.video.sdk.models.b(string3, string4, string6, readableMap.getBoolean("captureNetworkQualityInPreview"), string5);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (a(readableMap, new k[]{new k<>("endpoint", "String"), new k<>("metadata", "String")})) {
            String string7 = readableMap.getString("username");
            if (string7 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string8 = readableMap.getString("authToken");
            if (string8 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string9 = readableMap.getString("endpoint");
            if (string9 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string10 = readableMap.getString("metadata");
            if (string10 != null) {
                return new live.hms.video.sdk.models.b(string7, string8, string10, false, string9, 8, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (a(readableMap, new k[]{new k<>("endpoint", "String"), new k<>("captureNetworkQualityInPreview", "Boolean")})) {
            String string11 = readableMap.getString("username");
            if (string11 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string12 = readableMap.getString("authToken");
            if (string12 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string13 = readableMap.getString("endpoint");
            if (string13 != null) {
                return new live.hms.video.sdk.models.b(string11, string12, null, readableMap.getBoolean("captureNetworkQualityInPreview"), string13, 4, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (a(readableMap, new k[]{new k<>("metadata", "String"), new k<>("captureNetworkQualityInPreview", "Boolean")})) {
            String string14 = readableMap.getString("username");
            if (string14 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string15 = readableMap.getString("authToken");
            if (string15 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string16 = readableMap.getString("metadata");
            if (string16 != null) {
                return new live.hms.video.sdk.models.b(string14, string15, string16, readableMap.getBoolean("captureNetworkQualityInPreview"), null, 16, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (a(readableMap, new k[]{new k<>("endpoint", "String")})) {
            String string17 = readableMap.getString("username");
            if (string17 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string18 = readableMap.getString("authToken");
            if (string18 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string19 = readableMap.getString("endpoint");
            if (string19 != null) {
                return new live.hms.video.sdk.models.b(string17, string18, null, false, string19, 12, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (!a(readableMap, new k[]{new k<>("metadata", "String")})) {
            if (!a(readableMap, new k[]{new k<>("captureNetworkQualityInPreview", "Boolean")})) {
                return bVar;
            }
            String string20 = readableMap.getString("username");
            if (string20 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String string21 = readableMap.getString("authToken");
            if (string21 != null) {
                return new live.hms.video.sdk.models.b(string20, string21, null, readableMap.getBoolean("captureNetworkQualityInPreview"), null, 20, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String string22 = readableMap.getString("username");
        if (string22 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String string23 = readableMap.getString("authToken");
        if (string23 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String string24 = readableMap.getString("metadata");
        if (string24 != null) {
            return new live.hms.video.sdk.models.b(string22, string23, string24, false, null, 24, null);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    public final live.hms.video.sdk.models.l l(String str, q qVar) {
        if (str == null || qVar == null) {
            return null;
        }
        return n.a.d(str, qVar);
    }

    public final live.hms.video.media.tracks.f m(String str, q qVar) {
        if (str == null || qVar == null) {
            return null;
        }
        live.hms.video.media.tracks.a aVarC = n.a.c(str, qVar);
        if (aVarC instanceof live.hms.video.media.tracks.f) {
            return (live.hms.video.media.tracks.f) aVarC;
        }
        return null;
    }

    public final live.hms.video.sdk.models.n n(String str, q qVar) {
        if (str == null || qVar == null) {
            return null;
        }
        live.hms.video.sdk.models.l lVarD = n.a.d(str, qVar);
        if (lVarD instanceof live.hms.video.sdk.models.n) {
            return (live.hms.video.sdk.models.n) lVarD;
        }
        return null;
    }

    public final live.hms.video.media.tracks.g o(String str, q qVar) {
        if (str == null || qVar == null) {
            return null;
        }
        live.hms.video.media.tracks.k kVarF = n.a.f(str, qVar);
        if (kVarF instanceof live.hms.video.media.tracks.g) {
            return (live.hms.video.media.tracks.g) kVarF;
        }
        return null;
    }

    public final live.hms.video.sdk.models.z.b p(String str, List<live.hms.video.sdk.models.z.b> list) {
        if (str == null || list == null) {
            return null;
        }
        for (live.hms.video.sdk.models.z.b bVar : list) {
            if (l.a(str, bVar.a())) {
                return bVar;
            }
        }
        return null;
    }

    public final List<live.hms.video.sdk.models.z.b> q(ArrayList<String> arrayList, List<live.hms.video.sdk.models.z.b> list) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && list != null) {
            for (live.hms.video.sdk.models.z.b bVar : list) {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (l.a(it.next(), bVar.a())) {
                        arrayList2.add(bVar);
                    }
                }
            }
        }
        return w.a0(arrayList2);
    }

    public final List<String> r(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        if (readableArray != null) {
            for (Object obj : readableArray.toArrayList()) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                arrayList.add((String) obj);
            }
        }
        return arrayList;
    }

    public final i s(String str, q qVar) {
        if (str == null || qVar == null) {
            return null;
        }
        return n.a.e(str, qVar);
    }

    public final live.hms.video.media.settings.e t(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        boolean z = a(readableMap, new k[]{new k<>("useHardwareEchoCancellation", "Boolean")}) ? readableMap.getBoolean("useHardwareEchoCancellation") : false;
        ReadableMap map = a(readableMap, new k[]{new k<>("video", "Map")}) ? readableMap.getMap("video") : null;
        ReadableMap map2 = a(readableMap, new k[]{new k<>("audio", "Map")}) ? readableMap.getMap("audio") : null;
        if (map == null && map2 == null && !z) {
            return null;
        }
        HMSVideoTrackSettings hMSVideoTrackSettingsX = x(map);
        live.hms.video.media.settings.b bVarE = e(map2, z);
        live.hms.video.media.settings.e.a aVar = new live.hms.video.media.settings.e.a();
        aVar.a(bVarE);
        aVar.c(hMSVideoTrackSettingsX);
        return aVar.b();
    }

    public final String u(ReadableMap readableMap, k<String, String>[] kVarArr) {
        l.e(kVarArr, "requiredKeys");
        if (readableMap == null) {
            return "Object_Is_Null";
        }
        int i = 0;
        int length = kVarArr.length;
        while (i < length) {
            k<String, String> kVar = kVarArr[i];
            i++;
            String strA = kVar.a();
            String strB = kVar.b();
            if (!readableMap.hasKey(strA)) {
                return l.l(strA, "_Is_Required");
            }
            int iHashCode = strB.hashCode();
            if (iHashCode != -1808118735) {
                if (iHashCode != 77116) {
                    if (iHashCode == 63537721 && strB.equals("Array") && readableMap.getArray(strA) == null) {
                        return l.l(strA, "_Is_Null");
                    }
                } else if (strB.equals("Map") && readableMap.getMap(strA) == null) {
                    return l.l(strA, "_Is_Null");
                }
            } else if (strB.equals("String") && readableMap.getString(strA) == null) {
                return l.l(strA, "_Is_Null");
            }
        }
        return null;
    }
}
