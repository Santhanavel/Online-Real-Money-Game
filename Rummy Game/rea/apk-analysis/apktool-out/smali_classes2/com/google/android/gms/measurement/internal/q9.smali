.class public final synthetic Lcom/google/android/gms/measurement/internal/q9;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement@@21.0.0"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/measurement/internal/t9;

.field public final synthetic b:I

.field public final synthetic c:Lcom/google/android/gms/measurement/internal/f4;

.field public final synthetic d:Landroid/content/Intent;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/measurement/internal/t9;ILcom/google/android/gms/measurement/internal/f4;Landroid/content/Intent;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/measurement/internal/q9;->a:Lcom/google/android/gms/measurement/internal/t9;

    iput p2, p0, Lcom/google/android/gms/measurement/internal/q9;->b:I

    iput-object p3, p0, Lcom/google/android/gms/measurement/internal/q9;->c:Lcom/google/android/gms/measurement/internal/f4;

    iput-object p4, p0, Lcom/google/android/gms/measurement/internal/q9;->d:Landroid/content/Intent;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/q9;->a:Lcom/google/android/gms/measurement/internal/t9;

    iget v1, p0, Lcom/google/android/gms/measurement/internal/q9;->b:I

    iget-object v2, p0, Lcom/google/android/gms/measurement/internal/q9;->c:Lcom/google/android/gms/measurement/internal/f4;

    iget-object v3, p0, Lcom/google/android/gms/measurement/internal/q9;->d:Landroid/content/Intent;

    invoke-virtual {v0, v1, v2, v3}, Lcom/google/android/gms/measurement/internal/t9;->c(ILcom/google/android/gms/measurement/internal/f4;Landroid/content/Intent;)V

    return-void
.end method
