.class final Lcom/google/android/gms/location/m;
.super Lcom/google/android/gms/location/o;
.source "com.google.android.gms:play-services-location@@18.0.0"


# instance fields
.field private final b:Lcom/google/android/gms/location/n;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/tasks/f;Lcom/google/android/gms/location/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/tasks/f<",
            "Ljava/lang/Void;",
            ">;",
            "Lcom/google/android/gms/location/n;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/gms/location/o;-><init>(Lcom/google/android/gms/tasks/f;)V

    iput-object p2, p0, Lcom/google/android/gms/location/m;->b:Lcom/google/android/gms/location/n;

    return-void
.end method


# virtual methods
.method public final E()V
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/location/m;->b:Lcom/google/android/gms/location/n;

    .line 1
    invoke-interface {v0}, Lcom/google/android/gms/location/n;->zza()V

    return-void
.end method
