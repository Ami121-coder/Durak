.class public interface abstract Lcom/badlogic/gdx/Net$HttpMethods;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/badlogic/gdx/Net;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "HttpMethods"
.end annotation


# static fields
.field public static final DELETE:Ljava/lang/String;

.field public static final GET:Ljava/lang/String;

.field public static final HEAD:Ljava/lang/String;

.field public static final PATCH:Ljava/lang/String;

.field public static final POST:Ljava/lang/String;

.field public static final PUT:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "\u040e"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/Net$HttpMethods;->HEAD:Ljava/lang/String;

    const-string v0, "\u040f"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/Net$HttpMethods;->DELETE:Ljava/lang/String;

    const-string v0, "\u0410"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/Net$HttpMethods;->POST:Ljava/lang/String;

    const-string v0, "\u0411"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/Net$HttpMethods;->GET:Ljava/lang/String;

    const-string v0, "\u0412"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/Net$HttpMethods;->PATCH:Ljava/lang/String;

    const-string v0, "\u0413"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/Net$HttpMethods;->PUT:Ljava/lang/String;

    return-void
.end method
