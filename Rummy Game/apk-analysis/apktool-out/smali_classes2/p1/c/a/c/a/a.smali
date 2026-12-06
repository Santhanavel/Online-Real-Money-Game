.class public abstract Lp1/c/a/c/a/a;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp1/c/a/c/a/a$d;,
        Lp1/c/a/c/a/a$c;,
        Lp1/c/a/c/a/a$b;,
        Lp1/c/a/c/a/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final a:I

.field private final b:Ljava/lang/String;

.field private final c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(ILjava/lang/String;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lp1/c/a/c/a/a;->a:I

    .line 3
    iput-object p2, p0, Lp1/c/a/c/a/a;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lp1/c/a/c/a/a;->c:Ljava/lang/Object;

    .line 5
    invoke-static {}, Lp1/c/a/c/a/c;->a()Lp1/c/a/c/a/b;

    move-result-object p1

    invoke-virtual {p1, p0}, Lp1/c/a/c/a/b;->b(Lp1/c/a/c/a/a;)V

    return-void
.end method

.method synthetic constructor <init>(ILjava/lang/String;Ljava/lang/Object;Lp1/c/a/c/a/d;)V
    .locals 0

    .line 6
    invoke-direct {p0, p1, p2, p3}, Lp1/c/a/c/a/a;-><init>(ILjava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public static a(ILjava/lang/String;Ljava/lang/Boolean;)Lp1/c/a/c/a/a$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Lp1/c/a/c/a/a$a;

    invoke-direct {v0, p0, p1, p2}, Lp1/c/a/c/a/a$a;-><init>(ILjava/lang/String;Ljava/lang/Boolean;)V

    return-object v0
.end method

.method public static b(ILjava/lang/String;I)Lp1/c/a/c/a/a$b;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Lp1/c/a/c/a/a$b;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-direct {v0, p0, p1, p2}, Lp1/c/a/c/a/a$b;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    return-object v0
.end method

.method public static c(ILjava/lang/String;J)Lp1/c/a/c/a/a$c;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Lp1/c/a/c/a/a$c;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-direct {v0, p0, p1, p2}, Lp1/c/a/c/a/a$c;-><init>(ILjava/lang/String;Ljava/lang/Long;)V

    return-object v0
.end method

.method public static d(ILjava/lang/String;Ljava/lang/String;)Lp1/c/a/c/a/a$d;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Lp1/c/a/c/a/a$d;

    invoke-direct {v0, p0, p1, p2}, Lp1/c/a/c/a/a$d;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public e()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lp1/c/a/c/a/c;->c()Lp1/c/a/c/a/e;

    move-result-object v0

    invoke-virtual {v0, p0}, Lp1/c/a/c/a/e;->b(Lp1/c/a/c/a/a;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lp1/c/a/c/a/a;->b:Ljava/lang/String;

    return-object v0
.end method

.method public final g()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lp1/c/a/c/a/a;->a:I

    return v0
.end method

.method protected abstract h(Lp1/c/a/c/a/f;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/c/a/c/a/f;",
            ")TT;"
        }
    .end annotation
.end method

.method public final i()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lp1/c/a/c/a/a;->c:Ljava/lang/Object;

    return-object v0
.end method
