.class Ld2/a/b/l/c$k;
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
        "Ld2/a/b/f;",
        ">;"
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
    check-cast p1, Ld2/a/b/f;

    invoke-virtual {p0, p1, p2, p3}, Ld2/a/b/l/c$k;->b(Ld2/a/b/f;Ljava/lang/Appendable;Ld2/a/b/g;)V

    return-void
.end method

.method public b(Ld2/a/b/f;Ljava/lang/Appendable;Ld2/a/b/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Ld2/a/b/f;",
            ">(TE;",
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
    invoke-interface {p1, p2, p3}, Ld2/a/b/f;->a(Ljava/lang/Appendable;Ld2/a/b/g;)V

    return-void
.end method
