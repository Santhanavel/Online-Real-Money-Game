.class final Lcom/google/firebase/crash/i;
.super Ljava/lang/Object;

# interfaces
.implements Lcom/google/android/gms/common/api/internal/c$a;


# direct methods
.method constructor <init>(Lcom/google/firebase/crash/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/firebase/crash/FirebaseCrash;->a()Lcom/google/firebase/crash/FirebaseCrash;

    move-result-object v0

    xor-int/lit8 p1, p1, 0x1

    invoke-virtual {v0, p1}, Lcom/google/firebase/crash/FirebaseCrash;->f(Z)V

    return-void
.end method
