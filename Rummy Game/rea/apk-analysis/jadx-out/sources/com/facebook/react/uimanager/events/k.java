package com.facebook.react.uimanager.events;

import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.o;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: TouchesHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {
    private static WritableArray a(int i, int i2, i iVar) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        MotionEvent motionEventA = iVar.a();
        float x = motionEventA.getX() - iVar.b();
        float y = motionEventA.getY() - iVar.c();
        for (int i3 = 0; i3 < motionEventA.getPointerCount(); i3++) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble("pageX", o.a(motionEventA.getX(i3)));
            writableMapCreateMap.putDouble("pageY", o.a(motionEventA.getY(i3)));
            float x2 = motionEventA.getX(i3) - x;
            float y2 = motionEventA.getY(i3) - y;
            writableMapCreateMap.putDouble("locationX", o.a(x2));
            writableMapCreateMap.putDouble("locationY", o.a(y2));
            writableMapCreateMap.putInt("targetSurface", i);
            writableMapCreateMap.putInt("target", i2);
            writableMapCreateMap.putDouble(PaymentConstants.TIMESTAMP, iVar.getUnixTimestampMs());
            writableMapCreateMap.putDouble("identifier", motionEventA.getPointerId(i3));
            writableArrayCreateArray.pushMap(writableMapCreateMap);
        }
        return writableArrayCreateArray;
    }

    public static void b(RCTEventEmitter rCTEventEmitter, TouchEventType touchEventType, int i, int i2, i iVar) {
        WritableArray writableArrayA = a(i, i2, iVar);
        MotionEvent motionEventA = iVar.a();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (touchEventType == TouchEventType.MOVE || touchEventType == TouchEventType.CANCEL) {
            for (int i3 = 0; i3 < motionEventA.getPointerCount(); i3++) {
                writableArrayCreateArray.pushInt(i3);
            }
        } else {
            if (touchEventType != TouchEventType.START && touchEventType != TouchEventType.END) {
                throw new RuntimeException("Unknown touch type: " + touchEventType);
            }
            writableArrayCreateArray.pushInt(motionEventA.getActionIndex());
        }
        rCTEventEmitter.receiveTouches(TouchEventType.getJSEventName(touchEventType), writableArrayA, writableArrayCreateArray);
    }
}
