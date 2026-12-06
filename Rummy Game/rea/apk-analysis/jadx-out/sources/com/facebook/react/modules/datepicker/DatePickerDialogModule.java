package com.facebook.react.modules.datepicker;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.DatePicker;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.d;
import androidx.fragment.app.m;
import com.facebook.fbreact.specs.NativeDatePickerAndroidSpec;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableNativeMap;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(name = DatePickerDialogModule.FRAGMENT_TAG)
public class DatePickerDialogModule extends NativeDatePickerAndroidSpec {
    static final String ACTION_DATE_SET = "dateSetAction";
    static final String ACTION_DISMISSED = "dismissedAction";
    static final String ARG_DATE = "date";
    static final String ARG_MAXDATE = "maxDate";
    static final String ARG_MINDATE = "minDate";
    static final String ARG_MODE = "mode";
    private static final String ERROR_NO_ACTIVITY = "E_NO_ACTIVITY";
    public static final String FRAGMENT_TAG = "DatePickerAndroid";

    class a implements Runnable {
        final /* synthetic */ ReadableMap a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f3061b;
        final /* synthetic */ m c;

        a(ReadableMap readableMap, Promise promise, m mVar) {
            this.a = readableMap;
            this.f3061b = promise;
            this.c = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.facebook.react.modules.datepicker.a aVar = new com.facebook.react.modules.datepicker.a();
            ReadableMap readableMap = this.a;
            if (readableMap != null) {
                aVar.setArguments(DatePickerDialogModule.this.createFragmentArguments(readableMap));
            }
            b bVar = DatePickerDialogModule.this.new b(this.f3061b);
            aVar.w(bVar);
            aVar.v(bVar);
            aVar.t(this.c, DatePickerDialogModule.FRAGMENT_TAG);
        }
    }

    private class b implements DatePickerDialog.OnDateSetListener, DialogInterface.OnDismissListener {
        private final Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3062b = false;

        public b(Promise promise) {
            this.a = promise;
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
            if (this.f3062b || !DatePickerDialogModule.this.getReactApplicationContext().hasActiveReactInstance()) {
                return;
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString(PaymentConstants.LogCategory.ACTION, DatePickerDialogModule.ACTION_DATE_SET);
            writableNativeMap.putInt("year", i);
            writableNativeMap.putInt("month", i2);
            writableNativeMap.putInt("day", i3);
            this.a.resolve(writableNativeMap);
            this.f3062b = true;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (this.f3062b || !DatePickerDialogModule.this.getReactApplicationContext().hasActiveReactInstance()) {
                return;
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString(PaymentConstants.LogCategory.ACTION, DatePickerDialogModule.ACTION_DISMISSED);
            this.a.resolve(writableNativeMap);
            this.f3062b = true;
        }
    }

    public DatePickerDialogModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle createFragmentArguments(ReadableMap readableMap) {
        Bundle bundle = new Bundle();
        if (readableMap.hasKey(ARG_DATE) && !readableMap.isNull(ARG_DATE)) {
            bundle.putLong(ARG_DATE, (long) readableMap.getDouble(ARG_DATE));
        }
        if (readableMap.hasKey(ARG_MINDATE) && !readableMap.isNull(ARG_MINDATE)) {
            bundle.putLong(ARG_MINDATE, (long) readableMap.getDouble(ARG_MINDATE));
        }
        if (readableMap.hasKey(ARG_MAXDATE) && !readableMap.isNull(ARG_MAXDATE)) {
            bundle.putLong(ARG_MAXDATE, (long) readableMap.getDouble(ARG_MAXDATE));
        }
        if (readableMap.hasKey(ARG_MODE) && !readableMap.isNull(ARG_MODE)) {
            bundle.putString(ARG_MODE, readableMap.getString(ARG_MODE));
        }
        return bundle;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return FRAGMENT_TAG;
    }

    @Override // com.facebook.fbreact.specs.NativeDatePickerAndroidSpec
    public void open(ReadableMap readableMap, Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null || !(currentActivity instanceof FragmentActivity)) {
            promise.reject(ERROR_NO_ACTIVITY, "Tried to open a DatePicker dialog while not attached to a FragmentActivity");
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
        m supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        d dVar = (d) supportFragmentManager.j0(FRAGMENT_TAG);
        if (dVar != null) {
            dVar.h();
        }
        fragmentActivity.runOnUiThread(new a(readableMap, promise, supportFragmentManager));
    }
}
