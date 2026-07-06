.class Lq1/n$g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/Spatializer$OnSpatializerStateChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq1/n$g;->b(Lq1/n;Landroid/os/Looper;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lq1/n;

.field final synthetic b:Lq1/n$g;


# direct methods
.method constructor <init>(Lq1/n$g;Lq1/n;)V
    .locals 0

    iput-object p1, p0, Lq1/n$g$a;->b:Lq1/n$g;

    iput-object p2, p0, Lq1/n$g$a;->a:Lq1/n;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onSpatializerAvailableChanged(Landroid/media/Spatializer;Z)V
    .locals 0

    iget-object p1, p0, Lq1/n$g$a;->a:Lq1/n;

    invoke-static {p1}, Lq1/n;->A(Lq1/n;)V

    return-void
.end method

.method public onSpatializerEnabledChanged(Landroid/media/Spatializer;Z)V
    .locals 0

    iget-object p1, p0, Lq1/n$g$a;->a:Lq1/n;

    invoke-static {p1}, Lq1/n;->A(Lq1/n;)V

    return-void
.end method
