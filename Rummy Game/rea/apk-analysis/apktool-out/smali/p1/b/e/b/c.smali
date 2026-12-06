.class public Lp1/b/e/b/c;
.super Ljava/lang/Object;
.source "PrinterHolder.java"


# static fields
.field private static a:Lp1/b/e/b/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lp1/b/e/b/a;->a:Lp1/b/e/b/a;

    sput-object v0, Lp1/b/e/b/c;->a:Lp1/b/e/b/b;

    return-void
.end method

.method public static a()Lp1/b/e/b/b;
    .locals 1

    .line 1
    sget-object v0, Lp1/b/e/b/c;->a:Lp1/b/e/b/b;

    return-object v0
.end method
