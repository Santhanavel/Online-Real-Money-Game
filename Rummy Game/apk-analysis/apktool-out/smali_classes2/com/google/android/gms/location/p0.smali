.class final synthetic Lcom/google/android/gms/location/p0;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-location@@18.0.0"

# interfaces
.implements Lcom/google/android/gms/common/api/internal/p;


# instance fields
.field private final a:Lcom/google/android/gms/location/a;


# direct methods
.method constructor <init>(Lcom/google/android/gms/location/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/location/p0;->a:Lcom/google/android/gms/location/a;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/location/p0;->a:Lcom/google/android/gms/location/a;

    check-cast p1, Lp1/c/a/c/b/i/s;

    check-cast p2, Lcom/google/android/gms/tasks/f;

    invoke-virtual {v0, p1, p2}, Lcom/google/android/gms/location/a;->y(Lp1/c/a/c/b/i/s;Lcom/google/android/gms/tasks/f;)V

    return-void
.end method
