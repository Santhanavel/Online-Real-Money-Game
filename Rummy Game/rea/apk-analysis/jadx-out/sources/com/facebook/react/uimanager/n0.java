package com.facebook.react.uimanager;

import android.widget.ImageView;
import com.facebook.react.uimanager.events.TouchEventType;
import com.facebook.react.views.picker.events.PickerItemSelectEvent;
import com.facebook.react.views.textinput.ReactContentSizeChangedEvent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: UIManagerModuleConstants.java */
/* JADX INFO: loaded from: classes2.dex */
class n0 {
    static Map a() {
        com.facebook.react.common.c.b bVarA = com.facebook.react.common.c.a();
        bVarA.b("topChange", com.facebook.react.common.c.d("phasedRegistrationNames", com.facebook.react.common.c.e("bubbled", "onChange", "captured", "onChangeCapture")));
        bVarA.b(PickerItemSelectEvent.EVENT_NAME, com.facebook.react.common.c.d("phasedRegistrationNames", com.facebook.react.common.c.e("bubbled", "onSelect", "captured", "onSelectCapture")));
        bVarA.b(TouchEventType.getJSEventName(TouchEventType.START), com.facebook.react.common.c.d("phasedRegistrationNames", com.facebook.react.common.c.e("bubbled", "onTouchStart", "captured", "onTouchStartCapture")));
        bVarA.b(TouchEventType.getJSEventName(TouchEventType.MOVE), com.facebook.react.common.c.d("phasedRegistrationNames", com.facebook.react.common.c.e("bubbled", "onTouchMove", "captured", "onTouchMoveCapture")));
        bVarA.b(TouchEventType.getJSEventName(TouchEventType.END), com.facebook.react.common.c.d("phasedRegistrationNames", com.facebook.react.common.c.e("bubbled", "onTouchEnd", "captured", "onTouchEndCapture")));
        bVarA.b(TouchEventType.getJSEventName(TouchEventType.CANCEL), com.facebook.react.common.c.d("phasedRegistrationNames", com.facebook.react.common.c.e("bubbled", "onTouchCancel", "captured", "onTouchCancelCapture")));
        return bVarA.a();
    }

    public static Map<String, Object> b() {
        HashMap mapB = com.facebook.react.common.c.b();
        mapB.put("UIView", com.facebook.react.common.c.d("ContentMode", com.facebook.react.common.c.f("ScaleAspectFit", Integer.valueOf(ImageView.ScaleType.FIT_CENTER.ordinal()), "ScaleAspectFill", Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal()), "ScaleAspectCenter", Integer.valueOf(ImageView.ScaleType.CENTER_INSIDE.ordinal()))));
        mapB.put("StyleConstants", com.facebook.react.common.c.d("PointerEventsValues", com.facebook.react.common.c.g("none", Integer.valueOf(PointerEvents.NONE.ordinal()), "boxNone", Integer.valueOf(PointerEvents.BOX_NONE.ordinal()), "boxOnly", Integer.valueOf(PointerEvents.BOX_ONLY.ordinal()), "unspecified", Integer.valueOf(PointerEvents.AUTO.ordinal()))));
        mapB.put("PopupMenu", com.facebook.react.common.c.e("dismissed", "dismissed", "itemSelected", "itemSelected"));
        mapB.put("AccessibilityEventTypes", com.facebook.react.common.c.f("typeWindowStateChanged", 32, "typeViewFocused", 8, "typeViewClicked", 1));
        return mapB;
    }

    static Map c() {
        com.facebook.react.common.c.b bVarA = com.facebook.react.common.c.a();
        bVarA.b(ReactContentSizeChangedEvent.EVENT_NAME, com.facebook.react.common.c.d("registrationName", "onContentSizeChange"));
        bVarA.b("topLayout", com.facebook.react.common.c.d("registrationName", "onLayout"));
        bVarA.b("topLoadingError", com.facebook.react.common.c.d("registrationName", "onLoadingError"));
        bVarA.b("topLoadingFinish", com.facebook.react.common.c.d("registrationName", "onLoadingFinish"));
        bVarA.b("topLoadingStart", com.facebook.react.common.c.d("registrationName", "onLoadingStart"));
        bVarA.b("topSelectionChange", com.facebook.react.common.c.d("registrationName", "onSelectionChange"));
        bVarA.b("topMessage", com.facebook.react.common.c.d("registrationName", "onMessage"));
        bVarA.b("topClick", com.facebook.react.common.c.d("registrationName", "onClick"));
        bVarA.b("topScrollBeginDrag", com.facebook.react.common.c.d("registrationName", "onScrollBeginDrag"));
        bVarA.b("topScrollEndDrag", com.facebook.react.common.c.d("registrationName", "onScrollEndDrag"));
        bVarA.b("topScroll", com.facebook.react.common.c.d("registrationName", "onScroll"));
        bVarA.b("topMomentumScrollBegin", com.facebook.react.common.c.d("registrationName", "onMomentumScrollBegin"));
        bVarA.b("topMomentumScrollEnd", com.facebook.react.common.c.d("registrationName", "onMomentumScrollEnd"));
        return bVarA.a();
    }
}
