package com.moneyfarm.sections.certificates.buy.review;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenGsProductReviewBinding;
import com.moneyfarm.databinding.UiComponentTradingListItemBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.trading.AdvisoryFeesEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.certificates.AbsGsProductFragment;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeaderKt;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.onfido.android.sdk.capture.ui.camera.CaptureActivity;
import io.sentry.rrweb.RRWebVideoEvent;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ProductReviewFragment.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u001a\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0018\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0007H\u0002J$\u0010\"\u001a\u00020\u001b*\u00020\u00132\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0$j\u0002`&H\u0002Jh\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010 2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020 2\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u00010 2\b\u00104\u001a\u0004\u0018\u00010 2\u0006\u00105\u001a\u00020-H\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/review/ProductReviewFragment;", "Lcom/moneyfarm/sections/certificates/AbsGsProductFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "showContactUsIcon", "", "getShowContactUsIcon", "()Z", "productPurchaseViewModel", "Lcom/moneyfarm/sections/certificates/buy/review/ProductReviewViewModel;", "getProductPurchaseViewModel", "()Lcom/moneyfarm/sections/certificates/buy/review/ProductReviewViewModel;", "productPurchaseViewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenGsProductReviewBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initUI", "", "onViewCreated", "view", "updateCheckBox", "text", "", "checked", "showInfoSheet", "info", "Lkotlin/Pair;", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "Lcom/moneyfarm/sections/certificates/buy/review/InfoSheetContent;", "updateProductDetails", "name", "logoUrl", "quantity", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "pricePerUnitFormatted", "issuerFormattedDate", "maturityFormattedDate", "advisoryFees", "Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;", "outcomeLabel", "outcomeValue", "totalCost", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductReviewFragment extends AbsGsProductFragment {
    public static final int $stable = 8;
    private ScreenGsProductReviewBinding binding;

    /* renamed from: productPurchaseViewModel$delegate, reason: from kotlin metadata */
    private final Lazy productPurchaseViewModel;
    private final boolean showContactUsIcon;

    public ProductReviewFragment() {
        final ProductReviewFragment productReviewFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder productPurchaseViewModel_delegate$lambda$0;
                productPurchaseViewModel_delegate$lambda$0 = ProductReviewFragment.productPurchaseViewModel_delegate$lambda$0(ProductReviewFragment.this);
                return productPurchaseViewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.productPurchaseViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductReviewViewModel>() { // from class: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.certificates.buy.review.ProductReviewViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductReviewViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductReviewViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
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
    public final ProductReviewViewModel getProductPurchaseViewModel() {
        return (ProductReviewViewModel) this.productPurchaseViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder productPurchaseViewModel_delegate$lambda$0(ProductReviewFragment productReviewFragment) {
        Intrinsics.checkNotNull(productReviewFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.certificates.GsRoute>");
        return ParametersHolderKt.parametersOf(productReviewFragment);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenGsProductReviewBinding inflate = ScreenGsProductReviewBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNull(inflate);
        this.binding = inflate;
        initUI();
        return inflate.getRoot();
    }

    private final void initUI() {
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13175getCertificateBuyPageReviewHeaderTitleJxLJQgU(), new MfSParam[0]));
        ScreenGsProductReviewBinding screenGsProductReviewBinding = this.binding;
        ScreenGsProductReviewBinding screenGsProductReviewBinding2 = null;
        if (screenGsProductReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenGsProductReviewBinding = null;
        }
        final CellSelectionDetailed cellSelectionDetailed = screenGsProductReviewBinding.complexProductRiskCheck;
        cellSelectionDetailed.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13171getCertificateBuyPageReviewCheckboxComplexInstrumentJxLJQgU(), new MfSParam[0]));
        cellSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductReviewFragment.initUI$lambda$4$lambda$3(ProductReviewFragment.this, cellSelectionDetailed, view);
            }
        });
        ScreenGsProductReviewBinding screenGsProductReviewBinding3 = this.binding;
        if (screenGsProductReviewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenGsProductReviewBinding3 = null;
        }
        LinkSimple linkSimple = screenGsProductReviewBinding3.pageLinkCta;
        linkSimple.setStyle(LinkStyle.Small);
        LinkSimple.setIcon$default(linkSimple, null, HugeIcons.INSTANCE.getIcon("link-square-02"), Unicons.Common.AngleDown.getSize(), 0, 9, null);
        linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13181getCertificateBuyPageReviewKiidJxLJQgU(), new MfSParam[0]));
        ScreenGsProductReviewBinding screenGsProductReviewBinding4 = this.binding;
        if (screenGsProductReviewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenGsProductReviewBinding4 = null;
        }
        ButtonSimple.setText$default(screenGsProductReviewBinding4.productReviewBuyCta, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13174getCertificateBuyPageReviewCtaNextJxLJQgU(), new MfSParam[0]), false, 2, null);
        ScreenGsProductReviewBinding screenGsProductReviewBinding5 = this.binding;
        if (screenGsProductReviewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenGsProductReviewBinding5 = null;
        }
        screenGsProductReviewBinding5.productReviewBuyCta.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductReviewFragment.initUI$lambda$6(ProductReviewFragment.this, view);
            }
        });
        ScreenGsProductReviewBinding screenGsProductReviewBinding6 = this.binding;
        if (screenGsProductReviewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenGsProductReviewBinding2 = screenGsProductReviewBinding6;
        }
        final CellSelectionDetailed cellSelectionDetailed2 = screenGsProductReviewBinding2.productReviewTimeHorizonCheck;
        cellSelectionDetailed2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductReviewFragment.initUI$lambda$8$lambda$7(ProductReviewFragment.this, cellSelectionDetailed2, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$4$lambda$3(ProductReviewFragment productReviewFragment, CellSelectionDetailed cellSelectionDetailed, View view) {
        productReviewFragment.getProductPurchaseViewModel().onChangeRiskNoticeCheckbox(!cellSelectionDetailed.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$6(ProductReviewFragment productReviewFragment, View view) {
        productReviewFragment.getProductPurchaseViewModel().onClickConfirm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$8$lambda$7(ProductReviewFragment productReviewFragment, CellSelectionDetailed cellSelectionDetailed, View view) {
        productReviewFragment.getProductPurchaseViewModel().onChangeTimeHorizonCheckbox(!cellSelectionDetailed.isChecked());
    }

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ProductReviewFragment$onViewCreated$1(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new ProductReviewFragment$onViewCreated$2(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCheckBox(String text, boolean checked) {
        ScreenGsProductReviewBinding screenGsProductReviewBinding = this.binding;
        ScreenGsProductReviewBinding screenGsProductReviewBinding2 = null;
        if (screenGsProductReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenGsProductReviewBinding = null;
        }
        screenGsProductReviewBinding.productReviewTimeHorizonCheck.setText(text);
        ScreenGsProductReviewBinding screenGsProductReviewBinding3 = this.binding;
        if (screenGsProductReviewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenGsProductReviewBinding2 = screenGsProductReviewBinding3;
        }
        screenGsProductReviewBinding2.productReviewTimeHorizonCheck.showCheckbox(checked);
    }

    private final void showInfoSheet(View view, Pair<MfSSmithersKey, MfSSmithersKey> pair) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent bottomSheetContent = new BottomSheetContent(context);
        MfS.Companion companion = MfS.INSTANCE;
        MfSSmithersKey first = pair.getFirst();
        BottomSheetContent header = bottomSheetContent.setHeader(companion.m12700smithersCeaDx_A(first != null ? first.m12710unboximpl() : null, new MfSParam[0]));
        MfS.Companion companion2 = MfS.INSTANCE;
        MfSSmithersKey second = pair.getSecond();
        BottomSheetContent text = header.setText(companion2.m12700smithersCeaDx_A(second != null ? second.m12710unboximpl() : null, new MfSParam[0]));
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(bottomSheetDialog.showEmpty(childFragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateProductDetails(final String name, final String logoUrl, int quantity, BigDecimal amount, final String pricePerUnitFormatted, String issuerFormattedDate, String maturityFormattedDate, AdvisoryFeesEntity advisoryFees, String outcomeLabel, String outcomeValue, BigDecimal totalCost) {
        BigDecimal bigDecimal;
        ProductReviewFragment productReviewFragment = this;
        ScreenGsProductReviewBinding screenGsProductReviewBinding = productReviewFragment.binding;
        if (screenGsProductReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenGsProductReviewBinding = null;
        }
        ComposeView composeView = screenGsProductReviewBinding.headerView;
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1808350220, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit updateProductDetails$lambda$13$lambda$12;
                updateProductDetails$lambda$13$lambda$12 = ProductReviewFragment.updateProductDetails$lambda$13$lambda$12(pricePerUnitFormatted, name, logoUrl, (Composer) obj, ((Integer) obj2).intValue());
                return updateProductDetails$lambda$13$lambda$12;
            }
        }));
        Triple[] tripleArr = new Triple[8];
        tripleArr[0] = new Triple(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13183getCertificateBuyPageReviewOrderTypeJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13184getCertificateBuyPageReviewOrderTypeReserveJxLJQgU(), new MfSParam[0]), null);
        tripleArr[1] = (outcomeLabel == null || outcomeValue == null) ? null : new Triple(outcomeLabel, outcomeValue, null);
        tripleArr[2] = new Triple(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13192getCertificateBuyPageReviewQuantityJxLJQgU(), new MfSParam[0]), String.valueOf(quantity), null);
        tripleArr[3] = new Triple(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13170getCertificateBuyPageReviewAmountJxLJQgU(), new MfSParam[0]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, amount, false, null, 6, null), null);
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13167getCertificateBuyPageReviewAdvisoryFeeJxLJQgU(), new MfSParam[0]);
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        if (advisoryFees == null || (bigDecimal = advisoryFees.getFeeAmount()) == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        tripleArr[4] = new Triple(m12700smithersCeaDx_A, MfStringUtils.formatAmount$default(mfStringUtils, bigDecimal, false, null, 6, null), new Pair(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13169getCertificateBuyPageReviewAdvisoryFeeInfoTitleJxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13168getCertificateBuyPageReviewAdvisoryFeeInfoDescriptionJxLJQgU())));
        tripleArr[5] = new Triple(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13180getCertificateBuyPageReviewIssueDateJxLJQgU(), new MfSParam[0]), issuerFormattedDate, null);
        tripleArr[6] = new Triple(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13182getCertificateBuyPageReviewMaturityJxLJQgU(), new MfSParam[0]), maturityFormattedDate, null);
        tripleArr[7] = new Triple(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13193getCertificateBuyPageReviewTotalAmountJxLJQgU(), new MfSParam[0]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, totalCost, false, null, 6, null), null);
        List listOfNotNull = CollectionsKt.listOfNotNull((Object[]) tripleArr);
        ScreenGsProductReviewBinding screenGsProductReviewBinding2 = productReviewFragment.binding;
        if (screenGsProductReviewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenGsProductReviewBinding2 = null;
        }
        screenGsProductReviewBinding2.productReviewDetails.removeAllViews();
        int i = 0;
        for (Object obj : listOfNotNull) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Triple triple = (Triple) obj;
            String str = (String) triple.component1();
            String str2 = (String) triple.component2();
            Pair pair = (Pair) triple.component3();
            ScreenGsProductReviewBinding screenGsProductReviewBinding3 = productReviewFragment.binding;
            if (screenGsProductReviewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenGsProductReviewBinding3 = null;
            }
            LinearLayout productReviewDetails = screenGsProductReviewBinding3.productReviewDetails;
            Intrinsics.checkNotNullExpressionValue(productReviewDetails, "productReviewDetails");
            updateProductDetails$addDetail(productReviewDetails, productReviewFragment, str, str2, pair, i == CollectionsKt.getLastIndex(listOfNotNull));
            productReviewFragment = this;
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateProductDetails$lambda$13$lambda$12(final String str, final String str2, final String str3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C171@7546L552,171@7531L567:ProductReviewFragment.kt#monyt3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1808350220, i, -1, "com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment.updateProductDetails.<anonymous>.<anonymous> (ProductReviewFragment.kt:171)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-611869936, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit updateProductDetails$lambda$13$lambda$12$lambda$11;
                    updateProductDetails$lambda$13$lambda$12$lambda$11 = ProductReviewFragment.updateProductDetails$lambda$13$lambda$12$lambda$11(str, str2, str3, (Composer) obj, ((Integer) obj2).intValue());
                    return updateProductDetails$lambda$13$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateProductDetails$lambda$13$lambda$12$lambda$11(String str, String str2, String str3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C172@7568L512:ProductReviewFragment.kt#monyt3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-611869936, i, -1, "com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment.updateProductDetails.<anonymous>.<anonymous>.<anonymous> (ProductReviewFragment.kt:172)");
            }
            TradingInstrumentHeaderKt.TradingInstrumentHeader(str2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13191getCertificateBuyPageReviewPriceJxLJQgU(), new MfSParam(MfSParam.Key.Price.INSTANCE, str)), str3, null, R.drawable.ic_placeholder_cert, null, null, null, null, composer, 199680, CaptureActivity.RESULT_EXIT_USER_FLOW);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void updateProductDetails$addDetail(final LinearLayout linearLayout, final ProductReviewFragment productReviewFragment, String str, String str2, final Pair<MfSSmithersKey, MfSSmithersKey> pair, boolean z) {
        UiComponentTradingListItemBinding inflate = UiComponentTradingListItemBinding.inflate(LayoutInflater.from(linearLayout.getContext()), linearLayout, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        inflate.description.setText(str);
        if (pair != null) {
            TextView textView = inflate.description;
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, icon.drawable(context, Unicons.Common.InfoCircleSmall.getSize(), 0, com.moneyfarm.designSystem.R.color.TextLabelLight), (Drawable) null);
            inflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.buy.review.ProductReviewFragment$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProductReviewFragment.updateProductDetails$addDetail$lambda$15$lambda$14(ProductReviewFragment.this, linearLayout, pair, view);
                }
            });
        }
        inflate.value.setText(str2);
        View divider = inflate.divider;
        Intrinsics.checkNotNullExpressionValue(divider, "divider");
        divider.setVisibility(z ? 8 : 0);
        if (z) {
            TextView description = inflate.description;
            Intrinsics.checkNotNullExpressionValue(description, "description");
            DSExtensionsKt.setTextStyle(description, Integer.valueOf(com.moneyfarm.designSystem.R.style.Label2));
            TextView value = inflate.value;
            Intrinsics.checkNotNullExpressionValue(value, "value");
            DSExtensionsKt.setTextStyle(value, Integer.valueOf(com.moneyfarm.designSystem.R.style.Label2));
        }
        linearLayout.addView(inflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateProductDetails$addDetail$lambda$15$lambda$14(ProductReviewFragment productReviewFragment, LinearLayout linearLayout, Pair pair, View view) {
        productReviewFragment.showInfoSheet(linearLayout, pair);
    }
}
