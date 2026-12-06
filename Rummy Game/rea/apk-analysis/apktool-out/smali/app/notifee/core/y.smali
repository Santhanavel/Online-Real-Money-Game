.class public final synthetic Lapp/notifee/core/y;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/gms/tasks/a;


# instance fields
.field public final synthetic a:Landroidx/work/d;

.field public final synthetic b:Landroidx/concurrent/futures/b$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/d;Landroidx/concurrent/futures/b$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/notifee/core/y;->a:Landroidx/work/d;

    iput-object p2, p0, Lapp/notifee/core/y;->b:Landroidx/concurrent/futures/b$a;

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lapp/notifee/core/y;->a:Landroidx/work/d;

    iget-object v1, p0, Lapp/notifee/core/y;->b:Landroidx/concurrent/futures/b$a;

    invoke-static {v0, v1, p1}, Lapp/notifee/core/d1;->g(Landroidx/work/d;Landroidx/concurrent/futures/b$a;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method
