package com.moneyfarm.sections.developeroptions.fragments;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.entities.CuratedContentEntity;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel;
import com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderScrollableBanners;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.stories.StoriesContentType;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: DevOptsScrollableBannersFragment.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsScrollableBannersFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "datamanager$delegate", "Lkotlin/Lazy;", "items", "", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner;", "vh", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderScrollableBanners;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsScrollableBannersFragment extends MfAbsFragment {
    public static final int $stable = 8;

    /* renamed from: datamanager$delegate, reason: from kotlin metadata */
    private final Lazy datamanager;
    private final List<ScrollableBanner> items;
    private ViewHolderScrollableBanners vh;

    /* compiled from: DevOptsScrollableBannersFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InvestmentsViewModel.ScrollableBannersOrder.values().length];
            try {
                iArr[InvestmentsViewModel.ScrollableBannersOrder.AdviceAndExecution.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvestmentsViewModel.ScrollableBannersOrder.CuratedContents.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InvestmentsViewModel.ScrollableBannersOrder.ESG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InvestmentsViewModel.ScrollableBannersOrder.IsaCash.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InvestmentsViewModel.ScrollableBannersOrder.JISA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[InvestmentsViewModel.ScrollableBannersOrder.LifeInsurance.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[InvestmentsViewModel.ScrollableBannersOrder.LiquidityPlus.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[InvestmentsViewModel.ScrollableBannersOrder.RecurringInvestment.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[InvestmentsViewModel.ScrollableBannersOrder.ShareInvesting.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[InvestmentsViewModel.ScrollableBannersOrder.Tax.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[InvestmentsViewModel.ScrollableBannersOrder.ThematicInvesting.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$1(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$10(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$12(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$14(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$16(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$17(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$18(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$20(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$4(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$6(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$8(View view) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DevOptsScrollableBannersFragment() {
        final DevOptsScrollableBannersFragment devOptsScrollableBannersFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.datamanager = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Datamanager>() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.Datamanager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Datamanager invoke() {
                ComponentCallbacks componentCallbacks = devOptsScrollableBannersFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Datamanager.class), qualifier, objArr);
            }
        });
        List createListBuilder = CollectionsKt.createListBuilder();
        Iterator<E> it = InvestmentsViewModel.ScrollableBannersOrder.getEntries().iterator();
        while (it.hasNext()) {
            switch (WhenMappings.$EnumSwitchMapping$0[((InvestmentsViewModel.ScrollableBannersOrder) it.next()).ordinal()]) {
                case 1:
                    if (getDatamanager().getPlatformEntity() != PlatformEntity.IT) {
                        break;
                    } else {
                        createListBuilder.add(new ScrollableBanner.AdviceAndExecutionBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$0(DevOptsScrollableBannersFragment.this, view);
                            }
                        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$1(view);
                            }
                        }));
                        break;
                    }
                case 2:
                    createListBuilder.add(new ScrollableBanner.CuratedContentBanner("Curated content title", new CuratedContentEntity("curatedContentId", "Curated content body", "Curated content title", "https://www.gstatic.com/devrel-devsite/prod/vff8c7d35de8ade382e79c3b9a923182d876d284b6ae43035fbefc80d49042a6e/android/images/lockup.svg", null, null, 48, null), new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit items$lambda$22$lambda$21$lambda$2;
                            items$lambda$22$lambda$21$lambda$2 = DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$2((CuratedContentEntity) obj);
                            return items$lambda$22$lambda$21$lambda$2;
                        }
                    }));
                    break;
                case 3:
                    createListBuilder.add(new ScrollableBanner.ESGBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$3(DevOptsScrollableBannersFragment.this, view);
                        }
                    }, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda6
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$4(view);
                        }
                    }));
                    break;
                case 4:
                    createListBuilder.add(new ScrollableBanner.IsaCashBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$5(DevOptsScrollableBannersFragment.this, view);
                        }
                    }, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$6(view);
                        }
                    }));
                    break;
                case 5:
                    if (getDatamanager().getPlatformEntity() != PlatformEntity.GB) {
                        break;
                    } else {
                        createListBuilder.add(new ScrollableBanner.JISAStoryBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda9
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$7(DevOptsScrollableBannersFragment.this, view);
                            }
                        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda10
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$8(view);
                            }
                        }));
                        break;
                    }
                case 6:
                    if (getDatamanager().getPlatformEntity() != PlatformEntity.IT) {
                        break;
                    } else {
                        createListBuilder.add(new ScrollableBanner.LifeInsuranceBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda12
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$9(DevOptsScrollableBannersFragment.this, view);
                            }
                        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda11
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$10(view);
                            }
                        }));
                        break;
                    }
                case 7:
                    createListBuilder.add(new ScrollableBanner.LiquidityPlusBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda13
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$11(DevOptsScrollableBannersFragment.this, view);
                        }
                    }, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda14
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$12(view);
                        }
                    }));
                    break;
                case 8:
                    createListBuilder.add(new ScrollableBanner.RecurringInvestmentBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda15
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$13(DevOptsScrollableBannersFragment.this, view);
                        }
                    }, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda16
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$14(view);
                        }
                    }));
                    break;
                case 9:
                    createListBuilder.add(new ScrollableBanner.ShareInvestingBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda17
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$15(DevOptsScrollableBannersFragment.this, view);
                        }
                    }, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$16(view);
                        }
                    }));
                    break;
                case 10:
                    if (getDatamanager().getPlatformEntity() != PlatformEntity.GB) {
                        break;
                    } else {
                        createListBuilder.add(new ScrollableBanner.TaxCountdownBanner(123, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda19
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$17(view);
                            }
                        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda20
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$18(view);
                            }
                        }));
                        break;
                    }
                case 11:
                    createListBuilder.add(new ScrollableBanner.ThematicInvestingBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$19(DevOptsScrollableBannersFragment.this, view);
                        }
                    }, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsScrollableBannersFragment$$ExternalSyntheticLambda3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DevOptsScrollableBannersFragment.items$lambda$22$lambda$21$lambda$20(view);
                        }
                    }));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        this.items = CollectionsKt.build(createListBuilder);
    }

    private final Datamanager getDatamanager() {
        return (Datamanager) this.datamanager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$0(DevOptsScrollableBannersFragment devOptsScrollableBannersFragment, View view) {
        AppRouter.navigateTo$default(devOptsScrollableBannersFragment.getAppRouter(), view.getContext(), new AppRoute.ModalRouteNewStories(true, StoriesContentType.AdviceAndExecution.m20893boximpl(StoriesContentType.AdviceAndExecution.m20894constructorimpl(null))), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit items$lambda$22$lambda$21$lambda$2(CuratedContentEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$3(DevOptsScrollableBannersFragment devOptsScrollableBannersFragment, View view) {
        AppRouter.navigateTo$default(devOptsScrollableBannersFragment.getAppRouter(), view.getContext(), new AppRoute.ModalRouteEsgStories(true), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$5(DevOptsScrollableBannersFragment devOptsScrollableBannersFragment, View view) {
        AppRouter.navigateTo$default(devOptsScrollableBannersFragment.getAppRouter(), view.getContext(), new AppRoute.ModalRouteNewStories(true, StoriesContentType.IsaCash.INSTANCE), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$7(DevOptsScrollableBannersFragment devOptsScrollableBannersFragment, View view) {
        AppRouter.navigateTo$default(devOptsScrollableBannersFragment.getAppRouter(), view.getContext(), new AppRoute.ModalRouteJisaStories(true), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$9(DevOptsScrollableBannersFragment devOptsScrollableBannersFragment, View view) {
        AppRouter.navigateTo$default(devOptsScrollableBannersFragment.getAppRouter(), view.getContext(), new AppRoute.ModalRouteLifeInsuranceStories(true, true), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$11(DevOptsScrollableBannersFragment devOptsScrollableBannersFragment, View view) {
        AppRouter.navigateTo$default(devOptsScrollableBannersFragment.getAppRouter(), view.getContext(), new AppRoute.ModalRouteLiquidityPlusStories(PlatformEntity.GB, null, true, 2, null), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$13(DevOptsScrollableBannersFragment devOptsScrollableBannersFragment, View view) {
        AppRouter.navigateTo$default(devOptsScrollableBannersFragment.getAppRouter(), view.getContext(), new AppRoute.ModalRouteRecurringInvestmentStories(true), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$15(DevOptsScrollableBannersFragment devOptsScrollableBannersFragment, View view) {
        AppRouter.navigateTo$default(devOptsScrollableBannersFragment.getAppRouter(), view.getContext(), new AppRoute.ModalRouteShareInvestingStories(true, AppRoute.ModalRouteShareInvestingStories.Action.GiaIntro), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void items$lambda$22$lambda$21$lambda$19(DevOptsScrollableBannersFragment devOptsScrollableBannersFragment, View view) {
        AppRouter.navigateTo$default(devOptsScrollableBannersFragment.getAppRouter(), view.getContext(), new AppRoute.ModalRouteThematicStory(new PortfolioConstraintAmountRange(null, null, 3, null), true, true), false, 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewHolderScrollableBanners viewHolderScrollableBanners = null;
        if (container == null) {
            return null;
        }
        this.vh = ViewHolderScrollableBanners.INSTANCE.get(container, getDatamanager());
        DeveloperOptionsActivity.Companion companion = DeveloperOptionsActivity.INSTANCE;
        DevOptsScrollableBannersFragment devOptsScrollableBannersFragment = this;
        DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.ScrollableBanners;
        ViewHolderScrollableBanners viewHolderScrollableBanners2 = this.vh;
        if (viewHolderScrollableBanners2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vh");
        } else {
            viewHolderScrollableBanners = viewHolderScrollableBanners2;
        }
        View view = viewHolderScrollableBanners.itemView;
        Intrinsics.checkNotNull(view);
        isNotAttached.setupMargins$default(view, null, Integer.valueOf(R.dimen.CommonMargin16), null, null, 13, null);
        Unit unit = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(view, "apply(...)");
        return companion.setupView(devOptsScrollableBannersFragment, mode, inflater, container, view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ViewHolderScrollableBanners viewHolderScrollableBanners = this.vh;
        if (viewHolderScrollableBanners == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vh");
            viewHolderScrollableBanners = null;
        }
        viewHolderScrollableBanners.setItem(this.items, this);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }
}
