.class public Lkotlin/u/d/y;
.super Ljava/lang/Object;
.source "Reflection.java"


# static fields
.field private static final a:Lkotlin/u/d/z;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v0, 0x0

    :try_start_0
    const-string v1, "kotlin.reflect.jvm.internal.ReflectionFactoryImpl"

    .line 1
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 2
    invoke-virtual {v1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/u/d/z;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v0, v1

    goto :goto_0

    :catch_0
    nop

    :goto_0
    if-eqz v0, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    new-instance v0, Lkotlin/u/d/z;

    invoke-direct {v0}, Lkotlin/u/d/z;-><init>()V

    :goto_1
    sput-object v0, Lkotlin/u/d/y;->a:Lkotlin/u/d/z;

    return-void
.end method

.method public static a(Lkotlin/u/d/i;)Lkotlin/reflect/d;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/u/d/y;->a:Lkotlin/u/d/z;

    invoke-virtual {v0, p0}, Lkotlin/u/d/z;->a(Lkotlin/u/d/i;)Lkotlin/reflect/d;

    return-object p0
.end method

.method public static b(Ljava/lang/Class;)Lkotlin/reflect/b;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/u/d/y;->a:Lkotlin/u/d/z;

    invoke-virtual {v0, p0}, Lkotlin/u/d/z;->b(Ljava/lang/Class;)Lkotlin/reflect/b;

    move-result-object p0

    return-object p0
.end method

.method public static c(Ljava/lang/Class;)Lkotlin/reflect/c;
    .locals 2

    .line 1
    sget-object v0, Lkotlin/u/d/y;->a:Lkotlin/u/d/z;

    const-string v1, ""

    invoke-virtual {v0, p0, v1}, Lkotlin/u/d/z;->c(Ljava/lang/Class;Ljava/lang/String;)Lkotlin/reflect/c;

    move-result-object p0

    return-object p0
.end method

.method public static d(Lkotlin/u/d/n;)Lkotlin/reflect/e;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/u/d/y;->a:Lkotlin/u/d/z;

    invoke-virtual {v0, p0}, Lkotlin/u/d/z;->d(Lkotlin/u/d/n;)Lkotlin/reflect/e;

    return-object p0
.end method

.method public static e(Lkotlin/u/d/r;)Lkotlin/reflect/f;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/u/d/y;->a:Lkotlin/u/d/z;

    invoke-virtual {v0, p0}, Lkotlin/u/d/z;->e(Lkotlin/u/d/r;)Lkotlin/reflect/f;

    return-object p0
.end method

.method public static f(Lkotlin/u/d/h;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/u/d/y;->a:Lkotlin/u/d/z;

    invoke-virtual {v0, p0}, Lkotlin/u/d/z;->f(Lkotlin/u/d/h;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static g(Lkotlin/u/d/m;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/u/d/y;->a:Lkotlin/u/d/z;

    invoke-virtual {v0, p0}, Lkotlin/u/d/z;->g(Lkotlin/u/d/m;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
