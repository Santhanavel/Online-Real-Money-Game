.class public final synthetic Lcom/google/firebase/remoteconfig/internal/e;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/gms/tasks/e;


# instance fields
.field public final synthetic a:Lcom/google/firebase/remoteconfig/internal/l$a;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/remoteconfig/internal/l$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/remoteconfig/internal/e;->a:Lcom/google/firebase/remoteconfig/internal/l$a;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lcom/google/android/gms/tasks/Task;
    .locals 1

    iget-object v0, p0, Lcom/google/firebase/remoteconfig/internal/e;->a:Lcom/google/firebase/remoteconfig/internal/l$a;

    check-cast p1, Lcom/google/firebase/remoteconfig/internal/k;

    invoke-static {v0, p1}, Lcom/google/firebase/remoteconfig/internal/l;->o(Lcom/google/firebase/remoteconfig/internal/l$a;Lcom/google/firebase/remoteconfig/internal/k;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method
