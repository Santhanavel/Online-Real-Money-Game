.class Lcom/clevertap/android/sdk/CleverTapAPI$c;
.super Ljava/lang/Object;
.source "CleverTapAPI.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/CleverTapAPI;->a(Lcom/clevertap/android/sdk/inbox/CTInboxActivity;Lcom/clevertap/android/sdk/inbox/i;Landroid/os/Bundle;)V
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
.field final synthetic a:Lcom/clevertap/android/sdk/inbox/i;

.field final synthetic b:Landroid/os/Bundle;

.field final synthetic c:Lcom/clevertap/android/sdk/CleverTapAPI;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/CleverTapAPI;Lcom/clevertap/android/sdk/inbox/i;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/CleverTapAPI$c;->c:Lcom/clevertap/android/sdk/CleverTapAPI;

    iput-object p2, p0, Lcom/clevertap/android/sdk/CleverTapAPI$c;->a:Lcom/clevertap/android/sdk/inbox/i;

    iput-object p3, p0, Lcom/clevertap/android/sdk/CleverTapAPI$c;->b:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI$c;->c:Lcom/clevertap/android/sdk/CleverTapAPI;

    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI$c;->a:Lcom/clevertap/android/sdk/inbox/i;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inbox/i;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->c0(Ljava/lang/String;)Lcom/clevertap/android/sdk/inbox/i;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/inbox/i;->k()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI$c;->c:Lcom/clevertap/android/sdk/CleverTapAPI;

    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI$c;->a:Lcom/clevertap/android/sdk/inbox/i;

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->x0(Lcom/clevertap/android/sdk/inbox/i;)V

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI$c;->c:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-static {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->d(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->b()Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v0

    const/4 v1, 0x0

    iget-object v2, p0, Lcom/clevertap/android/sdk/CleverTapAPI$c;->a:Lcom/clevertap/android/sdk/inbox/i;

    iget-object v3, p0, Lcom/clevertap/android/sdk/CleverTapAPI$c;->b:Landroid/os/Bundle;

    invoke-virtual {v0, v1, v2, v3}, Lcom/clevertap/android/sdk/AnalyticsManager;->L(ZLcom/clevertap/android/sdk/inbox/i;Landroid/os/Bundle;)V

    :cond_0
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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI$c;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
