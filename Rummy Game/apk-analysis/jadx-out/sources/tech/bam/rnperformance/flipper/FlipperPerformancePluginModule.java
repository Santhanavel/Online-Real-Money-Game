package tech.bam.rnperformance.flipper;

import android.os.Handler;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

/* JADX INFO: loaded from: classes4.dex */
@com.facebook.react.x.a.a(name = FlipperPerformancePluginModule.NAME)
public class FlipperPerformancePluginModule extends ReactContextBaseJavaModule {
    public static final String NAME = "FlipperPerformancePlugin";

    public FlipperPerformancePluginModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    private int fibonacci(int i) {
        if (i < 1) {
            return 0;
        }
        if (i <= 2) {
            return 1;
        }
        return fibonacci(i - 1) + fibonacci(i - 2);
    }

    public /* synthetic */ void a(Promise promise, int i) {
        promise.resolve(Integer.valueOf(fibonacci(i)));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void killUIThread(final int i, final Promise promise) {
        new Handler(getReactApplicationContext().getMainLooper()).post(new Runnable() { // from class: tech.bam.rnperformance.flipper.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(promise, i);
            }
        });
    }
}
