.class final Lp1/c/a/c/b/j/j$a;
.super Ljava/lang/Object;

# interfaces
.implements Lp1/c/a/c/c/d$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp1/c/a/c/b/j/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field private final a:Lcom/google/android/gms/common/api/Status;

.field private final b:Lp1/c/a/c/c/f;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/common/api/Status;Lp1/c/a/c/c/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp1/c/a/c/b/j/j$a;->a:Lcom/google/android/gms/common/api/Status;

    iput-object p2, p0, Lp1/c/a/c/b/j/j$a;->b:Lp1/c/a/c/c/f;

    return-void
.end method


# virtual methods
.method public final F()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lp1/c/a/c/b/j/j$a;->b:Lp1/c/a/c/c/f;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    invoke-virtual {v0}, Lp1/c/a/c/c/f;->F()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getStatus()Lcom/google/android/gms/common/api/Status;
    .locals 1

    iget-object v0, p0, Lp1/c/a/c/b/j/j$a;->a:Lcom/google/android/gms/common/api/Status;

    return-object v0
.end method
