.class public final synthetic Lcom/google/firebase/crashlytics/h/m/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/datatransport/d;


# static fields
.field public static final synthetic a:Lcom/google/firebase/crashlytics/h/m/a;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/firebase/crashlytics/h/m/a;

    invoke-direct {v0}, Lcom/google/firebase/crashlytics/h/m/a;-><init>()V

    sput-object v0, Lcom/google/firebase/crashlytics/h/m/a;->a:Lcom/google/firebase/crashlytics/h/m/a;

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

    check-cast p1, Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport;

    invoke-static {p1}, Lcom/google/firebase/crashlytics/h/m/c;->c(Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport;)[B

    move-result-object p1

    return-object p1
.end method
