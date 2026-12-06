.class public final synthetic Lcom/google/firebase/crashlytics/internal/model/c0/c;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/firebase/crashlytics/internal/model/c0/g$a;


# static fields
.field public static final synthetic a:Lcom/google/firebase/crashlytics/internal/model/c0/c;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/firebase/crashlytics/internal/model/c0/c;

    invoke-direct {v0}, Lcom/google/firebase/crashlytics/internal/model/c0/c;-><init>()V

    sput-object v0, Lcom/google/firebase/crashlytics/internal/model/c0/c;->a:Lcom/google/firebase/crashlytics/internal/model/c0/c;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/util/JsonReader;)Ljava/lang/Object;
    .locals 0

    invoke-static {p1}, Lcom/google/firebase/crashlytics/internal/model/c0/g;->e(Landroid/util/JsonReader;)Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport$e$d$a$b$e;

    move-result-object p1

    return-object p1
.end method
