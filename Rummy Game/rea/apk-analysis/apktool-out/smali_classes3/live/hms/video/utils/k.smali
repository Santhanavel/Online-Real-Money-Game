.class public final Llive/hms/video/utils/k;
.super Ljava/lang/Object;
.source "HMSPermissionsChecker.kt"


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Llive/hms/video/utils/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x2

    new-array v0, v0, [Llive/hms/video/utils/e;

    .line 2
    new-instance v1, Llive/hms/video/utils/e;

    .line 3
    sget-object v2, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 4
    sget-object v3, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    const-string v4, "microphone"

    const-string v5, "RECORD_AUDIO permission not received."

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v9, 0x30

    const/4 v10, 0x0

    .line 5
    invoke-static/range {v2 .. v10}, Llive/hms/video/error/ErrorFactory$c;->b(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v2

    const-string v3, "android.permission.RECORD_AUDIO"

    .line 6
    invoke-direct {v1, v3, v2}, Llive/hms/video/utils/e;-><init>(Ljava/lang/String;Llive/hms/video/error/HMSException;)V

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 7
    new-instance v1, Llive/hms/video/utils/e;

    .line 8
    sget-object v2, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 9
    sget-object v3, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    const-string v4, "camera"

    const-string v5, "CAMERA permission not received."

    .line 10
    invoke-static/range {v2 .. v10}, Llive/hms/video/error/ErrorFactory$c;->b(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v2

    const-string v3, "android.permission.CAMERA"

    .line 11
    invoke-direct {v1, v3, v2}, Llive/hms/video/utils/e;-><init>(Ljava/lang/String;Llive/hms/video/error/HMSException;)V

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 12
    invoke-static {v0}, Lkotlin/collections/m;->k([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Llive/hms/video/utils/k;->a:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "permission"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/utils/k;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Llive/hms/video/utils/e;

    invoke-virtual {v2}, Llive/hms/video/utils/e;->b()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, p2}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    check-cast v1, Llive/hms/video/utils/e;

    .line 2
    invoke-virtual {v1}, Llive/hms/video/utils/e;->b()Ljava/lang/String;

    move-result-object p2

    .line 3
    invoke-static {p1, p2}, Landroidx/core/content/d;->b(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_2

    return-void

    .line 4
    :cond_2
    invoke-virtual {v1}, Llive/hms/video/utils/e;->a()Llive/hms/video/error/HMSException;

    move-result-object p1

    throw p1
.end method
