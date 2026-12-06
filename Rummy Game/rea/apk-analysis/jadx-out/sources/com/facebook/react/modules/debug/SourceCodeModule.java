package com.facebook.react.modules.debug;

import com.facebook.fbreact.specs.NativeSourceCodeSpec;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(name = SourceCodeModule.NAME)
public class SourceCodeModule extends NativeSourceCodeSpec {
    public static final String NAME = "SourceCode";

    public SourceCodeModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.fbreact.specs.NativeSourceCodeSpec
    protected Map<String, Object> getTypedExportedConstants() {
        HashMap map = new HashMap();
        String sourceURL = getReactApplicationContext().getSourceURL();
        com.facebook.infer.annotation.a.d(sourceURL, "No source URL loaded, have you initialised the instance?");
        map.put("scriptURL", sourceURL);
        return map;
    }
}
