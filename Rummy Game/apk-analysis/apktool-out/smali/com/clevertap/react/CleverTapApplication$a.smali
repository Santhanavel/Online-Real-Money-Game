.class Lcom/clevertap/react/CleverTapApplication$a;
.super Ljava/lang/Object;
.source "CleverTapApplication.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/react/CleverTapApplication;->onNotificationClickedPayloadReceived(Ljava/util/HashMap;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/util/HashMap;

.field final synthetic b:Lcom/clevertap/react/CleverTapApplication;


# direct methods
.method constructor <init>(Lcom/clevertap/react/CleverTapApplication;Ljava/util/HashMap;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/react/CleverTapApplication$a;->b:Lcom/clevertap/react/CleverTapApplication;

    iput-object p2, p0, Lcom/clevertap/react/CleverTapApplication$a;->a:Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/react/CleverTapApplication$a;->b:Lcom/clevertap/react/CleverTapApplication;

    invoke-virtual {v0}, Landroid/app/Application;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/i;

    .line 2
    invoke-interface {v0}, Lcom/facebook/react/i;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/facebook/react/k;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 4
    iget-object v0, p0, Lcom/clevertap/react/CleverTapApplication$a;->b:Lcom/clevertap/react/CleverTapApplication;

    iget-object v2, p0, Lcom/clevertap/react/CleverTapApplication$a;->a:Ljava/util/HashMap;

    invoke-static {v2}, Lcom/clevertap/react/b;->a(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "CleverTapPushNotificationClicked"

    invoke-static {v0, v3, v2, v1}, Lcom/clevertap/react/CleverTapApplication;->a(Lcom/clevertap/react/CleverTapApplication;Ljava/lang/String;Ljava/lang/Object;Lcom/facebook/react/bridge/ReactContext;)V

    goto :goto_0

    .line 5
    :cond_0
    new-instance v1, Lcom/clevertap/react/CleverTapApplication$a$a;

    invoke-direct {v1, p0, v0}, Lcom/clevertap/react/CleverTapApplication$a$a;-><init>(Lcom/clevertap/react/CleverTapApplication$a;Lcom/facebook/react/k;)V

    .line 6
    invoke-virtual {v0, v1}, Lcom/facebook/react/k;->m(Lcom/facebook/react/k$l;)V

    .line 7
    invoke-virtual {v0}, Lcom/facebook/react/k;->C()Z

    move-result v1

    if-nez v1, :cond_1

    .line 8
    invoke-virtual {v0}, Lcom/facebook/react/k;->t()V

    :cond_1
    :goto_0
    return-void
.end method
