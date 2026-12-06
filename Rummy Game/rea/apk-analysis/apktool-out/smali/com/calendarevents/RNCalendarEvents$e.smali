.class Lcom/calendarevents/RNCalendarEvents$e;
.super Ljava/lang/Object;
.source "RNCalendarEvents.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/calendarevents/RNCalendarEvents;->findAllEvents(Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/bridge/Dynamic;

.field final synthetic b:Lcom/facebook/react/bridge/Dynamic;

.field final synthetic c:Lcom/facebook/react/bridge/ReadableArray;

.field final synthetic d:Lcom/facebook/react/bridge/Promise;

.field final synthetic e:Lcom/calendarevents/RNCalendarEvents;


# direct methods
.method constructor <init>(Lcom/calendarevents/RNCalendarEvents;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/calendarevents/RNCalendarEvents$e;->e:Lcom/calendarevents/RNCalendarEvents;

    iput-object p2, p0, Lcom/calendarevents/RNCalendarEvents$e;->a:Lcom/facebook/react/bridge/Dynamic;

    iput-object p3, p0, Lcom/calendarevents/RNCalendarEvents$e;->b:Lcom/facebook/react/bridge/Dynamic;

    iput-object p4, p0, Lcom/calendarevents/RNCalendarEvents$e;->c:Lcom/facebook/react/bridge/ReadableArray;

    iput-object p5, p0, Lcom/calendarevents/RNCalendarEvents$e;->d:Lcom/facebook/react/bridge/Promise;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/calendarevents/RNCalendarEvents$e;->e:Lcom/calendarevents/RNCalendarEvents;

    iget-object v1, p0, Lcom/calendarevents/RNCalendarEvents$e;->a:Lcom/facebook/react/bridge/Dynamic;

    iget-object v2, p0, Lcom/calendarevents/RNCalendarEvents$e;->b:Lcom/facebook/react/bridge/Dynamic;

    iget-object v3, p0, Lcom/calendarevents/RNCalendarEvents$e;->c:Lcom/facebook/react/bridge/ReadableArray;

    invoke-static {v0, v1, v2, v3}, Lcom/calendarevents/RNCalendarEvents;->access$400(Lcom/calendarevents/RNCalendarEvents;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/ReadableArray;)Lcom/facebook/react/bridge/WritableNativeArray;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/calendarevents/RNCalendarEvents$e;->d:Lcom/facebook/react/bridge/Promise;

    invoke-interface {v1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method
