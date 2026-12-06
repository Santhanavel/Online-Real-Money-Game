.class public Lcom/amazon/apay/hardened/activity/APayBrowserActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "SourceFile"

# interfaces
.implements Lp1/c/a/c/d/a$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;
    }
.end annotation


# instance fields
.field public a:Lw1/a;

.field public b:Lcom/amazon/identity/auth/device/a/b/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    return-void
.end method

.method public static synthetic k(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->r()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    sget v0, Lcom/amazon/apay/hardened/R$id;->loading_text:I

    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    const-string v0, "Canceling your Amazon Pay authorization"

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0

    .line 3
    :cond_0
    sget v0, Lcom/amazon/apay/hardened/R$id;->loading_text:I

    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    const-string v0, "Canceling your Amazon Pay transaction"

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_0
    return-void
.end method

.method public static synthetic l(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;Landroid/content/Intent;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->i(Landroid/content/Intent;I)V

    return-void
.end method

.method public static synthetic m(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->o(Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic n(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic q(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->r()Z

    move-result p0

    return p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;

    invoke-direct {v0, p0, p1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;-><init>(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public c()V
    .locals 0

    return-void
.end method

.method public f(ILandroid/content/Intent;)V
    .locals 0

    return-void
.end method

.method public h()V
    .locals 3

    const/4 v0, 0x0

    new-array v1, v0, [Ljava/lang/Object;

    const-string v2, "ApayBrowserActivity:initAuthorize invoked"

    .line 1
    invoke-static {v2, v1}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v1, "AuthInitialize"

    .line 2
    invoke-static {v1}, Lc1/b;->a(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v1

    sget-object v2, Lcom/amazon/apay/hardened/a/b;->a:Landroidx/browser/customtabs/a;

    invoke-static {p0, v1, v2}, Lcom/amazon/identity/auth/device/a/b/a;->f(Landroidx/fragment/app/FragmentActivity;Landroid/content/Intent;Landroidx/browser/customtabs/a;)Lcom/amazon/identity/auth/device/a/b/a;

    move-result-object v1

    iput-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->b:Lcom/amazon/identity/auth/device/a/b/a;

    .line 4
    new-instance v2, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;

    invoke-direct {v2, p0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$c;-><init>(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;)V

    invoke-virtual {v1, v2}, Lcom/amazon/identity/auth/device/a/b/a;->o(Lcom/amazon/identity/auth/device/b/b;)V

    .line 5
    new-instance v1, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;

    iget-object v2, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->b:Lcom/amazon/identity/auth/device/a/b/a;

    invoke-direct {v1, v2}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;-><init>(Lcom/amazon/identity/auth/device/a/b/a;)V

    .line 6
    sget-object v2, Lb/a;->b:[Lcom/amazon/identity/auth/device/api/authorization/d;

    .line 7
    invoke-virtual {v1, v2}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;->a([Lcom/amazon/identity/auth/device/api/authorization/d;)Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;

    .line 8
    invoke-virtual {v1, v0}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;->d(Z)Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;

    sget-object v0, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$GrantType;->AUTHORIZATION_CODE:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$GrantType;

    .line 9
    invoke-virtual {v1, v0}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;->c(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$GrantType;)Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;

    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    .line 10
    invoke-virtual {v0}, Lw1/a;->k()Ljava/lang/String;

    move-result-object v0

    const-string v2, "S256"

    invoke-virtual {v1, v0, v2}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;->e(Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;

    .line 11
    invoke-virtual {v1}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;->b()Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    move-result-object v0

    .line 12
    sget-object v1, Lb/a;->a:Lcom/amazon/identity/auth/device/api/authorization/Region;

    invoke-static {p0, v1}, Lcom/amazon/identity/auth/device/api/authorization/a;->d(Landroid/content/Context;Lcom/amazon/identity/auth/device/api/authorization/Region;)V

    .line 13
    invoke-static {v0}, Lcom/amazon/identity/auth/device/api/authorization/a;->a(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;)V

    return-void
.end method

.method public final i(Landroid/content/Intent;I)V
    .locals 5

    const/4 v0, 0x1

    new-array v1, v0, [Ljava/lang/Object;

    .line 1
    invoke-virtual {p1}, Landroid/content/Intent;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const-string v2, "ApayBrowserActivity:handleOperationComplete invoked with data : %s"

    invoke-static {v2, v1}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v1}, Lw1/a;->o()Landroid/app/PendingIntent;

    move-result-object v1

    if-nez p2, :cond_1

    .line 3
    iget-object v2, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v2}, Lw1/a;->f()Landroid/app/PendingIntent;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 4
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v1}, Lw1/a;->f()Landroid/app/PendingIntent;

    move-result-object v1

    :cond_0
    const-string v2, "OperationCancelled"

    .line 5
    invoke-static {v2}, Lc1/b;->a(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    const-string v2, "OperationCompleted"

    .line 6
    invoke-static {v2}, Lc1/b;->a(Ljava/lang/String;)V

    :goto_0
    if-eqz v1, :cond_2

    const-string v2, "Sending data through PendingIntent: %s"

    :try_start_0
    new-array v0, v0, [Ljava/lang/Object;

    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v0, v3

    invoke-static {v2, v0}, Ltimber/log/Timber;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 8
    invoke-virtual {v1, p0, p2, p1}, Landroid/app/PendingIntent;->send(Landroid/content/Context;ILandroid/content/Intent;)V
    :try_end_0
    .catch Landroid/app/PendingIntent$CanceledException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :cond_2
    const-string v1, "Sending data through onActivityResult: %s"

    :try_start_1
    new-array v0, v0, [Ljava/lang/Object;

    .line 9
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v0, v3

    invoke-static {v1, v0}, Ltimber/log/Timber;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 10
    invoke-virtual {p0, p2, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V
    :try_end_1
    .catch Landroid/app/PendingIntent$CanceledException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    new-array p2, v3, [Ljava/lang/Object;

    const-string v0, "Error sending results through PendingIntent"

    .line 11
    invoke-static {p1, v0, p2}, Ltimber/log/Timber;->e(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public final j(Landroid/os/Bundle;)V
    .locals 4

    if-nez p1, :cond_0

    return-void

    :cond_0
    const-string v0, "ExtractStateSuccess"

    .line 1
    invoke-static {v0}, Lc1/b;->a(Ljava/lang/String;)V

    const/4 v0, 0x1

    new-array v1, v0, [Ljava/lang/Object;

    .line 2
    iget-object v2, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v2}, Lw1/a;->p()Lb/c;

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const-string v2, "APayBrowserActivity:extractState invoked for operation: %s"

    invoke-static {v2, v1}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 3
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    const-string v2, "operation"

    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v2

    check-cast v2, Lb/c;

    invoke-virtual {v1, v2}, Lw1/a;->h(Lb/c;)V

    .line 4
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    const-string v2, "COMPLETION_INTENT"

    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v2

    check-cast v2, Landroid/app/PendingIntent;

    invoke-virtual {v1, v2}, Lw1/a;->l(Landroid/app/PendingIntent;)V

    .line 5
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    const-string v2, "CANCEL_INTENT"

    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v2

    check-cast v2, Landroid/app/PendingIntent;

    invoke-virtual {v1, v2}, Lw1/a;->g(Landroid/app/PendingIntent;)V

    .line 6
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    const-string v2, "HAS_BROWSER_LAUNCHED"

    invoke-virtual {p1, v2, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    invoke-virtual {v1, v2}, Lw1/a;->j(Z)V

    .line 7
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    const-string v2, "HAS_ON_NEW_INTENT_CALLED"

    invoke-virtual {p1, v2, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    invoke-virtual {v1, v2}, Lw1/a;->n(Z)V

    .line 8
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    const-string v2, "codeChallenge"

    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lw1/a;->i(Ljava/lang/String;)V

    const-string v1, "PAY_URL"

    .line 9
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 10
    iget-object v2, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Lw1/a;->m(Ljava/lang/String;)V

    new-array p1, v0, [Ljava/lang/Object;

    .line 11
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v0}, Lw1/a;->q()Ljava/lang/String;

    move-result-object v0

    aput-object v0, p1, v3

    const-string v0, "extractState: with payUrl : %s"

    invoke-static {v0, p1}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public final o(Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p2, v0, v1

    const-string v2, "ApayBrowserActivity:handleError invoked with error: %s"

    .line 1
    invoke-static {p4, v2, v0}, Ltimber/log/Timber;->e(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2
    invoke-static {p2}, Lc1/b;->a(Ljava/lang/String;)V

    .line 3
    new-instance v0, Lcom/amazon/apay/hardened/external/model/APayError;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/amazon/apay/hardened/external/model/APayError;-><init>(Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    invoke-virtual {v0}, Lcom/amazon/apay/hardened/external/model/APayError;->b()Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1, v1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->i(Landroid/content/Intent;I)V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "ApayBrowserActivity:onCreate invoked"

    .line 2
    invoke-static {v1, v0}, Ltimber/log/Timber;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 3
    new-instance v0, Le/a;

    invoke-direct {v0, p0}, Le/a;-><init>(Landroid/app/Activity;)V

    invoke-static {v0}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 4
    sget v0, Lcom/amazon/apay/hardened/R$layout;->activity_browser_apay:I

    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 5
    new-instance v0, Landroidx/lifecycle/z;

    invoke-direct {v0, p0}, Landroidx/lifecycle/z;-><init>(Landroidx/lifecycle/b0;)V

    const-class v1, Lw1/a;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/z;->a(Ljava/lang/Class;)Landroidx/lifecycle/y;

    move-result-object v0

    check-cast v0, Lw1/a;

    iput-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    if-nez p1, :cond_0

    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->j(Landroid/os/Bundle;)V

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->j(Landroid/os/Bundle;)V

    .line 8
    :goto_0
    invoke-static {p0, p0}, Lp1/c/a/c/d/a;->b(Landroid/content/Context;Lp1/c/a/c/d/a$a;)V

    const-string p1, "APayBrowserOnCreateSuccess"

    .line 9
    invoke-static {p1}, Lc1/b;->a(Ljava/lang/String;)V

    return-void
.end method

.method public onDestroy()V
    .locals 3

    const/4 v0, 0x0

    new-array v1, v0, [Ljava/lang/Object;

    const-string v2, "ApayBrowserActivity:onDestroy invoked"

    .line 1
    invoke-static {v2, v1}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v1, v0}, Lw1/a;->j(Z)V

    .line 3
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v1, v0}, Lw1/a;->n(Z)V

    .line 4
    sget-boolean v0, Lc1/b;->a:Z

    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/work/n$a;

    const-class v1, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;

    invoke-direct {v0, v1}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    invoke-virtual {v0}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v0

    check-cast v0, Landroidx/work/n;

    .line 6
    sget-object v1, Lc1/b;->c:Landroidx/work/t;

    invoke-virtual {v1, v0}, Landroidx/work/t;->e(Landroidx/work/u;)Landroidx/work/o;

    .line 7
    :cond_0
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    return-void
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onNewIntent(Landroid/content/Intent;)V

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "ApayBrowserActivity:onNewIntent invoked"

    .line 2
    invoke-static {v1, v0}, Ltimber/log/Timber;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setIntent(Landroid/content/Intent;)V

    .line 4
    iget-object p1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lw1/a;->n(Z)V

    return-void
.end method

.method public onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onResume()V

    const/4 v0, 0x0

    new-array v1, v0, [Ljava/lang/Object;

    const-string v2, "ApayBrowserActivity:onResume invoked"

    .line 2
    invoke-static {v2, v1}, Ltimber/log/Timber;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 3
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v1}, Lw1/a;->r()Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_1

    .line 4
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->r()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->h()V

    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->p()V

    .line 7
    :goto_0
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v0, v2}, Lw1/a;->j(Z)V

    return-void

    .line 8
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v3

    if-eqz v3, :cond_2

    const-string v3, "BrowserRedirectSuccess"

    .line 10
    invoke-static {v3}, Lc1/b;->a(Ljava/lang/String;)V

    new-array v2, v2, [Ljava/lang/Object;

    .line 11
    invoke-virtual {v1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v3

    .line 12
    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v3

    aput-object v3, v2, v0

    const-string v0, "ApayBrowserActivity:onResume with data:%s"

    .line 13
    invoke-static {v0, v2}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    const-string v2, "success"

    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    const/4 v0, -0x1

    .line 15
    invoke-virtual {p0, v1, v0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->i(Landroid/content/Intent;I)V

    return-void

    .line 16
    :cond_2
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v1}, Lw1/a;->s()Z

    move-result v1

    if-nez v1, :cond_3

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "onResume: operation cancelled"

    .line 17
    invoke-static {v1, v0}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "OPERATION_CANCELLED"

    .line 18
    invoke-virtual {p0, v0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a(Ljava/lang/String;)V

    return-void

    .line 19
    :cond_3
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->b:Lcom/amazon/identity/auth/device/a/b/a;

    if-eqz v1, :cond_4

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "In onResume: requestContext not null, sending redirect info to auth sdk"

    .line 20
    invoke-static {v1, v0}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 21
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->b:Lcom/amazon/identity/auth/device/a/b/a;

    invoke-virtual {v0}, Lcom/amazon/identity/auth/device/a/b/a;->l()V

    goto :goto_1

    :cond_4
    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "onResume: Unable to continue with operation. Returning."

    .line 22
    invoke-static {v1, v0}, Ltimber/log/Timber;->e(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "LowMemory"

    .line 23
    invoke-virtual {p0, v0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a(Ljava/lang/String;)V

    .line 24
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    :goto_1
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onSaveInstanceState(Landroid/os/Bundle;)V

    const-string v0, "SaveStateSuccess"

    .line 2
    invoke-static {v0}, Lc1/b;->a(Ljava/lang/String;)V

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v1}, Lw1/a;->p()Lb/c;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const-string v1, "APayBrowserActivity:onSaveInstanceState invoked for operation: %s"

    invoke-static {v1, v0}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v0}, Lw1/a;->r()Z

    move-result v0

    const-string v1, "HAS_BROWSER_LAUNCHED"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 5
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v0}, Lw1/a;->s()Z

    move-result v0

    const-string v1, "HAS_ON_NEW_INTENT_CALLED"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 6
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v0}, Lw1/a;->o()Landroid/app/PendingIntent;

    move-result-object v0

    const-string v1, "COMPLETION_INTENT"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 7
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v0}, Lw1/a;->f()Landroid/app/PendingIntent;

    move-result-object v0

    const-string v1, "CANCEL_INTENT"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 8
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v0}, Lw1/a;->p()Lb/c;

    move-result-object v0

    const-string v1, "operation"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 9
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v0}, Lw1/a;->q()Ljava/lang/String;

    move-result-object v0

    const-string v1, "PAY_URL"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 10
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v0}, Lw1/a;->k()Ljava/lang/String;

    move-result-object v0

    const-string v1, "codeChallenge"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    return-void
.end method

.method public p()V
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$a;

    invoke-direct {v1, p0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$a;-><init>(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;)V

    const-wide/16 v2, 0xc8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public final r()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v0}, Lw1/a;->p()Lb/c;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    invoke-virtual {v0}, Lw1/a;->p()Lb/c;

    move-result-object v0

    sget-object v1, Lb/c;->a:Lb/c;

    .line 2
    invoke-virtual {v0, v1}, Ljava/lang/Enum;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    .line 3
    invoke-virtual {v0}, Lw1/a;->p()Lb/c;

    move-result-object v0

    sget-object v1, Lb/c;->b:Lb/c;

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/Enum;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0
.end method
