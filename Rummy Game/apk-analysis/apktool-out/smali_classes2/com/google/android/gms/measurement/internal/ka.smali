.class final Lcom/google/android/gms/measurement/internal/ka;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement@@21.0.0"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/google/android/gms/measurement/internal/va;

.field final synthetic b:Lcom/google/android/gms/measurement/internal/ua;


# direct methods
.method constructor <init>(Lcom/google/android/gms/measurement/internal/ua;Lcom/google/android/gms/measurement/internal/va;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/measurement/internal/ka;->b:Lcom/google/android/gms/measurement/internal/ua;

    iput-object p2, p0, Lcom/google/android/gms/measurement/internal/ka;->a:Lcom/google/android/gms/measurement/internal/va;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/ka;->b:Lcom/google/android/gms/measurement/internal/ua;

    iget-object v1, p0, Lcom/google/android/gms/measurement/internal/ka;->a:Lcom/google/android/gms/measurement/internal/va;

    invoke-static {v0, v1}, Lcom/google/android/gms/measurement/internal/ua;->i0(Lcom/google/android/gms/measurement/internal/ua;Lcom/google/android/gms/measurement/internal/va;)V

    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/ka;->b:Lcom/google/android/gms/measurement/internal/ua;

    .line 2
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/ua;->w()V

    return-void
.end method
