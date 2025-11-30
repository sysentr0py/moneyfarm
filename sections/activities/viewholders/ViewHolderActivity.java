package com.moneyfarm.sections.activities.viewholders;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.billing.BillingActivity;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsActivity;
import com.moneyfarm.sections.activities.models.CTA;
import com.moneyfarm.sections.activities.models.CTAType;
import com.moneyfarm.sections.activities.models.Category;
import com.moneyfarm.sections.activities.models.Entry;
import com.moneyfarm.sections.activities.trade.TradeDetailActivity;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailedCardSlice;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderActivity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/activities/viewholders/ViewHolderActivity;", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice;", "parent", "Landroid/view/ViewGroup;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/ds/delegators/AppRouter;)V", "setItem", "", "entry", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "first", "", "last", "withIcon", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderActivity extends ViewHolderCellSelectionDetailedCardSlice {
    private final AppRouter appRouter;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ViewHolderActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CTAType.values().length];
            try {
                iArr[CTAType.OnBillingClick.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CTAType.OnTradeClick.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CTAType.OnWithdrawalClick.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderActivity(ViewGroup parent, AppRouter appRouter) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        this.appRouter = appRouter;
    }

    /* compiled from: ViewHolderActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/activities/viewholders/ViewHolderActivity$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/activities/viewholders/ViewHolderActivity;", "parent", "Landroid/view/ViewGroup;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderActivity get(ViewGroup parent, AppRouter appRouter) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(appRouter, "appRouter");
            return new ViewHolderActivity(parent, appRouter);
        }
    }

    public static /* synthetic */ void setItem$default(ViewHolderActivity viewHolderActivity, Entry.EntriesGroup entriesGroup, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 8) != 0) {
            z3 = true;
        }
        viewHolderActivity.setItem(entriesGroup, z, z2, z3);
    }

    public final void setItem(final Entry.EntriesGroup entry, boolean first, boolean last, boolean withIcon) {
        String label;
        Intrinsics.checkNotNullParameter(entry, "entry");
        ViewHolderActivity viewHolderActivity = this;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(entry.getCategory().getEntryTitle(), new MfSParam[0]);
        CharSequence subtitle = entry.getSubtitle();
        if (subtitle == null) {
        }
        CharSequence charSequence = subtitle;
        View.OnClickListener onClickListener = null;
        ViewHolderCellSelectionDetailedCardSlice.UniconsIconRounded uniconsIconRounded = withIcon ? new ViewHolderCellSelectionDetailedCardSlice.UniconsIconRounded(entry.getCategory().getIcon(), null, 2, null) : null;
        String value = entry.getValue();
        int i = entry.getCategory() == Category.Trade ? R.style.Footer1 : R.style.Body1;
        int amountLabelColorRes = entry.getAmountLabelColorRes();
        CTA cta = entry.getCta();
        String smithers = (cta == null || (label = cta.getLabel()) == null) ? null : MfS.INSTANCE.smithers(label, new MfSParam[0]);
        CTA cta2 = entry.getCta();
        CTAType ctaType = cta2 != null ? cta2.getCtaType() : null;
        int i2 = ctaType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[ctaType.ordinal()];
        if (i2 == 1) {
            onClickListener = new View.OnClickListener() { // from class: com.moneyfarm.sections.activities.viewholders.ViewHolderActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewHolderActivity.setItem$lambda$1(view);
                }
            };
        } else if (i2 == 2) {
            onClickListener = new View.OnClickListener() { // from class: com.moneyfarm.sections.activities.viewholders.ViewHolderActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewHolderActivity.setItem$lambda$2(Entry.EntriesGroup.this, view);
                }
            };
        } else if (i2 == 3) {
            onClickListener = new View.OnClickListener() { // from class: com.moneyfarm.sections.activities.viewholders.ViewHolderActivity$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewHolderActivity.setItem$lambda$3(ViewHolderActivity.this, view);
                }
            };
        }
        ViewHolderCellSelectionDetailedCardSlice.setItem$default(viewHolderActivity, new ViewHolderCellSelectionDetailedCardSlice.EntryWithValue(m12700smithersCeaDx_A, charSequence, 0, null, false, value, Integer.valueOf(i), Integer.valueOf(amountLabelColorRes), null, smithers, null, uniconsIconRounded, onClickListener, 1304, null), first, last, false, false, true, false, 80, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$1(View view) {
        BillingActivity.INSTANCE.launch(view.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$2(Entry.EntriesGroup entriesGroup, View view) {
        TradeDetailActivity.INSTANCE.launch(view.getContext(), entriesGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$3(ViewHolderActivity viewHolderActivity, View view) {
        AppRouter.navigateTo$default(viewHolderActivity.appRouter, view.getContext(), new AppRoute.RouteToFundingDetailsSection(FundingDetailsActivity.Section.Withdrawals), false, 4, null);
    }
}
