.class final Lcom/amazon/identity/auth/device/api/authorization/User$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/amazon/identity/auth/device/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/amazon/identity/auth/device/api/authorization/User;->b(Landroid/content/Context;Ll2;Lcom/amazon/identity/auth/device/a/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/amazon/identity/auth/device/a/a;


# direct methods
.method constructor <init>(Lcom/amazon/identity/auth/device/a/a;)V
    .locals 0

    iput-object p1, p0, Lcom/amazon/identity/auth/device/api/authorization/User$b;->a:Lcom/amazon/identity/auth/device/a/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p0, p1}, Lcom/amazon/identity/auth/device/api/authorization/User$b;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public c(Lcom/amazon/identity/auth/device/AuthError;)V
    .locals 1

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/User$b;->a:Lcom/amazon/identity/auth/device/a/a;

    invoke-interface {v0, p1}, Lcom/amazon/identity/auth/device/a/a;->b(Ljava/lang/Object;)V

    return-void
.end method

.method public d(Landroid/os/Bundle;)V
    .locals 2

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/User$b;->a:Lcom/amazon/identity/auth/device/a/a;

    sget-object v1, Lch$b;->n:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    invoke-static {p1}, Lcom/amazon/identity/auth/device/api/authorization/User;->a(Landroid/os/Bundle;)Lcom/amazon/identity/auth/device/api/authorization/User;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/amazon/identity/auth/device/a/a;->onSuccess(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Landroid/os/Bundle;

    invoke-virtual {p0, p1}, Lcom/amazon/identity/auth/device/api/authorization/User$b;->d(Landroid/os/Bundle;)V

    return-void
.end method
