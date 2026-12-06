.class Landroidx/room/l0$c;
.super Ljava/lang/Object;
.source "MultiInstanceInvalidationClient.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/room/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/room/l0;


# direct methods
.method constructor <init>(Landroidx/room/l0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/room/l0$c;->a:Landroidx/room/l0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/room/l0$c;->a:Landroidx/room/l0;

    iget-object v0, v0, Landroidx/room/l0;->f:Landroidx/room/i0;

    if-eqz v0, :cond_0

    .line 2
    iget-object v1, p0, Landroidx/room/l0$c;->a:Landroidx/room/l0;

    iget-object v2, p0, Landroidx/room/l0$c;->a:Landroidx/room/l0;

    iget-object v2, v2, Landroidx/room/l0;->h:Landroidx/room/h0;

    iget-object v3, p0, Landroidx/room/l0$c;->a:Landroidx/room/l0;

    iget-object v3, v3, Landroidx/room/l0;->b:Ljava/lang/String;

    invoke-interface {v0, v2, v3}, Landroidx/room/i0;->c0(Landroidx/room/h0;Ljava/lang/String;)I

    move-result v0

    iput v0, v1, Landroidx/room/l0;->c:I

    .line 3
    iget-object v0, p0, Landroidx/room/l0$c;->a:Landroidx/room/l0;

    iget-object v0, v0, Landroidx/room/l0;->d:Landroidx/room/k0;

    iget-object v1, p0, Landroidx/room/l0$c;->a:Landroidx/room/l0;

    iget-object v1, v1, Landroidx/room/l0;->e:Landroidx/room/k0$c;

    invoke-virtual {v0, v1}, Landroidx/room/k0;->a(Landroidx/room/k0$c;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "ROOM"

    const-string v2, "Cannot register multi-instance invalidation callback"

    .line 4
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_0
    :goto_0
    return-void
.end method
