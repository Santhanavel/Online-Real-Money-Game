package in.juspay.mystique;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class AccordionLayout extends FrameLayout {
    private static final int COLLAPSE = 0;
    private static final int EXPAND = 1;
    private float alphaDelta;
    private int animationDuration;
    private ValueAnimator animator;
    private Context context;
    private float delta;
    private float parallaxDelta;
    private int parentScrollViewId;
    private boolean postLayout;
    private float target;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AccordionLayout.this.delta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (AccordionLayout.this.postLayout) {
                AccordionLayout.this.scrollParent();
            }
            AccordionLayout.this.requestLayout();
        }
    }

    public AccordionLayout(Context context) {
        super(context);
        this.delta = 1.0f;
        this.target = 1.0f;
        this.parallaxDelta = 0.6f;
        this.alphaDelta = 1.0f;
        this.animationDuration = 300;
        this.parentScrollViewId = -1;
        this.postLayout = false;
        this.context = context;
    }

    private int getRelativeTop(View view, ScrollView scrollView) {
        Object parent = view.getParent();
        return (parent == scrollView || !(parent instanceof View)) ? view.getTop() : view.getTop() + getRelativeTop((View) parent, scrollView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollParent() {
        ScrollView scrollView;
        if (this.target != 1.0f || this.parentScrollViewId == -1 || !(getContext() instanceof Activity) || (scrollView = (ScrollView) ((Activity) getContext()).findViewById(this.parentScrollViewId)) == null) {
            return;
        }
        int scrollY = scrollView.getScrollY();
        int height = scrollView.getHeight() + scrollY;
        int relativeTop = getRelativeTop(this, scrollView);
        int height2 = getHeight() + relativeTop;
        if (relativeTop < scrollY || height2 > height) {
            scrollView.scrollTo(0, scrollView.getScrollY() + (relativeTop < scrollY ? relativeTop - scrollY : height2 - height));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        Log.d(this.context.toString(), "acc layout DynamicUI");
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        int i3 = (int) (this.delta * measuredHeight);
        if (i3 < 0) {
            i3 = 0;
        }
        setVisibility((i3 == 0 && this.target == 0.0f) ? 8 : 0);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            childAt.setTranslationY((int) ((i3 - measuredHeight) * this.parallaxDelta));
            float f = this.alphaDelta;
            if (f != 0.0f) {
                childAt.setAlpha(this.delta * f);
                if (this.target == 1.0f && this.delta == 1.0f) {
                    childAt.setAlpha(1.0f);
                }
            }
        }
        setMeasuredDimension(getMeasuredWidth(), i3);
        this.postLayout = true;
    }

    public void setDefaultExpand(boolean z) {
        float f = z ? 1.0f : 0.0f;
        this.target = f;
        this.delta = f;
        if (f == 0.0f) {
            setVisibility(8);
        }
    }

    public void setExpand(boolean z) {
        float f = z ? 1.0f : 0.0f;
        if (this.target == f) {
            return;
        }
        this.target = f;
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            if (!z) {
                setVisibility(8);
                return;
            }
            setVisibility(0);
            this.delta = f;
            scrollParent();
            return;
        }
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.target == 1.0f) {
            setVisibility(0);
        }
        float f3 = this.target;
        float f4 = this.delta;
        float f5 = f3 - f4;
        if (f5 < 0.0f) {
            f5 = f4 - f3;
        }
        int i = (int) (f5 * this.animationDuration);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.delta, this.target);
        this.animator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(i);
        this.animator.setInterpolator(new AccelerateDecelerateInterpolator());
        this.postLayout = false;
        this.animator.addUpdateListener(new a());
        this.animator.start();
    }

    public void setExpandAlpha(float f) {
        this.alphaDelta = f;
    }

    public void setExpandDuration(int i) {
        this.animationDuration = i;
    }

    public void setExpandParallax(float f) {
        this.parallaxDelta = f;
    }

    public void setScrollParent(int i) {
        this.parentScrollViewId = i;
    }

    public AccordionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.delta = 1.0f;
        this.target = 1.0f;
        this.parallaxDelta = 0.6f;
        this.alphaDelta = 1.0f;
        this.animationDuration = 300;
        this.parentScrollViewId = -1;
        this.postLayout = false;
        this.context = context;
    }

    public AccordionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.delta = 1.0f;
        this.target = 1.0f;
        this.parallaxDelta = 0.6f;
        this.alphaDelta = 1.0f;
        this.animationDuration = 300;
        this.parentScrollViewId = -1;
        this.postLayout = false;
        this.context = context;
    }

    public AccordionLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.delta = 1.0f;
        this.target = 1.0f;
        this.parallaxDelta = 0.6f;
        this.alphaDelta = 1.0f;
        this.animationDuration = 300;
        this.parentScrollViewId = -1;
        this.postLayout = false;
        this.context = context;
    }
}
