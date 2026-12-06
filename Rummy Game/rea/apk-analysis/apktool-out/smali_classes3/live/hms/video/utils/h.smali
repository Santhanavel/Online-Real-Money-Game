.class public final Llive/hms/video/utils/h;
.super Ljava/lang/Object;
.source "GsonUtils.kt"


# static fields
.field public static final a:Llive/hms/video/utils/h;

.field private static final b:Lcom/google/gson/Gson;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Llive/hms/video/utils/h;

    invoke-direct {v0}, Llive/hms/video/utils/h;-><init>()V

    sput-object v0, Llive/hms/video/utils/h;->a:Llive/hms/video/utils/h;

    .line 1
    new-instance v0, Lcom/google/gson/GsonBuilder;

    invoke-direct {v0}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v0

    const-string v1, "GsonBuilder().create()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v0, Llive/hms/video/utils/h;->b:Lcom/google/gson/Gson;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lcom/google/gson/Gson;
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/utils/h;->b:Lcom/google/gson/Gson;

    return-object v0
.end method
