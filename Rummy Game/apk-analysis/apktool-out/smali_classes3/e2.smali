.class public Le2;
.super Lf;
.source "SourceFile"


# instance fields
.field private final d:Ljava/lang/String;

.field private final e:[Ljava/lang/String;

.field private final f:Landroid/os/Bundle;

.field private final g:Lag;

.field private final h:Ln;


# direct methods
.method public constructor <init>(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Ljava/lang/String;[Ljava/lang/String;Landroid/os/Bundle;Lag;Ln;)V
    .locals 0

    invoke-direct {p0, p1}, Lf;-><init>(Lcom/amazon/identity/auth/device/b/c;)V

    iput-object p2, p0, Le2;->d:Ljava/lang/String;

    iput-object p3, p0, Le2;->e:[Ljava/lang/String;

    iput-object p4, p0, Le2;->f:Landroid/os/Bundle;

    iput-object p5, p0, Le2;->g:Lag;

    iput-object p6, p0, Le2;->h:Ln;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;->e()Ljava/lang/String;

    move-result-object p1

    const-string p2, "InteractiveRequestType"

    invoke-virtual {p4, p2, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public e(Landroid/content/Context;)Ljava/lang/String;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;
        }
    .end annotation

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Le2;->d:Ljava/lang/String;

    iget-object v3, p0, Le2;->e:[Ljava/lang/String;

    iget-object v4, p0, Lf;->b:Ljava/lang/String;

    iget-object v7, p0, Le2;->f:Landroid/os/Bundle;

    iget-object v8, p0, Le2;->g:Lag;

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object v0, p1

    invoke-static/range {v0 .. v8}, Lc2;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZZLandroid/os/Bundle;Lag;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public h(Landroid/net/Uri;Landroid/content/Context;)Z
    .locals 4

    iget-object v0, p0, Lf;->a:Lcom/amazon/identity/auth/device/b/c;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v2, p0, Le2;->e:[Ljava/lang/String;

    iget-object v3, p0, Le2;->h:Ln;

    invoke-static {p2, p1, v2, v0, v3}, Li2;->b(Landroid/content/Context;Landroid/net/Uri;[Ljava/lang/String;ZLn;)V

    return v1
.end method
