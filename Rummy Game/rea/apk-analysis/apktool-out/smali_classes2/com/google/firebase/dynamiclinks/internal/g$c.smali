.class final Lcom/google/firebase/dynamiclinks/internal/g$c;
.super Lcom/google/android/gms/common/api/internal/t;
.source "FirebaseDynamicLinksImpl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/dynamiclinks/internal/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/gms/common/api/internal/t<",
        "Lcom/google/firebase/dynamiclinks/internal/f;",
        "Lcom/google/firebase/dynamiclinks/d;",
        ">;"
    }
.end annotation


# instance fields
.field private final d:Landroid/os/Bundle;


# direct methods
.method constructor <init>(Landroid/os/Bundle;)V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/16 v2, 0x3392

    .line 1
    invoke-direct {p0, v0, v1, v2}, Lcom/google/android/gms/common/api/internal/t;-><init>([Lcom/google/android/gms/common/d;ZI)V

    .line 2
    iput-object p1, p0, Lcom/google/firebase/dynamiclinks/internal/g$c;->d:Landroid/os/Bundle;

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

    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/dynamiclinks/internal/g$c;->f(Lcom/google/firebase/dynamiclinks/internal/f;Lcom/google/android/gms/tasks/f;)V

    return-void
.end method

.method protected f(Lcom/google/firebase/dynamiclinks/internal/f;Lcom/google/android/gms/tasks/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/dynamiclinks/internal/f;",
            "Lcom/google/android/gms/tasks/f<",
            "Lcom/google/firebase/dynamiclinks/d;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/firebase/dynamiclinks/internal/g$b;

    invoke-direct {v0, p2}, Lcom/google/firebase/dynamiclinks/internal/g$b;-><init>(Lcom/google/android/gms/tasks/f;)V

    iget-object p2, p0, Lcom/google/firebase/dynamiclinks/internal/g$c;->d:Landroid/os/Bundle;

    invoke-virtual {p1, v0, p2}, Lcom/google/firebase/dynamiclinks/internal/f;->r0(Lcom/google/firebase/dynamiclinks/internal/h$a;Landroid/os/Bundle;)V

    return-void
.end method
