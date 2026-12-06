.class public final Lcom/google/android/gms/tasks/g;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-tasks@@18.0.1"


# static fields
.field public static final a:Ljava/util/concurrent/Executor;

.field static final b:Ljava/util/concurrent/Executor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/tasks/e0;

    invoke-direct {v0}, Lcom/google/android/gms/tasks/e0;-><init>()V

    sput-object v0, Lcom/google/android/gms/tasks/g;->a:Ljava/util/concurrent/Executor;

    new-instance v0, Lcom/google/android/gms/tasks/d0;

    invoke-direct {v0}, Lcom/google/android/gms/tasks/d0;-><init>()V

    sput-object v0, Lcom/google/android/gms/tasks/g;->b:Ljava/util/concurrent/Executor;

    return-void
.end method
