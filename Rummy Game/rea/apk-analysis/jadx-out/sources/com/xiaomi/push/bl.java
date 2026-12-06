package com.xiaomi.push;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class bl extends bj {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Bitmap f196a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private RemoteViews f197a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected CharSequence f198a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f199a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<Notification.Action> f200a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Map<String, String> f201a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5382b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected CharSequence f203b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f204b;

    public bl(Context context, int i, String str) {
        super(context);
        this.f200a = new ArrayList<>();
        this.f5382b = 0;
        this.f199a = str;
        this.a = i;
        m206c();
    }

    public bl(Context context, String str) {
        this(context, 0, str);
    }

    private Bitmap a() {
        return com.xiaomi.push.service.ag.a(g.m426a(a(), this.f199a));
    }

    private String c() {
        boolean zE = e();
        this.f204b = zE;
        return zE ? b() : mo210a();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private void m206c() {
        int iA = a(a().getResources(), c(), "layout", a().getPackageName());
        if (iA == 0) {
            com.xiaomi.channel.commonutils.logger.b.m28a("create RemoteViews failed, no such layout resource was found");
        } else {
            this.f197a = new RemoteViews(a().getPackageName(), iA);
            this.f202a = mo204a();
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m207c() {
        Map<String, String> map = this.f201a;
        return map != null && Boolean.parseBoolean(map.get("custom_builder_set_title"));
    }

    private void d() {
        super.setContentTitle(this.f198a);
        super.setContentText(this.f203b);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private boolean m208d() {
        return (TextUtils.isEmpty(b()) || TextUtils.isEmpty(this.f199a)) ? false : true;
    }

    private boolean e() {
        return m208d() && f();
    }

    private boolean f() {
        List<StatusBarNotification> listM506b;
        if (Build.VERSION.SDK_INT >= 20 && (listM506b = com.xiaomi.push.service.aq.a(a(), this.f199a).m506b()) != null && !listM506b.isEmpty()) {
            for (StatusBarNotification statusBarNotification : listM506b) {
                if (statusBarNotification.getId() == this.a) {
                    Notification notification = statusBarNotification.getNotification();
                    if (notification == null) {
                        return false;
                    }
                    return !notification.extras.getBoolean("mipush.customCopyLayout", true);
                }
            }
        }
        return false;
    }

    protected int a(float f) {
        return (int) ((f * a().getResources().getDisplayMetrics().density) + 0.5f);
    }

    protected Bitmap a(Bitmap bitmap, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawRoundRect(new RectF(rect), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final RemoteViews m209a() {
        return this.f197a;
    }

    @Override // com.xiaomi.push.bj
    public bj a(Map<String, String> map) {
        this.f201a = map;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public bl addAction(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        addAction(new Notification.Action(i, charSequence, pendingIntent));
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public bl addAction(Notification.Action action) {
        if (action != null) {
            this.f200a.add(action);
        }
        int i = this.f5382b;
        this.f5382b = i + 1;
        a(i, action);
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public bl setLargeIcon(Bitmap bitmap) {
        this.f196a = bitmap;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public bl setContentTitle(CharSequence charSequence) {
        this.f198a = charSequence;
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected abstract String mo210a();

    @Override // com.xiaomi.push.bj
    /* JADX INFO: renamed from: a */
    protected void mo203a() {
        super.mo203a();
        Bundle bundle = new Bundle();
        if (m208d()) {
            bundle.putBoolean("mipush.customCopyLayout", this.f204b);
        } else {
            bundle.putBoolean("mipush.customCopyLayout", false);
        }
        bundle.putBoolean("miui.customHeight", false);
        bundle.putBoolean("mipush.customNotification", true);
        bundle.putInt("mipush.customLargeIconId", a("large_icon"));
        if (this.f200a.size() > 0) {
            Notification.Action[] actionArr = new Notification.Action[this.f200a.size()];
            this.f200a.toArray(actionArr);
            bundle.putParcelableArray("mipush.customActions", actionArr);
        }
        if (m207c() || !com.xiaomi.push.service.ar.m508a(a().getContentResolver())) {
            d();
        } else {
            bundle.putCharSequence("mipush.customTitle", this.f198a);
            bundle.putCharSequence("mipush.customContent", this.f203b);
        }
        addExtras(bundle);
    }

    protected void a(int i) {
        Bitmap bitmapA = a();
        if (bitmapA != null) {
            m209a().setImageViewBitmap(i, bitmapA);
            return;
        }
        int iB = g.b(a(), this.f199a);
        if (iB != 0) {
            m209a().setImageViewResource(i, iB);
        }
    }

    protected void a(int i, Notification.Action action) {
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo204a();

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected final boolean m211a(int i) {
        return ((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d) < 192.0d;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bl setContentText(CharSequence charSequence) {
        this.f203b = charSequence;
        return this;
    }

    protected abstract String b();

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected final void m212b() {
        super.setContentTitle(this.f198a);
        super.setContentText(this.f203b);
        Bitmap bitmap = this.f196a;
        if (bitmap != null) {
            super.setLargeIcon(bitmap);
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected final boolean m213b() {
        return this.f202a;
    }
}
