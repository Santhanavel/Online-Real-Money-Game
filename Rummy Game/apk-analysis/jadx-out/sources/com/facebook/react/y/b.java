package com.facebook.react.y;

import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.blob.FileReaderModule;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.facebook.react.modules.clipboard.ClipboardModule;
import com.facebook.react.modules.datepicker.DatePickerDialogModule;
import com.facebook.react.modules.dialog.DialogModule;
import com.facebook.react.modules.fresco.FrescoModule;
import com.facebook.react.modules.i18nmanager.I18nManagerModule;
import com.facebook.react.modules.image.ImageLoaderModule;
import com.facebook.react.modules.intent.IntentModule;
import com.facebook.react.modules.network.NetworkingModule;
import com.facebook.react.modules.permissions.PermissionsModule;
import com.facebook.react.modules.share.ShareModule;
import com.facebook.react.modules.sound.SoundManagerModule;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.facebook.react.modules.storage.AsyncStorageModule;
import com.facebook.react.modules.toast.ToastModule;
import com.facebook.react.modules.vibration.VibrationModule;
import com.facebook.react.modules.websocket.WebSocketModule;
import com.facebook.react.t;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.picker.ReactDialogPickerManager;
import com.facebook.react.views.picker.ReactDropdownPickerManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.slider.ReactSliderManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.facebook.react.views.text.ReactRawTextManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.text.ReactVirtualTextViewManager;
import com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;
import com.facebook.react.views.view.ReactViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MainReactPackage.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends t {
    private com.facebook.react.y.a a;

    /* JADX INFO: compiled from: MainReactPackage.java */
    class a implements com.facebook.react.module.model.a {
        final /* synthetic */ Map a;

        a(b bVar, Map map) {
            this.a = map;
        }

        @Override // com.facebook.react.module.model.a
        public Map<String, ReactModuleInfo> a() {
            return this.a;
        }
    }

    public b(com.facebook.react.y.a aVar) {
        this.a = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:74:0x010d  */
    @Override // com.facebook.react.t
    public NativeModule c(String str, ReactApplicationContext reactApplicationContext) {
        byte b2;
        switch (str) {
            case "ToastAndroid":
                b2 = 20;
                break;
            case "AsyncSQLiteDBStorage":
                b2 = 5;
                break;
            case "ImageStoreManager":
                b2 = 12;
                break;
            case "SoundManager":
                b2 = 19;
                break;
            case "DialogManagerAndroid":
                b2 = 8;
                break;
            case "FileReaderModule":
                b2 = 4;
                break;
            case "PermissionsAndroid":
                b2 = 16;
                break;
            case "ImageLoader":
                b2 = 11;
                break;
            case "I18nManager":
                b2 = 10;
                break;
            case "Appearance":
                b2 = 1;
                break;
            case "AccessibilityInfo":
                b2 = 0;
                break;
            case "StatusBarManager":
                b2 = 18;
                break;
            case "WebSocketModule":
                b2 = 22;
                break;
            case "FrescoModule":
                b2 = 9;
                break;
            case "DatePickerAndroid":
                b2 = 7;
                break;
            case "Clipboard":
                b2 = 6;
                break;
            case "IntentAndroid":
                b2 = 13;
                break;
            case "AppState":
                b2 = 2;
                break;
            case "Networking":
                b2 = 15;
                break;
            case "BlobModule":
                b2 = 3;
                break;
            case "ShareModule":
                b2 = 17;
                break;
            case "NativeAnimatedModule":
                b2 = 14;
                break;
            case "Vibration":
                b2 = 21;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                return new AccessibilityInfoModule(reactApplicationContext);
            case 1:
                return new AppearanceModule(reactApplicationContext);
            case 2:
                return new AppStateModule(reactApplicationContext);
            case 3:
                return new BlobModule(reactApplicationContext);
            case 4:
                return new FileReaderModule(reactApplicationContext);
            case 5:
                return new AsyncStorageModule(reactApplicationContext);
            case 6:
                return new ClipboardModule(reactApplicationContext);
            case 7:
                return new DatePickerDialogModule(reactApplicationContext);
            case 8:
                return new DialogModule(reactApplicationContext);
            case 9:
                com.facebook.react.y.a aVar = this.a;
                return new FrescoModule(reactApplicationContext, true, aVar != null ? aVar.a() : null);
            case 10:
                return new I18nManagerModule(reactApplicationContext);
            case 11:
                return new ImageLoaderModule(reactApplicationContext);
            case 12:
                return new ImageStoreManager(reactApplicationContext);
            case 13:
                return new IntentModule(reactApplicationContext);
            case 14:
                return new NativeAnimatedModule(reactApplicationContext);
            case 15:
                return new NetworkingModule(reactApplicationContext);
            case 16:
                return new PermissionsModule(reactApplicationContext);
            case 17:
                return new ShareModule(reactApplicationContext);
            case 18:
                return new StatusBarModule(reactApplicationContext);
            case 19:
                return new SoundManagerModule(reactApplicationContext);
            case 20:
                return new ToastModule(reactApplicationContext);
            case 21:
                return new VibrationModule(reactApplicationContext);
            case 22:
                return new WebSocketModule(reactApplicationContext);
            default:
                return null;
        }
    }

    @Override // com.facebook.react.t, com.facebook.react.o
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ReactDialogPickerManager());
        arrayList.add(new ReactDrawerLayoutManager());
        arrayList.add(new ReactDropdownPickerManager());
        arrayList.add(new ReactHorizontalScrollViewManager());
        arrayList.add(new ReactHorizontalScrollContainerViewManager());
        arrayList.add(new ReactProgressBarViewManager());
        arrayList.add(new ReactScrollViewManager());
        arrayList.add(new ReactSliderManager());
        arrayList.add(new ReactSwitchManager());
        arrayList.add(new SwipeRefreshLayoutManager());
        arrayList.add(new FrescoBasedReactTextInlineImageViewManager());
        arrayList.add(new ReactImageManager());
        arrayList.add(new ReactModalHostManager());
        arrayList.add(new ReactRawTextManager());
        arrayList.add(new ReactTextInputManager());
        arrayList.add(new ReactTextViewManager());
        arrayList.add(new ReactViewManager());
        arrayList.add(new ReactVirtualTextViewManager());
        arrayList.add(new ReactUnimplementedViewManager());
        return arrayList;
    }

    @Override // com.facebook.react.t
    public com.facebook.react.module.model.a e() {
        try {
            return (com.facebook.react.module.model.a) Class.forName("com.facebook.react.shell.MainReactPackage$$ReactModuleInfoProvider").newInstance();
        } catch (ClassNotFoundException unused) {
            Class[] clsArr = {AccessibilityInfoModule.class, AppearanceModule.class, AppStateModule.class, BlobModule.class, FileReaderModule.class, AsyncStorageModule.class, ClipboardModule.class, DatePickerDialogModule.class, DialogModule.class, FrescoModule.class, I18nManagerModule.class, ImageLoaderModule.class, ImageStoreManager.class, IntentModule.class, NativeAnimatedModule.class, NetworkingModule.class, PermissionsModule.class, ShareModule.class, StatusBarModule.class, SoundManagerModule.class, ToastModule.class, VibrationModule.class, WebSocketModule.class};
            HashMap map = new HashMap();
            for (int i = 0; i < 23; i++) {
                Class cls = clsArr[i];
                com.facebook.react.x.a.a aVar = (com.facebook.react.x.a.a) cls.getAnnotation(com.facebook.react.x.a.a.class);
                map.put(aVar.name(), new ReactModuleInfo(aVar.name(), cls.getName(), aVar.canOverrideExistingModule(), aVar.needsEagerInit(), aVar.hasConstants(), aVar.isCxxModule(), TurboModule.class.isAssignableFrom(cls)));
            }
            return new a(this, map);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("No ReactModuleInfoProvider for CoreModulesPackage$$ReactModuleInfoProvider", e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("No ReactModuleInfoProvider for CoreModulesPackage$$ReactModuleInfoProvider", e3);
        }
    }
}
