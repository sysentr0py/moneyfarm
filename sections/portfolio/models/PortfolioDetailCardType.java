package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PortfolioDetailCardType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioDetailCardType;", "", "<init>", "(Ljava/lang/String;I)V", "Cash", "PerformanceChart", "AssetAllocation", "Notification", "IsaAllowance", "JisaAllowance", "SippTransfers", "Activity", "PortfolioStatus", "EsgScore", "Holdings", "PendingOrder", "PromoBanner", "XOCuratedCollections", "KeyPillars", "RecurringOrders", "RecurringPlanBanner", "ThemesAdd", "Composition", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioDetailCardType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PortfolioDetailCardType[] $VALUES;
    public static final PortfolioDetailCardType Cash = new PortfolioDetailCardType("Cash", 0);
    public static final PortfolioDetailCardType PerformanceChart = new PortfolioDetailCardType("PerformanceChart", 1);
    public static final PortfolioDetailCardType AssetAllocation = new PortfolioDetailCardType("AssetAllocation", 2);
    public static final PortfolioDetailCardType Notification = new PortfolioDetailCardType("Notification", 3);
    public static final PortfolioDetailCardType IsaAllowance = new PortfolioDetailCardType("IsaAllowance", 4);
    public static final PortfolioDetailCardType JisaAllowance = new PortfolioDetailCardType("JisaAllowance", 5);
    public static final PortfolioDetailCardType SippTransfers = new PortfolioDetailCardType("SippTransfers", 6);
    public static final PortfolioDetailCardType Activity = new PortfolioDetailCardType("Activity", 7);
    public static final PortfolioDetailCardType PortfolioStatus = new PortfolioDetailCardType("PortfolioStatus", 8);
    public static final PortfolioDetailCardType EsgScore = new PortfolioDetailCardType("EsgScore", 9);
    public static final PortfolioDetailCardType Holdings = new PortfolioDetailCardType("Holdings", 10);
    public static final PortfolioDetailCardType PendingOrder = new PortfolioDetailCardType("PendingOrder", 11);
    public static final PortfolioDetailCardType PromoBanner = new PortfolioDetailCardType("PromoBanner", 12);
    public static final PortfolioDetailCardType XOCuratedCollections = new PortfolioDetailCardType("XOCuratedCollections", 13);
    public static final PortfolioDetailCardType KeyPillars = new PortfolioDetailCardType("KeyPillars", 14);
    public static final PortfolioDetailCardType RecurringOrders = new PortfolioDetailCardType("RecurringOrders", 15);
    public static final PortfolioDetailCardType RecurringPlanBanner = new PortfolioDetailCardType("RecurringPlanBanner", 16);
    public static final PortfolioDetailCardType ThemesAdd = new PortfolioDetailCardType("ThemesAdd", 17);
    public static final PortfolioDetailCardType Composition = new PortfolioDetailCardType("Composition", 18);

    private static final /* synthetic */ PortfolioDetailCardType[] $values() {
        return new PortfolioDetailCardType[]{Cash, PerformanceChart, AssetAllocation, Notification, IsaAllowance, JisaAllowance, SippTransfers, Activity, PortfolioStatus, EsgScore, Holdings, PendingOrder, PromoBanner, XOCuratedCollections, KeyPillars, RecurringOrders, RecurringPlanBanner, ThemesAdd, Composition};
    }

    public static EnumEntries<PortfolioDetailCardType> getEntries() {
        return $ENTRIES;
    }

    public static PortfolioDetailCardType valueOf(String str) {
        return (PortfolioDetailCardType) Enum.valueOf(PortfolioDetailCardType.class, str);
    }

    public static PortfolioDetailCardType[] values() {
        return (PortfolioDetailCardType[]) $VALUES.clone();
    }

    private PortfolioDetailCardType(String str, int i) {
    }

    static {
        PortfolioDetailCardType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
