package com.facebook.react;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.devsupport.LogBoxModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.bundleloader.NativeDevSplitBundleLoaderModule;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ExceptionsManagerModule;
import com.facebook.react.modules.core.HeadlessJsTaskSupportModule;
import com.facebook.react.modules.core.TimingModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.debug.SourceCodeModule;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.modules.systeminfo.AndroidInfoModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.l0;
import com.facebook.react.uimanager.x0;
import com.facebook.systrace.Systrace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CoreModulesPackage.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends t implements q {
    private final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.react.modules.core.b f2968b;
    private final boolean c;
    private final int d;

    /* JADX INFO: renamed from: com.facebook.react.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CoreModulesPackage.java */
    class C0181a implements com.facebook.react.module.model.a {
        final /* synthetic */ Map a;

        C0181a(a aVar, Map map) {
            this.a = map;
        }

        @Override // com.facebook.react.module.model.a
        public Map<String, ReactModuleInfo> a() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: CoreModulesPackage.java */
    class b implements x0 {
        b() {
        }

        @Override // com.facebook.react.uimanager.x0
        public List<String> a() {
            return a.this.a.B();
        }

        @Override // com.facebook.react.uimanager.x0
        public ViewManager b(String str) {
            return a.this.a.u(str);
        }
    }

    public a(k kVar, com.facebook.react.modules.core.b bVar, l0 l0Var, boolean z, int i) {
        this.a = kVar;
        this.f2968b = bVar;
        this.c = z;
        this.d = i;
    }

    private UIManagerModule h(ReactApplicationContext reactApplicationContext) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_START);
        Systrace.c(0L, "createUIManagerModule");
        try {
            return this.c ? new UIManagerModule(reactApplicationContext, new b(), this.d) : new UIManagerModule(reactApplicationContext, this.a.A(reactApplicationContext), this.d);
        } finally {
            Systrace.g(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_END);
        }
    }

    @Override // com.facebook.react.q
    public void a() {
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_CORE_REACT_PACKAGE_START);
    }

    @Override // com.facebook.react.q
    public void b() {
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_CORE_REACT_PACKAGE_END);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    @Override // com.facebook.react.t
    public NativeModule c(String str, ReactApplicationContext reactApplicationContext) {
        switch (str) {
            case "PlatformConstants":
                return new AndroidInfoModule(reactApplicationContext);
            case "DeviceEventManager":
                return new DeviceEventManagerModule(reactApplicationContext, this.f2968b);
            case "DevSettings":
                return new DevSettingsModule(reactApplicationContext, this.a.z());
            case "ExceptionsManager":
                return new ExceptionsManagerModule(this.a.z());
            case "LogBox":
                return new LogBoxModule(reactApplicationContext, this.a.z());
            case "HeadlessJsTaskSupport":
                return new HeadlessJsTaskSupportModule(reactApplicationContext);
            case "SourceCode":
                return new SourceCodeModule(reactApplicationContext);
            case "Timing":
                return new TimingModule(reactApplicationContext, this.a.z());
            case "UIManager":
                return h(reactApplicationContext);
            case "DeviceInfo":
                return new DeviceInfoModule(reactApplicationContext);
            case "DevSplitBundleLoader":
                return new NativeDevSplitBundleLoaderModule(reactApplicationContext, this.a.z());
            default:
                throw new IllegalArgumentException("In CoreModulesPackage, could not find Native module for " + str);
        }
    }

    @Override // com.facebook.react.t
    public com.facebook.react.module.model.a e() {
        try {
            return (com.facebook.react.module.model.a) Class.forName("com.facebook.react.CoreModulesPackage$$ReactModuleInfoProvider").newInstance();
        } catch (ClassNotFoundException unused) {
            Class[] clsArr = {AndroidInfoModule.class, DeviceEventManagerModule.class, DeviceInfoModule.class, DevSettingsModule.class, ExceptionsManagerModule.class, LogBoxModule.class, HeadlessJsTaskSupportModule.class, SourceCodeModule.class, TimingModule.class, UIManagerModule.class, NativeDevSplitBundleLoaderModule.class};
            HashMap map = new HashMap();
            for (int i = 0; i < 11; i++) {
                Class cls = clsArr[i];
                com.facebook.react.x.a.a aVar = (com.facebook.react.x.a.a) cls.getAnnotation(com.facebook.react.x.a.a.class);
                map.put(aVar.name(), new ReactModuleInfo(aVar.name(), cls.getName(), aVar.canOverrideExistingModule(), aVar.needsEagerInit(), aVar.hasConstants(), aVar.isCxxModule(), TurboModule.class.isAssignableFrom(cls)));
            }
            return new C0181a(this, map);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("No ReactModuleInfoProvider for CoreModulesPackage$$ReactModuleInfoProvider", e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("No ReactModuleInfoProvider for CoreModulesPackage$$ReactModuleInfoProvider", e3);
        }
    }
}
