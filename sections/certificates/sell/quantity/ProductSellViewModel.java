package com.moneyfarm.sections.certificates.sell.quantity;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import com.moneyfarm.sections.certificates.sell.quantity.models.ProductSellState;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductSellViewModel.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002J\u0006\u0010\u0018\u001a\u00020\u0017J\u0010\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ&\u0010\u001c\u001a\u00020\u001d*\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u001bH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/quantity/ProductSellViewModel;", "Lcom/moneyfarm/MfViewModel;", "arguments", "Landroid/os/Bundle;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "getComplexProductMetaDataUseCase", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;)V", "_stateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState;", "stateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "instrumentEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "loadInitialState", "", "confirmOrder", "onValueChange", "newValue", "Ljava/math/BigDecimal;", "getInputState", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState;", "newAmount", "newQuantity", "", "lotSize", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSellViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<ProductSellState> _stateFlow;
    private final GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase;
    private DetailedInstrumentEntity instrumentEntity;
    private final NavigationFlow<GsRoute> navigationFlow;
    private final StateFlow<ProductSellState> stateFlow;
    private final UserDataSource userDataSource;

    public ProductSellViewModel(Bundle bundle, NavigationFlow<GsRoute> navigationFlow, UserDataSource userDataSource, GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase) {
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(getComplexProductMetaDataUseCase, "getComplexProductMetaDataUseCase");
        this.navigationFlow = navigationFlow;
        this.userDataSource = userDataSource;
        this.getComplexProductMetaDataUseCase = getComplexProductMetaDataUseCase;
        MutableStateFlow<ProductSellState> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._stateFlow = MutableStateFlow;
        this.stateFlow = FlowKt.asStateFlow(MutableStateFlow);
        loadInitialState(bundle);
    }

    public final StateFlow<ProductSellState> getStateFlow() {
        return this.stateFlow;
    }

    private final void loadInitialState(Bundle arguments) {
        DetailedInstrumentEntity detailedInstrumentEntity;
        BigDecimal bigDecimal;
        if (arguments == null || (detailedInstrumentEntity = (DetailedInstrumentEntity) ((Parcelable) BundleCompat.getParcelable(arguments, GsRoute.PRODUCT_DETAIL_KEY, DetailedInstrumentEntity.class))) == null) {
            throw new IllegalStateException("Instrument is needed");
        }
        this.instrumentEntity = detailedInstrumentEntity;
        String string = arguments.getString("portfolioId");
        if (string == null) {
            throw new IllegalStateException("portfolioID is mandatory");
        }
        GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase = this.getComplexProductMetaDataUseCase;
        DetailedInstrumentEntity detailedInstrumentEntity2 = this.instrumentEntity;
        if (detailedInstrumentEntity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instrumentEntity");
            detailedInstrumentEntity2 = null;
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon invoke = getComplexProductMetaDataUseCase.invoke(detailedInstrumentEntity2);
        if (invoke instanceof GetComplexProductMetaDataUseCase.BondMetaData) {
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            String id = invoke.getId();
            GetComplexProductMetaDataUseCase.BondMetaData bondMetaData = (GetComplexProductMetaDataUseCase.BondMetaData) invoke;
            BigDecimal bigDecimal2 = new BigDecimal(bondMetaData.getLotSize().getRaw().doubleValue());
            BigDecimal ZERO2 = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
            GetComplexProductMetaDataUseCase.Meta<BigDecimal> tradablePricePerUnit = invoke.getTradablePricePerUnit();
            if (tradablePricePerUnit == null || (bigDecimal = tradablePricePerUnit.getRaw()) == null) {
                bigDecimal = BigDecimal.ZERO;
            }
            Intrinsics.checkNotNull(bigDecimal);
            ProductSellState.Certificate certificate = new ProductSellState.Certificate(id, bigDecimal2, bigDecimal, ZERO2);
            ProductSellState.Info info = new ProductSellState.Info(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13198getCertificateSellPageAmountInfoLotSizeJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, bondMetaData.getLotSize().getFormatted())), null);
            String name = invoke.getName();
            String logoUrl = invoke.getLogoUrl();
            String m13197getCertificateSellPageAmountHeaderPriceJxLJQgU = MfSSmithersKey.INSTANCE.m13197getCertificateSellPageAmountHeaderPriceJxLJQgU();
            MfSParam[] mfSParamArr = new MfSParam[1];
            MfSParam.Key.Value value = MfSParam.Key.Value.INSTANCE;
            GetComplexProductMetaDataUseCase.Meta<BigDecimal> tradablePricePerUnit2 = invoke.getTradablePricePerUnit();
            mfSParamArr[0] = new MfSParam(value, tradablePricePerUnit2 != null ? tradablePricePerUnit2.getFormatted() : null);
            String m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(m13197getCertificateSellPageAmountHeaderPriceJxLJQgU, mfSParamArr);
            GetComplexProductMetaDataUseCase.Meta<BigDecimal> tradablePricePerUnit3 = invoke.getTradablePricePerUnit();
            ProductSellState productSellState = new ProductSellState(true, string, certificate, new ProductSellState.Header(name, m4toTextrcJrKQc, logoUrl, tradablePricePerUnit3 != null ? tradablePricePerUnit3.getFormatted() : null, AssetTypeEntity.BOND), 0, ZERO, ProductSellState.InputState.NoInput.INSTANCE, false, info, 128, null);
            MutableStateFlow<ProductSellState> mutableStateFlow = this._stateFlow;
            do {
            } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), productSellState));
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductSellViewModel$loadInitialState$2(this, productSellState, invoke, null), 3, null);
            return;
        }
        if (!(invoke instanceof GetComplexProductMetaDataUseCase.CertificateMetaData)) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("Certificates are not supported");
    }

    public final void confirmOrder() {
        ProductSellState value = this._stateFlow.getValue();
        if (Intrinsics.areEqual(value != null ? value.getInputState() : null, ProductSellState.InputState.Valid.INSTANCE)) {
            NavigationFlow<GsRoute> navigationFlow = this.navigationFlow;
            DetailedInstrumentEntity detailedInstrumentEntity = this.instrumentEntity;
            if (detailedInstrumentEntity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("instrumentEntity");
                detailedInstrumentEntity = null;
            }
            NavigationFlow.goToRoute$default(navigationFlow, new GsRoute.ProductSellReview(detailedInstrumentEntity, value.getPortfolioId(), value.getQuantity()), null, 2, null);
        }
    }

    public final void onValueChange(BigDecimal newValue) {
        ProductSellState value;
        ProductSellState productSellState;
        int intValue;
        BigDecimal multiply;
        MutableStateFlow<ProductSellState> mutableStateFlow = this._stateFlow;
        do {
            value = mutableStateFlow.getValue();
            productSellState = value;
            if (productSellState == null) {
                return;
            }
            BigDecimal pricePerUnit = productSellState.getProduct().getPricePerUnit();
            intValue = newValue != null ? newValue.intValue() : 0;
            BigDecimal valueOf = BigDecimal.valueOf(intValue);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            multiply = pricePerUnit.multiply(valueOf);
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
        } while (!mutableStateFlow.compareAndSet(value, ProductSellState.copy$default(productSellState, false, null, null, null, intValue, multiply, getInputState$default(this, productSellState, multiply, intValue, null, 4, null), false, null, 399, null)));
    }

    static /* synthetic */ ProductSellState.InputState getInputState$default(ProductSellViewModel productSellViewModel, ProductSellState productSellState, BigDecimal bigDecimal, int i, BigDecimal ONE, int i2, Object obj) {
        if ((i2 & 4) != 0 && (ONE = productSellState.getProduct().getLotSize()) == null) {
            ONE = BigDecimal.ONE;
            Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
        }
        return productSellViewModel.getInputState(productSellState, bigDecimal, i, ONE);
    }

    private final ProductSellState.InputState getInputState(ProductSellState productSellState, BigDecimal bigDecimal, int i, BigDecimal bigDecimal2) {
        if (bigDecimal.doubleValue() == 0.0d) {
            return ProductSellState.InputState.NoInput.INSTANCE;
        }
        BigDecimal valueOf = BigDecimal.valueOf(i);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        BigDecimal remainder = valueOf.remainder(bigDecimal2);
        Intrinsics.checkNotNullExpressionValue(remainder, "remainder(...)");
        if (remainder.doubleValue() != 0.0d) {
            return new ProductSellState.InputState.InvalidMultiple(bigDecimal2);
        }
        if (bigDecimal.compareTo(productSellState.getProduct().getMaxAmount()) > 0) {
            return ProductSellState.InputState.AboveAvailable.INSTANCE;
        }
        if (i == 0) {
            return ProductSellState.InputState.NoInput.INSTANCE;
        }
        return ProductSellState.InputState.Valid.INSTANCE;
    }
}
