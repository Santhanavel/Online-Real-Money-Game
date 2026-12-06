package in.juspay.mystique;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ScrollView;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class SwypeScroll extends ScrollView {
    private float lastX;
    private float lastY;
    private float xDistance;
    private float yDistance;

    public SwypeScroll(Context context) {
        super(context);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.yDistance = 0.0f;
            this.xDistance = 0.0f;
            this.lastX = motionEvent.getX();
            this.lastY = motionEvent.getY();
        } else if (action == 2) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.xDistance += Math.abs(x - this.lastX);
            float fAbs = this.yDistance + Math.abs(y - this.lastY);
            this.yDistance = fAbs;
            this.lastX = x;
            this.lastY = y;
            if (this.xDistance > fAbs) {
                return false;
            }
            SwypeLayout swypeLayout = SwypeLayout.partialSwype;
            if (swypeLayout != null && swypeLayout != SwypeLayout.activeLayout) {
                SwypeLayout.partialSwype.reset();
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
