.class public final Lcom/reactnativehmssdk/HmsScreenshareActivity;
.super Landroidx/activity/ComponentActivity;
.source "HmsScreenshareActivity.kt"


# instance fields
.field private a:Landroidx/activity/result/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/c<",
            "Landroid/content/Intent;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    .line 2
    new-instance v0, Landroidx/activity/result/f/c;

    invoke-direct {v0}, Landroidx/activity/result/f/c;-><init>()V

    new-instance v1, Lcom/reactnativehmssdk/c;

    invoke-direct {v1, p0}, Lcom/reactnativehmssdk/c;-><init>(Lcom/reactnativehmssdk/HmsScreenshareActivity;)V

    invoke-virtual {p0, v0, v1}, Landroidx/activity/ComponentActivity;->registerForActivityResult(Landroidx/activity/result/f/a;Landroidx/activity/result/b;)Landroidx/activity/result/c;

    move-result-object v0

    const-string v1, "this.registerForActivity\u2026inish()\n        }\n      }"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/reactnativehmssdk/HmsScreenshareActivity;->a:Landroidx/activity/result/c;

    return-void
.end method

.method public static synthetic h(Lcom/reactnativehmssdk/HmsScreenshareActivity;Landroidx/activity/result/a;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/reactnativehmssdk/HmsScreenshareActivity;->i(Lcom/reactnativehmssdk/HmsScreenshareActivity;Landroidx/activity/result/a;)V

    return-void
.end method

.method private static final i(Lcom/reactnativehmssdk/HmsScreenshareActivity;Landroidx/activity/result/a;)V
    .locals 12

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Landroidx/activity/result/a;->b()I

    move-result v0

    const-string v1, "id"

    const/4 v2, -0x1

    if-ne v0, v2, :cond_2

    .line 2
    invoke-virtual {p1}, Landroidx/activity/result/a;->a()Landroid/content/Intent;

    move-result-object v5

    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 4
    sget-object v0, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    invoke-virtual {v0}, Lcom/reactnativehmssdk/HMSManager$a;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/reactnativehmssdk/f;

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    invoke-virtual {v0}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v3

    if-nez v3, :cond_1

    goto :goto_2

    .line 5
    :cond_1
    new-instance v4, Lcom/reactnativehmssdk/HmsScreenshareActivity$a;

    invoke-direct {v4, p0, p1}, Lcom/reactnativehmssdk/HmsScreenshareActivity$a;-><init>(Lcom/reactnativehmssdk/HmsScreenshareActivity;Ljava/lang/String;)V

    const/4 v6, 0x0

    const/4 v7, 0x4

    const/4 v8, 0x0

    .line 6
    invoke-static/range {v3 .. v8}, Llive/hms/video/e/h;->A(Llive/hms/video/e/h;Llive/hms/video/e/d;Landroid/content/Intent;Landroid/app/Notification;ILjava/lang/Object;)V

    goto :goto_2

    .line 7
    :cond_2
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 8
    new-instance v11, Llive/hms/video/error/HMSException;

    const/16 v1, 0x67

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v9, 0xe0

    const/4 v10, 0x0

    const-string v2, "RESULT_CANCELED"

    const-string v3, "RESULT_CANCELED"

    const-string v4, "RESULT_CANCELED"

    const-string v5, "RESULT_CANCELED"

    move-object v0, v11

    invoke-direct/range {v0 .. v10}, Llive/hms/video/error/HMSException;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/HashMap;ILkotlin/u/d/g;)V

    .line 9
    sget-object v0, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    invoke-virtual {v0}, Lcom/reactnativehmssdk/HMSManager$a;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/reactnativehmssdk/f;

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v0}, Lcom/reactnativehmssdk/f;->t()Lcom/facebook/react/bridge/Promise;

    move-result-object v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    invoke-interface {v0, v11}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    .line 10
    :goto_0
    sget-object v0, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    invoke-virtual {v0}, Lcom/reactnativehmssdk/HMSManager$a;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/reactnativehmssdk/f;

    if-nez p1, :cond_5

    goto :goto_1

    :cond_5
    invoke-virtual {p1, v11}, Lcom/reactnativehmssdk/f;->l(Llive/hms/video/error/HMSException;)V

    .line 11
    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    :goto_2
    return-void
.end method

.method private final j()V
    .locals 13

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "id"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    invoke-virtual {v1}, Lcom/reactnativehmssdk/HMSManager$a;->a()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/reactnativehmssdk/f;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Llive/hms/video/e/h;->p()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    :goto_0
    if-eqz v2, :cond_3

    .line 3
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_3

    :try_start_0
    const-string v0, "media_projection"

    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_2

    check-cast v0, Landroid/media/projection/MediaProjectionManager;

    .line 5
    iget-object v1, p0, Lcom/reactnativehmssdk/HmsScreenshareActivity;->a:Landroidx/activity/result/c;

    invoke-virtual {v0}, Landroid/media/projection/MediaProjectionManager;->createScreenCaptureIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroidx/activity/result/c;->a(Ljava/lang/Object;)V

    goto :goto_2

    .line 6
    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception v0

    .line 7
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    goto :goto_2

    .line 8
    :cond_3
    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    invoke-virtual {v1}, Lcom/reactnativehmssdk/HMSManager$a;->a()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/reactnativehmssdk/f;

    if-nez v0, :cond_4

    goto :goto_1

    .line 9
    :cond_4
    new-instance v12, Llive/hms/video/error/HMSException;

    const/16 v2, 0x67

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0xe0

    const/4 v11, 0x0

    const-string v3, "SCREENSHARE_IS_ALREADY_RUNNING"

    const-string v4, "SCREENSHARE_IS_ALREADY_RUNNING"

    const-string v5, "SCREENSHARE_IS_ALREADY_RUNNING"

    const-string v6, "SCREENSHARE_IS_ALREADY_RUNNING"

    move-object v1, v12

    invoke-direct/range {v1 .. v11}, Llive/hms/video/error/HMSException;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/HashMap;ILkotlin/u/d/g;)V

    .line 10
    invoke-virtual {v0, v12}, Lcom/reactnativehmssdk/f;->l(Llive/hms/video/error/HMSException;)V

    .line 11
    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    :goto_2
    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    invoke-direct {p0}, Lcom/reactnativehmssdk/HmsScreenshareActivity;->j()V

    return-void
.end method
