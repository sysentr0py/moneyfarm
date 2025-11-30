package com.moneyfarm.sections.certificates.buy.quantity;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.databinding.EntryGsProductPurchaseShimmerTextContainerBinding;
import com.moneyfarm.databinding.ScreenGsProductPurchaseBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.trading.AdvisoryFeesEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.composables.InstrumentHeaderKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.certificates.AbsGsProductFragment;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.buy.quantity.models.ProductPurchaseState;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputAmount;
import com.moneyfarm.ui.InputNumericField;
import com.moneyfarm.ui.segment.SegmentView;
import com.moneyfarm.ui.segment.uimodels.UISegmentItem;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import io.supercharge.shimmerlayout.ShimmerLayout;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ProductPurchaseFragment.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 B2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u001a\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0007H\u0002J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u0007H\u0002J\b\u0010&\u001a\u00020\u001fH\u0002J\b\u0010'\u001a\u00020\u001fH\u0002J\u0018\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J(\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020,H\u0002J\u0018\u00105\u001a\u00020\u001f2\u000e\u00106\u001a\n\u0012\u0004\u0012\u000208\u0018\u000107H\u0002J\u0016\u00109\u001a\u00020\u001f2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020307H\u0002J\"\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020,2\u0006\u0010=\u001a\u00020,2\b\u0010>\u001a\u0004\u0018\u00010,H\u0002J \u0010?\u001a\u00020\u001f2\u0006\u0010@\u001a\u0002032\u000e\u00106\u001a\n\u0012\u0004\u0012\u000208\u0018\u000107H\u0002J\b\u0010A\u001a\u00020\u001fH\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006C"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/ProductPurchaseFragment;", "Lcom/moneyfarm/sections/certificates/AbsGsProductFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "showContactUsIcon", "", "getShowContactUsIcon", "()Z", "productPurchaseViewModel", "Lcom/moneyfarm/sections/certificates/buy/quantity/ProductPurchaseViewModel;", "getProductPurchaseViewModel", "()Lcom/moneyfarm/sections/certificates/buy/quantity/ProductPurchaseViewModel;", "productPurchaseViewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenGsProductPurchaseBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenGsProductPurchaseBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenGsProductPurchaseBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initUI", "", "onViewCreated", "view", "updateSegmentController", "allowInputSwitching", "updateLoadingState", "isFailed", "showCashBreakdownDetails", "showPurchaseEstimateDetails", "updateErrorAlert", "inputState", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "portfolioId", "", "updateInputField", "inputMode", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputMode;", "quantity", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "label", "updateAvailableToInvest", "limits", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$TradingLimits;", "updateEstimatedTotal", "totalAmount", "updateInstrumentDetails", "name", "subTitle", "logoUrl", "updateMinAndMultiples", "lotSize", "onResume", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductPurchaseFragment extends AbsGsProductFragment {
    public ScreenGsProductPurchaseBinding binding;

    /* renamed from: productPurchaseViewModel$delegate, reason: from kotlin metadata */
    private final Lazy productPurchaseViewModel;
    private final boolean showContactUsIcon;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ProductPurchaseFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductPurchaseState.InputMode.values().length];
            try {
                iArr[ProductPurchaseState.InputMode.QUANTITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductPurchaseState.InputMode.AMOUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ProductPurchaseFragment() {
        final ProductPurchaseFragment productPurchaseFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder productPurchaseViewModel_delegate$lambda$0;
                productPurchaseViewModel_delegate$lambda$0 = ProductPurchaseFragment.productPurchaseViewModel_delegate$lambda$0(ProductPurchaseFragment.this);
                return productPurchaseViewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.productPurchaseViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductPurchaseViewModel>() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductPurchaseViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductPurchaseViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment
    public boolean getShowContactUsIcon() {
        return this.showContactUsIcon;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductPurchaseViewModel getProductPurchaseViewModel() {
        return (ProductPurchaseViewModel) this.productPurchaseViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder productPurchaseViewModel_delegate$lambda$0(ProductPurchaseFragment productPurchaseFragment) {
        Intrinsics.checkNotNull(productPurchaseFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.certificates.GsRoute>");
        return ParametersHolderKt.parametersOf(productPurchaseFragment, productPurchaseFragment.getArguments());
    }

    public final ScreenGsProductPurchaseBinding getBinding() {
        ScreenGsProductPurchaseBinding screenGsProductPurchaseBinding = this.binding;
        if (screenGsProductPurchaseBinding != null) {
            return screenGsProductPurchaseBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenGsProductPurchaseBinding screenGsProductPurchaseBinding) {
        Intrinsics.checkNotNullParameter(screenGsProductPurchaseBinding, "<set-?>");
        this.binding = screenGsProductPurchaseBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenGsProductPurchaseBinding inflate = ScreenGsProductPurchaseBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNull(inflate);
        setBinding(inflate);
        initUI();
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    private final void initUI() {
        ScreenGsProductPurchaseBinding binding = getBinding();
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13158getCertificateBuyPageDetailsHeaderTitleJxLJQgU(), new MfSParam[0]));
        binding.productPurchaseErrorState.onRetry(new Function0() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit initUI$lambda$13$lambda$3;
                initUI$lambda$13$lambda$3 = ProductPurchaseFragment.initUI$lambda$13$lambda$3(ProductPurchaseFragment.this);
                return initUI$lambda$13$lambda$3;
            }
        });
        ButtonSimple buttonSimple = binding.productPurchaseReviewCta;
        buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13157getCertificateBuyPageDetailsCtaNextJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductPurchaseFragment.initUI$lambda$13$lambda$5$lambda$4(ProductPurchaseFragment.this, view);
            }
        });
        binding.productPurchaseSwitcher.setSegmentItems(CollectionsKt.listOf((Object[]) new UISegmentItem[]{new UISegmentItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13156getCertificateBuyPageDetailsCertificateSegmentQuantityJxLJQgU(), new MfSParam[0]), null, 0, 0, 0, 24, null), new UISegmentItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13155getCertificateBuyPageDetailsCertificateSegmentAmountJxLJQgU(), new MfSParam[0]), null, 1, 0, 0, 24, null)}));
        binding.productPurchaseSwitcher.setActionOnClick(new Function2() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit initUI$lambda$13$lambda$6;
                initUI$lambda$13$lambda$6 = ProductPurchaseFragment.initUI$lambda$13$lambda$6(ProductPurchaseFragment.this, ((Integer) obj).intValue(), (UISegmentItem) obj2);
                return initUI$lambda$13$lambda$6;
            }
        });
        CellFormItemInputAmount cellFormItemInputAmount = binding.productPurchaseInputAmount;
        cellFormItemInputAmount.setInput(InputNumericField.InputFieldSpec.Amount.INSTANCE);
        cellFormItemInputAmount.setEditorActionNext(null);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputAmount, true, false, false, 6, null);
        CellFormItemInputAmount cellFormItemInputAmount2 = binding.productPurchaseInputQuantity;
        cellFormItemInputAmount2.setInput(InputNumericField.InputFieldSpec.Numeric.INSTANCE);
        cellFormItemInputAmount2.setEditorActionNext(null);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputAmount2, true, false, false, 6, null);
        Companion companion = Companion;
        EntryGsProductPurchaseShimmerTextContainerBinding productPurchaseMultiple = binding.productPurchaseMultiple;
        Intrinsics.checkNotNullExpressionValue(productPurchaseMultiple, "productPurchaseMultiple");
        companion.setup(productPurchaseMultiple);
        EntryGsProductPurchaseShimmerTextContainerBinding entryGsProductPurchaseShimmerTextContainerBinding = binding.productPurchaseAvailable;
        Intrinsics.checkNotNull(entryGsProductPurchaseShimmerTextContainerBinding);
        companion.setup(entryGsProductPurchaseShimmerTextContainerBinding);
        entryGsProductPurchaseShimmerTextContainerBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductPurchaseFragment.this.showCashBreakdownDetails();
            }
        });
        EntryGsProductPurchaseShimmerTextContainerBinding entryGsProductPurchaseShimmerTextContainerBinding2 = binding.productPurchaseTotal;
        Intrinsics.checkNotNull(entryGsProductPurchaseShimmerTextContainerBinding2);
        companion.setup(entryGsProductPurchaseShimmerTextContainerBinding2);
        entryGsProductPurchaseShimmerTextContainerBinding2.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductPurchaseFragment.this.showPurchaseEstimateDetails();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initUI$lambda$13$lambda$3(ProductPurchaseFragment productPurchaseFragment) {
        productPurchaseFragment.getProductPurchaseViewModel().reloadLimits();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$13$lambda$5$lambda$4(ProductPurchaseFragment productPurchaseFragment, View view) {
        productPurchaseFragment.getProductPurchaseViewModel().onConfirmOrder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initUI$lambda$13$lambda$6(ProductPurchaseFragment productPurchaseFragment, int i, UISegmentItem uISegmentItem) {
        Intrinsics.checkNotNullParameter(uISegmentItem, "<unused var>");
        productPurchaseFragment.getProductPurchaseViewModel().onClickSwitcher(i);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ProductPurchaseFragment$onViewCreated$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSegmentController(boolean allowInputSwitching) {
        SegmentView productPurchaseSwitcher = getBinding().productPurchaseSwitcher;
        Intrinsics.checkNotNullExpressionValue(productPurchaseSwitcher, "productPurchaseSwitcher");
        productPurchaseSwitcher.setVisibility(allowInputSwitching ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLoadingState(boolean isFailed) {
        LinearLayout productPurchaseErrorStateContainer = getBinding().productPurchaseErrorStateContainer;
        Intrinsics.checkNotNullExpressionValue(productPurchaseErrorStateContainer, "productPurchaseErrorStateContainer");
        productPurchaseErrorStateContainer.setVisibility(isFailed ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCashBreakdownDetails() {
        LiveDataResult<TradingRulesUIModel> value = getProductPurchaseViewModel().getTradingRulesUIFlow().getValue();
        if (value != null) {
            LiveDataResult.Success success = value instanceof LiveDataResult.Success ? (LiveDataResult.Success) value : null;
            TradingRulesUIModel tradingRulesUIModel = success != null ? (TradingRulesUIModel) success.getData() : null;
            TradingRulesUIModel.Detailed detailed = tradingRulesUIModel instanceof TradingRulesUIModel.Detailed ? (TradingRulesUIModel.Detailed) tradingRulesUIModel : null;
            if (detailed != null) {
                ProductPurchaseState value2 = getProductPurchaseViewModel().getPurchaseStateFlow().getValue();
                NavigationFlow.goToRoute$default(this, new GsRoute.ProductPurchaseCashBreakdown(value2.getHeader().getName(), value2.getPortfolioId(), detailed), null, 2, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPurchaseEstimateDetails() {
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2;
        AdvisoryFeesEntity advisoryFeesEntity;
        ProductPurchaseState value = getProductPurchaseViewModel().getPurchaseStateFlow().getValue();
        LiveDataResult<AdvisoryFeesEntity> advisoryFees = value.getAdvisoryFees();
        LiveDataResult<BigDecimal> totalAmount = value.getTotalAmount();
        if ((value.getAdvisoryFees() instanceof LiveDataResult.Loading) || (value.getTotalAmount() instanceof LiveDataResult.Loading)) {
            return;
        }
        ProductPurchaseFragment productPurchaseFragment = this;
        BigDecimal amount = value.getAmount();
        LiveDataResult.Success success = advisoryFees instanceof LiveDataResult.Success ? (LiveDataResult.Success) advisoryFees : null;
        if (success == null || (advisoryFeesEntity = (AdvisoryFeesEntity) success.getData()) == null || (bigDecimal = advisoryFeesEntity.getFeeAmount()) == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        Intrinsics.checkNotNull(bigDecimal);
        LiveDataResult.Success success2 = totalAmount instanceof LiveDataResult.Success ? (LiveDataResult.Success) totalAmount : null;
        if (success2 == null || (bigDecimal2 = (BigDecimal) success2.getData()) == null) {
            bigDecimal2 = BigDecimal.ZERO;
        }
        Intrinsics.checkNotNull(bigDecimal2);
        NavigationFlow.goToRoute$default(productPurchaseFragment, new GsRoute.ProductPurchaseEstimate(amount, bigDecimal, bigDecimal2), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateErrorAlert(ProductPurchaseState.InputState inputState, final String portfolioId) {
        NotificationView productPurchaseError = getBinding().productPurchaseError;
        Intrinsics.checkNotNullExpressionValue(productPurchaseError, "productPurchaseError");
        productPurchaseError.setVisibility(inputState.getIsError() ? 0 : 8);
        if (inputState instanceof ProductPurchaseState.InputState.BelowMinimumAmount) {
            ProductPurchaseState.InputState.BelowMinimumAmount belowMinimumAmount = (ProductPurchaseState.InputState.BelowMinimumAmount) inputState;
            updateErrorAlert$setProductPurchaseError$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(belowMinimumAmount.getErrorMessageKey(), new MfSParam(MfSParam.Key.Value.INSTANCE, belowMinimumAmount.getFormattedValue())), NotificationType.Error.INSTANCE, null, null, 24, null);
            return;
        }
        if (inputState instanceof ProductPurchaseState.InputState.NotEnoughCash) {
            ProductPurchaseState.InputState.NotEnoughCash notEnoughCash = (ProductPurchaseState.InputState.NotEnoughCash) inputState;
            updateErrorAlert$setProductPurchaseError(this, MfS.INSTANCE.m12700smithersCeaDx_A(notEnoughCash.m18413getErrorMessageKeyJxLJQgU(), new MfSParam[0]), NotificationType.Error.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(notEnoughCash.m18412getErrorCtaKeyJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProductPurchaseFragment.updateErrorAlert$lambda$17(ProductPurchaseFragment.this, portfolioId, view);
                }
            });
            return;
        }
        if (inputState instanceof ProductPurchaseState.InputState.AboveMaxAllowance) {
            updateErrorAlert$setProductPurchaseError$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(((ProductPurchaseState.InputState.AboveMaxAllowance) inputState).m18407getErrorMessageKeyJxLJQgU(), new MfSParam[0]), NotificationType.Tip.INSTANCE, null, null, 24, null);
            return;
        }
        if (inputState instanceof ProductPurchaseState.InputState.InvalidMultiple) {
            ProductPurchaseState.InputState.InvalidMultiple invalidMultiple = (ProductPurchaseState.InputState.InvalidMultiple) inputState;
            updateErrorAlert$setProductPurchaseError$default(this, isNotAttached.m4toTextrcJrKQc(invalidMultiple.getErrorMessageKey(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, invalidMultiple.getLotSize().intValue())), NotificationType.Error.INSTANCE, null, null, 24, null);
            return;
        }
        if (inputState instanceof ProductPurchaseState.InputState.LowQuantity) {
            updateErrorAlert$setProductPurchaseError$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(((ProductPurchaseState.InputState.LowQuantity) inputState).m18410getErrorMessageKeyJxLJQgU(), new MfSParam[0]), NotificationType.Error.INSTANCE, null, null, 24, null);
            return;
        }
        if ((inputState instanceof ProductPurchaseState.InputState.NoInput) || (inputState instanceof ProductPurchaseState.InputState.Valid)) {
            getBinding().productPurchaseInputQuantity.setError(false);
            getBinding().productPurchaseInputAmount.setError(false);
        } else {
            if (!(inputState instanceof ProductPurchaseState.InputState.NoAllowanceInsufficientRequirements)) {
                throw new NoWhenBranchMatchedException();
            }
            updateErrorAlert$setProductPurchaseError$default(this, isNotAttached.m4toTextrcJrKQc(((ProductPurchaseState.InputState.NoAllowanceInsufficientRequirements) inputState).m18411getErrorMessageKeyJxLJQgU(), new MfSParam[0]), NotificationType.Tip.INSTANCE, null, null, 24, null);
        }
    }

    static /* synthetic */ void updateErrorAlert$setProductPurchaseError$default(ProductPurchaseFragment productPurchaseFragment, String str, NotificationType notificationType, String str2, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            onClickListener = null;
        }
        updateErrorAlert$setProductPurchaseError(productPurchaseFragment, str, notificationType, str2, onClickListener);
    }

    private static final void updateErrorAlert$setProductPurchaseError(ProductPurchaseFragment productPurchaseFragment, String str, NotificationType notificationType, String str2, View.OnClickListener onClickListener) {
        NotificationView notificationView = productPurchaseFragment.getBinding().productPurchaseError;
        notificationView.setText(str);
        notificationView.setCTA(str2, onClickListener);
        NotificationView.setStyle$default(notificationView, notificationType, false, false, 6, null);
        productPurchaseFragment.getBinding().productPurchaseInputQuantity.setError(true);
        productPurchaseFragment.getBinding().productPurchaseInputAmount.setError(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateErrorAlert$lambda$17(ProductPurchaseFragment productPurchaseFragment, String str, View view) {
        AppRouter.navigateTo$default(productPurchaseFragment.getAppRouter(), view.getContext(), new AppRoute.RouteToAddMoneyTopUp(str, null, null, null, null, null, 62, null), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateInputField(ProductPurchaseState.InputMode inputMode, int quantity, BigDecimal amount, String label) {
        CellFormItemInputAmount cellFormItemInputAmount = getBinding().productPurchaseInputAmount;
        Intrinsics.checkNotNull(cellFormItemInputAmount);
        cellFormItemInputAmount.setVisibility(inputMode == ProductPurchaseState.InputMode.AMOUNT ? 0 : 8);
        String str = label;
        cellFormItemInputAmount.setLabelText(str);
        cellFormItemInputAmount.onTextChanged(null);
        CellFormItemInputAmount cellFormItemInputAmount2 = getBinding().productPurchaseInputQuantity;
        Intrinsics.checkNotNull(cellFormItemInputAmount2);
        cellFormItemInputAmount2.setVisibility(inputMode == ProductPurchaseState.InputMode.QUANTITY ? 0 : 8);
        cellFormItemInputAmount2.setLabelText(str);
        cellFormItemInputAmount2.onTextChanged(null);
        int i = WhenMappings.$EnumSwitchMapping$0[inputMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            CellFormItemInputAmount cellFormItemInputAmount3 = getBinding().productPurchaseInputAmount;
            cellFormItemInputAmount3.setValue(amount);
            Intrinsics.checkNotNull(cellFormItemInputAmount3);
            updateInputField$attachOnTextChange(cellFormItemInputAmount3, this);
            return;
        }
        CellFormItemInputAmount cellFormItemInputAmount4 = getBinding().productPurchaseInputQuantity;
        BigDecimal valueOf = BigDecimal.valueOf(quantity);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        cellFormItemInputAmount4.setValue(valueOf);
        Intrinsics.checkNotNull(cellFormItemInputAmount4);
        updateInputField$attachOnTextChange(cellFormItemInputAmount4, this);
    }

    private static final void updateInputField$attachOnTextChange(final CellFormItemInputAmount cellFormItemInputAmount, final ProductPurchaseFragment productPurchaseFragment) {
        cellFormItemInputAmount.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit updateInputField$attachOnTextChange$lambda$20;
                updateInputField$attachOnTextChange$lambda$20 = ProductPurchaseFragment.updateInputField$attachOnTextChange$lambda$20(ProductPurchaseFragment.this, cellFormItemInputAmount, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return updateInputField$attachOnTextChange$lambda$20;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateInputField$attachOnTextChange$lambda$20(ProductPurchaseFragment productPurchaseFragment, CellFormItemInputAmount cellFormItemInputAmount, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "<unused var>");
        productPurchaseFragment.getProductPurchaseViewModel().onInputChanged(cellFormItemInputAmount.getValueOrNull());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAvailableToInvest(LiveDataResult<ProductPurchaseState.TradingLimits> limits) {
        BigDecimal bigDecimal;
        ProductPurchaseState.TradingLimits tradingLimits;
        EntryGsProductPurchaseShimmerTextContainerBinding entryGsProductPurchaseShimmerTextContainerBinding = getBinding().productPurchaseAvailable;
        TextView textView = entryGsProductPurchaseShimmerTextContainerBinding.text;
        MfS.Companion companion = MfS.INSTANCE;
        String m13149getCertificateBuyPageDetailsCertificateInfoMaxAllowanceJxLJQgU = MfSSmithersKey.INSTANCE.m13149getCertificateBuyPageDetailsCertificateInfoMaxAllowanceJxLJQgU();
        MfSParam[] mfSParamArr = new MfSParam[1];
        MfSParam.Key.Value value = MfSParam.Key.Value.INSTANCE;
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        LiveDataResult.Success success = limits instanceof LiveDataResult.Success ? (LiveDataResult.Success) limits : null;
        if (success == null || (tradingLimits = (ProductPurchaseState.TradingLimits) success.getData()) == null || (bigDecimal = tradingLimits.getMaxAllowedInvestmentAmount()) == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        mfSParamArr[0] = new MfSParam(value, MfStringUtils.formatAmount$default(mfStringUtils, bigDecimal, false, null, 6, null));
        textView.setText(companion.m12700smithersCeaDx_A(m13149getCertificateBuyPageDetailsCertificateInfoMaxAllowanceJxLJQgU, mfSParamArr));
        Companion companion2 = Companion;
        Intrinsics.checkNotNull(entryGsProductPurchaseShimmerTextContainerBinding);
        companion2.updateShimmerVisibility(entryGsProductPurchaseShimmerTextContainerBinding, limits);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateEstimatedTotal(LiveDataResult<BigDecimal> totalAmount) {
        BigDecimal bigDecimal;
        EntryGsProductPurchaseShimmerTextContainerBinding entryGsProductPurchaseShimmerTextContainerBinding = getBinding().productPurchaseTotal;
        TextView textView = entryGsProductPurchaseShimmerTextContainerBinding.text;
        MfS.Companion companion = MfS.INSTANCE;
        String m13154getCertificateBuyPageDetailsCertificateInfoTotalJxLJQgU = MfSSmithersKey.INSTANCE.m13154getCertificateBuyPageDetailsCertificateInfoTotalJxLJQgU();
        MfSParam[] mfSParamArr = new MfSParam[1];
        MfSParam.Key.Total total = MfSParam.Key.Total.INSTANCE;
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        LiveDataResult.Success success = totalAmount instanceof LiveDataResult.Success ? (LiveDataResult.Success) totalAmount : null;
        if (success == null || (bigDecimal = (BigDecimal) success.getData()) == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        mfSParamArr[0] = new MfSParam(total, MfStringUtils.formatAmount$default(mfStringUtils, bigDecimal, false, null, 6, null));
        textView.setText(companion.m12700smithersCeaDx_A(m13154getCertificateBuyPageDetailsCertificateInfoTotalJxLJQgU, mfSParamArr));
        Companion companion2 = Companion;
        Intrinsics.checkNotNull(entryGsProductPurchaseShimmerTextContainerBinding);
        companion2.updateShimmerVisibility(entryGsProductPurchaseShimmerTextContainerBinding, totalAmount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateInstrumentDetails(final String name, final String subTitle, final String logoUrl) {
        ComposeView composeView = getBinding().productPurchaseInstrument;
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1137044855, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit updateInstrumentDetails$lambda$32$lambda$31;
                updateInstrumentDetails$lambda$32$lambda$31 = ProductPurchaseFragment.updateInstrumentDetails$lambda$32$lambda$31(logoUrl, name, subTitle, (Composer) obj, ((Integer) obj2).intValue());
                return updateInstrumentDetails$lambda$32$lambda$31;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateInstrumentDetails$lambda$32$lambda$31(final String str, final String str2, final String str3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C326@13446L963,326@13431L978:ProductPurchaseFragment.kt#mzchhy");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1137044855, i, -1, "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment.updateInstrumentDetails.<anonymous>.<anonymous> (ProductPurchaseFragment.kt:326)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1200451187, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit updateInstrumentDetails$lambda$32$lambda$31$lambda$30;
                    updateInstrumentDetails$lambda$32$lambda$31$lambda$30 = ProductPurchaseFragment.updateInstrumentDetails$lambda$32$lambda$31$lambda$30(str, str2, str3, (Composer) obj, ((Integer) obj2).intValue());
                    return updateInstrumentDetails$lambda$32$lambda$31$lambda$30;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateInstrumentDetails$lambda$32$lambda$31$lambda$30(final String str, final String str2, final String str3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C327@13484L907,327@13468L923:ProductPurchaseFragment.kt#mzchhy");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1200451187, i, -1, "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment.updateInstrumentDetails.<anonymous>.<anonymous>.<anonymous> (ProductPurchaseFragment.kt:327)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1351055021, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29;
                    updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29 = ProductPurchaseFragment.updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29(str, str2, str3, (Composer) obj, ((Integer) obj2).intValue());
                    return updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29(final String str, final String str2, final String str3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C330@13651L231,336@13919L14,337@13977L366,328@13510L859:ProductPurchaseFragment.kt#mzchhy");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1351055021, i, -1, "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment.updateInstrumentDetails.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductPurchaseFragment.kt:328)");
            }
            InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(-1672730955, true, new Function3() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$25;
                    updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$25 = ProductPurchaseFragment.updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$25(str, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$25;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(-102993205, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$26;
                    updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$26 = ProductPurchaseFragment.updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$26(str2, (Composer) obj, ((Integer) obj2).intValue());
                    return updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$26;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(-2034950486, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28;
                    updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28 = ProductPurchaseFragment.updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28(str3, (Composer) obj, ((Integer) obj2).intValue());
                    return updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28;
                }
            }, composer, 54), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), composer, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$25(String str, BoxScope InstrumentHeader, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InstrumentHeader, "$this$InstrumentHeader");
        ComposerKt.sourceInformation(composer, "C331@13685L167:ProductPurchaseFragment.kt#mzchhy");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1672730955, i, -1, "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment.updateInstrumentDetails.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductPurchaseFragment.kt:331)");
            }
            InstrumentHeaderKt.InstrumentHeaderLogo(str, R.drawable.ic_placeholder_cert, null, composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$26(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C336@13921L10:ProductPurchaseFragment.kt#mzchhy");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-102993205, i, -1, "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment.updateInstrumentDetails.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductPurchaseFragment.kt:336)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateInstrumentDetails$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C338@14011L302:ProductPurchaseFragment.kt#mzchhy");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2034950486, i, -1, "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment.updateInstrumentDetails.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductPurchaseFragment.kt:338)");
            }
            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, start, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1187877759, "C342@14265L14:ProductPurchaseFragment.kt#mzchhy");
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateMinAndMultiples(BigDecimal lotSize, LiveDataResult<ProductPurchaseState.TradingLimits> limits) {
        BigDecimal bigDecimal;
        ProductPurchaseState.TradingLimits tradingLimits;
        EntryGsProductPurchaseShimmerTextContainerBinding entryGsProductPurchaseShimmerTextContainerBinding = getBinding().productPurchaseMultiple;
        TextView textView = entryGsProductPurchaseShimmerTextContainerBinding.text;
        String m13139getCertificateBuyPageDetailsBondInfoMultipleValueJxLJQgU = MfSSmithersKey.INSTANCE.m13139getCertificateBuyPageDetailsBondInfoMultipleValueJxLJQgU();
        MfSParam[] mfSParamArr = new MfSParam[2];
        MfSParam.Key.Min min = MfSParam.Key.Min.INSTANCE;
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        LiveDataResult.Success success = limits instanceof LiveDataResult.Success ? (LiveDataResult.Success) limits : null;
        if (success == null || (tradingLimits = (ProductPurchaseState.TradingLimits) success.getData()) == null || (bigDecimal = tradingLimits.getMinimumInvestmentQuantity()) == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        Intrinsics.checkNotNull(bigDecimal);
        mfSParamArr[0] = new MfSParam(min, mfStringUtils.formatBigDecimalToString(bigDecimal));
        mfSParamArr[1] = new MfSParam(MfSParam.Key.Multiple.INSTANCE, MfStringUtils.INSTANCE.formatBigDecimalToString(lotSize));
        textView.setText(isNotAttached.m4toTextrcJrKQc(m13139getCertificateBuyPageDetailsBondInfoMultipleValueJxLJQgU, mfSParamArr));
        Companion companion = Companion;
        Intrinsics.checkNotNull(entryGsProductPurchaseShimmerTextContainerBinding);
        companion.updateShimmerVisibility(entryGsProductPurchaseShimmerTextContainerBinding, limits);
    }

    @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getProductPurchaseViewModel().verifyW8BenEligibility();
        Toolbar navigationFlowToolbar = getNavigationFlowToolbar();
        if (navigationFlowToolbar != null) {
            navigationFlowToolbar.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProductPurchaseFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006J \u0010\u0007\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b*\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u0002H\b\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/ProductPurchaseFragment$Companion;", "", "<init>", "()V", "setup", "", "Lcom/moneyfarm/databinding/EntryGsProductPurchaseShimmerTextContainerBinding;", "updateShimmerVisibility", ExifInterface.GPS_DIRECTION_TRUE, OnfidoLauncher.KEY_RESULT, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void setup(EntryGsProductPurchaseShimmerTextContainerBinding entryGsProductPurchaseShimmerTextContainerBinding) {
            Intrinsics.checkNotNullParameter(entryGsProductPurchaseShimmerTextContainerBinding, "<this>");
            ShimmerLayout root = entryGsProductPurchaseShimmerTextContainerBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewUtilsKt.applyShimmerEffect(root);
        }

        public final <T> void updateShimmerVisibility(EntryGsProductPurchaseShimmerTextContainerBinding entryGsProductPurchaseShimmerTextContainerBinding, LiveDataResult<T> liveDataResult) {
            Intrinsics.checkNotNullParameter(entryGsProductPurchaseShimmerTextContainerBinding, "<this>");
            if (liveDataResult instanceof LiveDataResult.Loading) {
                TextView textView = entryGsProductPurchaseShimmerTextContainerBinding.text;
                textView.setTextColor(0);
                textView.setBackgroundResource(com.moneyfarm.designSystem.R.color.InterfaceNeutralLight);
                if (entryGsProductPurchaseShimmerTextContainerBinding.getRoot().isClickable()) {
                    textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
                entryGsProductPurchaseShimmerTextContainerBinding.getRoot().startShimmerAnimation();
                return;
            }
            entryGsProductPurchaseShimmerTextContainerBinding.getRoot().stopShimmerAnimation();
            TextView textView2 = entryGsProductPurchaseShimmerTextContainerBinding.text;
            if (entryGsProductPurchaseShimmerTextContainerBinding.getRoot().isClickable()) {
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
                Context context = textView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView2.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, icon.drawable(context, Unicons.Common.InfoCircleSmall.getSize(), 0, com.moneyfarm.designSystem.R.color.TextLabelLight), (Drawable) null);
            }
            textView2.setBackground(null);
            Intrinsics.checkNotNull(textView2);
            DSExtensionsKt.setTextColorRes(textView2, com.moneyfarm.designSystem.R.color.TextLabelLight);
        }
    }
}
