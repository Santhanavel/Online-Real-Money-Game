.class public final synthetic Lapp/notifee/core/database/h;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lapp/notifee/core/database/i;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lapp/notifee/core/database/i;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/notifee/core/database/h;->a:Lapp/notifee/core/database/i;

    iput-object p2, p0, Lapp/notifee/core/database/h;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lapp/notifee/core/database/h;->a:Lapp/notifee/core/database/i;

    iget-object v1, p0, Lapp/notifee/core/database/h;->b:Ljava/lang/String;

    invoke-static {v0, v1}, Lapp/notifee/core/database/i;->y(Lapp/notifee/core/database/i;Ljava/lang/String;)V

    return-void
.end method
