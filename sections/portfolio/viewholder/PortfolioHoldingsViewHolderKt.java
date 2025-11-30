package com.moneyfarm.sections.portfolio.viewholder;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.PerformanceUtilsKt;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioHoldingsViewHolder.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u0003*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\n\u0010\u0000\"\u00020\u00012\u00020\u0001¨\u0006\u0007"}, d2 = {"Holdings", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "toPortfolioListItem", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioListItem;", "onClick", "Lkotlin/Function0;", "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioHoldingsViewHolderKt {

    /* compiled from: PortfolioHoldingsViewHolder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.CERTIFICATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssetTypeEntity.ETF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssetTypeEntity.RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AssetTypeEntity.STOCK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AssetTypeEntity.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final PortfolioListItem toPortfolioListItem(PortfolioDefinition.Holding holding, Function0<Unit> onClick) {
        String m4toTextrcJrKQc;
        Intrinsics.checkNotNullParameter(holding, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        MfSParam mfSParam = new MfSParam(MfSParam.Key.Quantity.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, holding.getQuantity(), 0, 0, 6, null));
        Pair<String, Integer> performanceHolding = PerformanceUtilsKt.getPerformanceHolding(holding.getPerformanceGross().doubleValue(), Double.valueOf(holding.getProfitOrLossGross().doubleValue()), holding.getCurrency());
        String component1 = performanceHolding.component1();
        int intValue = performanceHolding.component2().intValue();
        String smithers = MfS.INSTANCE.smithers(holding.getInstrument().getName(), new MfSParam[0]);
        switch (WhenMappings.$EnumSwitchMapping$0[holding.getInstrument().getAssetType().ordinal()]) {
            case 1:
                m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15642getPortfolioHoldingsNominalValueJxLJQgU(), new MfSParam(MfSParam.Key.Quantity.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, holding.getQuantity(), 0, 0, 6, null)));
                break;
            case 2:
                m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15650getPortfolioHoldingsUnitsJxLJQgU(), mfSParam);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15646getPortfolioHoldingsSharesJxLJQgU(), mfSParam);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new PortfolioListItem(smithers, m4toTextrcJrKQc, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, holding.getMarketValue().doubleValue(), false, false, holding.getCurrency(), false, 22, (Object) null), component1, intValue, holding.getInstrument().getLogo(), onClick, InstrumentUtilsKt.getLogoPlaceholderRes(holding), true, true, false);
    }
}
