package com.facebook.react.modules.websocket;

import com.facebook.fbreact.specs.NativeWebSocketModuleSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.network.c;
import com.xiaomi.mipush.sdk.Constants;
import f2.i;
import in.juspay.hypersdk.core.Labels;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.j0;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(hasConstants = false, name = "WebSocketModule")
public final class WebSocketModule extends NativeWebSocketModuleSpec {
    public static final String NAME = "WebSocketModule";
    public static final String TAG = "WebSocketModule";
    private final Map<Integer, b> mContentHandlers;
    private c mCookieHandler;
    private final Map<Integer, i0> mWebSocketConnections;

    class a extends j0 {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // okhttp3.j0
        public void A(i0 i0Var, f0 f0Var) {
            WebSocketModule.this.mWebSocketConnections.put(Integer.valueOf(this.a), i0Var);
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("id", this.a);
            writableMapCreateMap.putString("protocol", f0Var.s("Sec-WebSocket-Protocol", ""));
            WebSocketModule.this.sendEvent("websocketOpen", writableMapCreateMap);
        }

        @Override // okhttp3.j0
        public void v(i0 i0Var, int i, String str) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("id", this.a);
            writableMapCreateMap.putInt("code", i);
            writableMapCreateMap.putString("reason", str);
            WebSocketModule.this.sendEvent("websocketClosed", writableMapCreateMap);
        }

        @Override // okhttp3.j0
        public void w(i0 i0Var, int i, String str) {
            i0Var.f(i, str);
        }

        @Override // okhttp3.j0
        public void x(i0 i0Var, Throwable th, f0 f0Var) {
            WebSocketModule.this.notifyWebSocketFailed(this.a, th.getMessage());
        }

