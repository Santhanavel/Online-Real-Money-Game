package live.hms.video.audio;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import java.util.List;
import java.util.Set;
import live.hms.video.utils.HMSLogger;
import live.hms.video.utils.s;

/* JADX INFO: loaded from: classes3.dex */
class HMSBluetoothManager {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HMSAudioManager f6139b;
    private final AudioManager c;
    private final Handler d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f6140e;
    private State f;
    private final BluetoothProfile.ServiceListener g;
    private BluetoothAdapter h;
    private BluetoothHeadset i;
    private BluetoothDevice j;
    private final BroadcastReceiver k;
    private final Runnable l = new a();

    public enum State {
        UNINITIALIZED,
        ERROR,
        HEADSET_UNAVAILABLE,
        HEADSET_AVAILABLE,
        SCO_DISCONNECTING,
        SCO_CONNECTING,
        SCO_CONNECTED
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HMSBluetoothManager.this.i();
        }
    }

    private class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (HMSBluetoothManager.this.f == State.UNINITIALIZED) {
                return;
            }
            String action = intent.getAction();
            if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                Log.d("HMSBluetoothManager", "BluetoothHeadsetBroadcastReceiver.onReceive: a=ACTION_CONNECTION_STATE_CHANGED, s=" + HMSBluetoothManager.this.x(intExtra) + ", sb=" + isInitialStickyBroadcast() + ", BT state: " + HMSBluetoothManager.this.f);
                if (intExtra == 2) {
                    HMSBluetoothManager hMSBluetoothManager = HMSBluetoothManager.this;
                    hMSBluetoothManager.f6140e = 0;
                    hMSBluetoothManager.B();
                } else if (intExtra != 1 && intExtra != 3 && intExtra == 0) {
                    HMSBluetoothManager.this.z();
                    HMSBluetoothManager.this.B();
                }
            } else if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 10);
                Log.d("HMSBluetoothManager", "BluetoothHeadsetBroadcastReceiver.onReceive: a=ACTION_AUDIO_STATE_CHANGED, s=" + HMSBluetoothManager.this.x(intExtra2) + ", sb=" + isInitialStickyBroadcast() + ", BT state: " + HMSBluetoothManager.this.f);
                if (intExtra2 == 12) {
                    HMSBluetoothManager.this.j();
                    if (HMSBluetoothManager.this.f == State.SCO_CONNECTING) {
                        HMSLogger.a("HMSBluetoothManager", "+++ Bluetooth audio SCO is now connected");
                        HMSBluetoothManager.this.f = State.SCO_CONNECTED;
                        HMSBluetoothManager hMSBluetoothManager2 = HMSBluetoothManager.this;
                        hMSBluetoothManager2.f6140e = 0;
                        hMSBluetoothManager2.B();
                    } else {
                        Log.w("HMSBluetoothManager", "Unexpected state BluetoothHeadset.STATE_AUDIO_CONNECTED");
                    }
                } else if (intExtra2 == 11) {
                    Log.d("HMSBluetoothManager", "+++ Bluetooth audio SCO is now connecting...");
                } else if (intExtra2 == 10) {
                    Log.d("HMSBluetoothManager", "+++ Bluetooth audio SCO is now disconnectedCurrent state is: " + HMSBluetoothManager.this.n());
                    HMSBluetoothManager.this.f = State.SCO_DISCONNECTING;
                    if (isInitialStickyBroadcast()) {
                        Log.d("HMSBluetoothManager", "Ignore STATE_AUDIO_DISCONNECTED initial sticky broadcast.");
                        return;
                    }
                    HMSBluetoothManager.this.B();
                }
            }
            HMSLogger.a("HMSBluetoothManager", "onReceive done: BT state=" + HMSBluetoothManager.this.f);
        }

        /* synthetic */ b(HMSBluetoothManager hMSBluetoothManager, a aVar) {
            this();
        }
    }

    private class c implements BluetoothProfile.ServiceListener {
        private c() {
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            if (i != 1 || HMSBluetoothManager.this.f == State.UNINITIALIZED) {
                return;
            }
            HMSLogger.a("HMSBluetoothManager", "BluetoothServiceListener.onServiceConnected: BT state=" + HMSBluetoothManager.this.f);
            HMSBluetoothManager.this.i = (BluetoothHeadset) bluetoothProfile;
            HMSBluetoothManager.this.B();
            HMSLogger.a("HMSBluetoothManager", "onServiceConnected done: BT state=" + HMSBluetoothManager.this.f);
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i) {
            if (i != 1 || HMSBluetoothManager.this.f == State.UNINITIALIZED) {
                return;
            }
            HMSLogger.a("HMSBluetoothManager", "BluetoothServiceListener.onServiceDisconnected: BT state=" + HMSBluetoothManager.this.f);
            HMSBluetoothManager.this.z();
            HMSBluetoothManager.this.i = null;
            HMSBluetoothManager.this.j = null;
            HMSBluetoothManager.this.f = State.HEADSET_UNAVAILABLE;
            HMSBluetoothManager.this.B();
            HMSLogger.a("HMSBluetoothManager", "onServiceDisconnected done: BT state=" + HMSBluetoothManager.this.f);
        }

        /* synthetic */ c(HMSBluetoothManager hMSBluetoothManager, a aVar) {
            this();
        }
    }

    protected HMSBluetoothManager(Context context, HMSAudioManager hMSAudioManager) {
        HMSLogger.a("HMSBluetoothManager", "ctor");
        this.a = context;
        this.f6139b = hMSAudioManager;
        this.c = l(context);
        this.f = State.UNINITIALIZED;
        a aVar = null;
        this.g = new c(this, aVar);
        this.k = new b(this, aVar);
        this.d = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        Log.d("HMSBluetoothManager", "updateAudioDeviceState");
        this.f6139b.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        boolean z;
        if (this.f == State.UNINITIALIZED || this.i == null) {
            return;
        }
        Log.d("HMSBluetoothManager", "bluetoothTimeout: BT state=" + this.f + ", attempts: " + this.f6140e + ", SCO is on: " + r());
        if (this.f != State.SCO_CONNECTING) {
            return;
        }
        List<BluetoothDevice> connectedDevices = this.i.getConnectedDevices();
        if (connectedDevices.size() > 0) {
            BluetoothDevice bluetoothDevice = connectedDevices.get(0);
            this.j = bluetoothDevice;
            if (this.i.isAudioConnected(bluetoothDevice)) {
                Log.d("HMSBluetoothManager", "SCO connected with " + this.j.getName());
                z = true;
            } else {
                Log.d("HMSBluetoothManager", "SCO is not connected with " + this.j.getName());
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            this.f = State.SCO_CONNECTED;
            this.f6140e = 0;
        } else {
            Log.w("HMSBluetoothManager", "BT failed to connect after timeout");
            z();
        }
        B();
        Log.d("HMSBluetoothManager", "bluetoothTimeout done: BT state=" + this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        Log.d("HMSBluetoothManager", "cancelTimer");
        this.d.removeCallbacks(this.l);
    }

    static HMSBluetoothManager k(Context context, HMSAudioManager hMSAudioManager) {
        HMSLogger.a("HMSBluetoothManager", "create" + s.a());
        return new HMSBluetoothManager(context, hMSAudioManager);
    }

    private boolean r() {
        return this.c.isBluetoothScoOn();
    }

    private void w() {
        Log.d("HMSBluetoothManager", "startTimer");
        this.d.postDelayed(this.l, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String x(int i) {
        if (i == 0) {
            return "DISCONNECTED";
        }
        if (i == 1) {
            return "CONNECTING";
        }
        if (i == 2) {
            return "CONNECTED";
        }
        if (i == 3) {
            return "DISCONNECTING";
        }
        switch (i) {
            case 10:
                return "OFF";
            case 11:
                return "TURNING_ON";
            case 12:
                return "ON";
            case 13:
                return "TURNING_OFF";
            default:
                return "INVALID";
        }
    }

    protected void A(BroadcastReceiver broadcastReceiver) {
        this.a.unregisterReceiver(broadcastReceiver);
    }

    public void C() {
        if (this.f == State.UNINITIALIZED || this.i == null) {
            return;
        }
        Log.d("HMSBluetoothManager", "updateDevice");
        List<BluetoothDevice> connectedDevices = this.i.getConnectedDevices();
        if (connectedDevices.isEmpty()) {
            this.j = null;
            this.f = State.HEADSET_UNAVAILABLE;
            Log.d("HMSBluetoothManager", "No connected bluetooth headset");
        } else {
            this.j = connectedDevices.get(0);
            this.f = State.HEADSET_AVAILABLE;
            Log.d("HMSBluetoothManager", "Connected bluetooth headset: name=" + this.j.getName() + ", state=" + x(this.i.getConnectionState(this.j)) + ", SCO audio=" + this.i.isAudioConnected(this.j));
        }
        Log.d("HMSBluetoothManager", "updateDevice done: BT state=" + this.f);
    }

    protected AudioManager l(Context context) {
        return (AudioManager) context.getSystemService("audio");
    }

    protected boolean m(Context context, BluetoothProfile.ServiceListener serviceListener, int i) {
        return this.h.getProfileProxy(context, serviceListener, i);
    }

    public State n() {
        return this.f;
    }

    protected boolean o(Context context) {
        return context.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0;
    }

    protected boolean p(Context context, String str) {
        return this.a.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    protected boolean q() {
        return Build.VERSION.SDK_INT > 30;
    }

    @SuppressLint({"HardwareIds"})
    protected void s(BluetoothAdapter bluetoothAdapter) {
        Log.d("HMSBluetoothManager", "BluetoothAdapter: enabled=" + bluetoothAdapter.isEnabled() + ", state=" + x(bluetoothAdapter.getState()) + ", name=" + bluetoothAdapter.getName() + ", address=" + bluetoothAdapter.getAddress());
        Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
        if (bondedDevices.isEmpty()) {
            return;
        }
        Log.d("HMSBluetoothManager", "paired devices:");
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            Log.d("HMSBluetoothManager", " name=" + bluetoothDevice.getName() + ", address=" + bluetoothDevice.getAddress());
        }
    }

    protected void t(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.a.registerReceiver(broadcastReceiver, intentFilter);
    }

    public void u(live.hms.video.audio.b bVar) {
        BluetoothErrorType bluetoothErrorType;
        HMSLogger.a("HMSBluetoothManager", "start");
        boolean z = !p(this.a, "android.permission.BLUETOOTH");
        boolean z2 = q() && !o(this.a);
        if (z) {
            bluetoothErrorType = BluetoothErrorType.NO_BLUETOOTH_PERMISSON;
        } else {
            bluetoothErrorType = z2 ? BluetoothErrorType.NO_BLUETOOTH_CONNECT_PERMISSION : null;
        }
        if (bluetoothErrorType != null) {
            Log.w("HMSBluetoothManager", "Process (pid=" + Process.myPid() + ") lacks either BLUETOOTH permission or BLUETOOTH_CONNECT permission (required on android 12). Bluetooth was not initialized. To use bluetooth headsets, please grant those permissions.");
            bVar.a(bluetoothErrorType);
            return;
        }
        if (this.f != State.UNINITIALIZED) {
            Log.w("HMSBluetoothManager", "Invalid BT state");
            return;
        }
        this.i = null;
        this.j = null;
        this.f6140e = 0;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.h = defaultAdapter;
        if (defaultAdapter == null) {
            Log.w("HMSBluetoothManager", "Device does not support Bluetooth");
            return;
        }
        if (!this.c.isBluetoothScoAvailableOffCall()) {
            Log.e("HMSBluetoothManager", "Bluetooth SCO audio is not available off call");
            return;
        }
        s(this.h);
        if (!m(this.a, this.g, 1)) {
            Log.e("HMSBluetoothManager", "BluetoothAdapter.getProfileProxy(HEADSET) failed");
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
        t(this.k, intentFilter);
        HMSLogger.a("HMSBluetoothManager", "HEADSET profile state: " + x(this.h.getProfileConnectionState(1)));
        HMSLogger.a("HMSBluetoothManager", "Bluetooth proxy for headset profile has started");
        this.f = State.HEADSET_UNAVAILABLE;
        HMSLogger.a("HMSBluetoothManager", "start done: BT state=" + this.f);
    }

    public boolean v() {
        HMSLogger.a("HMSBluetoothManager", "startSco: BT state=" + this.f + ", attempts: " + this.f6140e + ", SCO is on: " + r());
        if (this.f6140e >= 2) {
            HMSLogger.b("HMSBluetoothManager", "BT SCO connection fails - no more attempts");
            return false;
        }
        if (this.f != State.HEADSET_AVAILABLE) {
            HMSLogger.b("HMSBluetoothManager", "BT SCO connection fails - no headset available");
            return false;
        }
        Log.d("HMSBluetoothManager", "Starting Bluetooth SCO and waits for ACTION_AUDIO_STATE_CHANGED...");
        this.f = State.SCO_CONNECTING;
        this.c.startBluetoothSco();
        this.c.setBluetoothScoOn(true);
        this.f6140e++;
        w();
        Log.d("HMSBluetoothManager", "startScoAudio done: BT state=" + this.f + ", SCO is on: " + r());
        return true;
    }

    public void y() {
        HMSLogger.a("HMSBluetoothManager", "stop: BT state=" + this.f);
        if (this.h == null) {
            return;
        }
        z();
        if (this.f == State.UNINITIALIZED) {
            return;
        }
        A(this.k);
        j();
        BluetoothHeadset bluetoothHeadset = this.i;
        if (bluetoothHeadset != null) {
            this.h.closeProfileProxy(1, bluetoothHeadset);
            this.i = null;
        }
        this.h = null;
        this.j = null;
        this.f = State.UNINITIALIZED;
        HMSLogger.a("HMSBluetoothManager", "stop done: BT state=" + this.f);
    }

    public void z() {
        Log.d("HMSBluetoothManager", "stopScoAudio: BT state=" + this.f + ", SCO is on: " + r());
        State state = this.f;
        if (state == State.SCO_CONNECTING || state == State.SCO_CONNECTED) {
            j();
            this.c.stopBluetoothSco();
            this.c.setBluetoothScoOn(false);
            this.f = State.SCO_DISCONNECTING;
            Log.d("HMSBluetoothManager", "stopScoAudio done: BT state=" + this.f + ", SCO is on: " + r());
        }
    }
}
