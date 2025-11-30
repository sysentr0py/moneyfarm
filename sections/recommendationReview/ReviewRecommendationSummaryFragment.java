package com.moneyfarm.sections.recommendationReview;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.databinding.EntryReviewRecommendationSummaryBinding;
import com.moneyfarm.databinding.ScreenReviewRecommendationSummaryBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewSummary;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.TagView;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import io.supercharge.shimmerlayout.ShimmerLayout;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ReviewRecommendationSummaryFragment.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0018H\u0016J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u001a\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0014\u0010$\u001a\u00020\"*\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u001e\u0010%\u001a\u00020\"*\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J \u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020\"H\u0002R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u00061"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationSummaryFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute;", "<init>", "()V", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "mReviewRecommendationViewModel", "Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel;", "getMReviewRecommendationViewModel", "()Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel;", "mReviewRecommendationViewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenReviewRecommendationSummaryBinding;", "navArgs", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationSummaryFragmentArgs;", "getNavArgs", "()Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationSummaryFragmentArgs;", "navArgs$delegate", "Landroidx/navigation/NavArgsLazy;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "addEntries", "addEntry", "entry", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary$Entry;", "getCustomTag", "Lcom/moneyfarm/ui/TagView;", "context", "Landroid/content/Context;", "text", "style", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationSummaryFragment$CustomTagStyle;", "navigateNext", "CustomTagStyle", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ReviewRecommendationSummaryFragment extends AbsNavigationFlowFragment<ReviewRecommendationRoute> {
    public static final int $stable = 8;
    private ScreenReviewRecommendationSummaryBinding binding;

    /* renamed from: mReviewRecommendationViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mReviewRecommendationViewModel;

    /* renamed from: navArgs$delegate, reason: from kotlin metadata */
    private final NavArgsLazy navArgs;
    private final ActivityResultLauncher<String> requestPermissionLauncher;

    /* compiled from: ReviewRecommendationSummaryFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CustomTagStyle.values().length];
            try {
                iArr[CustomTagStyle.Added.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CustomTagStyle.Removed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CustomTagStyle.Unchanged.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ReviewRecommendationSummaryFragment() {
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ReviewRecommendationSummaryFragment.requestPermissionLauncher$lambda$0(ReviewRecommendationSummaryFragment.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = registerForActivityResult;
        final ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder mReviewRecommendationViewModel_delegate$lambda$1;
                mReviewRecommendationViewModel_delegate$lambda$1 = ReviewRecommendationSummaryFragment.mReviewRecommendationViewModel_delegate$lambda$1(ReviewRecommendationSummaryFragment.this);
                return mReviewRecommendationViewModel_delegate$lambda$1;
            }
        };
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.mReviewRecommendationViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<RecommendationReviewViewModel>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final RecommendationReviewViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function02;
                Function0 function05 = function03;
                Function0 function06 = function0;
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(RecommendationReviewViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.navArgs = new NavArgsLazy(Reflection.getOrCreateKotlinClass(ReviewRecommendationSummaryFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$special$$inlined$navArgs$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                Bundle arguments = Fragment.this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " has null arguments");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ReviewRecommendationSummaryFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationSummaryFragment$CustomTagStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Added", "Removed", "Unchanged", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class CustomTagStyle {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CustomTagStyle[] $VALUES;
        public static final CustomTagStyle Added = new CustomTagStyle("Added", 0);
        public static final CustomTagStyle Removed = new CustomTagStyle("Removed", 1);
        public static final CustomTagStyle Unchanged = new CustomTagStyle("Unchanged", 2);

        private static final /* synthetic */ CustomTagStyle[] $values() {
            return new CustomTagStyle[]{Added, Removed, Unchanged};
        }

        public static EnumEntries<CustomTagStyle> getEntries() {
            return $ENTRIES;
        }

        public static CustomTagStyle valueOf(String str) {
            return (CustomTagStyle) Enum.valueOf(CustomTagStyle.class, str);
        }

        public static CustomTagStyle[] values() {
            return (CustomTagStyle[]) $VALUES.clone();
        }

        private CustomTagStyle(String str, int i) {
        }

        static {
            CustomTagStyle[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$0(ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(reviewRecommendationSummaryFragment), null, null, new ReviewRecommendationSummaryFragment$requestPermissionLauncher$1$1(reviewRecommendationSummaryFragment, null), 3, null);
            return;
        }
        PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
        Context requireContext = reviewRecommendationSummaryFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        companion.showRationaleForWriteExternalStorage(requireContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecommendationReviewViewModel getMReviewRecommendationViewModel() {
        return (RecommendationReviewViewModel) this.mReviewRecommendationViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder mReviewRecommendationViewModel_delegate$lambda$1(ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment) {
        Intrinsics.checkNotNull(reviewRecommendationSummaryFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.recommendationReview.ReviewRecommendationRoute>");
        return ParametersHolderKt.parametersOf(reviewRecommendationSummaryFragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ReviewRecommendationSummaryFragmentArgs getNavArgs() {
        return (ReviewRecommendationSummaryFragmentArgs) this.navArgs.getValue();
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.AccountPortfolioRecommendation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenReviewRecommendationSummaryBinding inflate = ScreenReviewRecommendationSummaryBinding.inflate(getLayoutInflater(), container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        ScrollView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        View onInflateView = onInflateView(root);
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15960getPortfolioRecommendationsTitleJxLJQgU(), new MfSParam[0]));
        return onInflateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getMReviewRecommendationViewModel().getReviewSubmitLiveData().observe(getViewLifecycleOwner(), new ReviewRecommendationSummaryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$3;
                onViewCreated$lambda$3 = ReviewRecommendationSummaryFragment.onViewCreated$lambda$3(ReviewRecommendationSummaryFragment.this, (LiveDataResult) obj);
                return onViewCreated$lambda$3;
            }
        }));
        ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding = this.binding;
        if (screenReviewRecommendationSummaryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenReviewRecommendationSummaryBinding = null;
        }
        LayoutInflater from = LayoutInflater.from(getContext());
        screenReviewRecommendationSummaryBinding.reviewRecommendationSummaryTitle.setText(getNavArgs().getSummary().getTitle());
        LinearLayout linearLayout = screenReviewRecommendationSummaryBinding.reviewRecommendationSummaryChanges;
        Intrinsics.checkNotNull(linearLayout);
        Intrinsics.checkNotNull(from);
        addEntries(linearLayout, from);
        screenReviewRecommendationSummaryBinding.reviewRecommendationSummaryUnchangedTitle.setText(getNavArgs().getSummary().getUnchangedTitle());
        LinearLayout linearLayout2 = screenReviewRecommendationSummaryBinding.reviewRecommendationSummaryUnchanged;
        Intrinsics.checkNotNull(linearLayout2);
        addEntries(linearLayout2, from);
        CardView reviewRecommendationSummaryUnchangedCard = screenReviewRecommendationSummaryBinding.reviewRecommendationSummaryUnchangedCard;
        Intrinsics.checkNotNullExpressionValue(reviewRecommendationSummaryUnchangedCard, "reviewRecommendationSummaryUnchangedCard");
        reviewRecommendationSummaryUnchangedCard.setVisibility(linearLayout2.getChildCount() > 0 ? 0 : 8);
        ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding2 = this.binding;
        if (screenReviewRecommendationSummaryBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenReviewRecommendationSummaryBinding2 = null;
        }
        ShimmerLayout skeleton = screenReviewRecommendationSummaryBinding2.suitabilityReportConfirmation.skeleton;
        Intrinsics.checkNotNullExpressionValue(skeleton, "skeleton");
        ViewUtilsKt.applyShimmerEffect(skeleton);
        ButtonSimple buttonSimple = screenReviewRecommendationSummaryBinding.reviewRecommendationSummaryCta;
        buttonSimple.setStyle(getNavArgs().getSummary().getCtaStyle());
        ButtonSimple.setText$default(buttonSimple, getNavArgs().getSummary().getCtaLabel(), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ReviewRecommendationSummaryFragment.onViewCreated$lambda$8$lambda$7$lambda$6(ReviewRecommendationSummaryFragment.this, view2);
            }
        });
        if (getMReviewRecommendationViewModel().isReportEnabled()) {
            ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding3 = this.binding;
            if (screenReviewRecommendationSummaryBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenReviewRecommendationSummaryBinding3 = null;
            }
            screenReviewRecommendationSummaryBinding3.reviewRecommendationSummaryCta.setEnabled(false);
            ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding4 = this.binding;
            if (screenReviewRecommendationSummaryBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenReviewRecommendationSummaryBinding4 = null;
            }
            ConstraintLayout root = screenReviewRecommendationSummaryBinding4.suitabilityReportConfirmation.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(0);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ReviewRecommendationSummaryFragment$onViewCreated$3(this, null), 3, null);
        } else {
            ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding5 = this.binding;
            if (screenReviewRecommendationSummaryBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenReviewRecommendationSummaryBinding5 = null;
            }
            screenReviewRecommendationSummaryBinding5.reviewRecommendationSummaryCta.setEnabled(true);
            ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding6 = this.binding;
            if (screenReviewRecommendationSummaryBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenReviewRecommendationSummaryBinding6 = null;
            }
            ConstraintLayout root2 = screenReviewRecommendationSummaryBinding6.suitabilityReportConfirmation.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            root2.setVisibility(8);
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ReviewRecommendationSummaryFragment$onViewCreated$4(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment, LiveDataResult liveDataResult) {
        if (liveDataResult instanceof LiveDataResult.Success) {
            reviewRecommendationSummaryFragment.setLoading(false);
            reviewRecommendationSummaryFragment.navigateNext();
        } else if (liveDataResult instanceof LiveDataResult.Loading) {
            reviewRecommendationSummaryFragment.setLoading(((LiveDataResult.Loading) liveDataResult).getLoading());
        } else if (liveDataResult instanceof LiveDataResult.Failure) {
            MfAlertUtils.INSTANCE.showError(reviewRecommendationSummaryFragment.getActivity(), ((LiveDataResult.Failure) liveDataResult).getErr());
            reviewRecommendationSummaryFragment.setLoading(false);
        } else {
            if (!(liveDataResult instanceof LiveDataResult.ErrorException)) {
                throw new NoWhenBranchMatchedException();
            }
            MfAlertUtils.INSTANCE.showError(reviewRecommendationSummaryFragment.getActivity(), MfError.INSTANCE.parse(((LiveDataResult.ErrorException) liveDataResult).getErr()));
            reviewRecommendationSummaryFragment.setLoading(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$8$lambda$7$lambda$6(ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment, View view) {
        reviewRecommendationSummaryFragment.getMReviewRecommendationViewModel().submitReview();
    }

    private final void addEntries(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        addEntry(viewGroup, layoutInflater, getNavArgs().getSummary().getInvestmentAllocation());
        addEntry(viewGroup, layoutInflater, getNavArgs().getSummary().getInvestmentStyle());
        addEntry(viewGroup, layoutInflater, getNavArgs().getSummary().getLevel());
        addEntry(viewGroup, layoutInflater, getNavArgs().getSummary().getTimeHorizon());
        addEntry(viewGroup, layoutInflater, getNavArgs().getSummary().getThemes());
    }

    private final void addEntry(ViewGroup viewGroup, LayoutInflater layoutInflater, RecommendationReviewSummary.Entry entry) {
        if (entry != null) {
            boolean z = entry instanceof RecommendationReviewSummary.Entry.ListEntry;
            if (z) {
                RecommendationReviewSummary.Entry.ListEntry listEntry = (RecommendationReviewSummary.Entry.ListEntry) entry;
                if (listEntry.getPrevValues().isEmpty() && listEntry.getNewValues().isEmpty()) {
                    return;
                }
            }
            ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding = this.binding;
            ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding2 = null;
            if (screenReviewRecommendationSummaryBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenReviewRecommendationSummaryBinding = null;
            }
            if (!Intrinsics.areEqual(viewGroup, screenReviewRecommendationSummaryBinding.reviewRecommendationSummaryChanges) || entry.isChanged()) {
                ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding3 = this.binding;
                if (screenReviewRecommendationSummaryBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenReviewRecommendationSummaryBinding2 = screenReviewRecommendationSummaryBinding3;
                }
                if (Intrinsics.areEqual(viewGroup, screenReviewRecommendationSummaryBinding2.reviewRecommendationSummaryUnchanged) && entry.isChanged()) {
                    return;
                }
                EntryReviewRecommendationSummaryBinding inflate = EntryReviewRecommendationSummaryBinding.inflate(layoutInflater);
                inflate.reviewRecommendationSummaryEntryLabel.setText(entry.getLabel());
                ChipGroup chipGroup = inflate.reviewRecommendationSummaryEntryValues;
                if (entry instanceof RecommendationReviewSummary.Entry.SimpleEntry) {
                    RecommendationReviewSummary.Entry.SimpleEntry simpleEntry = (RecommendationReviewSummary.Entry.SimpleEntry) entry;
                    if (simpleEntry.isChanged()) {
                        Context context = chipGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        chipGroup.addView(getCustomTag(context, simpleEntry.getPrevValue(), CustomTagStyle.Removed));
                        Context context2 = chipGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        chipGroup.addView(getCustomTag(context2, simpleEntry.getNewValue(), CustomTagStyle.Added));
                    } else {
                        Context context3 = chipGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        chipGroup.addView(getCustomTag(context3, simpleEntry.getPrevValue(), CustomTagStyle.Unchanged));
                    }
                } else {
                    if (!z) {
                        throw new NoWhenBranchMatchedException();
                    }
                    RecommendationReviewSummary.Entry.ListEntry listEntry2 = (RecommendationReviewSummary.Entry.ListEntry) entry;
                    Set<String> intersect = CollectionsKt.intersect(listEntry2.getPrevValues(), CollectionsKt.toSet(listEntry2.getNewValues()));
                    for (String str : intersect) {
                        Context context4 = chipGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        chipGroup.addView(getCustomTag(context4, str, CustomTagStyle.Unchanged));
                    }
                    for (String str2 : CollectionsKt.minus((Iterable) listEntry2.getPrevValues(), (Iterable) intersect)) {
                        Context context5 = chipGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        chipGroup.addView(getCustomTag(context5, str2, CustomTagStyle.Removed));
                    }
                    for (String str3 : CollectionsKt.minus((Iterable) listEntry2.getNewValues(), (Iterable) intersect)) {
                        Context context6 = chipGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        chipGroup.addView(getCustomTag(context6, "+ " + str3, CustomTagStyle.Added));
                    }
                }
                viewGroup.addView(inflate.getRoot());
            }
        }
    }

    private final TagView getCustomTag(Context context, String text, CustomTagStyle style) {
        int i;
        int i2;
        Integer valueOf;
        TagView tagView = new TagView(context, null, 2, null);
        int i3 = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
        if (i3 == 1) {
            i = R.style.Label2;
            i2 = R.color.TextLabelRegular;
            valueOf = Integer.valueOf(R.color.InterfaceFeedbackPositiveLightest);
        } else if (i3 == 2) {
            i = R.style.Label2;
            i2 = R.color.TextLabelLight;
            valueOf = Integer.valueOf(R.color.InterfaceNeutralLightest);
            tagView.setPaintFlags(tagView.getPaintFlags() | 16);
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            isNotAttached.setPaddingRes(tagView, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin0), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin0), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin0), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin0));
            i = R.style.Label1;
            i2 = R.color.TextLabelRegular;
            valueOf = null;
        }
        TagView tagView2 = tagView;
        DSExtensionsKt.setTextStyle(tagView2, Integer.valueOf(i));
        DSExtensionsKt.setTextColorRes(tagView2, i2);
        if (valueOf != null) {
            tagView.getBackground().setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(context.getColor(valueOf.intValue()), BlendModeCompat.SRC_ATOP));
        } else {
            tagView.setBackground(null);
        }
        DSExtensionsKt.setTextAndHideIfEmpty(tagView2, text);
        return tagView;
    }

    private final void navigateNext() {
        getMReviewRecommendationViewModel().onSuccess(getNavArgs().getSummary().getPortfolioId());
    }
}
