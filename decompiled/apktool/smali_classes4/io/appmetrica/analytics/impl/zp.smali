.class public final synthetic Lio/appmetrica/analytics/impl/zp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/ae;


# instance fields
.field public final synthetic a:Lio/appmetrica/analytics/impl/Vk;

.field public final synthetic b:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Lio/appmetrica/analytics/impl/Vk;Landroid/app/Activity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/zp;->a:Lio/appmetrica/analytics/impl/Vk;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/zp;->b:Landroid/app/Activity;

    return-void
.end method


# virtual methods
.method public final consume(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/zp;->a:Lio/appmetrica/analytics/impl/Vk;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/zp;->b:Landroid/app/Activity;

    check-cast p1, Lio/appmetrica/analytics/impl/ic;

    invoke-virtual {v0, v1, p1}, Lio/appmetrica/analytics/impl/Vk;->a(Landroid/app/Activity;Lio/appmetrica/analytics/impl/ic;)V

    return-void
.end method
