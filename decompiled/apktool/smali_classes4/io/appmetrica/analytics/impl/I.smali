.class public final Lio/appmetrica/analytics/impl/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/Savable;


# instance fields
.field public final synthetic a:Lio/appmetrica/analytics/impl/J;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/J;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/I;->a:Lio/appmetrica/analytics/impl/J;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Boolean;
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/I;->a:Lio/appmetrica/analytics/impl/J;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/J;->a:Lio/appmetrica/analytics/impl/Ye;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ye;->a(Z)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final a(Z)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/I;->a:Lio/appmetrica/analytics/impl/J;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/J;->a:Lio/appmetrica/analytics/impl/Ye;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Ye;->e(Z)V

    return-void
.end method

.method public final bridge synthetic getValue()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/I;->a()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic setValue(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/I;->a(Z)V

    return-void
.end method
