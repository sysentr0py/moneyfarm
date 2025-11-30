package com.moneyfarm.sections.activities.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.moneyfarm.i18n.MfSSmithersKey;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Category.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0003\u001a\u00020\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/activities/models/FilterCategory;", "Ljava/io/Serializable;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "FeesAndChangers", Profile.DEFAULT_PROFILE_NAME, "CreditsAndBonuses", "DepositAndWithdrawal", "Dividends", "InvestmentAndDisinvestment", "Trade", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FilterCategory implements Serializable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FilterCategory[] $VALUES;
    private final String title;
    public static final FilterCategory FeesAndChangers = new FilterCategory("FeesAndChangers", 0, MfSSmithersKey.INSTANCE.m12863getActivityCategoryFilterFeesAndChangersJxLJQgU());
    public static final FilterCategory Default = new FilterCategory(Profile.DEFAULT_PROFILE_NAME, 1, MfSSmithersKey.INSTANCE.m12860getActivityCategoryFilterDefaultJxLJQgU());
    public static final FilterCategory CreditsAndBonuses = new FilterCategory("CreditsAndBonuses", 2, MfSSmithersKey.INSTANCE.m12859getActivityCategoryFilterCreditsAndBonusesJxLJQgU());
    public static final FilterCategory DepositAndWithdrawal = new FilterCategory("DepositAndWithdrawal", 3, MfSSmithersKey.INSTANCE.m12861getActivityCategoryFilterDepositAndWithdrawalJxLJQgU());
    public static final FilterCategory Dividends = new FilterCategory("Dividends", 4, MfSSmithersKey.INSTANCE.m12862getActivityCategoryFilterDividendsJxLJQgU());
    public static final FilterCategory InvestmentAndDisinvestment = new FilterCategory("InvestmentAndDisinvestment", 5, MfSSmithersKey.INSTANCE.m12864getActivityCategoryFilterInvestmentAndDisinvestmentJxLJQgU());
    public static final FilterCategory Trade = new FilterCategory("Trade", 6, MfSSmithersKey.INSTANCE.m12865getActivityCategoryFilterTradesJxLJQgU());

    private static final /* synthetic */ FilterCategory[] $values() {
        return new FilterCategory[]{FeesAndChangers, Default, CreditsAndBonuses, DepositAndWithdrawal, Dividends, InvestmentAndDisinvestment, Trade};
    }

    public static EnumEntries<FilterCategory> getEntries() {
        return $ENTRIES;
    }

    public static FilterCategory valueOf(String str) {
        return (FilterCategory) Enum.valueOf(FilterCategory.class, str);
    }

    public static FilterCategory[] values() {
        return (FilterCategory[]) $VALUES.clone();
    }

    private FilterCategory(String str, int i, String str2) {
        this.title = str2;
    }

    /* renamed from: getTitle-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitle() {
        return this.title;
    }

    static {
        FilterCategory[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
