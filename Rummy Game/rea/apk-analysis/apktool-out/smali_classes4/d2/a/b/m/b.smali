.class public abstract Ld2/a/b/m/b;
.super Ld2/a/b/m/f;
.source "BeansMapper.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ld2/a/b/m/f<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static c:Ld2/a/b/m/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld2/a/b/m/f<",
            "Ljava/util/Date;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ld2/a/b/m/b$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ld2/a/b/m/b$a;-><init>(Ld2/a/b/m/e;)V

    sput-object v0, Ld2/a/b/m/b;->c:Ld2/a/b/m/f;

    return-void
.end method
