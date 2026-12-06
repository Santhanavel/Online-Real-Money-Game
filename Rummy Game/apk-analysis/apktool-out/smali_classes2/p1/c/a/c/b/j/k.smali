.class final Lp1/c/a/c/b/j/k;
.super Lp1/c/a/c/b/j/j$b;


# instance fields
.field private final synthetic u:[B

.field private final synthetic v:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/google/android/gms/common/api/d;[BLjava/lang/String;)V
    .locals 0

    iput-object p2, p0, Lp1/c/a/c/b/j/k;->u:[B

    iput-object p3, p0, Lp1/c/a/c/b/j/k;->v:Ljava/lang/String;

    invoke-direct {p0, p1}, Lp1/c/a/c/b/j/j$b;-><init>(Lcom/google/android/gms/common/api/d;)V

    return-void
.end method


# virtual methods
.method protected final synthetic q(Lcom/google/android/gms/common/api/a$b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    check-cast p1, Lp1/c/a/c/b/j/m;

    iget-object v0, p0, Lp1/c/a/c/b/j/j$b;->t:Lp1/c/a/c/b/j/f;

    iget-object v1, p0, Lp1/c/a/c/b/j/k;->u:[B

    iget-object v2, p0, Lp1/c/a/c/b/j/k;->v:Ljava/lang/String;

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_0

    const-string v2, "com.google.android.safetynet.ATTEST_API_KEY"

    invoke-virtual {p1, v2}, Lp1/c/a/c/b/j/m;->q0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_0
    invoke-virtual {p1}, Lcom/google/android/gms/common/internal/c;->H()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Lp1/c/a/c/b/j/h;

    invoke-interface {p1, v0, v1, v2}, Lp1/c/a/c/b/j/h;->X(Lp1/c/a/c/b/j/f;[BLjava/lang/String;)V

    return-void
.end method
