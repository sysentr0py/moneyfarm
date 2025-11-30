package com.moneyfarm.sections.dashboard.investments;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.databinding.EntryInvestmentsHeaderBinding;
import com.moneyfarm.databinding.EntryInvestmentsNotificationUpdateCardBinding;
import com.moneyfarm.sections.activities.viewholders.ViewHolderActivity;
import com.moneyfarm.sections.dashboard.investments.InvestmentsFragment;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.dashboard.shared.models.ActivityRow;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import com.moneyfarm.sections.dashboard.shared.models.EmptySectionRow;
import com.moneyfarm.sections.dashboard.shared.models.HeaderRow;
import com.moneyfarm.sections.dashboard.shared.models.NotificationRow;
import com.moneyfarm.sections.dashboard.shared.models.NotificationUpdateCardRow;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioPlaceholderRow;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioRow;
import com.moneyfarm.sections.dashboard.shared.models.RequiredActionsRow;
import com.moneyfarm.sections.dashboard.shared.models.ScrollableBannerComponent;
import com.moneyfarm.sections.dashboard.shared.models.SectionCtaRow;
import com.moneyfarm.sections.dashboard.shared.models.SectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.models.SubSectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.utils.DashboardViewHolderDiffUtil;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderActionCard;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderAlert;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderEmptySection;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderNotificationUpdateCard;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolio;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioApplication;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioPlaceholder;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderRequiredActions;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderScrollableBanners;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderSectionCta;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderSectionTitle;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderSubSectionTitle;
import com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragment;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.ui.common.ViewHolderNotification;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: InvestmentsFragment.kt */
@Metadata(d1 = {"\u0000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016J \u0010\u0014\u001a\u00020\u00122\u0016\u0010\u0015\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00180\u0017j\u0002`\u00190\u0016H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001a"}, d2 = {"com/moneyfarm/sections/dashboard/investments/InvestmentsFragment$initAdapter$1", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "getDataManager", "()Lcom/moneyfarm/core/Datamanager;", "dataManager$delegate", "Lkotlin/Lazy;", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "showCollapsedActions", "actions", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsCustomClickAction;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsQuickActionUIModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InvestmentsFragment$initAdapter$1 extends ListAdapter<AbsDashboardViewHolderModel, RecyclerView.ViewHolder> {
    final /* synthetic */ InvestmentsFragment $fragment;

    /* renamed from: dataManager$delegate, reason: from kotlin metadata */
    private final Lazy dataManager;
    final /* synthetic */ InvestmentsFragment this$0;

    /* compiled from: InvestmentsFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InvestmentsFragment.ViewHolderType.values().length];
            try {
                iArr[InvestmentsFragment.ViewHolderType.ActionCard.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.Activity.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.Alert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.EmptySection.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.Header.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.Notification.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.PersonalDetailsUpdate.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.Portfolio.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.PortfolioApplication.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.PortfolioPlaceholder.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.RequiredActions.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.ScrollableBanners.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.SectionTitle.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.SubSectionTitle.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[InvestmentsFragment.ViewHolderType.SectionCta.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InvestmentsFragment$initAdapter$1(InvestmentsFragment investmentsFragment, InvestmentsFragment investmentsFragment2, DashboardViewHolderDiffUtil dashboardViewHolderDiffUtil) {
        super(dashboardViewHolderDiffUtil);
        this.this$0 = investmentsFragment;
        this.$fragment = investmentsFragment2;
        final InvestmentsFragment investmentsFragment3 = investmentsFragment;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.dataManager = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Datamanager>() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$initAdapter$1$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.Datamanager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Datamanager invoke() {
                ComponentCallbacks componentCallbacks = investmentsFragment3;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Datamanager.class), qualifier, objArr);
            }
        });
    }

    private final Datamanager getDataManager() {
        return (Datamanager) this.dataManager.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        InvestmentsFragment.ViewHolderType viewHolderType;
        InvestmentsFragment.Companion companion = InvestmentsFragment.INSTANCE;
        AbsDashboardViewHolderModel item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        viewHolderType = companion.getViewHolderType(item);
        return viewHolderType.ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (WhenMappings.$EnumSwitchMapping$0[((InvestmentsFragment.ViewHolderType) InvestmentsFragment.ViewHolderType.getEntries().get(viewType)).ordinal()]) {
            case 1:
                return ViewHolderActionCard.INSTANCE.get(parent);
            case 2:
                return ViewHolderActivity.INSTANCE.get(parent, this.this$0.getAppRouter());
            case 3:
                return ViewHolderAlert.INSTANCE.get(parent);
            case 4:
                return ViewHolderEmptySection.INSTANCE.get(parent);
            case 5:
                EntryInvestmentsHeaderBinding inflate = EntryInvestmentsHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                return new ViewHolderHeader(inflate, new InvestmentsFragment$initAdapter$1$onCreateViewHolder$1(this.$fragment), new InvestmentsFragment$initAdapter$1$onCreateViewHolder$2(this));
            case 6:
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new ViewHolderNotification(context);
            case 7:
                EntryInvestmentsNotificationUpdateCardBinding inflate2 = EntryInvestmentsNotificationUpdateCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
                return new ViewHolderNotificationUpdateCard(inflate2);
            case 8:
                return ViewHolderPortfolio.INSTANCE.get(parent);
            case 9:
                return ViewHolderPortfolioApplication.INSTANCE.get(parent);
            case 10:
                return ViewHolderPortfolioPlaceholder.INSTANCE.get(parent);
            case 11:
                return ViewHolderRequiredActions.INSTANCE.get(parent);
            case 12:
                return ViewHolderScrollableBanners.INSTANCE.get(parent, getDataManager());
            case 13:
                return ViewHolderSectionTitle.INSTANCE.get(parent);
            case 14:
                return ViewHolderSubSectionTitle.INSTANCE.get(parent);
            case 15:
                return ViewHolderSectionCta.INSTANCE.get(parent);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ViewHolderActionCard) {
            AbsDashboardViewHolderModel item = getItem(position);
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ActionCardRow");
            ((ViewHolderActionCard) holder).bind((ActionCardRow) item);
            return;
        }
        if (holder instanceof ViewHolderActivity) {
            AbsDashboardViewHolderModel item2 = getItem(position);
            Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ActivityRow");
            ActivityRow activityRow = (ActivityRow) item2;
            ((ViewHolderActivity) holder).setItem(activityRow.getEntry(), activityRow.getFirstSlice(), activityRow.getLastSlice(), false);
            return;
        }
        if (holder instanceof ViewHolderAlert) {
            AbsDashboardViewHolderModel item3 = getItem(position);
            Intrinsics.checkNotNull(item3, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.AlertRow");
            ((ViewHolderAlert) holder).setItem((AlertRow) item3);
            return;
        }
        if (holder instanceof ViewHolderPortfolioApplication) {
            AbsDashboardViewHolderModel item4 = getItem(position);
            Intrinsics.checkNotNull(item4, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow");
            ((ViewHolderPortfolioApplication) holder).setItem((PortfolioApplicationRow) item4, new InvestmentsFragment$initAdapter$1$onBindViewHolder$2(this.$fragment.getMInvestmentsViewModel()));
            return;
        }
        if (holder instanceof ViewHolderPortfolio) {
            AbsDashboardViewHolderModel item5 = getItem(position);
            Intrinsics.checkNotNull(item5, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.PortfolioRow");
            ((ViewHolderPortfolio) holder).setItem((PortfolioRow) item5, this.$fragment.getMInvestmentsViewModel().getPrivateModeFlow().getValue().booleanValue(), new InvestmentsFragment$initAdapter$1$onBindViewHolder$3(this.$fragment.getMInvestmentsViewModel()));
            return;
        }
        if (holder instanceof ViewHolderPortfolioPlaceholder) {
            AbsDashboardViewHolderModel item6 = getItem(position);
            Intrinsics.checkNotNull(item6, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.PortfolioPlaceholderRow");
            ((ViewHolderPortfolioPlaceholder) holder).setItem((PortfolioPlaceholderRow) item6, new InvestmentsFragment$initAdapter$1$onBindViewHolder$4(this.$fragment.getMInvestmentsViewModel()));
            return;
        }
        if (holder instanceof ViewHolderRequiredActions) {
            AbsDashboardViewHolderModel item7 = getItem(position);
            Intrinsics.checkNotNull(item7, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.RequiredActionsRow");
            ((ViewHolderRequiredActions) holder).bind((RequiredActionsRow) item7);
            return;
        }
        if (holder instanceof ViewHolderHeader) {
            AbsDashboardViewHolderModel item8 = getItem(position);
            Intrinsics.checkNotNull(item8, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.HeaderRow");
            InvestmentsFragment investmentsFragment = this.$fragment;
            ((ViewHolderHeader) holder).setItem((HeaderRow) item8, investmentsFragment, investmentsFragment.getMInvestmentsViewModel().getPrivateModeFlow().getValue().booleanValue());
            return;
        }
        if (holder instanceof ViewHolderNotification) {
            AbsDashboardViewHolderModel item9 = getItem(position);
            Intrinsics.checkNotNull(item9, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.NotificationRow");
            ViewHolderNotification.setItem$default((ViewHolderNotification) holder, ((NotificationRow) item9).getNotification(), null, null, null, 14, null);
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.bottomMargin = 0;
            itemView.setLayoutParams(marginLayoutParams);
            return;
        }
        if (holder instanceof ViewHolderSectionTitle) {
            AbsDashboardViewHolderModel item10 = getItem(position);
            Intrinsics.checkNotNull(item10, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.SectionTitleRow");
            ((ViewHolderSectionTitle) holder).setItem((SectionTitleRow) item10);
            return;
        }
        if (holder instanceof ViewHolderSubSectionTitle) {
            AbsDashboardViewHolderModel item11 = getItem(position);
            Intrinsics.checkNotNull(item11, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.SubSectionTitleRow");
            ((ViewHolderSubSectionTitle) holder).setItem((SubSectionTitleRow) item11);
            return;
        }
        if (holder instanceof ViewHolderSectionCta) {
            AbsDashboardViewHolderModel item12 = getItem(position);
            Intrinsics.checkNotNull(item12, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.SectionCtaRow");
            ((ViewHolderSectionCta) holder).setItem((SectionCtaRow) item12);
            return;
        }
        if (holder instanceof ViewHolderEmptySection) {
            AbsDashboardViewHolderModel item13 = getItem(position);
            Intrinsics.checkNotNull(item13, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.EmptySectionRow");
            ((ViewHolderEmptySection) holder).setItem((EmptySectionRow) item13);
        } else if (holder instanceof ViewHolderScrollableBanners) {
            AbsDashboardViewHolderModel item14 = getItem(position);
            Intrinsics.checkNotNull(item14, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBannerComponent");
            ((ViewHolderScrollableBanners) holder).setItem(((ScrollableBannerComponent) item14).getScrollableBanners(), this.$fragment);
        } else if (holder instanceof ViewHolderNotificationUpdateCard) {
            AbsDashboardViewHolderModel item15 = getItem(position);
            Intrinsics.checkNotNull(item15, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.NotificationUpdateCardRow");
            ((ViewHolderNotificationUpdateCard) holder).setItem((NotificationUpdateCardRow) item15);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCollapsedActions(List<QuickActionUIModel<InvestmentsCustomClickAction>> actions) {
        String str;
        MoreQuickActionsSheetFragment newInstance = MoreQuickActionsSheetFragment.INSTANCE.newInstance(new ArrayList(actions));
        FragmentManager childFragmentManager = this.$fragment.getChildFragmentManager();
        str = InvestmentsFragment.MORE_QUICK_ACTIONS_FRAGMENT_TAG;
        newInstance.show(childFragmentManager, str);
    }
}
