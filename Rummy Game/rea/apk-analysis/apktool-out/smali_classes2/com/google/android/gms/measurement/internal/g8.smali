.class final Lcom/google/android/gms/measurement/internal/g8;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement-impl@@21.0.0"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/google/android/gms/measurement/internal/d8;

.field final synthetic b:Lcom/google/android/gms/measurement/internal/d8;

.field final synthetic c:J

.field final synthetic d:Z

.field final synthetic e:Lcom/google/android/gms/measurement/internal/m8;


# direct methods
.method constructor <init>(Lcom/google/android/gms/measurement/internal/m8;Lcom/google/android/gms/measurement/internal/d8;Lcom/google/android/gms/measurement/internal/d8;JZ)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/measurement/internal/g8;->e:Lcom/google/android/gms/measurement/internal/m8;

    iput-object p2, p0, Lcom/google/android/gms/measurement/internal/g8;->a:Lcom/google/android/gms/measurement/internal/d8;

    iput-object p3, p0, Lcom/google/android/gms/measurement/internal/g8;->b:Lcom/google/android/gms/measurement/internal/d8;

    iput-wide p4, p0, Lcom/google/android/gms/measurement/internal/g8;->c:J

    iput-boolean p6, p0, Lcom/google/android/gms/measurement/internal/g8;->d:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/g8;->e:Lcom/google/android/gms/measurement/internal/m8;

    iget-object v1, p0, Lcom/google/android/gms/measurement/internal/g8;->a:Lcom/google/android/gms/measurement/internal/d8;

    iget-object v2, p0, Lcom/google/android/gms/measurement/internal/g8;->b:Lcom/google/android/gms/measurement/internal/d8;

    iget-wide v3, p0, Lcom/google/android/gms/measurement/internal/g8;->c:J

    iget-boolean v5, p0, Lcom/google/android/gms/measurement/internal/g8;->d:Z

    const/4 v6, 0x0

    invoke-static/range {v0 .. v6}, Lcom/google/android/gms/measurement/internal/m8;->w(Lcom/google/android/gms/measurement/internal/m8;Lcom/google/android/gms/measurement/internal/d8;Lcom/google/android/gms/measurement/internal/d8;JZLandroid/os/Bundle;)V

    return-void
.end method
