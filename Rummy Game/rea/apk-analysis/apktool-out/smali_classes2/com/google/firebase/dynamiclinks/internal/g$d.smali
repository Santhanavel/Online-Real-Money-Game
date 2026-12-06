.class Lcom/google/firebase/dynamiclinks/internal/g$d;
.super Lcom/google/firebase/dynamiclinks/internal/g$a;
.source "FirebaseDynamicLinksImpl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/dynamiclinks/internal/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "d"
.end annotation


# instance fields
.field private final a:Lcom/google/android/gms/tasks/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/tasks/f<",
            "Lcom/google/firebase/dynamiclinks/c;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Lcom/google/firebase/m/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/m/b<",
            "Lcom/google/firebase/analytics/a/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/firebase/m/b;Lcom/google/android/gms/tasks/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/m/b<",
            "Lcom/google/firebase/analytics/a/a;",
            ">;",
            "Lcom/google/android/gms/tasks/f<",
            "Lcom/google/firebase/dynamiclinks/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/google/firebase/dynamiclinks/internal/g$a;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/firebase/dynamiclinks/internal/g$d;->b:Lcom/google/firebase/m/b;

    .line 3
    iput-object p2, p0, Lcom/google/firebase/dynamiclinks/internal/g$d;->a:Lcom/google/android/gms/tasks/f;

    return-void
.end method


# virtual methods
.method public W0(Lcom/google/android/gms/common/api/Status;Lcom/google/firebase/dynamiclinks/internal/b;)V
    .locals 4

    if-nez p2, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    .line 1
    :cond_0
    new-instance v0, Lcom/google/firebase/dynamiclinks/c;

    invoke-direct {v0, p2}, Lcom/google/firebase/dynamiclinks/c;-><init>(Lcom/google/firebase/dynamiclinks/internal/b;)V

    :goto_0
    iget-object v1, p0, Lcom/google/firebase/dynamiclinks/internal/g$d;->a:Lcom/google/android/gms/tasks/f;

    .line 2
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/common/api/internal/u;->b(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lcom/google/android/gms/tasks/f;)V

    if-nez p2, :cond_1

    return-void

    .line 3
    :cond_1
    invoke-virtual {p2}, Lcom/google/firebase/dynamiclinks/internal/b;->T()Landroid/os/Bundle;

    move-result-object p1

    const-string p2, "scionData"

    invoke-virtual {p1, p2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_4

    .line 4
    invoke-virtual {p1}, Landroid/os/Bundle;->keySet()Ljava/util/Set;

    move-result-object p2

    if-nez p2, :cond_2

    goto :goto_2

    .line 5
    :cond_2
    iget-object p2, p0, Lcom/google/firebase/dynamiclinks/internal/g$d;->b:Lcom/google/firebase/m/b;

    invoke-interface {p2}, Lcom/google/firebase/m/b;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/google/firebase/analytics/a/a;

    if-nez p2, :cond_3

    return-void

    .line 6
    :cond_3
    invoke-virtual {p1}, Landroid/os/Bundle;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 7
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    const-string v3, "fdl"

    .line 8
    invoke-interface {p2, v3, v1, v2}, Lcom/google/firebase/analytics/a/a;->c(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_1

    :cond_4
    :goto_2
    return-void
.end method
