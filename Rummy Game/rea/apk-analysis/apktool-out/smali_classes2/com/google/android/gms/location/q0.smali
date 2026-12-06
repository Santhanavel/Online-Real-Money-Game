.class final synthetic Lcom/google/android/gms/location/q0;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-location@@18.0.0"

# interfaces
.implements Lcom/google/android/gms/location/n;


# instance fields
.field private final a:Lcom/google/android/gms/location/a;

.field private final b:Lcom/google/android/gms/location/p;

.field private final c:Lcom/google/android/gms/location/b;

.field private final d:Lcom/google/android/gms/location/n;


# direct methods
.method constructor <init>(Lcom/google/android/gms/location/a;Lcom/google/android/gms/location/p;Lcom/google/android/gms/location/b;Lcom/google/android/gms/location/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/location/q0;->a:Lcom/google/android/gms/location/a;

    iput-object p2, p0, Lcom/google/android/gms/location/q0;->b:Lcom/google/android/gms/location/p;

    iput-object p3, p0, Lcom/google/android/gms/location/q0;->c:Lcom/google/android/gms/location/b;

    iput-object p4, p0, Lcom/google/android/gms/location/q0;->d:Lcom/google/android/gms/location/n;

    return-void
.end method


# virtual methods
.method public final zza()V
    .locals 5

    iget-object v0, p0, Lcom/google/android/gms/location/q0;->a:Lcom/google/android/gms/location/a;

    iget-object v1, p0, Lcom/google/android/gms/location/q0;->b:Lcom/google/android/gms/location/p;

    iget-object v2, p0, Lcom/google/android/gms/location/q0;->c:Lcom/google/android/gms/location/b;

    iget-object v3, p0, Lcom/google/android/gms/location/q0;->d:Lcom/google/android/gms/location/n;

    const/4 v4, 0x0

    .line 1
    invoke-virtual {v1, v4}, Lcom/google/android/gms/location/p;->c(Z)V

    .line 2
    invoke-virtual {v0, v2}, Lcom/google/android/gms/location/a;->v(Lcom/google/android/gms/location/b;)Lcom/google/android/gms/tasks/Task;

    if-eqz v3, :cond_0

    .line 3
    invoke-interface {v3}, Lcom/google/android/gms/location/n;->zza()V

    :cond_0
    return-void
.end method
