.class public Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;


# direct methods
.method public constructor <init>(Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b$a;->a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b$a;->a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;

    iget-object v0, v0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    invoke-static {v0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->q(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;)Z

    move-result v0

    const/4 v1, 0x0

    const-string v2, "Operation cancelled"

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b$a;->a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;

    iget-object v3, v0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    sget-object v4, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->AUTH_ERROR:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    iget-object v0, v0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;->a:Ljava/lang/String;

    .line 3
    invoke-virtual {v3, v4, v0, v2, v1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->o(Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b$a;->a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;

    iget-object v3, v0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    sget-object v4, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->PAYMENT_ERROR:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    iget-object v0, v0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;->a:Ljava/lang/String;

    .line 5
    invoke-virtual {v3, v4, v0, v2, v1}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->o(Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 6
    :goto_0
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b$a;->a:Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;

    iget-object v0, v0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    return-void
.end method
