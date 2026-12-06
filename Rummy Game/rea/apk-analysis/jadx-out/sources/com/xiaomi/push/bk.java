package com.xiaomi.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class bk extends bl {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PendingIntent f193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5381b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Bitmap f194b;
    private int c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private CharSequence f195c;

    public bk(Context context, int i, String str) {
        super(context, i, str);
        this.a = 16777216;
        this.f5381b = 16777216;
        this.c = 16777216;
    }

    private Drawable a(int i, int i2, int i3, float f) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable.setIntrinsicWidth(i2);
        shapeDrawable.setIntrinsicHeight(i3);
        return shapeDrawable;
    }

    private void a(RemoteViews remoteViews, int i, int i2, int i3, boolean z) {
        int iA = a(6.0f);
        remoteViews.setViewPadding(i, iA, 0, iA, 0);
        int i4 = z ? -1 : -16777216;
        remoteViews.setTextColor(i2, i4);
        remoteViews.setTextColor(i3, i4);
    }

    @Override // com.xiaomi.push.bl
    /* JADX INFO: renamed from: a */
    public bk setLargeIcon(Bitmap bitmap) {
        if (m213b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || bitmap.getHeight() < 177 || bitmap.getHeight() > 207) {
                com.xiaomi.channel.commonutils.logger.b.m28a("colorful notification bg image resolution error, must [984*177, 984*207]");
            } else {
                this.f194b = bitmap;
            }
        }
        return this;
    }

    public bk a(CharSequence charSequence, PendingIntent pendingIntent) {
        if (m213b()) {
            super.addAction(0, charSequence, pendingIntent);
            this.f195c = charSequence;
            this.f193a = pendingIntent;
        }
        return this;
    }

    @Override // com.xiaomi.push.bj
    /* JADX INFO: renamed from: a */
    public bk mo205a(String str) {
        if (m213b() && !TextUtils.isEmpty(str)) {
            try {
                this.f5381b = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m28a("parse colorful notification button bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.bl
    /* JADX INFO: renamed from: a */
    protected String mo210a() {
        return "notification_colorful";
    }

    @Override // com.xiaomi.push.bl, com.xiaomi.push.bj
    /* JADX INFO: renamed from: a */
    public void mo203a() {
        RemoteViews remoteViewsM209a;
        Bitmap bitmapA;
        boolean zM211a;
        RemoteViews remoteViewsM209a2;
        RemoteViews remoteViewsM209a3;
        Drawable drawableA;
        if (!m213b()) {
            m212b();
            return;
        }
        super.mo203a();
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        int iA = a(resources, "icon", "id", packageName);
        if (((bl) this).f196a == null) {
            a(iA);
        } else {
            m209a().setImageViewBitmap(iA, ((bl) this).f196a);
        }
        int iA2 = a(resources, "title", "id", packageName);
        int iA3 = a(resources, "content", "id", packageName);
        m209a().setTextViewText(iA2, ((bl) this).f198a);
        m209a().setTextViewText(iA3, ((bl) this).f203b);
        if (!TextUtils.isEmpty(this.f195c)) {
            int iA4 = a(resources, "buttonContainer", "id", packageName);
            int iA5 = a(resources, "button", "id", packageName);
            int iA6 = a(resources, "buttonBg", "id", packageName);
            m209a().setViewVisibility(iA4, 0);
            m209a().setTextViewText(iA5, this.f195c);
            m209a().setOnClickPendingIntent(iA4, this.f193a);
            if (this.f5381b != 16777216) {
                int iA7 = a(70.0f);
                int iA8 = a(29.0f);
                m209a().setImageViewBitmap(iA6, com.xiaomi.push.service.ag.a(a(this.f5381b, iA7, iA8, iA8 / 2.0f)));
                m209a().setTextColor(iA5, m211a(this.f5381b) ? -1 : -16777216);
            }
        }
        int iA9 = a(resources, "bg", "id", packageName);
        int iA10 = a(resources, "container", "id", packageName);
        if (this.a == 16777216) {
            if (this.f194b != null) {
                if (l.a(a()) >= 10) {
                    remoteViewsM209a = m209a();
                    bitmapA = a(this.f194b, 30.0f);
                } else {
                    remoteViewsM209a = m209a();
                    bitmapA = this.f194b;
                }
                remoteViewsM209a.setImageViewBitmap(iA9, bitmapA);
                Map<String, String> map = ((bl) this).f201a;
                if (map != null && this.c == 16777216) {
                    c(map.get("notification_image_text_color"));
                }
                int i = this.c;
                zM211a = i == 16777216 || !m211a(i);
                remoteViewsM209a2 = m209a();
            } else if (Build.VERSION.SDK_INT >= 24) {
                m209a().setViewVisibility(iA, 8);
                m209a().setViewVisibility(iA9, 8);
                try {
                    am.a((Object) this, "setStyle", r.a(a(), "android.app.Notification$DecoratedCustomViewStyle").getConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("load class DecoratedCustomViewStyle failed");
                }
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("miui.customHeight", true);
            addExtras(bundle);
            setCustomContentView(m209a());
        }
        if (l.a(a()) >= 10) {
            remoteViewsM209a3 = m209a();
            drawableA = a(this.a, 984, 192, 30.0f);
        } else {
            remoteViewsM209a3 = m209a();
            drawableA = a(this.a, 984, 192, 0.0f);
        }
        remoteViewsM209a3.setImageViewBitmap(iA9, com.xiaomi.push.service.ag.a(drawableA));
        remoteViewsM209a2 = m209a();
        zM211a = m211a(this.a);
        a(remoteViewsM209a2, iA10, iA2, iA3, zM211a);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("miui.customHeight", true);
        addExtras(bundle2);
        setCustomContentView(m209a());
    }

    @Override // com.xiaomi.push.bl
    /* JADX INFO: renamed from: a */
    protected boolean mo204a() {
        if (!l.m438a()) {
            return false;
        }
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        return (a(resources, "icon", "id", packageName) == 0 || a(resources, "title", "id", packageName) == 0 || a(resources, "content", "id", packageName) == 0) ? false : true;
    }

    public bk b(String str) {
        if (m213b() && !TextUtils.isEmpty(str)) {
            try {
                this.a = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m28a("parse colorful notification bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.bl
    protected String b() {
        return "notification_colorful_copy";
    }

    public bk c(String str) {
        if (m213b() && !TextUtils.isEmpty(str)) {
            try {
                this.c = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m28a("parse colorful notification image text color error");
            }
        }
        return this;
    }
}
