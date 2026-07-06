.class public final synthetic Lio/appmetrica/analytics/impl/eq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lio/appmetrica/analytics/impl/cd;

.field public final synthetic c:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lio/appmetrica/analytics/impl/cd;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/eq;->b:Lio/appmetrica/analytics/impl/cd;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/eq;->c:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/eq;->b:Lio/appmetrica/analytics/impl/cd;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/eq;->c:Ljava/util/List;

    invoke-static {v0, v1}, Lio/appmetrica/analytics/impl/cd;->a(Lio/appmetrica/analytics/impl/cd;Ljava/util/List;)V

    return-void
.end method
