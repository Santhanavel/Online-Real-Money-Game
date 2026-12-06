.class Lcom/google/android/gms/location/o;
.super Lp1/c/a/c/b/i/e;
.source "com.google.android.gms:play-services-location@@18.0.0"


# instance fields
.field private final a:Lcom/google/android/gms/tasks/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/tasks/f<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/android/gms/tasks/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/tasks/f<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lp1/c/a/c/b/i/e;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/location/o;->a:Lcom/google/android/gms/tasks/f;

    return-void
.end method


# virtual methods
.method public final F1(Lp1/c/a/c/b/i/b;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lp1/c/a/c/b/i/b;->getStatus()Lcom/google/android/gms/common/api/Status;

    move-result-object p1

    iget-object v0, p0, Lcom/google/android/gms/location/o;->a:Lcom/google/android/gms/tasks/f;

    invoke-static {p1, v0}, Lcom/google/android/gms/common/api/internal/u;->a(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/tasks/f;)V

    return-void
.end method
