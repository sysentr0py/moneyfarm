package com.moneyfarm.sections.dashboard.blog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import coil3.ImageLoader;
import coil3.SingletonImageLoader;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import coil3.request.ImageRequests_androidKt;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.data.legacy.BlogArticle;
import com.moneyfarm.databinding.ScreenBlogBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.blog.BlogArticleActivity;
import com.moneyfarm.sections.blog.BlogViewModel;
import com.moneyfarm.sections.dashboard.DashboardViewModel;
import com.moneyfarm.sections.dashboard.blog.BlogFragment;
import com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils;
import defpackage.getReadableAddress;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: BlogFragment.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 22\u00020\u00012\u00020\u0002:\u000223B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0014H\u0002J$\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001a\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020\u001dH\u0016J\u0012\u0010.\u001a\u00020\u001d2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0006\u00101\u001a\u00020\u001dR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR \u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u0019\u0010\u001a¨\u00064"}, d2 = {"Lcom/moneyfarm/sections/dashboard/blog/BlogFragment;", "Lcom/moneyfarm/MfAbsFragment;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;", "<init>", "()V", "mDashboardViewModel", "Lcom/moneyfarm/sections/dashboard/DashboardViewModel;", "getMDashboardViewModel", "()Lcom/moneyfarm/sections/dashboard/DashboardViewModel;", "mDashboardViewModel$delegate", "Lkotlin/Lazy;", "mBlogViewModel", "Lcom/moneyfarm/sections/blog/BlogViewModel;", "getMBlogViewModel", "()Lcom/moneyfarm/sections/blog/BlogViewModel;", "mBlogViewModel$delegate", "mArticleListObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/data/legacy/BlogArticle;", "binding", "Lcom/moneyfarm/databinding/ScreenBlogBinding;", "mAdapter", "Lcom/moneyfarm/sections/dashboard/blog/BlogFragment$ArticleAdapter;", "getMAdapter", "()Lcom/moneyfarm/sections/dashboard/blog/BlogFragment$ArticleAdapter;", "mAdapter$delegate", "openArticleDetail", "", "article", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "getTitle", "", "onRefresh", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "scrollToTop", "Companion", "ArticleAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class BlogFragment extends MfAbsFragment implements SwipeRefreshLayout.OnRefreshListener {
    public static final int ARTICLE_VIEW_TYPE = 1;
    public static final int MAIN_ARTICLE_VIEW_TYPE = 0;
    private ScreenBlogBinding binding;

    /* renamed from: mAdapter$delegate, reason: from kotlin metadata */
    private final Lazy mAdapter;
    private final Observer<LiveDataResult<List<BlogArticle>>> mArticleListObserver;

    /* renamed from: mBlogViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mBlogViewModel;

    /* renamed from: mDashboardViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mDashboardViewModel;
    public static final int $stable = 8;

    public BlogFragment() {
        final BlogFragment blogFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.dashboard.blog.BlogFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mDashboardViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<DashboardViewModel>() { // from class: com.moneyfarm.sections.dashboard.blog.BlogFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.dashboard.DashboardViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final DashboardViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function0;
                Function0 function05 = function02;
                Function0 function06 = function03;
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) function04.invoke();
                ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    ComponentActivity componentActivity = viewModelStoreOwner instanceof ComponentActivity ? (ComponentActivity) viewModelStoreOwner : null;
                    if (componentActivity != null) {
                        defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(DashboardViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        final Function0<Fragment> function04 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.dashboard.blog.BlogFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.mBlogViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<BlogViewModel>() { // from class: com.moneyfarm.sections.dashboard.blog.BlogFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.blog.BlogViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final BlogViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function05 = function04;
                Function0 function06 = function02;
                Function0 function07 = function03;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function05.invoke()).getViewModelStore();
                if (function06 == null || (defaultViewModelCreationExtras = (CreationExtras) function06.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(BlogViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function07, 4, null);
            }
        });
        this.mArticleListObserver = new Observer() { // from class: com.moneyfarm.sections.dashboard.blog.BlogFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BlogFragment.mArticleListObserver$lambda$0(BlogFragment.this, (LiveDataResult) obj);
            }
        };
        this.mAdapter = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.dashboard.blog.BlogFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                BlogFragment.ArticleAdapter mAdapter_delegate$lambda$1;
                mAdapter_delegate$lambda$1 = BlogFragment.mAdapter_delegate$lambda$1(BlogFragment.this);
                return mAdapter_delegate$lambda$1;
            }
        });
    }

    private final DashboardViewModel getMDashboardViewModel() {
        return (DashboardViewModel) this.mDashboardViewModel.getValue();
    }

    private final BlogViewModel getMBlogViewModel() {
        return (BlogViewModel) this.mBlogViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mArticleListObserver$lambda$0(BlogFragment blogFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ScreenBlogBinding screenBlogBinding = null;
        if (it instanceof LiveDataResult.Loading) {
            ScreenBlogBinding screenBlogBinding2 = blogFragment.binding;
            if (screenBlogBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenBlogBinding = screenBlogBinding2;
            }
            screenBlogBinding.refresh.setRefreshing(true);
            return;
        }
        if (it instanceof LiveDataResult.Success) {
            blogFragment.getMAdapter().setArticles((List) ((LiveDataResult.Success) it).getData());
            ScreenBlogBinding screenBlogBinding3 = blogFragment.binding;
            if (screenBlogBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenBlogBinding = screenBlogBinding3;
            }
            screenBlogBinding.refresh.setRefreshing(false);
            return;
        }
        if (it instanceof LiveDataResult.ErrorException) {
            MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
            View view = blogFragment.getView();
            companion.showError(view != null ? view.getContext() : null, MfErrorEntity.EmptyError.INSTANCE);
            ScreenBlogBinding screenBlogBinding4 = blogFragment.binding;
            if (screenBlogBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenBlogBinding = screenBlogBinding4;
            }
            screenBlogBinding.refresh.setRefreshing(false);
            return;
        }
        if (!(it instanceof LiveDataResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        MfAlertUtils.Companion companion2 = MfAlertUtils.INSTANCE;
        View view2 = blogFragment.getView();
        companion2.showError(view2 != null ? view2.getContext() : null, ((LiveDataResult.Failure) it).getErr());
        ScreenBlogBinding screenBlogBinding5 = blogFragment.binding;
        if (screenBlogBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenBlogBinding = screenBlogBinding5;
        }
        screenBlogBinding.refresh.setRefreshing(false);
    }

    private final ArticleAdapter getMAdapter() {
        return (ArticleAdapter) this.mAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArticleAdapter mAdapter_delegate$lambda$1(BlogFragment blogFragment) {
        BlogFragment$mAdapter$2$1 blogFragment$mAdapter$2$1 = new BlogFragment$mAdapter$2$1(blogFragment);
        ScreenBlogBinding screenBlogBinding = blogFragment.binding;
        if (screenBlogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenBlogBinding = null;
        }
        Context context = screenBlogBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ArticleAdapter(blogFragment$mAdapter$2$1, SingletonImageLoader.get(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openArticleDetail(BlogArticle article) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Trackers.INSTANCE.trackEvent(new TrackableEvent.BlogLink(article.getLink()));
            BlogArticleActivity.INSTANCE.launch(activity, article);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenBlogBinding inflate = ScreenBlogBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ScreenBlogBinding screenBlogBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        View onInflateView = onInflateView(root);
        ScreenBlogBinding screenBlogBinding2 = this.binding;
        if (screenBlogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenBlogBinding2 = null;
        }
        screenBlogBinding2.blogRecyclerView.setLayoutManager(new LinearLayoutManager(onInflateView.getContext(), 1, false));
        ScreenBlogBinding screenBlogBinding3 = this.binding;
        if (screenBlogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenBlogBinding3 = null;
        }
        screenBlogBinding3.blogRecyclerView.setAdapter(getMAdapter());
        ScreenBlogBinding screenBlogBinding4 = this.binding;
        if (screenBlogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenBlogBinding4 = null;
        }
        RecyclerView recyclerView = screenBlogBinding4.blogRecyclerView;
        ViewUtils.Companion companion = ViewUtils.INSTANCE;
        Context context = onInflateView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.addItemDecoration(companion.getDividerItemDecoration(context, R.drawable.divider_lightest_1dp_margin_h_16dp, true));
        ScreenBlogBinding screenBlogBinding5 = this.binding;
        if (screenBlogBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenBlogBinding = screenBlogBinding5;
        }
        screenBlogBinding.refresh.setOnRefreshListener(this);
        return onInflateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getMBlogViewModel().getArticleListLiveData().observe(getViewLifecycleOwner(), this.mArticleListObserver);
        setLoading(false);
        onRefresh();
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.Blog;
    }

    @Override // com.moneyfarm.MfAbsFragment
    public CharSequence getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13949getHomeTabBlogJxLJQgU(), new MfSParam[0]);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        getMDashboardViewModel().setBlogOpen();
        getMBlogViewModel().fetchBlogArticles();
    }

    @Override // com.moneyfarm.MfAbsFragment
    public void customizeToolbar(Toolbar toolbar) {
        ToolbarUtils.setupForTitle$default(ToolbarUtils.INSTANCE, toolbar, 0, 1, null);
    }

    public final void scrollToTop() {
        ScreenBlogBinding screenBlogBinding = this.binding;
        if (screenBlogBinding != null) {
            if (screenBlogBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenBlogBinding = null;
            }
            screenBlogBinding.blogRecyclerView.smoothScrollToPosition(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BlogFragment.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B#\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u0018\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\"\u0010\u001c\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u001f\u001a\u00020\u0013H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/dashboard/blog/BlogFragment$ArticleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/moneyfarm/sections/dashboard/blog/BlogFragment$ArticleAdapter$ArticleViewHolder;", "openArticleCallback", "Lkotlin/Function1;", "Lcom/moneyfarm/data/legacy/BlogArticle;", "", "imageLoader", "Lcoil3/ImageLoader;", "<init>", "(Lkotlin/jvm/functions/Function1;Lcoil3/ImageLoader;)V", "value", "", "articles", "getArticles", "()Ljava/util/List;", "setArticles", "(Ljava/util/List;)V", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemCount", "onBindViewHolder", "holder", "getLayout", "Landroid/view/View;", "kotlin.jvm.PlatformType", "layoutRes", "ArticleViewHolder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ArticleAdapter extends RecyclerView.Adapter<ArticleViewHolder> {
        private List<BlogArticle> articles;
        private final ImageLoader imageLoader;
        private final Function1<BlogArticle, Unit> openArticleCallback;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return position == 0 ? 0 : 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ArticleAdapter(Function1<? super BlogArticle, Unit> openArticleCallback, ImageLoader imageLoader) {
            Intrinsics.checkNotNullParameter(openArticleCallback, "openArticleCallback");
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            this.openArticleCallback = openArticleCallback;
            this.imageLoader = imageLoader;
            this.articles = CollectionsKt.emptyList();
        }

        public final List<BlogArticle> getArticles() {
            return this.articles;
        }

        public final void setArticles(List<BlogArticle> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.articles = value;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ArticleViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (viewType == 0) {
                Function1<BlogArticle, Unit> function1 = this.openArticleCallback;
                View layout = getLayout(parent, R.layout.entry_blog_article_large);
                Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
                return new ArticleViewHolder(function1, layout);
            }
            if (viewType == 1) {
                Function1<BlogArticle, Unit> function12 = this.openArticleCallback;
                View layout2 = getLayout(parent, R.layout.entry_blog_article_normal);
                Intrinsics.checkNotNullExpressionValue(layout2, "getLayout(...)");
                return new ArticleViewHolder(function12, layout2);
            }
            throw new IllegalStateException("ViewType " + viewType + " not supported");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.articles.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ArticleViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(this.articles.get(position), this.imageLoader);
        }

        private final View getLayout(ViewGroup parent, int layoutRes) {
            return LayoutInflater.from(parent.getContext()).inflate(layoutRes, parent, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: BlogFragment.kt */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J&\u0010\u0013\u001a\u00020\u0005*\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/dashboard/blog/BlogFragment$ArticleAdapter$ArticleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "openArticleCallback", "Lkotlin/Function1;", "Lcom/moneyfarm/data/legacy/BlogArticle;", "", "view", "Landroid/view/View;", "<init>", "(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V", "bind", "blogArticle", "imageLoader", "Lcoil3/ImageLoader;", "getTextView", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "id", "", "setup", "Landroid/widget/ImageView;", "placeholder", "data", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ArticleViewHolder extends RecyclerView.ViewHolder {
            private final Function1<BlogArticle, Unit> openArticleCallback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public ArticleViewHolder(Function1<? super BlogArticle, Unit> openArticleCallback, View view) {
                super(view);
                Intrinsics.checkNotNullParameter(openArticleCallback, "openArticleCallback");
                Intrinsics.checkNotNullParameter(view, "view");
                this.openArticleCallback = openArticleCallback;
            }

            public final void bind(final BlogArticle blogArticle, ImageLoader imageLoader) {
                Pair pair;
                Intrinsics.checkNotNullParameter(blogArticle, "blogArticle");
                Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
                this.itemView.findViewById(R.id.entry_blog).setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.blog.BlogFragment$ArticleAdapter$ArticleViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BlogFragment.ArticleAdapter.ArticleViewHolder.bind$lambda$0(BlogFragment.ArticleAdapter.ArticleViewHolder.this, blogArticle, view);
                    }
                });
                getTextView(R.id.article_title).setText(blogArticle.getTitle());
                getTextView(R.id.article_category).setText((CharSequence) CollectionsKt.first((List) blogArticle.getCategories()));
                getTextView(R.id.article_date).setText(getReadableAddress.getFormattedDate(blogArticle));
                ImageView imageView = (ImageView) this.itemView.findViewById(R.id.article_image_large);
                if (imageView == null || (pair = TuplesKt.to(imageView, Integer.valueOf(R.drawable.ic_picture_placeholder_large))) == null) {
                    ImageView imageView2 = (ImageView) this.itemView.findViewById(R.id.article_image_small);
                    pair = imageView2 != null ? TuplesKt.to(imageView2, Integer.valueOf(R.drawable.ic_picture_placeholder_small)) : null;
                }
                if (pair != null) {
                    setup((ImageView) pair.getFirst(), imageLoader, ((Number) pair.getSecond()).intValue(), blogArticle.getImage());
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void bind$lambda$0(ArticleViewHolder articleViewHolder, BlogArticle blogArticle, View view) {
                articleViewHolder.openArticleCallback.invoke(blogArticle);
            }

            private final TextView getTextView(int id) {
                return (TextView) this.itemView.findViewById(id);
            }

            public final void setup(ImageView imageView, ImageLoader imageLoader, int i, String str) {
                Intrinsics.checkNotNullParameter(imageView, "<this>");
                Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
                imageView.setClipToOutline(true);
                Context context = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                imageLoader.enqueue(ImageRequests_androidKt.error(ImageRequests_androidKt.placeholder(ImageRequestsKt.crossfade(ImageRequests_androidKt.target(new ImageRequest.Builder(context).data(str), imageView), true), i), i).build());
            }
        }
    }
}
