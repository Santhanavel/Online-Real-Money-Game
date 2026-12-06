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
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableNativeMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.o;
import com.facebook.react.uimanager.y;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.f;
import com.facebook.yoga.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class TextLayoutManager {
    private static final boolean DEFAULT_INCLUDE_FONT_PADDING = true;
    private static final boolean ENABLE_MEASURE_LOGGING = false;
    private static final String INCLUDE_FONT_PADDING_KEY = "includeFontPadding";
    private static final String INLINE_VIEW_PLACEHOLDER = "0";
    private static final String MAXIMUM_NUMBER_OF_LINES_KEY = "maximumNumberOfLines";
    private static final String TAG = "TextLayoutManager";
    private static final String TEXT_BREAK_STRATEGY_KEY = "textBreakStrategy";
    private static final int spannableCacheSize = 100;
    private static final TextPaint sTextPaintInstance = new TextPaint(1);
    private static final Object sSpannableCacheLock = new Object();
    private static final LruCache<ReadableNativeMap, Spannable> sSpannableCache = new LruCache<>(100);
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

    private static void buildSpannableFromFragment(Context context, ReadableArray readableArray, SpannableStringBuilder spannableStringBuilder, List<SetSpanOperation> list) {
        int size = readableArray.size();
        int i = 0;
        while (i < size) {
            ReadableMap map = readableArray.getMap(i);
            int length = spannableStringBuilder.length();
            TextAttributeProps textAttributePropsFromReadableMap = TextAttributeProps.fromReadableMap(new y(map.getMap("textAttributes")));
            spannableStringBuilder.append((CharSequence) TextTransform.apply(map.getString("string"), textAttributePropsFromReadableMap.mTextTransform));
            int length2 = spannableStringBuilder.length();
            int i2 = map.hasKey("reactTag") ? map.getInt("reactTag") : -1;
            if (map.hasKey("isAttachment") && map.getBoolean("isAttachment")) {
                list.add(new SetSpanOperation(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), new TextInlineViewPlaceholderSpan(i2, (int) o.d(map.getDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)), (int) o.d(map.getDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)))));
            } else {
                if (length2 >= length) {
                    if (ReactAccessibilityDelegate.AccessibilityRole.LINK.equals(textAttributePropsFromReadableMap.mAccessibilityRole)) {
                        list.add(new SetSpanOperation(length, length2, new ReactClickableSpan(i2, textAttributePropsFromReadableMap.mColor)));
                    } else if (textAttributePropsFromReadableMap.mIsColorSet) {
                        list.add(new SetSpanOperation(length, length2, new ReactForegroundColorSpan(textAttributePropsFromReadableMap.mColor)));
                    }
                    if (textAttributePropsFromReadableMap.mIsBackgroundColorSet) {
                        list.add(new SetSpanOperation(length, length2, new ReactBackgroundColorSpan(textAttributePropsFromReadableMap.mBackgroundColor)));
                    }
                    if (!Float.isNaN(textAttributePropsFromReadableMap.getLetterSpacing())) {
                        list.add(new SetSpanOperation(length, length2, new CustomLetterSpacingSpan(textAttributePropsFromReadableMap.getLetterSpacing())));
                    }
                    list.add(new SetSpanOperation(length, length2, new ReactAbsoluteSizeSpan(textAttributePropsFromReadableMap.mFontSize)));
                    if (textAttributePropsFromReadableMap.mFontStyle != -1 || textAttributePropsFromReadableMap.mFontWeight != -1 || textAttributePropsFromReadableMap.mFontFamily != null) {
                        list.add(new SetSpanOperation(length, length2, new CustomStyleSpan(textAttributePropsFromReadableMap.mFontStyle, textAttributePropsFromReadableMap.mFontWeight, textAttributePropsFromReadableMap.mFontFeatureSettings, textAttributePropsFromReadableMap.mFontFamily, context.getAssets())));
                    }
                    if (textAttributePropsFromReadableMap.mIsUnderlineTextDecorationSet) {
                        list.add(new SetSpanOperation(length, length2, new ReactUnderlineSpan()));
                    }
                    if (textAttributePropsFromReadableMap.mIsLineThroughTextDecorationSet) {
                        list.add(new SetSpanOperation(length, length2, new ReactStrikethroughSpan()));
                    }
                    if (textAttributePropsFromReadableMap.mTextShadowOffsetDx != 0.0f || textAttributePropsFromReadableMap.mTextShadowOffsetDy != 0.0f) {
                        list.add(new SetSpanOperation(length, length2, new ShadowStyleSpan(textAttributePropsFromReadableMap.mTextShadowOffsetDx, textAttributePropsFromReadableMap.mTextShadowOffsetDy, textAttributePropsFromReadableMap.mTextShadowRadius, textAttributePropsFromReadableMap.mTextShadowColor)));
                    }
                    if (!Float.isNaN(textAttributePropsFromReadableMap.getEffectiveLineHeight())) {
                        list.add(new SetSpanOperation(length, length2, new CustomLineHeightSpan(textAttributePropsFromReadableMap.getEffectiveLineHeight())));
                    }
                    list.add(new SetSpanOperation(length, length2, new ReactTagSpan(i2)));
                }
                i++;
                size = size;
            }
            size = size;
            i++;
            size = size;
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

    private static Spannable createSpannableFromAttributedString(Context context, ReadableMap readableMap, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        buildSpannableFromFragment(context, readableMap.getArray("fragments"), spannableStringBuilder, arrayList);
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

    public static Spannable getOrCreateSpannableForText(Context context, ReadableMap readableMap, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        synchronized (sSpannableCacheLock) {
            Spannable spannable = sSpannableCache.get((ReadableNativeMap) readableMap);
            if (spannable != null) {
                return spannable;
            }
            Spannable spannableCreateSpannableFromAttributedString = createSpannableFromAttributedString(context, readableMap, reactTextViewManagerCallback);
            synchronized (sSpannableCacheLock) {
                sSpannableCache.put((ReadableNativeMap) readableMap, spannableCreateSpannableFromAttributedString);
            }
            return spannableCreateSpannableFromAttributedString;
        }
    }

    public static boolean isRTL(ReadableMap readableMap) {
        ReadableArray array = readableMap.getArray("fragments");
        return array.size() > 0 && TextAttributeProps.getLayoutDirection(array.getMap(0).getMap("textAttributes").getString("layoutDirection")) == 1;
    }

    public static WritableArray measureLines(Context context, ReadableMap readableMap, ReadableMap readableMap2, float f) {
        TextPaint textPaint = sTextPaintInstance;
        Spannable orCreateSpannableForText = getOrCreateSpannableForText(context, readableMap, null);
        return FontMetricsUtil.getFontMetrics(orCreateSpannableForText, createLayout(orCreateSpannableForText, BoringLayout.isBoring(orCreateSpannableForText, textPaint), f, YogaMeasureMode.EXACTLY, readableMap2.hasKey(INCLUDE_FONT_PADDING_KEY) ? readableMap2.getBoolean(INCLUDE_FONT_PADDING_KEY) : true, TextAttributeProps.getTextBreakStrategy(readableMap2.getString(TEXT_BREAK_STRATEGY_KEY))), sTextPaintInstance, context);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5  */
    public static long measureText(Context context, ReadableMap readableMap, ReadableMap readableMap2, float f, YogaMeasureMode yogaMeasureMode, float f3, YogaMeasureMode yogaMeasureMode2, ReactTextViewManagerCallback reactTextViewManagerCallback, float[] fArr) {
        Spannable orCreateSpannableForText;
        float lineBottom;
        float primaryHorizontal;
        TextPaint textPaint = sTextPaintInstance;
        if (readableMap.hasKey("cacheId")) {
            int i = readableMap.getInt("cacheId");
            if (!sTagToSpannableCache.containsKey(Integer.valueOf(i))) {
                return 0L;
            }
            orCreateSpannableForText = sTagToSpannableCache.get(Integer.valueOf(i));
        } else {
            orCreateSpannableForText = getOrCreateSpannableForText(context, readableMap, reactTextViewManagerCallback);
        }
        int textBreakStrategy = TextAttributeProps.getTextBreakStrategy(readableMap2.getString(TEXT_BREAK_STRATEGY_KEY));
        boolean z = readableMap2.hasKey(INCLUDE_FONT_PADDING_KEY) ? readableMap2.getBoolean(INCLUDE_FONT_PADDING_KEY) : true;
        if (orCreateSpannableForText == null) {
            throw new IllegalStateException("Spannable element has not been prepared in onBeforeLayout");
        }
        Layout layoutCreateLayout = createLayout(orCreateSpannableForText, BoringLayout.isBoring(orCreateSpannableForText, textPaint), f, yogaMeasureMode, z, textBreakStrategy);
        int i2 = -1;
        int i3 = readableMap2.hasKey(MAXIMUM_NUMBER_OF_LINES_KEY) ? readableMap2.getInt(MAXIMUM_NUMBER_OF_LINES_KEY) : -1;
        int lineCount = (i3 == -1 || i3 == 0) ? layoutCreateLayout.getLineCount() : Math.min(i3, layoutCreateLayout.getLineCount());
        float f4 = 0.0f;
        if (yogaMeasureMode == YogaMeasureMode.EXACTLY) {
            f4 = f;
        } else {
            for (int i4 = 0; i4 < lineCount; i4++) {
                float lineWidth = layoutCreateLayout.getLineWidth(i4);
                if (lineWidth > f4) {
                    f4 = lineWidth;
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
        int i5 = 0;
        int i6 = 0;
        while (i5 < orCreateSpannableForText.length()) {
            int iNextSpanTransition = orCreateSpannableForText.nextSpanTransition(i5, orCreateSpannableForText.length(), TextInlineViewPlaceholderSpan.class);
            TextInlineViewPlaceholderSpan[] textInlineViewPlaceholderSpanArr = (TextInlineViewPlaceholderSpan[]) orCreateSpannableForText.getSpans(i5, iNextSpanTransition, TextInlineViewPlaceholderSpan.class);
            int length = textInlineViewPlaceholderSpanArr.length;
            int i7 = 0;
            while (i7 < length) {
                TextInlineViewPlaceholderSpan textInlineViewPlaceholderSpan = textInlineViewPlaceholderSpanArr[i7];
                int spanStart = orCreateSpannableForText.getSpanStart(textInlineViewPlaceholderSpan);
                int lineForOffset = layoutCreateLayout.getLineForOffset(spanStart);
                if (!(layoutCreateLayout.getEllipsisCount(lineForOffset) > 0) || spanStart < layoutCreateLayout.getLineStart(lineForOffset) + layoutCreateLayout.getEllipsisStart(lineForOffset) || spanStart >= layoutCreateLayout.getLineEnd(lineForOffset)) {
                    float width = textInlineViewPlaceholderSpan.getWidth();
                    float height = textInlineViewPlaceholderSpan.getHeight();
                    boolean zIsRtlCharAt = layoutCreateLayout.isRtlCharAt(spanStart);
                    boolean z2 = layoutCreateLayout.getParagraphDirection(lineForOffset) == i2;
                    if (spanStart != orCreateSpannableForText.length() - 1) {
                        primaryHorizontal = z2 == zIsRtlCharAt ? layoutCreateLayout.getPrimaryHorizontal(spanStart) : layoutCreateLayout.getSecondaryHorizontal(spanStart);
                        if (z2) {
                            primaryHorizontal = f4 - (layoutCreateLayout.getLineRight(lineForOffset) - primaryHorizontal);
                        }
                        if (zIsRtlCharAt) {
                            primaryHorizontal -= width;
                        }
                    } else if (z2) {
                        primaryHorizontal = f4 - layoutCreateLayout.getLineWidth(lineForOffset);
                    } else {
                        primaryHorizontal = layoutCreateLayout.getLineRight(lineForOffset);
                        primaryHorizontal -= width;
                    }
                    int i8 = i6 * 2;
                    fArr[i8] = o.g(layoutCreateLayout.getLineBaseline(lineForOffset) - height);
                    fArr[i8 + 1] = o.g(primaryHorizontal);
                    i6++;
                }
                i7++;
                i2 = -1;
            }
            i5 = iNextSpanTransition;
        }
        return h.a(o.g(f4), o.g(lineBottom));
    }

    public static void setCachedSpannabledForTag(int i, Spannable spannable) {
        sTagToSpannableCache.put(Integer.valueOf(i), spannable);
    }
}
