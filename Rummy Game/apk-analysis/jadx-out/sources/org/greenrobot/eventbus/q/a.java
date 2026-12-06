package org.greenrobot.eventbus.q;

import android.util.Log;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.logging.Level;
import org.greenrobot.eventbus.f;

/* JADX INFO: compiled from: AndroidLogger.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f6791b;
    private final String a;

    static {
        boolean z = false;
        try {
            if (Class.forName("android.util.Log") != null) {
                z = true;
            }
        } catch (ClassNotFoundException unused) {
        }
        f6791b = z;
    }

    public a(String str) {
        this.a = str;
    }

    public static boolean c() {
        return f6791b;
    }

    private int d(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            return iIntValue < 500 ? 2 : 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        return iIntValue < 1000 ? 5 : 6;
    }

    @Override // org.greenrobot.eventbus.f
    public void a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(d(level), this.a, str);
        }
    }

    @Override // org.greenrobot.eventbus.f
    public void b(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            Log.println(d(level), this.a, str + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + Log.getStackTraceString(th));
        }
    }
}
