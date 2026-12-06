.class public Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->a(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;


# direct methods
.method public constructor <init>(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    iput-object p2, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;->a:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;->b:Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    invoke-static {v0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;->k(Lcom/amazon/apay/hardened/activity/APayBrowserActivity;)V

    .line 2
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 3
    new-instance v1, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b$a;

    invoke-direct {v1, p0}, Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b$a;-><init>(Lcom/amazon/apay/hardened/activity/APayBrowserActivity$b;)V

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