        @Override // okhttp3.j0
        public void y(i0 i0Var, String str) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("id", this.a);
            writableMapCreateMap.putString("type", "text");
            b bVar = (b) WebSocketModule.this.mContentHandlers.get(Integer.valueOf(this.a));
            if (bVar != null) {
                bVar.b(str, writableMapCreateMap);
            } else {
                writableMapCreateMap.putString(Labels.Device.DATA, str);
            }
            WebSocketModule.this.sendEvent("websocketMessage", writableMapCreateMap);
        }

        @Override // okhttp3.j0
        public void z(i0 i0Var, i iVar) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("id", this.a);
            writableMapCreateMap.putString("type", "binary");
            b bVar = (b) WebSocketModule.this.mContentHandlers.get(Integer.valueOf(this.a));
            if (bVar != null) {
                bVar.a(iVar, writableMapCreateMap);
            } else {
                writableMapCreateMap.putString(Labels.Device.DATA, iVar.a());
            }
            WebSocketModule.this.sendEvent("websocketMessage", writableMapCreateMap);
        }
    }

    public interface b {
        void a(i iVar, WritableMap writableMap);

        void b(String str, WritableMap writableMap);
    }

    public WebSocketModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mWebSocketConnections = new ConcurrentHashMap();
        this.mContentHandlers = new ConcurrentHashMap();
        this.mCookieHandler = new c(reactApplicationContext);
    }

    private String getCookie(String str) {
        try {
            List<String> list = this.mCookieHandler.get(new URI(getDefaultOrigin(str)), new HashMap()).get("Cookie");
            if (list != null && !list.isEmpty()) {
                return list.get(0);
            }
            return null;
        } catch (IOException | URISyntaxException unused) {
            throw new IllegalArgumentException("Unable to get cookie from " + str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    private static String getDefaultOrigin(String str) {
        byte b2;
        try {
            String str2 = "";
            URI uri = new URI(str);
            String scheme = uri.getScheme();
            int iHashCode = scheme.hashCode();
            if (iHashCode != 3804) {
                if (iHashCode != 118039) {
                    if (iHashCode != 3213448) {
                        if (iHashCode == 99617003 && scheme.equals("https")) {
                            b2 = 3;
                        } else {
                            b2 = -1;
                        }
                    } else if (scheme.equals("http")) {
                        b2 = 2;
                    } else {
                        b2 = -1;
                    }
                } else if (scheme.equals("wss")) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
            } else if (scheme.equals("ws")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
            if (b2 == 0) {
                str2 = "https";
            } else if (b2 == 1) {
                str2 = "http";
            } else if (b2 == 2 || b2 == 3) {
                str2 = "" + uri.getScheme();
            }
            return uri.getPort() != -1 ? String.format("%s://%s:%s", str2, uri.getHost(), Integer.valueOf(uri.getPort())) : String.format("%s://%s", str2, uri.getHost());
        } catch (URISyntaxException unused) {
            throw new IllegalArgumentException("Unable to set " + str + " as default origin header");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyWebSocketFailed(int i, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i);
        writableMapCreateMap.putString("message", str);
        sendEvent("websocketFailed", writableMapCreateMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(String str, WritableMap writableMap) {
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        if (reactApplicationContextIfActiveOrWarn != null) {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContextIfActiveOrWarn.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void addListener(String str) {
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void close(double d, String str, double d3) {
        int i = (int) d3;
        i0 i0Var = this.mWebSocketConnections.get(Integer.valueOf(i));
        if (i0Var == null) {
            return;
        }
        try {
            i0Var.f((int) d, str);
            this.mWebSocketConnections.remove(Integer.valueOf(i));
            this.mContentHandlers.remove(Integer.valueOf(i));
        } catch (Exception e2) {
            p1.b.d.d.a.j("ReactNative", "Could not close WebSocket connection for id " + i, e2);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void connect(String str, ReadableArray readableArray, ReadableMap readableMap, double d) {
        boolean z;
        int i = (int) d;
        c0.a aVar = new c0.a();
        aVar.e(10L, TimeUnit.SECONDS);
        aVar.X(10L, TimeUnit.SECONDS);
        aVar.T(0L, TimeUnit.MINUTES);
        c0 c0VarC = aVar.c();
        d0.a aVar2 = new d0.a();
        aVar2.k(Integer.valueOf(i));
        aVar2.l(str);
        String cookie = getCookie(str);
        if (cookie != null) {
            aVar2.a("Cookie", cookie);
        }
        if (readableMap != null && readableMap.hasKey("headers") && readableMap.getType("headers").equals(ReadableType.Map)) {
            ReadableMap map = readableMap.getMap("headers");
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            z = false;
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                if (ReadableType.String.equals(map.getType(strNextKey))) {
                    if (strNextKey.equalsIgnoreCase("origin")) {
                        z = true;
                    }
                    aVar2.a(strNextKey, map.getString(strNextKey));
                } else {
                    p1.b.d.d.a.F("ReactNative", "Ignoring: requested " + strNextKey + ", value not a string");
                }
            }
        } else {
            z = false;
        }
        if (!z) {
            aVar2.a("origin", getDefaultOrigin(str));
        }
        if (readableArray != null && readableArray.size() > 0) {
            StringBuilder sb = new StringBuilder("");
            for (int i2 = 0; i2 < readableArray.size(); i2++) {
                String strTrim = readableArray.getString(i2).trim();
                if (!strTrim.isEmpty() && !strTrim.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    sb.append(strTrim);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            if (sb.length() > 0) {
                sb.replace(sb.length() - 1, sb.length(), "");
                aVar2.a("Sec-WebSocket-Protocol", sb.toString());
            }
        }
        c0VarC.z(aVar2.b(), new a(i));
        c0VarC.n().d().shutdown();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "WebSocketModule";
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void ping(double d) {
        int i = (int) d;
        i0 i0Var = this.mWebSocketConnections.get(Integer.valueOf(i));
        if (i0Var != null) {
            try {
                i0Var.a(i.d);
                return;
            } catch (Exception e2) {
                notifyWebSocketFailed(i, e2.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i);
        writableMapCreateMap.putString("message", "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("id", i);
        writableMapCreateMap2.putInt("code", 0);
        writableMapCreateMap2.putString("reason", "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.mWebSocketConnections.remove(Integer.valueOf(i));
        this.mContentHandlers.remove(Integer.valueOf(i));
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void removeListeners(double d) {
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void send(String str, double d) {
        int i = (int) d;
        i0 i0Var = this.mWebSocketConnections.get(Integer.valueOf(i));
        if (i0Var != null) {
            try {
                i0Var.b(str);
                return;
            } catch (Exception e2) {
                notifyWebSocketFailed(i, e2.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i);
        writableMapCreateMap.putString("message", "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("id", i);
        writableMapCreateMap2.putInt("code", 0);
        writableMapCreateMap2.putString("reason", "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.mWebSocketConnections.remove(Integer.valueOf(i));
        this.mContentHandlers.remove(Integer.valueOf(i));
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void sendBinary(String str, double d) {
        int i = (int) d;
        i0 i0Var = this.mWebSocketConnections.get(Integer.valueOf(i));
        if (i0Var != null) {
            try {
                i0Var.a(i.c(str));
                return;
            } catch (Exception e2) {
                notifyWebSocketFailed(i, e2.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i);
        writableMapCreateMap.putString("message", "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("id", i);
        writableMapCreateMap2.putInt("code", 0);
        writableMapCreateMap2.putString("reason", "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.mWebSocketConnections.remove(Integer.valueOf(i));
        this.mContentHandlers.remove(Integer.valueOf(i));
    }

    public void setContentHandler(int i, b bVar) {
        if (bVar != null) {
            this.mContentHandlers.put(Integer.valueOf(i), bVar);
        } else {
            this.mContentHandlers.remove(Integer.valueOf(i));
        }
    }

    public void sendBinary(i iVar, int i) {
        i0 i0Var = this.mWebSocketConnections.get(Integer.valueOf(i));
        if (i0Var == null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("id", i);
            writableMapCreateMap.putString("message", "client is null");
            sendEvent("websocketFailed", writableMapCreateMap);
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putInt("id", i);
            writableMapCreateMap2.putInt("code", 0);
            writableMapCreateMap2.putString("reason", "client is null");
            sendEvent("websocketClosed", writableMapCreateMap2);
            this.mWebSocketConnections.remove(Integer.valueOf(i));
            this.mContentHandlers.remove(Integer.valueOf(i));
            return;
        }
        try {
            i0Var.a(iVar);
        } catch (Exception e2) {
            notifyWebSocketFailed(i, e2.getMessage());
        }
    }
}
