package com.moneyfarm.sections.activities.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CTAType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/CTAType;", "", "<init>", "(Ljava/lang/String;I)V", "AddFunds", "CreatePortfolio", "OnBillingClick", "OnTradeClick", "OnWithdrawalClick", "OpenFilters", "ReloadOnError", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CTAType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CTAType[] $VALUES;
    public static final CTAType AddFunds = new CTAType("AddFunds", 0);
    public static final CTAType CreatePortfolio = new CTAType("CreatePortfolio", 1);
    public static final CTAType OnBillingClick = new CTAType("OnBillingClick", 2);
    public static final CTAType OnTradeClick = new CTAType("OnTradeClick", 3);
    public static final CTAType OnWithdrawalClick = new CTAType("OnWithdrawalClick", 4);
    public static final CTAType OpenFilters = new CTAType("OpenFilters", 5);
    public static final CTAType ReloadOnError = new CTAType("ReloadOnError", 6);

    private static final /* synthetic */ CTAType[] $values() {
        return new CTAType[]{AddFunds, CreatePortfolio, OnBillingClick, OnTradeClick, OnWithdrawalClick, OpenFilters, ReloadOnError};
    }

    public static EnumEntries<CTAType> getEntries() {
        return $ENTRIES;
    }

    public static CTAType valueOf(String str) {
        return (CTAType) Enum.valueOf(CTAType.class, str);
    }

    public static CTAType[] values() {
        return (CTAType[]) $VALUES.clone();
    }

    static {
        CTAType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CTAType(String str, int i) {
    }
}
