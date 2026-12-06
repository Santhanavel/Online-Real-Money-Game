.class public Lp1/a/a/a/a/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp1/a/a/a/a/a$d;,
        Lp1/a/a/a/a/a$c;,
        Lp1/a/a/a/a/a$b;
    }
.end annotation


# static fields
.field private static final b:Ljava/lang/String; = "p1.a.a.a.a.a"

.field private static c:Lp1/a/a/a/a/a;


# instance fields
.field private a:Lp1/a/a/a/a/a$b;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>(Lp1/a/a/a/a/a$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp1/a/a/a/a/a;->a:Lp1/a/a/a/a/a$b;

    return-void
.end method

.method public static declared-synchronized a(Landroid/content/Context;)Lp1/a/a/a/a/a;
    .locals 3

    const-class v0, Lp1/a/a/a/a/a;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lp1/a/a/a/a/a;->c:Lp1/a/a/a/a/a;

    if-nez v1, :cond_1

    invoke-static {p0}, Lp1/a/a/a/a/a$c;->c(Landroid/content/Context;)Z

    move-result p0

    const/4 v1, 0x0

    if-eqz p0, :cond_0

    new-instance p0, Lp1/a/a/a/a/a;

    new-instance v2, Lp1/a/a/a/a/a$c;

    invoke-direct {v2, v1}, Lp1/a/a/a/a/a$c;-><init>(Lp1/a/a/a/a/a$a;)V

    invoke-direct {p0, v2}, Lp1/a/a/a/a/a;-><init>(Lp1/a/a/a/a/a$b;)V

    :goto_0
    sput-object p0, Lp1/a/a/a/a/a;->c:Lp1/a/a/a/a/a;

    goto :goto_1

    :cond_0
    new-instance p0, Lp1/a/a/a/a/a;

    new-instance v2, Lp1/a/a/a/a/a$d;

    invoke-direct {v2, v1}, Lp1/a/a/a/a/a$d;-><init>(Lp1/a/a/a/a/a$a;)V

    invoke-direct {p0, v2}, Lp1/a/a/a/a/a;-><init>(Lp1/a/a/a/a/a$b;)V

    goto :goto_0

    :cond_1
    :goto_1
    sget-object p0, Lp1/a/a/a/a/a;->c:Lp1/a/a/a/a/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method


# virtual methods
.method public b(Lcom/amazon/identity/auth/device/a/b/a;Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;
        }
    .end annotation

    invoke-virtual {p1}, Lcom/amazon/identity/auth/device/a/b/a;->i()Landroidx/browser/customtabs/a;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lcom/amazon/identity/auth/device/a/b/a;->j()Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lcom/amazon/identity/auth/device/a/b/a;->h()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lp1/a/a/a/a/a$c;->c(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lp1/a/a/a/a/a;->a:Lp1/a/a/a/a/a$b;

    instance-of v0, v0, Lp1/a/a/a/a/a$c;

    if-nez v0, :cond_2

    new-instance v0, Lp1/a/a/a/a/a$c;

    invoke-direct {v0, v1}, Lp1/a/a/a/a/a$c;-><init>(Lp1/a/a/a/a/a$a;)V

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v0, Lp1/a/a/a/a/a$d;

    invoke-direct {v0, v1}, Lp1/a/a/a/a/a$d;-><init>(Lp1/a/a/a/a/a$a;)V

    :goto_1
    iput-object v0, p0, Lp1/a/a/a/a/a;->a:Lp1/a/a/a/a/a$b;

    :cond_2
    :try_start_0
    iget-object v0, p0, Lp1/a/a/a/a/a;->a:Lp1/a/a/a/a/a$b;

    invoke-interface {v0, p2, p1}, Lp1/a/a/a/a/a$b;->a(Ljava/lang/String;Lcom/amazon/identity/auth/device/a/b/a;)V
    :try_end_0
    .catch Lcom/amazon/identity/auth/device/AuthError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    iget-object v2, p0, Lp1/a/a/a/a/a;->a:Lp1/a/a/a/a/a$b;

    instance-of v2, v2, Lp1/a/a/a/a/a$c;

    if-eqz v2, :cond_3

    sget-object v2, Lp1/a/a/a/a/a;->b:Ljava/lang/String;

    const-string v3, "Error while opening chrome custom tab, Proceeding in device browser"

    invoke-static {v2, v3, v0}, Lq1;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    new-instance v0, Lp1/a/a/a/a/a$d;

    invoke-direct {v0, v1}, Lp1/a/a/a/a/a$d;-><init>(Lp1/a/a/a/a/a$a;)V

    iput-object v0, p0, Lp1/a/a/a/a/a;->a:Lp1/a/a/a/a/a$b;

    invoke-interface {v0, p2, p1}, Lp1/a/a/a/a/a$b;->a(Ljava/lang/String;Lcom/amazon/identity/auth/device/a/b/a;)V

    :goto_2
    return-void

    :cond_3
    throw v0
.end method
