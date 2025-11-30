package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SectionInstrumentDetail.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/StockOverviewInfo;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "MarketOpen", "OneYearChange", "DailyLow", "DailyHight", "DividendYield", "Beta", "PERatio", "Exchange", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class StockOverviewInfo {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockOverviewInfo[] $VALUES;
    private final String title;
    public static final StockOverviewInfo MarketOpen = new StockOverviewInfo("MarketOpen", 0, MfSSmithersKey.INSTANCE.m15125getPortfolioAssetsInstrumentDetailsMarketOpenPriceJxLJQgU());
    public static final StockOverviewInfo OneYearChange = new StockOverviewInfo("OneYearChange", 1, MfSSmithersKey.INSTANCE.m15128getPortfolioAssetsInstrumentDetailsOneYearChangeJxLJQgU());
    public static final StockOverviewInfo DailyLow = new StockOverviewInfo("DailyLow", 2, MfSSmithersKey.INSTANCE.m15121getPortfolioAssetsInstrumentDetailsDailyLowJxLJQgU());
    public static final StockOverviewInfo DailyHight = new StockOverviewInfo("DailyHight", 3, MfSSmithersKey.INSTANCE.m15120getPortfolioAssetsInstrumentDetailsDailyHighJxLJQgU());
    public static final StockOverviewInfo DividendYield = new StockOverviewInfo("DividendYield", 4, MfSSmithersKey.INSTANCE.m15122getPortfolioAssetsInstrumentDetailsDividendYieldJxLJQgU());
    public static final StockOverviewInfo Beta = new StockOverviewInfo("Beta", 5, MfSSmithersKey.INSTANCE.m15118getPortfolioAssetsInstrumentDetailsBetaJxLJQgU());
    public static final StockOverviewInfo PERatio = new StockOverviewInfo("PERatio", 6, MfSSmithersKey.INSTANCE.m15129getPortfolioAssetsInstrumentDetailsPeRatioJxLJQgU());
    public static final StockOverviewInfo Exchange = new StockOverviewInfo("Exchange", 7, MfSSmithersKey.INSTANCE.m15123getPortfolioAssetsInstrumentDetailsExchangeJxLJQgU());

    private static final /* synthetic */ StockOverviewInfo[] $values() {
        return new StockOverviewInfo[]{MarketOpen, OneYearChange, DailyLow, DailyHight, DividendYield, Beta, PERatio, Exchange};
    }

    public static EnumEntries<StockOverviewInfo> getEntries() {
        return $ENTRIES;
    }

    public static StockOverviewInfo valueOf(String str) {
        return (StockOverviewInfo) Enum.valueOf(StockOverviewInfo.class, str);
    }

    public static StockOverviewInfo[] values() {
        return (StockOverviewInfo[]) $VALUES.clone();
    }

    private StockOverviewInfo(String str, int i, String str2) {
        this.title = str2;
    }

    /* renamed from: getTitle-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitle() {
        return this.title;
    }

    static {
        StockOverviewInfo[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
