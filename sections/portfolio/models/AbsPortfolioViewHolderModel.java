package com.moneyfarm.sections.portfolio.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.viewholder.AbsViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsPortfolioViewHolderModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001:\u0001\u0017BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "Lcom/moneyfarm/ui/viewholder/AbsViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "itemWeight", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel$Weight;", "viewHolderId", "", "portfolioDetailCardType", "Lcom/moneyfarm/sections/portfolio/models/PortfolioDetailCardType;", "headerTitle", "footerActionLabel", "footerActionCallback", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel$Weight;Ljava/lang/String;Lcom/moneyfarm/sections/portfolio/models/PortfolioDetailCardType;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getPortfolioDetailCardType", "()Lcom/moneyfarm/sections/portfolio/models/PortfolioDetailCardType;", "getHeaderTitle", "()Ljava/lang/String;", "getFooterActionLabel", "getFooterActionCallback", "()Landroid/view/View$OnClickListener;", "Weight", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsPortfolioViewHolderModel extends AbsViewHolderModel {
    public static final int $stable = 8;
    private final View.OnClickListener footerActionCallback;
    private final String footerActionLabel;
    private final String headerTitle;
    private final PortfolioDetailCardType portfolioDetailCardType;

    public /* synthetic */ AbsPortfolioViewHolderModel(ViewHolderState viewHolderState, Weight weight, String str, PortfolioDetailCardType portfolioDetailCardType, String str2, String str3, View.OnClickListener onClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, weight, str, portfolioDetailCardType, str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : onClickListener);
    }

    public final PortfolioDetailCardType getPortfolioDetailCardType() {
        return this.portfolioDetailCardType;
    }

    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    public final String getFooterActionLabel() {
        return this.footerActionLabel;
    }

    public final View.OnClickListener getFooterActionCallback() {
        return this.footerActionCallback;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AbsPortfolioViewHolderModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel$Weight;", "", "<init>", "(Ljava/lang/String;I)V", "PromoBanner", "Notification", "Chart", "KeyPillars", "XOCuratedCollections", "RecurringPlanBanner", "SippTransfers", "Cash", "TaxAllowance", "Activities", "StatusCard", "EsgScore", "ThemesAdd", "AssetAllocation", "Composition", "Holdings", "RecurringOrders", "PendingOrders", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Weight {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Weight[] $VALUES;
        public static final Weight PromoBanner = new Weight("PromoBanner", 0);
        public static final Weight Notification = new Weight("Notification", 1);
        public static final Weight Chart = new Weight("Chart", 2);
        public static final Weight KeyPillars = new Weight("KeyPillars", 3);
        public static final Weight XOCuratedCollections = new Weight("XOCuratedCollections", 4);
        public static final Weight RecurringPlanBanner = new Weight("RecurringPlanBanner", 5);
        public static final Weight SippTransfers = new Weight("SippTransfers", 6);
        public static final Weight Cash = new Weight("Cash", 7);
        public static final Weight TaxAllowance = new Weight("TaxAllowance", 8);
        public static final Weight Activities = new Weight("Activities", 9);
        public static final Weight StatusCard = new Weight("StatusCard", 10);
        public static final Weight EsgScore = new Weight("EsgScore", 11);
        public static final Weight ThemesAdd = new Weight("ThemesAdd", 12);
        public static final Weight AssetAllocation = new Weight("AssetAllocation", 13);
        public static final Weight Composition = new Weight("Composition", 14);
        public static final Weight Holdings = new Weight("Holdings", 15);
        public static final Weight RecurringOrders = new Weight("RecurringOrders", 16);
        public static final Weight PendingOrders = new Weight("PendingOrders", 17);

        private static final /* synthetic */ Weight[] $values() {
            return new Weight[]{PromoBanner, Notification, Chart, KeyPillars, XOCuratedCollections, RecurringPlanBanner, SippTransfers, Cash, TaxAllowance, Activities, StatusCard, EsgScore, ThemesAdd, AssetAllocation, Composition, Holdings, RecurringOrders, PendingOrders};
        }

        public static EnumEntries<Weight> getEntries() {
            return $ENTRIES;
        }

        public static Weight valueOf(String str) {
            return (Weight) Enum.valueOf(Weight.class, str);
        }

        public static Weight[] values() {
            return (Weight[]) $VALUES.clone();
        }

        private Weight(String str, int i) {
        }

        static {
            Weight[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsPortfolioViewHolderModel(ViewHolderState state, Weight itemWeight, String viewHolderId, PortfolioDetailCardType portfolioDetailCardType, String str, String str2, View.OnClickListener onClickListener) {
        super(state, itemWeight.ordinal(), viewHolderId);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(itemWeight, "itemWeight");
        Intrinsics.checkNotNullParameter(viewHolderId, "viewHolderId");
        Intrinsics.checkNotNullParameter(portfolioDetailCardType, "portfolioDetailCardType");
        this.portfolioDetailCardType = portfolioDetailCardType;
        this.headerTitle = str;
        this.footerActionLabel = str2;
        this.footerActionCallback = onClickListener;
    }
}
