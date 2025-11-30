package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SectionInstrumentDetail.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/MutualFundsStatsInfo;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "IncomePreferences", "FundSize", "Risk", "Issuer", "IssuerCountry", "OngoingCharge", "Currency", "Type", "ProductType", "Sector", "Geography", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MutualFundsStatsInfo {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MutualFundsStatsInfo[] $VALUES;
    private final String title;
    public static final MutualFundsStatsInfo IncomePreferences = new MutualFundsStatsInfo("IncomePreferences", 0, MfSSmithersKey.INSTANCE.m15220getPortfolioAssetsInstrumentIncomePreferenceJxLJQgU());
    public static final MutualFundsStatsInfo FundSize = new MutualFundsStatsInfo("FundSize", 1, MfSSmithersKey.INSTANCE.m15212getPortfolioAssetsInstrumentFundSizeJxLJQgU());
    public static final MutualFundsStatsInfo Risk = new MutualFundsStatsInfo("Risk", 2, MfSSmithersKey.INSTANCE.m15256getPortfolioAssetsInstrumentRiskJxLJQgU());
    public static final MutualFundsStatsInfo Issuer = new MutualFundsStatsInfo("Issuer", 3, MfSSmithersKey.INSTANCE.m15224getPortfolioAssetsInstrumentIssuerJxLJQgU());
    public static final MutualFundsStatsInfo IssuerCountry = new MutualFundsStatsInfo("IssuerCountry", 4, MfSSmithersKey.INSTANCE.m15225getPortfolioAssetsInstrumentIssuerCountryJxLJQgU());
    public static final MutualFundsStatsInfo OngoingCharge = new MutualFundsStatsInfo("OngoingCharge", 5, MfSSmithersKey.INSTANCE.m15228getPortfolioAssetsInstrumentOngoingChargeJxLJQgU());
    public static final MutualFundsStatsInfo Currency = new MutualFundsStatsInfo("Currency", 6, MfSSmithersKey.INSTANCE.m15119getPortfolioAssetsInstrumentDetailsCurrencyJxLJQgU());
    public static final MutualFundsStatsInfo Type = new MutualFundsStatsInfo("Type", 7, MfSSmithersKey.INSTANCE.m15514getPortfolioAssetsInstrumentTypeJxLJQgU());
    public static final MutualFundsStatsInfo ProductType = new MutualFundsStatsInfo("ProductType", 8, MfSSmithersKey.INSTANCE.m15248getPortfolioAssetsInstrumentProductTypeJxLJQgU());
    public static final MutualFundsStatsInfo Sector = new MutualFundsStatsInfo("Sector", 9, MfSSmithersKey.INSTANCE.m15266getPortfolioAssetsInstrumentSectorJxLJQgU());
    public static final MutualFundsStatsInfo Geography = new MutualFundsStatsInfo("Geography", 10, MfSSmithersKey.INSTANCE.m15215getPortfolioAssetsInstrumentGeographyJxLJQgU());

    private static final /* synthetic */ MutualFundsStatsInfo[] $values() {
        return new MutualFundsStatsInfo[]{IncomePreferences, FundSize, Risk, Issuer, IssuerCountry, OngoingCharge, Currency, Type, ProductType, Sector, Geography};
    }

    public static EnumEntries<MutualFundsStatsInfo> getEntries() {
        return $ENTRIES;
    }

    public static MutualFundsStatsInfo valueOf(String str) {
        return (MutualFundsStatsInfo) Enum.valueOf(MutualFundsStatsInfo.class, str);
    }

    public static MutualFundsStatsInfo[] values() {
        return (MutualFundsStatsInfo[]) $VALUES.clone();
    }

    private MutualFundsStatsInfo(String str, int i, String str2) {
        this.title = str2;
    }

    /* renamed from: getTitle-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitle() {
        return this.title;
    }

    static {
        MutualFundsStatsInfo[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
