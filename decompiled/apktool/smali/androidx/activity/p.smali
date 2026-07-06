.class public final synthetic Landroidx/activity/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroidx/activity/q;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/q;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/activity/p;->b:Landroidx/activity/q;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Landroidx/activity/p;->b:Landroidx/activity/q;

    invoke-static {v0}, Landroidx/activity/q;->a(Landroidx/activity/q;)V

    return-void
.end method
