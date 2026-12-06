package com.facebook.react.views.scroll;

import androidx.core.util.f;
import com.facebook.infer.annotation.a;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.c;
import com.facebook.react.uimanager.o;
import com.facebook.react.views.text.ReactBaseTextShadowNode;

/* JADX INFO: loaded from: classes2.dex */
public class ScrollEvent extends c<ScrollEvent> {
    private static final f<ScrollEvent> EVENTS_POOL = new f<>(3);
    private int mContentHeight;
    private int mContentWidth;
    private ScrollEventType mScrollEventType;
    private int mScrollViewHeight;
    private int mScrollViewWidth;
    private int mScrollX;
    private int mScrollY;
    private double mXVelocity;
    private double mYVelocity;

    private ScrollEvent() {
    }

    private void init(int i, int i2, ScrollEventType scrollEventType, int i3, int i4, float f, float f3, int i5, int i6, int i7, int i8) {
        super.init(i, i2);
        this.mScrollEventType = scrollEventType;
        this.mScrollX = i3;
        this.mScrollY = i4;
        this.mXVelocity = f;
        this.mYVelocity = f3;
        this.mContentWidth = i5;
        this.mContentHeight = i6;
        this.mScrollViewWidth = i7;
        this.mScrollViewHeight = i8;
    }

    @Deprecated
    public static ScrollEvent obtain(int i, ScrollEventType scrollEventType, int i2, int i3, float f, float f3, int i4, int i5, int i6, int i7) {
        return obtain(-1, i, scrollEventType, i2, i3, f, f3, i4, i5, i6, i7);
    }

    @Override // com.facebook.react.uimanager.events.c
    public boolean canCoalesce() {
        return this.mScrollEventType == ScrollEventType.SCROLL;
    }

    @Override // com.facebook.react.uimanager.events.c
    public short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.c
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("top", 0.0d);
        writableMapCreateMap.putDouble("bottom", 0.0d);
        writableMapCreateMap.putDouble("left", 0.0d);
        writableMapCreateMap.putDouble("right", 0.0d);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putDouble("x", o.a(this.mScrollX));
        writableMapCreateMap2.putDouble("y", o.a(this.mScrollY));
        WritableMap writableMapCreateMap3 = Arguments.createMap();
        writableMapCreateMap3.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, o.a(this.mContentWidth));
        writableMapCreateMap3.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, o.a(this.mContentHeight));
        WritableMap writableMapCreateMap4 = Arguments.createMap();
        writableMapCreateMap4.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, o.a(this.mScrollViewWidth));
        writableMapCreateMap4.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, o.a(this.mScrollViewHeight));
        WritableMap writableMapCreateMap5 = Arguments.createMap();
        writableMapCreateMap5.putDouble("x", this.mXVelocity);
        writableMapCreateMap5.putDouble("y", this.mYVelocity);
        WritableMap writableMapCreateMap6 = Arguments.createMap();
        writableMapCreateMap6.putMap("contentInset", writableMapCreateMap);
        writableMapCreateMap6.putMap("contentOffset", writableMapCreateMap2);
        writableMapCreateMap6.putMap("contentSize", writableMapCreateMap3);
        writableMapCreateMap6.putMap("layoutMeasurement", writableMapCreateMap4);
        writableMapCreateMap6.putMap("velocity", writableMapCreateMap5);
        writableMapCreateMap6.putInt("target", getViewTag());
        writableMapCreateMap6.putBoolean("responderIgnoreScroll", true);
        return writableMapCreateMap6;
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        ScrollEventType scrollEventType = this.mScrollEventType;
        a.c(scrollEventType);
        return ScrollEventType.getJSEventName(scrollEventType);
    }

    @Override // com.facebook.react.uimanager.events.c
    public void onDispose() {
        EVENTS_POOL.a(this);
    }

    public static ScrollEvent obtain(int i, int i2, ScrollEventType scrollEventType, int i3, int i4, float f, float f3, int i5, int i6, int i7, int i8) {
        ScrollEvent scrollEventB = EVENTS_POOL.b();
        if (scrollEventB == null) {
            scrollEventB = new ScrollEvent();
        }
        scrollEventB.init(i, i2, scrollEventType, i3, i4, f, f3, i5, i6, i7, i8);
        return scrollEventB;
    }
}
