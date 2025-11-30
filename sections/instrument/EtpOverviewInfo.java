package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SectionInstrumentDetail.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/EtpOverviewInfo;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "MarketOpen", "OneYearChange", "DailyLow", "DailyHight", "Exchange", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class EtpOverviewInfo {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EtpOverviewInfo[] $VALUES;
    private final String title;
    public static final EtpOverviewInfo MarketOpen = new EtpOverviewInfo("MarketOpen", 0, MfSSmithersKey.INSTANCE.m15125getPortfolioAssetsInstrumentDetailsMarketOpenPriceJxLJQgU());
    public static final EtpOverviewInfo OneYearChange = new EtpOverviewInfo("OneYearChange", 1, MfSSmithersKey.INSTANCE.m15128getPortfolioAssetsInstrumentDetailsOneYearChangeJxLJQgU());
    public static final EtpOverviewInfo DailyLow = new EtpOverviewInfo("DailyLow", 2, MfSSmithersKey.INSTANCE.m15121getPortfolioAssetsInstrumentDetailsDailyLowJxLJQgU());
    public static final EtpOverviewInfo DailyHight = new EtpOverviewInfo("DailyHight", 3, MfSSmithersKey.INSTANCE.m15120getPortfolioAssetsInstrumentDetailsDailyHighJxLJQgU());
    public static final EtpOverviewInfo Exchange = new EtpOverviewInfo("Exchange", 4, MfSSmithersKey.INSTANCE.m15123getPortfolioAssetsInstrumentDetailsExchangeJxLJQgU());

    private static final /* synthetic */ EtpOverviewInfo[] $values() {
        return new EtpOverviewInfo[]{MarketOpen, OneYearChange, DailyLow, DailyHight, Exchange};
    }

    public static EnumEntries<EtpOverviewInfo> getEntries() {
        return $ENTRIES;
    }

    public static EtpOverviewInfo valueOf(String str) {
        return (EtpOverviewInfo) Enum.valueOf(EtpOverviewInfo.class, str);
    }

    public static EtpOverviewInfo[] values() {
        return (EtpOverviewInfo[]) $VALUES.clone();
    }

    private EtpOverviewInfo(String str, int i, String str2) {
        this.title = str2;
    }

    /* renamed from: getTitle-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitle() {
        return this.title;
    }

    static {
        EtpOverviewInfo[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
