.class public final Lcom/reactnativehmssdk/HmsScreenshareActivity$a;
.super Ljava/lang/Object;
.source "HmsScreenshareActivity.kt"

# interfaces
.implements Llive/hms/video/e/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/reactnativehmssdk/HmsScreenshareActivity;->i(Lcom/reactnativehmssdk/HmsScreenshareActivity;Landroidx/activity/result/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/reactnativehmssdk/HmsScreenshareActivity;

.field final synthetic b:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/reactnativehmssdk/HmsScreenshareActivity;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/reactnativehmssdk/HmsScreenshareActivity$a;->a:Lcom/reactnativehmssdk/HmsScreenshareActivity;

    iput-object p2, p0, Lcom/reactnativehmssdk/HmsScreenshareActivity$a;->b:Ljava/lang/String;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public f(Llive/hms/video/error/HMSException;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/HmsScreenshareActivity$a;->a:Lcom/reactnativehmssdk/HmsScreenshareActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 2
    sget-object v0, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    invoke-virtual {v0}, Lcom/reactnativehmssdk/HMSManager$a;->a()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/reactnativehmssdk/HmsScreenshareActivity$a;->b:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/reactnativehmssdk/f;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/reactnativehmssdk/f;->t()Lcom/facebook/react/bridge/Promise;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    .line 3
    :goto_0
    sget-object v0, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    invoke-virtual {v0}, Lcom/reactnativehmssdk/HMSManager$a;->a()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/reactnativehmssdk/HmsScreenshareActivity$a;->b:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/reactnativehmssdk/f;

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->l(Llive/hms/video/error/HMSException;)V

    :goto_1
    return-void
.end method

.method public onSuccess()V
    .locals 4

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    invoke-virtual {v0}, Lcom/reactnativehmssdk/HMSManager$a;->a()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/reactnativehmssdk/HmsScreenshareActivity$a;->b:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/reactnativehmssdk/f;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Lcom/reactnativehmssdk/f;->t()Lcom/facebook/react/bridge/Promise;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    .line 2
    :cond_1
    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    invoke-virtual {v1}, Lcom/reactnativehmssdk/HMSManager$a;->a()Ljava/util/Map;

    move-result-object v1

    iget-object v2, p0, Lcom/reactnativehmssdk/HmsScreenshareActivity$a;->b:Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/reactnativehmssdk/f;

    const/4 v2, 0x0

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v3, 0x1

    invoke-static {v1, v2, v3, v2}, Lcom/reactnativehmssdk/f;->n(Lcom/reactnativehmssdk/f;Llive/hms/video/sdk/models/i;ILjava/lang/Object;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v2

    .line 3
    :goto_0
    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 4
    :goto_1
    iget-object v0, p0, Lcom/reactnativehmssdk/HmsScreenshareActivity$a;->a:Lcom/reactnativehmssdk/HmsScreenshareActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    return-void
.end method
