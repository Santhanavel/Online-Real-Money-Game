package com.xiaomi.push;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class bi extends bl {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f5380b;
    private Bitmap c;

    public bi(Context context, String str) {
        super(context, str);
        this.a = 16777216;
    }

    @Override // com.xiaomi.push.bl
    /* JADX INFO: renamed from: a */
    public bi setLargeIcon(Bitmap bitmap) {
        if (m213b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || 184 > bitmap.getHeight() || bitmap.getHeight() > 1678) {
                com.xiaomi.channel.commonutils.logger.b.m28a("colorful notification banner image resolution error, must belong to [984*184, 984*1678]");
            } else {
                this.f5380b = bitmap;
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.bj
    /* JADX INFO: renamed from: a */
    public bi mo205a(String str) {
        if (m213b() && !TextUtils.isEmpty(str)) {
            try {
                this.a = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m28a("parse banner notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.bl, android.app.Notification.Builder
    /* JADX INFO: renamed from: a */
    public bl setLargeIcon(Bitmap bitmap) {
        return this;
    }

    @Override // com.xiaomi.push.bl
    /* JADX INFO: renamed from: a */
    protected String mo210a() {
        return "notification_banner";
    }

    @Override // com.xiaomi.push.bl, com.xiaomi.push.bj
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo203a() {
        RemoteViews remoteViewsM209a;
        Bitmap bitmapA;
        if (!m213b() || this.f5380b == null) {
            m212b();
            return;
        }
        super.mo203a();
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        int iA = a(resources, "bg", "id", packageName);
        if (l.a(a()) >= 10) {
            remoteViewsM209a = m209a();
            bitmapA = a(this.f5380b, 30.0f);
        } else {
            remoteViewsM209a = m209a();
            bitmapA = this.f5380b;
        }
        remoteViewsM209a.setImageViewBitmap(iA, bitmapA);
        int iA2 = a(resources, "icon", "id", packageName);
        if (this.c != null) {
            m209a().setImageViewBitmap(iA2, this.c);
        } else {
            a(iA2);
        }
        int iA3 = a(resources, "title", "id", packageName);
        m209a().setTextViewText(iA3, ((bl) this).f198a);
        Map<String, String> map = ((bl) this).f201a;
        if (map != null && this.a == 16777216) {
            mo205a(map.get("notification_image_text_color"));
        }
        RemoteViews remoteViewsM209a2 = m209a();
        int i = this.a;
        remoteViewsM209a2.setTextColor(iA3, (i == 16777216 || !m211a(i)) ? -1 : -16777216);
        setCustomContentView(m209a());
        Bundle bundle = new Bundle();
        bundle.putBoolean("miui.customHeight", true);
        addExtras(bundle);
    }

    @Override // com.xiaomi.push.bl
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean mo204a() {
        if (!l.m438a()) {
            return false;
        }
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        return (a(a().getResources(), "bg", "id", a().getPackageName()) == 0 || a(resources, "icon", "id", packageName) == 0 || a(resources, "title", "id", packageName) == 0 || l.a(a()) < 9) ? false : true;
    }

    public bi b(Bitmap bitmap) {
        if (m213b() && bitmap != null) {
            this.c = bitmap;
        }
        return this;
    }

    @Override // com.xiaomi.push.bl
    protected String b() {
        return null;
    }
}
