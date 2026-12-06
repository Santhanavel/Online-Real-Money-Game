.class public La1;
.super Lbz;
.source "SourceFile"

# interfaces
.implements Ln;


# static fields
.field private static final g:Ljava/lang/String;


# instance fields
.field private f:Landroid/os/Bundle;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-class v0, La1;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    sput-object v0, La1;->g:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, La1;-><init>(Ln;)V

    return-void
.end method

.method public constructor <init>(Lcom/amazon/identity/auth/device/c/a;)V
    .locals 1

    new-instance v0, La1$a;

    invoke-direct {v0, p1}, La1$a;-><init>(Lcom/amazon/identity/auth/device/c/a;)V

    invoke-direct {p0, v0}, Lbz;-><init>(Ln;)V

    return-void
.end method

.method public constructor <init>(Ln;)V
    .locals 0

    invoke-direct {p0, p1}, Lbz;-><init>(Ln;)V

    return-void
.end method

.method static synthetic k()Ljava/lang/String;
    .locals 1

    sget-object v0, La1;->g:Ljava/lang/String;

    return-object v0
.end method


# virtual methods
.method public a(Landroid/os/Bundle;)V
    .locals 2

    iput-object p1, p0, La1;->f:Landroid/os/Bundle;

    sget-object v0, Lch$b;->o:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    sget-object v1, Lbz$a;->c:Lbz$a;

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    iget-object p1, p0, Lbz;->b:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    iget-object p1, p0, Lbz;->a:Ln;

    iget-object v0, p0, La1;->f:Landroid/os/Bundle;

    invoke-interface {p1, v0}, Ln;->a(Landroid/os/Bundle;)V

    return-void
.end method

.method protected g()Landroid/os/Bundle;
    .locals 1

    iget-object v0, p0, La1;->f:Landroid/os/Bundle;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-super {p0}, Lbz;->g()Landroid/os/Bundle;

    move-result-object v0

    return-object v0
.end method
