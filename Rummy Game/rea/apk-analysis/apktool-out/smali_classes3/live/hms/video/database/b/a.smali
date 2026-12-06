.class public final Llive/hms/video/database/b/a;
.super Ljava/lang/Object;
.source "TypeConverter.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/database/b/a$a;
    }
.end annotation


# static fields
.field public static final a:Llive/hms/video/database/b/a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Llive/hms/video/database/b/a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Llive/hms/video/database/b/a$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Llive/hms/video/database/b/a;->a:Llive/hms/video/database/b/a$a;

    return-void
.end method

.method public static final a(Ljava/util/HashMap;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    sget-object v0, Llive/hms/video/database/b/a;->a:Llive/hms/video/database/b/a$a;

    invoke-virtual {v0, p0}, Llive/hms/video/database/b/a$a;->a(Ljava/util/HashMap;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Ljava/lang/String;)Ljava/util/HashMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    sget-object v0, Llive/hms/video/database/b/a;->a:Llive/hms/video/database/b/a$a;

    invoke-virtual {v0, p0}, Llive/hms/video/database/b/a$a;->b(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p0

    return-object p0
.end method
