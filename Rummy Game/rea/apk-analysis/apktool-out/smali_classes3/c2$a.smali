.class Lc2$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc2;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZLjava/lang/String;Lp0;Lz1;Landroid/os/Bundle;Ln;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/os/Bundle;

.field final synthetic b:Landroid/content/Context;

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:Ljava/lang/String;

.field final synthetic e:Ljava/lang/String;

.field final synthetic f:Lp0;

.field final synthetic g:Lz1;

.field final synthetic h:Z

.field final synthetic i:Landroid/os/Bundle;

.field final synthetic j:Ln;

.field final synthetic k:Lc2;


# direct methods
.method constructor <init>(Lc2;Landroid/os/Bundle;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp0;Lz1;ZLandroid/os/Bundle;Ln;)V
    .locals 0

    iput-object p1, p0, Lc2$a;->k:Lc2;

    iput-object p2, p0, Lc2$a;->a:Landroid/os/Bundle;

    iput-object p3, p0, Lc2$a;->b:Landroid/content/Context;

    iput-object p4, p0, Lc2$a;->c:Ljava/lang/String;

    iput-object p5, p0, Lc2$a;->d:Ljava/lang/String;

    iput-object p6, p0, Lc2$a;->e:Ljava/lang/String;

    iput-object p7, p0, Lc2$a;->f:Lp0;

    iput-object p8, p0, Lc2$a;->g:Lz1;

    iput-boolean p9, p0, Lc2$a;->h:Z

    iput-object p10, p0, Lc2$a;->i:Landroid/os/Bundle;

    iput-object p11, p0, Lc2$a;->j:Ln;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 11

    iget-object v7, p0, Lc2$a;->a:Landroid/os/Bundle;

    if-eqz v7, :cond_0

    iget-object v0, p0, Lc2$a;->k:Lc2;

    iget-object v1, p0, Lc2$a;->b:Landroid/content/Context;

    iget-object v2, p0, Lc2$a;->c:Ljava/lang/String;

    iget-object v3, p0, Lc2$a;->d:Ljava/lang/String;

    iget-object v4, p0, Lc2$a;->e:Ljava/lang/String;

    iget-object v5, p0, Lc2$a;->f:Lp0;

    iget-object v6, p0, Lc2$a;->g:Lz1;

    iget-boolean v8, p0, Lc2$a;->h:Z

    iget-object v9, p0, Lc2$a;->i:Landroid/os/Bundle;

    iget-object v10, p0, Lc2$a;->j:Ln;

    invoke-static/range {v0 .. v10}, Lc2;->k(Lc2;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp0;Lz1;Landroid/os/Bundle;ZLandroid/os/Bundle;Ln;)V

    return-void

    :cond_0
    iget-object v0, p0, Lc2$a;->j:Ln;

    new-instance v1, Lcom/amazon/identity/auth/device/AuthError;

    sget-object v2, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_SERVER_REPSONSE:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    const-string v3, "Response bundle from Authorization was null"

    invoke-direct {v1, v3, v2}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    invoke-interface {v0, v1}, Ln;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method
