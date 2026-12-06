.class Lcom/clevertap/android/sdk/pushnotification/k$b;
.super Ljava/lang/Object;
.source "PushProviders.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/pushnotification/k;->s(Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

.field final synthetic c:Lcom/clevertap/android/sdk/pushnotification/k;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/pushnotification/k;Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->c:Lcom/clevertap/android/sdk/pushnotification/k;

    iput-object p2, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->a:Ljava/lang/String;

    iput-object p3, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->b:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->c:Lcom/clevertap/android/sdk/pushnotification/k;

    iget-object v1, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->a:Ljava/lang/String;

    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->b:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    invoke-static {v0, v1, v2}, Lcom/clevertap/android/sdk/pushnotification/k;->l(Lcom/clevertap/android/sdk/pushnotification/k;Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return-object v1

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->b:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->getTokenPrefKey()Ljava/lang/String;

    move-result-object v0

    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    return-object v1

    .line 4
    :cond_1
    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->c:Lcom/clevertap/android/sdk/pushnotification/k;

    .line 5
    invoke-static {v2}, Lcom/clevertap/android/sdk/pushnotification/k;->m(Lcom/clevertap/android/sdk/pushnotification/k;)Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->c:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v3}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v3

    invoke-static {v3, v0}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->a:Ljava/lang/String;

    invoke-static {v2, v0, v3}, Lcom/clevertap/android/sdk/g0;->r(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->c:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v0}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->b:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, "Cached New Token successfully "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$b;->a:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "PushProvider"

    invoke-virtual {v0, v3, v2}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/pushnotification/k$b;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
