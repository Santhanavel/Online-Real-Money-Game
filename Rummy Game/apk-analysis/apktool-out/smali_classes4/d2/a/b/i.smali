.class public Ld2/a/b/i;
.super Ljava/lang/Object;
.source "JSONValue.java"


# static fields
.field public static a:Ld2/a/b/g;

.field public static final b:Ld2/a/b/l/c;

.field public static final c:Ld2/a/b/m/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Ld2/a/b/g;->h:Ld2/a/b/g;

    sput-object v0, Ld2/a/b/i;->a:Ld2/a/b/g;

    .line 2
    new-instance v0, Ld2/a/b/l/c;

    invoke-direct {v0}, Ld2/a/b/l/c;-><init>()V

    sput-object v0, Ld2/a/b/i;->b:Ld2/a/b/l/c;

    .line 3
    new-instance v0, Ld2/a/b/m/e;

    invoke-direct {v0}, Ld2/a/b/m/e;-><init>()V

    sput-object v0, Ld2/a/b/i;->c:Ld2/a/b/m/e;

    return-void
.end method

.method public static a(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Ld2/a/b/i;->a:Ld2/a/b/g;

    invoke-static {p0, v0}, Ld2/a/b/i;->b(Ljava/lang/String;Ld2/a/b/g;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static b(Ljava/lang/String;Ld2/a/b/g;)Ljava/lang/String;
    .locals 1

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 1
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    invoke-virtual {p1, p0, v0}, Ld2/a/b/g;->f(Ljava/lang/String;Ljava/lang/Appendable;)V

    .line 3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static c(Ljava/lang/String;Ljava/lang/Appendable;Ld2/a/b/g;)V
    .locals 0

    if-nez p0, :cond_0

    return-void

    .line 1
    :cond_0
    invoke-virtual {p2, p0, p1}, Ld2/a/b/g;->f(Ljava/lang/String;Ljava/lang/Appendable;)V

    return-void
.end method

.method public static d(Ljava/lang/Object;Ljava/lang/Appendable;Ld2/a/b/g;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-nez p0, :cond_0

    const-string p0, "null"

    .line 1
    invoke-interface {p1, p0}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    return-void

    .line 2
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    .line 3
    sget-object v1, Ld2/a/b/i;->b:Ld2/a/b/l/c;

    invoke-virtual {v1, v0}, Ld2/a/b/l/c;->a(Ljava/lang/Class;)Ld2/a/b/l/d;

    move-result-object v1

    if-nez v1, :cond_3

    .line 4
    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 5
    sget-object v1, Ld2/a/b/l/c;->k:Ld2/a/b/l/d;

    goto :goto_0

    .line 6
    :cond_1
    sget-object v1, Ld2/a/b/i;->b:Ld2/a/b/l/c;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v1, v2}, Ld2/a/b/l/c;->b(Ljava/lang/Class;)Ld2/a/b/l/d;

    move-result-object v1

    if-nez v1, :cond_2

    .line 7
    sget-object v1, Ld2/a/b/l/c;->j:Ld2/a/b/l/d;

    .line 8
    :cond_2
    :goto_0
    sget-object v2, Ld2/a/b/i;->b:Ld2/a/b/l/c;

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Class;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    invoke-virtual {v2, v1, v3}, Ld2/a/b/l/c;->d(Ld2/a/b/l/d;[Ljava/lang/Class;)V

    .line 9
    :cond_3
    invoke-interface {v1, p0, p1, p2}, Ld2/a/b/l/d;->a(Ljava/lang/Object;Ljava/lang/Appendable;Ld2/a/b/g;)V

    return-void
.end method
