package com.reactnativecommunity.netinfo;

import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.reactnativecommunity.netinfo.types.CellularGeneration;
import com.reactnativecommunity.netinfo.types.ConnectionType;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Locale;

/* JADX INFO: compiled from: ConnectivityReceiver.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    private final ConnectivityManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WifiManager f5117b;
    private final TelephonyManager c;
    private final ReactApplicationContext d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5118e = false;
    private ConnectionType f = ConnectionType.UNKNOWN;
    private CellularGeneration g = null;
    private boolean h = false;
    private Boolean i;

    d(ReactApplicationContext reactApplicationContext) {
        this.d = reactApplicationContext;
        this.a = (ConnectivityManager) reactApplicationContext.getSystemService("connectivity");
        this.f5117b = (WifiManager) reactApplicationContext.getApplicationContext().getSystemService("wifi");
        this.c = (TelephonyManager) reactApplicationContext.getSystemService("phone");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    private WritableMap b(String str) {
        byte b2;
        WifiInfo connectionInfo;
        WritableMap writableMapCreateMap = Arguments.createMap();
        int iHashCode = str.hashCode();
        if (iHashCode != -916596374) {
            if (iHashCode == 3649301 && str.equals("wifi")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str.equals("cellular")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            CellularGeneration cellularGeneration = this.g;
            if (cellularGeneration != null) {
                writableMapCreateMap.putString("cellularGeneration", cellularGeneration.label);
            }
            String networkOperatorName = this.c.getNetworkOperatorName();
            if (networkOperatorName != null) {
                writableMapCreateMap.putString("carrier", networkOperatorName);
            }
        } else if (b2 == 1 && f.a(e()) && (connectionInfo = this.f5117b.getConnectionInfo()) != null) {
            try {
                String ssid = connectionInfo.getSSID();
                if (ssid != null && !ssid.contains("<unknown ssid>")) {
                    writableMapCreateMap.putString("ssid", ssid.replace("\"", ""));
                }
            } catch (Exception unused) {
            }
            try {
                String bssid = connectionInfo.getBSSID();
                if (bssid != null) {
                    writableMapCreateMap.putString("bssid", bssid);
                }
            } catch (Exception unused2) {
            }
            try {
                writableMapCreateMap.putInt("strength", WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 100));
            } catch (Exception unused3) {
            }
            try {
                if (Build.VERSION.SDK_INT >= 21) {
                    writableMapCreateMap.putInt("frequency", connectionInfo.getFrequency());
                }
            } catch (Exception unused4) {
            }
            try {
                byte[] byteArray = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                f.b(byteArray);
                writableMapCreateMap.putString("ipAddress", InetAddress.getByAddress(byteArray).getHostAddress());
            } catch (Exception unused5) {
            }
            try {
                byte[] byteArray2 = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                f.b(byteArray2);
                int networkPrefixLength = (-1) << (32 - NetworkInterface.getByInetAddress(InetAddress.getByAddress(byteArray2)).getInterfaceAddresses().get(1).getNetworkPrefixLength());
                writableMapCreateMap.putString("subnet", String.format(Locale.US, "%d.%d.%d.%d", Integer.valueOf((networkPrefixLength >> 24) & 255), Integer.valueOf((networkPrefixLength >> 16) & 255), Integer.valueOf((networkPrefixLength >> 8) & 255), Integer.valueOf(networkPrefixLength & 255)));
            } catch (Exception unused6) {
            }
        }
        return writableMapCreateMap;
    }

    protected WritableMap a(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (f.a(e())) {
            writableMapCreateMap.putBoolean("isWifiEnabled", this.f5117b.isWifiEnabled());
        }
        writableMapCreateMap.putString("type", str != null ? str : this.f.label);
        boolean z = false;
        boolean z2 = (this.f.equals(ConnectionType.NONE) || this.f.equals(ConnectionType.UNKNOWN)) ? false : true;
        writableMapCreateMap.putBoolean("isConnected", z2);
        if (this.h && (str == null || str.equals(this.f.label))) {
            z = true;
        }
        writableMapCreateMap.putBoolean("isInternetReachable", z);
        if (str == null) {
            str = this.f.label;
        }
        WritableMap writableMapB = b(str);
        if (z2) {
            writableMapB.putBoolean("isConnectionExpensive", c() != null ? c().isActiveNetworkMetered() : true);
        }
        writableMapCreateMap.putMap("details", writableMapB);
        return writableMapCreateMap;
    }

    ConnectivityManager c() {
        return this.a;
    }

    public void d(String str, Promise promise) {
        promise.resolve(a(str));
    }

    ReactApplicationContext e() {
        return this.d;
    }

    public abstract void f();

    protected void g() {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) e().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("netInfo.networkStatusDidChange", a(null));
    }

    public void h(boolean z) {
        this.i = Boolean.valueOf(z);
        j(this.f, this.g, this.h);
    }

    public abstract void i();

    void j(ConnectionType connectionType, CellularGeneration cellularGeneration, boolean z) {
        Boolean bool = this.i;
        if (bool != null) {
            z = bool.booleanValue();
        }
        boolean z2 = connectionType != this.f;
        boolean z3 = cellularGeneration != this.g;
        boolean z4 = z != this.h;
        if (z2 || z3 || z4) {
            this.f = connectionType;
            this.g = cellularGeneration;
            this.h = z;
            if (this.f5118e) {
                g();
            }
        }
    }
}
