.class final Lcom/google/android/gms/common/api/internal/i2;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-base@@18.0.1"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lp1/c/a/c/e/b/l;

.field final synthetic b:Lcom/google/android/gms/common/api/internal/k2;


# direct methods
.method constructor <init>(Lcom/google/android/gms/common/api/internal/k2;Lp1/c/a/c/e/b/l;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/common/api/internal/i2;->b:Lcom/google/android/gms/common/api/internal/k2;

    iput-object p2, p0, Lcom/google/android/gms/common/api/internal/i2;->a:Lp1/c/a/c/e/b/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/i2;->b:Lcom/google/android/gms/common/api/internal/k2;

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/i2;->a:Lp1/c/a/c/e/b/l;

    invoke-static {v0, v1}, Lcom/google/android/gms/common/api/internal/k2;->Y0(Lcom/google/android/gms/common/api/internal/k2;Lp1/c/a/c/e/b/l;)V

    return-void
.end method
