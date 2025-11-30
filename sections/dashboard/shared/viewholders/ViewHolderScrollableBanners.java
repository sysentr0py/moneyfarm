package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.databinding.UiComponentScrollableBannerBinding;
import com.moneyfarm.databinding.UiComponentScrollableContentHorizontalBinding;
import com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner;
import com.moneyfarm.sections.dashboard.shared.utils.BannerCarouselSnapHelper;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderScrollableBanners.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderScrollableBanners;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/UiComponentScrollableContentHorizontalBinding;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Lcom/moneyfarm/databinding/UiComponentScrollableContentHorizontalBinding;Lcom/moneyfarm/core/Datamanager;)V", "setItem", "", "scrollableBanners", "", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", Request.JsonKeys.FRAGMENT, "Lcom/moneyfarm/MfAbsFragment;", "Companion", "BannersAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderScrollableBanners extends RecyclerView.ViewHolder {
    private final UiComponentScrollableContentHorizontalBinding binding;
    private final Datamanager datamanager;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderScrollableBanners(UiComponentScrollableContentHorizontalBinding binding, Datamanager datamanager) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.binding = binding;
        this.datamanager = datamanager;
        new BannerCarouselSnapHelper().attachToRecyclerView(binding.recyclerViewScrollableContent);
    }

    /* compiled from: ViewHolderScrollableBanners.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderScrollableBanners$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderScrollableBanners;", "viewGroup", "Landroid/view/ViewGroup;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderScrollableBanners get(ViewGroup viewGroup, Datamanager datamanager) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            Intrinsics.checkNotNullParameter(datamanager, "datamanager");
            UiComponentScrollableContentHorizontalBinding inflate = UiComponentScrollableContentHorizontalBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderScrollableBanners(inflate, datamanager);
        }
    }

    public final void setItem(List<? extends ScrollableBanner> scrollableBanners, MfAbsFragment fragment) {
        Intrinsics.checkNotNullParameter(scrollableBanners, "scrollableBanners");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        RecyclerView recyclerView = this.binding.recyclerViewScrollableContent;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(new BannersAdapter(scrollableBanners, this.datamanager, fragment));
    }

    /* compiled from: ViewHolderScrollableBanners.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderScrollableBanners$BannersAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "items", "", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", Request.JsonKeys.FRAGMENT, "Lcom/moneyfarm/MfAbsFragment;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/MfAbsFragment;)V", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "getItemCount", "ViewHolderType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class BannersAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public static final int $stable = 8;
        private final Datamanager datamanager;
        private final MfAbsFragment fragment;
        private final List<ScrollableBanner> items;

        /* compiled from: ViewHolderScrollableBanners.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ViewHolderType.values().length];
                try {
                    iArr[ViewHolderType.ADVICE_AND_EXECUTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ViewHolderType.CURATED_CONTENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ViewHolderType.ESG.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ViewHolderType.ISA_CASH.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ViewHolderType.JISA.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ViewHolderType.LIFE_INSURANCE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[ViewHolderType.LIQUIDITY_PLUS.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[ViewHolderType.RECURRING_INVESTMENT.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[ViewHolderType.SHARE_INVESTING.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[ViewHolderType.TAX_COUNTDOWN.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[ViewHolderType.THEMATIC_INVESTING.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public BannersAdapter(List<? extends ScrollableBanner> items, Datamanager datamanager, MfAbsFragment fragment) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(datamanager, "datamanager");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.items = items;
            this.datamanager = datamanager;
            this.fragment = fragment;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: ViewHolderScrollableBanners.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderScrollableBanners$BannersAdapter$ViewHolderType;", "", "<init>", "(Ljava/lang/String;I)V", "ADVICE_AND_EXECUTION", "CURATED_CONTENT", "ESG", "ISA_CASH", "JISA", "LIFE_INSURANCE", "LIQUIDITY_PLUS", "SHARE_INVESTING", "RECURRING_INVESTMENT", "TAX_COUNTDOWN", "THEMATIC_INVESTING", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        private static final class ViewHolderType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ ViewHolderType[] $VALUES;
            public static final ViewHolderType ADVICE_AND_EXECUTION = new ViewHolderType("ADVICE_AND_EXECUTION", 0);
            public static final ViewHolderType CURATED_CONTENT = new ViewHolderType("CURATED_CONTENT", 1);
            public static final ViewHolderType ESG = new ViewHolderType("ESG", 2);
            public static final ViewHolderType ISA_CASH = new ViewHolderType("ISA_CASH", 3);
            public static final ViewHolderType JISA = new ViewHolderType("JISA", 4);
            public static final ViewHolderType LIFE_INSURANCE = new ViewHolderType("LIFE_INSURANCE", 5);
            public static final ViewHolderType LIQUIDITY_PLUS = new ViewHolderType("LIQUIDITY_PLUS", 6);
            public static final ViewHolderType SHARE_INVESTING = new ViewHolderType("SHARE_INVESTING", 7);
            public static final ViewHolderType RECURRING_INVESTMENT = new ViewHolderType("RECURRING_INVESTMENT", 8);
            public static final ViewHolderType TAX_COUNTDOWN = new ViewHolderType("TAX_COUNTDOWN", 9);
            public static final ViewHolderType THEMATIC_INVESTING = new ViewHolderType("THEMATIC_INVESTING", 10);

            private static final /* synthetic */ ViewHolderType[] $values() {
                return new ViewHolderType[]{ADVICE_AND_EXECUTION, CURATED_CONTENT, ESG, ISA_CASH, JISA, LIFE_INSURANCE, LIQUIDITY_PLUS, SHARE_INVESTING, RECURRING_INVESTMENT, TAX_COUNTDOWN, THEMATIC_INVESTING};
            }

            public static EnumEntries<ViewHolderType> getEntries() {
                return $ENTRIES;
            }

            public static ViewHolderType valueOf(String str) {
                return (ViewHolderType) Enum.valueOf(ViewHolderType.class, str);
            }

            public static ViewHolderType[] values() {
                return (ViewHolderType[]) $VALUES.clone();
            }

            private ViewHolderType(String str, int i) {
            }

            static {
                ViewHolderType[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            ViewHolderType viewHolderType;
            ScrollableBanner scrollableBanner = this.items.get(position);
            if (scrollableBanner instanceof ScrollableBanner.AdviceAndExecutionBanner) {
                viewHolderType = ViewHolderType.ADVICE_AND_EXECUTION;
            } else if (scrollableBanner instanceof ScrollableBanner.CuratedContentBanner) {
                viewHolderType = ViewHolderType.CURATED_CONTENT;
            } else if (scrollableBanner instanceof ScrollableBanner.ESGBanner) {
                viewHolderType = ViewHolderType.ESG;
            } else if (scrollableBanner instanceof ScrollableBanner.IsaCashBanner) {
                viewHolderType = ViewHolderType.ISA_CASH;
            } else if (scrollableBanner instanceof ScrollableBanner.JISAStoryBanner) {
                viewHolderType = ViewHolderType.JISA;
            } else if (scrollableBanner instanceof ScrollableBanner.LifeInsuranceBanner) {
                viewHolderType = ViewHolderType.LIFE_INSURANCE;
            } else if (scrollableBanner instanceof ScrollableBanner.LiquidityPlusBanner) {
                viewHolderType = ViewHolderType.LIQUIDITY_PLUS;
            } else if (scrollableBanner instanceof ScrollableBanner.RecurringInvestmentBanner) {
                viewHolderType = ViewHolderType.RECURRING_INVESTMENT;
            } else if (scrollableBanner instanceof ScrollableBanner.ShareInvestingBanner) {
                viewHolderType = ViewHolderType.SHARE_INVESTING;
            } else if (scrollableBanner instanceof ScrollableBanner.TaxCountdownBanner) {
                viewHolderType = ViewHolderType.TAX_COUNTDOWN;
            } else {
                if (!(scrollableBanner instanceof ScrollableBanner.ThematicInvestingBanner)) {
                    throw new NoWhenBranchMatchedException();
                }
                viewHolderType = ViewHolderType.THEMATIC_INVESTING;
            }
            return viewHolderType.ordinal();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            UiComponentScrollableBannerBinding inflate = UiComponentScrollableBannerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            if (this.items.size() > 1) {
                ViewGroup.LayoutParams layoutParams = inflate.getRoot().getLayoutParams();
                layoutParams.width = (int) (parent.getMeasuredWidth() * 0.85d);
                inflate.getRoot().setLayoutParams(layoutParams);
            }
            Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
            switch (WhenMappings.$EnumSwitchMapping$0[((ViewHolderType) ViewHolderType.getEntries().get(viewType)).ordinal()]) {
                case 1:
                    return new ViewHolderBannerAdviceAndExecution(inflate);
                case 2:
                    return new ViewHolderBannerCuratedContent(inflate, this.datamanager, this.fragment);
                case 3:
                    return new ViewHolderBannerESG(inflate);
                case 4:
                    return new ViewHolderBannerIsaCash(inflate);
                case 5:
                    return new ViewHolderBannerJISA(inflate);
                case 6:
                    return new ViewHolderBannerLifeInsurance(inflate);
                case 7:
                    return new ViewHolderBannerLiquidityPlus(inflate);
                case 8:
                    return new ViewHolderBannerRecurringInvestment(inflate);
                case 9:
                    return new ViewHolderBannerShareInvesting(inflate);
                case 10:
                    return new ViewHolderBannerTaxCountdown(inflate);
                case 11:
                    return new ViewHolderBannerThematicInvesting(inflate);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof ViewHolderBannerAdviceAndExecution) {
                ScrollableBanner scrollableBanner = this.items.get(position);
                Intrinsics.checkNotNull(scrollableBanner, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner.AdviceAndExecutionBanner");
                ((ViewHolderBannerAdviceAndExecution) holder).bind((ScrollableBanner.AdviceAndExecutionBanner) scrollableBanner);
                return;
            }
            if (holder instanceof ViewHolderBannerCuratedContent) {
                ScrollableBanner scrollableBanner2 = this.items.get(position);
                Intrinsics.checkNotNull(scrollableBanner2, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner.CuratedContentBanner");
                ((ViewHolderBannerCuratedContent) holder).bind((ScrollableBanner.CuratedContentBanner) scrollableBanner2);
                return;
            }
            if (holder instanceof ViewHolderBannerESG) {
                ScrollableBanner scrollableBanner3 = this.items.get(position);
                Intrinsics.checkNotNull(scrollableBanner3, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner.ESGBanner");
                ((ViewHolderBannerESG) holder).bind((ScrollableBanner.ESGBanner) scrollableBanner3);
                return;
            }
            if (holder instanceof ViewHolderBannerIsaCash) {
                ScrollableBanner scrollableBanner4 = this.items.get(position);
                Intrinsics.checkNotNull(scrollableBanner4, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner.IsaCashBanner");
                ((ViewHolderBannerIsaCash) holder).bind((ScrollableBanner.IsaCashBanner) scrollableBanner4);
                return;
            }
            if (holder instanceof ViewHolderBannerJISA) {
                ScrollableBanner scrollableBanner5 = this.items.get(position);
                Intrinsics.checkNotNull(scrollableBanner5, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner.JISAStoryBanner");
                ((ViewHolderBannerJISA) holder).bind((ScrollableBanner.JISAStoryBanner) scrollableBanner5);
                return;
            }
            if (holder instanceof ViewHolderBannerLiquidityPlus) {
                ScrollableBanner scrollableBanner6 = this.items.get(position);
                Intrinsics.checkNotNull(scrollableBanner6, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner.LiquidityPlusBanner");
                ((ViewHolderBannerLiquidityPlus) holder).bind((ScrollableBanner.LiquidityPlusBanner) scrollableBanner6);
                return;
            }
            if (holder instanceof ViewHolderBannerRecurringInvestment) {
                ScrollableBanner scrollableBanner7 = this.items.get(position);
                Intrinsics.checkNotNull(scrollableBanner7, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner.RecurringInvestmentBanner");
                ((ViewHolderBannerRecurringInvestment) holder).bind((ScrollableBanner.RecurringInvestmentBanner) scrollableBanner7);
                return;
            }
            if (holder instanceof ViewHolderBannerShareInvesting) {
                ScrollableBanner scrollableBanner8 = this.items.get(position);
                Intrinsics.checkNotNull(scrollableBanner8, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner.ShareInvestingBanner");
                ((ViewHolderBannerShareInvesting) holder).bind((ScrollableBanner.ShareInvestingBanner) scrollableBanner8);
                return;
            }
            if (holder instanceof ViewHolderBannerTaxCountdown) {
                ScrollableBanner scrollableBanner9 = this.items.get(position);
                Intrinsics.checkNotNull(scrollableBanner9, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner.TaxCountdownBanner");
                ((ViewHolderBannerTaxCountdown) holder).bind((ScrollableBanner.TaxCountdownBanner) scrollableBanner9);
            } else if (holder instanceof ViewHolderBannerThematicInvesting) {
                ScrollableBanner scrollableBanner10 = this.items.get(position);
                Intrinsics.checkNotNull(scrollableBanner10, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner.ThematicInvestingBanner");
                ((ViewHolderBannerThematicInvesting) holder).bind((ScrollableBanner.ThematicInvestingBanner) scrollableBanner10);
            } else if (holder instanceof ViewHolderBannerLifeInsurance) {
                ScrollableBanner scrollableBanner11 = this.items.get(position);
                Intrinsics.checkNotNull(scrollableBanner11, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner.LifeInsuranceBanner");
                ((ViewHolderBannerLifeInsurance) holder).bind((ScrollableBanner.LifeInsuranceBanner) scrollableBanner11);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.items.size();
        }
    }
}
