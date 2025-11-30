package com.moneyfarm.sections.certificates;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.R;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.navigation.AbsNavigationFlowActivity;
import com.moneyfarm.sections.certificates.GsProductShareViewModel;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.selection.models.GSProductCategoryTab;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: GsProductActivity.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0017J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0014J\u0012\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsProductActivity;", "Lcom/moneyfarm/navigation/AbsNavigationFlowActivity;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "<init>", "()V", "getLayoutId", "", "sharedViewModel", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel;", "getSharedViewModel", "()Lcom/moneyfarm/sections/certificates/GsProductShareViewModel;", "sharedViewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "handleIntent", "handleSharedSideEffect", "effect", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect;", "Companion", "DestinationType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GsProductActivity extends AbsNavigationFlowActivity<GsRoute> {
    public static final String DESTINATION_TYPE_KEY = "destination_type";
    public static final String INSTRUMENT_DETAIL_KEY = "instrument_detail";
    public static final String INSTRUMENT_ID_KEY = "instrument_id";
    public static final String PORTFOLIO_ID_KEY = "portfolio_id";
    public static final String SELECTED_TAB_KEY = "selected_tab";

    /* renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    private final Lazy sharedViewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public GsProductActivity() {
        final GsProductActivity gsProductActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        this.sharedViewModel = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<GsProductShareViewModel>() { // from class: com.moneyfarm.sections.certificates.GsProductActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.certificates.GsProductShareViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final GsProductShareViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = qualifier;
                Function0 function0 = objArr;
                Function0 function02 = objArr2;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(GsProductShareViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function02, 4, null);
            }
        });
    }

    /* compiled from: GsProductActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0016\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0005J\u001e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u001e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsProductActivity$Companion;", "", "<init>", "()V", "PORTFOLIO_ID_KEY", "", "INSTRUMENT_ID_KEY", "INSTRUMENT_DETAIL_KEY", "DESTINATION_TYPE_KEY", "SELECTED_TAB_KEY", "launchNewFlow", "", "context", "Landroid/content/Context;", "portfolioId", GsRoute.SELECTED_TAB_KEY, "Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "launchNavigateToInstrumentDetails", "instrumentId", "launchNavigateToPurchase", "launchNavigateToSell", "instrumentDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void launchNewFlow$default(Companion companion, Context context, String str, GSProductCategoryTab gSProductCategoryTab, int i, Object obj) {
            if ((i & 4) != 0) {
                gSProductCategoryTab = null;
            }
            companion.launchNewFlow(context, str, gSProductCategoryTab);
        }

        public final void launchNewFlow(Context context, String portfolioId, GSProductCategoryTab selectedTab) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) GsProductActivity.class);
            intent.putExtra(GsProductActivity.DESTINATION_TYPE_KEY, DestinationType.ProductsList.getKey());
            intent.putExtra("portfolio_id", portfolioId);
            intent.putExtra(GsProductActivity.SELECTED_TAB_KEY, selectedTab);
            context.startActivity(intent);
        }

        public final void launchNavigateToInstrumentDetails(Context context, String instrumentId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intent intent = new Intent(context, (Class<?>) GsProductActivity.class);
            intent.putExtra(GsProductActivity.DESTINATION_TYPE_KEY, DestinationType.ProductsList.getKey());
            intent.putExtra(GsProductActivity.INSTRUMENT_ID_KEY, instrumentId);
            context.startActivity(intent);
        }

        public final void launchNavigateToPurchase(Context context, String portfolioId, String instrumentId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intent intent = new Intent(context, (Class<?>) GsProductActivity.class);
            intent.putExtra("portfolio_id", portfolioId);
            intent.putExtra(GsProductActivity.DESTINATION_TYPE_KEY, DestinationType.Purchase.getKey());
            intent.putExtra(GsProductActivity.INSTRUMENT_ID_KEY, instrumentId);
            context.startActivity(intent);
        }

        public final void launchNavigateToSell(Context context, String portfolioId, DetailedInstrumentEntity instrumentDetail) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(instrumentDetail, "instrumentDetail");
            Intent intent = new Intent(context, (Class<?>) GsProductActivity.class);
            intent.putExtra("portfolio_id", portfolioId);
            intent.putExtra(GsProductActivity.DESTINATION_TYPE_KEY, DestinationType.Sell.getKey());
            intent.putExtra(GsProductActivity.INSTRUMENT_DETAIL_KEY, instrumentDetail);
            context.startActivity(intent);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: GsProductActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsProductActivity$DestinationType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ProductsList", "Purchase", "Sell", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DestinationType implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DestinationType[] $VALUES;
        public static final DestinationType ProductsList = new DestinationType("ProductsList", 0, ECommerceParamNames.PRODUCTS);
        public static final DestinationType Purchase = new DestinationType("Purchase", 1, FirebaseAnalytics.Event.PURCHASE);
        public static final DestinationType Sell = new DestinationType("Sell", 2, "sell");
        private final String key;

        private static final /* synthetic */ DestinationType[] $values() {
            return new DestinationType[]{ProductsList, Purchase, Sell};
        }

        public static EnumEntries<DestinationType> getEntries() {
            return $ENTRIES;
        }

        public static DestinationType valueOf(String str) {
            return (DestinationType) Enum.valueOf(DestinationType.class, str);
        }

        public static DestinationType[] values() {
            return (DestinationType[]) $VALUES.clone();
        }

        private DestinationType(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            DestinationType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    @Override // com.moneyfarm.navigation.AbsNavigationFlowActivity
    public int getLayoutId() {
        return R.layout.screen_gs_flow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GsProductShareViewModel getSharedViewModel() {
        return (GsProductShareViewModel) this.sharedViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.navigation.AbsNavigationFlowActivity, com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new GsProductActivity$onCreate$1(this, null), 3, null);
        handleIntent(getIntent());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        handleIntent(intent);
    }

    private final void handleIntent(Intent intent) {
        getSharedViewModel().handleNewIntent(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSharedSideEffect(GsProductShareViewModel.SideEffect effect) {
        if (effect instanceof GsProductShareViewModel.SideEffect.PromptSellFlow) {
            GsProductShareViewModel.SideEffect.PromptSellFlow promptSellFlow = (GsProductShareViewModel.SideEffect.PromptSellFlow) effect;
            setGraphById(R.navigation.gs_product_nav, new GsRoute.ProductSellAbout(promptSellFlow.getInstrumentDetail(), promptSellFlow.getPortfolioId()));
        } else if (effect instanceof GsProductShareViewModel.SideEffect.PromptPurchaseFlow) {
            Unit unit = Unit.INSTANCE;
        } else {
            if (!(effect instanceof GsProductShareViewModel.SideEffect.ProductsList)) {
                throw new NoWhenBranchMatchedException();
            }
            GsProductShareViewModel.SideEffect.ProductsList productsList = (GsProductShareViewModel.SideEffect.ProductsList) effect;
            setGraphById(R.navigation.gs_product_nav, new GsRoute.ProductSelection(productsList.getPortfolioId(), productsList.getLaunchInstrumentId(), productsList.getSelectedTab()));
        }
    }
}
