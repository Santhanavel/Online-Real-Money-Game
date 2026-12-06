.class public final Lp1/c/a/c/b/d/i;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-base@@18.0.1"


# static fields
.field private static final a:Lp1/c/a/c/b/d/f;

.field private static volatile b:Lp1/c/a/c/b/d/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lp1/c/a/c/b/d/h;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lp1/c/a/c/b/d/h;-><init>(Lp1/c/a/c/b/d/g;)V

    sput-object v0, Lp1/c/a/c/b/d/i;->a:Lp1/c/a/c/b/d/f;

    sput-object v0, Lp1/c/a/c/b/d/i;->b:Lp1/c/a/c/b/d/f;

    return-void
.end method

.method public static a()Lp1/c/a/c/b/d/f;
    .locals 1

    sget-object v0, Lp1/c/a/c/b/d/i;->b:Lp1/c/a/c/b/d/f;

    return-object v0
.end method
