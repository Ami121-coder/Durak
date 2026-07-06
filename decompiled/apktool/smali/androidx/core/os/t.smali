.class public abstract Landroidx/core/os/t;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Le7/c;)Landroid/os/OutcomeReceiver;
    .locals 1

    new-instance v0, Landroidx/core/os/ContinuationOutcomeReceiver;

    invoke-direct {v0, p0}, Landroidx/core/os/ContinuationOutcomeReceiver;-><init>(Le7/c;)V

    invoke-static {v0}, Landroidx/core/os/s;->a(Ljava/lang/Object;)Landroid/os/OutcomeReceiver;

    move-result-object p0

    return-object p0
.end method
