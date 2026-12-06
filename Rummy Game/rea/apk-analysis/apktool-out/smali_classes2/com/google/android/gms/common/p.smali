.class public final synthetic Lcom/google/android/gms/common/p;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-basement@@18.0.0"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/google/android/gms/common/u;


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/String;Lcom/google/android/gms/common/u;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/google/android/gms/common/p;->a:Z

    iput-object p2, p0, Lcom/google/android/gms/common/p;->b:Ljava/lang/String;

    iput-object p3, p0, Lcom/google/android/gms/common/p;->c:Lcom/google/android/gms/common/u;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    iget-boolean v0, p0, Lcom/google/android/gms/common/p;->a:Z

    iget-object v1, p0, Lcom/google/android/gms/common/p;->b:Ljava/lang/String;

    iget-object v2, p0, Lcom/google/android/gms/common/p;->c:Lcom/google/android/gms/common/u;

    invoke-static {v0, v1, v2}, Lcom/google/android/gms/common/y;->c(ZLjava/lang/String;Lcom/google/android/gms/common/u;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
