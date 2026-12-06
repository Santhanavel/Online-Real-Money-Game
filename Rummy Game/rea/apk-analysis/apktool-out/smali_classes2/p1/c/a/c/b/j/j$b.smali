.class abstract Lp1/c/a/c/b/j/j$b;
.super Lp1/c/a/c/b/j/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp1/c/a/c/b/j/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x408
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lp1/c/a/c/b/j/e<",
        "Lp1/c/a/c/c/d$b;",
        ">;"
    }
.end annotation


# instance fields
.field protected t:Lp1/c/a/c/b/j/f;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/common/api/d;)V
    .locals 0

    invoke-direct {p0, p1}, Lp1/c/a/c/b/j/e;-><init>(Lcom/google/android/gms/common/api/d;)V

    new-instance p1, Lp1/c/a/c/b/j/l;

    invoke-direct {p1, p0}, Lp1/c/a/c/b/j/l;-><init>(Lp1/c/a/c/b/j/j$b;)V

    iput-object p1, p0, Lp1/c/a/c/b/j/j$b;->t:Lp1/c/a/c/b/j/f;

    return-void
.end method


# virtual methods
.method protected synthetic e(Lcom/google/android/gms/common/api/Status;)Lcom/google/android/gms/common/api/i;
    .locals 2

    new-instance v0, Lp1/c/a/c/b/j/j$a;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lp1/c/a/c/b/j/j$a;-><init>(Lcom/google/android/gms/common/api/Status;Lp1/c/a/c/c/f;)V

    return-object v0
.end method
