.class public final Llive/hms/video/e/u/b$a;
.super Llive/hms/video/e/u/b;
.source "FeatureFlags.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/e/u/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final b:Llive/hms/video/e/u/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/e/u/b$a;

    invoke-direct {v0}, Llive/hms/video/e/u/b$a;-><init>()V

    sput-object v0, Llive/hms/video/e/u/b$a;->b:Llive/hms/video/e/u/b$a;

    return-void
.end method

.method private constructor <init>()V
    .locals 2

    const-string v0, "subscribeDegradation"

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, v1}, Llive/hms/video/e/u/b;-><init>(Ljava/lang/String;Lkotlin/u/d/g;)V

    return-void
.end method
