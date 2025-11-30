package com.moneyfarm.sections.instrument.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.portfolio.BreakdownInstrument;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentEntity;
import com.moneyfarm.i18n.MfStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentUtils.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0004\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0004\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0005\u001a\u000e\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u0014\u0010\t\u001a\u00020\n*\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0001¨\u0006\r"}, d2 = {"getLogoPlaceholderRes", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownInstrument;", "getInstrumentLogoPlaceholderRes", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "parseWithFractional", "", "", "precision", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentUtilsKt {

    /* compiled from: InstrumentUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.ETF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssetTypeEntity.CERTIFICATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssetTypeEntity.STOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int getLogoPlaceholderRes(DetailedInstrumentEntity detailedInstrumentEntity) {
        Intrinsics.checkNotNullParameter(detailedInstrumentEntity, "<this>");
        return getInstrumentLogoPlaceholderRes(detailedInstrumentEntity.getAssetType());
    }

    public static final int getLogoPlaceholderRes(InstrumentEntity instrumentEntity) {
        Intrinsics.checkNotNullParameter(instrumentEntity, "<this>");
        return getInstrumentLogoPlaceholderRes(instrumentEntity.getAssetType());
    }

    public static final int getLogoPlaceholderRes(PortfolioDefinition.Holding holding) {
        Intrinsics.checkNotNullParameter(holding, "<this>");
        return getInstrumentLogoPlaceholderRes(holding.getInstrument().getAssetType());
    }

    public static final int getLogoPlaceholderRes(BreakdownInstrument breakdownInstrument) {
        Intrinsics.checkNotNullParameter(breakdownInstrument, "<this>");
        return getInstrumentLogoPlaceholderRes(breakdownInstrument.getAssetType());
    }

    public static final int getInstrumentLogoPlaceholderRes(AssetTypeEntity assetType) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        int i = WhenMappings.$EnumSwitchMapping$0[assetType.ordinal()];
        if (i == 1) {
            return R.drawable.ic_placeholder_etf;
        }
        if (i == 2) {
            return R.drawable.ic_placeholder_bond;
        }
        if (i == 3) {
            return R.drawable.ic_placeholder_cert;
        }
        if (i == 4) {
            return R.drawable.ic_placeholder_mf;
        }
        if (i == 5) {
            return R.drawable.ic_placeholder_stock;
        }
        return R.drawable.ic_placeholder_etf;
    }

    public static final String parseWithFractional(Number number, int i) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, number, 0, i, 2, null);
    }

    public static /* synthetic */ String parseWithFractional$default(Number number, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return parseWithFractional(number, i);
    }
}
