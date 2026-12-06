.class Lcom/clevertap/android/sdk/pushnotification/k$f;
.super Ljava/lang/Object;
.source "PushProviders.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/pushnotification/k;->I()V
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
.field final synthetic a:Lcom/clevertap/android/sdk/pushnotification/k;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/pushnotification/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/k$f;->a:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x15

    if-lt v0, v1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$f;->a:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v0}, Lcom/clevertap/android/sdk/pushnotification/k;->m(Lcom/clevertap/android/sdk/pushnotification/k;)Landroid/content/Context;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/pushnotification/k;->n(Lcom/clevertap/android/sdk/pushnotification/k;Landroid/content/Context;)V

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$f;->a:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v0}, Lcom/clevertap/android/sdk/pushnotification/k;->m(Lcom/clevertap/android/sdk/pushnotification/k;)Landroid/content/Context;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/pushnotification/k;->g(Lcom/clevertap/android/sdk/pushnotification/k;Landroid/content/Context;)V

    :goto_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/pushnotification/k$f;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
