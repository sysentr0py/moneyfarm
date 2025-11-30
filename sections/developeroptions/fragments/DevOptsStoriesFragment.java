package com.moneyfarm.sections.developeroptions.fragments;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.Platform;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsStoriesFragment;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.stories.StoriesContentType;
import com.moneyfarm.ui.SelectionBaseView;
import defpackage.TYPE_HEADER;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: DevOptsStoriesFragment.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsStoriesFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "StoryType", "ViewHolderItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsStoriesFragment extends Fragment {
    public static final int $stable = 8;

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;

    /* JADX WARN: Multi-variable type inference failed */
    public DevOptsStoriesFragment() {
        final DevOptsStoriesFragment devOptsStoriesFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsStoriesFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = devOptsStoriesFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DevOptsStoriesFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsStoriesFragment$StoryType;", "", "text", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getText", "()Ljava/lang/String;", "AdviceAndExecution", "ESG", "ISACash", "JISA", "LiquidityPlus", "LiquidityPlusWithPortfolioId", "LifeInsurance", "LifeInsuranceWithCTA", "MfAdvantages", "MfProductAdvantages", "ProductIntro", "RecurringInvestment", "ShareInvesting", "Thematics", "ThematicsWithThematicsJourney", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class StoryType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ StoryType[] $VALUES;
        private final String text;
        public static final StoryType AdviceAndExecution = new StoryType("AdviceAndExecution", 0, "Open Advice And Execution Story");
        public static final StoryType ESG = new StoryType("ESG", 1, "Open ESG Story");
        public static final StoryType ISACash = new StoryType("ISACash", 2, "Open ISA Cash Story");
        public static final StoryType JISA = new StoryType("JISA", 3, "Open JISA Story");
        public static final StoryType LiquidityPlus = new StoryType("LiquidityPlus", 4, "Open Liquidity+ Story");
        public static final StoryType LiquidityPlusWithPortfolioId = new StoryType("LiquidityPlusWithPortfolioId", 5, "Open Liquidity+ Story (with portfolioId)");
        public static final StoryType LifeInsurance = new StoryType("LifeInsurance", 6, "Open Life Insurance Story");
        public static final StoryType LifeInsuranceWithCTA = new StoryType("LifeInsuranceWithCTA", 7, "Open Life Insurance Story (with CTA)");
        public static final StoryType MfAdvantages = new StoryType("MfAdvantages", 8, "Open Mf Advantages Story\n```Behind FF: portfolio_preview_stories```");
        public static final StoryType MfProductAdvantages = new StoryType("MfProductAdvantages", 9, "Open Mf Product Advantages Story\n```Behind FF: portfolio_preview_stories```");
        public static final StoryType ProductIntro = new StoryType("ProductIntro", 10, "Open Product Intro Story");
        public static final StoryType RecurringInvestment = new StoryType("RecurringInvestment", 11, "Open Recurring Investment Story");
        public static final StoryType ShareInvesting = new StoryType("ShareInvesting", 12, "Open Share Investing Story");
        public static final StoryType Thematics = new StoryType("Thematics", 13, "Open Thematics Story");
        public static final StoryType ThematicsWithThematicsJourney = new StoryType("ThematicsWithThematicsJourney", 14, "Open Thematics Story (with thematics journey)");

        private static final /* synthetic */ StoryType[] $values() {
            return new StoryType[]{AdviceAndExecution, ESG, ISACash, JISA, LiquidityPlus, LiquidityPlusWithPortfolioId, LifeInsurance, LifeInsuranceWithCTA, MfAdvantages, MfProductAdvantages, ProductIntro, RecurringInvestment, ShareInvesting, Thematics, ThematicsWithThematicsJourney};
        }

        public static EnumEntries<StoryType> getEntries() {
            return $ENTRIES;
        }

        public static StoryType valueOf(String str) {
            return (StoryType) Enum.valueOf(StoryType.class, str);
        }

        public static StoryType[] values() {
            return (StoryType[]) $VALUES.clone();
        }

        private StoryType(String str, int i, String str2) {
            this.text = str2;
        }

        public final String getText() {
            return this.text;
        }

        static {
            StoryType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: DevOptsStoriesFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsStoriesFragment$ViewHolderItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "context", "Landroid/content/Context;", "<init>", "(Lcom/moneyfarm/ds/delegators/AppRouter;Landroid/content/Context;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsStoriesFragment$StoryType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ViewHolderItem extends RecyclerView.ViewHolder {
        public static final int $stable = 8;
        private final AppRouter appRouter;

        /* compiled from: DevOptsStoriesFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[Platform.values().length];
                try {
                    iArr[Platform.UK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Platform.IT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[StoryType.values().length];
                try {
                    iArr2[StoryType.AdviceAndExecution.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[StoryType.ESG.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[StoryType.ISACash.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[StoryType.JISA.ordinal()] = 4;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[StoryType.LiquidityPlus.ordinal()] = 5;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[StoryType.LiquidityPlusWithPortfolioId.ordinal()] = 6;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr2[StoryType.LifeInsurance.ordinal()] = 7;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr2[StoryType.LifeInsuranceWithCTA.ordinal()] = 8;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr2[StoryType.MfAdvantages.ordinal()] = 9;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr2[StoryType.MfProductAdvantages.ordinal()] = 10;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr2[StoryType.ProductIntro.ordinal()] = 11;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr2[StoryType.RecurringInvestment.ordinal()] = 12;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr2[StoryType.ShareInvesting.ordinal()] = 13;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr2[StoryType.Thematics.ordinal()] = 14;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr2[StoryType.ThematicsWithThematicsJourney.ordinal()] = 15;
                } catch (NoSuchFieldError unused17) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public ViewHolderItem(AppRouter appRouter, Context context) {
            super(r1);
            Intrinsics.checkNotNullParameter(appRouter, "appRouter");
            Intrinsics.checkNotNullParameter(context, "context");
            SelectionBaseView selectionBaseView = new SelectionBaseView(context, null, 0, 6, null);
            MarkdownView markdownView = new MarkdownView(context, null, 2, null);
            isNotAttached.setupPadding(markdownView, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12));
            selectionBaseView.setContent(markdownView);
            this.appRouter = appRouter;
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionBaseView");
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            TYPE_HEADER.setRecyclerViewLayoutParams(itemView);
            View findViewById = this.itemView.findViewById(R.id.ui_component_selection_view_container);
            if (findViewById != null) {
                isNotAttached.setupPadding(findViewById, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin0));
            }
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            isNotAttached.setupMargins(itemView2, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4));
        }

        public final void setItem(final StoryType item) {
            final PlatformEntity platformEntity;
            Intrinsics.checkNotNullParameter(item, "item");
            int i = WhenMappings.$EnumSwitchMapping$0[I18n.INSTANCE.getPlatformData().getPlatform().ordinal()];
            if (i == 1) {
                platformEntity = PlatformEntity.GB;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                platformEntity = PlatformEntity.IT;
            }
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionBaseView");
            final SelectionBaseView selectionBaseView = (SelectionBaseView) view;
            View content = selectionBaseView.getContent();
            Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.moneyfarm.ds.components.MarkdownView");
            MarkdownView.setText$default((MarkdownView) content, item.getText(), null, null, 6, null);
            selectionBaseView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsStoriesFragment$ViewHolderItem$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DevOptsStoriesFragment.ViewHolderItem.setItem$lambda$4$lambda$3(DevOptsStoriesFragment.StoryType.this, this, selectionBaseView, platformEntity, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setItem$lambda$4$lambda$3(StoryType storyType, ViewHolderItem viewHolderItem, SelectionBaseView selectionBaseView, PlatformEntity platformEntity, View view) {
            switch (WhenMappings.$EnumSwitchMapping$1[storyType.ordinal()]) {
                case 1:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteNewStories(true, StoriesContentType.AdviceAndExecution.m20893boximpl(StoriesContentType.AdviceAndExecution.m20894constructorimpl(null))), false, 4, null);
                    return;
                case 2:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteEsgStories(true), false, 4, null);
                    return;
                case 3:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteNewStories(true, StoriesContentType.IsaCash.INSTANCE), false, 4, null);
                    return;
                case 4:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteJisaStories(true), false, 4, null);
                    return;
                case 5:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteLiquidityPlusStories(platformEntity, null, true), false, 4, null);
                    return;
                case 6:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteLiquidityPlusStories(platformEntity, "id", true), false, 4, null);
                    return;
                case 7:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteLifeInsuranceStories(true, false), false, 4, null);
                    return;
                case 8:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteLifeInsuranceStories(true, true), false, 4, null);
                    return;
                case 9:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteMfAdvantagesStories(platformEntity), false, 4, null);
                    return;
                case 10:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteMfProductAdvantagesStories(platformEntity, PortfolioType.GIA), false, 4, null);
                    return;
                case 11:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteProductIntroStories(ProductIntroType.GIA, platformEntity), false, 4, null);
                    return;
                case 12:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteRecurringInvestmentStories(true), false, 4, null);
                    return;
                case 13:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteShareInvestingStories(true, AppRoute.ModalRouteShareInvestingStories.Action.GiaIntro), false, 4, null);
                    return;
                case 14:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteThematicStory(new PortfolioConstraintAmountRange(null, null, 3, null), false, true), false, 4, null);
                    return;
                case 15:
                    AppRouter.navigateTo$default(viewHolderItem.appRouter, selectionBaseView.getContext(), new AppRoute.ModalRouteThematicStory(new PortfolioConstraintAmountRange(null, null, 3, null), true, true), false, 4, null);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (container == null) {
            return null;
        }
        DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.Stories;
        RecyclerView recyclerView = new RecyclerView(container.getContext());
        isNotAttached.setupPadding(recyclerView, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin12));
        recyclerView.setClipToPadding(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsStoriesFragment$onCreateView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                AppRouter mAppRouter;
                Intrinsics.checkNotNullParameter(parent, "parent");
                mAppRouter = DevOptsStoriesFragment.this.getMAppRouter();
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new DevOptsStoriesFragment.ViewHolderItem(mAppRouter, context);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                ((DevOptsStoriesFragment.ViewHolderItem) holder).setItem((DevOptsStoriesFragment.StoryType) DevOptsStoriesFragment.StoryType.getEntries().get(position));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: getItemCount */
            public int getGlobalSize() {
                return DevOptsStoriesFragment.StoryType.getEntries().size();
            }
        });
        Unit unit = Unit.INSTANCE;
        return DeveloperOptionsActivity.INSTANCE.setupView(this, mode, inflater, container, recyclerView);
    }
}
