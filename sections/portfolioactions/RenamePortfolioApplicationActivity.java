package com.moneyfarm.sections.portfolioactions;

import android.content.Context;
import android.content.Intent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.portfolio.PortfolioApplicationDetailViewModel;
import com.moneyfarm.sections.portfolio.PortfolioExtrasKeys;
import com.moneyfarm.sections.portfolioactions.AbsRenamePortfolioActivity;
import com.moneyfarm.sections.portfolioactions.RenamePortfolioApplicationActivity;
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
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: RenamePortfolioApplicationActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0002\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolioactions/RenamePortfolioApplicationActivity;", "Lcom/moneyfarm/sections/portfolioactions/AbsRenamePortfolioActivity;", "<init>", "()V", "getFragment", "Lcom/moneyfarm/sections/portfolioactions/RenamePortfolioApplicationActivity$RenamePortfolioApplicationFragment;", "portfolioName", "", "portfolioId", "Companion", "RenamePortfolioApplicationFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RenamePortfolioApplicationActivity extends AbsRenamePortfolioActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: RenamePortfolioApplicationActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolioactions/RenamePortfolioApplicationActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "portfolioId", "", "portfolioName", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String portfolioId, String portfolioName) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) RenamePortfolioApplicationActivity.class).putExtra(PortfolioExtrasKeys.PARAM_NAME, portfolioName).putExtra("PARAM_ID", portfolioId));
            }
        }
    }

    @Override // com.moneyfarm.sections.portfolioactions.AbsRenamePortfolioActivity
    public RenamePortfolioApplicationFragment getFragment(String portfolioName, String portfolioId) {
        return RenamePortfolioApplicationFragment.INSTANCE.newInstance(getIntent().getStringExtra(PortfolioExtrasKeys.PARAM_NAME), getIntent().getStringExtra("PARAM_ID"));
    }

    /* compiled from: RenamePortfolioApplicationActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000b0\nH\u0016R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolioactions/RenamePortfolioApplicationActivity$RenamePortfolioApplicationFragment;", "Lcom/moneyfarm/sections/portfolioactions/AbsRenamePortfolioActivity$AbsRenamePortfolioFragment;", "<init>", "()V", "onRename", "", "newName", "", "onObserve", "observer", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "viewModel", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class RenamePortfolioApplicationFragment extends AbsRenamePortfolioActivity.AbsRenamePortfolioFragment {

        /* renamed from: viewModel$delegate, reason: from kotlin metadata */
        private final Lazy viewModel;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public RenamePortfolioApplicationFragment() {
            final RenamePortfolioApplicationFragment renamePortfolioApplicationFragment = this;
            final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolioactions.RenamePortfolioApplicationActivity$RenamePortfolioApplicationFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder viewModel_delegate$lambda$0;
                    viewModel_delegate$lambda$0 = RenamePortfolioApplicationActivity.RenamePortfolioApplicationFragment.viewModel_delegate$lambda$0(RenamePortfolioApplicationActivity.RenamePortfolioApplicationFragment.this);
                    return viewModel_delegate$lambda$0;
                }
            };
            final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.portfolioactions.RenamePortfolioApplicationActivity$RenamePortfolioApplicationFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function03 = null;
            this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PortfolioApplicationDetailViewModel>() { // from class: com.moneyfarm.sections.portfolioactions.RenamePortfolioApplicationActivity$RenamePortfolioApplicationFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.portfolio.PortfolioApplicationDetailViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final PortfolioApplicationDetailViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PortfolioApplicationDetailViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
        }

        /* compiled from: RenamePortfolioApplicationActivity.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/portfolioactions/RenamePortfolioApplicationActivity$RenamePortfolioApplicationFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/portfolioactions/RenamePortfolioApplicationActivity$RenamePortfolioApplicationFragment;", "portfolioName", "", "portfolioId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final RenamePortfolioApplicationFragment newInstance(String portfolioName, String portfolioId) {
                RenamePortfolioApplicationFragment renamePortfolioApplicationFragment = new RenamePortfolioApplicationFragment();
                renamePortfolioApplicationFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(PortfolioExtrasKeys.PARAM_NAME, portfolioName), TuplesKt.to("PARAM_ID", portfolioId)));
                return renamePortfolioApplicationFragment;
            }
        }

        @Override // com.moneyfarm.sections.portfolioactions.AbsRenamePortfolioActivity.AbsRenamePortfolioFragment
        public void onRename(String newName) {
            Intrinsics.checkNotNullParameter(newName, "newName");
            getViewModel().onAction(new PortfolioApplicationDetailViewModel.ApplicationDetailAction.Rename(newName));
        }

        @Override // com.moneyfarm.sections.portfolioactions.AbsRenamePortfolioActivity.AbsRenamePortfolioFragment
        public void onObserve(Observer<LiveDataResult<Unit>> observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            getViewModel().getRenameLiveData().observe(getViewLifecycleOwner(), observer);
        }

        private final PortfolioApplicationDetailViewModel getViewModel() {
            return (PortfolioApplicationDetailViewModel) this.viewModel.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder viewModel_delegate$lambda$0(RenamePortfolioApplicationFragment renamePortfolioApplicationFragment) {
            return ParametersHolderKt.parametersOf(renamePortfolioApplicationFragment.getArguments());
        }
    }
}
