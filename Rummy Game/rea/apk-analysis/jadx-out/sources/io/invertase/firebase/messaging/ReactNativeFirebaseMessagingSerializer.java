package io.invertase.firebase.messaging;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.v0;
import in.juspay.hypersdk.core.PaymentConstants;
import io.invertase.firebase.common.ReactNativeFirebaseEvent;
import io.invertase.firebase.common.SharedUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ReactNativeFirebaseMessagingSerializer {
    private static final String EVENT_MESSAGES_DELETED = "messaging_message_deleted";
    private static final String EVENT_MESSAGE_RECEIVED = "messaging_message_received";
    private static final String EVENT_MESSAGE_SEND_ERROR = "messaging_message_send_error";
    private static final String EVENT_MESSAGE_SENT = "messaging_message_sent";
    private static final String EVENT_NEW_TOKEN = "messaging_token_refresh";
    private static final String EVENT_NOTIFICATION_OPENED = "messaging_notification_opened";
    private static final String KEY_COLLAPSE_KEY = "collapseKey";
    private static final String KEY_DATA = "data";
    private static final String KEY_ERROR = "error";
    private static final String KEY_FROM = "from";
    private static final String KEY_MESSAGE_ID = "messageId";
    private static final String KEY_MESSAGE_TYPE = "messageType";
    private static final String KEY_SENT_TIME = "sentTime";
    private static final String KEY_TO = "to";
    private static final String KEY_TOKEN = "token";
    private static final String KEY_TTL = "ttl";

    public static ReactNativeFirebaseEvent messageSendErrorToEvent(String str, Exception exc) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(KEY_MESSAGE_ID, str);
        writableMapCreateMap.putMap("error", SharedUtils.getExceptionMap(exc));
        return new ReactNativeFirebaseEvent(EVENT_MESSAGE_SEND_ERROR, writableMapCreateMap);
    }

    public static ReactNativeFirebaseEvent messageSentToEvent(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(KEY_MESSAGE_ID, str);
        return new ReactNativeFirebaseEvent(EVENT_MESSAGE_SENT, writableMapCreateMap);
    }

    public static ReactNativeFirebaseEvent messagesDeletedToEvent() {
        return new ReactNativeFirebaseEvent(EVENT_MESSAGES_DELETED, Arguments.createMap());
    }

    public static ReactNativeFirebaseEvent newTokenToTokenEvent(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("token", str);
        return new ReactNativeFirebaseEvent(EVENT_NEW_TOKEN, writableMapCreateMap);
    }

    static v0 remoteMessageFromReadableMap(ReadableMap readableMap) {
        v0.b bVar = new v0.b(readableMap.getString(KEY_TO));
        if (readableMap.hasKey(KEY_TTL)) {
            bVar.g(readableMap.getInt(KEY_TTL));
        }
        if (readableMap.hasKey(KEY_MESSAGE_ID)) {
            bVar.e(readableMap.getString(KEY_MESSAGE_ID));
        }
        if (readableMap.hasKey(KEY_MESSAGE_TYPE)) {
            bVar.f(readableMap.getString(KEY_MESSAGE_TYPE));
        }
        if (readableMap.hasKey(KEY_COLLAPSE_KEY)) {
            bVar.c(readableMap.getString(KEY_COLLAPSE_KEY));
        }
        if (readableMap.hasKey("data")) {
            ReadableMap map = readableMap.getMap("data");
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                bVar.a(strNextKey, map.getString(strNextKey));
            }
        }
        return bVar.b();
    }

    public static ReactNativeFirebaseEvent remoteMessageMapToEvent(WritableMap writableMap, Boolean bool) {
        return new ReactNativeFirebaseEvent(bool.booleanValue() ? EVENT_NOTIFICATION_OPENED : EVENT_MESSAGE_RECEIVED, writableMap);
    }

    static WritableMap remoteMessageNotificationToWritableMap(v0.c cVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        if (cVar.o() != null) {
            writableMapCreateMap.putString("title", cVar.o());
        }
        if (cVar.q() != null) {
            writableMapCreateMap.putString("titleLocKey", cVar.q());
        }
        if (cVar.p() != null) {
            writableMapCreateMap.putArray("titleLocArgs", Arguments.fromJavaArgs(cVar.p()));
        }
        if (cVar.a() != null) {
            writableMapCreateMap.putString("body", cVar.a());
        }
        if (cVar.c() != null) {
            writableMapCreateMap.putString("bodyLocKey", cVar.c());
        }
        if (cVar.b() != null) {
            writableMapCreateMap.putArray("bodyLocArgs", Arguments.fromJavaArgs(cVar.b()));
        }
        if (cVar.d() != null) {
            writableMapCreateMap2.putString("channelId", cVar.d());
        }
        if (cVar.e() != null) {
            writableMapCreateMap2.putString("clickAction", cVar.e());
        }
        if (cVar.f() != null) {
            writableMapCreateMap2.putString("color", cVar.f());
        }
        if (cVar.g() != null) {
            writableMapCreateMap2.putString("smallIcon", cVar.g());
        }
        if (cVar.h() != null) {
            writableMapCreateMap2.putString("imageUrl", cVar.h().toString());
        }
        if (cVar.i() != null) {
            writableMapCreateMap2.putString("link", cVar.i().toString());
        }
        if (cVar.k() != null) {
            writableMapCreateMap2.putInt("count", cVar.k().intValue());
        }
        if (cVar.l() != null) {
            writableMapCreateMap2.putInt("priority", cVar.l().intValue());
        }
        if (cVar.m() != null) {
            writableMapCreateMap2.putString("sound", cVar.m());
        }
        if (cVar.n() != null) {
            writableMapCreateMap2.putString("ticker", cVar.n());
        }
        if (cVar.r() != null) {
            writableMapCreateMap2.putInt("visibility", cVar.r().intValue());
        }
        writableMapCreateMap.putMap(PaymentConstants.SubCategory.LifeCycle.ANDROID, writableMapCreateMap2);
        return writableMapCreateMap;
    }

    public static ReactNativeFirebaseEvent remoteMessageToEvent(v0 v0Var, Boolean bool) {
        return new ReactNativeFirebaseEvent(bool.booleanValue() ? EVENT_NOTIFICATION_OPENED : EVENT_MESSAGE_RECEIVED, remoteMessageToWritableMap(v0Var));
    }

    static WritableMap remoteMessageToWritableMap(v0 v0Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        if (v0Var.G() != null) {
            writableMapCreateMap.putString(KEY_COLLAPSE_KEY, v0Var.G());
        }
        if (v0Var.L() != null) {
            writableMapCreateMap.putString(KEY_FROM, v0Var.L());
        }
        if (v0Var.m0() != null) {
            writableMapCreateMap.putString(KEY_TO, v0Var.m0());
        }
        if (v0Var.T() != null) {
            writableMapCreateMap.putString(KEY_MESSAGE_ID, v0Var.T());
        }
        if (v0Var.a0() != null) {
            writableMapCreateMap.putString(KEY_MESSAGE_TYPE, v0Var.a0());
        }
        if (v0Var.H().size() > 0) {
            for (Map.Entry<String, String> entry : v0Var.H().entrySet()) {
                writableMapCreateMap2.putString(entry.getKey(), entry.getValue());
            }
        }
        writableMapCreateMap.putMap("data", writableMapCreateMap2);
        writableMapCreateMap.putDouble(KEY_TTL, v0Var.y0());
        writableMapCreateMap.putDouble(KEY_SENT_TIME, v0Var.j0());
        if (v0Var.i0() != null) {
            writableMapCreateMap.putMap("notification", remoteMessageNotificationToWritableMap(v0Var.i0()));
        }
        return writableMapCreateMap;
    }
}
