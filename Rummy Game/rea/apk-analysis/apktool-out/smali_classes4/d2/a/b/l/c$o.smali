.class Ld2/a/b/l/c$o;
.super Ljava/lang/Object;
.source "JsonWriter.java"

# interfaces
.implements Ld2/a/b/l/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld2/a/b/l/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld2/a/b/l/d<",
        "Ljava/lang/Enum<",
        "*>;>;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Ljava/lang/Appendable;Ld2/a/b/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Enum;

    invoke-virtual {p0, p1, p2, p3}, Ld2/a/b/l/c$o;->b(Ljava/lang/Enum;Ljava/lang/Appendable;Ld2/a/b/g;)V

    return-void
.end method

.method public b(Ljava/lang/Enum;Ljava/lang/Appendable;Ld2/a/b/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Enum<",
            "*>;>(TE;",
            "Ljava/lang/Appendable;",
            "Ld2/a/b/g;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    .line 2
    invoke-virtual {p3, p2, p1}, Ld2/a/b/g;->p(Ljava/lang/Appendable;Ljava/lang/String;)V

    return-void
.end method
