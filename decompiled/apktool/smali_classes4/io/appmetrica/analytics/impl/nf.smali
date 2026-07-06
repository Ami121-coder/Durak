.class public final Lio/appmetrica/analytics/impl/nf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Ri;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Ye;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->y()Lio/appmetrica/analytics/impl/Ye;

    move-result-object v0

    invoke-direct {p0, v0}, Lio/appmetrica/analytics/impl/nf;-><init>(Lio/appmetrica/analytics/impl/Ye;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Ye;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/nf;->a:Lio/appmetrica/analytics/impl/Ye;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/nf;->a:Lio/appmetrica/analytics/impl/Ye;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Ye;->i()Z

    move-result v0

    return v0
.end method

.method public final b()V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/nf;->a:Lio/appmetrica/analytics/impl/Ye;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Ye;->h()Lio/appmetrica/analytics/impl/Ye;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/We;->b()V

    return-void
.end method
