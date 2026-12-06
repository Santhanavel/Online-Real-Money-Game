.class final Lcom/google/android/gms/common/api/internal/g1;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-base@@18.0.1"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:I

.field final synthetic b:Lcom/google/android/gms/common/api/internal/j1;


# direct methods
.method constructor <init>(Lcom/google/android/gms/common/api/internal/j1;I)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/common/api/internal/g1;->b:Lcom/google/android/gms/common/api/internal/j1;

    iput p2, p0, Lcom/google/android/gms/common/api/internal/g1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/g1;->b:Lcom/google/android/gms/common/api/internal/j1;

    iget v1, p0, Lcom/google/android/gms/common/api/internal/g1;->a:I

    invoke-static {v0, v1}, Lcom/google/android/gms/common/api/internal/j1;->B(Lcom/google/android/gms/common/api/internal/j1;I)V

    return-void
.end method
