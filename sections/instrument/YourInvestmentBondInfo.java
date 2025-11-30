package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SectionInstrumentDetail.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/instrument/YourInvestmentBondInfo;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "InvestmentValue", "InvestmentGainLoss", "NominalValue", "AvgPricePerShares", "FxRate", "AccruedInterest", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class YourInvestmentBondInfo {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ YourInvestmentBondInfo[] $VALUES;
    private final String title;
    public static final YourInvestmentBondInfo InvestmentValue = new YourInvestmentBondInfo("InvestmentValue", 0, MfSSmithersKey.INSTANCE.m15523getPortfolioAssetsInstrumentYourInvestmentInvestValueJxLJQgU());
    public static final YourInvestmentBondInfo InvestmentGainLoss = new YourInvestmentBondInfo("InvestmentGainLoss", 1, MfSSmithersKey.INSTANCE.m15522getPortfolioAssetsInstrumentYourInvestmentInvestGainLossJxLJQgU());
    public static final YourInvestmentBondInfo NominalValue = new YourInvestmentBondInfo("NominalValue", 2, MfSSmithersKey.INSTANCE.m15526getPortfolioAssetsInstrumentYourInvestmentNominalValueJxLJQgU());
    public static final YourInvestmentBondInfo AvgPricePerShares = new YourInvestmentBondInfo("AvgPricePerShares", 3, MfSSmithersKey.INSTANCE.m15518xd3246ec1());
    public static final YourInvestmentBondInfo FxRate = new YourInvestmentBondInfo("FxRate", 4, MfSSmithersKey.INSTANCE.m15517getPortfolioAssetsInstrumentYourInvestmentAvgFxRateJxLJQgU());
    public static final YourInvestmentBondInfo AccruedInterest = new YourInvestmentBondInfo("AccruedInterest", 5, MfSSmithersKey.INSTANCE.m15516x8eb3bf31());

    private static final /* synthetic */ YourInvestmentBondInfo[] $values() {
        return new YourInvestmentBondInfo[]{InvestmentValue, InvestmentGainLoss, NominalValue, AvgPricePerShares, FxRate, AccruedInterest};
    }

    public static EnumEntries<YourInvestmentBondInfo> getEntries() {
        return $ENTRIES;
    }

    public static YourInvestmentBondInfo valueOf(String str) {
        return (YourInvestmentBondInfo) Enum.valueOf(YourInvestmentBondInfo.class, str);
    }

    public static YourInvestmentBondInfo[] values() {
        return (YourInvestmentBondInfo[]) $VALUES.clone();
    }

    private YourInvestmentBondInfo(String str, int i, String str2) {
        this.title = str2;
    }

    /* renamed from: getTitle-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitle() {
        return this.title;
    }

    static {
        YourInvestmentBondInfo[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
