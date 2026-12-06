package com.facebook.react.views.modal;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.facebook.infer.annotation.a;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: loaded from: classes2.dex */
class ModalHostHelper {
    private static final Point MIN_POINT = new Point();
    private static final Point MAX_POINT = new Point();
    private static final Point SIZE_POINT = new Point();

    ModalHostHelper() {
    }

    public static Point getModalHostSize(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        a.c(windowManager);
        Display defaultDisplay = windowManager.getDefaultDisplay();
        defaultDisplay.getCurrentSizeRange(MIN_POINT, MAX_POINT);
        defaultDisplay.getSize(SIZE_POINT);
        int dimension = 0;
        boolean z = context.getTheme().obtainStyledAttributes(new int[]{R.attr.windowFullscreen}).getBoolean(0, false);
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", PaymentConstants.SubCategory.LifeCycle.ANDROID);
        if (z && identifier > 0) {
            dimension = (int) resources.getDimension(identifier);
        }
        Point point = SIZE_POINT;
        return point.x < point.y ? new Point(MIN_POINT.x, MAX_POINT.y + dimension) : new Point(MAX_POINT.x, MIN_POINT.y + dimension);
    }
}
