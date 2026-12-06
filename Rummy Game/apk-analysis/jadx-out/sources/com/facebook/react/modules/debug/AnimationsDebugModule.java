package com.facebook.react.modules.debug;

import android.widget.Toast;
import com.facebook.fbreact.specs.NativeAnimationsDebugModuleSpec;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(name = AnimationsDebugModule.NAME)
public class AnimationsDebugModule extends NativeAnimationsDebugModuleSpec {
    protected static final String NAME = "AnimationsDebugModule";
    private final com.facebook.react.modules.debug.c.a mCatalystSettings;
    private b mFrameCallback;

    public AnimationsDebugModule(ReactApplicationContext reactApplicationContext, com.facebook.react.modules.debug.c.a aVar) {
        super(reactApplicationContext);
        this.mCatalystSettings = aVar;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        b bVar = this.mFrameCallback;
        if (bVar != null) {
            bVar.n();
            this.mFrameCallback = null;
        }
    }

    @Override // com.facebook.fbreact.specs.NativeAnimationsDebugModuleSpec
    public void startRecordingFps() {
        com.facebook.react.modules.debug.c.a aVar = this.mCatalystSettings;
        if (aVar == null || !aVar.b()) {
            return;
        }
        if (this.mFrameCallback != null) {
            throw new JSApplicationCausedNativeException("Already recording FPS!");
        }
        b bVar = new b(getReactApplicationContext());
        this.mFrameCallback = bVar;
        bVar.m();
    }

    @Override // com.facebook.fbreact.specs.NativeAnimationsDebugModuleSpec
    public void stopRecordingFps(double d) {
        b bVar = this.mFrameCallback;
        if (bVar == null) {
            return;
        }
        bVar.n();
        b.C0193b c0193bG = this.mFrameCallback.g((long) d);
        if (c0193bG == null) {
            Toast.makeText(getReactApplicationContext(), "Unable to get FPS info", 1);
        } else {
            String str = String.format(Locale.US, "FPS: %.2f, %d frames (%d expected)", Double.valueOf(c0193bG.d), Integer.valueOf(c0193bG.a), Integer.valueOf(c0193bG.c)) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + String.format(Locale.US, "JS FPS: %.2f, %d frames (%d expected)", Double.valueOf(c0193bG.f3069e), Integer.valueOf(c0193bG.f3068b), Integer.valueOf(c0193bG.c)) + "\nTotal Time MS: " + String.format(Locale.US, "%d", Integer.valueOf(c0193bG.f));
            p1.b.d.d.a.b("ReactNative", str);
            Toast.makeText(getReactApplicationContext(), str, 1).show();
        }
        this.mFrameCallback = null;
    }
}
