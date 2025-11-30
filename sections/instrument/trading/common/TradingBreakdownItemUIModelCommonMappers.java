package com.moneyfarm.sections.instrument.trading.common;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.domain.entities.portfolioInstrument.TradingFeesEntity;
import com.moneyfarm.domain.entities.trading.MarketFeeEntity;
import com.moneyfarm.domain.entities.trading.MarketFeesEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.extensions.MarketFeesUtilsKt;
import com.moneyfarm.sections.instrument.trading.common.TradingBreakdownItemUIModel;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingBreakdownItemUIModelCommonMappers.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u0005\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\tJ\"\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModelCommonMappers;", "", "<init>", "()V", "mapFromMarketFees", "", "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel;", ExifInterface.GPS_DIRECTION_TRUE, "marketFees", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "mapFromTradingFees", "tradingFees", "Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;", "hasFeePromo", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TradingBreakdownItemUIModelCommonMappers {
    public static final int $stable = 0;
    public static final TradingBreakdownItemUIModelCommonMappers INSTANCE = new TradingBreakdownItemUIModelCommonMappers();

    private TradingBreakdownItemUIModelCommonMappers() {
    }

    public final <T> List<TradingBreakdownItemUIModel<T>> mapFromMarketFees(MarketFeesEntity marketFees) {
        Intrinsics.checkNotNullParameter(marketFees, "marketFees");
        List createListBuilder = CollectionsKt.createListBuilder();
        for (MarketFeeEntity marketFeeEntity : CollectionsKt.sortedWith(marketFees.getItems(), new Comparator() { // from class: com.moneyfarm.sections.instrument.trading.common.TradingBreakdownItemUIModelCommonMappers$mapFromMarketFees$lambda$3$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(MarketFeesUtilsKt.order(((MarketFeeEntity) t).getType())), Integer.valueOf(MarketFeesUtilsKt.order(((MarketFeeEntity) t2).getType())));
            }
        })) {
            if (marketFeeEntity.getAmount() != 0.0d) {
                String formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, marketFeeEntity.getAmount(), false, false, (String) null, false, 30, (Object) null);
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MarketFeesUtilsKt.toTitle$default(marketFeeEntity.getType(), null, 1, null), new MfSParam(MfSParam.Key.Percentage.INSTANCE, MfStringUtils.INSTANCE.formatPercentage(Double.valueOf(marketFeeEntity.getAmount()), true)));
                TradingInfoModalUIModel info = MarketFeesUtilsKt.toInfo(marketFeeEntity.getType());
                TradingInfoModalUIModel m19524constructorimpl = info != null ? TradingBreakdownItemUIModel.InfoAction.InfoModal.m19524constructorimpl(info) : null;
                createListBuilder.add(new TradingBreakdownItemUIModel(m12700smithersCeaDx_A, formatAmount$default, m19524constructorimpl != null ? TradingBreakdownItemUIModel.InfoAction.InfoModal.m19523boximpl(m19524constructorimpl) : null, false, null, null, false, MenuKt.InTransitionDuration, null));
            }
        }
        return CollectionsKt.build(createListBuilder);
    }

    public final <T> TradingBreakdownItemUIModel<T> mapFromTradingFees(TradingFeesEntity tradingFees, boolean hasFeePromo) {
        Intrinsics.checkNotNullParameter(tradingFees, "tradingFees");
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15456getPortfolioAssetsInstrumentTradingReviewFeeJxLJQgU(), new MfSParam[0]);
        StringBuilder sb = new StringBuilder();
        sb.append(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, tradingFees.getAmount(), false, null, 6, null));
        if (hasFeePromo) {
            sb.append('*');
        }
        return new TradingBreakdownItemUIModel<>(m12700smithersCeaDx_A, sb.toString(), null, false, null, null, false, 124, null);
    }
}
