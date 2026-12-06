package com.facebook.react.uimanager;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.react.R$id;
import com.facebook.react.R$string;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ReactAccessibilityDelegate extends androidx.core.view.a {
    private static int c = 1056964608;
    public static final HashMap<String, Integer> d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<Integer, String> f3124b = new HashMap<>();
    private Handler a = new a(this);

    public enum AccessibilityRole {
        NONE,
        BUTTON,
        LINK,
        SEARCH,
        IMAGE,
        IMAGEBUTTON,
        KEYBOARDKEY,
        TEXT,
        ADJUSTABLE,
        SUMMARY,
        HEADER,
        ALERT,
        CHECKBOX,
        COMBOBOX,
        MENU,
        MENUBAR,
        MENUITEM,
        PROGRESSBAR,
        RADIO,
        RADIOGROUP,
        SCROLLBAR,
        SPINBUTTON,
        SWITCH,
        TAB,
        TABLIST,
        TIMER,
        TOOLBAR;

        public static AccessibilityRole fromValue(String str) {
            for (AccessibilityRole accessibilityRole : values()) {
                if (accessibilityRole.name().equalsIgnoreCase(str)) {
                    return accessibilityRole;
                }
            }
            throw new IllegalArgumentException("Invalid accessibility role value: " + str);
        }

        public static String getValue(AccessibilityRole accessibilityRole) {
            switch (c.a[accessibilityRole.ordinal()]) {
                case 1:
                    return "android.widget.Button";
                case 2:
                    return "android.widget.EditText";
                case 3:
                    return "android.widget.ImageView";
                case 4:
                    return "android.widget.ImageButon";
                case 5:
                    return "android.inputmethodservice.Keyboard$Key";
                case 6:
                    return "android.widget.TextView";
                case 7:
                    return "android.widget.SeekBar";
                case 8:
                    return "android.widget.CheckBox";
                case 9:
                    return "android.widget.RadioButton";
                case 10:
                    return "android.widget.SpinButton";
                case 11:
                    return "android.widget.Switch";
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                    return "android.view.View";
                default:
                    throw new IllegalArgumentException("Invalid accessibility role value: " + accessibilityRole);
            }
        }
    }

    class a extends Handler {
        a(ReactAccessibilityDelegate reactAccessibilityDelegate) {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ((View) message.obj).sendAccessibilityEvent(4);
        }
    }

    class b extends com.facebook.react.uimanager.events.c {
        final /* synthetic */ WritableMap a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ReactAccessibilityDelegate reactAccessibilityDelegate, int i, int i2, WritableMap writableMap) {
            super(i, i2);
            this.a = writableMap;
        }

        @Override // com.facebook.react.uimanager.events.c
        protected WritableMap getEventData() {
            return this.a;
        }

        @Override // com.facebook.react.uimanager.events.c
        public String getEventName() {
            return "topAccessibilityAction";
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AccessibilityRole.values().length];
            a = iArr;
            try {
                iArr[AccessibilityRole.BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AccessibilityRole.SEARCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AccessibilityRole.IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[AccessibilityRole.IMAGEBUTTON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[AccessibilityRole.KEYBOARDKEY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[AccessibilityRole.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[AccessibilityRole.ADJUSTABLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[AccessibilityRole.CHECKBOX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[AccessibilityRole.RADIO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[AccessibilityRole.SPINBUTTON.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[AccessibilityRole.SWITCH.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[AccessibilityRole.NONE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[AccessibilityRole.LINK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[AccessibilityRole.SUMMARY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[AccessibilityRole.HEADER.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[AccessibilityRole.ALERT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[AccessibilityRole.COMBOBOX.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[AccessibilityRole.MENU.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[AccessibilityRole.MENUBAR.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[AccessibilityRole.MENUITEM.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[AccessibilityRole.PROGRESSBAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[AccessibilityRole.RADIOGROUP.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[AccessibilityRole.SCROLLBAR.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[AccessibilityRole.TAB.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[AccessibilityRole.TABLIST.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[AccessibilityRole.TIMER.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[AccessibilityRole.TOOLBAR.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    static {
        HashMap<String, Integer> map = new HashMap<>();
        d = map;
        map.put("activate", Integer.valueOf(androidx.core.view.i0.c.a.g.b()));
        d.put("longpress", Integer.valueOf(androidx.core.view.i0.c.a.h.b()));
        d.put("increment", Integer.valueOf(androidx.core.view.i0.c.a.i.b()));
        d.put("decrement", Integer.valueOf(androidx.core.view.i0.c.a.j.b()));
    }

    private void a(View view) {
        if (this.a.hasMessages(1, view)) {
            this.a.removeMessages(1, view);
        }
        this.a.sendMessageDelayed(this.a.obtainMessage(1, view), 200L);
    }

    public static void b(View view) {
        if (androidx.core.view.w.O(view)) {
            return;
        }
        if (view.getTag(R$id.accessibility_role) == null && view.getTag(R$id.accessibility_state) == null && view.getTag(R$id.accessibility_actions) == null && view.getTag(R$id.react_test_id) == null) {
            return;
        }
        androidx.core.view.w.p0(view, new ReactAccessibilityDelegate());
    }

    public static void c(androidx.core.view.i0.c cVar, AccessibilityRole accessibilityRole, Context context) {
        if (accessibilityRole == null) {
            accessibilityRole = AccessibilityRole.NONE;
        }
        cVar.a0(AccessibilityRole.getValue(accessibilityRole));
        if (accessibilityRole.equals(AccessibilityRole.LINK)) {
            cVar.s0(context.getString(R$string.link_description));
            if (cVar.r() != null) {
                SpannableString spannableString = new SpannableString(cVar.r());
                spannableString.setSpan(new URLSpan(""), 0, spannableString.length(), 0);
                cVar.e0(spannableString);
            }
            if (cVar.w() != null) {
                SpannableString spannableString2 = new SpannableString(cVar.w());
                spannableString2.setSpan(new URLSpan(""), 0, spannableString2.length(), 0);
                cVar.A0(spannableString2);
                return;
            }
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.SEARCH)) {
            cVar.s0(context.getString(R$string.search_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.IMAGE)) {
            cVar.s0(context.getString(R$string.image_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.IMAGEBUTTON)) {
            cVar.s0(context.getString(R$string.imagebutton_description));
            cVar.b0(true);
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.BUTTON)) {
            cVar.s0(context.getString(R$string.button_description));
            cVar.b0(true);
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.SUMMARY)) {
            cVar.s0(context.getString(R$string.summary_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.HEADER)) {
            cVar.d0(androidx.core.view.i0.c.C0043c.a(0, 1, 0, 1, true));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.ALERT)) {
            cVar.s0(context.getString(R$string.alert_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.COMBOBOX)) {
            cVar.s0(context.getString(R$string.combobox_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.MENU)) {
            cVar.s0(context.getString(R$string.menu_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.MENUBAR)) {
            cVar.s0(context.getString(R$string.menubar_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.MENUITEM)) {
            cVar.s0(context.getString(R$string.menuitem_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.PROGRESSBAR)) {
            cVar.s0(context.getString(R$string.progressbar_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.RADIOGROUP)) {
            cVar.s0(context.getString(R$string.radiogroup_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.SCROLLBAR)) {
            cVar.s0(context.getString(R$string.scrollbar_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.SPINBUTTON)) {
            cVar.s0(context.getString(R$string.spinbutton_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.TAB)) {
            cVar.s0(context.getString(R$string.rn_tab_description));
            return;
        }
        if (accessibilityRole.equals(AccessibilityRole.TABLIST)) {
            cVar.s0(context.getString(R$string.tablist_description));
        } else if (accessibilityRole.equals(AccessibilityRole.TIMER)) {
            cVar.s0(context.getString(R$string.timer_description));
        } else if (accessibilityRole.equals(AccessibilityRole.TOOLBAR)) {
            cVar.s0(context.getString(R$string.toolbar_description));
        }
    }

    private static void d(androidx.core.view.i0.c cVar, ReadableMap readableMap, Context context) {
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            Dynamic dynamic = readableMap.getDynamic(strNextKey);
            if (strNextKey.equals("selected") && dynamic.getType() == ReadableType.Boolean) {
                cVar.v0(dynamic.asBoolean());
            } else if (strNextKey.equals("disabled") && dynamic.getType() == ReadableType.Boolean) {
                cVar.g0(!dynamic.asBoolean());
            } else if (strNextKey.equals("checked") && dynamic.getType() == ReadableType.Boolean) {
                boolean zAsBoolean = dynamic.asBoolean();
                cVar.Y(true);
                cVar.Z(zAsBoolean);
                if (cVar.p().equals(AccessibilityRole.getValue(AccessibilityRole.SWITCH))) {
                    cVar.A0(context.getString(zAsBoolean ? R$string.state_on_description : R$string.state_off_description));
                }
            }
        }
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        ReadableMap readableMap = (ReadableMap) view.getTag(R$id.accessibility_value);
        if (readableMap != null && readableMap.hasKey("min") && readableMap.hasKey("now") && readableMap.hasKey("max")) {
            Dynamic dynamic = readableMap.getDynamic("min");
            Dynamic dynamic2 = readableMap.getDynamic("now");
            Dynamic dynamic3 = readableMap.getDynamic("max");
            if (dynamic == null || dynamic.getType() != ReadableType.Number || dynamic2 == null || dynamic2.getType() != ReadableType.Number || dynamic3 == null || dynamic3.getType() != ReadableType.Number) {
                return;
            }
            int iAsInt = dynamic.asInt();
            int iAsInt2 = dynamic2.asInt();
            int iAsInt3 = dynamic3.asInt();
            if (iAsInt3 <= iAsInt || iAsInt2 < iAsInt || iAsInt3 < iAsInt2) {
                return;
            }
            accessibilityEvent.setItemCount(iAsInt3 - iAsInt);
            accessibilityEvent.setCurrentItemIndex(iAsInt2);
        }
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.i0.c cVar) {
        super.onInitializeAccessibilityNodeInfo(view, cVar);
        AccessibilityRole accessibilityRole = (AccessibilityRole) view.getTag(R$id.accessibility_role);
        if (accessibilityRole != null) {
            c(cVar, accessibilityRole, view.getContext());
        }
        ReadableMap readableMap = (ReadableMap) view.getTag(R$id.accessibility_state);
        if (readableMap != null) {
            d(cVar, readableMap, view.getContext());
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(R$id.accessibility_actions);
        if (readableArray != null) {
            for (int i = 0; i < readableArray.size(); i++) {
                ReadableMap map = readableArray.getMap(i);
                if (!map.hasKey("name")) {
                    throw new IllegalArgumentException("Unknown accessibility action.");
                }
                int iIntValue = c;
                String string = map.hasKey("label") ? map.getString("label") : null;
                if (d.containsKey(map.getString("name"))) {
                    iIntValue = d.get(map.getString("name")).intValue();
                } else {
                    c++;
                }
                this.f3124b.put(Integer.valueOf(iIntValue), map.getString("name"));
                cVar.b(new androidx.core.view.i0.c.a(iIntValue, string));
            }
        }
        ReadableMap readableMap2 = (ReadableMap) view.getTag(R$id.accessibility_value);
        if (readableMap2 != null && readableMap2.hasKey("min") && readableMap2.hasKey("now") && readableMap2.hasKey("max")) {
            Dynamic dynamic = readableMap2.getDynamic("min");
            Dynamic dynamic2 = readableMap2.getDynamic("now");
            Dynamic dynamic3 = readableMap2.getDynamic("max");
            if (dynamic != null && dynamic.getType() == ReadableType.Number && dynamic2 != null && dynamic2.getType() == ReadableType.Number && dynamic3 != null && dynamic3.getType() == ReadableType.Number) {
                int iAsInt = dynamic.asInt();
                int iAsInt2 = dynamic2.asInt();
                int iAsInt3 = dynamic3.asInt();
                if (iAsInt3 > iAsInt && iAsInt2 >= iAsInt && iAsInt3 >= iAsInt2) {
                    cVar.r0(androidx.core.view.i0.c.d.a(0, iAsInt, iAsInt3, iAsInt2));
                }
            }
        }
        String str = (String) view.getTag(R$id.react_test_id);
        if (str != null) {
            cVar.B0(str);
        }
    }

    @Override // androidx.core.view.a
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (!this.f3124b.containsKey(Integer.valueOf(i))) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("actionName", this.f3124b.get(Integer.valueOf(i)));
        ReactContext reactContext = (ReactContext) view.getContext();
        if (reactContext.hasActiveReactInstance()) {
            int id = view.getId();
            int iD = m0.d(reactContext);
            UIManager uIManagerF = m0.f(reactContext, id);
            if (uIManagerF != null) {
                ((com.facebook.react.uimanager.events.d) uIManagerF.getEventDispatcher()).c(new b(this, iD, id, writableMapCreateMap));
            }
        } else {
            ReactSoftException.logSoftException("ReactAccessibilityDelegate", new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
        }
        AccessibilityRole accessibilityRole = (AccessibilityRole) view.getTag(R$id.accessibility_role);
        ReadableMap readableMap = (ReadableMap) view.getTag(R$id.accessibility_value);
        if (accessibilityRole != AccessibilityRole.ADJUSTABLE) {
            return true;
        }
        if (i != androidx.core.view.i0.c.a.i.b() && i != androidx.core.view.i0.c.a.j.b()) {
            return true;
        }
        if (readableMap != null && !readableMap.hasKey("text")) {
            a(view);
        }
        return super.performAccessibilityAction(view, i, bundle);
    }
}
