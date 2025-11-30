package com.moneyfarm.sections.suitability.assessment;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.LocalActivityKt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.utils.CommonUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: AuthenticatedWebView.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aQ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"AuthenticatedWebView", "", "url", "", "token", "payload", "expireAt", "", "modifier", "Landroidx/compose/ui/Modifier;", "closeUrl", "onFinished", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class AuthenticatedWebViewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthenticatedWebView$lambda$6(String str, String str2, String str3, long j, Modifier modifier, String str4, Function0 function0, int i, int i2, Composer composer, int i3) {
        AuthenticatedWebView(str, str2, str3, j, modifier, str4, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthenticatedWebView(final String url, final String token, final String payload, final long j, Modifier modifier, String str, final Function0<Unit> onFinished, Composer composer, final int i, final int i2) {
        int i3;
        final long j2;
        Modifier modifier2;
        int i4;
        String str2;
        Composer composer2;
        final Modifier modifier3;
        final String str3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        Composer startRestartGroup = composer.startRestartGroup(938226125);
        ComposerKt.sourceInformation(startRestartGroup, "C(AuthenticatedWebView)N(url,token,payload,expireAt,modifier,closeUrl,onFinished)37@1402L7,40@1506L210,91@3688L4597:AuthenticatedWebView.kt#ljk1w2");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(url) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(token) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(payload) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            j2 = j;
            i3 |= startRestartGroup.changed(j2) ? 2048 : 1024;
        } else {
            j2 = j;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((196608 & i) == 0) {
                str2 = str;
                i3 |= startRestartGroup.changed(str2) ? 131072 : 65536;
                if ((1572864 & i) == 0) {
                    i3 |= startRestartGroup.changedInstance(onFinished) ? 1048576 : 524288;
                }
                if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    str3 = str2;
                } else {
                    Modifier modifier4 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    if (i4 != 0) {
                        str2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(938226125, i3, -1, "com.moneyfarm.sections.suitability.assessment.AuthenticatedWebView (AuthenticatedWebView.kt:36)");
                    }
                    ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localActivity);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Intrinsics.checkNotNull(consume, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    final AppCompatActivity appCompatActivity = (AppCompatActivity) consume;
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    BackHandlerKt.BackHandler(false, new Function0() { // from class: com.moneyfarm.sections.suitability.assessment.AuthenticatedWebViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AuthenticatedWebView$lambda$0;
                            AuthenticatedWebView$lambda$0 = AuthenticatedWebViewKt.AuthenticatedWebView$lambda$0(Ref.ObjectRef.this, appCompatActivity);
                            return AuthenticatedWebView$lambda$0;
                        }
                    }, startRestartGroup, 0, 1);
                    Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null);
                    Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.suitability.assessment.AuthenticatedWebViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            WebView AuthenticatedWebView$lambda$2;
                            AuthenticatedWebView$lambda$2 = AuthenticatedWebViewKt.AuthenticatedWebView$lambda$2(Ref.ObjectRef.this, (Context) obj);
                            return AuthenticatedWebView$lambda$2;
                        }
                    };
                    str3 = str2;
                    Function1 function12 = new Function1() { // from class: com.moneyfarm.sections.suitability.assessment.AuthenticatedWebViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit AuthenticatedWebView$lambda$5;
                            AuthenticatedWebView$lambda$5 = AuthenticatedWebViewKt.AuthenticatedWebView$lambda$5(AppCompatActivity.this, token, payload, j2, url, str3, onFinished, objectRef, (WebView) obj);
                            return AuthenticatedWebView$lambda$5;
                        }
                    };
                    composer2 = startRestartGroup;
                    AndroidView_androidKt.AndroidView(function1, fillMaxSize$default, function12, composer2, 0, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.suitability.assessment.AuthenticatedWebViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit AuthenticatedWebView$lambda$6;
                            AuthenticatedWebView$lambda$6 = AuthenticatedWebViewKt.AuthenticatedWebView$lambda$6(url, token, payload, j, modifier3, str3, onFinished, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return AuthenticatedWebView$lambda$6;
                        }
                    });
                    return;
                }
                return;
            }
            str2 = str;
            if ((1572864 & i) == 0) {
            }
            if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        str2 = str;
        if ((1572864 & i) == 0) {
        }
        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit AuthenticatedWebView$lambda$0(Ref.ObjectRef objectRef, AppCompatActivity appCompatActivity) {
        WebView webView = (WebView) objectRef.element;
        if (webView != null && webView.canGoBack()) {
            WebView webView2 = (WebView) objectRef.element;
            if (webView2 != null) {
                webView2.goBack();
            }
        } else {
            appCompatActivity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AuthenticatedWebView$injectDownloadInterceptor(Ref.ObjectRef<WebView> objectRef) {
        WebView webView = objectRef.element;
        if (webView != null) {
            webView.evaluateJavascript("\n        (function() {\n            console.log(\"[DownloadInterceptor] Setting up click listener for blob downloads\");\n            document.addEventListener('click', function(event) {\n                var target = event.target;\n                while (target && target.tagName !== 'A') {\n                    target = target.parentElement;\n                }\n                if (target && target.tagName === 'A' && target.href.startsWith('blob:')) {\n                    event.preventDefault();\n                    console.log(\"[DownloadInterceptor] Intercepted blob link: \" + target.href);\n\n                    fetch(target.href, { \n                        method: 'GET',\n                        credentials: 'include'\n                    })\n                    .then(function(response) {\n                        console.log(\"[DownloadInterceptor] Response status: \" + response.status);\n                        console.log(\"[DownloadInterceptor] Response type: \" + response.type);\n                        return response.blob();\n                    })\n                    .then(function(blob) {\n                        console.log(\"[DownloadInterceptor] Blob size: \" + blob.size);\n                        var reader = new FileReader();\n                        reader.onloadend = function() {\n                            var base64Data = reader.result.split(',')[1];\n                            console.log(\"[DownloadInterceptor] Base64 data length: \" + base64Data.length);\n                            AndroidFunction.downloadFile(base64Data);\n                        };\n                        reader.readAsDataURL(blob);\n                    })\n                    .catch(function(e) {\n                        console.error(\"[DownloadInterceptor] Fetch error:\", e);\n                    });\n                }\n            }, true);\n        })();\n    ", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.webkit.WebView] */
    public static final WebView AuthenticatedWebView$lambda$2(Ref.ObjectRef objectRef, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ?? webView = new WebView(it);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        objectRef.element = webView;
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthenticatedWebView$lambda$5(AppCompatActivity appCompatActivity, String str, String str2, long j, String str3, final String str4, final Function0 function0, final Ref.ObjectRef objectRef, WebView wView) {
        Intrinsics.checkNotNullParameter(wView, "wView");
        WebSettings settings = wView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setAllowContentAccess(true);
        settings.setDomStorageEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(true);
        settings.setBlockNetworkImage(false);
        settings.setBlockNetworkLoads(false);
        settings.setCacheMode(2);
        settings.setSupportMultipleWindows(true);
        settings.setMixedContentMode(2);
        settings.setLoadWithOverviewMode(true);
        wView.addJavascriptInterface(new MyJavaScriptInterface(appCompatActivity), "AndroidFunction");
        wView.setWebViewClient(new WebViewClient() { // from class: com.moneyfarm.sections.suitability.assessment.AuthenticatedWebViewKt$AuthenticatedWebView$3$2
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String path;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(request, "request");
                if (str4 != null && (path = request.getUrl().getPath()) != null && StringsKt.contains$default((CharSequence) path, (CharSequence) str4, false, 2, (Object) null)) {
                    function0.invoke();
                }
                return false;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                super.onPageFinished(view, url);
                AuthenticatedWebViewKt.AuthenticatedWebView$injectDownloadInterceptor(objectRef);
            }
        });
        wView.setWebChromeClient(new WebChromeClient() { // from class: com.moneyfarm.sections.suitability.assessment.AuthenticatedWebViewKt$AuthenticatedWebView$3$3
            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
                Context context;
                if (view == null || (context = view.getContext()) == null) {
                    return false;
                }
                final WebView webView = new WebView(context);
                webView.getSettings().setJavaScriptEnabled(true);
                webView.setWebViewClient(new WebViewClient() { // from class: com.moneyfarm.sections.suitability.assessment.AuthenticatedWebViewKt$AuthenticatedWebView$3$3$onCreateWindow$newWebView$1$1
                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView view2, WebResourceRequest request) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                        String valueOf = String.valueOf(request != null ? request.getUrl() : null);
                        if (valueOf.length() <= 0) {
                            return false;
                        }
                        if (StringsKt.startsWith$default(valueOf, "blob:", false, 2, (Object) null)) {
                            return true;
                        }
                        CommonUtils.Companion companion = CommonUtils.INSTANCE;
                        Context context2 = webView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        CommonUtils.Companion.startUrlCustomTab$default(companion, context2, valueOf, false, false, false, 0L, 60, null);
                        return true;
                    }
                });
                Object obj = resultMsg != null ? resultMsg.obj : null;
                WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
                if (webViewTransport != null) {
                    webViewTransport.setWebView(webView);
                }
                if (resultMsg != null) {
                    resultMsg.sendToTarget();
                }
                return true;
            }
        });
        wView.setDownloadListener(new DownloadListener() { // from class: com.moneyfarm.sections.suitability.assessment.AuthenticatedWebViewKt$$ExternalSyntheticLambda4
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str5, String str6, String str7, String str8, long j2) {
                AuthenticatedWebViewKt.AuthenticatedWebView$lambda$5$lambda$4(str5, str6, str7, str8, j2);
            }
        });
        wView.loadDataWithBaseURL(str3, "<script type='text/javascript'>window.localStorage.setItem('access_token', '" + str + "');window.localStorage.setItem('access_token_payload', '" + str2 + "');window.localStorage.setItem('expire_at', '" + j + "');window.localStorage.setItem('opened_from_mobile_native', 'android');window.location.replace('" + str3 + "');</script>", "text/html", "utf-8", null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AuthenticatedWebView$lambda$5$lambda$4(String str, String str2, String str3, String str4, long j) {
        Log.wtf("Download", str + StringUtils.SPACE + str2 + ", " + str3 + ", " + str4 + ", " + j);
    }
}
