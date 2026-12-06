.class final Lcom/google/android/gms/common/internal/s0;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-base@@18.0.1"

# interfaces
.implements Lcom/google/android/gms/common/internal/q$a;


# instance fields
.field final synthetic a:Lcom/google/android/gms/common/api/h;


# direct methods
.method constructor <init>(Lcom/google/android/gms/common/api/h;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/common/internal/s0;->a:Lcom/google/android/gms/common/api/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Lcom/google/android/gms/common/api/i;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/common/internal/s0;->a:Lcom/google/android/gms/common/api/h;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/common/api/h;->b(Lcom/google/android/gms/common/api/i;)V

    iget-object p1, p0, Lcom/google/android/gms/common/internal/s0;->a:Lcom/google/android/gms/common/api/h;

    return-object p1
.end method
