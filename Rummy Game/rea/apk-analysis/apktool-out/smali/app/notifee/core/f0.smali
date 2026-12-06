.class public final synthetic Lapp/notifee/core/f0;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/gms/tasks/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(ILjava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lapp/notifee/core/f0;->a:I

    iput-object p2, p0, Lapp/notifee/core/f0;->b:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lapp/notifee/core/f0;->a:I

    iget-object v1, p0, Lapp/notifee/core/f0;->b:Ljava/util/List;

    invoke-static {v0, v1, p1}, Lapp/notifee/core/d1;->l(ILjava/util/List;Lcom/google/android/gms/tasks/Task;)Ljava/lang/Void;

    move-result-object p1

    return-object p1
.end method
