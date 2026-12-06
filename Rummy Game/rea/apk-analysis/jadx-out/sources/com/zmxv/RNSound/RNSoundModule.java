package com.zmxv.RNSound;

import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class RNSoundModule extends ReactContextBaseJavaModule implements AudioManager.OnAudioFocusChangeListener {
    static final Object NULL = null;
    String category;
    ReactApplicationContext context;
    Double focusedPlayerKey;
    Boolean mixWithOthers;
    Map<Double, MediaPlayer> playerPool;
    Boolean wasPlayingBeforeFocusChange;

    class a implements MediaPlayer.OnPreparedListener {
        boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callback f5573b;

        a(RNSoundModule rNSoundModule, Callback callback) {
            this.f5573b = callback;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public synchronized void onPrepared(MediaPlayer mediaPlayer) {
            if (this.a) {
                return;
            }
            this.a = true;
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble("duration", ((double) mediaPlayer.getDuration()) * 0.001d);
            try {
                this.f5573b.invoke(RNSoundModule.NULL, writableMapCreateMap);
            } catch (RuntimeException e2) {
                Log.e("RNSoundModule", "Exception", e2);
            }
        }
    }

    class b implements MediaPlayer.OnErrorListener {
        boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callback f5574b;

        b(RNSoundModule rNSoundModule, Callback callback) {
            this.f5574b = callback;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public synchronized boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            if (this.a) {
                return true;
            }
            this.a = true;
            try {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("what", i);
                writableMapCreateMap.putInt("extra", i2);
                this.f5574b.invoke(writableMapCreateMap, RNSoundModule.NULL);
            } catch (RuntimeException e2) {
                Log.e("RNSoundModule", "Exception", e2);
            }
            return true;
        }
    }

    class c implements MediaPlayer.OnCompletionListener {
        boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Double f5575b;
        final /* synthetic */ Callback c;

        c(Double d, Callback callback) {
            this.f5575b = d;
            this.c = callback;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public synchronized void onCompletion(MediaPlayer mediaPlayer) {
            if (!mediaPlayer.isLooping()) {
                RNSoundModule.this.setOnPlay(false, this.f5575b);
                if (this.a) {
                    return;
                }
                this.a = true;
                try {
                    this.c.invoke(Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    class d implements MediaPlayer.OnErrorListener {
        boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Double f5576b;
        final /* synthetic */ Callback c;

        d(Double d, Callback callback) {
            this.f5576b = d;
            this.c = callback;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public synchronized boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            RNSoundModule.this.setOnPlay(false, this.f5576b);
            if (this.a) {
                return true;
            }
            this.a = true;
            try {
                this.c.invoke(Boolean.TRUE);
            } catch (Exception unused) {
            }
            return true;
        }
    }

    public RNSoundModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.playerPool = new HashMap();
        this.mixWithOthers = Boolean.TRUE;
        this.wasPlayingBeforeFocusChange = Boolean.FALSE;
        this.context = reactApplicationContext;
        this.category = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnPlay(boolean z, Double d3) {
        ReactApplicationContext reactApplicationContext = this.context;
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("isPlaying", z);
        writableMapCreateMap.putDouble("playerKey", d3.doubleValue());
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("onPlayChange", writableMapCreateMap);
    }

    @ReactMethod
    public void addListener(String str) {
    }

    protected MediaPlayer createMediaPlayer(String str) {
        int identifier = this.context.getResources().getIdentifier(str, "raw", this.context.getPackageName());
        MediaPlayer mediaPlayer = new MediaPlayer();
        if (identifier != 0) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.context.getResources().openRawResourceFd(identifier);
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                return mediaPlayer;
            } catch (IOException e2) {
                Log.e("RNSoundModule", "Exception", e2);
                return null;
            }
        }
        if (str.startsWith("http://") || str.startsWith("https://")) {
            mediaPlayer.setAudioStreamType(3);
            Log.i("RNSoundModule", str);
            try {
                mediaPlayer.setDataSource(str);
                return mediaPlayer;
            } catch (IOException e3) {
                Log.e("RNSoundModule", "Exception", e3);
                return null;
            }
        }
        if (str.startsWith("asset:/")) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenFd = this.context.getAssets().openFd(str.replace("asset:/", ""));
                mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                assetFileDescriptorOpenFd.close();
                return mediaPlayer;
            } catch (IOException e4) {
                Log.e("RNSoundModule", "Exception", e4);
                return null;
            }
        }
        if (str.startsWith("file:/")) {
            try {
                mediaPlayer.setDataSource(str);
                return mediaPlayer;
            } catch (IOException e5) {
                Log.e("RNSoundModule", "Exception", e5);
                return null;
            }
        }
        if (new File(str).exists()) {
            mediaPlayer.setAudioStreamType(3);
            Log.i("RNSoundModule", str);
            try {
                mediaPlayer.setDataSource(str);
                return mediaPlayer;
            } catch (IOException e6) {
                Log.e("RNSoundModule", "Exception", e6);
            }
        }
        return null;
    }

    @ReactMethod
    public void enable(Boolean bool) {
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("IsAndroid", Boolean.TRUE);
        return map;
    }

    @ReactMethod
    public void getCurrentTime(Double d3, Callback callback) {
        MediaPlayer mediaPlayer = this.playerPool.get(d3);
        if (mediaPlayer == null) {
            callback.invoke(-1, Boolean.FALSE);
        } else {
            callback.invoke(Double.valueOf(((double) mediaPlayer.getCurrentPosition()) * 0.001d), Boolean.valueOf(mediaPlayer.isPlaying()));
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSound";
    }

    @ReactMethod
    public void getSystemVolume(Callback callback) {
        try {
            AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
            callback.invoke(Float.valueOf(audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3)));
        } catch (Exception e2) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("code", -1);
            writableMapCreateMap.putString("message", e2.getMessage());
            callback.invoke(writableMapCreateMap);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) {
        MediaPlayer mediaPlayer;
        if (this.mixWithOthers.booleanValue() || (mediaPlayer = this.playerPool.get(this.focusedPlayerKey)) == null) {
            return;
        }
        if (i > 0) {
            if (this.wasPlayingBeforeFocusChange.booleanValue()) {
                play(this.focusedPlayerKey, null);
                this.wasPlayingBeforeFocusChange = Boolean.FALSE;
                return;
            }
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(mediaPlayer.isPlaying());
        this.wasPlayingBeforeFocusChange = boolValueOf;
        if (boolValueOf.booleanValue()) {
            pause(this.focusedPlayerKey, null);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        Iterator<Map.Entry<Double, MediaPlayer>> it = this.playerPool.entrySet().iterator();
        while (it.hasNext()) {
            MediaPlayer value = it.next().getValue();
            if (value != null) {
                value.reset();
                value.release();
            }
            it.remove();
        }
    }

    @ReactMethod
    public void pause(Double d3, Callback callback) {
        MediaPlayer mediaPlayer = this.playerPool.get(d3);
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
        if (callback != null) {
            callback.invoke(new Object[0]);
        }
    }

    @ReactMethod
    public void play(Double d3, Callback callback) {
        MediaPlayer mediaPlayer = this.playerPool.get(d3);
        if (mediaPlayer == null) {
            setOnPlay(false, d3);
            if (callback != null) {
                callback.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (mediaPlayer.isPlaying()) {
            return;
        }
        if (!this.mixWithOthers.booleanValue()) {
            ((AudioManager) this.context.getSystemService("audio")).requestAudioFocus(this, 3, 1);
            this.focusedPlayerKey = d3;
        }
        mediaPlayer.setOnCompletionListener(new c(d3, callback));
        mediaPlayer.setOnErrorListener(new d(d3, callback));
        mediaPlayer.start();
        setOnPlay(true, d3);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ReactMethod
    public void prepare(String str, Double d3, ReadableMap readableMap, Callback callback) {
        MediaPlayer mediaPlayerCreateMediaPlayer = createMediaPlayer(str);
        if (readableMap.hasKey("speed") && Build.VERSION.SDK_INT >= 23) {
            mediaPlayerCreateMediaPlayer.setPlaybackParams(mediaPlayerCreateMediaPlayer.getPlaybackParams().setSpeed((float) readableMap.getDouble("speed")));
        }
        byte b2 = -1;
        if (mediaPlayerCreateMediaPlayer == null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("code", -1);
            writableMapCreateMap.putString("message", "resource not found");
            callback.invoke(writableMapCreateMap, NULL);
            return;
        }
        this.playerPool.put(d3, mediaPlayerCreateMediaPlayer);
        String str2 = this.category;
        if (str2 != null) {
            Integer num = null;
            switch (str2.hashCode()) {
                case -1803461041:
                    if (str2.equals("System")) {
                        b2 = 2;
                    }
                    break;
                case 2547280:
                    if (str2.equals("Ring")) {
                        b2 = 4;
                    }
                    break;
                case 63343153:
                    if (str2.equals("Alarm")) {
                        b2 = 5;
                    }
                    break;
                case 82833682:
                    if (str2.equals("Voice")) {
                        b2 = 3;
                    }
                    break;
                case 772508280:
                    if (str2.equals("Ambient")) {
                        b2 = 1;
                    }
                    break;
                case 1943812667:
                    if (str2.equals("Playback")) {
                        b2 = 0;
                    }
                    break;
            }
            if (b2 == 0) {
                num = 3;
            } else if (b2 == 1) {
                num = 5;
            } else if (b2 == 2) {
                num = 1;
            } else if (b2 == 3) {
                num = 0;
            } else if (b2 == 4) {
                num = 2;
            } else if (b2 != 5) {
                Log.e("RNSoundModule", String.format("Unrecognised category %s", this.category));
            } else {
                num = 4;
            }
            if (num != null) {
                mediaPlayerCreateMediaPlayer.setAudioStreamType(num.intValue());
            }
        }
        mediaPlayerCreateMediaPlayer.setOnPreparedListener(new a(this, callback));
        mediaPlayerCreateMediaPlayer.setOnErrorListener(new b(this, callback));
        try {
            if (readableMap.hasKey("loadSync") && readableMap.getBoolean("loadSync")) {
                mediaPlayerCreateMediaPlayer.prepare();
            } else {
                mediaPlayerCreateMediaPlayer.prepareAsync();
            }
        } catch (Exception e2) {
            Log.e("RNSoundModule", "Exception", e2);
        }
    }

    @ReactMethod
    public void release(Double d3) {
        MediaPlayer mediaPlayer = this.playerPool.get(d3);
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            mediaPlayer.release();
            this.playerPool.remove(d3);
            if (this.mixWithOthers.booleanValue() || d3 != this.focusedPlayerKey) {
                return;
            }
            ((AudioManager) this.context.getSystemService("audio")).abandonAudioFocus(this);
        }
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }

    @ReactMethod
    public void reset(Double d3) {
        MediaPlayer mediaPlayer = this.playerPool.get(d3);
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
    }

    @ReactMethod
    public void setCategory(String str, Boolean bool) {
        this.category = str;
        this.mixWithOthers = bool;
    }

    @ReactMethod
    public void setCurrentTime(Double d3, Float f) {
        MediaPlayer mediaPlayer = this.playerPool.get(d3);
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(Math.round(f.floatValue() * 1000.0f));
        }
    }

    @ReactMethod
    public void setLooping(Double d3, Boolean bool) {
        MediaPlayer mediaPlayer = this.playerPool.get(d3);
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(bool.booleanValue());
        }
    }

    @ReactMethod
    public void setPitch(Double d3, Float f) {
        if (Build.VERSION.SDK_INT < 23) {
            Log.w("RNSoundModule", "setPitch ignored due to sdk limit");
            return;
        }
        MediaPlayer mediaPlayer = this.playerPool.get(d3);
        if (mediaPlayer != null) {
            mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setPitch(f.floatValue()));
        }
    }

    @ReactMethod
    public void setSpeakerphoneOn(Double d3, Boolean bool) {
        if (this.playerPool.get(d3) != null) {
            AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
            if (bool.booleanValue()) {
                audioManager.setMode(3);
            } else {
                audioManager.setMode(0);
            }
            audioManager.setSpeakerphoneOn(bool.booleanValue());
        }
    }

    @ReactMethod
    public void setSpeed(Double d3, Float f) {
        if (Build.VERSION.SDK_INT < 23) {
            Log.w("RNSoundModule", "setSpeed ignored due to sdk limit");
            return;
        }
        MediaPlayer mediaPlayer = this.playerPool.get(d3);
        if (mediaPlayer != null) {
            mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(f.floatValue()));
        }
    }

    @ReactMethod
    public void setSystemVolume(Float f) {
        AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
        audioManager.setStreamVolume(3, Math.round(audioManager.getStreamMaxVolume(3) * f.floatValue()), 0);
    }

    @ReactMethod
    public void setVolume(Double d3, Float f, Float f3) {
        MediaPlayer mediaPlayer = this.playerPool.get(d3);
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f.floatValue(), f3.floatValue());
        }
    }

    @ReactMethod
    public void stop(Double d3, Callback callback) {
        MediaPlayer mediaPlayer = this.playerPool.get(d3);
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            mediaPlayer.seekTo(0);
        }
        if (!this.mixWithOthers.booleanValue() && d3 == this.focusedPlayerKey) {
            ((AudioManager) this.context.getSystemService("audio")).abandonAudioFocus(this);
        }
        callback.invoke(new Object[0]);
    }
}
