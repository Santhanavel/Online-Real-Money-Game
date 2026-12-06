package com.facebook.react.views.scroll;

import com.facebook.infer.annotation.a;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.common.c;
import com.facebook.react.uimanager.o;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ReactScrollViewCommandHelper {
    public static final int COMMAND_FLASH_SCROLL_INDICATORS = 3;
    public static final int COMMAND_SCROLL_TO = 1;
    public static final int COMMAND_SCROLL_TO_END = 2;

    public interface ScrollCommandHandler<T> {
        void flashScrollIndicators(T t2);

        void scrollTo(T t2, ScrollToCommandData scrollToCommandData);

        void scrollToEnd(T t2, ScrollToEndCommandData scrollToEndCommandData);
    }

    public static class ScrollToCommandData {
        public final boolean mAnimated;
        public final int mDestX;
        public final int mDestY;

        ScrollToCommandData(int i, int i2, boolean z) {
            this.mDestX = i;
            this.mDestY = i2;
            this.mAnimated = z;
        }
    }

    public static class ScrollToEndCommandData {
        public final boolean mAnimated;

        ScrollToEndCommandData(boolean z) {
            this.mAnimated = z;
        }
    }

    public static Map<String, Integer> getCommandsMap() {
        return c.f("scrollTo", 1, "scrollToEnd", 2, "flashScrollIndicators", 3);
    }

    public static <T> void receiveCommand(ScrollCommandHandler<T> scrollCommandHandler, T t2, int i, ReadableArray readableArray) {
        a.c(scrollCommandHandler);
        a.c(t2);
        a.c(readableArray);
        if (i == 1) {
            scrollTo(scrollCommandHandler, t2, readableArray);
        } else if (i == 2) {
            scrollToEnd(scrollCommandHandler, t2, readableArray);
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(String.format("Unsupported command %d received by %s.", Integer.valueOf(i), scrollCommandHandler.getClass().getSimpleName()));
            }
            scrollCommandHandler.flashScrollIndicators(t2);
        }
    }

    private static <T> void scrollTo(ScrollCommandHandler<T> scrollCommandHandler, T t2, ReadableArray readableArray) {
        scrollCommandHandler.scrollTo(t2, new ScrollToCommandData(Math.round(o.b(readableArray.getDouble(0))), Math.round(o.b(readableArray.getDouble(1))), readableArray.getBoolean(2)));
    }

    private static <T> void scrollToEnd(ScrollCommandHandler<T> scrollCommandHandler, T t2, ReadableArray readableArray) {
        scrollCommandHandler.scrollToEnd(t2, new ScrollToEndCommandData(readableArray.getBoolean(0)));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    public static <T> void receiveCommand(ScrollCommandHandler<T> scrollCommandHandler, T t2, String str, ReadableArray readableArray) {
        byte b2;
        a.c(scrollCommandHandler);
        a.c(t2);
        a.c(readableArray);
        int iHashCode = str.hashCode();
        if (iHashCode != -402165208) {
            if (iHashCode != 28425985) {
                if (iHashCode == 2055114131 && str.equals("scrollToEnd")) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (str.equals("flashScrollIndicators")) {
                b2 = 2;
            } else {
                b2 = -1;
            }
        } else if (str.equals("scrollTo")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            scrollTo(scrollCommandHandler, t2, readableArray);
        } else if (b2 == 1) {
            scrollToEnd(scrollCommandHandler, t2, readableArray);
        } else {
            if (b2 == 2) {
                scrollCommandHandler.flashScrollIndicators(t2);
                return;
            }
            throw new IllegalArgumentException(String.format("Unsupported command %s received by %s.", str, scrollCommandHandler.getClass().getSimpleName()));
        }
    }
}
