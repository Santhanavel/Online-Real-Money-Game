package com.reactnativehmssdk;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.u.d.l;
import live.hms.video.error.HMSException;
import live.hms.video.media.settings.HMSVideoTrackSettings;
import live.hms.video.media.tracks.i;
import live.hms.video.media.tracks.k;
import live.hms.video.sdk.models.j;
import live.hms.video.sdk.models.n;
import live.hms.video.sdk.models.p;
import live.hms.video.sdk.models.q;
import live.hms.video.sdk.models.r;
import live.hms.video.sdk.models.s;
import live.hms.video.sdk.models.v;

/* JADX INFO: compiled from: HMSDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final d a = new d();

    private d() {
    }

    private final WritableMap A(live.hms.video.sdk.models.z.b bVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (bVar != null) {
            writableMapCreateMap.putString("name", bVar.a());
            writableMapCreateMap.putMap("permissions", u(bVar.b()));
            writableMapCreateMap.putMap("publishSettings", v(bVar.d()));
            writableMapCreateMap.putMap("subscribeSettings", E(bVar.e()));
            writableMapCreateMap.putInt("priority", bVar.c());
        }
        return writableMapCreateMap;
    }

    private final WritableMap D(live.hms.video.sdk.models.z.e eVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (eVar != null) {
            writableMapCreateMap.putString("degradeGracePeriodSeconds", String.valueOf(eVar.a()));
            writableMapCreateMap.putString("packetLossThreshold", String.valueOf(eVar.b()));
            writableMapCreateMap.putString("recoverGracePeriodSeconds", String.valueOf(eVar.c()));
        }
        return writableMapCreateMap;
    }

    private final WritableMap E(live.hms.video.sdk.models.z.f fVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (fVar != null) {
            writableMapCreateMap.putInt("maxSubsBitRate", fVar.a());
            writableMapCreateMap.putMap("subscribeDegradationParam", D(fVar.b()));
            writableMapCreateMap.putArray("subscribeTo", L(fVar.c()));
        }
        return writableMapCreateMap;
    }

    private final WritableMap G(live.hms.video.sdk.models.z.g gVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (gVar != null && gVar.b() != null) {
            writableMapCreateMap.putInt("bitRate", gVar.a());
            writableMapCreateMap.putInt("frameRate", gVar.c());
            writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, gVar.e());
            writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, gVar.d());
            writableMapCreateMap.putString("codec", gVar.b().name());
        }
        return writableMapCreateMap;
    }

    private final WritableMap H(k kVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (kVar != null) {
            writableMapCreateMap.putString("type", kVar.f().name());
            writableMapCreateMap.putString("trackId", kVar.e());
            writableMapCreateMap.putString("source", kVar.c());
            writableMapCreateMap.putString("trackDescription", kVar.a());
            writableMapCreateMap.putBoolean("isMute", kVar.h());
            writableMapCreateMap.putBoolean("isDegraded", kVar.p());
        }
        return writableMapCreateMap;
    }

    private final WritableMap I(live.hms.video.media.settings.f fVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, fVar.a());
        writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, fVar.b());
        return writableMapCreateMap;
    }

    private final WritableMap J(HMSVideoTrackSettings hMSVideoTrackSettings) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (hMSVideoTrackSettings != null) {
            writableMapCreateMap.putString("codec", hMSVideoTrackSettings.c().name());
            writableMapCreateMap.putInt("maxBitrate", hMSVideoTrackSettings.d());
            writableMapCreateMap.putInt("maxFrameRate", hMSVideoTrackSettings.e());
            writableMapCreateMap.putString("cameraFacing", hMSVideoTrackSettings.b().name());
            writableMapCreateMap.putString("trackDescription", hMSVideoTrackSettings.c().name());
            writableMapCreateMap.putMap("resolution", I(hMSVideoTrackSettings.f()));
        }
        return writableMapCreateMap;
    }

    private final WritableArray L(List<String> list) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        l.d(writableArrayCreateArray, "createArray()");
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                writableArrayCreateArray.pushString(it.next());
            }
        }
        return writableArrayCreateArray;
    }

    private final WritableArray a(live.hms.video.sdk.models.l[] lVarArr) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        l.d(writableArrayCreateArray, "createArray()");
        if (lVarArr != null) {
            Iterator itA = kotlin.u.d.b.a(lVarArr);
            while (itA.hasNext()) {
                writableArrayCreateArray.pushMap(t((live.hms.video.sdk.models.l) itA.next()));
            }
        }
        return writableArrayCreateArray;
    }

    private final WritableArray c(List<i> list) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        l.d(writableArrayCreateArray, "createArray()");
        if (list != null) {
            Iterator<i> it = list.iterator();
            while (it.hasNext()) {
                writableArrayCreateArray.pushMap(F(it.next()));
            }
        }
        return writableArrayCreateArray;
    }

    private final ReadableMap e(live.hms.video.sdk.models.a aVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (aVar != null) {
            writableMapCreateMap.putBoolean("running", aVar.b());
            writableMapCreateMap.putString("startedAt", String.valueOf(aVar.c()));
            writableMapCreateMap.putString("stoppedAt", String.valueOf(aVar.d()));
            writableMapCreateMap.putBoolean("running", aVar.b());
            writableMapCreateMap.putMap("error", d(aVar.a()));
        }
        l.d(writableMapCreateMap, "input");
        return writableMapCreateMap;
    }

    private final ReadableArray f(ArrayList<live.hms.video.sdk.models.f> arrayList) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (arrayList != null) {
            for (live.hms.video.sdk.models.f fVar : arrayList) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("hlsStreamUrl", fVar.a());
                writableMapCreateMap.putString("meetingUrl", fVar.b());
                writableMapCreateMap.putString("metadata", fVar.c());
                writableMapCreateMap.putString("startedAt", String.valueOf(fVar.d()));
                writableArrayCreateArray.pushMap(writableMapCreateMap);
            }
        }
        l.d(writableArrayCreateArray, "variants");
        return writableArrayCreateArray;
    }

    private final ReadableMap g(v vVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (vVar != null) {
            Boolean boolB = vVar.b();
            if (boolB != null) {
                writableMapCreateMap.putBoolean("running", boolB.booleanValue());
            }
            writableMapCreateMap.putString("startedAt", String.valueOf(vVar.c()));
            live.hms.video.sdk.models.g gVarA = vVar.a();
            if (gVarA != null) {
                writableMapCreateMap.putBoolean("singleFilePerLayer", gVarA.a());
            }
            live.hms.video.sdk.models.g gVarA2 = vVar.a();
            if (gVarA2 != null) {
                writableMapCreateMap.putBoolean("videoOnDemand", gVarA2.b());
            }
        }
        l.d(writableMapCreateMap, "input");
        return writableMapCreateMap;
    }

    private final ReadableMap h(live.hms.video.sdk.models.e eVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (eVar != null) {
            writableMapCreateMap.putBoolean("running", eVar.a());
            writableMapCreateMap.putArray("variants", f(eVar.b()));
        }
        l.d(writableMapCreateMap, "input");
        return writableMapCreateMap;
    }

    private final ReadableMap i(r rVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (rVar != null) {
            writableMapCreateMap.putBoolean("running", rVar.b());
            writableMapCreateMap.putString("startedAt", String.valueOf(rVar.c()));
            writableMapCreateMap.putString("stoppedAt", String.valueOf(rVar.d()));
            writableMapCreateMap.putMap("error", d(rVar.a()));
        }
        l.d(writableMapCreateMap, "input");
        return writableMapCreateMap;
    }

    private final ReadableMap j(s sVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (sVar != null) {
            writableMapCreateMap.putBoolean("running", sVar.b());
            writableMapCreateMap.putString("startedAt", String.valueOf(sVar.c()));
            writableMapCreateMap.putMap("error", d(sVar.a()));
        }
        l.d(writableMapCreateMap, "input");
        return writableMapCreateMap;
    }

    private final WritableMap k(live.hms.video.sdk.models.z.a aVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (aVar != null && aVar.b() != null) {
            writableMapCreateMap.putInt("bitRate", aVar.a());
            writableMapCreateMap.putString("codec", aVar.b().name());
        }
        return writableMapCreateMap;
    }

    private final WritableMap l(live.hms.video.media.tracks.a aVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (aVar != null) {
            writableMapCreateMap.putString("type", aVar.f().name());
            writableMapCreateMap.putString("trackId", aVar.e());
            writableMapCreateMap.putString("source", aVar.c());
            writableMapCreateMap.putString("trackDescription", aVar.a());
            writableMapCreateMap.putBoolean("isMute", aVar.h());
        }
        return writableMapCreateMap;
    }

    private final WritableMap m(live.hms.video.media.settings.b bVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (bVar != null) {
            writableMapCreateMap.putInt("maxBitrate", bVar.c());
            writableMapCreateMap.putDouble("volume", bVar.e());
            writableMapCreateMap.putBoolean("useHardwareAcousticEchoCanceler", bVar.d());
            writableMapCreateMap.putString("codec", bVar.b().name());
            writableMapCreateMap.putString("trackDescription", "");
        }
        return writableMapCreateMap;
    }

    private final WritableMap o(live.hms.video.media.tracks.c cVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (cVar != null) {
            writableMapCreateMap.putDouble("volume", cVar.t());
            writableMapCreateMap.putMap("settings", m(cVar.p()));
            writableMapCreateMap.putString("trackId", cVar.e());
            writableMapCreateMap.putString("source", cVar.c());
            writableMapCreateMap.putString("trackDescription", cVar.a());
            writableMapCreateMap.putBoolean("isMute", cVar.h());
            writableMapCreateMap.putString("type", cVar.f().name());
        }
        return writableMapCreateMap;
    }

    private final WritableMap q(live.hms.video.media.tracks.e eVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (eVar != null) {
            writableMapCreateMap.putBoolean("isDegraded", eVar.p());
            writableMapCreateMap.putMap("settings", J(eVar.u()));
            writableMapCreateMap.putString("trackId", eVar.e());
            writableMapCreateMap.putString("source", eVar.c());
            writableMapCreateMap.putString("trackDescription", eVar.a());
            writableMapCreateMap.putBoolean("isMute", eVar.h());
            writableMapCreateMap.putString("type", eVar.f().name());
        }
        return writableMapCreateMap;
    }

    private final WritableMap s(live.hms.video.a.g.j.b bVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (bVar != null) {
            writableMapCreateMap.putInt("downlinkQuality", bVar.a());
        }
        return writableMapCreateMap;
    }

    private final WritableMap u(live.hms.video.sdk.models.z.c cVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (cVar != null) {
            writableMapCreateMap.putBoolean("endRoom", cVar.c());
            writableMapCreateMap.putBoolean("removeOthers", cVar.f());
            writableMapCreateMap.putBoolean("mute", cVar.d());
            writableMapCreateMap.putBoolean("changeRoleForce", cVar.b());
            writableMapCreateMap.putBoolean("unmute", cVar.h());
            writableMapCreateMap.putBoolean("recording", cVar.e());
            writableMapCreateMap.putBoolean("streaming", cVar.g());
            writableMapCreateMap.putBoolean("changeRole", cVar.a());
        }
        return writableMapCreateMap;
    }

    private final WritableMap v(live.hms.video.sdk.models.z.d dVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (dVar != null) {
            writableMapCreateMap.putMap("audio", k(dVar.b()));
            writableMapCreateMap.putMap("video", G(dVar.d()));
            writableMapCreateMap.putMap(PaymentConstants.Event.SCREEN, G(dVar.c()));
            writableMapCreateMap.putMap("videoSimulcastLayers", null);
            writableMapCreateMap.putMap("screenSimulcastLayers", null);
            writableMapCreateMap.putArray("allowed", L(dVar.a()));
        }
        return writableMapCreateMap;
    }

    private final WritableMap w(live.hms.video.media.tracks.f fVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (fVar != null) {
            writableMapCreateMap.putBoolean("isPlaybackAllowed", fVar.r());
            writableMapCreateMap.putString("trackId", fVar.e());
            writableMapCreateMap.putString("source", fVar.c());
            writableMapCreateMap.putString("trackDescription", fVar.a());
            writableMapCreateMap.putBoolean("isMute", fVar.h());
            writableMapCreateMap.putString("type", fVar.f().name());
        }
        return writableMapCreateMap;
    }

    private final WritableMap z(live.hms.video.media.tracks.g gVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (gVar != null) {
            writableMapCreateMap.putBoolean("isDegraded", gVar.p());
            writableMapCreateMap.putBoolean("isPlaybackAllowed", gVar.z());
            writableMapCreateMap.putString("trackId", gVar.e());
            writableMapCreateMap.putString("source", gVar.c());
            writableMapCreateMap.putString("trackDescription", gVar.a());
            writableMapCreateMap.putBoolean("isMute", gVar.h());
            writableMapCreateMap.putString("type", gVar.f().name());
        }
        return writableMapCreateMap;
    }

    public final WritableMap B(p pVar, String str) {
        l.e(pVar, "request");
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (str != null) {
            writableMapCreateMap.putMap("requestedBy", t(pVar.a()));
            writableMapCreateMap.putMap("suggestedRole", A(pVar.b()));
            writableMapCreateMap.putString("id", str);
        }
        return writableMapCreateMap;
    }

    public final WritableMap C(q qVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (qVar != null) {
            writableMapCreateMap.putString("id", qVar.h());
            writableMapCreateMap.putString("sessionId", qVar.k());
            writableMapCreateMap.putString("name", qVar.e());
            writableMapCreateMap.putString("metaData", null);
            writableMapCreateMap.putString("startedAt", String.valueOf(qVar.l()));
            writableMapCreateMap.putMap("browserRecordingState", e(qVar.a()));
            writableMapCreateMap.putMap("rtmpHMSRtmpStreamingState", i(qVar.i()));
            writableMapCreateMap.putMap("serverRecordingState", j(qVar.j()));
            writableMapCreateMap.putMap("hlsStreamingState", h(qVar.c()));
            writableMapCreateMap.putMap("hlsRecordingState", g(qVar.b()));
            writableMapCreateMap.putMap("localPeer", p(qVar.d()));
            writableMapCreateMap.putArray("peers", a(qVar.g()));
            writableMapCreateMap.putInt("peerCount", qVar.f());
        }
        return writableMapCreateMap;
    }

    public final WritableMap F(i iVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (iVar != null) {
            writableMapCreateMap.putString("trackId", iVar.e());
            writableMapCreateMap.putString("source", iVar.c());
            writableMapCreateMap.putString("trackDescription", iVar.a());
            writableMapCreateMap.putBoolean("isMute", iVar.h());
            writableMapCreateMap.putString("type", iVar.f().name());
        }
        return writableMapCreateMap;
    }

    public final WritableMap K(i[] iVarArr) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (iVarArr != null) {
            Iterator itA = kotlin.u.d.b.a(iVarArr);
            while (itA.hasNext()) {
                i iVar = (i) itA.next();
                if (iVar instanceof live.hms.video.media.tracks.e) {
                    writableMapCreateMap.putMap("videoTrack", q((live.hms.video.media.tracks.e) iVar));
                }
                if (iVar instanceof live.hms.video.media.tracks.c) {
                    writableMapCreateMap.putMap("audioTrack", o((live.hms.video.media.tracks.c) iVar));
                }
            }
        }
        return writableMapCreateMap;
    }

    public final WritableArray b(List<live.hms.video.sdk.models.z.b> list) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        l.d(writableArrayCreateArray, "createArray()");
        if (list != null) {
            Iterator<live.hms.video.sdk.models.z.b> it = list.iterator();
            while (it.hasNext()) {
                writableArrayCreateArray.pushMap(A(it.next()));
            }
        }
        return writableArrayCreateArray;
    }

    public final WritableMap d(HMSException hMSException) {
        if (hMSException == null) {
            return null;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        writableMapCreateMap.putInt("code", hMSException.b());
        writableMapCreateMap.putString("localizedDescription", hMSException.getLocalizedMessage());
        writableMapCreateMap.putString("description", hMSException.c());
        writableMapCreateMap.putString("message", hMSException.getMessage());
        writableMapCreateMap.putString("name", hMSException.d());
        writableMapCreateMap.putString(PaymentConstants.LogCategory.ACTION, hMSException.a());
        return writableMapCreateMap;
    }

    public final WritableMap n(live.hms.video.sdk.models.a0.a aVar, String str) {
        l.e(aVar, "request");
        l.e(str, "id");
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        writableMapCreateMap.putMap("requestedBy", t(aVar.b()));
        writableMapCreateMap.putString("trackType", aVar.c().f().name());
        writableMapCreateMap.putBoolean("mute", aVar.a());
        writableMapCreateMap.putString("id", str);
        return writableMapCreateMap;
    }

    public final WritableMap p(live.hms.video.sdk.models.h hVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (hVar != null) {
            writableMapCreateMap.putString("peerID", hVar.i());
            writableMapCreateMap.putString("name", hVar.g());
            writableMapCreateMap.putBoolean("isLocal", hVar.l());
            writableMapCreateMap.putString("customerUserID", hVar.d());
            writableMapCreateMap.putString("metadata", hVar.f());
            writableMapCreateMap.putMap("networkQuality", s(hVar.h()));
            writableMapCreateMap.putMap("audioTrack", l(hVar.b()));
            writableMapCreateMap.putMap("videoTrack", H(hVar.k()));
            writableMapCreateMap.putMap("role", A(hVar.e()));
            writableMapCreateMap.putArray("auxiliaryTracks", c(hVar.c()));
            writableMapCreateMap.putMap("localAudioTrackData", o(hVar.b()));
            writableMapCreateMap.putMap("localVideoTrackData", q(hVar.k()));
        }
        return writableMapCreateMap;
    }

    public final WritableMap r(j jVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (jVar != null) {
            writableMapCreateMap.putMap("recipientPeer", t(jVar.a()));
            writableMapCreateMap.putArray("recipientRoles", b(jVar.b()));
            writableMapCreateMap.putString("recipientType", jVar.c().name());
        }
        return writableMapCreateMap;
    }

    public final WritableMap t(live.hms.video.sdk.models.l lVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (lVar != null) {
            writableMapCreateMap.putString("peerID", lVar.i());
            writableMapCreateMap.putString("name", lVar.g());
            writableMapCreateMap.putBoolean("isLocal", lVar.l());
            writableMapCreateMap.putString("customerUserID", lVar.d());
            writableMapCreateMap.putString("metadata", lVar.f());
            writableMapCreateMap.putMap("networkQuality", s(lVar.h()));
            writableMapCreateMap.putMap("audioTrack", l(lVar.b()));
            writableMapCreateMap.putMap("videoTrack", H(lVar.k()));
            writableMapCreateMap.putMap("role", A(lVar.e()));
            writableMapCreateMap.putArray("auxiliaryTracks", c(lVar.c()));
        }
        return writableMapCreateMap;
    }

    public final WritableMap x(n nVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        if (nVar != null) {
            writableMapCreateMap.putString("peerID", nVar.i());
            writableMapCreateMap.putString("name", nVar.g());
            writableMapCreateMap.putBoolean("isLocal", nVar.l());
            writableMapCreateMap.putString("customerUserID", nVar.d());
            writableMapCreateMap.putString("metadata", nVar.f());
            writableMapCreateMap.putMap("networkQuality", s(nVar.h()));
            writableMapCreateMap.putMap("audioTrack", l(nVar.b()));
            writableMapCreateMap.putMap("videoTrack", H(nVar.k()));
            writableMapCreateMap.putMap("role", A(nVar.e()));
            writableMapCreateMap.putArray("auxiliaryTracks", c(nVar.c()));
            writableMapCreateMap.putMap("remoteAudioTrackData", w(nVar.b()));
            writableMapCreateMap.putMap("remoteVideoTrackData", z(nVar.k()));
        }
        return writableMapCreateMap;
    }

    public final WritableArray y(n[] nVarArr) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        l.d(writableArrayCreateArray, "createArray()");
        if (nVarArr != null) {
            Iterator itA = kotlin.u.d.b.a(nVarArr);
            while (itA.hasNext()) {
                writableArrayCreateArray.pushMap(x((n) itA.next()));
            }
        }
        return writableArrayCreateArray;
    }
}
