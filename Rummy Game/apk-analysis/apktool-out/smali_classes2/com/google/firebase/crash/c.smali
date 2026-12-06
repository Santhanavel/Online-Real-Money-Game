.class final synthetic Lcom/google/firebase/crash/c;
.super Ljava/lang/Object;

# interfaces
.implements Lcom/google/android/gms/tasks/d;


# instance fields
.field private final a:Lcom/google/firebase/crash/FirebaseCrash;

.field private final b:Z

.field private final c:Z


# direct methods
.method constructor <init>(Lcom/google/firebase/crash/FirebaseCrash;ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/crash/c;->a:Lcom/google/firebase/crash/FirebaseCrash;

    iput-boolean p2, p0, Lcom/google/firebase/crash/c;->b:Z

    iput-boolean p3, p0, Lcom/google/firebase/crash/c;->c:Z

    return-void
.end method


# virtual methods
.method public final onSuccess(Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, Lcom/google/firebase/crash/c;->a:Lcom/google/firebase/crash/FirebaseCrash;

    iget-boolean v1, p0, Lcom/google/firebase/crash/c;->b:Z

    iget-boolean v2, p0, Lcom/google/firebase/crash/c;->c:Z

    check-cast p1, Ljava/lang/Void;

    invoke-virtual {v0, v1, v2, p1}, Lcom/google/firebase/crash/FirebaseCrash;->h(ZZLjava/lang/Void;)V

    return-void
.end method
