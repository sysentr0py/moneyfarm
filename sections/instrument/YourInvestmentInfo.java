package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SectionInstrumentDetail.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/YourInvestmentInfo;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "InvestmentValue", "InvestmentGainLoss", "NShares", "AvgPricePerShares", "FxRate", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class YourInvestmentInfo {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ YourInvestmentInfo[] $VALUES;
    private final String title;
    public static final YourInvestmentInfo InvestmentValue = new YourInvestmentInfo("InvestmentValue", 0, MfSSmithersKey.INSTANCE.m15523getPortfolioAssetsInstrumentYourInvestmentInvestValueJxLJQgU());
    public static final YourInvestmentInfo InvestmentGainLoss = new YourInvestmentInfo("InvestmentGainLoss", 1, MfSSmithersKey.INSTANCE.m15522getPortfolioAssetsInstrumentYourInvestmentInvestGainLossJxLJQgU());
    public static final YourInvestmentInfo NShares = new YourInvestmentInfo("NShares", 2, MfSSmithersKey.INSTANCE.m15524getPortfolioAssetsInstrumentYourInvestmentNOfSharedJxLJQgU());
    public static final YourInvestmentInfo AvgPricePerShares = new YourInvestmentInfo("AvgPricePerShares", 3, MfSSmithersKey.INSTANCE.m15518xd3246ec1());
    public static final YourInvestmentInfo FxRate = new YourInvestmentInfo("FxRate", 4, MfSSmithersKey.INSTANCE.m15517getPortfolioAssetsInstrumentYourInvestmentAvgFxRateJxLJQgU());

    private static final /* synthetic */ YourInvestmentInfo[] $values() {
        return new YourInvestmentInfo[]{InvestmentValue, InvestmentGainLoss, NShares, AvgPricePerShares, FxRate};
    }

    public static EnumEntries<YourInvestmentInfo> getEntries() {
        return $ENTRIES;
    }

    public static YourInvestmentInfo valueOf(String str) {
        return (YourInvestmentInfo) Enum.valueOf(YourInvestmentInfo.class, str);
    }

    public static YourInvestmentInfo[] values() {
        return (YourInvestmentInfo[]) $VALUES.clone();
    }

    private YourInvestmentInfo(String str, int i, String str2) {
        this.title = str2;
    }

    /* renamed from: getTitle-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitle() {
        return this.title;
    }

    static {
        YourInvestmentInfo[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
