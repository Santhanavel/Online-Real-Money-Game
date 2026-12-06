.class final Li2$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li2;->b(Landroid/content/Context;Landroid/net/Uri;[Ljava/lang/String;ZLn;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic a:Ln;


# direct methods
.method constructor <init>(Ln;)V
    .locals 0

    iput-object p1, p0, Li2$a;->a:Ln;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/os/Bundle;)V
    .locals 2

    invoke-static {}, Li2;->a()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Code for Token Exchange Cancel"

    invoke-static {v0, v1}, Lq1;->j(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Li2$a;->a:Ln;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Ln;->a(Landroid/os/Bundle;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p0, p1}, Li2$a;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public c(Lcom/amazon/identity/auth/device/AuthError;)V
    .locals 3

    invoke-static {}, Li2;->a()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Code for Token Exchange Error. "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lq1;->j(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Li2$a;->a:Ln;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Ln;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    :cond_0
    return-void
.end method

.method public d(Landroid/os/Bundle;)V
    .locals 2

    invoke-static {}, Li2;->a()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Code for Token Exchange success"

    invoke-static {v0, v1}, Lq1;->j(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Li2$a;->a:Ln;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Ln;->d(Landroid/os/Bundle;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Landroid/os/Bundle;

    invoke-virtual {p0, p1}, Li2$a;->d(Landroid/os/Bundle;)V

    return-void
.end method
