package in.juspay.hypersdk.core;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.renderscript.RenderScript;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.webkit.JavascriptInterface;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.browser.customtabs.a;
import androidx.core.content.b;
import com.gameskraft.rummyculture.BuildConfig;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.simpl.android.fingerprint.SimplFingerprint;
import com.simpl.android.fingerprint.SimplFingerprintListener;
import com.visa.SensoryBrandingView;
import in.juspay.hypersdk.HyperFragment;
import in.juspay.hypersdk.R;
import in.juspay.hypersdk.security.EncryptionHelper;
import in.juspay.hypersdk.security.JOSEUtils;
import in.juspay.hypersdk.security.SecurityHelper;
import in.juspay.hypersdk.utils.GPayUtils;
import in.juspay.hypersdk.utils.Utils;
import in.juspay.hypersdk.utils.network.JuspayHttpResponse;
import in.juspay.hypersdk.utils.network.NetUtils;
import in.juspay.mystique.DynamicUI;
import in.juspay.mystique.SwypeLayout;
import in.juspay.vies.VIESSocketFactory;
import in.juspay.widget.qrscanner.com.google.zxing.BarcodeFormat;
import in.juspay.widget.qrscanner.com.google.zxing.EncodeHintType;
import in.juspay.widget.qrscanner.com.google.zxing.ResultPoint;
import in.juspay.widget.qrscanner.com.google.zxing.client.android.BeepManager;
import in.juspay.widget.qrscanner.com.google.zxing.common.BitMatrix;
import in.juspay.widget.qrscanner.com.google.zxing.qrcode.QRCodeWriter;
import in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.BarcodeCallback;
import in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.BarcodeResult;
import in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.CaptureManager;
import in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.DecoratedBarcodeView;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLHandshakeException;
import lib.android.paypal.com.magnessdk.MagnesSDK;
import lib.android.paypal.com.magnessdk.MagnesSettings;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1.c.a.c.c.c;
import p1.c.a.c.c.d;
import p1.c.a.c.c.e;

/* JADX INFO: loaded from: classes3.dex */
public class JBridge extends DuiInterface {
    private static final String LOG_TAG = "JBridge";
    private final int AMAZON_PROCESS_CHARGE_REQUEST_CODE;
    private final int AMAZON_REQUEST_CODE;
    private final int CUSTOMTAB_REQUEST_CODE;
    private final int JUSPAY_LOADER_ID;
    private final int PAYTM_REQUEST_CODE;
    private final int PHONEPE_REQUEST_CODE;
    private Set<String> acceptedCerts;
    private Activity activity;
    private String amazonLinkCallback;
    private BeepManager beepManager;
    private BroadcastReceiver broadcastReceiver;
    private CaptureManager captureManager;
    private e client;
    private TextWatcher expiryTextWatcher;
    private JuspayServices juspayServices;
    private NetUtils netUtils;
    private NetUtils netUtilsSsl;
    private String phonepeTxnCallback;
    private TextWatcher textWatcher;
    UPIUtils upiInterface;
    private SensoryBrandingView viesSensoryBrandingView;

    class MyGestureListener extends GestureDetector.SimpleOnGestureListener {
        final int MIN_DISTANCE = 150;
        String callback;
        float x1;
        float x2;
        float y1;
        float y2;

        MyGestureListener(String str) {
            this.callback = str;
        }

        private void sendCallBack(String str, String str2) {
            JBridge.this.invokeCallbackInDUIWebview(this.callback, str2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f3) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f3) {
            Log.e("TAG", "onScroll-> distanceX :" + f + " \n\t\tdistanceY :" + f3);
            StringBuilder sb = new StringBuilder();
            sb.append(f);
            sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(f3);
            sendCallBack("onScroll", sb.toString());
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return true;
        }
    }

    class MyGestureObject {
        MotionEvent event1;
        MotionEvent event2;

        MyGestureObject(MotionEvent motionEvent, MotionEvent motionEvent2) {
            this.event1 = motionEvent;
            this.event2 = motionEvent2;
        }

        public String toString() {
            String str = "event1:" + this.event1.getX();
            return super.toString();
        }
    }

    public JBridge(JuspayServices juspayServices, Activity activity, HyperFragment hyperFragment) {
        super(juspayServices, activity, hyperFragment);
        this.AMAZON_REQUEST_CODE = 111;
        this.AMAZON_PROCESS_CHARGE_REQUEST_CODE = 112;
        this.PHONEPE_REQUEST_CODE = 113;
        this.PAYTM_REQUEST_CODE = 116;
        this.CUSTOMTAB_REQUEST_CODE = 115;
        this.JUSPAY_LOADER_ID = 898989;
        this.broadcastReceiver = null;
        this.amazonLinkCallback = "";
        this.phonepeTxnCallback = "";
        this.textWatcher = null;
        this.expiryTextWatcher = null;
        this.client = null;
        this.juspayServices = juspayServices;
        this.acceptedCerts = new HashSet();
        this.viesSensoryBrandingView = null;
        this.activity = activity;
        try {
            this.netUtils = new NetUtils(0, 0, false);
            this.netUtilsSsl = new NetUtils(0, 0, true);
        } catch (Exception e2) {
            SdkTracker.trackAndLogBootException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error while instantiating NetUtils", e2);
        }
        this.upiInterface = new UPIUtils() { // from class: in.juspay.hypersdk.core.JBridge.1
            @Override // in.juspay.hypersdk.core.UPIUtils
            public Activity getActivity() {
                return JBridge.this.activity;
            }

            @Override // in.juspay.hypersdk.core.UPIUtils
            public Context getContext() {
                return JBridge.this.activity.getApplicationContext();
            }

            @Override // in.juspay.hypersdk.core.UPIUtils
            public DynamicUI getDynamicUI() {
                return JBridge.this.juspayServices.getDynamicUI();
            }

            @Override // in.juspay.hypersdk.core.UPIUtils
            public HyperFragment getHyperFragment() {
                return JBridge.this.browserFragment;
            }
        };
    }

