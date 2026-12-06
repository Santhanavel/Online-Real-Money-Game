.class public final Lp1/c/a/c/b/e/e;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-cloud-messaging@@17.0.0"


# static fields
.field private static final a:Lp1/c/a/c/b/e/b;

.field private static volatile b:Lp1/c/a/c/b/e/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lp1/c/a/c/b/e/d;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lp1/c/a/c/b/e/d;-><init>(Lp1/c/a/c/b/e/c;)V

    sput-object v0, Lp1/c/a/c/b/e/e;->a:Lp1/c/a/c/b/e/b;

    sput-object v0, Lp1/c/a/c/b/e/e;->b:Lp1/c/a/c/b/e/b;

    return-void
.end method

.method public static a()Lp1/c/a/c/b/e/b;
    .locals 1

    sget-object v0, Lp1/c/a/c/b/e/e;->b:Lp1/c/a/c/b/e/b;

    return-object v0
.end method
