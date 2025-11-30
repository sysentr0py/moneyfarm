package com.moneyfarm.sections.disinvestment.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Reason.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/disinvestment/models/Reason;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "CHANGE_PORTFOLIO", "GOAL_ACHIEVED", "HOLD_CASH_IN_PORTFOLIO", "MARKET_CONDITIONS", "MOVE_TO_ANOTHER_MANAGER", "NOT_VALUE_FOR_MONEY", "PERFORMANCE", "PROPERTY_OR_LARGE_EXPENSE", "shouldShowLiquidityPlusCta", "", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "shouldShowSecondaryCta", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class Reason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Reason[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String key;
    public static final Reason CHANGE_PORTFOLIO = new Reason("CHANGE_PORTFOLIO", 0, "disinvestment_answer_change_mfm_portfolio");
    public static final Reason GOAL_ACHIEVED = new Reason("GOAL_ACHIEVED", 1, "disinvestment_answer_achieved_goal");
    public static final Reason HOLD_CASH_IN_PORTFOLIO = new Reason("HOLD_CASH_IN_PORTFOLIO", 2, "disinvestment_answer_hold_cash_in_portfolio");
    public static final Reason MARKET_CONDITIONS = new Reason("MARKET_CONDITIONS", 3, "disinvestment_answer_market_conditions");
    public static final Reason MOVE_TO_ANOTHER_MANAGER = new Reason("MOVE_TO_ANOTHER_MANAGER", 4, "disinvestment_answer_move_another_manager");
    public static final Reason NOT_VALUE_FOR_MONEY = new Reason("NOT_VALUE_FOR_MONEY", 5, "disinvestment_answer_not_value_for_money");
    public static final Reason PERFORMANCE = new Reason("PERFORMANCE", 6, "disinvestment_answer_performance");
    public static final Reason PROPERTY_OR_LARGE_EXPENSE = new Reason("PROPERTY_OR_LARGE_EXPENSE", 7, "disinvestment_answer_property_or_large_expense");

    private static final /* synthetic */ Reason[] $values() {
        return new Reason[]{CHANGE_PORTFOLIO, GOAL_ACHIEVED, HOLD_CASH_IN_PORTFOLIO, MARKET_CONDITIONS, MOVE_TO_ANOTHER_MANAGER, NOT_VALUE_FOR_MONEY, PERFORMANCE, PROPERTY_OR_LARGE_EXPENSE};
    }

    public static EnumEntries<Reason> getEntries() {
        return $ENTRIES;
    }

    public static Reason valueOf(String str) {
        return (Reason) Enum.valueOf(Reason.class, str);
    }

    public static Reason[] values() {
        return (Reason[]) $VALUES.clone();
    }

    private Reason(String str, int i, String str2) {
        this.key = str2;
    }

    public final String getKey() {
        return this.key;
    }

    static {
        Reason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    public final boolean shouldShowLiquidityPlusCta(PlatformEntity platform, InvestmentStyleEntity investmentStyle) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Reason reason = CHANGE_PORTFOLIO;
        if (platform != PlatformEntity.IT) {
            reason = null;
        }
        return SetsKt.setOfNotNull((Object[]) new Reason[]{reason, HOLD_CASH_IN_PORTFOLIO, MARKET_CONDITIONS, PROPERTY_OR_LARGE_EXPENSE}).contains(this) && investmentStyle != InvestmentStyleEntity.Cash;
    }

    public final boolean shouldShowSecondaryCta(PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Reason reason = CHANGE_PORTFOLIO;
        if (platform != PlatformEntity.IT) {
            reason = null;
        }
        return SetsKt.setOfNotNull((Object[]) new Reason[]{reason, HOLD_CASH_IN_PORTFOLIO, MARKET_CONDITIONS, PERFORMANCE, PROPERTY_OR_LARGE_EXPENSE}).contains(this);
    }

    /* compiled from: Reason.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/disinvestment/models/Reason$Companion;", "", "<init>", "()V", "sorted", "", "Lcom/moneyfarm/sections/disinvestment/models/Reason;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: Reason.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PlatformEntity.values().length];
                try {
                    iArr[PlatformEntity.GB.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PlatformEntity.IT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<Reason> sorted(PlatformEntity platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i == 1 || i == 2) {
                return SetsKt.setOf((Object[]) new Reason[]{Reason.MARKET_CONDITIONS, Reason.PROPERTY_OR_LARGE_EXPENSE, Reason.HOLD_CASH_IN_PORTFOLIO, Reason.GOAL_ACHIEVED, Reason.NOT_VALUE_FOR_MONEY, Reason.PERFORMANCE, Reason.MOVE_TO_ANOTHER_MANAGER, Reason.CHANGE_PORTFOLIO});
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
