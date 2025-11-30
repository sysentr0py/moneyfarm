package com.moneyfarm.sections.portfolioanalytics;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt;
import com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel;
import com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PortfolioAnalyticsActivity.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n0\tH\u0002J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0019\u0010\u001a¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "edgeToEdgeContent", "", "getEdgeToEdgeContent", "()Z", "getPortfolioIds", "", "", "kotlin.jvm.PlatformType", "analyticsViewModel", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsViewModel;", "getAnalyticsViewModel", "()Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsViewModel;", "analyticsViewModel$delegate", "Lkotlin/Lazy;", "insightViewModel", "Lcom/moneyfarm/sections/portfolioanalytics/portfolioinsight/PortfolioInsightViewModel;", "getInsightViewModel", "()Lcom/moneyfarm/sections/portfolioanalytics/portfolioinsight/PortfolioInsightViewModel;", "insightViewModel$delegate", "distributionViewModel", "Lcom/moneyfarm/sections/portfolioanalytics/productdistribution/ProductDistributionViewModel;", "getDistributionViewModel", "()Lcom/moneyfarm/sections/portfolioanalytics/productdistribution/ProductDistributionViewModel;", "distributionViewModel$delegate", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioAnalyticsActivity extends MfAbsPinActivity {
    public static final String PARAM_PORTFOLIO_IDS = "PARAM_PORTFOLIO_IDS";

    /* renamed from: analyticsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy analyticsViewModel;

    /* renamed from: distributionViewModel$delegate, reason: from kotlin metadata */
    private final Lazy distributionViewModel;
    private final boolean edgeToEdgeContent = true;

    /* renamed from: insightViewModel$delegate, reason: from kotlin metadata */
    private final Lazy insightViewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioAnalyticsActivity() {
        final PortfolioAnalyticsActivity portfolioAnalyticsActivity = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder analyticsViewModel_delegate$lambda$0;
                analyticsViewModel_delegate$lambda$0 = PortfolioAnalyticsActivity.analyticsViewModel_delegate$lambda$0(PortfolioAnalyticsActivity.this);
                return analyticsViewModel_delegate$lambda$0;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.analyticsViewModel = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<PortfolioAnalyticsViewModel>() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PortfolioAnalyticsViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = qualifier;
                Function0 function02 = objArr;
                Function0 function03 = function0;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function02 == null || (defaultViewModelCreationExtras = (CreationExtras) function02.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PortfolioAnalyticsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function03, 4, null);
            }
        });
        final Function0 function02 = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder insightViewModel_delegate$lambda$1;
                insightViewModel_delegate$lambda$1 = PortfolioAnalyticsActivity.insightViewModel_delegate$lambda$1(PortfolioAnalyticsActivity.this);
                return insightViewModel_delegate$lambda$1;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.NONE;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.insightViewModel = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<PortfolioInsightViewModel>() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PortfolioInsightViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = objArr2;
                Function0 function03 = objArr3;
                Function0 function04 = function02;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function03 == null || (defaultViewModelCreationExtras = (CreationExtras) function03.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PortfolioInsightViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function04, 4, null);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.NONE;
        final Object[] objArr4 = 0 == true ? 1 : 0;
        final Object[] objArr5 = 0 == true ? 1 : 0;
        final Object[] objArr6 = 0 == true ? 1 : 0;
        this.distributionViewModel = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<ProductDistributionViewModel>() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity$special$$inlined$viewModel$default$3
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductDistributionViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = objArr4;
                Function0 function03 = objArr5;
                Function0 function04 = objArr6;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function03 == null || (defaultViewModelCreationExtras = (CreationExtras) function03.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductDistributionViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function04, 4, null);
            }
        });
    }

    /* compiled from: PortfolioAnalyticsActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsActivity$Companion;", "", "<init>", "()V", PortfolioAnalyticsActivity.PARAM_PORTFOLIO_IDS, "", "getPARAM_PORTFOLIO_IDS$annotations", "launch", "", "context", "Landroid/content/Context;", "portfolioIds", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getPARAM_PORTFOLIO_IDS$annotations() {
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void launch$default(Companion companion, Context context, List list, int i, Object obj) {
            if ((i & 2) != 0) {
                list = null;
            }
            companion.launch(context, list);
        }

        public final void launch(Context context, List<String> portfolioIds) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) PortfolioAnalyticsActivity.class).putExtra(PortfolioAnalyticsActivity.PARAM_PORTFOLIO_IDS, portfolioIds != null ? (String[]) portfolioIds.toArray(new String[0]) : null));
            }
        }
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    private final Set<String> getPortfolioIds() {
        Set<String> set;
        String[] stringArrayExtra = getIntent().getStringArrayExtra(PARAM_PORTFOLIO_IDS);
        return (stringArrayExtra == null || (set = ArraysKt.toSet(stringArrayExtra)) == null) ? SetsKt.emptySet() : set;
    }

    private final PortfolioAnalyticsViewModel getAnalyticsViewModel() {
        return (PortfolioAnalyticsViewModel) this.analyticsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder analyticsViewModel_delegate$lambda$0(PortfolioAnalyticsActivity portfolioAnalyticsActivity) {
        return ParametersHolderKt.parametersOf(portfolioAnalyticsActivity.getPortfolioIds());
    }

    private final PortfolioInsightViewModel getInsightViewModel() {
        return (PortfolioInsightViewModel) this.insightViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder insightViewModel_delegate$lambda$1(PortfolioAnalyticsActivity portfolioAnalyticsActivity) {
        return ParametersHolderKt.parametersOf(portfolioAnalyticsActivity.getPortfolioIds());
    }

    private final ProductDistributionViewModel getDistributionViewModel() {
        return (ProductDistributionViewModel) this.distributionViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1368683947, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$4;
                onCreate$lambda$4 = PortfolioAnalyticsActivity.onCreate$lambda$4(PortfolioAnalyticsActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$4;
            }
        }), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4(final PortfolioAnalyticsActivity portfolioAnalyticsActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C47@1883L237,47@1868L252:PortfolioAnalyticsActivity.kt#zalg7t");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1368683947, i, -1, "com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity.onCreate.<anonymous> (PortfolioAnalyticsActivity.kt:47)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-558927151, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$4$lambda$3;
                    onCreate$lambda$4$lambda$3 = PortfolioAnalyticsActivity.onCreate$lambda$4$lambda$3(PortfolioAnalyticsActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4$lambda$3(final PortfolioAnalyticsActivity portfolioAnalyticsActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@1917L189,48@1901L205:PortfolioAnalyticsActivity.kt#zalg7t");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-558927151, i, -1, "com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity.onCreate.<anonymous>.<anonymous> (PortfolioAnalyticsActivity.kt:48)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(42609073, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$4$lambda$3$lambda$2;
                    onCreate$lambda$4$lambda$3$lambda$2 = PortfolioAnalyticsActivity.onCreate$lambda$4$lambda$3$lambda$2(PortfolioAnalyticsActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$4$lambda$3$lambda$2;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4$lambda$3$lambda$2(PortfolioAnalyticsActivity portfolioAnalyticsActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C49@1939L149:PortfolioAnalyticsActivity.kt#zalg7t");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(42609073, i, -1, "com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (PortfolioAnalyticsActivity.kt:49)");
            }
            PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen(portfolioAnalyticsActivity.getAnalyticsViewModel(), portfolioAnalyticsActivity.getInsightViewModel(), portfolioAnalyticsActivity.getDistributionViewModel(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