    public static float dpToPx(float f, Context context) {
        return f * (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    private void drawIcon(final Drawable drawable, final int i) {
        final SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.6
                @Override // java.lang.Runnable
                public void run() {
                    if (JBridge.this.activity == null) {
                        return;
                    }
                    View viewFindViewById = JBridge.this.activity.findViewById(i);
                    ImageView imageView = new ImageView(JBridge.this.activity);
                    imageView.setImageDrawable(drawable);
                    if (viewFindViewById != null) {
                        ((ViewGroup) viewFindViewById).addView(imageView);
                        return;
                    }
                    sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.JBRIDGE, "draw_icon", "No view at " + i + " found to attach the image.");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x0133 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x0159 A[Catch: JSONException -> 0x01a5, TryCatch #1 {JSONException -> 0x01a5, blocks: (B:40:0x0155, B:42:0x0159, B:44:0x0192), top: B:55:0x0155 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0190  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public Drawable generateBackgroundWithShadow(int i, View[] viewArr, JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, JSONArray jSONArray4, JSONArray jSONArray5, JSONArray jSONArray6, JSONArray jSONArray7) {
        View view;
        int i2;
        LayerDrawable layerDrawable;
        int i3;
        int left;
        int top;
        int width;
        int height;
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        View view2 = (View) viewArr[0].getParent();
        View view3 = i == 2 ? (View) view2.getParent() : null;
        int length = jSONArray2.length();
        Drawable[] drawableArr = new Drawable[length];
        int i4 = 0;
        while (i4 < jSONArray2.length()) {
            try {
                view = view3;
                try {
                    float f = jSONArray2.getInt(i4) * ((float) jSONArray7.getDouble(i4));
                    int color = Color.parseColor(jSONArray3.getString(i4));
                    int color2 = Color.parseColor(jSONArray.getString(i4));
                    float[] fArr = new float[8];
                    try {
                        fArr[0] = f;
                        fArr[1] = f;
                        fArr[2] = f;
                        fArr[3] = f;
                        fArr[4] = f;
                        fArr[5] = f;
                        fArr[6] = f;
                        fArr[7] = f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable();
                        shapeDrawable.getPaint().setColor(color2);
                        length = length;
                        try {
                            sdkTracker = sdkTracker;
                            try {
                                shapeDrawable.getPaint().setShadowLayer(f, jSONArray4.getInt(i4) * ((float) jSONArray7.getDouble(i4)), jSONArray5.getInt(i4) * ((float) jSONArray7.getDouble(i4)), color);
                                view2.setLayerType(1, null);
                                shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
                                drawableArr[i4] = shapeDrawable;
                                i4++;
                                view3 = view;
                                length = length;
                                sdkTracker = sdkTracker;
                            } catch (JSONException e2) {
                                e = e2;
                                i2 = length;
                                sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error while generating background for shadow", e);
                                layerDrawable = new LayerDrawable(drawableArr);
                                for (i3 = 0; i3 < i2; i3++) {
                                    try {
                                        left = viewArr[i3].getLeft();
                                        top = viewArr[i3].getTop();
                                        width = view2.getWidth() - viewArr[i3].getRight();
                                        height = view2.getHeight() - viewArr[i3].getBottom();
                                        if (i == 2) {
                                            left += view2.getLeft();
                                            top += view2.getTop();
                                            width += view.getWidth() - view2.getRight();
                                            height += view.getHeight() - view2.getBottom();
                                        }
                                        try {
                                            if (this.activity != null) {
                                                left -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
                                                top -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
                                                width -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
                                                height -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
                                            }
                                            layerDrawable.setLayerInset(i3, left, top, width, height);
                                        } catch (JSONException e3) {
                                            e = e3;
                                            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error while generating background for shadow", e);
                                            return layerDrawable;
                                        }
                                    } catch (JSONException e4) {
                                        e = e4;
                                    }
                                }
                                return layerDrawable;
                            }
                        } catch (JSONException e5) {
                            e = e5;
                            sdkTracker = sdkTracker;
                        }
                    } catch (JSONException e6) {
                        e = e6;
                        sdkTracker = sdkTracker;
                        length = length;
                    }
                } catch (JSONException e7) {
                    e = e7;
                    i2 = length;
                    sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error while generating background for shadow", e);
                    layerDrawable = new LayerDrawable(drawableArr);
                    while (i3 < i2) {
                        left = viewArr[i3].getLeft();
                        top = viewArr[i3].getTop();
                        width = view2.getWidth() - viewArr[i3].getRight();
                        height = view2.getHeight() - viewArr[i3].getBottom();
                        if (i == 2) {
                            left += view2.getLeft();
                            top += view2.getTop();
                            width += view.getWidth() - view2.getRight();
                            height += view.getHeight() - view2.getBottom();
                        }
                        if (this.activity != null) {
                            left -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
                            top -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
                            width -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
                            height -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
                        }
                        layerDrawable.setLayerInset(i3, left, top, width, height);
                    }
                    return layerDrawable;
                }
            } catch (JSONException e8) {
                e = e8;
                view = view3;
            }
        }
        sdkTracker = sdkTracker;
        view = view3;
        i2 = length;
        layerDrawable = new LayerDrawable(drawableArr);
        while (i3 < i2) {
            left = viewArr[i3].getLeft();
            top = viewArr[i3].getTop();
            width = view2.getWidth() - viewArr[i3].getRight();
            height = view2.getHeight() - viewArr[i3].getBottom();
            if (i == 2 && view != null) {
                left += view2.getLeft();
                top += view2.getTop();
                width += view.getWidth() - view2.getRight();
                height += view.getHeight() - view2.getBottom();
            }
            if (this.activity != null) {
                left -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
                top -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
                width -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
                height -= (int) dpToPx(jSONArray6.getInt(i3), this.activity);
            }
            layerDrawable.setLayerInset(i3, left, top, width, height);
        }
        return layerDrawable;
    }

    private a getCustomTabIntent(String str) {
        a.C0022a c0022a = new a.C0022a();
        c0022a.b(Color.parseColor(str));
        return c0022a.a();
    }

    private Map<String, String> getDecodedQueryParameters(String str) {
        if (str == null || str.trim().length() < 1) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            int iIndexOf = str2.indexOf("=");
            map.put(URLDecoder.decode(str2.substring(0, iIndexOf), "UTF-8").trim(), URLDecoder.decode(str2.substring(iIndexOf + 1), "UTF-8").trim());
        }
        return map;
    }

    @JavascriptInterface
    public static String hmacDigest(String str, String str2, String str3) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes("UTF-8"), str3);
            Mac mac = Mac.getInstance(str3);
            mac.init(secretKeySpec);
            byte[] bArrDoFinal = mac.doFinal(str.getBytes("ASCII"));
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDoFinal) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPermissionGranted() {
        return b.a(this.activity, "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DatePickerDialog newDialogWithoutDateField(final String str) {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog.OnDateSetListener onDateSetListener = new DatePickerDialog.OnDateSetListener() { // from class: in.juspay.hypersdk.core.JBridge.8
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                JBridge.this.invokeCallbackInDUIWebview(str, i + "/" + (i2 + 1) + "/" + i3);
            }
        };
        DialogInterface.OnCancelListener onCancelListener = new DialogInterface.OnCancelListener() { // from class: in.juspay.hypersdk.core.JBridge.9
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                JBridge.this.invokeCallbackInDUIWebview(str, "NaN-NaN");
            }
        };
        DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: in.juspay.hypersdk.core.JBridge.10
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                JBridge.this.invokeCallbackInDUIWebview(str, "NaN-NaN");
            }
        };
        if (this.activity == null) {
            return null;
        }
        DatePickerDialog datePickerDialog = new DatePickerDialog(this.activity, 2, onDateSetListener, calendar.get(1), calendar.get(2), calendar.get(5));
        datePickerDialog.setOnCancelListener(onCancelListener);
        datePickerDialog.setOnDismissListener(onDismissListener);
        return datePickerDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openQRScanner(final String str, final String str2) {
        if (this.activity == null || TextUtils.isEmpty(str)) {
            JuspayLogger.e(LOG_TAG, "ERROR: Frame ID null!!");
            return;
        }
        final int i = Integer.parseInt(str);
        JuspayLogger.d(LOG_TAG, "Opening QR Scanner inside Frame with ID :" + i);
        this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.25
            @Override // java.lang.Runnable
            public void run() {
                View decoratedBarcodeView = new DecoratedBarcodeView(JBridge.this.activity);
                decoratedBarcodeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                if (JBridge.this.activity == null) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) JBridge.this.activity.findViewById(i);
                if (viewGroup == null) {
                    JuspayLogger.e(JBridge.LOG_TAG, "Unable to find view with resID - " + str + " : " + i);
                    return;
                }
                viewGroup.addView(decoratedBarcodeView);
                JBridge.this.captureManager = new CaptureManager(JBridge.this.activity, decoratedBarcodeView);
                JBridge.this.captureManager.setBarcodeCallBack(new BarcodeCallback() { // from class: in.juspay.hypersdk.core.JBridge.25.1
                    public void barcodeResult(BarcodeResult barcodeResult) {
                        try {
                            JuspayLogger.d(JBridge.LOG_TAG, "Scanned QR Result: " + barcodeResult.toString());
                            if (JBridge.this.beepManager == null) {
                                JBridge.this.beepManager = new BeepManager(JBridge.this.activity);
                            }
                            JBridge.this.beepManager.setBeepEnabled(true);
                            JBridge.this.beepManager.playBeepSound();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("error", "false");
                            jSONObject.put(Labels.Device.DATA, Base64.encodeToString(barcodeResult.toString().getBytes(), 2));
                            JBridge.this.invokeCallbackInDUIWebview(str2, jSONObject.toString());
                        } catch (Exception unused) {
                            AnonymousClass25 anonymousClass25 = AnonymousClass25.this;
                            JBridge.this.invokeCallbackInDUIWebview(str2, String.format("{\"error\":\"true\",\"data\":\"%s\"}", Base64.encodeToString("unknown_error".getBytes(), 2)));
                        }
                    }

                    public void possibleResultPoints(List<ResultPoint> list) {
                    }
                });
                JBridge.this.captureManager.onResume();
                JBridge.this.captureManager.decode();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void receiverCallback(Intent intent) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            JSONObject jSONObject = new JSONObject();
            String action = intent.getAction();
            if (action == null) {
                throw new Exception("action is null");
            }
            byte b2 = -1;
            int iHashCode = action.hashCode();
            if (iHashCode != -2034547226) {
                if (iHashCode == 1246126982 && action.equals("customtab-result")) {
                    b2 = 1;
                }
            } else if (action.equals("amazonpay-result")) {
                b2 = 0;
            }
            if (b2 != 0) {
                if (b2 == 1) {
                    handleCustomTabResult(intent);
                }
                sdkTracker.trackApiCalls(PaymentConstants.SubCategory.ApiCall.SDK, "error", Labels.SDK.RECEIVER_CALLBACK, null, null, null, null, null, "unknown_intent", null);
            } else {
                jSONObject.put(PaymentConstants.SIGNATURE, intent.getStringExtra(PaymentConstants.SIGNATURE));
                jSONObject.put("status", intent.getStringExtra("status"));
                jSONObject.put("transactionId", intent.getStringExtra("transactionId"));
                jSONObject.put("description", intent.getStringExtra("description"));
                jSONObject.put("orderCurrency", intent.getStringExtra("orderTotalAmount"));
                invokeCallbackInDUIWebview((String) this.listenerMap.get("amazonpay-result-cb"), jSONObject.toString());
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.RECEIVER_CALLBACK, "JSON Exception", e2);
        }
    }

    private int versionCompare(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 1;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int i = 0;
        while (i < strArrSplit.length && i < strArrSplit2.length && strArrSplit[i].equalsIgnoreCase(strArrSplit2[i])) {
            i++;
        }
        return Integer.signum((i >= strArrSplit.length || i >= strArrSplit2.length) ? strArrSplit.length - strArrSplit2.length : Integer.valueOf(strArrSplit[i]).compareTo(Integer.valueOf(strArrSplit2[i])));
    }

    @JavascriptInterface
    public void addCardListener(String str) {
        EditText editText;
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            int i = Integer.parseInt(str);
            if (this.activity == null || (editText = (EditText) this.activity.findViewById(i)) == null || this.listenerMap.containsKey("card_listener")) {
                return;
            }
            this.listenerMap.put("card_listener", Boolean.TRUE);
            if (this.textWatcher != null) {
                editText.removeTextChangedListener(this.textWatcher);
                this.textWatcher = null;
            }
            TextWatcher textWatcher = new TextWatcher() { // from class: in.juspay.hypersdk.core.JBridge.13
                private static final char DIVIDER = ' ';
                private static final int DIVIDER_MODULO = 5;
                private static final int DIVIDER_POSITION = 4;
                private static final int TOTAL_DIGITS = 21;
                private static final int TOTAL_SYMBOLS = 26;

                private String buildCorrectString(char[] cArr, int i2, char c) {
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < cArr.length; i3++) {
                        if (cArr[i3] != 0) {
                            sb.append(cArr[i3]);
                            if (i3 > 0 && i3 < cArr.length - 1 && (i3 + 1) % i2 == 0) {
                                sb.append(c);
                            }
                        }
                    }
                    return sb.toString();
                }

                private char[] getDigitArray(Editable editable, int i2) {
                    char[] cArr = new char[i2];
                    int i3 = 0;
                    for (int i4 = 0; i4 < editable.length() && i3 < i2; i4++) {
                        char cCharAt = editable.charAt(i4);
                        if (Character.isDigit(cCharAt)) {
                            cArr[i3] = cCharAt;
                            i3++;
                        }
                    }
                    return cArr;
                }

                private boolean isInputCorrect(Editable editable, int i2, int i3, char c) {
                    boolean zIsDigit = editable.length() <= i2;
                    for (int i4 = 0; i4 < editable.length(); i4++) {
                        zIsDigit &= (i4 <= 0 || (i4 + 1) % i3 != 0) ? Character.isDigit(editable.charAt(i4)) : c == editable.charAt(i4);
                    }
                    return zIsDigit;
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    if (!isInputCorrect(editable, 26, 5, DIVIDER)) {
                        editable.replace(0, editable.length(), buildCorrectString(getDigitArray(editable, 21), 4, DIVIDER));
                    }
                    HyperFragment hyperFragment = JBridge.this.browserFragment;
                    if (hyperFragment == null || hyperFragment.getDuiInterface() == null) {
                        return;
                    }
                    JBridge.this.browserFragment.getDuiInterface().invokeFnInDUIWebview("executeOnCardNumberChanged", String.valueOf(editable));
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }
            };
            this.textWatcher = textWatcher;
            editText.addTextChangedListener(textWatcher);
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while adding listener for card entry", e2);
        }
    }

    @JavascriptInterface
    public void addCertificates(String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                this.acceptedCerts.add(jSONArray.getString(i));
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while manipulating JSON", e2);
        }
    }

    @JavascriptInterface
    public void addGestureListener(String str, String str2) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            int i = Integer.parseInt(str);
            if (this.activity != null) {
                final View viewFindViewById = this.activity.findViewById(i);
                final GestureDetector gestureDetector = new GestureDetector(this.activity, new MyGestureListener(str2));
                if (viewFindViewById != null) {
                    this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.14
                        @Override // java.lang.Runnable
                        public void run() {
                            viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: in.juspay.hypersdk.core.JBridge.14.1
                                @Override // android.view.View.OnTouchListener
                                public boolean onTouch(View view, MotionEvent motionEvent) {
                                    return gestureDetector.onTouchEvent(motionEvent);
                                }
                            });
                        }
                    });
                } else {
                    sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.JBRIDGE, "addGestureListener", "View with id " + str + " was not found.");
                }
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "error while adding listener for gesture", e2);
        }
    }

    @JavascriptInterface
    public void addOnScrollChangeListener(String str, final String str2) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            int i = Integer.parseInt(str);
            if (this.activity != null) {
                final View viewFindViewById = this.activity.findViewById(i);
                if (viewFindViewById != null) {
                    this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.15
                        @Override // java.lang.Runnable
                        public void run() {
                            viewFindViewById.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: in.juspay.hypersdk.core.JBridge.15.1
                                int oldScrollX = 0;
                                int oldScrollY = 0;

                                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                                public void onScrollChanged() {
                                    int iRound = Math.round(viewFindViewById.getScrollX());
                                    int iRound2 = Math.round(viewFindViewById.getScrollY());
                                    if (iRound == this.oldScrollX && iRound2 == this.oldScrollY) {
                                        return;
                                    }
                                    this.oldScrollX = iRound;
                                    this.oldScrollY = iRound2;
                                    AnonymousClass15 anonymousClass15 = AnonymousClass15.this;
                                    JBridge.this.invokeCallbackInDUIWebview(str2, iRound + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + iRound2);
                                }
                            });
                        }
                    });
                } else {
                    sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.JBRIDGE, "addonscrollchangelistener", "View with id " + str + " was not found.");
                }
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "error while adding listener for scroll", e2);
        }
    }

    @JavascriptInterface
    @Deprecated
    public void amazonNonTokenPay(String str, String str2) {
        launchCustomTab(str, str2);
    }

    @JavascriptInterface
    public void amazonPayProcessCharge(String str, String str2, String str3) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            if (this.browserFragment == null || this.browserFragment.getContext() == null) {
                return;
            }
            registerReceiver("amazonpay-result");
            this.listenerMap.put("amazonpay-result-cb", str3);
            Intent intent = new Intent(this.activity, (Class<?>) CompletionActivity.class);
            intent.putExtra(PaymentConstants.LogCategory.ACTION, "COMPLETION");
            Intent intent2 = new Intent(this.activity, (Class<?>) CompletionActivity.class);
            intent2.putExtra(PaymentConstants.LogCategory.ACTION, "CANCEL");
            int i = Build.VERSION.SDK_INT >= 23 ? 67108864 : 0;
            PendingIntent activity = PendingIntent.getActivity(this.browserFragment.getContext(), 0, intent, i);
            PendingIntent activity2 = PendingIntent.getActivity(this.browserFragment.getContext(), 0, intent2, i);
            a.C0022a c0022a = new a.C0022a();
            c0022a.b(-16777216);
            com.amazon.apay.hardened.a.b.c(com.amazon.apay.hardened.external.model.a.b(this.browserFragment.getContext(), str2, activity, activity2, c0022a.a()), str);
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.AMAZON_UTILS, "Process Charge Exception", e2);
            unRegisterReceiver();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(PaymentConstants.SIGNATURE, "");
                jSONObject.put("status", "");
                jSONObject.put("transactionId", "");
                jSONObject.put("verificationOperationName", "");
                jSONObject.put("verificationParameters", "");
                invokeCallbackInDUIWebview(str3, jSONObject.toString());
            } catch (Exception e3) {
                sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.AMAZON_UTILS, "JSON Exception", e3);
            }
        }
    }

    @JavascriptInterface
    public void blurBackground(String str, String str2, final int i) {
        if (Utils.isUiFeatureEnabled(this.juspayServices, "blurBackground")) {
            final RenderScript renderScriptCreate = RenderScript.create(this.activity);
            Activity activity = this.activity;
            if (activity == null) {
                return;
            }
            final View viewFindViewById = activity.findViewById(Integer.parseInt(str));
            final View viewFindViewById2 = this.activity.findViewById(Integer.parseInt(str2));
            try {
                this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.23
                    @Override // java.lang.Runnable
                    public void run() {
                        new BlurProcessor(renderScriptCreate, i, JBridge.this.activity).blurView(viewFindViewById, viewFindViewById2);
                    }
                });
            } catch (Exception unused) {
            }
        }
    }

    @JavascriptInterface
    public void callAPI(final String str, final String str2, final String str3, final String str4, final boolean z, boolean z2, final String str5) {
        final SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        final DynamicUI dynamicUI = this.juspayServices.getDynamicUI();
        final Long lValueOf = Long.valueOf(System.currentTimeMillis());
        sdkTracker.trackApiCalls(PaymentConstants.SubCategory.ApiCall.NETWORK, "info", Labels.Network.BEFORE_REQUEST, null, str2, lValueOf, null, JSONObject.NULL, null, str);
        final NetUtils netUtils = z2 ? this.netUtilsSsl : this.netUtils;
        if (z2) {
            try {
                netUtils.setSslSocketFactory(new VIESSocketFactory(this.acceptedCerts).a());
            } catch (Exception e2) {
                JuspayLogger.e(LOG_TAG, "Exception: ", e2);
            }
        }
        AsyncTask<Object, Object, Object> asyncTask = new AsyncTask<Object, Object, Object>() { // from class: in.juspay.hypersdk.core.JBridge.7
            private HashMap<String, String> toMap(String str6) {
                HashMap<String, String> map = new HashMap<>();
                try {
                    JSONObject jSONObject = new JSONObject(str6);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject.getString(next));
                    }
                    return map;
                } catch (JSONException unused) {
                    JBridge.this.juspayServices.sdkDebug(JBridge.LOG_TAG, "Not a json string. Passing as such");
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: doInBackground, reason: merged with bridge method [inline-methods] */
            public Object doInBackground2(Object[] objArr) {
                try {
                    HashMap<String, String> map = toMap(str4);
                    HashMap<String, String> map2 = z ? toMap(str3) : null;
                    if ("GET".equals(str)) {
                        return new JuspayHttpResponse(netUtils.doGet(str2, map, map2));
                    }
                    if ("HEAD".equals(str)) {
                        return new JuspayHttpResponse(netUtils.doHead(str2, map, map2));
                    }
                    if ("POST".equals(str)) {
                        return map2 == null ? new JuspayHttpResponse(netUtils.postUrl(new URL(str2), map, str3)) : new JuspayHttpResponse(netUtils.postUrl(new URL(str2), map, map2));
                    }
                    if ("DELETE".equals(str)) {
                        return map2 == null ? new JuspayHttpResponse(netUtils.deleteUrl(new URL(str2), map, str3)) : new JuspayHttpResponse(netUtils.deleteUrl(new URL(str2), map, map2));
                    }
                    if (!"PUT".equals(str) || JBridge.this.activity == null) {
                        return null;
                    }
                    return new JuspayHttpResponse(NetUtils.doPut(JBridge.this.activity.getApplicationContext(), new URL(str2), str3.getBytes(), map, netUtils));
                } catch (SSLHandshakeException unused) {
                    return new JuspayHttpResponse(-2, "SSL Handshake Failed".getBytes(), null);
                } catch (IOException e3) {
                    sdkTracker.trackAndLogException(JBridge.LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.NETWORK, Labels.Network.NETWORK_CALL, "Exception while calling api", e3);
                    return new JuspayHttpResponse(-1, "Network Error".getBytes(), null);
                } catch (Exception e4) {
                    sdkTracker.trackAndLogException(JBridge.LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.NETWORK, Labels.Network.NETWORK_CALL, "Exception while calling api", e4);
                    return new JuspayHttpResponse(-1, e4.getLocalizedMessage().getBytes(), null);
                }
            }

            @Override // android.os.AsyncTask
            protected void onPostExecute(Object obj) {
                String str6;
                DynamicUI dynamicUI2;
                String strEncodeToString;
                String strReplace;
                if (obj != null) {
                    JuspayHttpResponse juspayHttpResponse = (JuspayHttpResponse) obj;
                    if (juspayHttpResponse.responsePayload != null) {
                        sdkTracker.trackApiCalls(PaymentConstants.SubCategory.ApiCall.NETWORK, "info", Labels.Network.NETWORK_CALL, Integer.valueOf(juspayHttpResponse.responseCode), str2, lValueOf, Long.valueOf(System.currentTimeMillis()), str3, new String(juspayHttpResponse.responsePayload), str);
                    } else {
                        sdkTracker.trackApiCalls(PaymentConstants.SubCategory.ApiCall.NETWORK, "info", Labels.Network.NETWORK_CALL, Integer.valueOf(juspayHttpResponse.responseCode), str2, lValueOf, Long.valueOf(System.currentTimeMillis()), str3, null, str);
                    }
                    int i = juspayHttpResponse.responseCode;
                    String strEncodeToString2 = "";
                    if (i == -1 || i == -2) {
                        byte[] bytes = "{}".getBytes();
                        String strEncodeToString3 = Base64.encodeToString(bytes, 2);
                        try {
                            str6 = String.format("window.callUICallback('%s','%s','%s','%s','%s','%s', '%s');", str5, "failure", strEncodeToString3, Integer.valueOf(juspayHttpResponse.responseCode), Base64.encodeToString(str2.getBytes(), 2), "", URLEncoder.encode(bytes.toString(), "UTF-8").replace("+", "%20"));
                        } catch (UnsupportedEncodingException unused) {
                            str6 = String.format("window.callUICallback('%s','%s','%s','%s','%s');", str5, "failure", strEncodeToString3, Integer.valueOf(juspayHttpResponse.responseCode), Base64.encodeToString(str2.getBytes(), 2));
                        }
                        dynamicUI2 = dynamicUI;
                        if (dynamicUI2 == null) {
                            return;
                        }
                    } else {
                        if (juspayHttpResponse.responsePayload == null) {
                            strEncodeToString = "";
                            strReplace = strEncodeToString;
                        } else {
                            String str7 = new String(juspayHttpResponse.responsePayload);
                            try {
                                String string = new JSONObject(str7).toString();
                                JBridge.this.juspayServices.sdkDebug("message", string);
                                strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
                                strReplace = URLEncoder.encode(string, "UTF-8").replace("+", "%20");
                            } catch (Exception e3) {
                                strEncodeToString = Base64.encodeToString(str7.getBytes(), 2);
                                try {
                                    strReplace = URLEncoder.encode(str7, "UTF-8").replace("+", "%20");
                                } catch (Exception unused2) {
                                    strReplace = "";
                                }
                                JuspayLogger.e(JBridge.LOG_TAG, "This happened: ", e3);
                            }
                        }
                        JBridge.this.juspayServices.sdkDebug("Response inserted: ", strEncodeToString + " " + juspayHttpResponse.responseCode);
                        if (juspayHttpResponse.headers != null) {
                            JSONObject jSONObject = new JSONObject();
                            for (Map.Entry<String, List<String>> entry : juspayHttpResponse.headers.entrySet()) {
                                try {
                                    jSONObject.put(entry.getKey(), new JSONArray((Collection) entry.getValue()));
                                } catch (Exception unused3) {
                                }
                            }
                            try {
                                JBridge.this.juspayServices.sdkDebug("headers", jSONObject.toString());
                                strEncodeToString2 = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
                            } catch (Exception e4) {
                                JuspayLogger.e(JBridge.LOG_TAG, "This happened: ", e4);
                            }
                        }
                        JBridge.this.juspayServices.sdkDebug("Headers inserted: ", strEncodeToString2 + " " + juspayHttpResponse.responseCode);
                        str6 = String.format("window.callUICallback('%s','%s','%s','%s','%s','%s', '%s');", str5, "success", strEncodeToString, Integer.valueOf(juspayHttpResponse.responseCode), Base64.encodeToString(str2.getBytes(), 2), strEncodeToString2, strReplace);
                        JBridge.this.juspayServices.sdkDebug("Js inserted: ", str6);
                        dynamicUI2 = dynamicUI;
                        if (dynamicUI2 == null) {
                            return;
                        }
                    }
                } else {
                    sdkTracker.trackApiCalls(PaymentConstants.SubCategory.ApiCall.NETWORK, "info", Labels.Network.NETWORK_CALL, -1, str2, lValueOf, Long.valueOf(System.currentTimeMillis()), str3, "failure", str);
                    str6 = String.format("window.callUICallback('%s','%s','%s','%s','%s','%s');", str5, "failure", Base64.encodeToString("{}".getBytes(), 2), -1, Base64.encodeToString(str2.getBytes(), 2), "%7B%7D");
                    dynamicUI2 = dynamicUI;
                    if (dynamicUI2 == null) {
                        return;
                    }
                }
                dynamicUI2.addJsToWebView(str6);
            }
        };
        if (Build.VERSION.SDK_INT >= 11) {
            asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
        } else {
            asyncTask.execute(null, null, null);
        }
    }

    @JavascriptInterface
    public boolean checkAmazonApiKey() {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            return Arrays.asList(this.browserFragment != null ? this.browserFragment.getResources().getAssets().list("") : new String[0]).contains("api_key.txt");
        } catch (IOException e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.AMAZON_UTILS, "Check Api Key Exception", e2);
            return false;
        }
    }

    @JavascriptInterface
    public void checkAmazonNonTokenSdk(String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            Class.forName("androidx.browser.customtabs.a");
            invokeCallbackInDUIWebview(str, "true");
        } catch (ClassNotFoundException e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.AMAZON_UTILS, "Amazon Sdk Not found Exception", e2);
            invokeCallbackInDUIWebview(str, "false");
        }
    }

    @JavascriptInterface
    public void checkAmazonSdk(String str) {
        invokeCallbackInDUIWebview(str, String.valueOf(checkAmazonSdk()));
    }

    @JavascriptInterface
    public boolean checkAmazonSdk() {
        if (!checkAmazonApiKey()) {
            return false;
        }
        try {
            Class.forName("com.amazon.apay.hardened.a.b");
            Class.forName("androidx.browser.customtabs.a");
            Class.forName("com.amazon.identity.auth.device.AuthError");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @JavascriptInterface
    public boolean checkCLLibrary() {
        try {
            Class.forName("org.npci.upi.security.services.CLRemoteResultReceiver");
            Class.forName("org.npci.upi.security.services.CLServices");
            Class.forName("org.npci.upi.security.services.ServiceConnectionStatusNotifier");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @JavascriptInterface
    public boolean checkCustomTabs() {
        try {
            Class.forName("androidx.browser.customtabs.a");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @JavascriptInterface
    @Deprecated
    public void checkPaypalMagnesSdk(String str) {
        invokeCallbackInDUIWebview(str, String.valueOf(checkPaypalMagnesSdk()));
    }

    @JavascriptInterface
    public boolean checkPaypalMagnesSdk() {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            Class.forName("lib.android.paypal.com.magnessdk.MagnesResult");
            Class.forName("lib.android.paypal.com.magnessdk.MagnesSDK");
            return true;
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.PAYPAL_UTILS, "Paypal magnes sdk not found Exception", e2);
            return false;
        }
    }

    @JavascriptInterface
    @Deprecated
    public void checkPhonePeSdk(String str) {
        invokeCallbackInDUIWebview(str, String.valueOf(checkPhonePeSdk()));
    }

    @JavascriptInterface
    public boolean checkPhonePeSdk() {
        try {
            Class.forName("com.phonepe.android.sdk.api.PhonePe");
            Class.forName("com.phonepe.android.sdk.api.PhonePeInitException");
            Class.forName("com.phonepe.android.sdk.api.builders.TransactionRequestBuilder");
            Class.forName("com.phonepe.android.sdk.base.model.TransactionRequest");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @JavascriptInterface
    public boolean checkQRScannerLibrary() {
        try {
            Class.forName("in.juspay.widget.qrscanner.com.google.zxing.BarcodeFormat");
            Class.forName("in.juspay.widget.qrscanner.com.google.zxing.EncodeHintType");
            Class.forName("in.juspay.widget.qrscanner.com.google.zxing.ResultPoint");
            Class.forName("in.juspay.widget.qrscanner.com.google.zxing.client.android.BeepManager");
            Class.forName("in.juspay.widget.qrscanner.com.google.zxing.common.BitMatrix");
            Class.forName("in.juspay.widget.qrscanner.com.google.zxing.qrcode.QRCodeWriter");
            Class.forName("in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.BarcodeCallback");
            Class.forName("in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.BarcodeResult");
            Class.forName("in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.CaptureManager");
            Class.forName("in.juspay.widget.qrscanner.com.journeyapps.barcodescanner.DecoratedBarcodeView");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @JavascriptInterface
    public void createKeyStoreEntry(String str, String str2, String str3, String str4) {
        String string;
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                SecurityHelper.createKeys(this.activity, str, str2);
                invokeCallbackInDUIWebview(str3, "");
                return;
            } catch (Exception e2) {
                sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while trying to create keys", e2);
                string = e2.toString();
            }
        } else {
            string = "SDK 18+ required";
        }
        invokeCallbackInDUIWebview(str4, string);
    }

    @JavascriptInterface
    public int cursorPosition(int i) {
        EditText editText;
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            if (this.activity == null || (editText = (EditText) this.activity.findViewById(i)) == null) {
                return 0;
            }
            return editText.getSelectionStart();
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Cursor Position Exception", e2);
            return 0;
        }
    }

    public long dateToMillisecond(String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(str).getTime();
        } catch (ParseException e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error in date to millis", e2);
            return 0L;
        }
    }

    @JavascriptInterface
    public boolean doesPhonePeAppExist(String str) {
        long j;
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        PackageInfo packageInfo = null;
        try {
            packageInfo = this.browserFragment.getContext().getPackageManager().getPackageInfo(str, 1);
            j = packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.PHONEPE_UTILS, "Failed to get phonepe package name", e2);
            j = -1;
            packageInfo = packageInfo;
        }
        return packageInfo != null && j > 94033;
    }

    @JavascriptInterface
    public boolean doesSimplExist() {
        try {
            Class.forName("com.simpl.android.fingerprint.SimplFingerprint");
            Class.forName("com.simpl.android.fingerprint.SimplFingerprintListener");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @JavascriptInterface
    public void drawAppIcon(String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            if (this.browserFragment != null) {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    PackageManager packageManager = this.browserFragment.getAttachedActivity().getPackageManager();
                    drawIcon(packageManager.getApplicationInfo(jSONObject.getString("packageName"), 0).loadIcon(packageManager), Integer.parseInt(jSONObject.getString("id")));
                }
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error happened while parsing json", e2);
        }
    }

    @JavascriptInterface
    public void duiAmazonLinkStatus(String str) {
        invokeCallbackInDUIWebview(this.amazonLinkCallback, str);
    }

    @JavascriptInterface
    public String encryptRSA(String str, String str2) {
        byte[] bArrEncryptRSAHelper = encryptRSAHelper(str, str2);
        return bArrEncryptRSAHelper == null ? "" : Base64.encodeToString(bArrEncryptRSAHelper, 2);
    }

    public byte[] encryptRSAHelper(String str, String str2) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replace("-----BEGIN PUBLIC KEY-----\n", "").replace("-----END PUBLIC KEY-----", ""), 0)));
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, publicKeyGeneratePublic);
            return cipher.doFinal(str2.getBytes());
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception when encrypting using RSA", e2);
            return null;
        }
    }

    @Override // in.juspay.hypersdk.core.HyperJsInterface
    @JavascriptInterface
    public void exitApp(int i, String str) {
        SwypeLayout.clear();
        super.exitApp(i, str);
    }

    @JavascriptInterface
    public void expiry(String str) {
        final SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            EditText editText = this.activity != null ? (EditText) this.activity.findViewById(Integer.parseInt(str)) : null;
            if (editText != null && !this.listenerMap.containsKey("delta_expiry")) {
                if (this.expiryTextWatcher != null) {
                    editText.removeTextChangedListener(this.expiryTextWatcher);
                }
                this.listenerMap.put("delta_expiry", Boolean.TRUE);
                TextWatcher textWatcher = new TextWatcher() { // from class: in.juspay.hypersdk.core.JBridge.12
                    int initialLen;

                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable editable) {
                        try {
                            if (!match(editable.toString()) && (editable.length() != 2 || this.initialLen != 3)) {
                                StringBuilder sb = new StringBuilder();
                                for (int i = 0; i < editable.length(); i++) {
                                    char cCharAt = editable.charAt(i);
                                    if (Character.isDigit(cCharAt)) {
                                        sb.append(cCharAt);
                                        if (sb.length() == 4) {
                                            break;
                                        }
                                    }
                                }
                                if (sb.length() == 1 && sb.charAt(0) > '1') {
                                    sb.insert(0, '0');
                                }
                                if (sb.length() == 2 && ((sb.charAt(0) == '1' && sb.charAt(1) > '2') || (sb.charAt(0) == '0' && sb.charAt(1) == '0'))) {
                                    sb.replace(1, 2, "");
                                }
                                if (sb.length() >= 2) {
                                    sb.insert(2, '/');
                                }
                                editable.replace(0, editable.length(), sb.toString());
                                if (JBridge.this.browserFragment == null || JBridge.this.browserFragment.getDuiInterface() == null) {
                                    return;
                                }
                                JBridge.this.browserFragment.getDuiInterface().invokeFnInDUIWebview("executeExpiry", sb.toString());
                                return;
                            }
                            if (JBridge.this.browserFragment == null || JBridge.this.browserFragment.getDuiInterface() == null) {
                                return;
                            }
                            JBridge.this.browserFragment.getDuiInterface().invokeFnInDUIWebview("executeExpiry", editable.toString());
                        } catch (Exception e2) {
                            sdkTracker.trackAndLogException(JBridge.LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception happened in afterTextChanged", e2);
                        }
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                        this.initialLen = charSequence.length();
                    }

                    public boolean match(String str2) {
                        if (str2 == null) {
                            return false;
                        }
                        if (str2.length() == 1 && Character.isDigit(str2.charAt(0)) && str2.charAt(0) > '1') {
                            return false;
                        }
                        for (int i = 0; i < str2.length(); i++) {
                            if (i != 2 && !Character.isDigit(str2.charAt(i))) {
                                return false;
                            }
                            if (i == 2 && str2.charAt(i) != '/') {
                                return false;
                            }
                        }
                        return str2.length() != 2 && str2.length() <= 5;
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    }
                };
                this.expiryTextWatcher = textWatcher;
                editText.addTextChangedListener(textWatcher);
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while adding listener for expiry", e2);
        }
    }

    @JavascriptInterface
    public String findApps(String str) {
        Throwable th;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        Context applicationContext = JuspayCoreLib.getApplicationContext();
        if (applicationContext == null) {
            return "[]";
        }
        PackageManager packageManager = applicationContext.getPackageManager();
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        Collections.sort(listQueryIntentActivities, new ResolveInfo.DisplayNameComparator(packageManager));
        JSONArray jSONArray = new JSONArray();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            JSONObject jSONObject = new JSONObject();
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(resolveInfo.activityInfo.packageName, 0);
                jSONObject.put("packageName", applicationInfo.packageName);
                jSONObject.put("appName", packageManager.getApplicationLabel(applicationInfo));
                jSONArray.put(jSONObject);
            } catch (PackageManager.NameNotFoundException e2) {
                th = e2;
                str2 = LOG_TAG;
                str3 = PaymentConstants.LogCategory.ACTION;
                str4 = PaymentConstants.SubCategory.Action.SYSTEM;
                str5 = Labels.System.JBRIDGE;
                str6 = "Error while searching for the app";
                sdkTracker.trackAndLogException(str2, str3, str4, str5, str6, th);
            } catch (JSONException e3) {
                th = e3;
                str2 = LOG_TAG;
                str3 = PaymentConstants.LogCategory.ACTION;
                str4 = PaymentConstants.SubCategory.Action.SYSTEM;
                str5 = Labels.System.JBRIDGE;
                str6 = "Error While add to json";
                sdkTracker.trackAndLogException(str2, str3, str4, str5, str6, th);
            }
        }
        return jSONArray.toString();
    }

    @JavascriptInterface
    public void generateQRCode(String str, String str2, int i, int i2, final String str3) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            int i3 = Integer.parseInt(str2);
            if (this.activity == null) {
                return;
            }
            final ImageView imageView = (ImageView) this.activity.findViewById(i3);
            if (imageView == null) {
                JuspayLogger.e(LOG_TAG, "Unable to find view with resID - " + str2 + " : " + i3);
                return;
            }
            HashMap map = new HashMap();
            map.put(EncodeHintType.MARGIN, Integer.valueOf(i2));
            final BitMatrix bitMatrixEncode = new QRCodeWriter().encode(str, BarcodeFormat.QR_CODE, i, i, map);
            final int width = bitMatrixEncode.getWidth();
            final int height = bitMatrixEncode.getHeight();
            this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.28
                @Override // java.lang.Runnable
                public void run() {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
                    for (int i4 = 0; i4 < width; i4++) {
                        for (int i5 = 0; i5 < height; i5++) {
                            bitmapCreateBitmap.setPixel(i4, i5, bitMatrixEncode.get(i4, i5) ? -16777216 : -1);
                        }
                    }
                    imageView.setImageBitmap(bitmapCreateBitmap);
                    JBridge.this.invokeCallbackInDUIWebview(str3, "SUCCESS");
                }
            });
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while generating QR Code", e2);
            invokeCallbackInDUIWebview(str3, "FAILURE");
        }
    }

    @JavascriptInterface
    public String getBuildInfo() {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("BOARD", Build.BOARD);
            jSONObject.put("BRAND", Build.BRAND);
            jSONObject.put("CPU_ABI", Build.CPU_ABI);
            jSONObject.put("CPU_ABI2", Build.CPU_ABI2);
            jSONObject.put("DEVICE", Build.DEVICE);
            jSONObject.put("DISPLAY", Build.DISPLAY);
            jSONObject.put("FINGERPRINT", Build.FINGERPRINT);
            jSONObject.put("HARDWARE", Build.HARDWARE);
            jSONObject.put("HOST", Build.HOST);
            jSONObject.put("ID", Build.ID);
            jSONObject.put("MANUFACTURER", Build.MANUFACTURER);
            jSONObject.put("MODEL", Build.MODEL);
            jSONObject.put("PRODUCT", Build.PRODUCT);
            jSONObject.put("RADIO", Build.getRadioVersion());
            jSONObject.put("TAGS", Build.TAGS);
            jSONObject.put("TIME", Build.TIME);
            jSONObject.put("USER", Build.USER);
            if (Build.VERSION.SDK_INT >= 21) {
                jSONObject.put("SUPPORTED_32_BIT_ABIS", new JSONArray(Build.SUPPORTED_32_BIT_ABIS));
                jSONObject.put("SUPPORTED_64_BIT_ABIS", new JSONArray(Build.SUPPORTED_64_BIT_ABIS));
                jSONObject.put("SUPPORTED_ABIS", new JSONArray(Build.SUPPORTED_ABIS));
            }
            JSONObject jSONObject2 = new JSONObject();
            if (Build.VERSION.SDK_INT >= 23) {
                jSONObject2.put("BASE_OS", Build.VERSION.BASE_OS);
                jSONObject2.put("INCREMENTAL", Build.VERSION.INCREMENTAL);
                jSONObject2.put("PREVIEW_SDK_INT", Build.VERSION.PREVIEW_SDK_INT);
                jSONObject2.put("SECURITY_PATCH", Build.VERSION.SECURITY_PATCH);
            }
            jSONObject2.put("RELEASE", Build.VERSION.RELEASE);
            jSONObject2.put("SDK_INT", Build.VERSION.SDK_INT);
            jSONObject.put("VERSION", jSONObject2);
            return jSONObject.toString();
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception fetching build info", e2);
            return "";
        }
    }

    @JavascriptInterface
    public float getDensity() {
        return this.activity.getResources().getDisplayMetrics().densityDpi / 160;
    }

    @JavascriptInterface
    public String getDeviceDetails() {
        Activity activity = this.activity;
        if (activity == null || activity.getApplicationContext() == null) {
            return null;
        }
        return Base64.encodeToString(this.upiInterface.getDeviceDetails().getBytes(), 2);
    }

    @JavascriptInterface
    @SuppressLint({"HardwareIds"})
    public String getDeviceInfo() {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        JSONObject sessionData = this.juspayServices.getSessionInfo().getSessionData();
        try {
            sessionData.put("android_id_raw", Settings.Secure.getString(this.activity.getContentResolver(), "android_id"));
            return sessionData.toString();
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while extracting android id", e2);
            return getSessionInfo();
        }
    }

    @JavascriptInterface
    public void getKeyStorePublicKey(String str, String str2, String str3) {
        try {
            invokeCallbackInDUIWebview(str2, Base64.encodeToString(SecurityHelper.getKeyPair(str).getPublic().getEncoded(), 2));
        } catch (Exception e2) {
            invokeCallbackInDUIWebview(str3, e2.toString());
        }
    }

    public NetUtils getNetUtils(boolean z) {
        return z ? this.netUtilsSsl : this.netUtils;
    }

    @JavascriptInterface
    @Deprecated
    public void getPackageName(String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            invokeCallbackInDUIWebview(str, this.browserFragment.getContext().getPackageName());
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "NULL Pointer Exception while getting package name", e2);
            invokeCallbackInDUIWebview(str, "ERROR");
        }
    }

    @JavascriptInterface
    public String getPayPalRiskId() {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            MagnesSDK.getInstance().setUp(new MagnesSettings.Builder(this.activity).build());
            return MagnesSDK.getInstance().collectAndSubmit(this.activity).getPaypalClientMetaDataId();
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.PAYPAL_UTILS, "Exception at RiskId", e2);
            return "ERROR";
        }
    }

    @JavascriptInterface
    @Deprecated
    public void getPayPalRiskId(String str) {
        invokeCallbackInDUIWebview(str, getPayPalRiskId());
    }

    public HyperFragment getPaymentFragment() {
        return this.browserFragment;
    }

    @JavascriptInterface
    public long getPhonePeVersionCode(String str) {
        PackageManager packageManager = this.activity.getPackageManager();
        if (!doesPhonePeAppExist(str)) {
            return -1L;
        }
        try {
            return packageManager.getPackageInfo(str, 1).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e(LOG_TAG, String.format("failed to get package info for package name = {%s}, exception message = {%s}", str, e2.getMessage()));
            return -1L;
        }
    }

    @JavascriptInterface
    public String getResourceByName(String str, String str2, String str3) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        Activity activity = this.activity;
        if (activity == null) {
            return "0";
        }
        try {
            int identifier = activity.getResources().getIdentifier(str, str2, str3);
            return identifier > 0 ? super.getResourceById(identifier) : "0";
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Get Resource Exception", e2);
            return "0";
        }
    }

    @JavascriptInterface
    public String getSHA256Hash(String str) {
        if (str == null) {
            return null;
        }
        SdkTracker sdkTracker = this.browserFragment.getJuspayServices().getSdkTracker();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            String strBytesToHexString = EncryptionHelper.bytesToHexString(messageDigest.digest());
            JuspayLogger.d(LOG_TAG, "result is " + strBytesToHexString);
            return strBytesToHexString;
        } catch (NoSuchAlgorithmException e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception caught trying to SHA-256 hash", e2);
            return null;
        }
    }

    @JavascriptInterface
    public String getSIMOperators() {
        Activity activity = this.activity;
        if (activity == null || activity.getApplicationContext() == null) {
            return null;
        }
        return Base64.encodeToString(this.upiInterface.getSIMOperators().getBytes(), 2);
    }

    @JavascriptInterface
    public void getSimplFingerPrint(String str, String str2, String str3, final String str4) {
        Activity activity = this.activity;
        if (activity == null) {
            invokeCallbackInDUIWebview(str4, "{\"error\":\"activity_not_present\"");
        } else {
            SimplFingerprint.init(activity, str, str2);
            SimplFingerprint.getInstance().generateFingerprint(new SimplFingerprintListener() { // from class: in.juspay.hypersdk.core.JBridge.5
                public void fingerprintData(String str5) {
                    JBridge.this.invokeCallbackInDUIWebview(str4, str5);
                }
            });
        }
    }

    @JavascriptInterface
    public String getStatusBarHeight(String str, String str2, String str3) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        Activity activity = this.activity;
        if (activity == null) {
            return "0";
        }
        try {
            int identifier = activity.getResources().getIdentifier(str, str2, str3);
            if (identifier <= 0) {
                return "0";
            }
            return "" + this.activity.getResources().getDimensionPixelSize(identifier);
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Get Resource Exception", e2);
            return "0";
        }
    }

    @JavascriptInterface
    public void gpay_isReadyToPay(String str, final String str2, final String str3) {
        final SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            final JSONObject jSONObject = new JSONObject();
            GPayUtils.isReady(this.juspayServices, str, new Handler.Callback() { // from class: in.juspay.hypersdk.core.JBridge.17
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    if (message.what == PaymentConstants.GPAY_CONSTANT) {
                        try {
                            Bundle data = message.getData();
                            if (data.getBoolean("error")) {
                                jSONObject.put("inAppSdk", false);
                                JBridge.this.invokeCallbackInDUIWebview(str3, data.getString("error_msg"));
                            } else {
                                jSONObject.put("inAppSdk", data.getBoolean("in_app_sdk"));
                                jSONObject.put("upiIntent", data.getBoolean("upi_intent"));
                                jSONObject.put("inAppSupported", data.getBoolean("in_app_supported"));
                                JBridge.this.invokeCallbackInDUIWebview(str2, jSONObject.toString());
                            }
                        } catch (Exception e2) {
                            sdkTracker.trackAndLogException(JBridge.LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.GPAY_UTILS, "Error while checking GPay isReadyToPay", e2);
                            JBridge.this.invokeCallbackInDUIWebview(str3, e2.toString());
                        }
                    }
                    return false;
                }
            });
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.GPAY_UTILS, "Error while checking GPay isReadyToPay", e2);
            invokeCallbackInDUIWebview(str3, e2.toString());
        }
    }

    @JavascriptInterface
    public void gpay_startInAppPayment(String str, String str2) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            if (this.browserFragment != null) {
                GPayUtils.pay(this.browserFragment, str);
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.GPAY_UTILS, "Error while making GPay payment", e2);
            invokeFnInDUIWebview(str2, e2.toString());
        }
    }

    public void handleCustomTabResult(Intent intent) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            if (intent != null) {
                invokeCallbackInDUIWebview((String) this.listenerMap.get("customtab-result-cb"), Utils.toJSON(intent.getExtras()).toString());
            } else {
                invokeCallbackInDUIWebview((String) this.listenerMap.get("customtab-result-cb"), "{}");
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.CUSTOM_TAB, "JSON Exception", e2);
            invokeCallbackInDUIWebview((String) this.listenerMap.get("customtab-result-cb"), "{}");
        }
    }

    @JavascriptInterface
    public void handlePhonepayActivityResult(String str) {
        String str2 = this.phonepeTxnCallback;
        if (str2 != null) {
            invokeCallbackInDUIWebview(str2, str);
        }
    }

    @JavascriptInterface
    public void hideJuspayLoader(final String str) {
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.4
                @Override // java.lang.Runnable
                public void run() {
                    View viewFindViewById;
                    if (JBridge.this.activity == null || (viewFindViewById = JBridge.this.activity.findViewById(898989)) == null) {
                        return;
                    }
                    int i = RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
                    float f = 1.0f;
                    float f3 = 0.0f;
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        i = Integer.parseInt(jSONObject.optString("animationDuration", "1000"));
                        f = Float.parseFloat(jSONObject.optString("startAlpha", "1.0"));
                        f3 = Float.parseFloat(jSONObject.optString("endAlpha", "0.0"));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    AlphaAnimation alphaAnimation = new AlphaAnimation(f, f3);
                    alphaAnimation.setInterpolator(new AccelerateInterpolator());
                    alphaAnimation.setDuration(i);
                    viewFindViewById.setAnimation(alphaAnimation);
                    FrameLayout container = JBridge.this.juspayServices.getContainer();
                    if (container != null) {
                        container.removeView(viewFindViewById);
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void hideSoftInput() {
        InputMethodManager inputMethodManager;
        Activity activity = this.activity;
        if (activity == null || activity.getCurrentFocus() == null || (inputMethodManager = (InputMethodManager) this.activity.getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.activity.getCurrentFocus().getWindowToken(), 0);
    }

    @JavascriptInterface
    public void initSafeBrowsing() {
        e eVar = this.client;
        if (eVar != null) {
            eVar.v();
        }
    }

    @JavascriptInterface
    public boolean isAirplaneModeOn() {
        Activity activity = this.activity;
        if (activity == null || activity.getApplicationContext() == null) {
            return false;
        }
        return this.upiInterface.isAirplaneModeOn();
    }

    @JavascriptInterface
    public boolean isCCTSupportedChromeAvailable(String str) {
        try {
            return CustomtabActivity.isChromeInstalled(CustomtabActivity.getCustomTabsPackages(this.browserFragment.getContext(), str));
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @JavascriptInterface
    public boolean isDualSIM() {
        return PaymentUtils.isDualSim(this.activity);
    }

    @JavascriptInterface
    public boolean isPlayStoreInstalled() {
        return com.google.android.gms.common.e.r().i(this.activity) == 0;
    }

    @JavascriptInterface
    public boolean isSafetyNetSDKPresent() {
        try {
            Class.forName(c.class.getName());
            Class.forName(d.class.getName());
            return true;
        } catch (ClassNotFoundException | Exception unused) {
            return false;
        }
    }

    @JavascriptInterface
    public boolean isShimmerPossible() {
        try {
            Class.forName("com.facebook.shimmer.ShimmerFrameLayout");
            Class.forName("com.facebook.shimmer.Shimmer");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @JavascriptInterface
    public boolean isSimActive(int i) {
        Activity activity = this.activity;
        if (activity == null || activity.getApplicationContext() == null) {
            return false;
        }
        return this.upiInterface.isSimActive(i);
    }

    @JavascriptInterface
    public boolean isSimSupport() {
        return PaymentUtils.isSimSupport(this.activity);
    }

    @JavascriptInterface
    public String jweDecrypt(String str, String str2) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            KeyPair keyPair = SecurityHelper.getKeyPair(str2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PaymentConstants.PAYLOAD, JOSEUtils.jweDecrypt(str, keyPair.getPrivate()));
            jSONObject.put("error", false);
            return jSONObject.toString();
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while trying to decrypt JSON Web Token", e2);
            return String.format("{\"error\":true,\"payload\":\"%s\"}", e2.toString());
        }
    }

    @JavascriptInterface
    public String jweEncrypt(String str, String str2, String str3) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            return String.format("{\"error\":false,\"payload\":\"%s\"}", JOSEUtils.jweEncrypt(str, str2, Base64.decode(str3, 2)));
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while trying to encrypt JSON Web Token", e2);
            return String.format("{\"error\":true,\"payload\":\"%s\"}", e2.toString());
        }
    }

    @JavascriptInterface
    public String jwsSign(String str, String str2, String str3) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            return String.format("{\"error\":false,\"payload\":\"%s\"}", JOSEUtils.jwsSign(str, str2, SecurityHelper.getKeyPair(str3).getPrivate()));
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while trying to sign JSON Web Token", e2);
            return String.format("{\"error\":true,\"payload\":\"%s\"}", e2.toString());
        }
    }

    @JavascriptInterface
    public boolean jwsVerify(String str, String str2) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            return JOSEUtils.jwsVerify(str, Base64.decode(str2, 2));
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while trying to verify JSON Web Token", e2);
            return false;
        }
    }

    @JavascriptInterface
    public boolean keyStoreEntryPresent(String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            return SecurityHelper.keyExists(str);
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while checking if a key exists in key store", e2);
            return false;
        }
    }

    @JavascriptInterface
    public void launchCustomTab(String str, String str2) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        this.listenerMap.put("customtab-result-cb", str2);
        try {
            if (this.browserFragment.isOnPause()) {
                sdkTracker.trackAction(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.CUSTOM_TAB, "onPause called before launch customtab");
                unRegisterReceiver();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", "onPause");
                invokeCallbackInDUIWebview(str2, jSONObject.toString());
            } else {
                Intent intent = new Intent(this.browserFragment.getContext(), (Class<?>) CustomtabActivity.class);
                intent.putExtra(PaymentConstants.URL, str);
                registerReceiver("customtab-result");
                this.browserFragment.startActivity(intent);
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.CUSTOM_TAB, "Exception at launch customtab", e2);
            unRegisterReceiver();
            invokeCallbackInDUIWebview(str2, e2.toString());
        }
    }

    @JavascriptInterface
    public void linkAmazonPay(String str, String str2, String str3) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        this.amazonLinkCallback = str2;
        String codeVerifier = Utils.getCodeVerifier();
        a.C0022a c0022a = new a.C0022a();
        c0022a.b(-16777216);
        Intent intentD = com.amazon.apay.hardened.a.b.d(com.amazon.apay.hardened.external.model.a.c(this.browserFragment.getContext(), str, c0022a.a()), Utils.generateCodeChallenge(codeVerifier));
        try {
            if (this.browserFragment != null) {
                this.browserFragment.startActivityForResult(intentD, 111);
                invokeCallbackInDUIWebview(str3, codeVerifier);
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.AMAZON_UTILS, "Error linking amazon pay", e2);
            invokeCallbackInDUIWebview(str2, e2.toString());
        }
    }

    @JavascriptInterface
    public void loadViesAnimationFor(final String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            if (this.activity == null) {
                return;
            }
            this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.21
                @Override // java.lang.Runnable
                public void run() {
                    if (JBridge.this.viesSensoryBrandingView != null) {
                        JBridge.this.viesSensoryBrandingView.removeAllViews();
                        JBridge.this.viesSensoryBrandingView.destroyDrawingCache();
                    }
                    JBridge.this.viesSensoryBrandingView = new SensoryBrandingView(JBridge.this.activity);
                    JBridge.this.viesSensoryBrandingView.setBackdropColor(Color.parseColor("#ffffff"));
                    JBridge.this.viesSensoryBrandingView.setSoundEnabled(false);
                    JBridge.this.viesSensoryBrandingView.setHapticFeedbackEnabled(false);
                    if (JBridge.this.activity == null) {
                        return;
                    }
                    ((ViewGroup) JBridge.this.activity.findViewById(Integer.parseInt(str))).addView(JBridge.this.viesSensoryBrandingView, 0, new ViewGroup.LayoutParams(-1, -1));
                }
            });
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while loading VIES animation", e2);
        }
    }

    @JavascriptInterface
    public void loadViesAnimationToRemoveTick(final String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            if (this.activity == null) {
                return;
            }
            this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.22
                @Override // java.lang.Runnable
                public void run() {
                    if (JBridge.this.viesSensoryBrandingView != null) {
                        JBridge.this.viesSensoryBrandingView.removeAllViews();
                        JBridge.this.viesSensoryBrandingView.destroyDrawingCache();
                    }
                    JBridge.this.viesSensoryBrandingView = new SensoryBrandingView(JBridge.this.activity);
                    JBridge.this.viesSensoryBrandingView.setBackdropColor(Color.parseColor("#ffffff"));
                    JBridge.this.viesSensoryBrandingView.setSoundEnabled(false);
                    JBridge.this.viesSensoryBrandingView.setHapticFeedbackEnabled(false);
                    JBridge.this.viesSensoryBrandingView.setCheckMarkShown(false);
                    if (JBridge.this.activity == null) {
                        return;
                    }
                    ((ViewGroup) JBridge.this.activity.findViewById(Integer.parseInt(str))).addView(JBridge.this.viesSensoryBrandingView, 0, new ViewGroup.LayoutParams(-1, -1));
                }
            });
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while loading VIES animation", e2);
        }
    }

    @JavascriptInterface
    public void openApp(String str, String str2, String str3, int i, int i2) {
        if (this.browserFragment != null) {
            Intent intent = new Intent();
            intent.setPackage(str);
            intent.setAction(str3);
            intent.setData(Uri.parse(str2));
            intent.setFlags(i);
            this.browserFragment.startActivityForResult(intent, i2);
        }
    }

    @JavascriptInterface
    public void registerReceiver(String str) {
        if (this.activity == null || this.broadcastReceiver != null) {
            return;
        }
        this.broadcastReceiver = new BroadcastReceiver() { // from class: in.juspay.hypersdk.core.JBridge.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                JBridge.this.receiverCallback(intent);
            }
        };
        u.f.a.a.b(this.activity).c(this.broadcastReceiver, new IntentFilter(str));
    }

    @JavascriptInterface
    public void removeKeyFromKeyStore(String str) {
        try {
            SecurityHelper.deleteKey(str);
        } catch (Exception unused) {
        }
    }

    @Override // in.juspay.hypersdk.core.DuiInterface
    public void reset() {
        super.reset();
        unRegisterReceiver();
    }

    @JavascriptInterface
    @Deprecated
    public String rsaEncryption(String str, String str2, String str3) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str3, 2)));
            Cipher cipher = Cipher.getInstance(str2);
            cipher.init(1, rSAPublicKey);
            return String.format("{\"error\":false,\"payload\":\"%s\"}", Base64.encodeToString(cipher.doFinal(str.getBytes()), 2));
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while trying to encrypt using RSA", e2);
            return String.format("{\"error\":true,\"payload\":\"%s\"}", e2.toString());
        }
    }

    @JavascriptInterface
    public String scrollVisibleTop(String str) {
        Activity activity = this.activity;
        ScrollView scrollView = activity != null ? (ScrollView) activity.findViewById(Integer.parseInt(str)) : null;
        if (scrollView == null) {
            return "";
        }
        Rect rect = new Rect();
        scrollView.getDrawingRect(rect);
        return ((int) (rect.top / this.activity.getResources().getDisplayMetrics().density)) + "";
    }

    @JavascriptInterface
    public void sendSMS(String str, String str2, String str3, String str4) {
        sendSMS(str, new String[]{str}, str3, BuildConfig.DISABLE_CONSOLE, str4);
    }

    @JavascriptInterface
    public void sendSMS(String str, String[] strArr, String str2, String str3, String str4) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        Activity activity = this.activity;
        if (activity == null || activity.getApplicationContext() != null) {
            this.upiInterface.sendSms(str, strArr, str2, str3, str4);
        } else {
            sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.JBRIDGE, "sendsms", "Browser fragment is null. Can't send SMS.");
        }
    }

    @JavascriptInterface
    public boolean sendSafetyNetRequest(String str, String str2, final String str3, final String str4) {
        byte[] requestNonce = SecurityHelper.getRequestNonce(str);
        if (requestNonce == null || this.activity == null || com.google.android.gms.common.e.r().i(this.activity) != 0) {
            if (com.google.android.gms.common.e.r().i(this.activity) == 0) {
                return false;
            }
            invokeCallbackInDUIWebview(str4, "UPDATE_GOOGLE_SERVICE");
            return true;
        }
        e eVarA = c.a(this.activity);
        this.client = eVarA;
        Task<d.a> taskU = eVarA.u(requestNonce, str2);
        taskU.g(this.activity, new com.google.android.gms.tasks.d<d.a>() { // from class: in.juspay.hypersdk.core.JBridge.20
            @Override // com.google.android.gms.tasks.d
            public void onSuccess(d.a aVar) {
                JBridge.this.invokeCallbackInDUIWebview(str3, aVar.c());
            }
        });
        taskU.d(this.activity, new com.google.android.gms.tasks.c() { // from class: in.juspay.hypersdk.core.JBridge.19
            @Override // com.google.android.gms.tasks.c
            public void onFailure(Exception exc) {
                JBridge jBridge;
                String str5;
                String message;
                if (exc instanceof ApiException) {
                    ApiException apiException = (ApiException) exc;
                    jBridge = JBridge.this;
                    str5 = str4;
                    message = com.google.android.gms.common.api.b.a(apiException.b()) + ": " + apiException.getMessage();
                } else {
                    jBridge = JBridge.this;
                    str5 = str4;
                    message = exc.getMessage();
                }
                jBridge.invokeCallbackInDUIWebview(str5, message);
            }
        });
        return true;
    }

    @Override // in.juspay.hypersdk.core.DuiInterface
    public void setActivity(Activity activity) {
        super.setActivity(activity);
        this.activity = activity;
    }

    @JavascriptInterface
    public void setShadow(final int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        final SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            final JSONArray jSONArray = new JSONArray(str);
            final JSONArray jSONArray2 = new JSONArray(str3);
            final JSONArray jSONArray3 = new JSONArray(str5);
            final JSONArray jSONArray4 = new JSONArray(str6);
            final JSONArray jSONArray5 = new JSONArray(str7);
            final JSONArray jSONArray6 = new JSONArray(str2);
            final JSONArray jSONArray7 = new JSONArray(str4);
            final JSONArray jSONArray8 = new JSONArray(str8);
            if (this.activity != null) {
                this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.16
                    @Override // java.lang.Runnable
                    public void run() {
                        View[] viewArr = new View[jSONArray2.length()];
                        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                            try {
                                viewArr[i2] = JBridge.this.activity.findViewById(jSONArray.getInt(i2));
                            } catch (JSONException e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (Build.VERSION.SDK_INT < 16 || viewArr[0] == null) {
                            return;
                        }
                        View view = (View) viewArr[0].getParent();
                        View view2 = (View) view.getParent();
                        if (i == 2) {
                            view = view2;
                        }
                        try {
                            view.setBackground(JBridge.this.generateBackgroundWithShadow(i, viewArr, jSONArray6, jSONArray2, jSONArray7, jSONArray3, jSONArray4, jSONArray5, jSONArray8));
                        } catch (Exception e3) {
                            sdkTracker.trackAndLogException(JBridge.LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error while setting background for shadow", e3);
                        }
                    }
                });
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error while setting background for shadow", e2);
        }
    }

    @JavascriptInterface
    public void showJuspayLoader(final String str) {
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.3
                @Override // java.lang.Runnable
                public void run() {
                    String strOptString = "Processing your payment";
                    if (JBridge.this.activity != null && JBridge.this.activity.findViewById(898989) == null) {
                        int i = 2100;
                        int i2 = RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
                        float f = 0.0f;
                        float f3 = 1.0f;
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            i = Integer.parseInt(jSONObject.optString("rotationDuration", "2100"));
                            i2 = Integer.parseInt(jSONObject.optString("animationDuration", "1000"));
                            f = Float.parseFloat(jSONObject.optString("startAlpha", "0.0"));
                            f3 = Float.parseFloat(jSONObject.optString("endAlpha", "1.0"));
                            strOptString = jSONObject.optString("message", "Processing your payment");
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        LinearLayout linearLayout = new LinearLayout(JBridge.this.activity);
                        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                        linearLayout.setBackgroundColor(Color.parseColor("#ffffff"));
                        linearLayout.setGravity(17);
                        linearLayout.setId(898989);
                        linearLayout.setClickable(true);
                        LinearLayout linearLayout2 = new LinearLayout(JBridge.this.activity);
                        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        linearLayout2.setOrientation(1);
                        linearLayout2.setGravity(1);
                        ImageView imageView = new ImageView(JBridge.this.activity);
                        imageView.setBackgroundResource(R.drawable.juspay_icon);
                        imageView.setLayoutParams(new LinearLayout.LayoutParams((int) JBridge.dpToPx(48.0f, JBridge.this.activity), (int) JBridge.dpToPx(48.0f, JBridge.this.activity)));
                        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 350.0f, 1, 0.5f, 1, 0.5f);
                        rotateAnimation.setInterpolator(new LinearInterpolator());
                        rotateAnimation.setRepeatCount(-1);
                        rotateAnimation.setDuration(i);
                        imageView.startAnimation(rotateAnimation);
                        TextView textView = new TextView(JBridge.this.activity);
                        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        textView.setPadding(0, (int) JBridge.dpToPx(10.0f, JBridge.this.activity), 0, (int) JBridge.dpToPx(20.0f, JBridge.this.activity));
                        textView.setTextSize(16.0f);
                        textView.setTextColor(Color.parseColor("#000000"));
                        textView.setText(strOptString);
                        ImageView imageView2 = new ImageView(JBridge.this.activity);
                        imageView2.setBackgroundResource(R.drawable.juspay_safe);
                        imageView2.setLayoutParams(new LinearLayout.LayoutParams((int) JBridge.dpToPx(90.0f, JBridge.this.activity), (int) JBridge.dpToPx(12.0f, JBridge.this.activity)));
                        ((LinearLayout.LayoutParams) imageView2.getLayoutParams()).setMargins(0, (int) JBridge.dpToPx(24.0f, JBridge.this.activity), 0, 0);
                        linearLayout2.addView(imageView);
                        linearLayout2.addView(imageView2);
                        linearLayout2.addView(textView);
                        linearLayout.addView(linearLayout2);
                        Animation alphaAnimation = new AlphaAnimation(f, f3);
                        alphaAnimation.setInterpolator(new DecelerateInterpolator());
                        alphaAnimation.setDuration(i2);
                        linearLayout.setAnimation(alphaAnimation);
                        FrameLayout container = JBridge.this.juspayServices.getContainer();
                        if (container != null) {
                            container.addView(linearLayout);
                        }
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void shutdownSafeBrowsing() {
        e eVar = this.client;
        if (eVar != null) {
            eVar.w();
        }
    }

    @JavascriptInterface
    @TargetApi(11)
    public void startDatePicker(final String str, final String str2, final String str3) {
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.11
                @Override // java.lang.Runnable
                public void run() {
                    DatePickerDialog datePickerDialogNewDialogWithoutDateField = JBridge.this.newDialogWithoutDateField(str);
                    if (datePickerDialogNewDialogWithoutDateField == null) {
                        return;
                    }
                    String str4 = str2;
                    if (str4 != null && !str4.isEmpty() && !str2.equals("undefined")) {
                        datePickerDialogNewDialogWithoutDateField.getDatePicker().setMinDate(JBridge.this.dateToMillisecond(str2));
                    }
                    String str5 = str3;
                    if (str5 != null && !str5.isEmpty() && !str3.equals("undefined")) {
                        datePickerDialogNewDialogWithoutDateField.getDatePicker().setMaxDate(JBridge.this.dateToMillisecond(str3));
                    }
                    View viewFindViewById = datePickerDialogNewDialogWithoutDateField.getDatePicker().findViewById(Resources.getSystem().getIdentifier("day", "id", PaymentConstants.SubCategory.LifeCycle.ANDROID));
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(8);
                    }
                    datePickerDialogNewDialogWithoutDateField.show();
                }
            });
        }
    }

    @JavascriptInterface
    public void startLottieAnimation(final int i, final String str, final boolean z, final float f, final float f3) {
        HyperFragment hyperFragment = this.browserFragment;
        if (hyperFragment == null) {
            return;
        }
        final SdkTracker sdkTracker = hyperFragment.getJuspayServices().getSdkTracker();
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.18
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (JBridge.this.activity == null) {
                            return;
                        }
                        com.airbnb.lottie.d dVar = (com.airbnb.lottie.d) JBridge.this.activity.findViewById(i);
                        dVar.k(true);
                        dVar.setAnimation(str);
                        dVar.setRepeatCount(z ? -1 : 0);
                        dVar.v(f, f3);
                        dVar.p();
                    } catch (Exception e2) {
                        sdkTracker.trackAndLogException(JBridge.LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while playing Lottie animation", e2);
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void startPaytmRequest(String str, String str2, String str3) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (versionCompare(str2, "8.6.0") < 0) {
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putString("nativeSdkForMerchantAmount", jSONObject.optString("nativeSdkForMerchantAmount"));
                bundle.putString("orderid", jSONObject.optString("orderid"));
                bundle.putString("mid", jSONObject.optString("mid"));
                bundle.putString("txnToken", jSONObject.optString("txnToken"));
                intent.setComponent(new ComponentName("net.one97.paytm", jSONObject.optString("net.one97.paytm")));
                intent.putExtra("paymentmode", jSONObject.optInt("paymentmode"));
                intent.putExtra("bill", bundle);
                this.browserFragment.startActivityForResult(intent, 116);
                this.juspayServices.sdkDebug("paytmSDkParams1", intent.toString());
            } else {
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName("net.one97.paytm", jSONObject.optString("net.one97.paytm")));
                intent2.putExtra("paymentmode", jSONObject.optInt("paymentmode"));
                intent2.putExtra("enable_paytm_invoke", jSONObject.optBoolean("enable_paytm_invoke"));
                intent2.putExtra("paytm_invoke", jSONObject.optBoolean("paytm_invoke"));
                intent2.putExtra("price", jSONObject.optString("price"));
                intent2.putExtra("nativeSdkEnabled", jSONObject.optBoolean("nativeSdkEnabled"));
                intent2.putExtra("orderid", jSONObject.optString("orderid"));
                intent2.putExtra("txnToken", jSONObject.optString("txnToken"));
                intent2.putExtra("mid", jSONObject.optString("mid"));
                this.browserFragment.startActivityForResult(intent2, 116);
                this.juspayServices.sdkDebug("paytmSDkParams2", intent2.toString());
            }
        } catch (JSONException e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.PAYTM_UTILS, "Paytm Init Exception", e2);
            invokeCallbackInDUIWebview(str3, e2.toString());
        }
    }

    @JavascriptInterface
    public void startPhonepeRequest(String str, String str2) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.setPackage(str2);
        this.browserFragment.startActivityForResult(intent, 113);
    }

    @JavascriptInterface
    @Deprecated
    public void startPhonepeRequest(String str, String str2, String str3, String str4) {
        invokeCallbackInDUIWebview(str4, "Function deprecated");
    }

    @JavascriptInterface
    public void startQRScanner(final String str, final String str2) {
        if (isPermissionGranted()) {
            openQRScanner(str, str2);
        } else {
            requestPermission(new String[]{"android.permission.CAMERA"}, "101", new Handler.Callback() { // from class: in.juspay.hypersdk.core.JBridge.26
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    if (JBridge.this.isPermissionGranted()) {
                        JBridge.this.openQRScanner(str, str2);
                    } else {
                        JBridge.this.invokeCallbackInDUIWebview(str2, String.format("{\"error\":\"true\",\"data\":\"%s\"}", Base64.encodeToString("permission_denied".getBytes(), 2)));
                    }
                    return false;
                }
            });
        }
    }

    @JavascriptInterface
    public void startViesAnimationFor() {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.24
                @Override // java.lang.Runnable
                public void run() {
                    if (JBridge.this.viesSensoryBrandingView != null) {
                        JBridge.this.viesSensoryBrandingView.animate();
                    }
                }
            });
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while starting VIES animation", e2);
        }
    }

    @JavascriptInterface
    public void stopScanning() {
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.JBridge.27
                @Override // java.lang.Runnable
                public void run() {
                    if (JBridge.this.captureManager != null) {
                        JBridge.this.captureManager.onPause();
                        JBridge.this.captureManager.onDestroy();
                        JBridge.this.captureManager = null;
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void unRegisterReceiver() {
        Activity activity = this.activity;
        if (activity == null || this.broadcastReceiver == null) {
            return;
        }
        u.f.a.a.b(activity).e(this.broadcastReceiver);
        this.broadcastReceiver = null;
    }
}
