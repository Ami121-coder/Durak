.class public final synthetic Lio/appmetrica/analytics/impl/jq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lio/appmetrica/analytics/impl/hg;

.field public final synthetic c:Lio/appmetrica/analytics/impl/rg;


# direct methods
.method public synthetic constructor <init>(Lio/appmetrica/analytics/impl/hg;Lio/appmetrica/analytics/impl/rg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/jq;->b:Lio/appmetrica/analytics/impl/hg;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/jq;->c:Lio/appmetrica/analytics/impl/rg;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/jq;->b:Lio/appmetrica/analytics/impl/hg;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/jq;->c:Lio/appmetrica/analytics/impl/rg;

    invoke-static {v0, v1}, Lio/appmetrica/analytics/impl/gg;->a(Lio/appmetrica/analytics/impl/hg;Lio/appmetrica/analytics/impl/rg;)V

    return-void
.end method
