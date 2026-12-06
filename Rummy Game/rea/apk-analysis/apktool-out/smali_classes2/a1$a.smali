.class La1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = La1;-><init>(Lcom/amazon/identity/auth/device/c/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/amazon/identity/auth/device/c/a;


# direct methods
.method constructor <init>(Lcom/amazon/identity/auth/device/c/a;)V
    .locals 0

    iput-object p1, p0, La1$a;->a:Lcom/amazon/identity/auth/device/c/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/os/Bundle;)V
    .locals 1

    invoke-static {}, La1;->k()Ljava/lang/String;

    move-result-object p1

    const-string v0, "onCancel called in for APIListener"

    invoke-static {p1, v0}, Lq1;->j(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p0, p1}, La1$a;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public c(Lcom/amazon/identity/auth/device/AuthError;)V
    .locals 1

    iget-object v0, p0, La1$a;->a:Lcom/amazon/identity/auth/device/c/a;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/amazon/identity/auth/device/c/a;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    :cond_0
    return-void
.end method

.method public d(Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, La1$a;->a:Lcom/amazon/identity/auth/device/c/a;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/amazon/identity/auth/device/c/a;->d(Landroid/os/Bundle;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Landroid/os/Bundle;

    invoke-virtual {p0, p1}, La1$a;->d(Landroid/os/Bundle;)V

    return-void
.end method
