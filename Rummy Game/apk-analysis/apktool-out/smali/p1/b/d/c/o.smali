.class public Lp1/b/d/c/o;
.super Ljava/lang/Object;
.source "Suppliers.java"


# static fields
.field public static final a:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp1/b/d/c/o$b;

    invoke-direct {v0}, Lp1/b/d/c/o$b;-><init>()V

    sput-object v0, Lp1/b/d/c/o;->a:Lp1/b/d/c/n;

    return-void
.end method

.method public static a(Ljava/lang/Object;)Lp1/b/d/c/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Lp1/b/d/c/n<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lp1/b/d/c/o$a;

    invoke-direct {v0, p0}, Lp1/b/d/c/o$a;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method
