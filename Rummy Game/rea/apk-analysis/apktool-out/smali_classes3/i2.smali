.class public final Li2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ljava/lang/String; = "i2"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method static synthetic a()Ljava/lang/String;
    .locals 1

    sget-object v0, Li2;->a:Ljava/lang/String;

    return-object v0
.end method

.method public static b(Landroid/content/Context;Landroid/net/Uri;[Ljava/lang/String;ZLn;)V
    .locals 13

    move-object/from16 v1, p4

    new-instance v0, Lh2;

    invoke-direct {v0}, Lh2;-><init>()V

    sget-object v2, Li2;->a:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "response="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "Received response from WebBroswer for OAuth2 flow"

    invoke-static {v2, v4, v3}, Lq1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-object v2, p1

    move-object v3, p2

    :try_start_0
    invoke-virtual {v0, p1, p2}, Lh2;->a(Landroid/net/Uri;[Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v6

    sget-object v0, Lch$b;->f:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v6, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v1, v6}, Ln;->a(Landroid/os/Bundle;)V

    return-void

    :cond_0
    sget-object v0, Lch$b;->t:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {v6, v0, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0}, Ll2;->h(Landroid/content/Context;)Ll2;

    move-result-object v0

    invoke-virtual {v0}, Ll2;->c()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0}, Ll2;->h(Landroid/content/Context;)Ll2;

    move-result-object v2

    move-object v3, p0

    invoke-virtual {v2, p0}, Ll2;->d(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "code"

    invoke-virtual {v6, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v0, v2, v1}, Lc2;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ln;)V

    return-void

    :cond_1
    move-object v3, p0

    new-instance v11, Landroid/os/Bundle;

    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    sget-object v0, Lch$a;->b:Lch$a;

    iget-object v0, v0, Lch$a;->a:Ljava/lang/String;

    move/from16 v2, p3

    invoke-virtual {v11, v0, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    new-instance v2, Lc2;

    invoke-direct {v2}, Lc2;-><init>()V

    invoke-static {}, Lj2;->e()Lj2;

    move-result-object v0

    invoke-virtual {v0}, Lj2;->b()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    const/4 v7, 0x0

    const/4 v8, 0x0

    new-instance v9, Lp0;

    invoke-direct {v9}, Lp0;-><init>()V

    new-instance v10, Lz1;

    invoke-direct {v10}, Lz1;-><init>()V

    new-instance v12, Li2$a;

    invoke-direct {v12, v1}, Li2$a;-><init>(Ln;)V

    move-object v3, p0

    invoke-virtual/range {v2 .. v12}, Lc2;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZLjava/lang/String;Lp0;Lz1;Landroid/os/Bundle;Ln;)V
    :try_end_0
    .catch Lcom/amazon/identity/auth/device/AuthError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    if-eqz v1, :cond_2

    invoke-interface {v1, v0}, Ln;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    :cond_2
    :goto_0
    return-void
.end method
