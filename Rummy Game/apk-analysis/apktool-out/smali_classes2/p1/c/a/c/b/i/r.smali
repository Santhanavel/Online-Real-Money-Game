.class final Lp1/c/a/c/b/i/r;
.super Lp1/c/a/c/b/i/i;
.source "com.google.android.gms:play-services-location@@18.0.0"


# instance fields
.field private a:Lcom/google/android/gms/common/api/internal/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/common/api/internal/e<",
            "Lcom/google/android/gms/location/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/android/gms/common/api/internal/e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/common/api/internal/e<",
            "Lcom/google/android/gms/location/g;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lp1/c/a/c/b/i/i;-><init>()V

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "listener can\'t be null."

    .line 2
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/r;->b(ZLjava/lang/Object;)V

    iput-object p1, p0, Lp1/c/a/c/b/i/r;->a:Lcom/google/android/gms/common/api/internal/e;

    return-void
.end method


# virtual methods
.method public final W(Lcom/google/android/gms/location/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lp1/c/a/c/b/i/r;->a:Lcom/google/android/gms/common/api/internal/e;

    .line 1
    invoke-interface {v0, p1}, Lcom/google/android/gms/common/api/internal/e;->a(Ljava/lang/Object;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lp1/c/a/c/b/i/r;->a:Lcom/google/android/gms/common/api/internal/e;

    return-void
.end method
