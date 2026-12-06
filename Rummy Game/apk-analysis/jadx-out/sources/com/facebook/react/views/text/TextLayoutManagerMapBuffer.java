package com.facebook.react.views.text;

import android.content.Context;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.LruCache;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftException;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.o;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.f;
import com.facebook.yoga.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class TextLayoutManagerMapBuffer {
    public static final short AS_KEY_CACHE_ID = 3;
    public static final short AS_KEY_FRAGMENTS = 2;
    public static final short AS_KEY_HASH = 0;
    public static final short AS_KEY_STRING = 1;
    private static final boolean DEFAULT_INCLUDE_FONT_PADDING = true;
    private static final boolean ENABLE_MEASURE_LOGGING = false;
    public static final short FR_KEY_HEIGHT = 4;
    public static final short FR_KEY_IS_ATTACHMENT = 2;
    public static final short FR_KEY_REACT_TAG = 1;
    public static final short FR_KEY_STRING = 0;
    public static final short FR_KEY_TEXT_ATTRIBUTES = 5;
    public static final short FR_KEY_WIDTH = 3;
    private static final String INLINE_VIEW_PLACEHOLDER = "0";
    public static final short PA_KEY_ADJUST_FONT_SIZE_TO_FIT = 3;
    public static final short PA_KEY_ELLIPSIZE_MODE = 1;
    public static final short PA_KEY_INCLUDE_FONT_PADDING = 4;
    public static final short PA_KEY_MAX_NUMBER_OF_LINES = 0;
    public static final short PA_KEY_TEXT_BREAK_STRATEGY = 2;
    private static final String TAG = "TextLayoutManagerMapBuffer";
    private static final short spannableCacheSize = 100;
    private static final TextPaint sTextPaintInstance = new TextPaint(1);
    private static final Object sSpannableCacheLock = new Object();
    private static final LruCache<ReadableMapBuffer, Spannable> sSpannableCache = new LruCache<>(100);
    private static final ConcurrentHashMap<Integer, Spannable> sTagToSpannableCache = new ConcurrentHashMap<>();

    public static class SetSpanOperation {
        protected int end;
        protected int start;
        protected ReactSpan what;

        public SetSpanOperation(int i, int i2, ReactSpan reactSpan) {
            this.start = i;
            this.end = i2;
            this.what = reactSpan;
        }

        public void execute(Spannable spannable, int i) {
            spannable.setSpan(this.what, this.start, this.end, ((i << 16) & 16711680) | ((this.start == 0 ? 18 : 34) & (-16711681)));
        }
    }

    private static void buildSpannableFromFragment(Context context, ReadableMapBuffer readableMapBuffer, SpannableStringBuilder spannableStringBuilder, List<SetSpanOperation> list) {
        short sQ = readableMapBuffer.q();
        for (short s = 0; s < sQ; s = (short) (s + 1)) {
            ReadableMapBuffer readableMapBufferV = readableMapBuffer.v(s);
            int length = spannableStringBuilder.length();
            TextAttributeProps textAttributePropsFromReadableMapBuffer = TextAttributeProps.fromReadableMapBuffer(readableMapBufferV.v((short) 5));
            spannableStringBuilder.append((CharSequence) TextTransform.apply(readableMapBufferV.x((short) 0), textAttributePropsFromReadableMapBuffer.mTextTransform));
            int length2 = spannableStringBuilder.length();
            int iT = readableMapBufferV.B((short) 1) ? readableMapBufferV.t((short) 1) : -1;
            if (readableMapBufferV.B((short) 2) && readableMapBufferV.n((short) 2)) {
                list.add(new SetSpanOperation(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), new TextInlineViewPlaceholderSpan(iT, (int) o.d(readableMapBufferV.r((short) 3)), (int) o.d(readableMapBufferV.r((short) 4)))));
            } else if (length2 >= length) {
                if (ReactAccessibilityDelegate.AccessibilityRole.LINK.equals(textAttributePropsFromReadableMapBuffer.mAccessibilityRole)) {
                    list.add(new SetSpanOperation(length, length2, new ReactClickableSpan(iT, textAttributePropsFromReadableMapBuffer.mColor)));
                } else if (textAttributePropsFromReadableMapBuffer.mIsColorSet) {
                    list.add(new SetSpanOperation(length, length2, new ReactForegroundColorSpan(textAttributePropsFromReadableMapBuffer.mColor)));
                }
                if (textAttributePropsFromReadableMapBuffer.mIsBackgroundColorSet) {
                    list.add(new SetSpanOperation(length, length2, new ReactBackgroundColorSpan(textAttributePropsFromReadableMapBuffer.mBackgroundColor)));
                }
                if (!Float.isNaN(textAttributePropsFromReadableMapBuffer.getLetterSpacing())) {
                    list.add(new SetSpanOperation(length, length2, new CustomLetterSpacingSpan(textAttributePropsFromReadableMapBuffer.getLetterSpacing())));
                }
                list.add(new SetSpanOperation(length, length2, new ReactAbsoluteSizeSpan(textAttributePropsFromReadableMapBuffer.mFontSize)));
                if (textAttributePropsFromReadableMapBuffer.mFontStyle != -1 || textAttributePropsFromReadableMapBuffer.mFontWeight != -1 || textAttributePropsFromReadableMapBuffer.mFontFamily != null) {
                    list.add(new SetSpanOperation(length, length2, new CustomStyleSpan(textAttributePropsFromReadableMapBuffer.mFontStyle, textAttributePropsFromReadableMapBuffer.mFontWeight, textAttributePropsFromReadableMapBuffer.mFontFeatureSettings, textAttributePropsFromReadableMapBuffer.mFontFamily, context.getAssets())));
                }
                if (textAttributePropsFromReadableMapBuffer.mIsUnderlineTextDecorationSet) {
                    list.add(new SetSpanOperation(length, length2, new ReactUnderlineSpan()));
                }
                if (textAttributePropsFromReadableMapBuffer.mIsLineThroughTextDecorationSet) {
                    list.add(new SetSpanOperation(length, length2, new ReactStrikethroughSpan()));
                }
                if (textAttributePropsFromReadableMapBuffer.mTextShadowOffsetDx != 0.0f || textAttributePropsFromReadableMapBuffer.mTextShadowOffsetDy != 0.0f) {
                    list.add(new SetSpanOperation(length, length2, new ShadowStyleSpan(textAttributePropsFromReadableMapBuffer.mTextShadowOffsetDx, textAttributePropsFromReadableMapBuffer.mTextShadowOffsetDy, textAttributePropsFromReadableMapBuffer.mTextShadowRadius, textAttributePropsFromReadableMapBuffer.mTextShadowColor)));
                }
                if (!Float.isNaN(textAttributePropsFromReadableMapBuffer.getEffectiveLineHeight())) {
                    list.add(new SetSpanOperation(length, length2, new CustomLineHeightSpan(textAttributePropsFromReadableMapBuffer.getEffectiveLineHeight())));
                }
                list.add(new SetSpanOperation(length, length2, new ReactTagSpan(iT)));
            }
        }
    }

    private static Layout createLayout(Spannable spannable, BoringLayout.Metrics metrics, float f, YogaMeasureMode yogaMeasureMode, boolean z, int i) {
        int i2;
        int length = spannable.length();
        boolean z2 = yogaMeasureMode == YogaMeasureMode.UNDEFINED || f < 0.0f;
        TextPaint textPaint = sTextPaintInstance;
        float desiredWidth = metrics == null ? Layout.getDesiredWidth(spannable, textPaint) : Float.NaN;
        if (metrics == null && (z2 || (!f.a(desiredWidth) && desiredWidth <= f))) {
            int iCeil = (int) Math.ceil(desiredWidth);
            return Build.VERSION.SDK_INT < 23 ? new StaticLayout(spannable, textPaint, iCeil, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, z) : StaticLayout.Builder.obtain(spannable, 0, length, textPaint, iCeil).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(z).setBreakStrategy(i).setHyphenationFrequency(1).build();
        }
        if (metrics == null || (!z2 && metrics.width > f)) {
            if (Build.VERSION.SDK_INT < 23) {
                return new StaticLayout(spannable, textPaint, (int) f, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, z);
            }
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, length, textPaint, (int) f).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(z).setBreakStrategy(i).setHyphenationFrequency(1);
            if (Build.VERSION.SDK_INT >= 28) {
                hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
            }
            return hyphenationFrequency.build();
        }
        int i3 = metrics.width;
        if (i3 < 0) {
            ReactSoftException.logSoftException(TAG, new ReactNoCrashSoftException("Text width is invalid: " + metrics.width));
            i2 = 0;
        } else {
            i2 = i3;
        }
        return BoringLayout.make(spannable, textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, metrics, z);
    }

    private static Spannable createSpannableFromAttributedString(Context context, ReadableMapBuffer readableMapBuffer, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        buildSpannableFromFragment(context, readableMapBuffer.v((short) 2), spannableStringBuilder, arrayList);
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            ((SetSpanOperation) it.next()).execute(spannableStringBuilder, i);
            i++;
        }
        if (reactTextViewManagerCallback != null) {
            reactTextViewManagerCallback.onPostProcessSpannable(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    public static void deleteCachedSpannableForTag(int i) {
        sTagToSpannableCache.remove(Integer.valueOf(i));
    }

    public static Spannable getOrCreateSpannableForText(Context context, ReadableMapBuffer readableMapBuffer, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        synchronized (sSpannableCacheLock) {
            Spannable spannable = sSpannableCache.get(readableMapBuffer);
            if (spannable != null) {
                return spannable;
            }
            Spannable spannableCreateSpannableFromAttributedString = createSpannableFromAttributedString(context, readableMapBuffer, reactTextViewManagerCallback);
            synchronized (sSpannableCacheLock) {
                sSpannableCache.put(readableMapBuffer, spannableCreateSpannableFromAttributedString);
            }
            return spannableCreateSpannableFromAttributedString;
        }
    }

    public static boolean isRTL(ReadableMapBuffer readableMapBuffer) {
        ReadableMapBuffer readableMapBufferV = readableMapBuffer.v((short) 2);
        return readableMapBufferV.q() != 0 && TextAttributeProps.getLayoutDirection(readableMapBufferV.v((short) 0).v((short) 5).x((short) 21)) == 1;
    }

    public static WritableArray measureLines(Context context, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f) {
        TextPaint textPaint = sTextPaintInstance;
        Spannable orCreateSpannableForText = getOrCreateSpannableForText(context, readableMapBuffer, null);
        return FontMetricsUtil.getFontMetrics(orCreateSpannableForText, createLayout(orCreateSpannableForText, BoringLayout.isBoring(orCreateSpannableForText, textPaint), f, YogaMeasureMode.EXACTLY, readableMapBuffer2.B((short) 4) ? readableMapBuffer2.n((short) 4) : true, TextAttributeProps.getTextBreakStrategy(readableMapBuffer2.x((short) 2))), sTextPaintInstance, context);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bc  */
    public static long measureText(Context context, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, YogaMeasureMode yogaMeasureMode, float f3, YogaMeasureMode yogaMeasureMode2, ReactTextViewManagerCallback reactTextViewManagerCallback, float[] fArr) {
        Spannable orCreateSpannableForText;
        float lineBottom;
        float lineWidth;
        TextPaint textPaint = sTextPaintInstance;
        if (readableMapBuffer.B((short) 3)) {
            int iT = readableMapBuffer.t((short) 3);
            if (!sTagToSpannableCache.containsKey(Integer.valueOf(iT))) {
                return 0L;
            }
            orCreateSpannableForText = sTagToSpannableCache.get(Integer.valueOf(iT));
        } else {
            orCreateSpannableForText = getOrCreateSpannableForText(context, readableMapBuffer, reactTextViewManagerCallback);
        }
        int textBreakStrategy = TextAttributeProps.getTextBreakStrategy(readableMapBuffer2.x((short) 2));
        boolean zN = readableMapBuffer2.B((short) 4) ? readableMapBuffer2.n((short) 4) : true;
        if (orCreateSpannableForText == null) {
            throw new IllegalStateException("Spannable element has not been prepared in onBeforeLayout");
        }
        BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(orCreateSpannableForText, textPaint);
        if (metricsIsBoring == null) {
            Layout.getDesiredWidth(orCreateSpannableForText, textPaint);
        }
        float f4 = 0.0f;
        if (yogaMeasureMode != YogaMeasureMode.UNDEFINED) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        }
        Layout layoutCreateLayout = createLayout(orCreateSpannableForText, metricsIsBoring, f, yogaMeasureMode, zN, textBreakStrategy);
        int i2 = -1;
        int iT2 = readableMapBuffer2.B((short) 0) ? readableMapBuffer2.t((short) 0) : -1;
        int lineCount = (iT2 == -1 || iT2 == 0) ? layoutCreateLayout.getLineCount() : Math.min(iT2, layoutCreateLayout.getLineCount());
        if (yogaMeasureMode == YogaMeasureMode.EXACTLY) {
            f4 = f;
        } else {
            for (int i3 = 0; i3 < lineCount; i3++) {
                float lineWidth2 = layoutCreateLayout.getLineWidth(i3);
                if (lineWidth2 > f4) {
                    f4 = lineWidth2;
                }
            }
            if (yogaMeasureMode == YogaMeasureMode.AT_MOST && f4 > f) {
                f4 = f;
            }
        }
        if (yogaMeasureMode2 != YogaMeasureMode.EXACTLY) {
            lineBottom = layoutCreateLayout.getLineBottom(lineCount - 1);
            if (yogaMeasureMode2 == YogaMeasureMode.AT_MOST && lineBottom > f3) {
                lineBottom = f3;
            }
        } else {
            lineBottom = f3;
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < orCreateSpannableForText.length()) {
            int iNextSpanTransition = orCreateSpannableForText.nextSpanTransition(i4, orCreateSpannableForText.length(), TextInlineViewPlaceholderSpan.class);
            TextInlineViewPlaceholderSpan[] textInlineViewPlaceholderSpanArr = (TextInlineViewPlaceholderSpan[]) orCreateSpannableForText.getSpans(i4, iNextSpanTransition, TextInlineViewPlaceholderSpan.class);
            int length = textInlineViewPlaceholderSpanArr.length;
            int i6 = 0;
            while (i6 < length) {
                TextInlineViewPlaceholderSpan textInlineViewPlaceholderSpan = textInlineViewPlaceholderSpanArr[i6];
                int spanStart = orCreateSpannableForText.getSpanStart(textInlineViewPlaceholderSpan);
                int lineForOffset = layoutCreateLayout.getLineForOffset(spanStart);
                if (!(layoutCreateLayout.getEllipsisCount(lineForOffset) > 0) || spanStart < layoutCreateLayout.getLineStart(lineForOffset) + layoutCreateLayout.getEllipsisStart(lineForOffset) || spanStart >= layoutCreateLayout.getLineEnd(lineForOffset)) {
                    float width = textInlineViewPlaceholderSpan.getWidth();
                    float height = textInlineViewPlaceholderSpan.getHeight();
                    boolean zIsRtlCharAt = layoutCreateLayout.isRtlCharAt(spanStart);
                    boolean z = layoutCreateLayout.getParagraphDirection(lineForOffset) == i2;
                    if (spanStart == orCreateSpannableForText.length() - 1) {
                        lineWidth = z ? f4 - layoutCreateLayout.getLineWidth(lineForOffset) : layoutCreateLayout.getLineRight(lineForOffset) - width;
                    } else {
                        float primaryHorizontal = z == zIsRtlCharAt ? layoutCreateLayout.getPrimaryHorizontal(spanStart) : layoutCreateLayout.getSecondaryHorizontal(spanStart);
                        if (z) {
                            primaryHorizontal = f4 - (layoutCreateLayout.getLineRight(lineForOffset) - primaryHorizontal);
                        }
                        lineWidth = zIsRtlCharAt ? primaryHorizontal - width : primaryHorizontal;
                    }
                    int i7 = i5 * 2;
                    fArr[i7] = o.g(layoutCreateLayout.getLineBaseline(lineForOffset) - height);
                    fArr[i7 + 1] = o.g(lineWidth);
                    i5++;
                }
                i6++;
                i2 = -1;
            }
            i4 = iNextSpanTransition;
        }
        return h.a(o.g(f4), o.g(lineBottom));
    }

    public static void setCachedSpannabledForTag(int i, Spannable spannable) {
        sTagToSpannableCache.put(Integer.valueOf(i), spannable);
    }
}
