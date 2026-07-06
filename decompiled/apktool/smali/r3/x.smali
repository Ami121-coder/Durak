.class public abstract Lr3/x;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:Lr3/a$b;

.field public static final B:Lr3/a$b;

.field public static final C:Lr3/a$d;

.field public static final D:Lr3/a$b;

.field public static final E:Lr3/a$b;

.field public static final F:Lr3/a$b;

.field public static final G:Lr3/a$b;

.field public static final H:Lr3/a$e;

.field public static final I:Lr3/a$e;

.field public static final J:Lr3/a$h;

.field public static final K:Lr3/a$h;

.field public static final L:Lr3/a$g;

.field public static final M:Lr3/s$b;

.field public static final N:Lr3/s$a;

.field public static final O:Lr3/a$h;

.field public static final P:Lr3/a$i;

.field public static final Q:Lr3/a$d;

.field public static final R:Lr3/a$d;

.field public static final S:Lr3/a$h;

.field public static final T:Lr3/a$d;

.field public static final U:Lr3/a$d;

.field public static final V:Lr3/a$d;

.field public static final W:Lr3/a$d;

.field public static final X:Lr3/a$d;

.field public static final Y:Lr3/a$d;

.field public static final Z:Lr3/a$d;

.field public static final a:Lr3/a$b;

.field public static final a0:Lr3/a$d;

.field public static final b:Lr3/a$b;

.field public static final b0:Lr3/a$d;

.field public static final c:Lr3/a$e;

.field public static final c0:Lr3/a$d;

.field public static final d:Lr3/a$c;

.field public static final d0:Lr3/a$d;

.field public static final e:Lr3/a$f;

.field public static final e0:Lr3/a$d;

.field public static final f:Lr3/a$f;

.field public static final f0:Lr3/a$d;

.field public static final g:Lr3/a$f;

.field public static final g0:Lr3/a$d;

.field public static final h:Lr3/a$f;

.field public static final h0:Lr3/a$d;

.field public static final i:Lr3/a$f;

.field public static final i0:Lr3/a$d;

.field public static final j:Lr3/a$f;

.field public static final k:Lr3/a$c;

.field public static final l:Lr3/a$c;

.field public static final m:Lr3/a$c;

.field public static final n:Lr3/a$c;

.field public static final o:Lr3/a$c;

.field public static final p:Lr3/a$c;

.field public static final q:Lr3/a$b;

.field public static final r:Lr3/a$b;

.field public static final s:Lr3/a$c;

.field public static final t:Lr3/a$f;

.field public static final u:Lr3/a$c;

.field public static final v:Lr3/a$b;

.field public static final w:Lr3/a$b;

.field public static final x:Lr3/a$f;

.field public static final y:Lr3/a$f;

