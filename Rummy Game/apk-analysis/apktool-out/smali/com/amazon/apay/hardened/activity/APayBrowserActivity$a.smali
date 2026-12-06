.class public Lcom/amazon/apay/hardened/activity/APayBrowserActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->p()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;


# direct methods
.method public constructor <init>(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$a;->a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$a;->a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    invoke-static {v0}, Lc1/a;->a(Landroid/content/Context;)Lc1/a;

    move-result-object v0

    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$a;->a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    const-string v2, "clientId"

    .line 2
    invoke-static {v2}, Lc1/b;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v3, Lcom/amazon/apay/hardened/a/b;->a:Landroidx/browser/customtabs/a;

    invoke-static {v1, v2, v3}, Lcom/amazon/apay/hardened/external/model/a;->c(Landroid/content/Context;Ljava/lang/String;Landroidx/browser/customtabs/a;)Lcom/amazon/apay/hardened/external/model/a;

    move-result-object v1

    iget-object v2, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$a;->a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    .line 3
    iget-object v2, v2, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a:Lw1/a;

    .line 4
    invoke-virtual {v2}, Lw1/a;->q()Ljava/lang/String;

    move-result-object v2

    .line 5
    invoke-virtual {v0, v1, v2}, Lc1/a;->c(Lcom/amazon/apay/hardened/external/model/a;Ljava/lang/String;)Z
    :try_end_0
    .catch Lcom/amazon/apay/hardened/external/model/APayError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "PAYMENT_FAILURE"

    .line 6
    invoke-static {v1}, Lc1/b;->a(Ljava/lang/String;)V

    .line 7
    iget-object v1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$a;->a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    sget-object v2, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->BROWSING_EXPERIENCE:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    invoke-virtual {v0}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v3

    const-string v4, "START_BROWSING_ERROR"

    invoke-static {v1, v2, v4, v3, v0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->m(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 8
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$a;->a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    :goto_0
    return-void
.end method
