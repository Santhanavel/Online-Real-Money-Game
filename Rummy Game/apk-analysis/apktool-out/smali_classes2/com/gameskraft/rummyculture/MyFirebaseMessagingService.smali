.class public Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;
.super Lcom/google/firebase/messaging/FirebaseMessagingService;
.source "MyFirebaseMessagingService.java"

# interfaces
.implements Lcom/clevertap/android/sdk/pushnotification/amp/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$CustomNotificationBroadcast;
    }
.end annotation


# static fields
.field public static final INTENT_FILTER:Ljava/lang/String; = "INTENT_FILTER_INAPP_POPUP"

.field private static final TAG:Ljava/lang/String; = "MyFirebaseMsgService"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/firebase/messaging/FirebaseMessagingService;-><init>()V

    return-void
.end method

.method public static getRandomInteger(II)I
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v0

    sub-int/2addr p0, p1

    int-to-double v2, p0

    mul-double v0, v0, v2

    double-to-int p0, v0

    add-int/2addr p0, p1

    return p0
.end method

.method public static getRoundedCornerBitmap(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    .line 2
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 3
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    .line 4
    new-instance v1, Landroid/graphics/Canvas;

    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 5
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 6
    new-instance v3, Landroid/graphics/Rect;

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v5

    const/4 v6, 0x0

    invoke-direct {v3, v6, v6, v4, v5}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 7
    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4, v3}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    int-to-float p1, p1

    const/4 v5, 0x1

    .line 8
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 9
    invoke-virtual {v1, v6, v6, v6, v6}, Landroid/graphics/Canvas;->drawARGB(IIII)V

    const v5, -0xbdbdbe

    .line 10
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 11
    invoke-virtual {v1, v4, p1, p1, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 12
    new-instance p1, Landroid/graphics/PorterDuffXfermode;

    sget-object v4, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {p1, v4}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 13
    invoke-virtual {v1, p0, v3, v3, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    return-object v0
.end method

.method private handleNow(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "MyFirebaseMsgService"

    const-string v1, "Short lived task is done."

    .line 1
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    invoke-direct {p0, p1}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;->sendNotification(Ljava/util/Map;)V

    return-void
.end method

.method private sendNotification(Ljava/util/Map;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/gameskraft/rummyculture/MainActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v1, 0x4000000

    .line 2
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 3
    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const/high16 v2, 0x40000000    # 2.0f

    const/4 v3, 0x0

    invoke-static {v1, v3, v0, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v0

    const-string v1, "image"

    .line 4
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 5
    sget-object v2, Lcom/gameskraft/rummyculture/utils/Constants;->NOTIFICATION_BODY:Ljava/lang/String;

    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 6
    sget-object v4, Lcom/gameskraft/rummyculture/utils/Constants;->NOTIFICATION_TITLE:Ljava/lang/String;

    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 7
    sget-object v5, Lcom/gameskraft/rummyculture/utils/Constants;->NOTIFICATION_DEEPLINK_KEY:Ljava/lang/String;

    invoke-interface {p1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v5, ""

    const-string v6, "MyFirebaseMsgService"

    if-eqz p1, :cond_0

    .line 8
    :try_start_1
    invoke-virtual {v5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_0

    const-string v7, "Adding deeplink message to shared preferences"

    .line 9
    invoke-static {v6, v7}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v7

    sget-object v8, Lcom/gameskraft/rummyculture/utils/Constants;->NOTIFICATION_DEEPLINK_DATA:Ljava/lang/String;

    invoke-static {v7, v8, p1}, Lcom/gameskraft/rummyculture/utils/SharedPreferenceUtil;->addNewKey(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    const/4 p1, 0x0

    if-eqz v1, :cond_1

    .line 11
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    .line 12
    invoke-virtual {p0, v1}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;->getBitmapfromUrl(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p1

    :cond_1
    const/4 v5, 0x2

    .line 13
    invoke-static {v5}, Landroid/media/RingtoneManager;->getDefaultUri(I)Landroid/net/Uri;

    move-result-object v7

    .line 14
    new-instance v8, Landroidx/core/app/i$e;

    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v9

    invoke-direct {v8, v9}, Landroidx/core/app/i$e;-><init>(Landroid/content/Context;)V

    .line 15
    invoke-virtual {v8, v4}, Landroidx/core/app/i$e;->r(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    .line 16
    invoke-virtual {v8, v2}, Landroidx/core/app/i$e;->q(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    const/4 v9, 0x1

    .line 17
    invoke-virtual {v8, v9}, Landroidx/core/app/i$e;->i(Z)Landroidx/core/app/i$e;

    .line 18
    invoke-virtual {v8, v7}, Landroidx/core/app/i$e;->Q(Landroid/net/Uri;)Landroidx/core/app/i$e;

    .line 19
    invoke-virtual {v8, v0}, Landroidx/core/app/i$e;->p(Landroid/app/PendingIntent;)Landroidx/core/app/i$e;

    .line 20
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x15

    if-lt v0, v7, :cond_2

    const v0, 0x7f0d0003

    .line 21
    invoke-virtual {v8, v0}, Landroidx/core/app/i$e;->N(I)Landroidx/core/app/i$e;

    goto :goto_0

    :cond_2
    const/high16 v0, 0x7f0d0000

    .line 22
    invoke-virtual {v8, v0}, Landroidx/core/app/i$e;->N(I)Landroidx/core/app/i$e;

    :goto_0
    if-eqz p1, :cond_3

    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "imageUrl : "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v6, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    new-instance v0, Landroidx/core/app/i$b;

    invoke-direct {v0}, Landroidx/core/app/i$b;-><init>()V

    invoke-virtual {v0, p1}, Landroidx/core/app/i$b;->i(Landroid/graphics/Bitmap;)Landroidx/core/app/i$b;

    invoke-virtual {v0, v2}, Landroidx/core/app/i$b;->k(Ljava/lang/CharSequence;)Landroidx/core/app/i$b;

    invoke-virtual {v8, v0}, Landroidx/core/app/i$e;->R(Landroidx/core/app/i$h;)Landroidx/core/app/i$e;

    goto :goto_1

    .line 25
    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result p1

    const/16 v0, 0x1e

    if-le p1, v0, :cond_4

    .line 26
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "message : "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v6, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    new-instance p1, Landroidx/core/app/i$c;

    invoke-direct {p1}, Landroidx/core/app/i$c;-><init>()V

    invoke-virtual {p1, v2}, Landroidx/core/app/i$c;->h(Ljava/lang/CharSequence;)Landroidx/core/app/i$c;

    invoke-virtual {p1, v4}, Landroidx/core/app/i$c;->i(Ljava/lang/CharSequence;)Landroidx/core/app/i$c;

    invoke-virtual {v8, p1}, Landroidx/core/app/i$e;->R(Landroidx/core/app/i$h;)Landroidx/core/app/i$e;

    .line 28
    :cond_4
    :goto_1
    invoke-virtual {v8, v5}, Landroidx/core/app/i$e;->I(I)Landroidx/core/app/i$e;

    .line 29
    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const-string v0, "notification"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/NotificationManager;

    .line 30
    invoke-virtual {v8}, Landroidx/core/app/i$e;->d()Landroid/app/Notification;

    move-result-object v0

    invoke-virtual {p1, v3, v0}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    .line 31
    invoke-static {p1}, Lcom/gameskraft/rummyculture/utils/AppUtil;->sendCrashlyticsException(Ljava/lang/Exception;)V

    :goto_2
    return-void
.end method


# virtual methods
.method public getBitmapfromUrl(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 3

    :try_start_0
    const-string v0, "MyFirebaseMsgService"

    .line 1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "ImageURL : "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 3
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p1

    invoke-static {p1}, Lcom/google/firebase/perf/network/FirebasePerfUrlConnection;->instrument(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/net/URLConnection;

    check-cast p1, Ljava/net/HttpURLConnection;

    const/4 v0, 0x1

    .line 4
    invoke-virtual {p1, v0}, Ljava/net/HttpURLConnection;->setDoInput(Z)V

    .line 5
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->connect()V

    .line 6
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p1

    .line 7
    invoke-static {p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    const/4 p1, 0x0

    return-object p1
.end method

.method public imageShowNotification(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    new-instance p2, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$3;

    invoke-direct {p2, p0, p3}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$3;-><init>(Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;Landroid/os/Bundle;)V

    .line 2
    new-instance p3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 3
    new-instance v0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$4;

    invoke-direct {v0, p0, p1, p2}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$4;-><init>(Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;Ljava/lang/String;Lcom/squareup/picasso/x;)V

    invoke-virtual {p3, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public onMessageReceived(Lcom/google/firebase/messaging/v0;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p1}, Lcom/google/firebase/messaging/v0;->H()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    if-lez v0, :cond_1

    .line 2
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 3
    invoke-virtual {p1}, Lcom/google/firebase/messaging/v0;->H()Ljava/util/Map;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 4
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->g0(Landroid/os/Bundle;)Lcom/clevertap/android/sdk/pushnotification/h;

    const-string p1, "MyFirebaseMsgService"

    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Clevertap bundle : "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Landroid/os/Bundle;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 7
    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->getInstance(Landroid/content/Context;)Lcom/gameskraft/rummyculture/utils/NotificationHelper;

    move-result-object p1

    const-string v1, "Duplicate Check"

    .line 8
    new-instance v2, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;

    invoke-direct {v2, p0, v0, p1}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;-><init>(Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;Landroid/os/Bundle;Lcom/gameskraft/rummyculture/utils/NotificationHelper;)V

    invoke-virtual {p1, v1, v2}, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->postAsyncSafely(Ljava/lang/String;Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    const-string v0, "MYFCMLIST"

    const-string v1, "Error parsing FCM message"

    .line 9
    invoke-static {v0, v1, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_1
    :goto_1
    return-void
.end method

.method public onNewToken(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/google/firebase/messaging/FirebaseMessagingService;->onNewToken(Ljava/lang/String;)V

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "DEBUGPREM new token = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "MyFirebaseMsgService"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/gameskraft/rummyculture/utils/AppUtil;->getClevertapInstancefromContext(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->O0(Ljava/lang/String;Z)V

    return-void
.end method

.method public onPushAmpPayloadReceived(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->g0(Landroid/os/Bundle;)Lcom/clevertap/android/sdk/pushnotification/h;

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Clevertap bundle : "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Landroid/os/Bundle;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "MyFirebaseMsgService"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->getInstance(Landroid/content/Context;)Lcom/gameskraft/rummyculture/utils/NotificationHelper;

    move-result-object v0

    .line 4
    new-instance v1, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$2;

    invoke-direct {v1, p0, p1, v0}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$2;-><init>(Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;Landroid/os/Bundle;Lcom/gameskraft/rummyculture/utils/NotificationHelper;)V

    const-string p1, "Duplicate Check"

    invoke-virtual {v0, p1, v1}, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->postAsyncSafely(Ljava/lang/String;Ljava/lang/Runnable;)V

    return-void
.end method

.method public showNotification(Landroid/graphics/Bitmap;Landroid/os/Bundle;)V
    .locals 30

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "MyFirebaseMsgService"

    const-string v4, "deeplink"

    const-string v5, "template"

    const/16 v6, 0x2710

    const/4 v7, 0x1

    .line 1
    :try_start_0
    invoke-static {v6, v7}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;->getRandomInteger(II)I

    move-result v6

    const/4 v9, 0x0

    const/4 v10, 0x0

    .line 2
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_0

    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "combined"

    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_4

    .line 3
    :cond_0
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_1

    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "collapsed_with_cta"

    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_4

    .line 4
    :cond_1
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_2

    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "collapsed_with_partial_image"

    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_4

    .line 5
    :cond_2
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_3

    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "combined_with_2_cta"

    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_4

    .line 6
    :cond_3
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_5

    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "combined_with_1_cta"

    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_5

    .line 7
    :cond_4
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "????? = payload cameokok = "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v12

    invoke-virtual {v12}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static {v3, v11}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    new-instance v11, Landroid/widget/RemoteViews;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v12

    invoke-virtual {v12}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v12

    const v13, 0x7f0b0092

    invoke-direct {v11, v12, v13}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    goto :goto_0

    :cond_5
    const-string v11, "calling addcash = false"

    .line 9
    invoke-static {v3, v11}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    new-instance v11, Landroid/widget/RemoteViews;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v12

    invoke-virtual {v12}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v12

    const v13, 0x7f0b0091

    invoke-direct {v11, v12, v13}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 11
    :goto_0
    new-instance v12, Landroid/widget/RemoteViews;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v13

    invoke-virtual {v13}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v13

    const v14, 0x7f0b0093

    invoke-direct {v12, v13, v14}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    if-eqz v1, :cond_6

    const v13, 0x7f0801a3

    .line 12
    invoke-virtual {v12, v13, v1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    const v13, 0x7f0800e3

    .line 13
    invoke-virtual {v11, v13, v1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    :cond_6
    const-string v13, "title"

    .line 14
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v13

    const v15, 0x7f08009f

    if-eqz v13, :cond_7

    const-string v13, "title"

    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_7

    const-string v9, "title"

    .line 15
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v13, "title"

    .line 16
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11, v15, v13}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    const-string v13, "title"

    .line 17
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v15, v13}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    :cond_7
    const-string v13, "subTitle"

    .line 18
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v13

    const v14, 0x7f08009e

    if-eqz v13, :cond_8

    const-string v13, "subTitle"

    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_8

    const-string v10, "subTitle"

    .line 19
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v13, "subTitle"

    .line 20
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11, v14, v13}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    const-string v13, "subTitle"

    .line 21
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v14, v13}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    :cond_8
    const-string v13, "type"

    .line 22
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v13
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v7, "setBackgroundColor"

    if-eqz v13, :cond_a

    :try_start_1
    const-string v13, "type"

    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_a

    const-string v13, "type"

    .line 23
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 24
    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "DP notification 4 0 = "

    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v3, v8}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v8, -0x1

    .line 25
    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    move-result v14

    sparse-switch v14, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v14, "Premium"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_9

    const/4 v8, 0x4

    goto :goto_1

    :sswitch_1
    const-string v14, "BasicWhite"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_9

    const/4 v8, 0x0

    goto :goto_1

    :sswitch_2
    const-string v14, "BasicBlack"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_9

    const/16 v8, 0x8

    goto :goto_1

    :sswitch_3
    const-string v14, "Discount"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_9

    const/4 v8, 0x7

    goto :goto_1

    :sswitch_4
    const-string v14, "Offer"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_9

    const/4 v8, 0x2

    goto :goto_1

    :sswitch_5
    const-string v14, "Alert"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_9

    const/4 v8, 0x1

    goto :goto_1

    :sswitch_6
    const-string v14, "Success"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_9

    const/4 v8, 0x3

    goto :goto_1

    :sswitch_7
    const-string v14, "Notify"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_9

    const/4 v8, 0x6

    goto :goto_1

    :sswitch_8
    const-string v14, "Launch"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-eqz v14, :cond_9

    const/4 v8, 0x5

    :cond_9
    :goto_1
    const-string v14, "#C51012"

    const-string v16, "#333333"

    const v15, 0x7f0700c4

    const-string v21, "#FFFFFF"

    packed-switch v8, :pswitch_data_0

    :goto_2
    const v14, 0x7f08009e

    goto/16 :goto_3

    :pswitch_0
    const v8, 0x7f080071

    .line 26
    :try_start_2
    invoke-virtual {v11, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    const v8, 0x7f080066

    .line 27
    invoke-virtual {v11, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    const v8, 0x7f080066

    .line 28
    invoke-virtual {v12, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 29
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009f

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 30
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const v8, 0x7f080195

    .line 31
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v14

    invoke-virtual {v11, v8, v14}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#FAC700"

    .line 32
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080097

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#02003B"

    .line 33
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#02003B"

    .line 34
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#02003B"

    .line 35
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080159

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#FAC700"

    .line 36
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 37
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009e

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 38
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#121212"

    .line 39
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080155

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#121212"

    .line 40
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801a1

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto/16 :goto_2

    :pswitch_1
    const v8, 0x7f080071

    .line 41
    invoke-virtual {v11, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    const v8, 0x7f080066

    .line 42
    invoke-virtual {v11, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    const v8, 0x7f080066

    .line 43
    invoke-virtual {v12, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 44
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009f

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 45
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const v8, 0x7f080195

    .line 46
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v14

    invoke-virtual {v11, v8, v14}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#FAC700"

    .line 47
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080097

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 48
    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 49
    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 50
    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080159

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#FAC700"

    .line 51
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 52
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009e

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 53
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#D14B00"

    .line 54
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080155

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#D14B00"

    .line 55
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801a1

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto/16 :goto_2

    :pswitch_2
    const v8, 0x7f080071

    .line 56
    invoke-virtual {v11, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    const v8, 0x7f080066

    .line 57
    invoke-virtual {v11, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    const v8, 0x7f080066

    .line 58
    invoke-virtual {v12, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 59
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009f

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 60
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const v8, 0x7f080195

    .line 61
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v14

    invoke-virtual {v11, v8, v14}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#FAC700"

    .line 62
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080097

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 63
    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 64
    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 65
    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080159

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#FAC700"

    .line 66
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 67
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009e

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 68
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#00826D"

    .line 69
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080155

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#00826D"

    .line 70
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801a1

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto/16 :goto_2

    :pswitch_3
    const v8, 0x7f080071

    .line 71
    invoke-virtual {v11, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    const v8, 0x7f080066

    .line 72
    invoke-virtual {v11, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    const v8, 0x7f080066

    .line 73
    invoke-virtual {v12, v8, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 74
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009f

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 75
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const v8, 0x7f080195

    .line 76
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v14

    invoke-virtual {v11, v8, v14}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#FAC700"

    .line 77
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080097

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#440505"

    .line 78
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#02003B"

    .line 79
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#02003B"

    .line 80
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080159

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#FAC700"

    .line 81
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 82
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009e

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 83
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#02003B"

    .line 84
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080155

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#02003B"

    .line 85
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801a1

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto/16 :goto_2

    :pswitch_4
    const-string v8, "#E8D3AF"

    .line 86
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009f

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#E8D3AF"

    .line 87
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const v8, 0x7f080195

    const-string v14, "#E8D3AF"

    .line 88
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v14

    invoke-virtual {v11, v8, v14}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#E8D3AF"

    .line 89
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080097

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#440505"

    .line 90
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#440505"

    .line 91
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 92
    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080159

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#E8D3AF"

    .line 93
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#E8D3AF"

    .line 94
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009e

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#E8D3AF"

    .line 95
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#440505"

    .line 96
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080155

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#440505"

    .line 97
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801a1

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto/16 :goto_2

    :pswitch_5
    const-string v8, "#165724"

    .line 98
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009f

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#165724"

    .line 99
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const v8, 0x7f080195

    const-string v14, "#165724"

    .line 100
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v14

    invoke-virtual {v11, v8, v14}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#33A133"

    .line 101
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080097

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 102
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 103
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 104
    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080159

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#33A133"

    .line 105
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#165724"

    .line 106
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009e

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#165724"

    .line 107
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#D6ECD6"

    .line 108
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080155

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#D6ECD6"

    .line 109
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801a1

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto/16 :goto_2

    :pswitch_6
    const-string v8, "#000068"

    .line 110
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009f

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#000068"

    .line 111
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const v8, 0x7f080195

    const-string v14, "#000068"

    .line 112
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v14

    invoke-virtual {v11, v8, v14}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#0D6FED"

    .line 113
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080097

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 114
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 115
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 116
    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080159

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#0D6FED"

    .line 117
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#000068"

    .line 118
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009e

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#000068"

    .line 119
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#FEF4CC"

    .line 120
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080155

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#FEF4CC"

    .line 121
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801a1

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto/16 :goto_2

    .line 122
    :pswitch_7
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f08009f

    invoke-virtual {v11, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 123
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const v8, 0x7f080195

    .line 124
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v15

    invoke-virtual {v11, v8, v15}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 125
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f080097

    invoke-virtual {v11, v15, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 126
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v11, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 127
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f0801c6

    invoke-virtual {v12, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 128
    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f080159

    invoke-virtual {v12, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 129
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f0801c6

    invoke-virtual {v12, v15, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 130
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f08009e

    invoke-virtual {v11, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 131
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#F7CCCC"

    .line 132
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f080155

    invoke-virtual {v11, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#F7CCCC"

    .line 133
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801a1

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto/16 :goto_2

    .line 134
    :pswitch_8
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v15, "DP notification 4 1 = "

    invoke-virtual {v8, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v3, v8}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const-string v8, "#000000"

    .line 135
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f08009f

    invoke-virtual {v11, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#000000"

    .line 136
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const v8, 0x7f080195

    const-string v20, "#000000"

    .line 137
    invoke-static/range {v20 .. v20}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v15

    invoke-virtual {v11, v8, v15}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 138
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f080097

    invoke-virtual {v11, v15, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 139
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v11, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 140
    invoke-static/range {v21 .. v21}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f0801c6

    invoke-virtual {v12, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 141
    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f080159

    invoke-virtual {v12, v15, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 142
    invoke-static {v14}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f0801c6

    invoke-virtual {v12, v14, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#000000"

    .line 143
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v14, 0x7f08009e

    invoke-virtual {v11, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#000000"

    .line 144
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v12, v14, v8}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v8, "#ffffff"

    .line 145
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f080155

    invoke-virtual {v11, v15, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const-string v8, "#ffffff"

    .line 146
    invoke-static {v8}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v8

    const v15, 0x7f0801a1

    invoke-virtual {v12, v15, v7, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    :goto_3
    move-object v8, v13

    goto :goto_4

    :cond_a
    const v14, 0x7f08009e

    const/4 v8, 0x0

    :goto_4
    const-string v13, "cta_1_text"

    .line 147
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_b

    const-string v13, "cta_1_text"

    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_b

    const-string v13, "cta_1_text"

    .line 148
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const v15, 0x7f080097

    invoke-virtual {v11, v15, v13}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    const-string v13, "cta_1_text"

    .line 149
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const v15, 0x7f0801c6

    invoke-virtual {v12, v15, v13}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    goto :goto_5

    :cond_b
    const v15, 0x7f0801c6

    :goto_5
    const-string v13, "cta_2_text"

    .line 150
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_c

    const-string v13, "cta_2_text"

    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_c

    const-string v13, "cta_2_text"

    .line 151
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const v14, 0x7f080159

    invoke-virtual {v12, v14, v13}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 152
    :cond_c
    new-instance v13, Landroid/content/Intent;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v14

    const-class v15, Lcom/gameskraft/rummyculture/MainActivity;

    invoke-direct {v13, v14, v15}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 153
    new-instance v15, Landroid/content/Intent;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v14

    move-object/from16 v20, v8

    const-class v8, Lcom/gameskraft/rummyculture/MainActivity;

    invoke-direct {v15, v14, v8}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 154
    new-instance v8, Landroid/content/Intent;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v14

    move-object/from16 v21, v10

    const-class v10, Lcom/gameskraft/rummyculture/MainActivity;

    invoke-direct {v8, v14, v10}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    if-eqz v2, :cond_e

    .line 155
    invoke-virtual/range {p2 .. p2}, Landroid/os/Bundle;->keySet()Ljava/util/Set;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_6
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_e

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    move-object/from16 v16, v10

    .line 156
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v23, v9

    const-string v9, "helloITS qas"

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v3, v9}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const-string v9, "wzrk"

    .line 157
    invoke-virtual {v14, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v9

    if-eqz v9, :cond_d

    .line 158
    invoke-virtual {v2, v14}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v13, v14, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 159
    invoke-virtual {v2, v14}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v15, v14, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 160
    invoke-virtual {v2, v14}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v14, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_d
    move-object/from16 v10, v16

    move-object/from16 v9, v23

    goto :goto_6

    :cond_e
    move-object/from16 v23, v9

    .line 161
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    const-string v10, "cta_1_deeplink"

    if-nez v9, :cond_f

    .line 162
    :try_start_3
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_f

    const-string v9, "cta_2_deeplink"

    .line 163
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_11

    :cond_f
    const-string v9, "clevertap bu = true sending intents"

    .line 164
    invoke-static {v3, v9}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 165
    invoke-virtual/range {p2 .. p2}, Landroid/os/Bundle;->keySet()Ljava/util/Set;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_7
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_11

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    move-object/from16 v16, v9

    const-string v9, "wzrk"

    .line 166
    invoke-virtual {v14, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v9

    if-eqz v9, :cond_10

    .line 167
    invoke-virtual {v2, v14}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v13, v14, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 168
    invoke-virtual {v2, v14}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v15, v14, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 169
    invoke-virtual {v2, v14}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v14, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_10
    move-object/from16 v9, v16

    goto :goto_7

    :cond_11
    const-string v9, "appLaunchedViaNotification"

    const-string v14, "true"

    .line 170
    invoke-virtual {v13, v9, v14}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v9, "appLaunchedViaNotification"

    const-string v14, "true"

    .line 171
    invoke-virtual {v15, v9, v14}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v9, "appLaunchedViaNotification"

    const-string v14, "true"

    .line 172
    invoke-virtual {v8, v9, v14}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 173
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    const-string v14, "notificationId"

    move-object/from16 v16, v15

    const/high16 v15, 0x8000000

    if-eqz v9, :cond_1b

    :try_start_4
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_1b

    .line 174
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v24

    sparse-switch v24, :sswitch_data_1

    goto/16 :goto_8

    :sswitch_9
    const-string v9, "collapsed_only_image"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/4 v5, 0x1

    goto :goto_9

    :sswitch_a
    const-string v9, "collapsed_with_cta"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/4 v5, 0x3

    goto :goto_9

    :sswitch_b
    const-string v9, "combined_with_2_cta"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/16 v5, 0x9

    goto :goto_9

    :sswitch_c
    const-string v9, "combined_with_1_cta"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/16 v5, 0x8

    goto :goto_9

    :sswitch_d
    const-string v9, "collapsed_with_partial_image"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/4 v5, 0x2

    goto :goto_9

    :sswitch_e
    const-string v9, "collapsed_with_image"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/4 v5, 0x0

    goto :goto_9

    :sswitch_f
    const-string v9, "combined"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/4 v5, 0x7

    goto :goto_9

    :sswitch_10
    const-string v9, "expanded_with_2_cta"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/4 v5, 0x6

    goto :goto_9

    :sswitch_11
    const-string v9, "expanded_with_1_cta"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/4 v5, 0x5

    goto :goto_9

    :sswitch_12
    const-string v9, "expanded"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/4 v5, 0x4

    goto :goto_9

    :cond_12
    :goto_8
    const/4 v5, -0x1

    :goto_9
    packed-switch v5, :pswitch_data_1

    goto/16 :goto_d

    :pswitch_9
    const v5, 0x7f0801a5

    const/16 v24, 0x16

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-object/from16 v28, v14

    const/4 v9, 0x0

    move-object v14, v11

    move-object/from16 v29, v16

    move v15, v5

    move/from16 v16, v24

    move/from16 v17, v25

    move/from16 v18, v26

    move/from16 v19, v27

    .line 175
    invoke-virtual/range {v14 .. v19}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    const v5, 0x7f080262

    .line 176
    invoke-virtual {v11, v5, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v14, 0x7f080122

    const/16 v15, 0x8

    .line 177
    invoke-virtual {v11, v14, v15}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v14, 0x7f0801fc

    .line 178
    invoke-virtual {v11, v14, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 179
    invoke-virtual {v11, v5, v1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 180
    invoke-virtual {v11, v5, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v5, 0x7f080097

    .line 181
    invoke-virtual {v11, v5, v15}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v5, 0x7f0801c6

    .line 182
    invoke-virtual {v12, v5, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v14, 0x7f0801a2

    .line 183
    invoke-virtual {v12, v14, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v14, 0x7f080159

    .line 184
    invoke-virtual {v12, v14, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const-string v14, "cta_2_deeplink"

    .line 185
    invoke-virtual {v2, v14}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v14

    if-eqz v14, :cond_13

    const-string v14, "cta_2_deeplink"

    invoke-virtual {v2, v14}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    if-eqz v14, :cond_13

    const-string v14, "left"

    move-object/from16 v15, v29

    .line 186
    invoke-virtual {v15, v14}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 187
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v5, v28

    invoke-virtual {v15, v5, v14}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v14, 0x30000000

    .line 188
    invoke-virtual {v15, v14}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    const-string v14, "cta_2_deeplink"

    .line 189
    invoke-virtual {v2, v14}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v15, v4, v14}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 190
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v14

    move-object/from16 v22, v13

    const/high16 v13, 0x8000000

    invoke-static {v14, v9, v15, v13}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v14

    const v15, 0x7f080159

    invoke-virtual {v12, v15, v14}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    goto :goto_a

    :cond_13
    move-object/from16 v22, v13

    move-object/from16 v5, v28

    const/high16 v13, 0x8000000

    .line 191
    new-instance v14, Landroid/content/Intent;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v15

    const-class v9, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$CustomNotificationBroadcast;

    invoke-direct {v14, v15, v9}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v9, "action"

    const-string v15, "actionName"

    .line 192
    invoke-virtual {v14, v9, v15}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 193
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v14, v5, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v9, "left"

    .line 194
    invoke-virtual {v14, v9}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 195
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v9

    const/4 v15, 0x1

    invoke-static {v9, v15, v14, v13}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v9

    const v14, 0x7f080159

    invoke-virtual {v12, v14, v9}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    :goto_a
    const-string v9, "right"

    .line 196
    invoke-virtual {v8, v9}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 197
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v5, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v9, 0x30000000

    .line 198
    invoke-virtual {v8, v9}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 199
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_14

    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_14

    .line 200
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v4, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 201
    :cond_14
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v9, v10, v8, v13}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v8

    const v9, 0x7f0801c6

    invoke-virtual {v12, v9, v8}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    goto/16 :goto_c

    :pswitch_a
    move-object/from16 v22, v13

    move-object v5, v14

    move-object/from16 v15, v16

    const/high16 v13, 0x8000000

    const v8, 0x7f0801a5

    const/16 v16, 0x16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object v14, v11

    move-object v9, v15

    move v15, v8

    .line 202
    invoke-virtual/range {v14 .. v19}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    const v8, 0x7f080262

    const/4 v14, 0x0

    .line 203
    invoke-virtual {v11, v8, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v15, 0x7f080122

    const/16 v13, 0x8

    .line 204
    invoke-virtual {v11, v15, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v15, 0x7f0801fc

    .line 205
    invoke-virtual {v11, v15, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 206
    invoke-virtual {v11, v8, v1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 207
    invoke-virtual {v11, v8, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v8, 0x7f080097

    .line 208
    invoke-virtual {v11, v8, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v8, 0x7f0801c6

    .line 209
    invoke-virtual {v12, v8, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v8, 0x7f0801a2

    .line 210
    invoke-virtual {v12, v8, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const-string v8, "left"

    .line 211
    invoke-virtual {v9, v8}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 212
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v9, v5, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v8, 0x30000000

    .line 213
    invoke-virtual {v9, v8}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 214
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_15

    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_15

    .line 215
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v9, v4, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 216
    :cond_15
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    const/high16 v10, 0x8000000

    const/4 v13, 0x0

    invoke-static {v8, v13, v9, v10}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v8

    const v9, 0x7f0801c6

    invoke-virtual {v12, v9, v8}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    goto/16 :goto_c

    :pswitch_b
    move-object/from16 v22, v13

    move-object v5, v14

    const v15, 0x7f0801a5

    const/16 v16, 0x16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object v14, v11

    .line 217
    invoke-virtual/range {v14 .. v19}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    const v8, 0x7f080262

    const/4 v9, 0x0

    .line 218
    invoke-virtual {v11, v8, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v10, 0x7f080122

    const/16 v13, 0x8

    .line 219
    invoke-virtual {v11, v10, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v10, 0x7f0801fc

    .line 220
    invoke-virtual {v11, v10, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 221
    invoke-virtual {v11, v8, v1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 222
    invoke-virtual {v11, v8, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v8, 0x7f080097

    .line 223
    invoke-virtual {v11, v8, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    goto/16 :goto_c

    :pswitch_c
    move-object/from16 v22, v13

    move-object v5, v14

    move-object/from16 v9, v16

    const v13, 0x7f0801c6

    const/4 v14, 0x0

    .line 224
    invoke-virtual {v12, v13, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v13, 0x7f0801a2

    .line 225
    invoke-virtual {v12, v13, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v13, 0x7f080159

    .line 226
    invoke-virtual {v12, v13, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const-string v13, "cta_2_deeplink"

    .line 227
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_16

    const-string v13, "cta_2_deeplink"

    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_16

    const-string v13, "left"

    .line 228
    invoke-virtual {v9, v13}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 229
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9, v5, v13}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v13, 0x30000000

    .line 230
    invoke-virtual {v9, v13}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    const-string v13, "cta_2_deeplink"

    .line 231
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9, v4, v13}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 232
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v13

    const/high16 v14, 0x8000000

    const/4 v15, 0x0

    invoke-static {v13, v15, v9, v14}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v9

    const v13, 0x7f080159

    invoke-virtual {v12, v13, v9}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    goto :goto_b

    .line 233
    :cond_16
    new-instance v9, Landroid/content/Intent;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v13

    const-class v14, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$CustomNotificationBroadcast;

    invoke-direct {v9, v13, v14}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v13, "action"

    const-string v14, "actionName"

    .line 234
    invoke-virtual {v9, v13, v14}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 235
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9, v5, v13}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v13, "left"

    .line 236
    invoke-virtual {v9, v13}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 237
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v13

    const/high16 v14, 0x8000000

    const/4 v15, 0x1

    invoke-static {v13, v15, v9, v14}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v9

    const v13, 0x7f080159

    invoke-virtual {v12, v13, v9}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    :goto_b
    const-string v9, "right"

    .line 238
    invoke-virtual {v8, v9}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 239
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v5, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v9, 0x30000000

    .line 240
    invoke-virtual {v8, v9}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 241
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_17

    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_17

    .line 242
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v4, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 243
    :cond_17
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v9

    const/high16 v10, 0x8000000

    const/4 v13, 0x0

    invoke-static {v9, v13, v8, v10}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v8

    const v9, 0x7f0801c6

    invoke-virtual {v12, v9, v8}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    goto :goto_c

    :pswitch_d
    move-object/from16 v22, v13

    move-object v5, v14

    move-object/from16 v9, v16

    const v8, 0x7f0801c6

    const/4 v13, 0x0

    .line 244
    invoke-virtual {v12, v8, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v8, 0x7f0801a2

    .line 245
    invoke-virtual {v12, v8, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const-string v8, "left"

    .line 246
    invoke-virtual {v9, v8}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 247
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v9, v5, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v8, 0x30000000

    .line 248
    invoke-virtual {v9, v8}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 249
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_18

    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_18

    .line 250
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v9, v4, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 251
    :cond_18
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    const/high16 v10, 0x8000000

    const/4 v13, 0x0

    invoke-static {v8, v13, v9, v10}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v8

    const v9, 0x7f0801c6

    invoke-virtual {v12, v9, v8}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    goto :goto_c

    :pswitch_e
    move-object/from16 v22, v13

    move-object v5, v14

    :goto_c
    const/4 v8, 0x1

    goto/16 :goto_f

    :pswitch_f
    move-object/from16 v22, v13

    move-object v5, v14

    move-object/from16 v9, v16

    const v8, 0x7f080097

    const/4 v13, 0x0

    .line 252
    invoke-virtual {v11, v8, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const-string v8, "button_1_text"

    .line 253
    invoke-virtual {v2, v8}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_19

    const-string v8, "button_1_text"

    invoke-virtual {v2, v8}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_19

    const-string v8, "button_1_text"

    .line 254
    invoke-virtual {v2, v8}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const v13, 0x7f080097

    invoke-virtual {v11, v13, v8}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    :cond_19
    const/16 v8, 0x8

    const v13, 0x7f080262

    .line 255
    invoke-virtual {v11, v13, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v13, 0x7f0801fc

    .line 256
    invoke-virtual {v11, v13, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v8, 0x7f080122

    const/4 v13, 0x0

    .line 257
    invoke-virtual {v11, v8, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const-string v8, "left"

    .line 258
    invoke-virtual {v9, v8}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 259
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v9, v5, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v8, 0x30000000

    .line 260
    invoke-virtual {v9, v8}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 261
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_1a

    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_1a

    .line 262
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v9, v4, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 263
    :cond_1a
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    const/high16 v10, 0x8000000

    const/4 v13, 0x0

    invoke-static {v8, v13, v9, v10}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v8

    const v9, 0x7f080097

    invoke-virtual {v11, v9, v8}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    goto :goto_e

    :pswitch_10
    move-object/from16 v22, v13

    move-object v5, v14

    const-string v8, "DP notification 4 = notification updated"

    .line 264
    invoke-static {v3, v8}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const v15, 0x7f0801a5

    const/16 v16, 0x16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object v14, v11

    .line 265
    invoke-virtual/range {v14 .. v19}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    const v8, 0x7f080262

    const/4 v9, 0x0

    .line 266
    invoke-virtual {v11, v8, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v10, 0x7f080122

    const/16 v13, 0x8

    .line 267
    invoke-virtual {v11, v10, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v10, 0x7f0801fc

    .line 268
    invoke-virtual {v11, v10, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 269
    invoke-virtual {v11, v8, v1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 270
    invoke-virtual {v11, v8, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    goto :goto_e

    :pswitch_11
    move-object/from16 v22, v13

    move-object v5, v14

    const v8, 0x7f0800e3

    const/4 v9, 0x0

    .line 271
    invoke-virtual {v11, v8, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const/4 v8, 0x4

    const v9, 0x7f0801a1

    .line 272
    invoke-virtual {v11, v9, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const v8, 0x7f0801a5

    const/4 v9, 0x4

    .line 273
    invoke-virtual {v11, v8, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    goto :goto_e

    :pswitch_12
    move-object/from16 v22, v13

    move-object v5, v14

    const v8, 0x7f0800e3

    const/4 v9, 0x0

    .line 274
    invoke-virtual {v11, v8, v9}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    goto :goto_e

    :cond_1b
    :goto_d
    move-object/from16 v22, v13

    move-object v5, v14

    :goto_e
    const/4 v8, 0x0

    :goto_f
    const-string v9, "collapsedViewColor"

    .line 275
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_1c

    const-string v9, "collapsedViewColor"

    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_1c

    const-string v9, "collapsedViewColor"

    .line 276
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v9

    const v10, 0x7f080155

    invoke-virtual {v11, v10, v7, v9}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    :cond_1c
    const-string v9, "titleColor"

    .line 277
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_1d

    const-string v9, "titleColor"

    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_1d

    const-string v9, "titleColor"

    .line 278
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v9

    const v10, 0x7f08009f

    invoke-virtual {v11, v10, v9}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v9, "titleColor"

    .line 279
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v9

    invoke-virtual {v12, v10, v9}, Landroid/widget/RemoteViews;->setTextColor(II)V

    goto :goto_10

    :cond_1d
    const v10, 0x7f08009f

    :goto_10
    const-string v9, "subTitleColor"

    .line 280
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_1e

    const-string v9, "subTitleColor"

    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_1e

    const-string v9, "subTitleColor"

    .line 281
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v9

    const v13, 0x7f08009e

    invoke-virtual {v11, v13, v9}, Landroid/widget/RemoteViews;->setTextColor(II)V

    const-string v9, "subTitleColor"

    .line 282
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v9

    invoke-virtual {v12, v13, v9}, Landroid/widget/RemoteViews;->setTextColor(II)V

    goto :goto_11

    :cond_1e
    const v13, 0x7f08009e

    :goto_11
    const-string v9, "titleFontSize"

    .line 283
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_1f

    const-string v9, "titleFontSize"

    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_1f

    const/4 v9, 0x2

    const-string v14, "titleFontSize"

    .line 284
    invoke-virtual {v2, v14}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v14}, Ljava/lang/Float;->valueOf(Ljava/lang/String;)Ljava/lang/Float;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Float;->floatValue()F

    move-result v14

    invoke-virtual {v11, v10, v9, v14}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    const/4 v9, 0x2

    const-string v14, "titleFontSize"

    .line 285
    invoke-virtual {v2, v14}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v14}, Ljava/lang/Float;->valueOf(Ljava/lang/String;)Ljava/lang/Float;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Float;->floatValue()F

    move-result v14

    invoke-virtual {v12, v10, v9, v14}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    :cond_1f
    const-string v9, "subTitleFontSize"

    .line 286
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_20

    const-string v9, "subTitleFontSize"

    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_20

    const/4 v9, 0x2

    const-string v10, "subTitleFontSize"

    .line 287
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Ljava/lang/Float;->valueOf(Ljava/lang/String;)Ljava/lang/Float;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Float;->floatValue()F

    move-result v10

    invoke-virtual {v11, v13, v9, v10}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    const/4 v9, 0x2

    const-string v10, "subTitleFontSize"

    .line 288
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Ljava/lang/Float;->valueOf(Ljava/lang/String;)Ljava/lang/Float;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Float;->floatValue()F

    move-result v10

    invoke-virtual {v12, v13, v9, v10}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    :cond_20
    const-string v9, "expandedViewColor"

    .line 289
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_21

    const-string v9, "expandedViewColor"

    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_21

    const-string v9, "expandedViewColor"

    .line 290
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v9

    const v10, 0x7f0801a1

    invoke-virtual {v12, v10, v7, v9}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 291
    :cond_21
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v7

    move-object/from16 v9, v22

    invoke-virtual {v9, v5, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v5, 0x30000000

    .line 292
    invoke-virtual {v9, v5}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 293
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_22

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_22

    const/high16 v5, 0x30000000

    .line 294
    invoke-virtual {v9, v5}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 295
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v9, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v4, "deeplinkFromNotification"

    const-string v5, "true"

    .line 296
    invoke-virtual {v9, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 297
    :cond_22
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    const/high16 v5, 0x8000000

    const/4 v7, 0x0

    .line 298
    invoke-static {v4, v7, v9, v5}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    const-string v4, "Others"

    const-string v5, "wzrk_cid"

    .line 299
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_23

    const-string v5, "wzrk_cid"

    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_23

    const-string v4, "wzrk_cid"

    .line 300
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    :cond_23
    const-string v5, "af"

    .line 301
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_24

    const-string v5, "af"

    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_24

    const-string v5, "af"

    const-string v7, "af"

    .line 302
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v9, v5, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 303
    :cond_24
    new-instance v5, Landroidx/core/app/i$e;

    .line 304
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v7

    invoke-direct {v5, v7, v4}, Landroidx/core/app/i$e;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const v4, 0x7f0700c0

    .line 305
    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->N(I)Landroidx/core/app/i$e;

    move-object/from16 v4, v23

    .line 306
    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->r(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    move-object/from16 v10, v21

    .line 307
    invoke-virtual {v5, v10}, Landroidx/core/app/i$e;->q(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    .line 308
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const v7, 0x7f070099

    invoke-static {v4, v7}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object v4

    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->C(Landroid/graphics/Bitmap;)Landroidx/core/app/i$e;

    const/4 v4, 0x1

    .line 309
    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->i(Z)Landroidx/core/app/i$e;

    .line 310
    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->X(I)Landroidx/core/app/i$e;

    .line 311
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    const/high16 v7, 0x8000000

    const/4 v10, 0x0

    invoke-static {v4, v10, v9, v7}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v4

    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->p(Landroid/app/PendingIntent;)Landroidx/core/app/i$e;

    const-string v4, "Default"

    move-object/from16 v13, v20

    .line 312
    invoke-virtual {v13, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_25

    const-string v4, "??? noti = came inside default"

    .line 313
    invoke-static {v3, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 314
    invoke-virtual {v5, v11}, Landroidx/core/app/i$e;->t(Landroid/widget/RemoteViews;)Landroidx/core/app/i$e;

    goto :goto_12

    :cond_25
    const-string v4, "??? noti = came inside else default"

    .line 315
    invoke-static {v3, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :goto_12
    const-string v4, "priority"

    .line 316
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2b

    const-string v4, "priority"

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2b

    const-string v4, "priority"

    .line 317
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v7, -0x1

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v9

    sparse-switch v9, :sswitch_data_2

    goto :goto_13

    :sswitch_13
    const-string v9, "default"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_26

    const/4 v4, 0x4

    goto :goto_14

    :sswitch_14
    const-string v9, "high"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_26

    const/4 v4, 0x2

    goto :goto_14

    :sswitch_15
    const-string v9, "min"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_26

    const/4 v4, 0x0

    goto :goto_14

    :sswitch_16
    const-string v9, "max"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_26

    const/4 v4, 0x3

    goto :goto_14

    :sswitch_17
    const-string v9, "low"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_26

    const/4 v4, 0x1

    goto :goto_14

    :cond_26
    :goto_13
    const/4 v4, -0x1

    :goto_14
    if-eqz v4, :cond_2a

    const/4 v7, 0x1

    if-eq v4, v7, :cond_29

    const/4 v7, 0x2

    if-eq v4, v7, :cond_28

    const/4 v7, 0x3

    if-eq v4, v7, :cond_27

    const/4 v4, 0x0

    .line 318
    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->I(I)Landroidx/core/app/i$e;

    goto :goto_15

    :cond_27
    const/4 v4, 0x2

    .line 319
    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->I(I)Landroidx/core/app/i$e;

    goto :goto_15

    :cond_28
    const/4 v4, 0x1

    .line 320
    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->I(I)Landroidx/core/app/i$e;

    goto :goto_15

    :cond_29
    const/4 v4, -0x1

    .line 321
    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->I(I)Landroidx/core/app/i$e;

    goto :goto_15

    :cond_2a
    const/4 v4, -0x2

    .line 322
    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->I(I)Landroidx/core/app/i$e;

    :cond_2b
    :goto_15
    const-string v4, "enableExpandedView"

    .line 323
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2c

    const-string v4, "enableExpandedView"

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v7, "true"

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2c

    const/4 v15, 0x1

    goto :goto_16

    :cond_2c
    move v15, v8

    :goto_16
    if-eqz v1, :cond_2d

    const/4 v4, 0x1

    if-eq v15, v4, :cond_2d

    const-string v4, "Default"

    .line 324
    invoke-virtual {v13, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2d

    .line 325
    new-instance v4, Landroidx/core/app/i$b;

    invoke-direct {v4}, Landroidx/core/app/i$b;-><init>()V

    invoke-virtual {v4, v1}, Landroidx/core/app/i$b;->i(Landroid/graphics/Bitmap;)Landroidx/core/app/i$b;

    invoke-virtual {v5, v4}, Landroidx/core/app/i$e;->R(Landroidx/core/app/i$h;)Landroidx/core/app/i$e;

    :cond_2d
    const-string v1, "keepSticky"

    .line 326
    invoke-virtual {v2, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2e

    const-string v1, "keepSticky"

    invoke-virtual {v2, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v4, "true"

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2e

    const/4 v1, 0x1

    .line 327
    invoke-virtual {v5, v1}, Landroidx/core/app/i$e;->G(Z)Landroidx/core/app/i$e;

    :cond_2e
    const/4 v1, 0x1

    if-ne v15, v1, :cond_2f

    const-string v1, "Default"

    .line 328
    invoke-virtual {v13, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2f

    .line 329
    invoke-virtual {v5, v12}, Landroidx/core/app/i$e;->s(Landroid/widget/RemoteViews;)Landroidx/core/app/i$e;

    .line 330
    :cond_2f
    invoke-virtual {v5}, Landroidx/core/app/i$e;->d()Landroid/app/Notification;

    move-result-object v1

    .line 331
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    const-string v5, "notification"

    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/app/NotificationManager;

    .line 332
    invoke-virtual {v4, v6, v1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 333
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lcom/gameskraft/rummyculture/utils/AppUtil;->getClevertapInstancefromContext(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, v2}, Lcom/clevertap/android/sdk/CleverTapAPI;->G0(Landroid/content/Context;Landroid/os/Bundle;)V

    .line 334
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lcom/gameskraft/rummyculture/utils/AppUtil;->getClevertapInstancefromContext(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v1

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/CleverTapAPI;->U0(Landroid/os/Bundle;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_17

    :catch_0
    move-exception v0

    move-object v1, v0

    .line 335
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "DP notification crash = "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 336
    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, v2}, Lcom/clevertap/android/sdk/CleverTapAPI;->l(Landroid/content/Context;Landroid/os/Bundle;)V

    :goto_17
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x78c1f02d -> :sswitch_8
        -0x74937c97 -> :sswitch_7
        -0xc12281d -> :sswitch_6
        0x3c6993c -> :sswitch_5
        0x4892a3c -> :sswitch_4
        0x1422d961 -> :sswitch_3
        0x32371491 -> :sswitch_2
        0x335d50bb -> :sswitch_1
        0x503d6637 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x73945347 -> :sswitch_12
        -0x2f2f3c71 -> :sswitch_11
        -0x2f2124f0 -> :sswitch_10
        -0x248154fb -> :sswitch_f
        -0x199e7876 -> :sswitch_e
        0x1396304c -> :sswitch_d
        0x4d501dc3 -> :sswitch_c
        0x4d5e3544 -> :sswitch_b
        0x6b981fff -> :sswitch_a
        0x6dacb1f0 -> :sswitch_9
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        0x1a354 -> :sswitch_17
        0x1a564 -> :sswitch_16
        0x1a652 -> :sswitch_15
        0x30dda2 -> :sswitch_14
        0x5c13d641 -> :sswitch_13
    .end sparse-switch
.end method
