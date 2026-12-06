.class public final Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;
.super Lcom/amazon/identity/auth/device/b/c$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/amazon/identity/auth/device/b/c$a<",
        "Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;",
        ">;"
    }
.end annotation


# instance fields
.field private final b:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;


# direct methods
.method public constructor <init>(Lcom/amazon/identity/auth/device/a/b/a;)V
    .locals 1

    invoke-direct {p0, p1}, Lcom/amazon/identity/auth/device/b/c$a;-><init>(Lcom/amazon/identity/auth/device/a/b/a;)V

    new-instance p1, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    iget-object v0, p0, Lcom/amazon/identity/auth/device/b/c$a;->a:Lcom/amazon/identity/auth/device/a/b/a;

    invoke-direct {p1, v0}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;-><init>(Lcom/amazon/identity/auth/device/a/b/a;)V

    iput-object p1, p0, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;->b:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    return-void
.end method


# virtual methods
.method public varargs a([Lcom/amazon/identity/auth/device/api/authorization/d;)Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;
    .locals 1

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;->b:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    invoke-virtual {v0, p1}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;->n([Lcom/amazon/identity/auth/device/api/authorization/d;)V

    return-object p0
.end method

.method public b()Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;
    .locals 1

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;->b:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    return-object v0
.end method

.method public c(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$GrantType;)Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;
    .locals 1

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;->b:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    invoke-virtual {v0, p1}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;->u(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$GrantType;)V

    return-object p0
.end method

.method public d(Z)Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;
    .locals 1

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;->b:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    invoke-virtual {v0, p1}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;->w(Z)V

    return-object p0
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;
    .locals 1

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$a;->b:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    invoke-virtual {v0, p1, p2}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;->v(Ljava/lang/String;Ljava/lang/String;)V

    return-object p0
.end method
