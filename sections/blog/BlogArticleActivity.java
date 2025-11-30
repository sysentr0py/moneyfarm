package com.moneyfarm.sections.blog;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ShareCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.data.legacy.BlogArticle;
import com.moneyfarm.databinding.ScreenBlogArticleBinding;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.blog.BlogArticleActivity;
import com.moneyfarm.sections.blog.BlogViewModel;
import com.prof18.rssparser.model.RssItem;
import defpackage.getReadableAddress;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: BlogArticleActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogArticleActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "BlogArticleFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class BlogArticleActivity extends MfAbsPinActivity {
    public static final String PARAM_ARTICLE = "PARAM_ARTICLE";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: BlogArticleActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogArticleActivity$Companion;", "", "<init>", "()V", BlogArticleActivity.PARAM_ARTICLE, "", "launch", "", "context", "Landroid/content/Context;", "article", "Lcom/prof18/rssparser/model/RssItem;", "blogArticle", "Lcom/moneyfarm/data/legacy/BlogArticle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, RssItem article) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(article, "article");
            launch(context, getReadableAddress.fromArticle(BlogArticle.INSTANCE, article));
        }

        public final void launch(Context context, BlogArticle blogArticle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(blogArticle, "blogArticle");
            Intent intent = new Intent(context, (Class<?>) BlogArticleActivity.class);
            intent.putExtra(BlogArticleActivity.PARAM_ARTICLE, blogArticle);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Object obj;
        super.onCreate(savedInstanceState);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        BlogArticleFragment.Companion companion = BlogArticleFragment.INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj = intent.getSerializableExtra(PARAM_ARTICLE, BlogArticle.class);
        } else {
            Object serializableExtra = intent.getSerializableExtra(PARAM_ARTICLE);
            if (!(serializableExtra instanceof BlogArticle)) {
                serializableExtra = null;
            }
            obj = (Serializable) ((BlogArticle) serializableExtra);
        }
        beginTransaction.replace(i, companion.newInstance(obj instanceof BlogArticle ? (BlogArticle) obj : null)).commitAllowingStateLoss();
    }

    /* compiled from: BlogArticleActivity.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010 \u001a\u00020!H\u0016J\u001c\u0010\"\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010!H\u0002J\u001a\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010'\u001a\u00020\u0015H\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogArticleActivity$BlogArticleFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "blogViewModel", "Lcom/moneyfarm/sections/blog/BlogViewModel;", "getBlogViewModel", "()Lcom/moneyfarm/sections/blog/BlogViewModel;", "blogViewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenBlogArticleBinding;", "htmlDocumentObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/sections/blog/BlogViewModel$HtmlArticle;", "blogArticle", "Lcom/moneyfarm/data/legacy/BlogArticle;", "getBlogArticle", "()Lcom/moneyfarm/data/legacy/BlogArticle;", "blogArticle$delegate", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "getTitle", "", "addShareOption", "articleUrl", "title", "onViewCreated", "view", "initWebView", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class BlogArticleFragment extends MfAbsFragment {
        private ScreenBlogArticleBinding binding;

        /* renamed from: blogArticle$delegate, reason: from kotlin metadata */
        private final Lazy blogArticle;

        /* renamed from: blogViewModel$delegate, reason: from kotlin metadata */
        private final Lazy blogViewModel;
        private final Observer<BlogViewModel.HtmlArticle> htmlDocumentObserver;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public BlogArticleFragment() {
            final BlogArticleFragment blogArticleFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.blog.BlogArticleActivity$BlogArticleFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.blogViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<BlogViewModel>() { // from class: com.moneyfarm.sections.blog.BlogArticleActivity$BlogArticleFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.blog.BlogViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final BlogViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = qualifier;
                    Function0 function04 = function0;
                    Function0 function05 = function02;
                    Function0 function06 = function03;
                    ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(BlogViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.htmlDocumentObserver = new Observer() { // from class: com.moneyfarm.sections.blog.BlogArticleActivity$BlogArticleFragment$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    BlogArticleActivity.BlogArticleFragment.htmlDocumentObserver$lambda$1(BlogArticleActivity.BlogArticleFragment.this, (BlogViewModel.HtmlArticle) obj);
                }
            };
            this.blogArticle = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.blog.BlogArticleActivity$BlogArticleFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    BlogArticle blogArticle_delegate$lambda$2;
                    blogArticle_delegate$lambda$2 = BlogArticleActivity.BlogArticleFragment.blogArticle_delegate$lambda$2(BlogArticleActivity.BlogArticleFragment.this);
                    return blogArticle_delegate$lambda$2;
                }
            });
        }

        /* compiled from: BlogArticleActivity.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogArticleActivity$BlogArticleFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/blog/BlogArticleActivity$BlogArticleFragment;", "article", "Lcom/moneyfarm/data/legacy/BlogArticle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final BlogArticleFragment newInstance(BlogArticle article) {
                BlogArticleFragment blogArticleFragment = new BlogArticleFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable(BlogArticleActivity.PARAM_ARTICLE, article);
                blogArticleFragment.setArguments(bundle);
                return blogArticleFragment;
            }
        }

        private final BlogViewModel getBlogViewModel() {
            return (BlogViewModel) this.blogViewModel.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void htmlDocumentObserver$lambda$1(BlogArticleFragment blogArticleFragment, BlogViewModel.HtmlArticle htmlArticle) {
            String str;
            Intrinsics.checkNotNullParameter(htmlArticle, "htmlArticle");
            String html = htmlArticle.getHtml();
            if (html != null) {
                blogArticleFragment.addShareOption(htmlArticle.getMarketingArticleUrl(), htmlArticle.getTitle());
                ScreenBlogArticleBinding screenBlogArticleBinding = null;
                try {
                    URL url = new URL(htmlArticle.getArticleUrl());
                    str = url.getProtocol() + "://" + url.getHost();
                } catch (MalformedURLException unused) {
                    str = null;
                }
                ScreenBlogArticleBinding screenBlogArticleBinding2 = blogArticleFragment.binding;
                if (screenBlogArticleBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenBlogArticleBinding2 = null;
                }
                screenBlogArticleBinding2.postContent.setVisibility(0);
                ScreenBlogArticleBinding screenBlogArticleBinding3 = blogArticleFragment.binding;
                if (screenBlogArticleBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenBlogArticleBinding = screenBlogArticleBinding3;
                }
                WebView webView = screenBlogArticleBinding.postContent;
                if (str == null) {
                    str = "";
                }
                webView.loadDataWithBaseURL(str, html, "text/html", Charsets.UTF_8.name(), null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final BlogArticle blogArticle_delegate$lambda$2(BlogArticleFragment blogArticleFragment) {
            Object obj;
            Bundle arguments = blogArticleFragment.getArguments();
            if (arguments == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                obj = arguments.getSerializable(BlogArticleActivity.PARAM_ARTICLE, BlogArticle.class);
            } else {
                Object serializable = arguments.getSerializable(BlogArticleActivity.PARAM_ARTICLE);
                obj = (Serializable) ((BlogArticle) (serializable instanceof BlogArticle ? serializable : null));
            }
            return (BlogArticle) obj;
        }

        private final BlogArticle getBlogArticle() {
            return (BlogArticle) this.blogArticle.getValue();
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            BlogArticleFragment blogArticleFragment = this;
            TrackableScreen trackableScreen = TrackableScreen.BlogArticle;
            BlogArticle blogArticle = getBlogArticle();
            MfAbsFragment.trackScreen$default(blogArticleFragment, trackableScreen, null, blogArticle != null ? blogArticle.getLink() : null, null, 8, null);
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenBlogArticleBinding inflate = ScreenBlogArticleBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, getTitle(), false, 2, null);
            return onInflateView;
        }

        @Override // com.moneyfarm.MfAbsFragment
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13949getHomeTabBlogJxLJQgU(), new MfSParam[0]);
        }

        private final void addShareOption(final String articleUrl, final String title) {
            Toolbar toolbar;
            MenuItem findItem;
            if (articleUrl == null || articleUrl.length() <= 0 || (toolbar = getToolbar()) == null) {
                return;
            }
            toolbar.inflateMenu(R.menu.blog_menu);
            Menu menu = toolbar.getMenu();
            if (menu != null && (findItem = menu.findItem(R.id.share_article)) != null) {
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("share-01");
                Context context = toolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                findItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 0, 0, false, (Integer) null, false, 62, (Object) null));
            }
            toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.blog.BlogArticleActivity$BlogArticleFragment$$ExternalSyntheticLambda2
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean addShareOption$lambda$5$lambda$4;
                    addShareOption$lambda$5$lambda$4 = BlogArticleActivity.BlogArticleFragment.addShareOption$lambda$5$lambda$4(BlogArticleActivity.BlogArticleFragment.this, articleUrl, title, menuItem);
                    return addShareOption$lambda$5$lambda$4;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean addShareOption$lambda$5$lambda$4(BlogArticleFragment blogArticleFragment, String str, String str2, MenuItem menuItem) {
            FragmentActivity activity = blogArticleFragment.getActivity();
            if (activity == null) {
                return true;
            }
            Intent createChooserIntent = new ShareCompat.IntentBuilder(activity).setType("text/html").setText(str).setChooserTitle(str2).createChooserIntent();
            Intrinsics.checkNotNullExpressionValue(createChooserIntent, "createChooserIntent(...)");
            if (createChooserIntent.resolveActivity(activity.getPackageManager()) == null) {
                return true;
            }
            Trackers.INSTANCE.trackEvent(new TrackableEvent.BlogLinkShared(str));
            blogArticleFragment.startActivity(createChooserIntent);
            return true;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            initWebView();
            getBlogViewModel().getHtmlDocumentLiveData().observe(getViewLifecycleOwner(), this.htmlDocumentObserver);
            BlogViewModel blogViewModel = getBlogViewModel();
            BlogArticle blogArticle = getBlogArticle();
            BlogViewModel.TokenizedCSS.Companion companion = BlogViewModel.TokenizedCSS.INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            blogViewModel.buildDocument(blogArticle, BlogViewModel.TokenizedCSS.Companion.build$default(companion, context, 0, 0, 0, 0, 0, 62, null));
        }

        private final void initWebView() {
            ScreenBlogArticleBinding screenBlogArticleBinding = this.binding;
            ScreenBlogArticleBinding screenBlogArticleBinding2 = null;
            if (screenBlogArticleBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenBlogArticleBinding = null;
            }
            WebSettings settings = screenBlogArticleBinding.postContent.getSettings();
            Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
            settings.setDefaultTextEncodingName(Charsets.UTF_8.name());
            settings.setJavaScriptEnabled(true);
            ScreenBlogArticleBinding screenBlogArticleBinding3 = this.binding;
            if (screenBlogArticleBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenBlogArticleBinding3 = null;
            }
            screenBlogArticleBinding3.postContent.setBackgroundColor(0);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            ScreenBlogArticleBinding screenBlogArticleBinding4 = this.binding;
            if (screenBlogArticleBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenBlogArticleBinding4 = null;
            }
            screenBlogArticleBinding4.postContent.setWebViewClient(new WebViewClient() { // from class: com.moneyfarm.sections.blog.BlogArticleActivity$BlogArticleFragment$initWebView$1
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(request, "request");
                    FragmentActivity activity = BlogArticleActivity.BlogArticleFragment.this.getActivity();
                    if (activity != null) {
                        CommonUtils.INSTANCE.startActivityURL(activity, request.getUrl().toString(), true);
                    }
                    return true;
                }
            });
            ScreenBlogArticleBinding screenBlogArticleBinding5 = this.binding;
            if (screenBlogArticleBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenBlogArticleBinding2 = screenBlogArticleBinding5;
            }
            screenBlogArticleBinding2.postContent.setVisibility(8);
        }
    }
}
