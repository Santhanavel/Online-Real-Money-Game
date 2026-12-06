package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.imagehelper.ImageSource;
import com.facebook.react.views.imagehelper.ResourceDrawableIdHelper;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ImageView.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class k extends RenderableView {
    private SVGLength a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SVGLength f4994b;
    private SVGLength c;
    private SVGLength d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f4995e;
    private int f;
    private int g;
    private String h;
    private int i;
    private final AtomicBoolean j;

    /* JADX INFO: compiled from: ImageView.java */
    class a extends com.facebook.imagepipeline.d.b {
        a() {
        }

        @Override // com.facebook.datasource.a
        public void e(com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> bVar) {
            k.this.j.set(false);
            p1.b.d.d.a.I("ReactNative", bVar.b(), "RNSVG: fetchDecodedImage failed!", new Object[0]);
        }

        @Override // com.facebook.imagepipeline.d.b
        public void g(Bitmap bitmap) {
            k.this.j.set(false);
            SvgView svgView = k.this.getSvgView();
            if (svgView != null) {
                svgView.invalidate();
            }
        }
    }

    public k(ReactContext reactContext) {
        super(reactContext);
        this.j = new AtomicBoolean(false);
    }

    private void b(Canvas canvas, Paint paint, Bitmap bitmap, float f) {
        if (this.f == 0 || this.g == 0) {
            this.f = bitmap.getWidth();
            this.g = bitmap.getHeight();
        }
        RectF rectFC = c();
        RectF rectF = new RectF(0.0f, 0.0f, this.f, this.g);
        f0.a(rectF, rectFC, this.h, this.i).mapRect(rectF);
        canvas.clipPath(getPath(canvas, paint));
        Path clipPath = getClipPath(canvas, paint);
        if (clipPath != null) {
            canvas.clipPath(clipPath);
        }
        Paint paint2 = new Paint();
        paint2.setAlpha((int) (f * 255.0f));
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint2);
        this.mCTM.mapRect(rectF);
        setClientRect(rectF);
    }

    private RectF c() {
        double dRelativeOnWidth = relativeOnWidth(this.a);
        double dRelativeOnHeight = relativeOnHeight(this.f4994b);
        double dRelativeOnWidth2 = relativeOnWidth(this.c);
        double dRelativeOnHeight2 = relativeOnHeight(this.d);
        if (dRelativeOnWidth2 == 0.0d) {
            dRelativeOnWidth2 = this.f * this.mScale;
        }
        if (dRelativeOnHeight2 == 0.0d) {
            dRelativeOnHeight2 = this.g * this.mScale;
        }
        return new RectF((float) dRelativeOnWidth, (float) dRelativeOnHeight, (float) (dRelativeOnWidth + dRelativeOnWidth2), (float) (dRelativeOnHeight + dRelativeOnHeight2));
    }

    private void d(com.facebook.imagepipeline.c.h hVar, ImageRequest imageRequest) {
        this.j.set(true);
        hVar.d(imageRequest, this.mContext).f(new a(), p1.b.d.b.f.g());
    }

    private void e(com.facebook.imagepipeline.c.h hVar, ImageRequest imageRequest, Canvas canvas, Paint paint, float f) {
        com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> bVarH = hVar.h(imageRequest, this.mContext);
        try {
            try {
                com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVarE = bVarH.e();
                if (aVarE == null) {
                    bVarH.close();
                    return;
                }
                try {
                    try {
                        com.facebook.imagepipeline.image.b bVarL = aVarE.l();
                        if (!(bVarL instanceof com.facebook.imagepipeline.image.a)) {
                            com.facebook.common.references.a.g(aVarE);
                            bVarH.close();
                            return;
                        }
                        Bitmap bitmapP = ((com.facebook.imagepipeline.image.a) bVarL).p();
                        if (bitmapP == null) {
                            com.facebook.common.references.a.g(aVarE);
                            bVarH.close();
                            return;
                        } else {
                            b(canvas, paint, bitmapP, f);
                            com.facebook.common.references.a.g(aVarE);
                            bVarH.close();
                            return;
                        }
                    } catch (Exception e2) {
                        throw new IllegalStateException(e2);
                    }
                } catch (Throwable th) {
                    com.facebook.common.references.a.g(aVarE);
                    throw th;
                }
                com.facebook.common.references.a.g(aVarE);
                throw th;
            } catch (Exception e3) {
                throw new IllegalStateException(e3);
            }
        } catch (Throwable th2) {
            bVarH.close();
            throw th2;
        }
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    void draw(Canvas canvas, Paint paint, float f) {
        if (this.j.get()) {
            return;
        }
        com.facebook.imagepipeline.c.h hVarA = com.facebook.drawee.backends.pipeline.c.a();
        ImageRequest imageRequestA = ImageRequest.a(new ImageSource(this.mContext, this.f4995e).getUri());
        if (hVarA.n(imageRequestA)) {
            e(hVarA, imageRequestA, canvas, paint, f * this.mOpacity);
        } else {
            d(hVarA, imageRequestA);
        }
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        ((VirtualView) this).mPath = path;
        path.addRect(c(), Path.Direction.CW);
        return ((VirtualView) this).mPath;
    }

    @com.facebook.react.uimanager.b1.a(name = "align")
    public void setAlign(String str) {
        this.h = str;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)
    public void setHeight(Dynamic dynamic) {
        this.d = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "meetOrSlice")
    public void setMeetOrSlice(int i) {
        this.i = i;
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "src")
    public void setSrc(ReadableMap readableMap) {
        if (readableMap != null) {
            String string = readableMap.getString("uri");
            this.f4995e = string;
            if (string == null || string.isEmpty()) {
                return;
            }
            if (readableMap.hasKey(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH) && readableMap.hasKey(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)) {
                this.f = readableMap.getInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH);
                this.g = readableMap.getInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT);
            } else {
                this.f = 0;
                this.g = 0;
            }
            if (Uri.parse(this.f4995e).getScheme() == null) {
                ResourceDrawableIdHelper.getInstance().getResourceDrawableUri(this.mContext, this.f4995e);
            }
        }
    }

    @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)
    public void setWidth(Dynamic dynamic) {
        this.c = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "x")
    public void setX(Dynamic dynamic) {
        this.a = SVGLength.b(dynamic);
        invalidate();
    }

    @com.facebook.react.uimanager.b1.a(name = "y")
    public void setY(Dynamic dynamic) {
        this.f4994b = SVGLength.b(dynamic);
        invalidate();
    }
}
