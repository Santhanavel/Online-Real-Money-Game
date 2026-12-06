.class Lcom/clevertap/react/CleverTapApplication$a$a;
.super Ljava/lang/Object;
.source "CleverTapApplication.java"

# interfaces
.implements Lcom/facebook/react/k$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/react/CleverTapApplication$a;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/k;

.field final synthetic b:Lcom/clevertap/react/CleverTapApplication$a;


# direct methods
.method constructor <init>(Lcom/clevertap/react/CleverTapApplication$a;Lcom/facebook/react/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/react/CleverTapApplication$a$a;->b:Lcom/clevertap/react/CleverTapApplication$a;

    iput-object p2, p0, Lcom/clevertap/react/CleverTapApplication$a$a;->a:Lcom/facebook/react/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onReactContextInitialized(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/react/CleverTapApplication$a$a;->b:Lcom/clevertap/react/CleverTapApplication$a;

    iget-object v1, v0, Lcom/clevertap/react/CleverTapApplication$a;->b:Lcom/clevertap/react/CleverTapApplication;

    iget-object v0, v0, Lcom/clevertap/react/CleverTapApplication$a;->a:Ljava/util/HashMap;

    invoke-static {v0}, Lcom/clevertap/react/b;->a(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "CleverTapPushNotificationClicked"

    invoke-static {v1, v2, v0, p1}, Lcom/clevertap/react/CleverTapApplication;->a(Lcom/clevertap/react/CleverTapApplication;Ljava/lang/String;Ljava/lang/Object;Lcom/facebook/react/bridge/ReactContext;)V

    .line 2
    iget-object p1, p0, Lcom/clevertap/react/CleverTapApplication$a$a;->a:Lcom/facebook/react/k;

    invoke-virtual {p1, p0}, Lcom/facebook/react/k;->b0(Lcom/facebook/react/k$l;)V

    return-void
.end method
