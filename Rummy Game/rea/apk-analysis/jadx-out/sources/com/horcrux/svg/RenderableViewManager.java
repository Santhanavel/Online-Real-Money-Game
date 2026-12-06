package com.horcrux.svg;

import android.graphics.Matrix;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.g0;
import com.facebook.react.uimanager.i0;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Array;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class RenderableViewManager extends ViewGroupManager<VirtualView> {
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = 5.0f;
    private static final double EPSILON = 1.0E-5d;
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private final String mClassName;
    private final SVGClass svgClass;
    private static final c sMatrixDecompositionContext = new c();
    private static final double[] sTransformDecompositionArray = new double[16];
    private static final SparseArray<RenderableView> mTagToRenderableView = new SparseArray<>();
    private static final SparseArray<Runnable> mTagToRunnable = new SparseArray<>();

    static class CircleViewManager extends RenderableViewManager {
        CircleViewManager() {
            super(SVGClass.RNSVGCircle, null);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(g0 g0Var, View view) {
            super.addEventEmitters(g0Var, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ com.facebook.react.uimanager.w createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ View createViewInstance(g0 g0Var) {
            return super.createViewInstance(g0Var);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(View view) {
            super.onAfterUpdateTransaction((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @com.facebook.react.uimanager.b1.a(name = "cx")
        public void setCx(com.horcrux.svg.a aVar, Dynamic dynamic) {
            aVar.setCx(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "cy")
        public void setCy(com.horcrux.svg.a aVar, Dynamic dynamic) {
            aVar.setCy(dynamic);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
        @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @com.facebook.react.uimanager.b1.a(name = "r")
        public void setR(com.horcrux.svg.a aVar, Dynamic dynamic) {
            aVar.setR(dynamic);
        }
    }

    static class ClipPathViewManager extends GroupViewManager {
        ClipPathViewManager() {
            super(SVGClass.RNSVGClipPath);
        }
    }

    static class DefsViewManager extends RenderableViewManager {
        DefsViewManager() {
            super(SVGClass.RNSVGDefs, null);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(g0 g0Var, View view) {
            super.addEventEmitters(g0Var, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ com.facebook.react.uimanager.w createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ View createViewInstance(g0 g0Var) {
            return super.createViewInstance(g0Var);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(View view) {
            super.onAfterUpdateTransaction((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
        @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }
    }

    static class EllipseViewManager extends RenderableViewManager {
        EllipseViewManager() {
            super(SVGClass.RNSVGEllipse, null);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(g0 g0Var, View view) {
            super.addEventEmitters(g0Var, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ com.facebook.react.uimanager.w createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ View createViewInstance(g0 g0Var) {
            return super.createViewInstance(g0Var);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(View view) {
            super.onAfterUpdateTransaction((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @com.facebook.react.uimanager.b1.a(name = "cx")
        public void setCx(e eVar, Dynamic dynamic) {
            eVar.setCx(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "cy")
        public void setCy(e eVar, Dynamic dynamic) {
            eVar.setCy(dynamic);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
        @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @com.facebook.react.uimanager.b1.a(name = "rx")
        public void setRx(e eVar, Dynamic dynamic) {
            eVar.setRx(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "ry")
        public void setRy(e eVar, Dynamic dynamic) {
            eVar.setRy(dynamic);
        }
    }

    static class ForeignObjectManager extends GroupViewManager {
        ForeignObjectManager() {
            super(SVGClass.RNSVGForeignObject);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)
        public void setHeight(g gVar, Dynamic dynamic) {
            gVar.setHeight(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)
        public void setWidth(g gVar, Dynamic dynamic) {
            gVar.setWidth(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "x")
        public void setX(g gVar, Dynamic dynamic) {
            gVar.setX(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "y")
        public void setY(g gVar, Dynamic dynamic) {
            gVar.setY(dynamic);
        }
    }

    static class GroupViewManager extends RenderableViewManager {
        GroupViewManager() {
            super(SVGClass.RNSVGGroup, null);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(g0 g0Var, View view) {
            super.addEventEmitters(g0Var, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ com.facebook.react.uimanager.w createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ View createViewInstance(g0 g0Var) {
            return super.createViewInstance(g0Var);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(View view) {
            super.onAfterUpdateTransaction((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @com.facebook.react.uimanager.b1.a(name = "font")
        public void setFont(j jVar, ReadableMap readableMap) {
            jVar.setFont(readableMap);
        }

        @com.facebook.react.uimanager.b1.a(name = "fontSize")
        public void setFontSize(j jVar, Dynamic dynamic) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            int i = b.a[dynamic.getType().ordinal()];
            if (i == 1) {
                javaOnlyMap.putDouble("fontSize", dynamic.asDouble());
            } else if (i != 2) {
                return;
            } else {
                javaOnlyMap.putString("fontSize", dynamic.asString());
            }
            jVar.setFont(javaOnlyMap);
        }

        @com.facebook.react.uimanager.b1.a(name = "fontWeight")
        public void setFontWeight(j jVar, Dynamic dynamic) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            int i = b.a[dynamic.getType().ordinal()];
            if (i == 1) {
                javaOnlyMap.putDouble("fontWeight", dynamic.asDouble());
            } else if (i != 2) {
                return;
            } else {
                javaOnlyMap.putString("fontWeight", dynamic.asString());
            }
            jVar.setFont(javaOnlyMap);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
        @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        GroupViewManager(SVGClass sVGClass) {
            super(sVGClass, null);
        }
    }

    static class ImageViewManager extends RenderableViewManager {
        ImageViewManager() {
            super(SVGClass.RNSVGImage, null);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(g0 g0Var, View view) {
            super.addEventEmitters(g0Var, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ com.facebook.react.uimanager.w createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ View createViewInstance(g0 g0Var) {
            return super.createViewInstance(g0Var);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(View view) {
            super.onAfterUpdateTransaction((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @com.facebook.react.uimanager.b1.a(name = "align")
        public void setAlign(k kVar, String str) {
            kVar.setAlign(str);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)
        public void setHeight(k kVar, Dynamic dynamic) {
            kVar.setHeight(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "meetOrSlice")
        public void setMeetOrSlice(k kVar, int i) {
            kVar.setMeetOrSlice(i);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
        @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @com.facebook.react.uimanager.b1.a(name = "src")
        public void setSrc(k kVar, ReadableMap readableMap) {
            kVar.setSrc(readableMap);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)
        public void setWidth(k kVar, Dynamic dynamic) {
            kVar.setWidth(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "x")
        public void setX(k kVar, Dynamic dynamic) {
            kVar.setX(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "y")
        public void setY(k kVar, Dynamic dynamic) {
            kVar.setY(dynamic);
        }
    }

    static class LineViewManager extends RenderableViewManager {
        LineViewManager() {
            super(SVGClass.RNSVGLine, null);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(g0 g0Var, View view) {
            super.addEventEmitters(g0Var, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ com.facebook.react.uimanager.w createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ View createViewInstance(g0 g0Var) {
            return super.createViewInstance(g0Var);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(View view) {
            super.onAfterUpdateTransaction((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
        @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @com.facebook.react.uimanager.b1.a(name = "x1")
        public void setX1(l lVar, Dynamic dynamic) {
            lVar.setX1(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "x2")
        public void setX2(l lVar, Dynamic dynamic) {
            lVar.setX2(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "y1")
        public void setY1(l lVar, Dynamic dynamic) {
            lVar.setY1(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "y2")
        public void setY2(l lVar, Dynamic dynamic) {
            lVar.setY2(dynamic);
        }
    }

    static class LinearGradientManager extends RenderableViewManager {
        LinearGradientManager() {
            super(SVGClass.RNSVGLinearGradient, null);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(g0 g0Var, View view) {
            super.addEventEmitters(g0Var, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ com.facebook.react.uimanager.w createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ View createViewInstance(g0 g0Var) {
            return super.createViewInstance(g0Var);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(View view) {
            super.onAfterUpdateTransaction((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @com.facebook.react.uimanager.b1.a(name = "gradient")
        public void setGradient(m mVar, ReadableArray readableArray) {
            mVar.setGradient(readableArray);
        }

        @com.facebook.react.uimanager.b1.a(name = "gradientTransform")
        public void setGradientTransform(m mVar, ReadableArray readableArray) {
            mVar.setGradientTransform(readableArray);
        }

        @com.facebook.react.uimanager.b1.a(name = "gradientUnits")
        public void setGradientUnits(m mVar, int i) {
            mVar.setGradientUnits(i);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
        @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @com.facebook.react.uimanager.b1.a(name = "x1")
        public void setX1(m mVar, Dynamic dynamic) {
            mVar.setX1(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "x2")
        public void setX2(m mVar, Dynamic dynamic) {
            mVar.setX2(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "y1")
        public void setY1(m mVar, Dynamic dynamic) {
            mVar.setY1(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "y2")
        public void setY2(m mVar, Dynamic dynamic) {
            mVar.setY2(dynamic);
        }
    }

    static class MarkerManager extends GroupViewManager {
        MarkerManager() {
            super(SVGClass.RNSVGMarker);
        }

        @com.facebook.react.uimanager.b1.a(name = "align")
        public void setAlign(n nVar, String str) {
            nVar.setAlign(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "markerHeight")
        public void setMarkerHeight(n nVar, Dynamic dynamic) {
            nVar.setMarkerHeight(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "markerUnits")
        public void setMarkerUnits(n nVar, String str) {
            nVar.setMarkerUnits(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "markerWidth")
        public void setMarkerWidth(n nVar, Dynamic dynamic) {
            nVar.setMarkerWidth(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "meetOrSlice")
        public void setMeetOrSlice(n nVar, int i) {
            nVar.setMeetOrSlice(i);
        }

        @com.facebook.react.uimanager.b1.a(name = "minX")
        public void setMinX(n nVar, float f) {
            nVar.setMinX(f);
        }

        @com.facebook.react.uimanager.b1.a(name = "minY")
        public void setMinY(n nVar, float f) {
            nVar.setMinY(f);
        }

        @com.facebook.react.uimanager.b1.a(name = "orient")
        public void setOrient(n nVar, String str) {
            nVar.setOrient(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "refX")
        public void setRefX(n nVar, Dynamic dynamic) {
            nVar.setRefX(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "refY")
        public void setRefY(n nVar, Dynamic dynamic) {
            nVar.setRefY(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "vbHeight")
        public void setVbHeight(n nVar, float f) {
            nVar.setVbHeight(f);
        }

        @com.facebook.react.uimanager.b1.a(name = "vbWidth")
        public void setVbWidth(n nVar, float f) {
            nVar.setVbWidth(f);
        }
    }

    static class MaskManager extends GroupViewManager {
        MaskManager() {
            super(SVGClass.RNSVGMask);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)
        public void setHeight(o oVar, Dynamic dynamic) {
            oVar.setHeight(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "maskContentUnits")
        public void setMaskContentUnits(o oVar, int i) {
            oVar.setMaskContentUnits(i);
        }

        @com.facebook.react.uimanager.b1.a(name = "maskTransform")
        public void setMaskTransform(o oVar, ReadableArray readableArray) {
            oVar.setMaskTransform(readableArray);
        }

        @com.facebook.react.uimanager.b1.a(name = "maskUnits")
        public void setMaskUnits(o oVar, int i) {
            oVar.setMaskUnits(i);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)
        public void setWidth(o oVar, Dynamic dynamic) {
            oVar.setWidth(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "x")
        public void setX(o oVar, Dynamic dynamic) {
            oVar.setX(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "y")
        public void setY(o oVar, Dynamic dynamic) {
            oVar.setY(dynamic);
        }
    }

    static class PathViewManager extends RenderableViewManager {
        PathViewManager() {
            super(SVGClass.RNSVGPath, null);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(g0 g0Var, View view) {
            super.addEventEmitters(g0Var, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ com.facebook.react.uimanager.w createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ View createViewInstance(g0 g0Var) {
            return super.createViewInstance(g0Var);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(View view) {
            super.onAfterUpdateTransaction((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @com.facebook.react.uimanager.b1.a(name = "d")
        public void setD(s sVar, String str) {
            sVar.setD(str);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
        @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }
    }

    static class PatternManager extends GroupViewManager {
        PatternManager() {
            super(SVGClass.RNSVGPattern);
        }

        @com.facebook.react.uimanager.b1.a(name = "align")
        public void setAlign(t tVar, String str) {
            tVar.setAlign(str);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)
        public void setHeight(t tVar, Dynamic dynamic) {
            tVar.setHeight(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "meetOrSlice")
        public void setMeetOrSlice(t tVar, int i) {
            tVar.setMeetOrSlice(i);
        }

        @com.facebook.react.uimanager.b1.a(name = "minX")
        public void setMinX(t tVar, float f) {
            tVar.setMinX(f);
        }

        @com.facebook.react.uimanager.b1.a(name = "minY")
        public void setMinY(t tVar, float f) {
            tVar.setMinY(f);
        }

        @com.facebook.react.uimanager.b1.a(name = "patternContentUnits")
        public void setPatternContentUnits(t tVar, int i) {
            tVar.setPatternContentUnits(i);
        }

        @com.facebook.react.uimanager.b1.a(name = "patternTransform")
        public void setPatternTransform(t tVar, ReadableArray readableArray) {
            tVar.setPatternTransform(readableArray);
        }

        @com.facebook.react.uimanager.b1.a(name = "patternUnits")
        public void setPatternUnits(t tVar, int i) {
            tVar.setPatternUnits(i);
        }

        @com.facebook.react.uimanager.b1.a(name = "vbHeight")
        public void setVbHeight(t tVar, float f) {
            tVar.setVbHeight(f);
        }

        @com.facebook.react.uimanager.b1.a(name = "vbWidth")
        public void setVbWidth(t tVar, float f) {
            tVar.setVbWidth(f);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)
        public void setWidth(t tVar, Dynamic dynamic) {
            tVar.setWidth(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "x")
        public void setX(t tVar, Dynamic dynamic) {
            tVar.setX(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "y")
        public void setY(t tVar, Dynamic dynamic) {
            tVar.setY(dynamic);
        }
    }

    static class RadialGradientManager extends RenderableViewManager {
        RadialGradientManager() {
            super(SVGClass.RNSVGRadialGradient, null);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(g0 g0Var, View view) {
            super.addEventEmitters(g0Var, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ com.facebook.react.uimanager.w createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ View createViewInstance(g0 g0Var) {
            return super.createViewInstance(g0Var);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(View view) {
            super.onAfterUpdateTransaction((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @com.facebook.react.uimanager.b1.a(name = "cx")
        public void setCx(x xVar, Dynamic dynamic) {
            xVar.setCx(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "cy")
        public void setCy(x xVar, Dynamic dynamic) {
            xVar.setCy(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "fx")
        public void setFx(x xVar, Dynamic dynamic) {
            xVar.setFx(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "fy")
        public void setFy(x xVar, Dynamic dynamic) {
            xVar.setFy(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "gradient")
        public void setGradient(x xVar, ReadableArray readableArray) {
            xVar.setGradient(readableArray);
        }

        @com.facebook.react.uimanager.b1.a(name = "gradientTransform")
        public void setGradientTransform(x xVar, ReadableArray readableArray) {
            xVar.setGradientTransform(readableArray);
        }

        @com.facebook.react.uimanager.b1.a(name = "gradientUnits")
        public void setGradientUnits(x xVar, int i) {
            xVar.setGradientUnits(i);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
        @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @com.facebook.react.uimanager.b1.a(name = "rx")
        public void setRx(x xVar, Dynamic dynamic) {
            xVar.setRx(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "ry")
        public void setRy(x xVar, Dynamic dynamic) {
            xVar.setRy(dynamic);
        }
    }

    static class RectViewManager extends RenderableViewManager {
        RectViewManager() {
            super(SVGClass.RNSVGRect, null);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(g0 g0Var, View view) {
            super.addEventEmitters(g0Var, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ com.facebook.react.uimanager.w createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ View createViewInstance(g0 g0Var) {
            return super.createViewInstance(g0Var);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(View view) {
            super.onAfterUpdateTransaction((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)
        public void setHeight(y yVar, Dynamic dynamic) {
            yVar.setHeight(dynamic);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
        @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @com.facebook.react.uimanager.b1.a(name = "rx")
        public void setRx(y yVar, Dynamic dynamic) {
            yVar.setRx(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "ry")
        public void setRy(y yVar, Dynamic dynamic) {
            yVar.setRy(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)
        public void setWidth(y yVar, Dynamic dynamic) {
            yVar.setWidth(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "x")
        public void setX(y yVar, Dynamic dynamic) {
            yVar.setX(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "y")
        public void setY(y yVar, Dynamic dynamic) {
            yVar.setY(dynamic);
        }
    }

    private enum SVGClass {
        RNSVGGroup,
        RNSVGPath,
        RNSVGText,
        RNSVGTSpan,
        RNSVGTextPath,
        RNSVGImage,
        RNSVGCircle,
        RNSVGEllipse,
        RNSVGLine,
        RNSVGRect,
        RNSVGClipPath,
        RNSVGDefs,
        RNSVGUse,
        RNSVGSymbol,
        RNSVGLinearGradient,
        RNSVGRadialGradient,
        RNSVGPattern,
        RNSVGMask,
        RNSVGMarker,
        RNSVGForeignObject
    }

    static class SymbolManager extends GroupViewManager {
        SymbolManager() {
            super(SVGClass.RNSVGSymbol);
        }

        @com.facebook.react.uimanager.b1.a(name = "align")
        public void setAlign(a0 a0Var, String str) {
            a0Var.setAlign(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "meetOrSlice")
        public void setMeetOrSlice(a0 a0Var, int i) {
            a0Var.setMeetOrSlice(i);
        }

        @com.facebook.react.uimanager.b1.a(name = "minX")
        public void setMinX(a0 a0Var, float f) {
            a0Var.setMinX(f);
        }

        @com.facebook.react.uimanager.b1.a(name = "minY")
        public void setMinY(a0 a0Var, float f) {
            a0Var.setMinY(f);
        }

        @com.facebook.react.uimanager.b1.a(name = "vbHeight")
        public void setVbHeight(a0 a0Var, float f) {
            a0Var.setVbHeight(f);
        }

        @com.facebook.react.uimanager.b1.a(name = "vbWidth")
        public void setVbWidth(a0 a0Var, float f) {
            a0Var.setVbWidth(f);
        }
    }

    static class TSpanViewManager extends TextViewManager {
        TSpanViewManager() {
            super(SVGClass.RNSVGTSpan);
        }

        @com.facebook.react.uimanager.b1.a(name = "content")
        public void setContent(b0 b0Var, String str) {
            b0Var.setContent(str);
        }
    }

    static class TextPathViewManager extends TextViewManager {
        TextPathViewManager() {
            super(SVGClass.RNSVGTextPath);
        }

        @com.facebook.react.uimanager.b1.a(name = "href")
        public void setHref(c0 c0Var, String str) {
            c0Var.setHref(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "method")
        public void setMethod(c0 c0Var, String str) {
            c0Var.setMethod(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "midLine")
        public void setSharp(c0 c0Var, String str) {
            c0Var.setSharp(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "side")
        public void setSide(c0 c0Var, String str) {
            c0Var.setSide(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "spacing")
        public void setSpacing(c0 c0Var, String str) {
            c0Var.setSpacing(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "startOffset")
        public void setStartOffset(c0 c0Var, Dynamic dynamic) {
            c0Var.setStartOffset(dynamic);
        }
    }

    static class TextViewManager extends GroupViewManager {
        TextViewManager() {
            super(SVGClass.RNSVGText);
        }

        @com.facebook.react.uimanager.b1.a(name = "baselineShift")
        public void setBaselineShift(d0 d0Var, Dynamic dynamic) {
            d0Var.setBaselineShift(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "dx")
        public void setDeltaX(d0 d0Var, Dynamic dynamic) {
            d0Var.setDeltaX(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "dy")
        public void setDeltaY(d0 d0Var, Dynamic dynamic) {
            d0Var.setDeltaY(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "font")
        public void setFont(d0 d0Var, ReadableMap readableMap) {
            d0Var.setFont(readableMap);
        }

        @com.facebook.react.uimanager.b1.a(name = "inlineSize")
        public void setInlineSize(d0 d0Var, Dynamic dynamic) {
            d0Var.setInlineSize(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "lengthAdjust")
        public void setLengthAdjust(d0 d0Var, String str) {
            d0Var.setLengthAdjust(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "alignmentBaseline")
        public void setMethod(d0 d0Var, String str) {
            d0Var.setMethod(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "rotate")
        public void setRotate(d0 d0Var, Dynamic dynamic) {
            d0Var.setRotate(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "textLength")
        public void setTextLength(d0 d0Var, Dynamic dynamic) {
            d0Var.setTextLength(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "verticalAlign")
        public void setVerticalAlign(d0 d0Var, String str) {
            d0Var.setVerticalAlign(str);
        }

        @com.facebook.react.uimanager.b1.a(name = "x")
        public void setX(d0 d0Var, Dynamic dynamic) {
            d0Var.setPositionX(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "y")
        public void setY(d0 d0Var, Dynamic dynamic) {
            d0Var.setPositionY(dynamic);
        }

        TextViewManager(SVGClass sVGClass) {
            super(sVGClass);
        }
    }

    static class UseViewManager extends RenderableViewManager {
        UseViewManager() {
            super(SVGClass.RNSVGUse, null);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(g0 g0Var, View view) {
            super.addEventEmitters(g0Var, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ com.facebook.react.uimanager.w createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ View createViewInstance(g0 g0Var) {
            return super.createViewInstance(g0Var);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(View view) {
            super.onAfterUpdateTransaction((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)
        public void setHeight(e0 e0Var, Dynamic dynamic) {
            e0Var.setHeight(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "href")
        public void setHref(e0 e0Var, String str) {
            e0Var.setHref(str);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
        @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)
        public void setWidth(e0 e0Var, Dynamic dynamic) {
            e0Var.setWidth(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "x")
        public void setX(e0 e0Var, Dynamic dynamic) {
            e0Var.setX(dynamic);
        }

        @com.facebook.react.uimanager.b1.a(name = "y")
        public void setY(e0 e0Var, Dynamic dynamic) {
            e0Var.setY(dynamic);
        }
    }

    class a implements ViewGroup.OnHierarchyChangeListener {
        a() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view instanceof VirtualView) {
                RenderableViewManager.this.invalidateSvgView((VirtualView) view);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view instanceof VirtualView) {
                RenderableViewManager.this.invalidateSvgView((VirtualView) view);
            }
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f4974b;

        static {
            int[] iArr = new int[SVGClass.values().length];
            f4974b = iArr;
            try {
                iArr[SVGClass.RNSVGGroup.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4974b[SVGClass.RNSVGPath.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4974b[SVGClass.RNSVGCircle.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4974b[SVGClass.RNSVGEllipse.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4974b[SVGClass.RNSVGLine.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4974b[SVGClass.RNSVGRect.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4974b[SVGClass.RNSVGText.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4974b[SVGClass.RNSVGTSpan.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4974b[SVGClass.RNSVGTextPath.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4974b[SVGClass.RNSVGImage.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4974b[SVGClass.RNSVGClipPath.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4974b[SVGClass.RNSVGDefs.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f4974b[SVGClass.RNSVGUse.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f4974b[SVGClass.RNSVGSymbol.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f4974b[SVGClass.RNSVGLinearGradient.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f4974b[SVGClass.RNSVGRadialGradient.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f4974b[SVGClass.RNSVGPattern.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f4974b[SVGClass.RNSVGMask.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f4974b[SVGClass.RNSVGMarker.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f4974b[SVGClass.RNSVGForeignObject.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            int[] iArr2 = new int[ReadableType.values().length];
            a = iArr2;
            try {
                iArr2[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    static class c extends com.facebook.react.uimanager.j.a {
        final double[] f = new double[4];
        final double[] g = new double[3];
        final double[] h = new double[3];
        final double[] i = new double[3];
        final double[] j = new double[3];

        c() {
        }
    }

    class d extends com.facebook.react.uimanager.i {
        d(RenderableViewManager renderableViewManager) {
        }

        @com.facebook.react.uimanager.b1.b(names = {"alignSelf", "alignItems", "collapsable", "flex", "flexBasis", "flexDirection", "flexGrow", "flexShrink", "flexWrap", "justifyContent", "overflow", "alignContent", "display", "position", "right", "top", "bottom", "left", "start", "end", ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, "minWidth", "maxWidth", "minHeight", "maxHeight", "margin", "marginVertical", "marginHorizontal", "marginLeft", "marginRight", "marginTop", "marginBottom", "marginStart", "marginEnd", "padding", "paddingVertical", "paddingHorizontal", "paddingLeft", "paddingRight", "paddingTop", "paddingBottom", "paddingStart", "paddingEnd", "borderWidth", "borderStartWidth", "borderEndWidth", "borderTopWidth", "borderBottomWidth", "borderLeftWidth", "borderRightWidth"})
        public void ignoreLayoutProps(int i, Dynamic dynamic) {
        }
    }

    /* synthetic */ RenderableViewManager(SVGClass sVGClass, a aVar) {
        this(sVGClass);
    }

    private static void decomposeMatrix() {
        c cVar = sMatrixDecompositionContext;
        double[] dArr = cVar.f;
        double[] dArr2 = cVar.g;
        double[] dArr3 = cVar.h;
        double[] dArr4 = cVar.i;
        double[] dArr5 = cVar.j;
        if (isZero(sTransformDecompositionArray[15])) {
            return;
        }
        double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) double.class, 4, 4);
        double[] dArr7 = new double[16];
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < 4; i2++) {
                double[] dArr8 = sTransformDecompositionArray;
                int i3 = (i * 4) + i2;
                double d3 = dArr8[i3] / dArr8[15];
                dArr6[i][i2] = d3;
                if (i2 == 3) {
                    d3 = 0.0d;
                }
                dArr7[i3] = d3;
            }
        }
        dArr7[15] = 1.0d;
        if (isZero(com.facebook.react.uimanager.j.m(dArr7))) {
            return;
        }
        if (isZero(dArr6[0][3]) && isZero(dArr6[1][3]) && isZero(dArr6[2][3])) {
            dArr[2] = 0.0d;
            dArr[1] = 0.0d;
            dArr[0] = 0.0d;
            dArr[3] = 1.0d;
        } else {
            com.facebook.react.uimanager.j.q(new double[]{dArr6[0][3], dArr6[1][3], dArr6[2][3], dArr6[3][3]}, com.facebook.react.uimanager.j.t(com.facebook.react.uimanager.j.n(dArr7)), dArr);
        }
        System.arraycopy(dArr6[3], 0, dArr4, 0, 3);
        double[][] dArr9 = (double[][]) Array.newInstance((Class<?>) double.class, 3, 3);
        for (int i4 = 0; i4 < 3; i4++) {
            dArr9[i4][0] = dArr6[i4][0];
            dArr9[i4][1] = dArr6[i4][1];
            dArr9[i4][2] = dArr6[i4][2];
        }
        dArr2[0] = com.facebook.react.uimanager.j.x(dArr9[0]);
        dArr9[0] = com.facebook.react.uimanager.j.y(dArr9[0], dArr2[0]);
        dArr3[0] = com.facebook.react.uimanager.j.w(dArr9[0], dArr9[1]);
        dArr9[1] = com.facebook.react.uimanager.j.u(dArr9[1], dArr9[0], 1.0d, -dArr3[0]);
        dArr3[0] = com.facebook.react.uimanager.j.w(dArr9[0], dArr9[1]);
        dArr9[1] = com.facebook.react.uimanager.j.u(dArr9[1], dArr9[0], 1.0d, -dArr3[0]);
        dArr2[1] = com.facebook.react.uimanager.j.x(dArr9[1]);
        dArr9[1] = com.facebook.react.uimanager.j.y(dArr9[1], dArr2[1]);
        dArr3[0] = dArr3[0] / dArr2[1];
        dArr3[1] = com.facebook.react.uimanager.j.w(dArr9[0], dArr9[2]);
        dArr9[2] = com.facebook.react.uimanager.j.u(dArr9[2], dArr9[0], 1.0d, -dArr3[1]);
        dArr3[2] = com.facebook.react.uimanager.j.w(dArr9[1], dArr9[2]);
        dArr9[2] = com.facebook.react.uimanager.j.u(dArr9[2], dArr9[1], 1.0d, -dArr3[2]);
        dArr2[2] = com.facebook.react.uimanager.j.x(dArr9[2]);
        dArr9[2] = com.facebook.react.uimanager.j.y(dArr9[2], dArr2[2]);
        dArr3[1] = dArr3[1] / dArr2[2];
        dArr3[2] = dArr3[2] / dArr2[2];
        if (com.facebook.react.uimanager.j.w(dArr9[0], com.facebook.react.uimanager.j.v(dArr9[1], dArr9[2])) < 0.0d) {
            for (int i5 = 0; i5 < 3; i5++) {
                dArr2[i5] = dArr2[i5] * (-1.0d);
                double[] dArr10 = dArr9[i5];
                dArr10[0] = dArr10[0] * (-1.0d);
                double[] dArr11 = dArr9[i5];
                dArr11[1] = dArr11[1] * (-1.0d);
                double[] dArr12 = dArr9[i5];
                dArr12[2] = dArr12[2] * (-1.0d);
            }
        }
        dArr5[0] = com.facebook.react.uimanager.j.s((-Math.atan2(dArr9[2][1], dArr9[2][2])) * 57.29577951308232d);
        dArr5[1] = com.facebook.react.uimanager.j.s((-Math.atan2(-dArr9[2][0], Math.sqrt((dArr9[2][1] * dArr9[2][1]) + (dArr9[2][2] * dArr9[2][2])))) * 57.29577951308232d);
        dArr5[2] = com.facebook.react.uimanager.j.s((-Math.atan2(dArr9[1][0], dArr9[0][0])) * 57.29577951308232d);
    }

    static RenderableView getRenderableViewByTag(int i) {
        return mTagToRenderableView.get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invalidateSvgView(VirtualView virtualView) {
        SvgView svgView = virtualView.getSvgView();
        if (svgView != null) {
            svgView.invalidate();
        }
        if (virtualView instanceof d0) {
            ((d0) virtualView).o().clearChildCache();
        }
    }

    private static boolean isZero(double d3) {
        return !Double.isNaN(d3) && Math.abs(d3) < EPSILON;
    }

    private static void resetTransformProperty(View view) {
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setRotation(0.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setCameraDistance(0.0f);
    }

    static void runWhenViewIsAvailable(int i, Runnable runnable) {
        mTagToRunnable.put(i, runnable);
    }

    static void setRenderableView(int i, RenderableView renderableView) {
        mTagToRenderableView.put(i, renderableView);
        Runnable runnable = mTagToRunnable.get(i);
        if (runnable != null) {
            runnable.run();
            mTagToRunnable.delete(i);
        }
    }

    private static void setTransformProperty(View view, ReadableArray readableArray) {
        i0.b(readableArray, sTransformDecompositionArray);
        decomposeMatrix();
        view.setTranslationX(com.facebook.react.uimanager.o.c((float) sMatrixDecompositionContext.i[0]));
        view.setTranslationY(com.facebook.react.uimanager.o.c((float) sMatrixDecompositionContext.i[1]));
        view.setRotation((float) sMatrixDecompositionContext.j[2]);
        view.setRotationX((float) sMatrixDecompositionContext.j[0]);
        view.setRotationY((float) sMatrixDecompositionContext.j[1]);
        view.setScaleX((float) sMatrixDecompositionContext.g[0]);
        view.setScaleY((float) sMatrixDecompositionContext.g[1]);
        double[] dArr = sMatrixDecompositionContext.f;
        if (dArr.length > 2) {
            float f = (float) dArr[2];
            if (f == 0.0f) {
                f = 7.8125E-4f;
            }
            float f3 = (-1.0f) / f;
            float f4 = com.facebook.react.uimanager.c.e().density;
            view.setCameraDistance(f4 * f4 * f3 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return this.mClassName;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<d> getShadowNodeClass() {
        return d.class;
    }

    @com.facebook.react.uimanager.b1.a(name = "clipPath")
    public void setClipPath(VirtualView virtualView, String str) {
        virtualView.setClipPath(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "clipRule")
    public void setClipRule(VirtualView virtualView, int i) {
        virtualView.setClipRule(i);
    }

    @com.facebook.react.uimanager.b1.a(name = "display")
    public void setDisplay(VirtualView virtualView, String str) {
        virtualView.setDisplay(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "fill")
    public void setFill(RenderableView renderableView, Dynamic dynamic) {
        renderableView.setFill(dynamic);
    }

    @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "fillOpacity")
    public void setFillOpacity(RenderableView renderableView, float f) {
        renderableView.setFillOpacity(f);
    }

    @com.facebook.react.uimanager.b1.a(defaultInt = 1, name = "fillRule")
    public void setFillRule(RenderableView renderableView, int i) {
        renderableView.setFillRule(i);
    }

    @com.facebook.react.uimanager.b1.a(name = "markerEnd")
    public void setMarkerEnd(VirtualView virtualView, String str) {
        virtualView.setMarkerEnd(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "markerMid")
    public void setMarkerMid(VirtualView virtualView, String str) {
        virtualView.setMarkerMid(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "markerStart")
    public void setMarkerStart(VirtualView virtualView, String str) {
        virtualView.setMarkerStart(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "mask")
    public void setMask(VirtualView virtualView, String str) {
        virtualView.setMask(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "matrix")
    public void setMatrix(VirtualView virtualView, Dynamic dynamic) {
        virtualView.setMatrix(dynamic);
    }

    @com.facebook.react.uimanager.b1.a(name = "name")
    public void setName(VirtualView virtualView, String str) {
        virtualView.setName(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "onLayout")
    public void setOnLayout(VirtualView virtualView, boolean z) {
        virtualView.setOnLayout(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "pointerEvents")
    public void setPointerEvents(VirtualView virtualView, String str) {
        if (str == null) {
            virtualView.setPointerEvents(PointerEvents.AUTO);
        } else {
            virtualView.setPointerEvents(PointerEvents.valueOf(str.toUpperCase(Locale.US).replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "_")));
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "propList")
    public void setPropList(RenderableView renderableView, ReadableArray readableArray) {
        renderableView.setPropList(readableArray);
    }

    @com.facebook.react.uimanager.b1.a(name = "responsible")
    public void setResponsible(VirtualView virtualView, boolean z) {
        virtualView.setResponsible(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "stroke")
    public void setStroke(RenderableView renderableView, Dynamic dynamic) {
        renderableView.setStroke(dynamic);
    }

    @com.facebook.react.uimanager.b1.a(name = "strokeDasharray")
    public void setStrokeDasharray(RenderableView renderableView, ReadableArray readableArray) {
        renderableView.setStrokeDasharray(readableArray);
    }

    @com.facebook.react.uimanager.b1.a(name = "strokeDashoffset")
    public void setStrokeDashoffset(RenderableView renderableView, float f) {
        renderableView.setStrokeDashoffset(f);
    }

    @com.facebook.react.uimanager.b1.a(defaultInt = 1, name = "strokeLinecap")
    public void setStrokeLinecap(RenderableView renderableView, int i) {
        renderableView.setStrokeLinecap(i);
    }

    @com.facebook.react.uimanager.b1.a(defaultInt = 1, name = "strokeLinejoin")
    public void setStrokeLinejoin(RenderableView renderableView, int i) {
        renderableView.setStrokeLinejoin(i);
    }

    @com.facebook.react.uimanager.b1.a(defaultFloat = 4.0f, name = "strokeMiterlimit")
    public void setStrokeMiterlimit(RenderableView renderableView, float f) {
        renderableView.setStrokeMiterlimit(f);
    }

    @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "strokeOpacity")
    public void setStrokeOpacity(RenderableView renderableView, float f) {
        renderableView.setStrokeOpacity(f);
    }

    @com.facebook.react.uimanager.b1.a(name = "strokeWidth")
    public void setStrokeWidth(RenderableView renderableView, Dynamic dynamic) {
        renderableView.setStrokeWidth(dynamic);
    }

    @com.facebook.react.uimanager.b1.a(name = "transform")
    public void setTransform(VirtualView virtualView, Dynamic dynamic) {
        if (dynamic.getType() != ReadableType.Array) {
            return;
        }
        ReadableArray readableArrayAsArray = dynamic.asArray();
        if (readableArrayAsArray == null) {
            resetTransformProperty(virtualView);
        } else {
            setTransformProperty(virtualView, readableArrayAsArray);
        }
        Matrix matrix = virtualView.getMatrix();
        virtualView.mTransform = matrix;
        virtualView.mTransformInvertible = matrix.invert(virtualView.mInvTransform);
    }

    @com.facebook.react.uimanager.b1.a(name = "vectorEffect")
    public void setVectorEffect(RenderableView renderableView, int i) {
        renderableView.setVectorEffect(i);
    }

    private RenderableViewManager(SVGClass sVGClass) {
        this.svgClass = sVGClass;
        this.mClassName = sVGClass.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(g0 g0Var, VirtualView virtualView) {
        super.addEventEmitters(g0Var, virtualView);
        virtualView.setOnHierarchyChangeListener(new a());
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public com.facebook.react.uimanager.i createShadowNodeInstance() {
        return new d(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public VirtualView createViewInstance(g0 g0Var) {
        switch (b.f4974b[this.svgClass.ordinal()]) {
            case 1:
                return new j(g0Var);
            case 2:
                return new s(g0Var);
            case 3:
                return new com.horcrux.svg.a(g0Var);
            case 4:
                return new e(g0Var);
            case 5:
                return new l(g0Var);
            case 6:
                return new y(g0Var);
            case 7:
                return new d0(g0Var);
            case 8:
                return new b0(g0Var);
            case 9:
                return new c0(g0Var);
            case 10:
                return new k(g0Var);
            case 11:
                return new com.horcrux.svg.b(g0Var);
            case 12:
                return new com.horcrux.svg.d(g0Var);
            case 13:
                return new e0(g0Var);
            case 14:
                return new a0(g0Var);
            case 15:
                return new m(g0Var);
            case 16:
                return new x(g0Var);
            case 17:
                return new t(g0Var);
            case 18:
                return new o(g0Var);
            case 19:
                return new n(g0Var);
            case 20:
                return new g(g0Var);
            default:
                throw new IllegalStateException("Unexpected type " + this.svgClass.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(VirtualView virtualView) {
        super.onAfterUpdateTransaction(virtualView);
        invalidateSvgView(virtualView);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(VirtualView virtualView) {
        super.onDropViewInstance(virtualView);
        mTagToRenderableView.remove(virtualView.getId());
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
    public void setOpacity(VirtualView virtualView, float f) {
        virtualView.setOpacity(f);
    }
}
