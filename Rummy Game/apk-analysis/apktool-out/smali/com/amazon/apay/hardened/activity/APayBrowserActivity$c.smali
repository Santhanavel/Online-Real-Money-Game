.class public final Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;
.super Lcom/amazon/identity/auth/device/api/authorization/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/amazon/apay/hardened/activity/APayBrowserActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final synthetic b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;


# direct methods
.method public constructor <init>(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    invoke-direct {p0}, Lcom/amazon/identity/auth/device/api/authorization/b;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p0, p1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public c(Lcom/amazon/identity/auth/device/AuthError;)V
    .locals 4

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "LWAAuthorizeListener:onError invoked"

    .line 1
    invoke-static {p1, v1, v0}, Ltimber/log/Timber;->e(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "AuthError"

    .line 2
    invoke-static {v0}, Lc1/b;->a(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    sget-object v1, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->AUTH_ERROR:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v3, "START_BROWSING_ERROR"

    invoke-static {v0, v1, v3, v2, p1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->m(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method

.method public bridge synthetic f(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;

    invoke-virtual {p0, p1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;->j(Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;)V

    return-void
.end method

.method public j(Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;)V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    invoke-virtual {p1}, Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const-string v1, "LWAAuthorizeListener: onCancel called %s"

    invoke-static {v1, v0}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "AuthCancelled"

    .line 2
    invoke-static {v0}, Lc1/b;->a(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;->a()Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation$Cause;

    move-result-object p1

    sget-object v0, Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation$Cause;->FAILED_AUTHENTICATION:Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation$Cause;

    if-ne p1, v0, :cond_0

    .line 4
    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 5
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    sget-object v1, Lcom/amazon/apay/hardened/external/model/APayAuthResponse$Status;->DENIED:Lcom/amazon/apay/hardened/external/model/APayAuthResponse$Status;

    const-string v2, "AUTH_STATUS"

    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 7
    invoke-virtual {p1, v0}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 8
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    const/4 v1, -0x1

    invoke-static {v0, p1, v1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->l(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;Landroid/content/Intent;I)V

    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    const-string v0, "OPERATION_CANCELLED"

    invoke-static {p1, v0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->n(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public k(Lcom/amazon/identity/auth/device/api/authorization/c;)V
    .locals 4

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const-string v1, "LWAAuthorizeListener:onSuccess invoked: %s"

    .line 1
    invoke-static {v1, v0}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "AuthSuccess"

    .line 2
    invoke-static {v0}, Lc1/b;->a(Ljava/lang/String;)V

    .line 3
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 4
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 5
    sget-object v2, Lcom/amazon/apay/hardened/external/model/APayAuthResponse$Status;->GRANTED:Lcom/amazon/apay/hardened/external/model/APayAuthResponse$Status;

    const-string v3, "AUTH_STATUS"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 6
    invoke-virtual {p1}, Lcom/amazon/identity/auth/device/api/authorization/c;->a()Ljava/lang/String;

    move-result-object v2

    const-string v3, "authCode"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 7
    invoke-virtual {p1}, Lcom/amazon/identity/auth/device/api/authorization/c;->b()Ljava/lang/String;

    move-result-object v2

    const-string v3, "lwaClientId"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 8
    invoke-virtual {p1}, Lcom/amazon/identity/auth/device/api/authorization/c;->c()Ljava/lang/String;

    move-result-object p1

    const-string v2, "redirectUri"

    invoke-virtual {v1, v2, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 11
    iget-object p1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    const/4 v1, -0x1

    invoke-static {p1, v0, v1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->l(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;Landroid/content/Intent;I)V

    .line 12
    iget-object p1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/amazon/identity/auth/device/api/authorization/c;

    invoke-virtual {p0, p1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;->k(Lcom/amazon/identity/auth/device/api/authorization/c;)V

    return-void
.end method
