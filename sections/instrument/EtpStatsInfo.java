package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SectionInstrumentDetail.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/instrument/EtpStatsInfo;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "Issuer", "Domicile", "Ter", "AssetUnderManagement", "Currency", "AssetClassSpecification", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class EtpStatsInfo {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EtpStatsInfo[] $VALUES;
    private final String title;
    public static final EtpStatsInfo Issuer = new EtpStatsInfo("Issuer", 0, MfSSmithersKey.INSTANCE.m15224getPortfolioAssetsInstrumentIssuerJxLJQgU());
    public static final EtpStatsInfo Domicile = new EtpStatsInfo("Domicile", 1, MfSSmithersKey.INSTANCE.m15131getPortfolioAssetsInstrumentDomicileJxLJQgU());
    public static final EtpStatsInfo Ter = new EtpStatsInfo("Ter", 2, MfSSmithersKey.INSTANCE.m15270getPortfolioAssetsInstrumentTerJxLJQgU());
    public static final EtpStatsInfo AssetUnderManagement = new EtpStatsInfo("AssetUnderManagement", 3, MfSSmithersKey.INSTANCE.m14979getPortfolioAssetsInstrumentAumJxLJQgU());
    public static final EtpStatsInfo Currency = new EtpStatsInfo("Currency", 4, MfSSmithersKey.INSTANCE.m15119getPortfolioAssetsInstrumentDetailsCurrencyJxLJQgU());
    public static final EtpStatsInfo AssetClassSpecification = new EtpStatsInfo("AssetClassSpecification", 5, MfSSmithersKey.INSTANCE.m15117getPortfolioAssetsInstrumentDetailsAssetClassJxLJQgU());

    private static final /* synthetic */ EtpStatsInfo[] $values() {
        return new EtpStatsInfo[]{Issuer, Domicile, Ter, AssetUnderManagement, Currency, AssetClassSpecification};
    }

    public static EnumEntries<EtpStatsInfo> getEntries() {
        return $ENTRIES;
    }

    public static EtpStatsInfo valueOf(String str) {
        return (EtpStatsInfo) Enum.valueOf(EtpStatsInfo.class, str);
    }

    public static EtpStatsInfo[] values() {
        return (EtpStatsInfo[]) $VALUES.clone();
    }

    private EtpStatsInfo(String str, int i, String str2) {
        this.title = str2;
    }

    /* renamed from: getTitle-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitle() {
        return this.title;
    }

    static {
        EtpStatsInfo[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
