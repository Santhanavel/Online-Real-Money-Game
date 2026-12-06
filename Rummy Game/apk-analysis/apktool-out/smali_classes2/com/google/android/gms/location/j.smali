.class final synthetic Lcom/google/android/gms/location/j;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-location@@18.0.0"

# interfaces
.implements Lcom/google/android/gms/common/api/internal/p;


# instance fields
.field private final a:Lcom/google/android/gms/location/a;

.field private final b:Lcom/google/android/gms/location/p;

.field private final c:Lcom/google/android/gms/location/b;

.field private final d:Lcom/google/android/gms/location/n;

.field private final e:Lp1/c/a/c/b/i/u;

.field private final f:Lcom/google/android/gms/common/api/internal/j;


# direct methods
.method constructor <init>(Lcom/google/android/gms/location/a;Lcom/google/android/gms/location/p;Lcom/google/android/gms/location/b;Lcom/google/android/gms/location/n;Lp1/c/a/c/b/i/u;Lcom/google/android/gms/common/api/internal/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/location/j;->a:Lcom/google/android/gms/location/a;

    iput-object p2, p0, Lcom/google/android/gms/location/j;->b:Lcom/google/android/gms/location/p;

    iput-object p3, p0, Lcom/google/android/gms/location/j;->c:Lcom/google/android/gms/location/b;

    iput-object p4, p0, Lcom/google/android/gms/location/j;->d:Lcom/google/android/gms/location/n;

    iput-object p5, p0, Lcom/google/android/gms/location/j;->e:Lp1/c/a/c/b/i/u;

    iput-object p6, p0, Lcom/google/android/gms/location/j;->f:Lcom/google/android/gms/common/api/internal/j;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 8

    iget-object v0, p0, Lcom/google/android/gms/location/j;->a:Lcom/google/android/gms/location/a;

    iget-object v1, p0, Lcom/google/android/gms/location/j;->b:Lcom/google/android/gms/location/p;

    iget-object v2, p0, Lcom/google/android/gms/location/j;->c:Lcom/google/android/gms/location/b;

    iget-object v3, p0, Lcom/google/android/gms/location/j;->d:Lcom/google/android/gms/location/n;

    iget-object v4, p0, Lcom/google/android/gms/location/j;->e:Lp1/c/a/c/b/i/u;

    iget-object v5, p0, Lcom/google/android/gms/location/j;->f:Lcom/google/android/gms/common/api/internal/j;

    move-object v6, p1

    check-cast v6, Lp1/c/a/c/b/i/s;

    move-object v7, p2

    check-cast v7, Lcom/google/android/gms/tasks/f;

    invoke-virtual/range {v0 .. v7}, Lcom/google/android/gms/location/a;->x(Lcom/google/android/gms/location/p;Lcom/google/android/gms/location/b;Lcom/google/android/gms/location/n;Lp1/c/a/c/b/i/u;Lcom/google/android/gms/common/api/internal/j;Lp1/c/a/c/b/i/s;Lcom/google/android/gms/tasks/f;)V

    return-void
.end method
