.class public final Lp1/c/a/c/b/h/b;
.super Ljava/lang/Object;


# static fields
.field private static volatile a:Lp1/c/a/c/b/h/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lp1/c/a/c/b/h/d;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lp1/c/a/c/b/h/d;-><init>(Lp1/c/a/c/b/h/c;)V

    .line 2
    sput-object v0, Lp1/c/a/c/b/h/b;->a:Lp1/c/a/c/b/h/a;

    return-void
.end method

.method public static a()Lp1/c/a/c/b/h/a;
    .locals 1

    .line 1
    sget-object v0, Lp1/c/a/c/b/h/b;->a:Lp1/c/a/c/b/h/a;

    return-object v0
.end method
