package com.moneyfarm.sections.applypromo;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.databinding.ScreenApplyPromoBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.applypromo.ApplyPromoActivity;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.UiModelCta;
import io.sentry.Session;
import io.sentry.rrweb.RRWebVideoEvent;
import io.supercharge.shimmerlayout.ShimmerLayout;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ApplyPromoActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromoActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "ApplyPromoFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ApplyPromoActivity extends MfAbsPinActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ApplyPromoActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromoActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "code", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) ApplyPromoActivity.class).putExtra("code", code));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, ApplyPromoFragment.INSTANCE.newInstance(getIntent().getStringExtra("code"))).commitAllowingStateLoss();
    }

    /* compiled from: ApplyPromoActivity.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0002J2\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002J\f\u0010$\u001a\u00020\u0017*\u00020%H\u0002J\u0014\u0010&\u001a\u00020\u0017*\u00020%2\u0006\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromoActivity$ApplyPromoFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "binding", "Lcom/moneyfarm/databinding/ScreenApplyPromoBinding;", "viewModel", "Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/applypromo/ApplyPromoViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "showSkeleton", "showContent", "Lcom/moneyfarm/ui/ButtonSimple;", "animationRes", "", "title", "", "description", "primaryCta", "Lcom/moneyfarm/ui/models/UiModelCta;", "secondaryCta", Session.JsonKeys.INIT, "Lio/supercharge/shimmerlayout/ShimmerLayout;", "show", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ApplyPromoFragment extends MfAbsFragment {
        private ScreenApplyPromoBinding binding;

        /* renamed from: viewModel$delegate, reason: from kotlin metadata */
        private final Lazy viewModel;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public ApplyPromoFragment() {
            final ApplyPromoFragment applyPromoFragment = this;
            final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.applypromo.ApplyPromoActivity$ApplyPromoFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder viewModel_delegate$lambda$0;
                    viewModel_delegate$lambda$0 = ApplyPromoActivity.ApplyPromoFragment.viewModel_delegate$lambda$0(ApplyPromoActivity.ApplyPromoFragment.this);
                    return viewModel_delegate$lambda$0;
                }
            };
            final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.applypromo.ApplyPromoActivity$ApplyPromoFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function03 = null;
            this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ApplyPromoViewModel>() { // from class: com.moneyfarm.sections.applypromo.ApplyPromoActivity$ApplyPromoFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.applypromo.ApplyPromoViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final ApplyPromoViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = qualifier;
                    Function0 function04 = function02;
                    Function0 function05 = function03;
                    Function0 function06 = function0;
                    ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ApplyPromoViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
        }

        /* compiled from: ApplyPromoActivity.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromoActivity$ApplyPromoFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/applypromo/ApplyPromoActivity$ApplyPromoFragment;", "code", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ApplyPromoFragment newInstance(String code) {
                ApplyPromoFragment applyPromoFragment = new ApplyPromoFragment();
                Bundle bundle = new Bundle();
                bundle.putString("code", code);
                applyPromoFragment.setArguments(bundle);
                return applyPromoFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.ApplyPromoCode;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder viewModel_delegate$lambda$0(ApplyPromoFragment applyPromoFragment) {
            return ParametersHolderKt.parametersOf(applyPromoFragment.getArguments());
        }

        public final ApplyPromoViewModel getViewModel() {
            return (ApplyPromoViewModel) this.viewModel.getValue();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenApplyPromoBinding inflate = ScreenApplyPromoBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNull(inflate);
            this.binding = inflate;
            ConstraintLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13042getApplyPromoTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
            ConstraintLayout root2 = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "with(...)");
            return root2;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            ScreenApplyPromoBinding screenApplyPromoBinding = this.binding;
            if (screenApplyPromoBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenApplyPromoBinding = null;
            }
            ShimmerLayout iconSkeleton = screenApplyPromoBinding.iconSkeleton;
            Intrinsics.checkNotNullExpressionValue(iconSkeleton, "iconSkeleton");
            init(iconSkeleton);
            ScreenApplyPromoBinding screenApplyPromoBinding2 = this.binding;
            if (screenApplyPromoBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenApplyPromoBinding2 = null;
            }
            ShimmerLayout titleSkeleton = screenApplyPromoBinding2.titleSkeleton;
            Intrinsics.checkNotNullExpressionValue(titleSkeleton, "titleSkeleton");
            init(titleSkeleton);
            ScreenApplyPromoBinding screenApplyPromoBinding3 = this.binding;
            if (screenApplyPromoBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenApplyPromoBinding3 = null;
            }
            ShimmerLayout descriptionSkeleton = screenApplyPromoBinding3.descriptionSkeleton;
            Intrinsics.checkNotNullExpressionValue(descriptionSkeleton, "descriptionSkeleton");
            init(descriptionSkeleton);
            getViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new ApplyPromoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.applypromo.ApplyPromoActivity$ApplyPromoFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$2;
                    onViewCreated$lambda$2 = ApplyPromoActivity.ApplyPromoFragment.onViewCreated$lambda$2(ApplyPromoActivity.ApplyPromoFragment.this, (AppRoute.RouteTo) obj);
                    return onViewCreated$lambda$2;
                }
            }));
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ApplyPromoActivity$ApplyPromoFragment$onViewCreated$2(this, null), 3, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$2(ApplyPromoFragment applyPromoFragment, AppRoute.RouteTo routeTo) {
            AppRouter appRouter = applyPromoFragment.getAppRouter();
            ScreenApplyPromoBinding screenApplyPromoBinding = applyPromoFragment.binding;
            if (screenApplyPromoBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenApplyPromoBinding = null;
            }
            Context context = screenApplyPromoBinding.getRoot().getContext();
            Intrinsics.checkNotNull(routeTo);
            AppRouter.navigateTo$default(appRouter, context, routeTo, false, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showSkeleton() {
            ScreenApplyPromoBinding screenApplyPromoBinding = this.binding;
            if (screenApplyPromoBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenApplyPromoBinding = null;
            }
            ShimmerLayout iconSkeleton = screenApplyPromoBinding.iconSkeleton;
            Intrinsics.checkNotNullExpressionValue(iconSkeleton, "iconSkeleton");
            show(iconSkeleton, true);
            ShimmerLayout titleSkeleton = screenApplyPromoBinding.titleSkeleton;
            Intrinsics.checkNotNullExpressionValue(titleSkeleton, "titleSkeleton");
            show(titleSkeleton, true);
            ShimmerLayout descriptionSkeleton = screenApplyPromoBinding.descriptionSkeleton;
            Intrinsics.checkNotNullExpressionValue(descriptionSkeleton, "descriptionSkeleton");
            show(descriptionSkeleton, true);
            LottieAnimationView icon = screenApplyPromoBinding.icon;
            Intrinsics.checkNotNullExpressionValue(icon, "icon");
            icon.setVisibility(4);
            TextView title = screenApplyPromoBinding.title;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            title.setVisibility(4);
            TextView description = screenApplyPromoBinding.description;
            Intrinsics.checkNotNullExpressionValue(description, "description");
            description.setVisibility(4);
            ButtonSimple primaryCta = screenApplyPromoBinding.primaryCta;
            Intrinsics.checkNotNullExpressionValue(primaryCta, "primaryCta");
            primaryCta.setVisibility(8);
            ButtonSimple secondaryCta = screenApplyPromoBinding.secondaryCta;
            Intrinsics.checkNotNullExpressionValue(secondaryCta, "secondaryCta");
            secondaryCta.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ButtonSimple showContent(int animationRes, String title, String description, final UiModelCta primaryCta, final UiModelCta secondaryCta) {
            boolean z;
            ScreenApplyPromoBinding screenApplyPromoBinding = this.binding;
            if (screenApplyPromoBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenApplyPromoBinding = null;
            }
            ShimmerLayout iconSkeleton = screenApplyPromoBinding.iconSkeleton;
            Intrinsics.checkNotNullExpressionValue(iconSkeleton, "iconSkeleton");
            show(iconSkeleton, false);
            ShimmerLayout titleSkeleton = screenApplyPromoBinding.titleSkeleton;
            Intrinsics.checkNotNullExpressionValue(titleSkeleton, "titleSkeleton");
            show(titleSkeleton, false);
            ShimmerLayout descriptionSkeleton = screenApplyPromoBinding.descriptionSkeleton;
            Intrinsics.checkNotNullExpressionValue(descriptionSkeleton, "descriptionSkeleton");
            show(descriptionSkeleton, false);
            LottieAnimationView lottieAnimationView = screenApplyPromoBinding.icon;
            Intrinsics.checkNotNull(lottieAnimationView);
            lottieAnimationView.setVisibility(0);
            DSExtensionsKt.setAnimationResourceAndHideIfEmpty(lottieAnimationView, animationRes);
            LottieAnimationParam[] customizeAnimation = ApplyPromo.INSTANCE.customizeAnimation(animationRes);
            DSExtensionsKt.setAnimationCustomization(lottieAnimationView, (LottieAnimationParam[]) Arrays.copyOf(customizeAnimation, customizeAnimation.length));
            ScreenApplyPromoBinding screenApplyPromoBinding2 = this.binding;
            if (screenApplyPromoBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenApplyPromoBinding2 = null;
            }
            TextView title2 = screenApplyPromoBinding2.title;
            Intrinsics.checkNotNullExpressionValue(title2, "title");
            DSExtensionsKt.setTextAndHideIfEmpty(title2, title);
            ScreenApplyPromoBinding screenApplyPromoBinding3 = this.binding;
            if (screenApplyPromoBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenApplyPromoBinding3 = null;
            }
            TextView description2 = screenApplyPromoBinding3.description;
            Intrinsics.checkNotNullExpressionValue(description2, "description");
            DSExtensionsKt.setTextAndHideIfEmpty(description2, description);
            ScreenApplyPromoBinding screenApplyPromoBinding4 = this.binding;
            if (screenApplyPromoBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenApplyPromoBinding4 = null;
            }
            ButtonSimple buttonSimple = screenApplyPromoBinding4.primaryCta;
            buttonSimple.setStyle(primaryCta.getStyle());
            ButtonSimple.setText$default(buttonSimple, primaryCta.getLabel(), false, 2, null);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.applypromo.ApplyPromoActivity$ApplyPromoFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ApplyPromoActivity.ApplyPromoFragment.showContent$lambda$10$lambda$6$lambda$5(ApplyPromoActivity.ApplyPromoFragment.this, primaryCta, view);
                }
            });
            Intrinsics.checkNotNull(buttonSimple);
            buttonSimple.setVisibility(0);
            ScreenApplyPromoBinding screenApplyPromoBinding5 = this.binding;
            if (screenApplyPromoBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenApplyPromoBinding5 = null;
            }
            ButtonSimple buttonSimple2 = screenApplyPromoBinding5.secondaryCta;
            Intrinsics.checkNotNull(buttonSimple2);
            ButtonSimple buttonSimple3 = buttonSimple2;
            if (secondaryCta != null) {
                buttonSimple2.setStyle(secondaryCta.getStyle());
                ButtonSimple.setText$default(buttonSimple2, secondaryCta.getLabel(), false, 2, null);
                buttonSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.applypromo.ApplyPromoActivity$ApplyPromoFragment$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ApplyPromoActivity.ApplyPromoFragment.showContent$lambda$10$lambda$9$lambda$8$lambda$7(ApplyPromoActivity.ApplyPromoFragment.this, secondaryCta, view);
                    }
                });
                z = true;
            } else {
                z = false;
            }
            buttonSimple3.setVisibility(z ? 0 : 8);
            Intrinsics.checkNotNullExpressionValue(buttonSimple2, "with(...)");
            return buttonSimple2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showContent$lambda$10$lambda$6$lambda$5(ApplyPromoFragment applyPromoFragment, UiModelCta uiModelCta, View view) {
            ApplyPromoViewModel viewModel = applyPromoFragment.getViewModel();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewModel.onAction(context, uiModelCta.getAction());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showContent$lambda$10$lambda$9$lambda$8$lambda$7(ApplyPromoFragment applyPromoFragment, UiModelCta uiModelCta, View view) {
            ApplyPromoViewModel viewModel = applyPromoFragment.getViewModel();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewModel.onAction(context, uiModelCta.getAction());
        }

        private final void init(ShimmerLayout shimmerLayout) {
            ViewUtilsKt.applyShimmerEffect(shimmerLayout);
            shimmerLayout.setVisibility(8);
        }

        private final void show(ShimmerLayout shimmerLayout, boolean z) {
            if (!z) {
                shimmerLayout.stopShimmerAnimation();
                shimmerLayout.setVisibility(8);
            } else {
                shimmerLayout.setVisibility(0);
                shimmerLayout.startShimmerAnimation();
            }
        }
    }
}
