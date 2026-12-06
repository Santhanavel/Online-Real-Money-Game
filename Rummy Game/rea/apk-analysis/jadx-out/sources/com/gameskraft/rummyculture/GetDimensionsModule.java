package com.gameskraft.rummyculture;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.preference.PreferenceManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.gameskraft.rummyculture.utils.SharedPreferenceUtil;
import com.xiaomi.clientreport.data.Config;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(name = GetDimensionsModule.NAME)
public class GetDimensionsModule extends ReactContextBaseJavaModule {
    public static final String NAME = "GetDimensions";
    public static boolean isUserLoggedIn = false;
    public float notchHeight;
    ReactApplicationContext rctContext;

    public GetDimensionsModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.notchHeight = 0.0f;
        this.rctContext = reactApplicationContext;
    }

    public static boolean getUserLoggedIn() {
        return isUserLoggedIn;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x009c A[ORIG_RETURN, RETURN] */
    @ReactMethod(isBlockingSynchronousMethod = Config.DEFAULT_EVENT_ENCRYPTED)
    public boolean HasNotch() {
        DisplayCutout displayCutout;
        if (getCurrentActivity() != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                if (getCurrentActivity().getWindowManager() != null && getCurrentActivity().getWindowManager().getDefaultDisplay() != null) {
                    displayCutout = getCurrentActivity().getWindowManager().getDefaultDisplay().getCutout();
                }
            } else if (i >= 28 && getCurrentActivity().getWindow() != null && getCurrentActivity().getWindow().getDecorView() != null && getCurrentActivity().getWindow().getDecorView().getRootWindowInsets() != null) {
                displayCutout = getCurrentActivity().getWindow().getDecorView().getRootWindowInsets().getDisplayCutout();
                if (displayCutout == null) {
                    return getCurrentActivity().getWindow().getDecorView().getRootWindowInsets().hasInsets();
                }
            }
            if (displayCutout != null) {
                return true;
            }
            return false;
        }
        SharedPreferenceUtil.addNewKey(this.rctContext, "shouldEvaluateNotch", "yes");
        displayCutout = null;
        if (displayCutout != null) {
            return true;
        }
        return false;
    }

    @ReactMethod
    public void getDimensions(Promise promise) {
        int i = 0;
        if (getCurrentActivity() != null && getCurrentActivity().getWindowManager() != null && getCurrentActivity().getWindowManager().getDefaultDisplay() != null && getCurrentActivity().getWindow() != null && getCurrentActivity().getWindow().getDecorView() != null) {
            Resources resources = getCurrentActivity().getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", PaymentConstants.SubCategory.LifeCycle.ANDROID);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getCurrentActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i2 = displayMetrics.heightPixels;
            View rootView = getCurrentActivity().getWindow().getDecorView().getRootView();
            Rect rect = new Rect();
            rootView.getWindowVisibleDisplayFrame(rect);
            int height = rootView.getRootView().getHeight() - rect.bottom;
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            if (height != 0 && i2 - rect.bottom != 0) {
                i = dimensionPixelSize;
            }
        }
        promise.resolve(Integer.valueOf(i));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod(isBlockingSynchronousMethod = Config.DEFAULT_EVENT_ENCRYPTED)
    public float getNotchHeight() {
        if (getCurrentActivity() != null && getCurrentActivity().getWindowManager() != null && getCurrentActivity().getWindowManager().getDefaultDisplay() != null && this.notchHeight == 0.0f && Build.VERSION.SDK_INT >= 29) {
            DisplayCutout cutout = getCurrentActivity().getWindowManager().getDefaultDisplay().getCutout();
            if (cutout != null && cutout.getBoundingRects().size() > 0 && cutout.getBoundingRects().get(0) != null) {
                this.notchHeight = cutout.getBoundingRects().get(0).height();
            }
            if (this.notchHeight != 0.0f) {
                try {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getReactApplicationContext());
                    String string = defaultSharedPreferences.getString("notch-height", null);
                    Float fValueOf = Float.valueOf(0.0f);
                    if (string != null) {
                        fValueOf = Float.valueOf(string);
                    }
                    if (fValueOf.floatValue() != 0.0f && this.notchHeight != fValueOf.floatValue()) {
                        return fValueOf.floatValue();
                    }
                    SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
                    editorEdit.putString("notch-height", String.valueOf(this.notchHeight));
                    editorEdit.apply();
                    return this.notchHeight;
                } catch (Exception e2) {
                    Log.d("TAG", "Exception = " + e2.getMessage());
                    return this.notchHeight;
                }
            }
        }
        return this.notchHeight;
    }

    @ReactMethod(isBlockingSynchronousMethod = Config.DEFAULT_EVENT_ENCRYPTED)
    public void setUserLoggedIn(boolean z) {
        isUserLoggedIn = z;
    }
}
