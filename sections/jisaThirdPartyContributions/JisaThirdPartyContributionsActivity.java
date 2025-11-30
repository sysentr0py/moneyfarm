package com.moneyfarm.sections.jisaThirdPartyContributions;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.data.publicApi.PayeeDetails;
import com.moneyfarm.databinding.ScreenJisaThirdPartyContributionsBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsActivity;
import com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CopyPasteInfo;
import com.moneyfarm.ui.FullScreenErrorState;
import com.moneyfarm.ui.HeroComponent;
import com.moneyfarm.ui.common.ContentCard;
import io.sentry.rrweb.RRWebVideoEvent;
import io.supercharge.shimmerlayout.ShimmerLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: JisaThirdPartyContributionsActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/jisaThirdPartyContributions/JisaThirdPartyContributionsActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "JisaThirdPartyContributionsFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class JisaThirdPartyContributionsActivity extends MfAbsPinActivity {
    private static final String PORTFOLIO_ID = "PORTFOLIO_ID";
    private static final String PORTFOLIO_NAME = "PORTFOLIO_NAME";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: JisaThirdPartyContributionsActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/jisaThirdPartyContributions/JisaThirdPartyContributionsActivity$Companion;", "", "<init>", "()V", JisaThirdPartyContributionsActivity.PORTFOLIO_ID, "", JisaThirdPartyContributionsActivity.PORTFOLIO_NAME, "launch", "", "context", "Landroid/content/Context;", "externalPortfolioId", "portfolioName", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String externalPortfolioId, String portfolioName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(externalPortfolioId, "externalPortfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            context.startActivity(new Intent(context, (Class<?>) JisaThirdPartyContributionsActivity.class).putExtras(BundleKt.bundleOf(TuplesKt.to(JisaThirdPartyContributionsActivity.PORTFOLIO_ID, externalPortfolioId), TuplesKt.to(JisaThirdPartyContributionsActivity.PORTFOLIO_NAME, portfolioName))));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        JisaThirdPartyContributionsFragment.Companion companion = JisaThirdPartyContributionsFragment.INSTANCE;
        String stringExtra = getIntent().getStringExtra(PORTFOLIO_ID);
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra(PORTFOLIO_NAME);
        beginTransaction.replace(i, companion.newInstance(stringExtra, stringExtra2 != null ? stringExtra2 : "")).commitAllowingStateLoss();
    }

    /* compiled from: JisaThirdPartyContributionsActivity.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J0\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/jisaThirdPartyContributions/JisaThirdPartyContributionsActivity$JisaThirdPartyContributionsFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "mVM", "Lcom/moneyfarm/sections/jisaThirdPartyContributions/JisaThirdPartyContributionsViewModel;", "getMVM", "()Lcom/moneyfarm/sections/jisaThirdPartyContributions/JisaThirdPartyContributionsViewModel;", "mVM$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenJisaThirdPartyContributionsBinding;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "createPaymentDetailsBody", "", "portfolioName", "paymentReference", "payeeName", "sortCode", "accountNumber", "showError", "show", "", "showLoading", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class JisaThirdPartyContributionsFragment extends MfAbsFragment {
        private ScreenJisaThirdPartyContributionsBinding binding;

        /* renamed from: mVM$delegate, reason: from kotlin metadata */
        private final Lazy mVM;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public JisaThirdPartyContributionsFragment() {
            final JisaThirdPartyContributionsFragment jisaThirdPartyContributionsFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsActivity$JisaThirdPartyContributionsFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mVM = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<JisaThirdPartyContributionsViewModel>() { // from class: com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsActivity$JisaThirdPartyContributionsFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final JisaThirdPartyContributionsViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(JisaThirdPartyContributionsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
        }

        /* compiled from: JisaThirdPartyContributionsActivity.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/jisaThirdPartyContributions/JisaThirdPartyContributionsActivity$JisaThirdPartyContributionsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/jisaThirdPartyContributions/JisaThirdPartyContributionsActivity$JisaThirdPartyContributionsFragment;", "portfolioId", "", "portfolioName", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final JisaThirdPartyContributionsFragment newInstance(String portfolioId, String portfolioName) {
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
                JisaThirdPartyContributionsFragment jisaThirdPartyContributionsFragment = new JisaThirdPartyContributionsFragment();
                Bundle bundle = new Bundle();
                bundle.putString(JisaThirdPartyContributionsActivity.PORTFOLIO_ID, portfolioId);
                bundle.putString(JisaThirdPartyContributionsActivity.PORTFOLIO_NAME, portfolioName);
                jisaThirdPartyContributionsFragment.setArguments(bundle);
                return jisaThirdPartyContributionsFragment;
            }
        }

        private final JisaThirdPartyContributionsViewModel getMVM() {
            return (JisaThirdPartyContributionsViewModel) this.mVM.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.JisaThirdPartyContributions;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenJisaThirdPartyContributionsBinding inflate = ScreenJisaThirdPartyContributionsBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            ConstraintLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, getMVM().getScreenTitle(), false, 2, null);
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding2 = this.binding;
            if (screenJisaThirdPartyContributionsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenJisaThirdPartyContributionsBinding2 = null;
            }
            screenJisaThirdPartyContributionsBinding2.jisaHeroComponent.setBGRes(com.moneyfarm.designSystem.R.color.SpaceSecondaryRegular);
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding3 = this.binding;
            if (screenJisaThirdPartyContributionsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenJisaThirdPartyContributionsBinding3 = null;
            }
            screenJisaThirdPartyContributionsBinding3.jisaHeroComponent.setImageRes(R.drawable.illustration_jisa_third_party_contributions);
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding4 = this.binding;
            if (screenJisaThirdPartyContributionsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenJisaThirdPartyContributionsBinding4 = null;
            }
            screenJisaThirdPartyContributionsBinding4.jisaHeroComponent.setTitle(getMVM().getHeaderTitle());
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding5 = this.binding;
            if (screenJisaThirdPartyContributionsBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenJisaThirdPartyContributionsBinding5 = null;
            }
            screenJisaThirdPartyContributionsBinding5.jisaHeroComponent.setMarkdown(getMVM().getHeaderMarkdown());
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding6 = this.binding;
            if (screenJisaThirdPartyContributionsBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenJisaThirdPartyContributionsBinding6 = null;
            }
            screenJisaThirdPartyContributionsBinding6.detailsText.setText(getMVM().getContentDetailsText());
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding7 = this.binding;
            if (screenJisaThirdPartyContributionsBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenJisaThirdPartyContributionsBinding7 = null;
            }
            screenJisaThirdPartyContributionsBinding7.detailsTitle.setText(getMVM().getContentDetailsTitle());
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding8 = this.binding;
            if (screenJisaThirdPartyContributionsBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenJisaThirdPartyContributionsBinding8 = null;
            }
            ShimmerLayout skeletonContainerView = screenJisaThirdPartyContributionsBinding8.skeleton.skeletonContainerView;
            Intrinsics.checkNotNullExpressionValue(skeletonContainerView, "skeletonContainerView");
            ViewUtilsKt.applyShimmerEffect(skeletonContainerView);
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding9 = this.binding;
            if (screenJisaThirdPartyContributionsBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenJisaThirdPartyContributionsBinding = screenJisaThirdPartyContributionsBinding9;
            }
            screenJisaThirdPartyContributionsBinding.errorState.onRetry(new Function0() { // from class: com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsActivity$JisaThirdPartyContributionsFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreateView$lambda$0;
                    onCreateView$lambda$0 = JisaThirdPartyContributionsActivity.JisaThirdPartyContributionsFragment.onCreateView$lambda$0(JisaThirdPartyContributionsActivity.JisaThirdPartyContributionsFragment.this);
                    return onCreateView$lambda$0;
                }
            });
            getMVM().getPaymentDetailsLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsActivity$JisaThirdPartyContributionsFragment$$ExternalSyntheticLambda1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    JisaThirdPartyContributionsActivity.JisaThirdPartyContributionsFragment.onCreateView$lambda$8(JisaThirdPartyContributionsActivity.JisaThirdPartyContributionsFragment.this, (LiveDataResult) obj);
                }
            });
            return onInflateView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onCreateView$lambda$0(JisaThirdPartyContributionsFragment jisaThirdPartyContributionsFragment) {
            String str;
            JisaThirdPartyContributionsViewModel mvm = jisaThirdPartyContributionsFragment.getMVM();
            Bundle arguments = jisaThirdPartyContributionsFragment.getArguments();
            if (arguments == null || (str = arguments.getString(JisaThirdPartyContributionsActivity.PORTFOLIO_ID)) == null) {
                str = "";
            }
            mvm.getPaymentsCoordinates(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$8(final JisaThirdPartyContributionsFragment jisaThirdPartyContributionsFragment, LiveDataResult liveDataResult) {
            String str;
            String str2;
            String str3;
            String str4;
            String accountNumber;
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding = null;
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding2 = null;
            if (liveDataResult instanceof LiveDataResult.Loading) {
                jisaThirdPartyContributionsFragment.showError(false);
                jisaThirdPartyContributionsFragment.showLoading(true);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding3 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding3 = null;
                }
                ButtonSimple bankTransferDetailsShareLink = screenJisaThirdPartyContributionsBinding3.bankTransferDetailsShareLink;
                Intrinsics.checkNotNullExpressionValue(bankTransferDetailsShareLink, "bankTransferDetailsShareLink");
                bankTransferDetailsShareLink.setVisibility(8);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding4 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding4 = null;
                }
                TextView detailsText = screenJisaThirdPartyContributionsBinding4.detailsText;
                Intrinsics.checkNotNullExpressionValue(detailsText, "detailsText");
                detailsText.setVisibility(8);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding5 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding5 = null;
                }
                TextView detailsTitle = screenJisaThirdPartyContributionsBinding5.detailsTitle;
                Intrinsics.checkNotNullExpressionValue(detailsTitle, "detailsTitle");
                detailsTitle.setVisibility(0);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding6 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding6 = null;
                }
                ContentCard contentCardDetails = screenJisaThirdPartyContributionsBinding6.contentCardDetails;
                Intrinsics.checkNotNullExpressionValue(contentCardDetails, "contentCardDetails");
                contentCardDetails.setVisibility(8);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding7 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenJisaThirdPartyContributionsBinding2 = screenJisaThirdPartyContributionsBinding7;
                }
                HeroComponent jisaHeroComponent = screenJisaThirdPartyContributionsBinding2.jisaHeroComponent;
                Intrinsics.checkNotNullExpressionValue(jisaHeroComponent, "jisaHeroComponent");
                jisaHeroComponent.setVisibility(0);
                return;
            }
            if (liveDataResult instanceof LiveDataResult.Success) {
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding8 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding8 = null;
                }
                ButtonSimple bankTransferDetailsShareLink2 = screenJisaThirdPartyContributionsBinding8.bankTransferDetailsShareLink;
                Intrinsics.checkNotNullExpressionValue(bankTransferDetailsShareLink2, "bankTransferDetailsShareLink");
                bankTransferDetailsShareLink2.setVisibility(0);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding9 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding9 = null;
                }
                TextView detailsText2 = screenJisaThirdPartyContributionsBinding9.detailsText;
                Intrinsics.checkNotNullExpressionValue(detailsText2, "detailsText");
                detailsText2.setVisibility(0);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding10 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding10 = null;
                }
                TextView detailsTitle2 = screenJisaThirdPartyContributionsBinding10.detailsTitle;
                Intrinsics.checkNotNullExpressionValue(detailsTitle2, "detailsTitle");
                detailsTitle2.setVisibility(0);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding11 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding11 = null;
                }
                ContentCard contentCardDetails2 = screenJisaThirdPartyContributionsBinding11.contentCardDetails;
                Intrinsics.checkNotNullExpressionValue(contentCardDetails2, "contentCardDetails");
                contentCardDetails2.setVisibility(0);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding12 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding12 = null;
                }
                HeroComponent jisaHeroComponent2 = screenJisaThirdPartyContributionsBinding12.jisaHeroComponent;
                Intrinsics.checkNotNullExpressionValue(jisaHeroComponent2, "jisaHeroComponent");
                jisaHeroComponent2.setVisibility(0);
                jisaThirdPartyContributionsFragment.showError(false);
                jisaThirdPartyContributionsFragment.showLoading(false);
                Bundle arguments = jisaThirdPartyContributionsFragment.getArguments();
                String str5 = "";
                if (arguments == null || (str = arguments.getString(JisaThirdPartyContributionsActivity.PORTFOLIO_NAME)) == null) {
                    str = "";
                }
                LiveDataResult.Success success = (LiveDataResult.Success) liveDataResult;
                String paymentReference = ((JisaThirdPartyContributionsViewModel.PortfolioDetails) success.getData()).getPaymentReference().getPaymentReference();
                String payeeName = ((JisaThirdPartyContributionsViewModel.PortfolioDetails) success.getData()).getPaymentCoordinates().getPayeeName();
                PayeeDetails.AccountNumber accountNumber2 = ((JisaThirdPartyContributionsViewModel.PortfolioDetails) success.getData()).getPaymentCoordinates().getAccountNumber();
                PayeeDetails.AccountNumber.SortCodeAccountNumber sortCodeAccountNumber = accountNumber2 instanceof PayeeDetails.AccountNumber.SortCodeAccountNumber ? (PayeeDetails.AccountNumber.SortCodeAccountNumber) accountNumber2 : null;
                if (sortCodeAccountNumber == null || (str2 = sortCodeAccountNumber.getSortCode()) == null) {
                    str2 = "";
                }
                PayeeDetails.AccountNumber accountNumber3 = ((JisaThirdPartyContributionsViewModel.PortfolioDetails) success.getData()).getPaymentCoordinates().getAccountNumber();
                PayeeDetails.AccountNumber.SortCodeAccountNumber sortCodeAccountNumber2 = accountNumber3 instanceof PayeeDetails.AccountNumber.SortCodeAccountNumber ? (PayeeDetails.AccountNumber.SortCodeAccountNumber) accountNumber3 : null;
                if (sortCodeAccountNumber2 == null || (str3 = sortCodeAccountNumber2.getAccountNumber()) == null) {
                    str3 = "";
                }
                final String createPaymentDetailsBody = jisaThirdPartyContributionsFragment.createPaymentDetailsBody(str, paymentReference, payeeName, str2, str3);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding13 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding13 = null;
                }
                ButtonSimple buttonSimple = screenJisaThirdPartyContributionsBinding13.bankTransferDetailsShareLink;
                buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
                ButtonSimple.setText$default(buttonSimple, jisaThirdPartyContributionsFragment.getMVM().getSharePaymentDetailsCta(), false, 2, null);
                buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsActivity$JisaThirdPartyContributionsFragment$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        JisaThirdPartyContributionsActivity.JisaThirdPartyContributionsFragment.onCreateView$lambda$8$lambda$2$lambda$1(JisaThirdPartyContributionsActivity.JisaThirdPartyContributionsFragment.this, createPaymentDetailsBody, view);
                    }
                });
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding14 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding14 = null;
                }
                ContentCard contentCard = screenJisaThirdPartyContributionsBinding14.contentCardDetails;
                contentCard.setContentPadding(Integer.valueOf(R.dimen.dp0), Integer.valueOf(R.dimen.dp0), Integer.valueOf(R.dimen.dp0), Integer.valueOf(R.dimen.dp0));
                ContentCard.setContentDivider$default(contentCard, null, 0, 1, null);
                Context requireContext = jisaThirdPartyContributionsFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                CopyPasteInfo copyPasteInfo = new CopyPasteInfo(requireContext);
                copyPasteInfo.setLabel(jisaThirdPartyContributionsFragment.getMVM().getContentDetailsReferenceLabel());
                copyPasteInfo.setValue(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14135x292049b6(), new MfSParam(MfSParam.Key.Value.INSTANCE, ((JisaThirdPartyContributionsViewModel.PortfolioDetails) success.getData()).getPaymentReference().getPaymentReference())));
                contentCard.addContent(copyPasteInfo);
                Context requireContext2 = jisaThirdPartyContributionsFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                CopyPasteInfo copyPasteInfo2 = new CopyPasteInfo(requireContext2);
                copyPasteInfo2.setLabel(jisaThirdPartyContributionsFragment.getMVM().getContentDetailsPayeeNameLabel());
                copyPasteInfo2.setValue(((JisaThirdPartyContributionsViewModel.PortfolioDetails) success.getData()).getPaymentCoordinates().getPayeeName());
                contentCard.addContent(copyPasteInfo2);
                Context requireContext3 = jisaThirdPartyContributionsFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext3, "requireContext(...)");
                CopyPasteInfo copyPasteInfo3 = new CopyPasteInfo(requireContext3);
                copyPasteInfo3.setLabel(jisaThirdPartyContributionsFragment.getMVM().getContentDetailsSortCodeLabel());
                PayeeDetails.AccountNumber accountNumber4 = ((JisaThirdPartyContributionsViewModel.PortfolioDetails) success.getData()).getPaymentCoordinates().getAccountNumber();
                PayeeDetails.AccountNumber.SortCodeAccountNumber sortCodeAccountNumber3 = accountNumber4 instanceof PayeeDetails.AccountNumber.SortCodeAccountNumber ? (PayeeDetails.AccountNumber.SortCodeAccountNumber) accountNumber4 : null;
                if (sortCodeAccountNumber3 == null || (str4 = sortCodeAccountNumber3.getSortCode()) == null) {
                    str4 = "";
                }
                copyPasteInfo3.setValue(str4);
                contentCard.addContent(copyPasteInfo3);
                Context requireContext4 = jisaThirdPartyContributionsFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext4, "requireContext(...)");
                CopyPasteInfo copyPasteInfo4 = new CopyPasteInfo(requireContext4);
                copyPasteInfo4.setLabel(jisaThirdPartyContributionsFragment.getMVM().getContentDetailsAccountNumberLabel());
                PayeeDetails.AccountNumber accountNumber5 = ((JisaThirdPartyContributionsViewModel.PortfolioDetails) success.getData()).getPaymentCoordinates().getAccountNumber();
                PayeeDetails.AccountNumber.SortCodeAccountNumber sortCodeAccountNumber4 = accountNumber5 instanceof PayeeDetails.AccountNumber.SortCodeAccountNumber ? (PayeeDetails.AccountNumber.SortCodeAccountNumber) accountNumber5 : null;
                if (sortCodeAccountNumber4 != null && (accountNumber = sortCodeAccountNumber4.getAccountNumber()) != null) {
                    str5 = accountNumber;
                }
                copyPasteInfo4.setValue(str5);
                contentCard.addContent(copyPasteInfo4);
                return;
            }
            if (liveDataResult instanceof LiveDataResult.Failure) {
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding15 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding15 = null;
                }
                ButtonSimple bankTransferDetailsShareLink3 = screenJisaThirdPartyContributionsBinding15.bankTransferDetailsShareLink;
                Intrinsics.checkNotNullExpressionValue(bankTransferDetailsShareLink3, "bankTransferDetailsShareLink");
                bankTransferDetailsShareLink3.setVisibility(8);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding16 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding16 = null;
                }
                TextView detailsText3 = screenJisaThirdPartyContributionsBinding16.detailsText;
                Intrinsics.checkNotNullExpressionValue(detailsText3, "detailsText");
                detailsText3.setVisibility(8);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding17 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding17 = null;
                }
                TextView detailsTitle3 = screenJisaThirdPartyContributionsBinding17.detailsTitle;
                Intrinsics.checkNotNullExpressionValue(detailsTitle3, "detailsTitle");
                detailsTitle3.setVisibility(8);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding18 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding18 = null;
                }
                ContentCard contentCardDetails3 = screenJisaThirdPartyContributionsBinding18.contentCardDetails;
                Intrinsics.checkNotNullExpressionValue(contentCardDetails3, "contentCardDetails");
                contentCardDetails3.setVisibility(8);
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding19 = jisaThirdPartyContributionsFragment.binding;
                if (screenJisaThirdPartyContributionsBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenJisaThirdPartyContributionsBinding = screenJisaThirdPartyContributionsBinding19;
                }
                HeroComponent jisaHeroComponent3 = screenJisaThirdPartyContributionsBinding.jisaHeroComponent;
                Intrinsics.checkNotNullExpressionValue(jisaHeroComponent3, "jisaHeroComponent");
                jisaHeroComponent3.setVisibility(8);
                jisaThirdPartyContributionsFragment.showLoading(false);
                jisaThirdPartyContributionsFragment.showError(true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$8$lambda$2$lambda$1(JisaThirdPartyContributionsFragment jisaThirdPartyContributionsFragment, String str, View view) {
            JisaThirdPartyContributionsViewModel mvm = jisaThirdPartyContributionsFragment.getMVM();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mvm.shareBankTransferDetails(context, str);
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            String str;
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            JisaThirdPartyContributionsViewModel mvm = getMVM();
            Bundle arguments = getArguments();
            if (arguments == null || (str = arguments.getString(JisaThirdPartyContributionsActivity.PORTFOLIO_ID)) == null) {
                str = "";
            }
            mvm.getPaymentsCoordinates(str);
        }

        private final String createPaymentDetailsBody(String portfolioName, String paymentReference, String payeeName, String sortCode, String accountNumber) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14141getJisaThirdPartyContributionsShareBodyJxLJQgU(), new MfSParam(MfSParam.Key.PortfolioName.INSTANCE, portfolioName), new MfSParam(MfSParam.Key.Reference.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14135x292049b6(), new MfSParam(MfSParam.Key.Value.INSTANCE, paymentReference))), new MfSParam(MfSParam.Key.PayeeName.INSTANCE, payeeName), new MfSParam(MfSParam.Key.SortCode.INSTANCE, sortCode), new MfSParam(MfSParam.Key.AccountNumber.INSTANCE, accountNumber));
        }

        private final void showError(boolean show) {
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding = this.binding;
            if (screenJisaThirdPartyContributionsBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenJisaThirdPartyContributionsBinding = null;
            }
            FullScreenErrorState errorState = screenJisaThirdPartyContributionsBinding.errorState;
            Intrinsics.checkNotNullExpressionValue(errorState, "errorState");
            errorState.setVisibility(show ? 0 : 8);
        }

        private final void showLoading(boolean show) {
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding = null;
            if (show) {
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding2 = this.binding;
                if (screenJisaThirdPartyContributionsBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding2 = null;
                }
                screenJisaThirdPartyContributionsBinding2.skeleton.skeletonContainerView.startShimmerAnimation();
            } else {
                ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding3 = this.binding;
                if (screenJisaThirdPartyContributionsBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenJisaThirdPartyContributionsBinding3 = null;
                }
                screenJisaThirdPartyContributionsBinding3.skeleton.skeletonContainerView.stopShimmerAnimation();
            }
            ScreenJisaThirdPartyContributionsBinding screenJisaThirdPartyContributionsBinding4 = this.binding;
            if (screenJisaThirdPartyContributionsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenJisaThirdPartyContributionsBinding = screenJisaThirdPartyContributionsBinding4;
            }
            CardView root = screenJisaThirdPartyContributionsBinding.skeleton.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(show ? 0 : 8);
        }
    }
}
