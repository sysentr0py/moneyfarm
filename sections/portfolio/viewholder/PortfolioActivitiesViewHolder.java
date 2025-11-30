package com.moneyfarm.sections.portfolio.viewholder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.billing.BillingActivity;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsActivity;
import com.moneyfarm.sections.activities.models.ActivityData;
import com.moneyfarm.sections.activities.models.CTA;
import com.moneyfarm.sections.activities.models.Entry;
import com.moneyfarm.sections.activities.trade.TradeDetailActivity;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioActivitiesViewHolderModel;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailedCardSlice;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioActivitiesViewHolder.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioActivitiesViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "activitiesContainer", "Landroid/widget/LinearLayout;", "parent", "Landroid/view/ViewGroup;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Landroid/widget/LinearLayout;Landroid/view/ViewGroup;Lcom/moneyfarm/ds/delegators/AppRouter;)V", "getParent", "()Landroid/view/ViewGroup;", "setItem", "", "item", "Lcom/moneyfarm/sections/portfolio/models/PortfolioActivitiesViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioActivitiesViewHolder extends AbsPortfolioViewHolder {
    private final LinearLayout activitiesContainer;
    private final AppRouter appRouter;
    private final ViewGroup parent;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioActivitiesViewHolder(LinearLayout activitiesContainer, ViewGroup parent, AppRouter appRouter) {
        super(activitiesContainer, parent);
        Intrinsics.checkNotNullParameter(activitiesContainer, "activitiesContainer");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        this.activitiesContainer = activitiesContainer;
        this.parent = parent;
        this.appRouter = appRouter;
    }

    public final ViewGroup getParent() {
        return this.parent;
    }

    /* compiled from: PortfolioActivitiesViewHolder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioActivitiesViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioActivitiesViewHolder;", "parent", "Landroid/view/ViewGroup;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioActivitiesViewHolder get(ViewGroup parent, AppRouter appRouter) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(appRouter, "appRouter");
            LinearLayout linearLayout = new LinearLayout(parent.getContext());
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return new PortfolioActivitiesViewHolder(linearLayout, parent, appRouter);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setItem(PortfolioActivitiesViewHolderModel item) {
        String str;
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2;
        String label;
        Intrinsics.checkNotNullParameter(item, "item");
        super.setItem((AbsPortfolioViewHolderModel) item);
        this.activitiesContainer.removeAllViews();
        int i = 0;
        for (Object obj : item.getActivities()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final Entry.EntriesGroup entriesGroup = (Entry.EntriesGroup) obj;
            LinearLayout linearLayout = this.activitiesContainer;
            ViewHolderCellSelectionDetailedCardSlice viewHolderCellSelectionDetailedCardSlice = new ViewHolderCellSelectionDetailedCardSlice(this.parent);
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(entriesGroup.getCategory().getEntryTitle(), new MfSParam[0]);
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            ActivityData activityData = (ActivityData) CollectionsKt.firstOrNull((List) entriesGroup.getActivities());
            String formatPrettyDate = mfStringUtils.formatPrettyDate(activityData != null ? activityData.getDate() : null);
            ViewHolderCellSelectionDetailedCardSlice.UniconsIconRounded uniconsIconRounded = new ViewHolderCellSelectionDetailedCardSlice.UniconsIconRounded(entriesGroup.getCategory().getIcon(), null, 2, null);
            String value = entriesGroup.getValue();
            int amountLabelColorRes = entriesGroup.getAmountLabelColorRes();
            CTA cta = entriesGroup.getCta();
            String smithers = (cta == null || (label = cta.getLabel()) == null) ? null : MfS.INSTANCE.smithers(label, new MfSParam[0]);
            if (entriesGroup instanceof Entry.EntriesGroup.CustodyFee) {
                onClickListener2 = new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioActivitiesViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PortfolioActivitiesViewHolder.setItem$lambda$5$lambda$4$lambda$1(view);
                    }
                };
            } else if (entriesGroup instanceof Entry.EntriesGroup.Trade) {
                onClickListener2 = new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioActivitiesViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PortfolioActivitiesViewHolder.setItem$lambda$5$lambda$4$lambda$2(Entry.EntriesGroup.this, view);
                    }
                };
            } else if (!(entriesGroup instanceof Entry.EntriesGroup.Withdrawal)) {
                str = value;
                onClickListener = null;
                ViewHolderCellSelectionDetailedCardSlice.setItem$default(viewHolderCellSelectionDetailedCardSlice, new ViewHolderCellSelectionDetailedCardSlice.EntryWithValue(m12700smithersCeaDx_A, formatPrettyDate, 0, null, false, str, null, Integer.valueOf(amountLabelColorRes), null, smithers, null, uniconsIconRounded, onClickListener, 1368, null), i != 0, i != CollectionsKt.getLastIndex(item.getActivities()), false, false, true, false, 80, null);
                linearLayout.addView(viewHolderCellSelectionDetailedCardSlice.itemView);
                i = i2;
            } else {
                onClickListener2 = new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioActivitiesViewHolder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PortfolioActivitiesViewHolder.setItem$lambda$5$lambda$4$lambda$3(PortfolioActivitiesViewHolder.this, view);
                    }
                };
            }
            onClickListener = onClickListener2;
            str = value;
            ViewHolderCellSelectionDetailedCardSlice.setItem$default(viewHolderCellSelectionDetailedCardSlice, new ViewHolderCellSelectionDetailedCardSlice.EntryWithValue(m12700smithersCeaDx_A, formatPrettyDate, 0, null, false, str, null, Integer.valueOf(amountLabelColorRes), null, smithers, null, uniconsIconRounded, onClickListener, 1368, null), i != 0, i != CollectionsKt.getLastIndex(item.getActivities()), false, false, true, false, 80, null);
            linearLayout.addView(viewHolderCellSelectionDetailedCardSlice.itemView);
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$5$lambda$4$lambda$1(View view) {
        BillingActivity.INSTANCE.launch(view.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$5$lambda$4$lambda$2(Entry.EntriesGroup entriesGroup, View view) {
        TradeDetailActivity.INSTANCE.launch(view.getContext(), entriesGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$5$lambda$4$lambda$3(PortfolioActivitiesViewHolder portfolioActivitiesViewHolder, View view) {
        AppRouter.navigateTo$default(portfolioActivitiesViewHolder.appRouter, view.getContext(), new AppRoute.RouteToFundingDetailsSection(FundingDetailsActivity.Section.Withdrawals), false, 4, null);
    }
}
