package com.facebook.react.fabric;

import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.slider.ReactSliderManager;
import com.facebook.react.views.text.ReactRawTextManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.view.ReactViewManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FabricComponents.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final Map<String, String> a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("View", ReactViewManager.REACT_CLASS);
        a.put("Image", ReactImageManager.REACT_CLASS);
        a.put("ScrollView", ReactScrollViewManager.REACT_CLASS);
        a.put("Slider", ReactSliderManager.REACT_CLASS);
        a.put("ModalHostView", ReactModalHostManager.REACT_CLASS);
        a.put("Paragraph", ReactTextViewManager.REACT_CLASS);
        a.put("Text", "RCText");
        a.put("RawText", ReactRawTextManager.REACT_CLASS);
        a.put("ActivityIndicatorView", ReactProgressBarViewManager.REACT_CLASS);
        a.put("ShimmeringView", "RKShimmeringView");
        a.put("TemplateView", "RCTTemplateView");
        a.put("AxialGradientView", "RCTAxialGradientView");
        a.put("Video", "RCTVideo");
        a.put("StickerInputView", "RCTStickerInputView");
        a.put("Map", "RCTMap");
        a.put("WebView", "RCTWebView");
        a.put("Keyframes", "RCTKeyframes");
    }

    public static String a(String str) {
        String str2 = a.get(str);
        return str2 != null ? str2 : str;
    }
}
