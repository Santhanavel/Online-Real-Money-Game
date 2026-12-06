.class public Lp1/c/a/c/a/a$b;
.super Lp1/c/a/c/a/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp1/c/a/c/a/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lp1/c/a/c/a/a<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/Integer;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Lp1/c/a/c/a/a;-><init>(ILjava/lang/String;Ljava/lang/Object;Lp1/c/a/c/a/d;)V

    return-void
.end method

.method private final j(Lp1/c/a/c/a/f;)Ljava/lang/Integer;
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lp1/c/a/c/a/a;->f()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lp1/c/a/c/a/a;->i()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p0}, Lp1/c/a/c/a/a;->g()I

    move-result v2

    invoke-interface {p1, v0, v1, v2}, Lp1/c/a/c/a/f;->getIntFlagValue(Ljava/lang/String;II)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    .line 2
    :catch_0
    invoke-virtual {p0}, Lp1/c/a/c/a/a;->i()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    return-object p1
.end method


# virtual methods
.method public final synthetic h(Lp1/c/a/c/a/f;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lp1/c/a/c/a/a$b;->j(Lp1/c/a/c/a/f;)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method
