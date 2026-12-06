.class final Lcom/amazon/identity/auth/device/api/authorization/b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/amazon/identity/auth/device/a/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/amazon/identity/auth/device/api/authorization/b;->h(Landroid/content/Context;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/b/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/amazon/identity/auth/device/a/a<",
        "Lcom/amazon/identity/auth/device/api/authorization/User;",
        "Lcom/amazon/identity/auth/device/AuthError;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/amazon/identity/auth/device/b/b;

.field final synthetic b:Landroid/os/Bundle;


# direct methods
.method constructor <init>(Lcom/amazon/identity/auth/device/b/b;Landroid/os/Bundle;)V
    .locals 0

    iput-object p1, p0, Lcom/amazon/identity/auth/device/api/authorization/b$b;->a:Lcom/amazon/identity/auth/device/b/b;

    iput-object p2, p0, Lcom/amazon/identity/auth/device/api/authorization/b$b;->b:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public synthetic b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p0, p1}, Lcom/amazon/identity/auth/device/api/authorization/b$b;->e(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public e(Lcom/amazon/identity/auth/device/AuthError;)V
    .locals 1

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/b$b;->a:Lcom/amazon/identity/auth/device/b/b;

    invoke-interface {v0, p1}, Lcom/amazon/identity/auth/device/b/b;->b(Ljava/lang/Object;)V

    return-void
.end method

.method public g(Lcom/amazon/identity/auth/device/api/authorization/User;)V
    .locals 3

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/b$b;->a:Lcom/amazon/identity/auth/device/b/b;

    new-instance v1, Lcom/amazon/identity/auth/device/api/authorization/c;

    iget-object v2, p0, Lcom/amazon/identity/auth/device/api/authorization/b$b;->b:Landroid/os/Bundle;

    invoke-direct {v1, v2, p1}, Lcom/amazon/identity/auth/device/api/authorization/c;-><init>(Landroid/os/Bundle;Lcom/amazon/identity/auth/device/api/authorization/User;)V

    invoke-interface {v0, v1}, Lcom/amazon/identity/auth/device/b/b;->onSuccess(Ljava/lang/Object;)V

    return-void
.end method

.method public synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/api/authorization/User;

    invoke-virtual {p0, p1}, Lcom/amazon/identity/auth/device/api/authorization/b$b;->g(Lcom/amazon/identity/auth/device/api/authorization/User;)V

    return-void
.end method