.field public static final z:Lr3/a$f;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lr3/a$b;

    const-string v1, "VISUAL_STATE_CALLBACK"

    invoke-direct {v0, v1, v1}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->a:Lr3/a$b;

    new-instance v0, Lr3/a$b;

    const-string v1, "OFF_SCREEN_PRERASTER"

    invoke-direct {v0, v1, v1}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->b:Lr3/a$b;

    new-instance v0, Lr3/a$e;

    const-string v1, "SAFE_BROWSING_ENABLE"

    invoke-direct {v0, v1, v1}, Lr3/a$e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->c:Lr3/a$e;

    new-instance v0, Lr3/a$c;

    const-string v1, "DISABLED_ACTION_MODE_MENU_ITEMS"

    invoke-direct {v0, v1, v1}, Lr3/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->d:Lr3/a$c;

    new-instance v0, Lr3/a$f;

    const-string v1, "START_SAFE_BROWSING"

    invoke-direct {v0, v1, v1}, Lr3/a$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->e:Lr3/a$f;

    new-instance v0, Lr3/a$f;

    const-string v1, "SAFE_BROWSING_WHITELIST"

    invoke-direct {v0, v1, v1}, Lr3/a$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->f:Lr3/a$f;

    new-instance v0, Lr3/a$f;

    const-string v2, "SAFE_BROWSING_ALLOWLIST"

    invoke-direct {v0, v1, v2}, Lr3/a$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->g:Lr3/a$f;

    new-instance v0, Lr3/a$f;

    invoke-direct {v0, v2, v1}, Lr3/a$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->h:Lr3/a$f;

    new-instance v0, Lr3/a$f;

    invoke-direct {v0, v2, v2}, Lr3/a$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->i:Lr3/a$f;

    new-instance v0, Lr3/a$f;

    const-string v1, "SAFE_BROWSING_PRIVACY_POLICY_URL"

    invoke-direct {v0, v1, v1}, Lr3/a$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->j:Lr3/a$f;

    new-instance v0, Lr3/a$c;

    const-string v1, "SERVICE_WORKER_BASIC_USAGE"

    invoke-direct {v0, v1, v1}, Lr3/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->k:Lr3/a$c;

    new-instance v0, Lr3/a$c;

    const-string v1, "SERVICE_WORKER_CACHE_MODE"

    invoke-direct {v0, v1, v1}, Lr3/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->l:Lr3/a$c;

    new-instance v0, Lr3/a$c;

    const-string v1, "SERVICE_WORKER_CONTENT_ACCESS"

    invoke-direct {v0, v1, v1}, Lr3/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->m:Lr3/a$c;

    new-instance v0, Lr3/a$c;

    const-string v1, "SERVICE_WORKER_FILE_ACCESS"

    invoke-direct {v0, v1, v1}, Lr3/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->n:Lr3/a$c;

    new-instance v0, Lr3/a$c;

    const-string v1, "SERVICE_WORKER_BLOCK_NETWORK_LOADS"

    invoke-direct {v0, v1, v1}, Lr3/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->o:Lr3/a$c;

    new-instance v0, Lr3/a$c;

    const-string v1, "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST"

    invoke-direct {v0, v1, v1}, Lr3/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->p:Lr3/a$c;

    new-instance v0, Lr3/a$b;

    const-string v1, "RECEIVE_WEB_RESOURCE_ERROR"

    invoke-direct {v0, v1, v1}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->q:Lr3/a$b;

    new-instance v0, Lr3/a$b;

    const-string v1, "RECEIVE_HTTP_ERROR"

    invoke-direct {v0, v1, v1}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->r:Lr3/a$b;

    new-instance v0, Lr3/a$c;

    const-string v1, "SHOULD_OVERRIDE_WITH_REDIRECTS"

    invoke-direct {v0, v1, v1}, Lr3/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->s:Lr3/a$c;

    new-instance v0, Lr3/a$f;

    const-string v1, "SAFE_BROWSING_HIT"

    invoke-direct {v0, v1, v1}, Lr3/a$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->t:Lr3/a$f;

    new-instance v0, Lr3/a$c;

    const-string v1, "WEB_RESOURCE_REQUEST_IS_REDIRECT"

    invoke-direct {v0, v1, v1}, Lr3/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->u:Lr3/a$c;

    new-instance v0, Lr3/a$b;

    const-string v1, "WEB_RESOURCE_ERROR_GET_DESCRIPTION"

    invoke-direct {v0, v1, v1}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->v:Lr3/a$b;

    new-instance v0, Lr3/a$b;

    const-string v1, "WEB_RESOURCE_ERROR_GET_CODE"

    invoke-direct {v0, v1, v1}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->w:Lr3/a$b;

    new-instance v0, Lr3/a$f;

    const-string v1, "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY"

    invoke-direct {v0, v1, v1}, Lr3/a$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->x:Lr3/a$f;

    new-instance v0, Lr3/a$f;

    const-string v1, "SAFE_BROWSING_RESPONSE_PROCEED"

    const-string v2, "SAFE_BROWSING_RESPONSE_PROCEED"

    invoke-direct {v0, v1, v2}, Lr3/a$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->y:Lr3/a$f;

    new-instance v0, Lr3/a$f;

    const-string v1, "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL"

    const-string v2, "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL"

    invoke-direct {v0, v1, v2}, Lr3/a$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->z:Lr3/a$f;

    new-instance v0, Lr3/a$b;

    const-string v1, "WEB_MESSAGE_PORT_POST_MESSAGE"

    const-string v2, "WEB_MESSAGE_PORT_POST_MESSAGE"

    invoke-direct {v0, v1, v2}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->A:Lr3/a$b;

    new-instance v0, Lr3/a$b;

    const-string v1, "WEB_MESSAGE_PORT_CLOSE"

    const-string v2, "WEB_MESSAGE_PORT_CLOSE"

    invoke-direct {v0, v1, v2}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->B:Lr3/a$b;

    new-instance v0, Lr3/a$d;

    const-string v1, "WEB_MESSAGE_ARRAY_BUFFER"

    const-string v2, "WEB_MESSAGE_ARRAY_BUFFER"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->C:Lr3/a$d;

    new-instance v0, Lr3/a$b;

    const-string v1, "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK"

    const-string v2, "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK"

    invoke-direct {v0, v1, v2}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->D:Lr3/a$b;

    new-instance v0, Lr3/a$b;

    const-string v1, "CREATE_WEB_MESSAGE_CHANNEL"

    const-string v2, "CREATE_WEB_MESSAGE_CHANNEL"

    invoke-direct {v0, v1, v2}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->E:Lr3/a$b;

    new-instance v0, Lr3/a$b;

    const-string v1, "POST_WEB_MESSAGE"

    const-string v2, "POST_WEB_MESSAGE"

    invoke-direct {v0, v1, v2}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->F:Lr3/a$b;

    new-instance v0, Lr3/a$b;

    const-string v1, "WEB_MESSAGE_CALLBACK_ON_MESSAGE"

    const-string v2, "WEB_MESSAGE_CALLBACK_ON_MESSAGE"

    invoke-direct {v0, v1, v2}, Lr3/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->G:Lr3/a$b;

    new-instance v0, Lr3/a$e;

    const-string v1, "GET_WEB_VIEW_CLIENT"

    const-string v2, "GET_WEB_VIEW_CLIENT"

    invoke-direct {v0, v1, v2}, Lr3/a$e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->H:Lr3/a$e;

    new-instance v0, Lr3/a$e;

    const-string v1, "GET_WEB_CHROME_CLIENT"

    const-string v2, "GET_WEB_CHROME_CLIENT"

    invoke-direct {v0, v1, v2}, Lr3/a$e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->I:Lr3/a$e;

    new-instance v0, Lr3/a$h;

    const-string v1, "GET_WEB_VIEW_RENDERER"

    const-string v2, "GET_WEB_VIEW_RENDERER"

    invoke-direct {v0, v1, v2}, Lr3/a$h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->J:Lr3/a$h;

    new-instance v0, Lr3/a$h;

    const-string v1, "WEB_VIEW_RENDERER_TERMINATE"

    const-string v2, "WEB_VIEW_RENDERER_TERMINATE"

    invoke-direct {v0, v1, v2}, Lr3/a$h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->K:Lr3/a$h;

    new-instance v0, Lr3/a$g;

    const-string v1, "TRACING_CONTROLLER_BASIC_USAGE"

    const-string v2, "TRACING_CONTROLLER_BASIC_USAGE"

    invoke-direct {v0, v1, v2}, Lr3/a$g;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->L:Lr3/a$g;

    new-instance v0, Lr3/s$b;

    const-string v1, "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX"

    const-string v2, "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX"

    invoke-direct {v0, v1, v2}, Lr3/s$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->M:Lr3/s$b;

    new-instance v0, Lr3/s$a;

    const-string v1, "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS"

    const-string v2, "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH"

    invoke-direct {v0, v1, v2}, Lr3/s$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->N:Lr3/s$a;

    new-instance v0, Lr3/a$h;

    const-string v1, "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE"

    const-string v2, "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE"

    invoke-direct {v0, v1, v2}, Lr3/a$h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->O:Lr3/a$h;

    new-instance v0, Lr3/x$a;

    const-string v1, "ALGORITHMIC_DARKENING"

    const-string v2, "ALGORITHMIC_DARKENING"

    invoke-direct {v0, v1, v2}, Lr3/x$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->P:Lr3/a$i;

    new-instance v0, Lr3/a$d;

    const-string v1, "PROXY_OVERRIDE"

    const-string v2, "PROXY_OVERRIDE:3"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->Q:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "MULTI_PROCESS"

    const-string v2, "MULTI_PROCESS_QUERY"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->R:Lr3/a$d;

    new-instance v0, Lr3/a$h;

    const-string v1, "FORCE_DARK"

    const-string v2, "FORCE_DARK"

    invoke-direct {v0, v1, v2}, Lr3/a$h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->S:Lr3/a$h;

    new-instance v0, Lr3/a$d;

    const-string v1, "FORCE_DARK_STRATEGY"

    const-string v2, "FORCE_DARK_BEHAVIOR"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->T:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "WEB_MESSAGE_LISTENER"

    const-string v2, "WEB_MESSAGE_LISTENER"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->U:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "DOCUMENT_START_SCRIPT"

    const-string v2, "DOCUMENT_START_SCRIPT:1"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->V:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "PROXY_OVERRIDE_REVERSE_BYPASS"

    const-string v2, "PROXY_OVERRIDE_REVERSE_BYPASS"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->W:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "GET_VARIATIONS_HEADER"

    const-string v2, "GET_VARIATIONS_HEADER"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->X:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY"

    const-string v2, "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->Y:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "GET_COOKIE_INFO"

    const-string v2, "GET_COOKIE_INFO"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->Z:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "REQUESTED_WITH_HEADER_ALLOW_LIST"

    const-string v2, "REQUESTED_WITH_HEADER_ALLOW_LIST"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->a0:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "USER_AGENT_METADATA"

    const-string v2, "USER_AGENT_METADATA"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->b0:Lr3/a$d;

    new-instance v0, Lr3/x$b;

    const-string v1, "MULTI_PROFILE"

    const-string v2, "MULTI_PROFILE"

    invoke-direct {v0, v1, v2}, Lr3/x$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->c0:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "ATTRIBUTION_REGISTRATION_BEHAVIOR"

    const-string v2, "ATTRIBUTION_BEHAVIOR"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->d0:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "WEBVIEW_MEDIA_INTEGRITY_API_STATUS"

    const-string v2, "WEBVIEW_INTEGRITY_API_STATUS"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->e0:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "MUTE_AUDIO"

    const-string v2, "MUTE_AUDIO"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->f0:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "WEB_AUTHENTICATION"

    const-string v2, "WEB_AUTHENTICATION"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->g0:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "SPECULATIVE_LOADING_STATUS"

    const-string v2, "SPECULATIVE_LOADING"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->h0:Lr3/a$d;

    new-instance v0, Lr3/a$d;

    const-string v1, "BACK_FORWARD_CACHE"

    const-string v2, "BACK_FORWARD_CACHE"

    invoke-direct {v0, v1, v2}, Lr3/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lr3/x;->i0:Lr3/a$d;

    return-void
.end method

.method public static a()Ljava/lang/UnsupportedOperationException;
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "This method is not supported by the current version of the framework and the current WebView APK"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public static b(Ljava/lang/String;)Z
    .locals 1

    invoke-static {}, Lr3/a;->d()Ljava/util/Set;

    move-result-object v0

    invoke-static {p0, v0}, Lr3/x;->c(Ljava/lang/String;Ljava/util/Collection;)Z

    move-result p0

    return p0
.end method

.method public static c(Ljava/lang/String;Ljava/util/Collection;)Z
    .locals 3

    .prologue
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr3/k;

    invoke-interface {v1}, Lr3/k;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_4

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lr3/k;

    invoke-interface {p1}, Lr3/k;->isSupported()Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p0, 0x1

    return p0

    :cond_3
    const/4 p0, 0x0

    return p0

    :cond_4
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unknown feature "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
