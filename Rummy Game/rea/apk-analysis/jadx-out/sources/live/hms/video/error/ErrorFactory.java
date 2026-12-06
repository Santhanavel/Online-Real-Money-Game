package live.hms.video.error;

import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import kotlin.text.p;
import kotlin.u.d.l;
import live.hms.video.audio.BluetoothErrorType;

/* JADX INFO: compiled from: ErrorFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorFactory {
    public static final ErrorFactory a = new ErrorFactory();

    /* JADX INFO: compiled from: ErrorFactory.kt */
    public enum Action {
        NONE,
        TRACK,
        INIT,
        PUBLISH,
        JOIN,
        PREVIEW,
        SUBSCRIBE,
        DATA_CHANNEL_SEND
    }

    /* JADX INFO: compiled from: ErrorFactory.kt */
    public static final class a {
        public static final a a = new a();

        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException b(a aVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 1) != 0) {
                action = Action.NONE;
            }
            if ((i & 2) != 0) {
                str = "Cannot send message. Peer is null. The sdk must be disconnected from a room.";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return aVar.a(action, str, th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException d(a aVar, Action action, String str, String str2, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = "";
            }
            String str3 = str2;
            if ((i & 8) != 0) {
                th = null;
            }
            Throwable th2 = th;
            if ((i & 16) != 0) {
                map = new HashMap();
            }
            return aVar.c(action, str, str3, th2, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException f(a aVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return aVar.e(action, str, th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException h(a aVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return aVar.g(action, str, th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException j(a aVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return aVar.i(action, str, th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException l(a aVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return aVar.k(action, str, th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException n(a aVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return aVar.m(action, str, th, map);
        }

        public final HMSException a(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(6008, "CannotSendMessage", action.toString(), "Client is not connected", str, th, false, map, 64, null);
        }

        public final HMSException c(Action action, String str, String str2, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "jsonMessage");
            l.e(str2, "description");
            l.e(map, "params");
            return new HMSException(6004, "JsonParsingFailed", action.toString(), p.x("Failed to parse JSON message - {json_message}", "{json_message}", str, false, 4, null), str2, th, false, map, 64, null);
        }

        public final HMSException e(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(6000, "NotConnected", action.toString(), "Client is not connected", str, th, false, map, 64, null);
        }

        public final HMSException g(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(6007, "PeerMetadataMissing", action.toString(), "Peer Metadata Missing", str, th, false, map, 64, null);
        }

        public final HMSException i(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(6006, "RTCTrackMissing", action.toString(), "RTC Track missing", str, th, false, map, 64, null);
        }

        public final HMSException k(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(6005, "TrackMetadataMissing", action.toString(), "Track Metadata Missing", str, th, false, map, 64, null);
        }

        public final HMSException m(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(6002, "Unknown", action.toString(), p.x("Unknown exception: {error_info}", "{error_info}", str, false, 4, null), str, th, false, map, 64, null);
        }
    }

    /* JADX INFO: compiled from: ErrorFactory.kt */
    public static final class b {
        public static final b a = new b();

        private b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException b(b bVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return bVar.a(action, str, th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException d(b bVar, int i, Action action, String str, Throwable th, HashMap map, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                str = "";
            }
            String str2 = str;
            if ((i2 & 8) != 0) {
                th = null;
            }
            Throwable th2 = th;
            if ((i2 & 16) != 0) {
                map = new HashMap();
            }
            return bVar.c(i, action, str2, th2, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException f(b bVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return bVar.e(action, str, th, map);
        }

        public final HMSException a(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(2003, "EndpointUnreachable", action.toString(), "Endpoint is not reachable.", str, th, false, map, 64, null);
        }

        public final HMSException c(int i, Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(i, "HTTPError", action.toString(), "Bad Request", str, th, false, map, 64, null);
        }

        public final HMSException e(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(2004, "InvalidTokenFormat", action.toString(), "Token is not in proper JWT format", str, th, false, map, 64, null);
        }
    }

    /* JADX INFO: compiled from: ErrorFactory.kt */
    public static final class c {
        public static final c a = new c();

        private c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException b(c cVar, Action action, String str, String str2, boolean z, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = "";
            }
            String str3 = str2;
            boolean z2 = (i & 8) != 0 ? false : z;
            if ((i & 16) != 0) {
                th = null;
            }
            Throwable th2 = th;
            if ((i & 32) != 0) {
                map = new HashMap();
            }
            return cVar.a(action, str, str3, z2, th2, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException d(c cVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return cVar.c(action, str, th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException f(c cVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return cVar.e(action, str, th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException h(c cVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return cVar.g(action, str, th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException j(c cVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return cVar.i(action, str, th, map);
        }

        public final HMSException a(Action action, String str, String str2, boolean z, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "deviceInfo");
            l.e(str2, "description");
            l.e(map, "params");
            return new HMSException(3001, "CantAccessCaptureDevice", action.toString(), p.x("[PUBLISH]: No permission to access capture device - {device_type}", "{device_type}", str, false, 4, null), str2, th, z, map);
        }

        public final HMSException c(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(3007, "CodecChangeNotPermitted", action.toString(), "Codec can't be changed mid call.", str, th, false, map, 64, null);
        }

        public final HMSException e(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(3000, "GenericTrack", action.toString(), "[PUBLISH]: Something went wrong", str, th, false, map, 64, null);
        }

        public final HMSException g(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(3006, "InvalidVideoSettings", action.toString(), "Cannot enable simulcast when no video settings are provided", str, th, false, map, 64, null);
        }

        public final HMSException i(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(3005, "NothingToReturn", action.toString(), "There is no media to return. Please select either video or audio or both.", str, th, false, map, 64, null);
        }
    }

    /* JADX INFO: compiled from: ErrorFactory.kt */
    public static final class d {
        public static final d a = new d();

        private d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException b(d dVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return dVar.a(action, str, th, map);
        }

        public final HMSException a(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(1003, "WebSocketConnectionLost", action.toString(), "Network connection lost ", str, th, false, map, 64, null);
        }
    }

    /* JADX INFO: compiled from: ErrorFactory.kt */
    public static final class e {
        public static final e a = new e();

        private e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException b(e eVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return eVar.a(action, str, th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException d(e eVar, Action action, String str, Throwable th, HashMap map, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                th = null;
            }
            if ((i & 8) != 0) {
                map = new HashMap();
            }
            return eVar.c(action, str, th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HMSException f(e eVar, int i, Action action, String str, Throwable th, HashMap map, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                th = null;
            }
            Throwable th2 = th;
            if ((i2 & 16) != 0) {
                map = new HashMap();
            }
            return eVar.e(i, action, str, th2, map);
        }

        public final HMSException a(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(5001, "AlreadyJoined", action.toString(), "[JOIN]: You have already joined this room.", str, th, false, map, 64, null);
        }

        public final HMSException c(Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(5002, "PreviewAlreadyStarted", action.toString(), "[PREVIEW]: Preview has already been started for this room.", "[PREVIEW]: Preview has already been started for this room.", th, false, map);
        }

        public final HMSException e(int i, Action action, String str, Throwable th, HashMap<String, Object> map) {
            l.e(action, PaymentConstants.LogCategory.ACTION);
            l.e(str, "description");
            l.e(map, "params");
            return new HMSException(i, "ServerErrors", action.toString(), p.x('[' + action + "]: {server_error}", "{server_error}", str, false, 4, null), str, th, false, map, 64, null);
        }
    }

    private ErrorFactory() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HMSException b(ErrorFactory errorFactory, BluetoothErrorType bluetoothErrorType, Action action, boolean z, Throwable th, HashMap map, int i, Object obj) {
        if ((i & 2) != 0) {
            action = Action.NONE;
        }
        Action action2 = action;
        boolean z2 = (i & 4) != 0 ? false : z;
        if ((i & 8) != 0) {
            th = null;
        }
        Throwable th2 = th;
        if ((i & 16) != 0) {
            map = new HashMap();
        }
        return errorFactory.a(bluetoothErrorType, action2, z2, th2, map);
    }

    public final HMSException a(BluetoothErrorType bluetoothErrorType, Action action, boolean z, Throwable th, HashMap<String, Object> map) {
        l.e(bluetoothErrorType, "bluetoothErrorType");
        l.e(action, PaymentConstants.LogCategory.ACTION);
        l.e(map, "params");
        return new HMSException(bluetoothErrorType == BluetoothErrorType.NO_BLUETOOTH_CONNECT_PERMISSION ? 3012 : 3013, "Bluetooth Inaccessible", action.toString(), bluetoothErrorType.getDescription(), bluetoothErrorType.getDescription(), th, z, map);
    }
}
