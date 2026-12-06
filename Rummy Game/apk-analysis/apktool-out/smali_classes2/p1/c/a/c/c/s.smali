.class final Lp1/c/a/c/c/s;
.super Lcom/google/android/gms/common/api/internal/t;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/gms/common/api/internal/t<",
        "Lp1/c/a/c/b/j/m;",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>(Lp1/c/a/c/c/e;)V
    .locals 0

    invoke-direct {p0}, Lcom/google/android/gms/common/api/internal/t;-><init>()V

    return-void
.end method


# virtual methods
.method protected final synthetic b(Lcom/google/android/gms/common/api/a$b;Lcom/google/android/gms/tasks/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    check-cast p1, Lp1/c/a/c/b/j/m;

    invoke-virtual {p1}, Lcom/google/android/gms/common/internal/c;->H()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Lp1/c/a/c/b/j/h;

    invoke-interface {p1}, Lp1/c/a/c/b/j/h;->D()V

    return-void
.end method
