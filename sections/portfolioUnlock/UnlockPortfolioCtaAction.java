package com.moneyfarm.sections.portfolioUnlock;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UnlockPortfolioCtaAction.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/portfolioUnlock/UnlockPortfolioCtaAction;", "", "<init>", "(Ljava/lang/String;I)V", "CLOSE", "GO_TO_RECOMMENDATION_REVIEW", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class UnlockPortfolioCtaAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UnlockPortfolioCtaAction[] $VALUES;
    public static final UnlockPortfolioCtaAction CLOSE = new UnlockPortfolioCtaAction("CLOSE", 0);
    public static final UnlockPortfolioCtaAction GO_TO_RECOMMENDATION_REVIEW = new UnlockPortfolioCtaAction("GO_TO_RECOMMENDATION_REVIEW", 1);

    private static final /* synthetic */ UnlockPortfolioCtaAction[] $values() {
        return new UnlockPortfolioCtaAction[]{CLOSE, GO_TO_RECOMMENDATION_REVIEW};
    }

    public static EnumEntries<UnlockPortfolioCtaAction> getEntries() {
        return $ENTRIES;
    }

    public static UnlockPortfolioCtaAction valueOf(String str) {
        return (UnlockPortfolioCtaAction) Enum.valueOf(UnlockPortfolioCtaAction.class, str);
    }

    public static UnlockPortfolioCtaAction[] values() {
        return (UnlockPortfolioCtaAction[]) $VALUES.clone();
    }

    private UnlockPortfolioCtaAction(String str, int i) {
    }

    static {
        UnlockPortfolioCtaAction[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
