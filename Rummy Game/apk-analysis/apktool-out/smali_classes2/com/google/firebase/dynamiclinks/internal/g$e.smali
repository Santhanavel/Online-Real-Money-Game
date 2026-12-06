.class final Lcom/google/firebase/dynamiclinks/internal/g$e;
.super Lcom/google/android/gms/common/api/internal/t;
.source "FirebaseDynamicLinksImpl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/dynamiclinks/internal/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/gms/common/api/internal/t<",
        "Lcom/google/firebase/dynamiclinks/internal/f;",
        "Lcom/google/firebase/dynamiclinks/c;",
        ">;"
    }
.end annotation


# instance fields
.field private final d:Ljava/lang/String;

.field private final e:Lcom/google/firebase/m/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/m/b<",
            "Lcom/google/firebase/analytics/a/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/google/firebase/m/b;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/m/b<",
            "Lcom/google/firebase/analytics/a/a;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/16 v2, 0x3391

    .line 1
    invoke-direct {p0, v0, v1, v2}, Lcom/google/android/gms/common/api/internal/t;-><init>([Lcom/google/android/gms/common/d;ZI)V

    .line 2
    iput-object p2, p0, Lcom/google/firebase/dynamiclinks/internal/g$e;->d:Ljava/lang/String;

    .line 3
    iput-object p1, p0, Lcom/google/firebase/dynamiclinks/internal/g$e;->e:Lcom/google/firebase/m/b;

    return-void
.end method


# virtual methods
.method protected bridge synthetic b(Lcom/google/android/gms/common/api/a$b;Lcom/google/android/gms/tasks/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/firebase/dynamiclinks/internal/f;

    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/dynamiclinks/internal/g$e;->f(Lcom/google/firebase/dynamiclinks/internal/f;Lcom/google/android/gms/tasks/f;)V

    return-void
.end method

.method protected f(Lcom/google/firebase/dynamiclinks/internal/f;Lcom/google/android/gms/tasks/f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/dynamiclinks/internal/f;",
            "Lcom/google/android/gms/tasks/f<",
            "Lcom/google/firebase/dynamiclinks/c;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/firebase/dynamiclinks/internal/g$d;

    iget-object v1, p0, Lcom/google/firebase/dynamiclinks/internal/g$e;->e:Lcom/google/firebase/m/b;

    invoke-direct {v0, v1, p2}, Lcom/google/firebase/dynamiclinks/internal/g$d;-><init>(Lcom/google/firebase/m/b;Lcom/google/android/gms/tasks/f;)V

    iget-object p2, p0, Lcom/google/firebase/dynamiclinks/internal/g$e;->d:Ljava/lang/String;

    invoke-virtual {p1, v0, p2}, Lcom/google/firebase/dynamiclinks/internal/f;->s0(Lcom/google/firebase/dynamiclinks/internal/h$a;Ljava/lang/String;)V

    return-void
.end method
