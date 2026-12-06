.class Lk$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk;->h(Landroid/content/Context;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lk$c;

.field final synthetic b:Lj;

.field final synthetic c:Landroid/content/Intent;

.field final synthetic d:Ljava/util/concurrent/CountDownLatch;


# direct methods
.method constructor <init>(Lk;Lk$c;Lj;Landroid/content/Intent;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0

    iput-object p2, p0, Lk$a;->a:Lk$c;

    iput-object p3, p0, Lk$a;->b:Lj;

    iput-object p4, p0, Lk$a;->c:Landroid/content/Intent;

    iput-object p5, p0, Lk$a;->d:Ljava/util/concurrent/CountDownLatch;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/os/IInterface;)V
    .locals 1

    iget-object v0, p0, Lk$a;->a:Lk$c;

    invoke-virtual {v0, p1}, Lk$c;->j(Landroid/os/IInterface;)V

    iget-object p1, p0, Lk$a;->a:Lk$c;

    iget-object v0, p0, Lk$a;->b:Lj;

    invoke-static {p1, v0}, Lk$c;->h(Lk$c;Lj;)V

    iget-object p1, p0, Lk$a;->a:Lk$c;

    iget-object v0, p0, Lk$a;->c:Landroid/content/Intent;

    invoke-virtual {p1, v0}, Lk$c;->i(Landroid/content/Intent;)V

    iget-object p1, p0, Lk$a;->d:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void
.end method

.method public b(Lcom/amazon/identity/auth/device/AuthError;)V
    .locals 1

    iget-object p1, p0, Lk$a;->a:Lk$c;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lk$c;->j(Landroid/os/IInterface;)V

    iget-object p1, p0, Lk$a;->a:Lk$c;

    invoke-static {p1, v0}, Lk$c;->h(Lk$c;Lj;)V

    iget-object p1, p0, Lk$a;->a:Lk$c;

    invoke-virtual {p1, v0}, Lk$c;->i(Landroid/content/Intent;)V

    invoke-static {}, Lk;->c()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Bind - error"

    invoke-static {p1, v0}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Lk$a;->d:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void
.end method
