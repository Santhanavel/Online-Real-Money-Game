package com.facebook.react;

import android.view.KeyEvent;
import android.view.View;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.Map;

/* JADX INFO: compiled from: ReactAndroidHWInputDeviceHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static final Map<Integer, String> c;
    private int a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f3025b;

    static {
        com.facebook.react.common.c.b bVarA = com.facebook.react.common.c.a();
        bVarA.b(23, "select");
        bVarA.b(66, "select");
        bVarA.b(62, "select");
        bVarA.b(85, "playPause");
        bVarA.b(89, "rewind");
        bVarA.b(90, "fastForward");
        bVarA.b(19, "up");
        bVarA.b(22, "right");
        bVarA.b(20, "down");
        bVarA.b(21, "left");
        c = bVarA.a();
    }

    h(s sVar) {
        this.f3025b = sVar;
    }

    private void b(String str, int i) {
        c(str, i, -1);
    }

    private void c(String str, int i, int i2) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("eventType", str);
        writableNativeMap.putInt("eventKeyAction", i2);
        if (i != -1) {
            writableNativeMap.putInt("tag", i);
        }
        this.f3025b.l("onHWKeyEvent", writableNativeMap);
    }

    public void a() {
        int i = this.a;
        if (i != -1) {
            b("blur", i);
        }
        this.a = -1;
    }

    public void d(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        int action = keyEvent.getAction();
        if ((action == 1 || action == 0) && c.containsKey(Integer.valueOf(keyCode))) {
            c(c.get(Integer.valueOf(keyCode)), this.a, action);
        }
    }

    public void e(View view) {
        if (this.a == view.getId()) {
            return;
        }
        int i = this.a;
        if (i != -1) {
            b("blur", i);
        }
        this.a = view.getId();
        b("focus", view.getId());
    }
}
