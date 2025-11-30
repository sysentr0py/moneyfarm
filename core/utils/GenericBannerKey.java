package com.moneyfarm.core.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GenericBannerKey.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\nj\u0002\b\u0006j\u0002\b\u0007¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/core/utils/GenericBannerKey;", "", "_key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "PortfolioPromo", "PortfolioRecurringBanner", "key", "getKey", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GenericBannerKey {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GenericBannerKey[] $VALUES;
    public static final GenericBannerKey PortfolioPromo = new GenericBannerKey("PortfolioPromo", 0, "PORTFOLIO_PROMO");
    public static final GenericBannerKey PortfolioRecurringBanner = new GenericBannerKey("PortfolioRecurringBanner", 1, "PORTFOLIO_RECURRING_BANNER");
    private final String _key;

    private static final /* synthetic */ GenericBannerKey[] $values() {
        return new GenericBannerKey[]{PortfolioPromo, PortfolioRecurringBanner};
    }

    public static EnumEntries<GenericBannerKey> getEntries() {
        return $ENTRIES;
    }

    public static GenericBannerKey valueOf(String str) {
        return (GenericBannerKey) Enum.valueOf(GenericBannerKey.class, str);
    }

    public static GenericBannerKey[] values() {
        return (GenericBannerKey[]) $VALUES.clone();
    }

    private GenericBannerKey(String str, int i, String str2) {
        this._key = str2;
    }

    static {
        GenericBannerKey[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final String getKey() {
        return "SH_GENERIC_BANNER_DISMISSED_" + this._key;
    }
}
