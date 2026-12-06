.class final Lcom/google/android/gms/measurement/internal/la;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement@@21.0.0"

# interfaces
.implements Lcom/google/android/gms/measurement/internal/h4;


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Lcom/google/android/gms/measurement/internal/ua;


# direct methods
.method constructor <init>(Lcom/google/android/gms/measurement/internal/ua;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/measurement/internal/la;->b:Lcom/google/android/gms/measurement/internal/ua;

    iput-object p2, p0, Lcom/google/android/gms/measurement/internal/la;->a:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;ILjava/lang/Throwable;[BLjava/util/Map;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/google/android/gms/measurement/internal/la;->b:Lcom/google/android/gms/measurement/internal/ua;

    iget-object p5, p0, Lcom/google/android/gms/measurement/internal/la;->a:Ljava/lang/String;

    invoke-virtual {p1, p2, p3, p4, p5}, Lcom/google/android/gms/measurement/internal/ua;->o(ILjava/lang/Throwable;[BLjava/lang/String;)V

    return-void
.end method
