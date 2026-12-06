.class Lcom/clevertap/android/sdk/pushnotification/k$d;
.super Ljava/lang/Object;
.source "PushProviders.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/pushnotification/k;->c0(Landroid/content/Context;I)V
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
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Lcom/clevertap/android/sdk/pushnotification/k;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/pushnotification/k;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/k$d;->b:Lcom/clevertap/android/sdk/pushnotification/k;

    iput-object p2, p0, Lcom/clevertap/android/sdk/pushnotification/k$d;->a:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$d;->b:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v0}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    const-string v1, "Creating job"

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/d0;->r(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$d;->b:Lcom/clevertap/android/sdk/pushnotification/k;

    iget-object v1, p0, Lcom/clevertap/android/sdk/pushnotification/k$d;->a:Landroid/content/Context;

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/pushnotification/k;->n(Lcom/clevertap/android/sdk/pushnotification/k;Landroid/content/Context;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$d;->b:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v0}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    const-string v1, "Resetting alarm"

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/d0;->r(Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$d;->b:Lcom/clevertap/android/sdk/pushnotification/k;

    iget-object v1, p0, Lcom/clevertap/android/sdk/pushnotification/k$d;->a:Landroid/content/Context;

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/pushnotification/k;->o(Lcom/clevertap/android/sdk/pushnotification/k;Landroid/content/Context;)V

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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/pushnotification/k$d;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
