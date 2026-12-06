.class public final synthetic Lapp/notifee/core/database/c;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lapp/notifee/core/database/i;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lapp/notifee/core/database/i;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/notifee/core/database/c;->a:Lapp/notifee/core/database/i;

    iput-object p2, p0, Lapp/notifee/core/database/c;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lapp/notifee/core/database/c;->a:Lapp/notifee/core/database/i;

    iget-object v1, p0, Lapp/notifee/core/database/c;->b:Ljava/lang/String;

    invoke-static {v0, v1}, Lapp/notifee/core/database/i;->t(Lapp/notifee/core/database/i;Ljava/lang/String;)Lc2$b/a/a/a/a/a/r;

    move-result-object v0

    return-object v0
.end method
