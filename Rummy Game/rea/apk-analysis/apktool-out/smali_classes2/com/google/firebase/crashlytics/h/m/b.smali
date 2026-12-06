.class public final synthetic Lcom/google/firebase/crashlytics/h/m/b;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/datatransport/g;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/tasks/f;

.field public final synthetic b:Lcom/google/firebase/crashlytics/internal/common/s;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/tasks/f;Lcom/google/firebase/crashlytics/internal/common/s;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/crashlytics/h/m/b;->a:Lcom/google/android/gms/tasks/f;

    iput-object p2, p0, Lcom/google/firebase/crashlytics/h/m/b;->b:Lcom/google/firebase/crashlytics/internal/common/s;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Exception;)V
    .locals 2

    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/m/b;->a:Lcom/google/android/gms/tasks/f;

    iget-object v1, p0, Lcom/google/firebase/crashlytics/h/m/b;->b:Lcom/google/firebase/crashlytics/internal/common/s;

    invoke-static {v0, v1, p1}, Lcom/google/firebase/crashlytics/h/m/d;->j(Lcom/google/android/gms/tasks/f;Lcom/google/firebase/crashlytics/internal/common/s;Ljava/lang/Exception;)V

    return-void
.end method
