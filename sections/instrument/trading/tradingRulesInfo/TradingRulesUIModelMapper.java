package com.moneyfarm.sections.instrument.trading.tradingRulesInfo;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.entities.trading.MarketFeeTypeEntity;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.extensions.MarketFeesUtilsKt;
import com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.instrument.trading.model.VolatilityReserveUIModel;
import io.sentry.protocol.Device;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingRulesUIModelMapper.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0002\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesUIModelMapper;", "", "<init>", "()V", "map", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel;", Device.JsonKeys.MODEL, "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules;", RRWebOptionsEvent.EVENT_TAG, "Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesUIModelMapper$Options;", "Companion", "Options", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TradingRulesUIModelMapper {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: TradingRulesUIModelMapper.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesUIModelMapper$Companion;", "", "<init>", "()V", "mapToUICostsEntries", "", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed$FeeEntry;", "costsBreakdown", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule$FeeBreakdownList;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<TradingRulesUIModel.Detailed.FeeEntry> mapToUICostsEntries(List<InstrumentTradingRulesEntity.AmountRule.FeeBreakdownList> costsBreakdown) {
            Intrinsics.checkNotNullParameter(costsBreakdown, "costsBreakdown");
            List createListBuilder = CollectionsKt.createListBuilder();
            int i = -1;
            for (InstrumentTradingRulesEntity.AmountRule.FeeBreakdownList feeBreakdownList : CollectionsKt.sortedWith(costsBreakdown, new Comparator() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesUIModelMapper$Companion$mapToUICostsEntries$lambda$4$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(MarketFeesUtilsKt.order(((InstrumentTradingRulesEntity.AmountRule.FeeBreakdownList) t).getType())), Integer.valueOf(MarketFeesUtilsKt.order(((InstrumentTradingRulesEntity.AmountRule.FeeBreakdownList) t2).getType())));
                }
            })) {
                if (!ArraysKt.contains(MarketFeeTypeEntity.INSTANCE.getWithholdingTaxTypes(), feeBreakdownList.getType())) {
                    String title$default = MarketFeesUtilsKt.toTitle$default(feeBreakdownList.getType(), null, 1, null);
                    if (title$default != null) {
                        createListBuilder.add(new TradingRulesUIModel.Detailed.FeeEntry((title$default != null ? MfSSmithersKey.m12702boximpl(title$default) : null).m12710unboximpl(), feeBreakdownList.getMaximumAmount(), feeBreakdownList.getType() != MarketFeeTypeEntity.TradingFee, MarketFeesUtilsKt.toInfo(feeBreakdownList.getType()), null));
                    }
                } else if (i == -1) {
                    createListBuilder.add(new TradingRulesUIModel.Detailed.FeeEntry(MfSSmithersKey.INSTANCE.m13981getInstrumentOrderBondWithholdingTaxJxLJQgU(), feeBreakdownList.getMaximumAmount(), true, TradingInfoModalUIModel.WithholdingTax.INSTANCE, null));
                    i = CollectionsKt.getLastIndex(createListBuilder);
                } else {
                    TradingRulesUIModel.Detailed.FeeEntry feeEntry = (TradingRulesUIModel.Detailed.FeeEntry) createListBuilder.get(i);
                    BigDecimal add = feeEntry.getAmount().add(feeBreakdownList.getMaximumAmount());
                    Intrinsics.checkNotNullExpressionValue(add, "add(...)");
                    createListBuilder.set(i, TradingRulesUIModel.Detailed.FeeEntry.m19719copyWmxdr0$default(feeEntry, null, add, false, null, 13, null));
                }
            }
            return CollectionsKt.build(createListBuilder);
        }
    }

    /* compiled from: TradingRulesUIModelMapper.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesUIModelMapper$Options;", "", "showMaxAllowance", "", "forceSimple", "<init>", "(ZZ)V", "getShowMaxAllowance", "()Z", "getForceSimple", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Options {
        public static final int $stable = 0;
        private final boolean forceSimple;
        private final boolean showMaxAllowance;

        public static /* synthetic */ Options copy$default(Options options, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = options.showMaxAllowance;
            }
            if ((i & 2) != 0) {
                z2 = options.forceSimple;
            }
            return options.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowMaxAllowance() {
            return this.showMaxAllowance;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getForceSimple() {
            return this.forceSimple;
        }

        public final Options copy(boolean showMaxAllowance, boolean forceSimple) {
            return new Options(showMaxAllowance, forceSimple);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return this.showMaxAllowance == options.showMaxAllowance && this.forceSimple == options.forceSimple;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.showMaxAllowance) * 31) + Boolean.hashCode(this.forceSimple);
        }

        public String toString() {
            return "Options(showMaxAllowance=" + this.showMaxAllowance + ", forceSimple=" + this.forceSimple + ")";
        }

        public Options(boolean z, boolean z2) {
            this.showMaxAllowance = z;
            this.forceSimple = z2;
        }

        public /* synthetic */ Options(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? false : z2);
        }

        public final boolean getShowMaxAllowance() {
            return this.showMaxAllowance;
        }

        public final boolean getForceSimple() {
            return this.forceSimple;
        }
    }

    public final LiveDataResult<TradingRulesUIModel> map(LiveDataResult<InstrumentTradingRulesRepository.Rules> model, Options options) {
        TradingRulesUIModel.Detailed m19723boximpl;
        VolatilityReserveUIModel volatilityReserveUIModel;
        Intrinsics.checkNotNullParameter(options, "options");
        if (model == null) {
            return null;
        }
        if (model instanceof LiveDataResult.ErrorException) {
            return new LiveDataResult.ErrorException(((LiveDataResult.ErrorException) model).getErr());
        }
        if (model instanceof LiveDataResult.Failure) {
            return new LiveDataResult.Failure(((LiveDataResult.Failure) model).getErr());
        }
        if (model instanceof LiveDataResult.Loading) {
            LiveDataResult.Loading loading = (LiveDataResult.Loading) model;
            return new LiveDataResult.Loading(loading.getLoading(), loading.getLoadingMessage());
        }
        if (model instanceof LiveDataResult.Success) {
            InstrumentTradingRulesRepository.Rules rules = (InstrumentTradingRulesRepository.Rules) ((LiveDataResult.Success) model).getData();
            if (rules instanceof InstrumentTradingRulesRepository.Rules.Detailed) {
                if (options.getForceSimple()) {
                    m19723boximpl = TradingRulesUIModel.Simple.m19723boximpl(TradingRulesUIModel.Simple.m19724constructorimpl(((InstrumentTradingRulesRepository.Rules.Detailed) rules).m11253unboximpl().getTradableCash()));
                } else {
                    InstrumentTradingRulesEntity m11253unboximpl = ((InstrumentTradingRulesRepository.Rules.Detailed) rules).m11253unboximpl();
                    BigDecimal add = m11253unboximpl.getTradableCash().add(m11253unboximpl.getUnsettledCash());
                    Intrinsics.checkNotNullExpressionValue(add, "add(...)");
                    BigDecimal unsettledCash = m11253unboximpl.getUnsettledCash();
                    InstrumentTradingRulesEntity.AmountRule.VolatilityReserve volatilityReserve = m11253unboximpl.getAmountRule().getVolatilityReserve();
                    if (volatilityReserve != null) {
                        BigDecimal maximumAmount = volatilityReserve.getMaximumAmount();
                        volatilityReserveUIModel = maximumAmount != null ? new VolatilityReserveUIModel(volatilityReserve.getAdjustmentPercentage(), maximumAmount) : null;
                    } else {
                        volatilityReserveUIModel = null;
                    }
                    List<InstrumentTradingRulesEntity.AmountRule.FeeBreakdownList> costsBreakdown = m11253unboximpl.getAmountRule().getCostsBreakdown();
                    List<TradingRulesUIModel.Detailed.FeeEntry> mapToUICostsEntries = costsBreakdown != null ? INSTANCE.mapToUICostsEntries(costsBreakdown) : null;
                    BigDecimal availableCashToInvest = m11253unboximpl.getAmountRule().getAvailableCashToInvest();
                    if (availableCashToInvest == null) {
                        availableCashToInvest = m11253unboximpl.getTradableCash();
                    }
                    m19723boximpl = new TradingRulesUIModel.Detailed(add, unsettledCash, volatilityReserveUIModel, mapToUICostsEntries, availableCashToInvest, options.getShowMaxAllowance() ? m11253unboximpl.getAmountRule().getMaximumAllowedInvestment() : null);
                }
            } else {
                if (!(rules instanceof InstrumentTradingRulesRepository.Rules.Simple)) {
                    throw new NoWhenBranchMatchedException();
                }
                m19723boximpl = TradingRulesUIModel.Simple.m19723boximpl(TradingRulesUIModel.Simple.m19724constructorimpl(((InstrumentTradingRulesRepository.Rules.Simple) rules).m11260unboximpl()));
            }
            return new LiveDataResult.Success(m19723boximpl);
        }
        throw new NoWhenBranchMatchedException();
    }
}
