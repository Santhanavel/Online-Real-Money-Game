package live.hms.video.audio;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.preference.PreferenceManager;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import live.hms.video.utils.HMSLogger;
import live.hms.video.utils.s;

/* JADX INFO: loaded from: classes3.dex */
public class HMSAudioManager {
    private final live.hms.video.b.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f6137b;
    private final AudioManager c;
    private c d;
    private boolean g;
    private boolean h;
    private boolean i;
    private AudioDevice j;
    private AudioDevice k;
    private AudioDevice l;
    private final String m;
    private final HMSBluetoothManager n;
    private AudioManager.OnAudioFocusChangeListener q;
    private int f = -2;
    private Set<AudioDevice> o = new HashSet();
    private final List<live.hms.video.audio.a> r = new ArrayList();
    private final BroadcastReceiver p = new d(this, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioManagerState f6138e = AudioManagerState.UNINITIALIZED;

    public enum AudioDevice {
        SPEAKER_PHONE,
        WIRED_HEADSET,
        EARPIECE,
        BLUETOOTH,
        NONE
    }

    public enum AudioManagerState {
        UNINITIALIZED,
        PREINITIALIZED,
        RUNNING
    }

    class a implements AudioManager.OnAudioFocusChangeListener {
        a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            String str;
            if (i == -3) {
                HMSAudioManager.this.j(AudioChangeEvent.DEBUG_AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK);
                str = "AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK";
            } else if (i == -2) {
                HMSAudioManager.this.j(AudioChangeEvent.AUDIOFOCUS_LOSS_TRANSIENT);
                str = "AUDIOFOCUS_LOSS_TRANSIENT";
            } else if (i == -1) {
                HMSAudioManager.this.j(AudioChangeEvent.DEBUG_AUDIOFOCUS_LOSS);
                str = "AUDIOFOCUS_LOSS";
            } else if (i == 1) {
                HMSAudioManager.this.j(AudioChangeEvent.AUDIOFOCUS_GAIN);
                HMSLogger.a("HMSAudioManager", "Throwing away currently saved devices (forcing new device for onDeviceUpdate) since the audio was gained again.");
                HMSAudioManager.this.o = new HashSet();
                HMSAudioManager.this.q();
                str = "AUDIOFOCUS_GAIN";
            } else if (i == 2) {
                HMSAudioManager.this.j(AudioChangeEvent.DEBUG_AUDIOFOCUS_GAIN_TRANSIENT);
                str = "AUDIOFOCUS_GAIN_TRANSIENT";
            } else if (i == 3) {
                HMSAudioManager.this.j(AudioChangeEvent.DEBUG_AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK);
                str = "AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK";
            } else if (i != 4) {
                HMSAudioManager.this.j(AudioChangeEvent.DEBUG_INVALID);
                str = "AUDIOFOCUS_INVALID";
            } else {
                HMSAudioManager.this.j(AudioChangeEvent.DEBUG_AUDIOFOCUS_GAIN_EXCLUSIVE);
                str = "AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE";
            }
            HMSLogger.a("HMSAudioManager", "onAudioFocusChange: " + str);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AudioDevice.values().length];
            a = iArr;
            try {
                iArr[AudioDevice.SPEAKER_PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AudioDevice.EARPIECE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AudioDevice.WIRED_HEADSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[AudioDevice.BLUETOOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface c {
        void a(AudioDevice audioDevice, Set<AudioDevice> set);
    }

    private class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("state", 0);
            int intExtra2 = intent.getIntExtra("microphone", 0);
            String stringExtra = intent.getStringExtra("name");
            StringBuilder sb = new StringBuilder();
            sb.append("WiredHeadsetReceiver.onReceive");
            sb.append(s.a());
            sb.append(": a=");
            sb.append(intent.getAction());
            sb.append(", s=");
            sb.append(intExtra == 0 ? "unplugged" : "plugged");
            sb.append(", m=");
            sb.append(intExtra2 == 1 ? "mic" : "no mic");
            sb.append(", n=");
            sb.append(stringExtra);
            sb.append(", sb=");
            sb.append(isInitialStickyBroadcast());
            HMSLogger.a("HMSAudioManager", sb.toString());
            HMSAudioManager.this.i = intExtra == 1;
            HMSAudioManager.this.q();
        }

        /* synthetic */ d(HMSAudioManager hMSAudioManager, a aVar) {
            this();
        }
    }

    public HMSAudioManager(Context context, live.hms.video.b.c cVar) {
        this.a = cVar;
        this.f6137b = context;
        this.c = (AudioManager) context.getSystemService("audio");
        this.n = HMSBluetoothManager.k(context, this);
        this.m = PreferenceManager.getDefaultSharedPreferences(context).getString("speakerphone_preference", ReactScrollViewHelper.AUTO);
        HMSLogger.a("HMSAudioManager", "useSpeakerphone: " + this.m);
        if (this.m.equals("false")) {
            this.j = AudioDevice.EARPIECE;
        } else {
            this.j = AudioDevice.SPEAKER_PHONE;
        }
        HMSLogger.a("HMSAudioManager", "defaultAudioDevice: " + this.j);
        HMSLogger.i("HMSAudioManager");
    }

    private void e(boolean z) {
        if (!z) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private boolean f() {
        return this.f6137b.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    @Deprecated
    private boolean g() {
        if (Build.VERSION.SDK_INT < 23) {
            return this.c.isWiredHeadsetOn();
        }
        for (AudioDeviceInfo audioDeviceInfo : this.c.getDevices(3)) {
            int type = audioDeviceInfo.getType();
            if (type == 3) {
                HMSLogger.a("HMSAudioManager", "hasWiredHeadset: found wired headset");
                return true;
            }
            if (type == 11) {
                HMSLogger.a("HMSAudioManager", "hasWiredHeadset: found USB audio device");
                return true;
            }
        }
        return false;
    }

    private void h(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.f6137b.registerReceiver(broadcastReceiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(AudioChangeEvent audioChangeEvent) {
        Iterator<live.hms.video.audio.a> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().a(audioChangeEvent);
        }
    }

    private void k(AudioDevice audioDevice) {
        HMSLogger.a("HMSAudioManager", "setAudioDeviceInternal(device=" + audioDevice + ")");
        e(this.o.contains(audioDevice));
        int i = b.a[audioDevice.ordinal()];
        if (i == 1) {
            m(true);
        } else if (i == 2 || i == 3 || i == 4) {
            m(false);
        } else {
            HMSLogger.b("HMSAudioManager", "Invalid audio device selection");
        }
        this.k = audioDevice;
    }

    private void l(boolean z) {
        if (this.c.isMicrophoneMute() == z) {
            return;
        }
        this.c.setMicrophoneMute(z);
    }

    private void m(boolean z) {
        if (this.c.isSpeakerphoneOn() == z) {
            return;
        }
        this.c.setSpeakerphoneOn(z);
    }

    private void p(BroadcastReceiver broadcastReceiver) {
        this.f6137b.unregisterReceiver(broadcastReceiver);
    }

    public void d(live.hms.video.audio.a aVar) {
        this.r.add(aVar);
    }

    public void i(live.hms.video.audio.a aVar) {
        this.r.remove(aVar);
    }

    @SuppressLint({"WrongConstant"})
    public void n(live.hms.video.audio.b bVar, c cVar) {
        int iRequestAudioFocus;
        HMSLogger.a("HMSAudioManager", "start HMSAudioManager");
        if (this.f6138e == AudioManagerState.RUNNING) {
            HMSLogger.b("HMSAudioManager", "AudioManager is already active");
            return;
        }
        HMSLogger.a("HMSAudioManager", "AudioManager starts...");
        this.d = cVar;
        this.f6138e = AudioManagerState.RUNNING;
        this.f = this.c.getMode();
        this.g = this.c.isSpeakerphoneOn();
        this.h = this.c.isMicrophoneMute();
        this.i = g();
        this.q = new a();
        if (Build.VERSION.SDK_INT >= 26) {
            this.a.f(live.hms.video.b.b.a.b(System.currentTimeMillis(), false));
            iRequestAudioFocus = this.c.requestAudioFocus(new AudioFocusRequest.Builder(2).setAcceptsDelayedFocusGain(true).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setOnAudioFocusChangeListener(this.q).build());
        } else {
            this.a.f(live.hms.video.b.b.a.b(System.currentTimeMillis(), true));
            iRequestAudioFocus = this.c.requestAudioFocus(this.q, 0, 2);
        }
        if (iRequestAudioFocus == 1) {
            HMSLogger.a("HMSAudioManager", "Audio focus request granted for VOICE_CALL streams");
        } else {
            HMSLogger.b("HMSAudioManager", "Audio focus request failed");
        }
        this.c.setMode(3);
        l(false);
        AudioDevice audioDevice = AudioDevice.NONE;
        this.l = audioDevice;
        this.k = audioDevice;
        this.o.clear();
        this.n.u(bVar);
        q();
        h(this.p, new IntentFilter("android.intent.action.HEADSET_PLUG"));
        HMSLogger.a("HMSAudioManager", "AudioManager started");
    }

    @SuppressLint({"WrongConstant"})
    public void o() {
        HMSLogger.a("HMSAudioManager", "stop");
        if (this.f6138e != AudioManagerState.RUNNING) {
            HMSLogger.b("HMSAudioManager", "Trying to stop AudioManager in incorrect state: " + this.f6138e);
            return;
        }
        this.f6138e = AudioManagerState.UNINITIALIZED;
        p(this.p);
        this.n.y();
        m(this.g);
        l(this.h);
        this.c.setMode(this.f);
        this.c.abandonAudioFocus(this.q);
        this.q = null;
        HMSLogger.a("HMSAudioManager", "Abandoned audio focus for VOICE_CALL streams");
        this.d = null;
        HMSLogger.a("HMSAudioManager", "AudioManager stopped");
    }

    public void q() {
        AudioDevice audioDevice;
        AudioDevice audioDevice2;
        AudioDevice audioDevice3;
        HMSLogger.a("HMSAudioManager", "--- updateAudioDeviceState: wired headset=" + this.i + ", BT state=" + this.n.n());
        HMSLogger.a("HMSAudioManager", "Device status: available=" + this.o + ", selected=" + this.k + ", user selected=" + this.l);
        if (this.n.n() == HMSBluetoothManager.State.HEADSET_AVAILABLE || this.n.n() == HMSBluetoothManager.State.HEADSET_UNAVAILABLE || this.n.n() == HMSBluetoothManager.State.SCO_DISCONNECTING) {
            this.n.C();
        }
        HashSet hashSet = new HashSet();
        if (this.n.n() == HMSBluetoothManager.State.SCO_CONNECTED || this.n.n() == HMSBluetoothManager.State.SCO_CONNECTING || this.n.n() == HMSBluetoothManager.State.HEADSET_AVAILABLE) {
            hashSet.add(AudioDevice.BLUETOOTH);
        }
        if (this.i) {
            hashSet.add(AudioDevice.WIRED_HEADSET);
        } else {
            hashSet.add(AudioDevice.SPEAKER_PHONE);
            if (f()) {
                hashSet.add(AudioDevice.EARPIECE);
            }
        }
        boolean z = true;
        boolean z2 = !this.o.equals(hashSet);
        this.o = hashSet;
        if (this.n.n() == HMSBluetoothManager.State.HEADSET_UNAVAILABLE && this.l == AudioDevice.BLUETOOTH) {
            this.l = AudioDevice.NONE;
        }
        if (this.i && this.l == AudioDevice.SPEAKER_PHONE) {
            this.l = AudioDevice.WIRED_HEADSET;
        }
        if (!this.i && this.l == AudioDevice.WIRED_HEADSET) {
            this.l = AudioDevice.SPEAKER_PHONE;
        }
        boolean z3 = false;
        boolean z4 = this.n.n() == HMSBluetoothManager.State.HEADSET_AVAILABLE && ((audioDevice3 = this.l) == AudioDevice.NONE || audioDevice3 == AudioDevice.BLUETOOTH);
        if ((this.n.n() == HMSBluetoothManager.State.SCO_CONNECTED || this.n.n() == HMSBluetoothManager.State.SCO_CONNECTING) && (audioDevice = this.l) != AudioDevice.NONE && audioDevice != AudioDevice.BLUETOOTH) {
            z3 = true;
        }
        if (this.n.n() == HMSBluetoothManager.State.HEADSET_AVAILABLE || this.n.n() == HMSBluetoothManager.State.SCO_CONNECTING || this.n.n() == HMSBluetoothManager.State.SCO_CONNECTED) {
            HMSLogger.a("HMSAudioManager", "Need BT audio: start=" + z4 + ", stop=" + z3 + ", BT state=" + this.n.n());
        }
        if (z3) {
            this.n.z();
            this.n.C();
        }
        if (!z4 || z3 || this.n.v()) {
            z = z2;
        } else {
            this.o.remove(AudioDevice.BLUETOOTH);
        }
        if (this.n.n() == HMSBluetoothManager.State.SCO_CONNECTED) {
            audioDevice2 = AudioDevice.BLUETOOTH;
        } else {
            audioDevice2 = this.i ? AudioDevice.WIRED_HEADSET : this.j;
        }
        if (audioDevice2 != this.k || z) {
            k(audioDevice2);
            HMSLogger.a("HMSAudioManager", "New device status: available=" + this.o + ", selected=" + audioDevice2);
            c cVar = this.d;
            if (cVar != null) {
                cVar.a(this.k, this.o);
            }
            this.a.f(live.hms.video.b.b.a.n(audioDevice2));
        }
        HMSLogger.a("HMSAudioManager", "--- updateAudioDeviceState done");
    }
}
