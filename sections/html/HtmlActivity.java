package com.moneyfarm.sections.html;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.databinding.ScreenHtmlBinding;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.sections.html.HtmlActivity;
import com.salesforce.android.smi.remote.internal.adapters.PolymorphicAdapterFactory;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: HtmlActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/html/HtmlActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "HtmlFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class HtmlActivity extends MfAbsPinActivity {
    private static final String PARAM_ASSET_NAME = "PARAM_ASSET_NAME";
    private static final String PARAM_AUTHENTICATED = "PARAM_AUTHENTICATED";
    private static final String PARAM_HTML_CHARSET = "PARAM_HTML_CHARSET";
    private static final String PARAM_HTML_CONTENT = "PARAM_HTML_CONTENT";
    private static final String PARAM_HTML_MIME_TYPE = "PARAM_HTML_MIME_TYPE";
    private static final String PARAM_TITLE = "PARAM_TITLE";
    private static final String PARAM_URL = "PARAM_URL";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: HtmlActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018J.\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/html/HtmlActivity$Companion;", "", "<init>", "()V", "PARAM_TITLE", "", HtmlActivity.PARAM_URL, HtmlActivity.PARAM_ASSET_NAME, HtmlActivity.PARAM_HTML_CONTENT, HtmlActivity.PARAM_AUTHENTICATED, HtmlActivity.PARAM_HTML_MIME_TYPE, HtmlActivity.PARAM_HTML_CHARSET, "launch", "", "context", "Landroid/content/Context;", "title", "url", "assetName", "htmlContent", "authenticated", "", "setupWebView", "view", "Landroid/webkit/WebView;", "loadHtmlContent", PolymorphicAdapterFactory.NETWORK_MIME_TYPE, "charset", "getContent", "content", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void launch$default(Companion companion, Context context, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                str4 = null;
            }
            if ((i & 32) != 0) {
                z = false;
            }
            companion.launch(context, str, str2, str3, str4, z);
        }

        public final void launch(Context context, String title, String url, String assetName, String htmlContent, boolean authenticated) {
            Intent intent = new Intent(context, (Class<?>) HtmlActivity.class);
            intent.putExtra("PARAM_TITLE", title);
            intent.putExtra(HtmlActivity.PARAM_URL, url);
            intent.putExtra(HtmlActivity.PARAM_ASSET_NAME, assetName);
            intent.putExtra(HtmlActivity.PARAM_HTML_CONTENT, htmlContent != null ? StringsKt.replace$default(htmlContent, "%%", "%", false, 4, (Object) null) : null);
            intent.putExtra(HtmlActivity.PARAM_AUTHENTICATED, authenticated);
            intent.putExtra(HtmlActivity.PARAM_HTML_MIME_TYPE, "text/html");
            intent.putExtra(HtmlActivity.PARAM_HTML_CHARSET, "UTF-8");
            if (context != null) {
                context.startActivity(intent);
            }
        }

        public final void setupWebView(WebView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.getSettings().setJavaScriptEnabled(true);
            view.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            view.getSettings().setAllowContentAccess(true);
            view.getSettings().setDomStorageEnabled(true);
            view.getSettings().setUseWideViewPort(true);
            view.getSettings().setLoadWithOverviewMode(true);
            view.getSettings().setMediaPlaybackRequiresUserGesture(false);
            view.getSettings().setAllowFileAccess(true);
            view.getSettings().setBlockNetworkImage(false);
            view.getSettings().setBlockNetworkLoads(false);
            view.getSettings().setCacheMode(2);
            view.getSettings().setSupportMultipleWindows(true);
            view.getSettings().setMixedContentMode(2);
            CookieManager.getInstance().setAcceptThirdPartyCookies(view, true);
        }

        public static /* synthetic */ void loadHtmlContent$default(Companion companion, WebView webView, String str, String str2, String str3, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            companion.loadHtmlContent(webView, str, str2, str3);
        }

        public final void loadHtmlContent(WebView view, String htmlContent, String r10, String charset) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(htmlContent, "htmlContent");
            view.loadDataWithBaseURL(IConstantsKt.ASSETS_DIR_BASE_PATH, getContent(htmlContent), r10, charset, "");
        }

        private final String getContent(String content) {
            return "<!DOCTYPE html><html><head><meta charset='utf-8'><meta http-equiv='X-UA-Compatible' content='IE=edge'><meta name='viewport' content='width=device-width, user-scalable=no, initial-scale=1, minimum-scale=1, maximum-scale=1'><title></title><link rel='stylesheet' href='htmlPages/style.css'></head><body>" + content + "</body></html>";
        }
    }

    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, HtmlFragment.INSTANCE.newInstance(getIntent().getStringExtra("PARAM_TITLE"), getIntent().getStringExtra(PARAM_URL), getIntent().getStringExtra(PARAM_ASSET_NAME), getIntent().getStringExtra(PARAM_HTML_CONTENT), getIntent().getBooleanExtra(PARAM_AUTHENTICATED, false), getIntent().getStringExtra(PARAM_HTML_MIME_TYPE), getIntent().getStringExtra(PARAM_HTML_CHARSET))).commitAllowingStateLoss();
    }

    /* compiled from: HtmlActivity.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/html/HtmlActivity$HtmlFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "datamanager$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenHtmlBinding;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "", "onResume", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class HtmlFragment extends MfAbsFragment {
        private ScreenHtmlBinding binding;

        /* renamed from: datamanager$delegate, reason: from kotlin metadata */
        private final Lazy datamanager;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public HtmlFragment() {
            final HtmlFragment htmlFragment = this;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            final Qualifier qualifier = null;
            final Object[] objArr = 0 == true ? 1 : 0;
            this.datamanager = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Datamanager>() { // from class: com.moneyfarm.sections.html.HtmlActivity$HtmlFragment$special$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.Datamanager, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final Datamanager invoke() {
                    ComponentCallbacks componentCallbacks = htmlFragment;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Datamanager.class), qualifier, objArr);
                }
            });
        }

        /* compiled from: HtmlActivity.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/html/HtmlActivity$HtmlFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/html/HtmlActivity$HtmlFragment;", "title", "", "url", "assetName", "htmlContent", "authenticated", "", "htmlMimeType", "htmlCharset", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final HtmlFragment newInstance(String title, String url, String assetName, String htmlContent, boolean authenticated, String htmlMimeType, String htmlCharset) {
                Bundle bundle = new Bundle();
                bundle.putString("PARAM_TITLE", title);
                bundle.putString(HtmlActivity.PARAM_URL, url);
                bundle.putString(HtmlActivity.PARAM_ASSET_NAME, assetName);
                bundle.putString(HtmlActivity.PARAM_HTML_CONTENT, htmlContent);
                bundle.putBoolean(HtmlActivity.PARAM_AUTHENTICATED, authenticated);
                bundle.putString(HtmlActivity.PARAM_HTML_MIME_TYPE, htmlMimeType);
                bundle.putString(HtmlActivity.PARAM_HTML_CHARSET, htmlCharset);
                HtmlFragment htmlFragment = new HtmlFragment();
                htmlFragment.setArguments(bundle);
                return htmlFragment;
            }
        }

        private final Datamanager getDatamanager() {
            return (Datamanager) this.datamanager.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup r25, Bundle savedInstanceState) {
            String str;
            String str2;
            Long l;
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenHtmlBinding inflate = ScreenHtmlBinding.inflate(inflater, r25, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            ScreenHtmlBinding screenHtmlBinding = null;
            ScreenHtmlBinding screenHtmlBinding2 = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            final View onInflateView = onInflateView(root);
            HtmlFragment htmlFragment = this;
            Bundle arguments = getArguments();
            MfAbsFragment.setupToolbar$default(htmlFragment, arguments != null ? arguments.getString("PARAM_TITLE") : null, false, 2, null);
            Bundle arguments2 = getArguments();
            String string = arguments2 != null ? arguments2.getString(HtmlActivity.PARAM_URL) : null;
            if (string != null && string.length() > 0) {
                final Toolbar toolbar = getToolbar();
                Intrinsics.checkNotNull(toolbar);
                toolbar.inflateMenu(R.menu.browser_menu);
                final MenuItem findItem = toolbar.getMenu().findItem(R.id.action_back);
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("arrow-left-01");
                Context context = toolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                findItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, Unicons.Common.AngleLeft.getSize(), 0, false, (Integer) null, false, 60, (Object) null));
                final MenuItem findItem2 = toolbar.getMenu().findItem(R.id.action_forward);
                HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("arrow-right-01");
                Context context2 = toolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                findItem2.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon2, context2, Unicons.Common.AngleRight.getSize(), 0, false, (Integer) null, false, 60, (Object) null));
                final MenuItem findItem3 = toolbar.getMenu().findItem(R.id.action_refresh_cancel);
                HugeIcons icon3 = HugeIcons.INSTANCE.getIcon("cancel-circle");
                Context context3 = toolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                findItem3.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon3, context3, 0, 0, false, (Integer) null, false, 62, (Object) null));
                final MenuItem findItem4 = toolbar.getMenu().findItem(R.id.action_open_in_browser);
                HugeIcons icon4 = HugeIcons.INSTANCE.getIcon("link-square-02");
                Context context4 = toolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                findItem4.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon4, context4, 0, 0, false, (Integer) null, false, 62, (Object) null));
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.html.HtmlActivity$HtmlFragment$$ExternalSyntheticLambda0
                    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        boolean onCreateView$lambda$4;
                        onCreateView$lambda$4 = HtmlActivity.HtmlFragment.onCreateView$lambda$4(HtmlActivity.HtmlFragment.this, booleanRef, onInflateView, menuItem);
                        return onCreateView$lambda$4;
                    }
                });
                ScreenHtmlBinding screenHtmlBinding3 = this.binding;
                if (screenHtmlBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenHtmlBinding3 = null;
                }
                onCreateView$setupButtons(findItem, findItem2, findItem4, findItem3, booleanRef, toolbar, screenHtmlBinding3.html);
                ScreenHtmlBinding screenHtmlBinding4 = this.binding;
                if (screenHtmlBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenHtmlBinding4 = null;
                }
                screenHtmlBinding4.progress.setVisibility(0);
                ScreenHtmlBinding screenHtmlBinding5 = this.binding;
                if (screenHtmlBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenHtmlBinding5 = null;
                }
                screenHtmlBinding5.progress.setColors(com.moneyfarm.designSystem.R.color.AccentTokenPrimaryRegular, com.moneyfarm.designSystem.R.color.SpacePrimaryRegular);
                Companion companion = HtmlActivity.INSTANCE;
                ScreenHtmlBinding screenHtmlBinding6 = this.binding;
                if (screenHtmlBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenHtmlBinding6 = null;
                }
                WebView html = screenHtmlBinding6.html;
                Intrinsics.checkNotNullExpressionValue(html, "html");
                companion.setupWebView(html);
                ScreenHtmlBinding screenHtmlBinding7 = this.binding;
                if (screenHtmlBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenHtmlBinding7 = null;
                }
                screenHtmlBinding7.html.setBackgroundColor(Color.argb(1, 0, 0, 0));
                ScreenHtmlBinding screenHtmlBinding8 = this.binding;
                if (screenHtmlBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenHtmlBinding8 = null;
                }
                screenHtmlBinding8.html.setWebViewClient(new WebViewClient() { // from class: com.moneyfarm.sections.html.HtmlActivity$HtmlFragment$onCreateView$2
                    @Override // android.webkit.WebViewClient
                    public void onPageStarted(WebView wv, String url, Bitmap favicon) {
                        super.onPageStarted(wv, url, favicon);
                        Ref.BooleanRef.this.element = true;
                        HtmlActivity.HtmlFragment.onCreateView$setupButtons(findItem, findItem2, findItem4, findItem3, Ref.BooleanRef.this, toolbar, wv);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView wv, String url) {
                        super.onPageFinished(wv, url);
                        Ref.BooleanRef.this.element = false;
                        HtmlActivity.HtmlFragment.onCreateView$setupButtons(findItem, findItem2, findItem4, findItem3, Ref.BooleanRef.this, toolbar, wv);
                    }
                });
                ScreenHtmlBinding screenHtmlBinding9 = this.binding;
                if (screenHtmlBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenHtmlBinding9 = null;
                }
                screenHtmlBinding9.html.setWebChromeClient(new WebChromeClient() { // from class: com.moneyfarm.sections.html.HtmlActivity$HtmlFragment$onCreateView$3
                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView wv, int newProgress) {
                        ScreenHtmlBinding screenHtmlBinding10;
                        ScreenHtmlBinding screenHtmlBinding11;
                        super.onProgressChanged(wv, newProgress);
                        ScreenHtmlBinding screenHtmlBinding12 = null;
                        if (newProgress == 100) {
                            screenHtmlBinding11 = HtmlActivity.HtmlFragment.this.binding;
                            if (screenHtmlBinding11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                screenHtmlBinding12 = screenHtmlBinding11;
                            }
                            screenHtmlBinding12.progress.resetProgress();
                            return;
                        }
                        screenHtmlBinding10 = HtmlActivity.HtmlFragment.this.binding;
                        if (screenHtmlBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            screenHtmlBinding12 = screenHtmlBinding10;
                        }
                        screenHtmlBinding12.progress.animateProgress(newProgress, 100);
                    }

                    @Override // android.webkit.WebChromeClient
                    public void onReceivedTitle(WebView view, String title) {
                        MfAbsFragment.setupToolbar$default(HtmlActivity.HtmlFragment.this, title, false, 2, null);
                        super.onReceivedTitle(view, title);
                    }
                });
                Bundle arguments3 = getArguments();
                if (arguments3 == null || !arguments3.getBoolean(HtmlActivity.PARAM_AUTHENTICATED)) {
                    str = null;
                    str2 = null;
                    l = null;
                } else {
                    str = getDatamanager().getAccessToken();
                    str2 = getDatamanager().getAccessTokenPayload();
                    Long accessTokenExpireAt = getDatamanager().getAccessTokenExpireAt();
                    l = accessTokenExpireAt != null ? Long.valueOf(accessTokenExpireAt.longValue() / 1000) : null;
                }
                String str3 = "<script type='text/javascript'>window.localStorage.setItem('access_token', '" + str + "');window.localStorage.setItem('access_token_payload', '" + str2 + "');window.localStorage.setItem('expire_at', '" + l + "');window.location.replace('" + string + "');</script>";
                ScreenHtmlBinding screenHtmlBinding10 = this.binding;
                if (screenHtmlBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenHtmlBinding = screenHtmlBinding10;
                }
                screenHtmlBinding.html.loadDataWithBaseURL(string, str3, "text/html", "utf-8", null);
                return onInflateView;
            }
            Bundle arguments4 = getArguments();
            String string2 = arguments4 != null ? arguments4.getString(HtmlActivity.PARAM_ASSET_NAME) : null;
            if (string2 != null && string2.length() > 0) {
                ScreenHtmlBinding screenHtmlBinding11 = this.binding;
                if (screenHtmlBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenHtmlBinding2 = screenHtmlBinding11;
                }
                screenHtmlBinding2.html.loadUrl(IConstantsKt.ASSETS_DIR_BASE_PATH + string2);
                return onInflateView;
            }
            Bundle arguments5 = getArguments();
            String string3 = arguments5 != null ? arguments5.getString(HtmlActivity.PARAM_HTML_CONTENT) : null;
            if (string3 != null && string3.length() > 0) {
                Companion companion2 = HtmlActivity.INSTANCE;
                ScreenHtmlBinding screenHtmlBinding12 = this.binding;
                if (screenHtmlBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenHtmlBinding12 = null;
                }
                WebView html2 = screenHtmlBinding12.html;
                Intrinsics.checkNotNullExpressionValue(html2, "html");
                Bundle arguments6 = getArguments();
                String string4 = arguments6 != null ? arguments6.getString(HtmlActivity.PARAM_HTML_MIME_TYPE) : null;
                Bundle arguments7 = getArguments();
                companion2.loadHtmlContent(html2, string3, string4, arguments7 != null ? arguments7.getString(HtmlActivity.PARAM_HTML_CHARSET) : null);
            }
            return onInflateView;
        }

        public static final boolean onCreateView$lambda$4(HtmlFragment htmlFragment, Ref.BooleanRef booleanRef, View view, MenuItem menuItem) {
            int itemId = menuItem.getItemId();
            ScreenHtmlBinding screenHtmlBinding = null;
            if (itemId == R.id.action_back) {
                ScreenHtmlBinding screenHtmlBinding2 = htmlFragment.binding;
                if (screenHtmlBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenHtmlBinding = screenHtmlBinding2;
                }
                screenHtmlBinding.html.goBack();
                return true;
            }
            if (itemId == R.id.action_forward) {
                ScreenHtmlBinding screenHtmlBinding3 = htmlFragment.binding;
                if (screenHtmlBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenHtmlBinding = screenHtmlBinding3;
                }
                screenHtmlBinding.html.goForward();
                return true;
            }
            if (itemId == R.id.action_refresh_cancel) {
                if (booleanRef.element) {
                    ScreenHtmlBinding screenHtmlBinding4 = htmlFragment.binding;
                    if (screenHtmlBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        screenHtmlBinding = screenHtmlBinding4;
                    }
                    screenHtmlBinding.html.stopLoading();
                } else {
                    ScreenHtmlBinding screenHtmlBinding5 = htmlFragment.binding;
                    if (screenHtmlBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        screenHtmlBinding = screenHtmlBinding5;
                    }
                    screenHtmlBinding.html.reload();
                }
                return true;
            }
            if (itemId != R.id.action_open_in_browser) {
                return false;
            }
            CommonUtils.Companion companion = CommonUtils.INSTANCE;
            Context context = view.getContext();
            ScreenHtmlBinding screenHtmlBinding6 = htmlFragment.binding;
            if (screenHtmlBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenHtmlBinding = screenHtmlBinding6;
            }
            companion.startActivityURL(context, screenHtmlBinding.html.getUrl(), true);
            return true;
        }

        public static final void onCreateView$setupButtons(MenuItem menuItem, MenuItem menuItem2, MenuItem menuItem3, MenuItem menuItem4, Ref.BooleanRef booleanRef, Toolbar toolbar, WebView webView) {
            HugeIcons icon;
            if (webView == null) {
                return;
            }
            CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, menuItem, webView.canGoBack(), false, 4, (Object) null);
            CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, menuItem2, webView.canGoForward(), false, 4, (Object) null);
            CustomizationUtils.Companion companion = CustomizationUtils.INSTANCE;
            String url = webView.getUrl();
            boolean z = false;
            if (url != null && url.length() > 0) {
                z = true;
            }
            CustomizationUtils.Companion.setEnabled$default(companion, menuItem3, z, false, 4, (Object) null);
            if (booleanRef.element) {
                icon = HugeIcons.INSTANCE.getIcon("cancel-circle");
            } else {
                icon = HugeIcons.INSTANCE.getIcon("refresh");
            }
            Context context = toolbar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            menuItem4.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 0, 0, false, (Integer) null, false, 62, (Object) null));
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onPause() {
            super.onPause();
            ScreenHtmlBinding screenHtmlBinding = this.binding;
            if (screenHtmlBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenHtmlBinding = null;
            }
            screenHtmlBinding.html.onPause();
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            ScreenHtmlBinding screenHtmlBinding = this.binding;
            if (screenHtmlBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenHtmlBinding = null;
            }
            screenHtmlBinding.html.onResume();
        }
    }
}
