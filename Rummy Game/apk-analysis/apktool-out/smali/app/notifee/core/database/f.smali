.class public final synthetic Lapp/notifee/core/database/f;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lapp/notifee/core/database/i;

.field public final synthetic b:Lc2$b/a/a/a/a/a/r;


# direct methods
.method public synthetic constructor <init>(Lapp/notifee/core/database/i;Lc2$b/a/a/a/a/a/r;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/notifee/core/database/f;->a:Lapp/notifee/core/database/i;

    iput-object p2, p0, Lapp/notifee/core/database/f;->b:Lc2$b/a/a/a/a/a/r;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lapp/notifee/core/database/f;->a:Lapp/notifee/core/database/i;

    iget-object v1, p0, Lapp/notifee/core/database/f;->b:Lc2$b/a/a/a/a/a/r;

    invoke-static {v0, v1}, Lapp/notifee/core/database/i;->w(Lapp/notifee/core/database/i;Lc2$b/a/a/a/a/a/r;)V

    return-void
.end method
