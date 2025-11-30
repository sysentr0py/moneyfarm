package com.moneyfarm.sections.portfolioanalytics.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioAnalyticsChipsUiState.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0004\u0012\u0013\u0014\u0015B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState;", "", "chips", "", "Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState$ChipUiState;", "<init>", "(Ljava/util/List;)V", "getChips", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "ChipUiState", "Action", "PreviousSelected", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PortfolioAnalyticsChipsUiState {
    private final List<ChipUiState> chips;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PortfolioAnalyticsChipsUiState copy$default(PortfolioAnalyticsChipsUiState portfolioAnalyticsChipsUiState, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = portfolioAnalyticsChipsUiState.chips;
        }
        return portfolioAnalyticsChipsUiState.copy(list);
    }

    public final List<ChipUiState> component1() {
        return this.chips;
    }

    public final PortfolioAnalyticsChipsUiState copy(List<ChipUiState> chips) {
        Intrinsics.checkNotNullParameter(chips, "chips");
        return new PortfolioAnalyticsChipsUiState(chips);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PortfolioAnalyticsChipsUiState) && Intrinsics.areEqual(this.chips, ((PortfolioAnalyticsChipsUiState) other).chips);
    }

    public int hashCode() {
        return this.chips.hashCode();
    }

    public String toString() {
        return "PortfolioAnalyticsChipsUiState(chips=" + this.chips + ")";
    }

    /* compiled from: PortfolioAnalyticsChipsUiState.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState$ChipUiState;", "", "label", "", "selected", "", "previousSelected", "Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState$PreviousSelected;", FirebaseAnalytics.Param.DESTINATION, "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute;", "actions", "", "Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState$Action;", "<init>", "(Ljava/lang/String;ZLcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState$PreviousSelected;Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute;Ljava/util/List;)V", "getLabel", "()Ljava/lang/String;", "getSelected", "()Z", "getPreviousSelected", "()Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState$PreviousSelected;", "getDestination", "()Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute;", "getActions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ChipUiState {
        public static final int $stable = 8;
        private final List<Action> actions;
        private final PortfolioAnalyticsRoute destination;
        private final String label;
        private final PreviousSelected previousSelected;
        private final boolean selected;

        public static /* synthetic */ ChipUiState copy$default(ChipUiState chipUiState, String str, boolean z, PreviousSelected previousSelected, PortfolioAnalyticsRoute portfolioAnalyticsRoute, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chipUiState.label;
            }
            if ((i & 2) != 0) {
                z = chipUiState.selected;
            }
            if ((i & 4) != 0) {
                previousSelected = chipUiState.previousSelected;
            }
            if ((i & 8) != 0) {
                portfolioAnalyticsRoute = chipUiState.destination;
            }
            if ((i & 16) != 0) {
                list = chipUiState.actions;
            }
            List list2 = list;
            PreviousSelected previousSelected2 = previousSelected;
            return chipUiState.copy(str, z, previousSelected2, portfolioAnalyticsRoute, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        /* renamed from: component3, reason: from getter */
        public final PreviousSelected getPreviousSelected() {
            return this.previousSelected;
        }

        /* renamed from: component4, reason: from getter */
        public final PortfolioAnalyticsRoute getDestination() {
            return this.destination;
        }

        public final List<Action> component5() {
            return this.actions;
        }

        public final ChipUiState copy(String label, boolean selected, PreviousSelected previousSelected, PortfolioAnalyticsRoute destination, List<? extends Action> actions) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(actions, "actions");
            return new ChipUiState(label, selected, previousSelected, destination, actions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChipUiState)) {
                return false;
            }
            ChipUiState chipUiState = (ChipUiState) other;
            return Intrinsics.areEqual(this.label, chipUiState.label) && this.selected == chipUiState.selected && this.previousSelected == chipUiState.previousSelected && Intrinsics.areEqual(this.destination, chipUiState.destination) && Intrinsics.areEqual(this.actions, chipUiState.actions);
        }

        public int hashCode() {
            int hashCode = ((this.label.hashCode() * 31) + Boolean.hashCode(this.selected)) * 31;
            PreviousSelected previousSelected = this.previousSelected;
            return ((((hashCode + (previousSelected == null ? 0 : previousSelected.hashCode())) * 31) + this.destination.hashCode()) * 31) + this.actions.hashCode();
        }

        public String toString() {
            return "ChipUiState(label=" + this.label + ", selected=" + this.selected + ", previousSelected=" + this.previousSelected + ", destination=" + this.destination + ", actions=" + this.actions + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ChipUiState(String label, boolean z, PreviousSelected previousSelected, PortfolioAnalyticsRoute destination, List<? extends Action> actions) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(actions, "actions");
            this.label = label;
            this.selected = z;
            this.previousSelected = previousSelected;
            this.destination = destination;
            this.actions = actions;
        }

        public final List<Action> getActions() {
            return this.actions;
        }

        public final PortfolioAnalyticsRoute getDestination() {
            return this.destination;
        }

        public final String getLabel() {
            return this.label;
        }

        public final PreviousSelected getPreviousSelected() {
            return this.previousSelected;
        }

        public final boolean getSelected() {
            return this.selected;
        }
    }

    public PortfolioAnalyticsChipsUiState(List<ChipUiState> chips) {
        Intrinsics.checkNotNullParameter(chips, "chips");
        this.chips = chips;
    }

    public final List<ChipUiState> getChips() {
        return this.chips;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioAnalyticsChipsUiState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState$Action;", "", "<init>", "(Ljava/lang/String;I)V", "PortfolioInsightFilters", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Action {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Action[] $VALUES;
        public static final Action PortfolioInsightFilters = new Action("PortfolioInsightFilters", 0);

        private static final /* synthetic */ Action[] $values() {
            return new Action[]{PortfolioInsightFilters};
        }

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }

        static {
            Action[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Action(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioAnalyticsChipsUiState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState$PreviousSelected;", "", "<init>", "(Ljava/lang/String;I)V", "Left", "Right", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class PreviousSelected {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PreviousSelected[] $VALUES;
        public static final PreviousSelected Left = new PreviousSelected("Left", 0);
        public static final PreviousSelected Right = new PreviousSelected("Right", 1);

        private static final /* synthetic */ PreviousSelected[] $values() {
            return new PreviousSelected[]{Left, Right};
        }

        public static EnumEntries<PreviousSelected> getEntries() {
            return $ENTRIES;
        }

        public static PreviousSelected valueOf(String str) {
            return (PreviousSelected) Enum.valueOf(PreviousSelected.class, str);
        }

        public static PreviousSelected[] values() {
            return (PreviousSelected[]) $VALUES.clone();
        }

        static {
            PreviousSelected[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PreviousSelected(String str, int i) {
        }
    }

    /* compiled from: PortfolioAnalyticsChipsUiState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState$Companion;", "", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
