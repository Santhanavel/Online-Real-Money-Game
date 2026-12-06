.class final Lcom/google/firebase/crash/FirebaseCrash$b;
.super Ljava/lang/Object;

# interfaces
.implements Lcom/google/firebase/crash/FirebaseCrash$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/crash/FirebaseCrash;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final a:Ljava/lang/Object;

.field private b:Lcom/google/android/gms/internal/crash/k;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/google/firebase/crash/FirebaseCrash$b;->a:Ljava/lang/Object;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/firebase/crash/d;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/google/firebase/crash/FirebaseCrash$b;-><init>()V

    return-void
.end method

.method static synthetic a(Lcom/google/firebase/crash/FirebaseCrash$b;Lcom/google/android/gms/internal/crash/k;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/google/firebase/crash/FirebaseCrash$b;->b(Lcom/google/android/gms/internal/crash/k;)V

    return-void
.end method

.method private final b(Lcom/google/android/gms/internal/crash/k;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crash/FirebaseCrash$b;->a:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iput-object p1, p0, Lcom/google/firebase/crash/FirebaseCrash$b;->b:Lcom/google/android/gms/internal/crash/k;

    .line 3
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method


# virtual methods
.method public final g()Lcom/google/android/gms/internal/crash/k;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crash/FirebaseCrash$b;->a:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/google/firebase/crash/FirebaseCrash$b;->b:Lcom/google/android/gms/internal/crash/k;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
