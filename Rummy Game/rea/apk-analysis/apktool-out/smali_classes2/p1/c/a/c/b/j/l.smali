.class final Lp1/c/a/c/b/j/l;
.super Lp1/c/a/c/b/j/d;


# instance fields
.field private final synthetic a:Lp1/c/a/c/b/j/j$b;


# direct methods
.method constructor <init>(Lp1/c/a/c/b/j/j$b;)V
    .locals 0

    iput-object p1, p0, Lp1/c/a/c/b/j/l;->a:Lp1/c/a/c/b/j/j$b;

    invoke-direct {p0}, Lp1/c/a/c/b/j/d;-><init>()V

    return-void
.end method


# virtual methods
.method public final B(Lcom/google/android/gms/common/api/Status;Lp1/c/a/c/c/f;)V
    .locals 2

    iget-object v0, p0, Lp1/c/a/c/b/j/l;->a:Lp1/c/a/c/b/j/j$b;

    new-instance v1, Lp1/c/a/c/b/j/j$a;

    invoke-direct {v1, p1, p2}, Lp1/c/a/c/b/j/j$a;-><init>(Lcom/google/android/gms/common/api/Status;Lp1/c/a/c/c/f;)V

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->i(Lcom/google/android/gms/common/api/i;)V

    return-void
.end method
