package com.facebook.react.views.picker;

import android.view.View;
import com.facebook.react.a0.e;
import com.facebook.react.a0.f;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.g0;
import com.facebook.react.uimanager.u0;
import com.facebook.react.x.a.a;
import com.xiaomi.clientreport.data.Config;

/* JADX INFO: loaded from: classes2.dex */
@a(name = ReactDropdownPickerManager.REACT_CLASS)
public class ReactDropdownPickerManager extends ReactPickerManager implements f<ReactPicker> {
    public static final String REACT_CLASS = "AndroidDropdownPicker";
    private final u0<ReactPicker> mDelegate = new e(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected u0<ReactPicker> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.a0.f
    @com.facebook.react.uimanager.b1.a(customType = "Color", name = "color")
    public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
        super.setColor((ReactPicker) view, num);
    }

    @Override // com.facebook.react.a0.f
    @com.facebook.react.uimanager.b1.a(defaultBoolean = Config.DEFAULT_EVENT_ENCRYPTED, name = "enabled")
    public /* bridge */ /* synthetic */ void setEnabled(View view, boolean z) {
        super.setEnabled((ReactPicker) view, z);
    }

    @Override // com.facebook.react.a0.f
    @com.facebook.react.uimanager.b1.a(name = "items")
    public /* bridge */ /* synthetic */ void setItems(View view, ReadableArray readableArray) {
        super.setItems((ReactPicker) view, readableArray);
    }

    @Override // com.facebook.react.a0.f
    @com.facebook.react.uimanager.b1.a(name = "prompt")
    public /* bridge */ /* synthetic */ void setPrompt(View view, String str) {
        super.setPrompt((ReactPicker) view, str);
    }

    @Override // com.facebook.react.a0.f
    @com.facebook.react.uimanager.b1.a(name = "selected")
    public /* bridge */ /* synthetic */ void setSelected(View view, int i) {
        super.setSelected((ReactPicker) view, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public ReactPicker createViewInstance(g0 g0Var) {
        return new ReactPicker(g0Var, 1);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
    public void setBackgroundColor(ReactPicker reactPicker, int i) {
        reactPicker.setStagedBackgroundColor(Integer.valueOf(i));
    }
}
