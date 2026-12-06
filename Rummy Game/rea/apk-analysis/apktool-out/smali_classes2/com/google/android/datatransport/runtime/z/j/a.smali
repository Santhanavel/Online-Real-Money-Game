.class public final synthetic Lcom/google/android/datatransport/runtime/z/j/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/datatransport/runtime/z/j/r0$b;


# static fields
.field public static final synthetic a:Lcom/google/android/datatransport/runtime/z/j/a;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/android/datatransport/runtime/z/j/a;

    invoke-direct {v0}, Lcom/google/android/datatransport/runtime/z/j/a;-><init>()V

    sput-object v0, Lcom/google/android/datatransport/runtime/z/j/a;->a:Lcom/google/android/datatransport/runtime/z/j/a;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Landroid/database/Cursor;

    invoke-static {p1}, Lcom/google/android/datatransport/runtime/z/j/r0;->r0(Landroid/database/Cursor;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
