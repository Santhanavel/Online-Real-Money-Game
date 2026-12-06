.class public final synthetic Lcom/google/firebase/crashlytics/internal/common/f;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/gms/tasks/a;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/tasks/f;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/tasks/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/f;->a:Lcom/google/android/gms/tasks/f;

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/f;->a:Lcom/google/android/gms/tasks/f;

    invoke-static {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/g0;->e(Lcom/google/android/gms/tasks/f;Lcom/google/android/gms/tasks/Task;)Ljava/lang/Void;

    move-result-object p1

    return-object p1
.end method
