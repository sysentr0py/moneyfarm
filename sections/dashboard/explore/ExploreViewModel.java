package com.moneyfarm.sections.dashboard.explore;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.dashboard.DashboardViewModelCommon;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import com.moneyfarm.sections.dashboard.shared.models.ExploreCustomHeaderRow;
import com.moneyfarm.sections.dashboard.shared.models.FaqsRow;
import com.moneyfarm.sections.dashboard.shared.models.PageHeaderRow;
import com.moneyfarm.sections.dashboard.shared.models.ProductInterestsRow;
import com.moneyfarm.sections.dashboard.shared.models.SectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.models.SelectionDetailedRow;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyType;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.ui.FaqList;
import com.moneyfarm.ui.TagView;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ExploreViewModel.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u000278B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018J@\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001a2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001aH\u0002J6\u0010$\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u001b0%2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001aH\u0002J \u0010&\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u001b0%2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001aH\u0002J \u0010'\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u001b0%2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001aH\u0002J\u001a\u0010(\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u001b0%2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J6\u0010)\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u001b0%2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001aH\u0002J\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010+J\u001e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001aH\u0002J8\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010.\u001a\u00020/2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001aH\u0082@¢\u0006\u0002\u00101J\b\u00102\u001a\u00020\u0014H\u0002J\u000e\u00103\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002J\u000e\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u000206R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u00069"}, d2 = {"Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "thematicThresholdUseCase", "Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;)V", "mContentsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel$UIState;", "contentsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getContentsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "fetchContents", "", "context", "Landroid/content/Context;", "customHeaderRow", "Lcom/moneyfarm/sections/dashboard/shared/models/ExploreCustomHeaderRow;", "getItems", "", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "accounts", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "applications", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", ECommerceParamNames.PRODUCTS, "Lcom/moneyfarm/domain/entities/products/ProductsEntity$Product;", "addPension", "", "addManaged", "addShareInvesting", "addIsaCash", "addGuidedJourney", "getInfo", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showGSProductInterest", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "getProductInterests", "(Lcom/moneyfarm/domain/entities/user/UserEntity;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onClickGsCard", "getFaqs", "onAction", UrlHandler.ACTION, "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "UIState", "ExploreAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ExploreViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final AppRouter appRouter;
    private final StateFlow<UIState> contentsFlow;
    private final MutableStateFlow<UIState> mContentsFlow;
    private final ThematicThresholdUseCase thematicThresholdUseCase;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    public ExploreViewModel(UserDataSource userDataSource, Trackers trackers, AppRouter appRouter, ThematicThresholdUseCase thematicThresholdUseCase) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(thematicThresholdUseCase, "thematicThresholdUseCase");
        this.userDataSource = userDataSource;
        this.trackers = trackers;
        this.appRouter = appRouter;
        this.thematicThresholdUseCase = thematicThresholdUseCase;
        MutableStateFlow<UIState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UIState(null, null, null, null, null, null, null, 127, null));
        this.mContentsFlow = MutableStateFlow;
        this.contentsFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* compiled from: ExploreViewModel.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003Ji\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel$UIState;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "header", "Lcom/moneyfarm/sections/dashboard/shared/models/PageHeaderRow;", "customHeader", "Lcom/moneyfarm/sections/dashboard/shared/models/ExploreCustomHeaderRow;", "items", "", "info", "productInterests", "faqs", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "<init>", "(Lcom/moneyfarm/sections/dashboard/shared/models/PageHeaderRow;Lcom/moneyfarm/sections/dashboard/shared/models/ExploreCustomHeaderRow;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/ui/viewholder/ViewHolderState;)V", "getHeader", "()Lcom/moneyfarm/sections/dashboard/shared/models/PageHeaderRow;", "getCustomHeader", "()Lcom/moneyfarm/sections/dashboard/shared/models/ExploreCustomHeaderRow;", "getItems", "()Ljava/util/List;", "getInfo", "getProductInterests", "getFaqs", "getViewHolderState", "()Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "sortedItems", "getSortedItems", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UIState extends AbsDashboardViewHolderModel {
        public static final int $stable = 8;
        private final ExploreCustomHeaderRow customHeader;
        private final List<AbsDashboardViewHolderModel> faqs;
        private final PageHeaderRow header;
        private final List<AbsDashboardViewHolderModel> info;
        private final List<AbsDashboardViewHolderModel> items;
        private final List<AbsDashboardViewHolderModel> productInterests;
        private final ViewHolderState viewHolderState;

        public UIState() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public static /* synthetic */ UIState copy$default(UIState uIState, PageHeaderRow pageHeaderRow, ExploreCustomHeaderRow exploreCustomHeaderRow, List list, List list2, List list3, List list4, ViewHolderState viewHolderState, int i, Object obj) {
            if ((i & 1) != 0) {
                pageHeaderRow = uIState.header;
            }
            if ((i & 2) != 0) {
                exploreCustomHeaderRow = uIState.customHeader;
            }
            if ((i & 4) != 0) {
                list = uIState.items;
            }
            if ((i & 8) != 0) {
                list2 = uIState.info;
            }
            if ((i & 16) != 0) {
                list3 = uIState.productInterests;
            }
            if ((i & 32) != 0) {
                list4 = uIState.faqs;
            }
            if ((i & 64) != 0) {
                viewHolderState = uIState.viewHolderState;
            }
            List list5 = list4;
            ViewHolderState viewHolderState2 = viewHolderState;
            List list6 = list3;
            List list7 = list;
            return uIState.copy(pageHeaderRow, exploreCustomHeaderRow, list7, list2, list6, list5, viewHolderState2);
        }

        /* renamed from: component1, reason: from getter */
        public final PageHeaderRow getHeader() {
            return this.header;
        }

        /* renamed from: component2, reason: from getter */
        public final ExploreCustomHeaderRow getCustomHeader() {
            return this.customHeader;
        }

        public final List<AbsDashboardViewHolderModel> component3() {
            return this.items;
        }

        public final List<AbsDashboardViewHolderModel> component4() {
            return this.info;
        }

        public final List<AbsDashboardViewHolderModel> component5() {
            return this.productInterests;
        }

        public final List<AbsDashboardViewHolderModel> component6() {
            return this.faqs;
        }

        /* renamed from: component7, reason: from getter */
        public final ViewHolderState getViewHolderState() {
            return this.viewHolderState;
        }

        public final UIState copy(PageHeaderRow header, ExploreCustomHeaderRow customHeader, List<? extends AbsDashboardViewHolderModel> items, List<? extends AbsDashboardViewHolderModel> info, List<? extends AbsDashboardViewHolderModel> productInterests, List<? extends AbsDashboardViewHolderModel> faqs, ViewHolderState viewHolderState) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(productInterests, "productInterests");
            Intrinsics.checkNotNullParameter(faqs, "faqs");
            Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
            return new UIState(header, customHeader, items, info, productInterests, faqs, viewHolderState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIState)) {
                return false;
            }
            UIState uIState = (UIState) other;
            return Intrinsics.areEqual(this.header, uIState.header) && Intrinsics.areEqual(this.customHeader, uIState.customHeader) && Intrinsics.areEqual(this.items, uIState.items) && Intrinsics.areEqual(this.info, uIState.info) && Intrinsics.areEqual(this.productInterests, uIState.productInterests) && Intrinsics.areEqual(this.faqs, uIState.faqs) && this.viewHolderState == uIState.viewHolderState;
        }

        public int hashCode() {
            int hashCode = this.header.hashCode() * 31;
            ExploreCustomHeaderRow exploreCustomHeaderRow = this.customHeader;
            return ((((((((((hashCode + (exploreCustomHeaderRow == null ? 0 : exploreCustomHeaderRow.hashCode())) * 31) + this.items.hashCode()) * 31) + this.info.hashCode()) * 31) + this.productInterests.hashCode()) * 31) + this.faqs.hashCode()) * 31) + this.viewHolderState.hashCode();
        }

        public String toString() {
            return "UIState(header=" + this.header + ", customHeader=" + this.customHeader + ", items=" + this.items + ", info=" + this.info + ", productInterests=" + this.productInterests + ", faqs=" + this.faqs + ", viewHolderState=" + this.viewHolderState + ")";
        }

        public /* synthetic */ UIState(PageHeaderRow pageHeaderRow, ExploreCustomHeaderRow exploreCustomHeaderRow, List list, List list2, List list3, List list4, ViewHolderState viewHolderState, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new PageHeaderRow(null, null, 3, null) : pageHeaderRow, (i & 2) != 0 ? null : exploreCustomHeaderRow, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? CollectionsKt.emptyList() : list3, (i & 32) != 0 ? CollectionsKt.emptyList() : list4, (i & 64) != 0 ? ViewHolderState.NOT_READY : viewHolderState);
        }

        public final PageHeaderRow getHeader() {
            return this.header;
        }

        public final ExploreCustomHeaderRow getCustomHeader() {
            return this.customHeader;
        }

        public final List<AbsDashboardViewHolderModel> getItems() {
            return this.items;
        }

        public final List<AbsDashboardViewHolderModel> getInfo() {
            return this.info;
        }

        public final List<AbsDashboardViewHolderModel> getProductInterests() {
            return this.productInterests;
        }

        public final List<AbsDashboardViewHolderModel> getFaqs() {
            return this.faqs;
        }

        public final ViewHolderState getViewHolderState() {
            return this.viewHolderState;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public UIState(PageHeaderRow header, ExploreCustomHeaderRow exploreCustomHeaderRow, List<? extends AbsDashboardViewHolderModel> items, List<? extends AbsDashboardViewHolderModel> info, List<? extends AbsDashboardViewHolderModel> productInterests, List<? extends AbsDashboardViewHolderModel> faqs, ViewHolderState viewHolderState) {
            super(viewHolderState, null, 2, null);
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(productInterests, "productInterests");
            Intrinsics.checkNotNullParameter(faqs, "faqs");
            Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
            this.header = header;
            this.customHeader = exploreCustomHeaderRow;
            this.items = items;
            this.info = info;
            this.productInterests = productInterests;
            this.faqs = faqs;
            this.viewHolderState = viewHolderState;
        }

        public final List<AbsDashboardViewHolderModel> getSortedItems() {
            List createListBuilder = CollectionsKt.createListBuilder();
            ExploreCustomHeaderRow exploreCustomHeaderRow = this.customHeader;
            if (exploreCustomHeaderRow != null) {
                createListBuilder.add(exploreCustomHeaderRow);
            } else {
                createListBuilder.add(this.header);
                createListBuilder.addAll(this.items);
            }
            createListBuilder.addAll(this.productInterests);
            createListBuilder.addAll(this.info);
            createListBuilder.addAll(this.faqs);
            return CollectionsKt.build(createListBuilder);
        }
    }

    public final StateFlow<UIState> getContentsFlow() {
        return this.contentsFlow;
    }

    public static /* synthetic */ void fetchContents$default(ExploreViewModel exploreViewModel, Context context, ExploreCustomHeaderRow exploreCustomHeaderRow, int i, Object obj) {
        if ((i & 2) != 0) {
            exploreCustomHeaderRow = null;
        }
        exploreViewModel.fetchContents(context, exploreCustomHeaderRow);
    }

    public final void fetchContents(Context context, ExploreCustomHeaderRow customHeaderRow) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ExploreViewModel$fetchContents$1(this, context, customHeaderRow, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AbsDashboardViewHolderModel> getItems(PlatformEntity platform, List<AccountEntity> accounts, List<PortfolioApplicationEntity> applications, List<ProductsEntity.Product> products) {
        List<AbsDashboardViewHolderModel> createListBuilder = CollectionsKt.createListBuilder();
        addIsaCash(createListBuilder, platform);
        addManaged(createListBuilder, products);
        addShareInvesting(createListBuilder, products);
        addPension(createListBuilder, platform, accounts, applications);
        addGuidedJourney(createListBuilder, platform, accounts, applications);
        return CollectionsKt.build(createListBuilder);
    }

    private final void addPension(List<AbsDashboardViewHolderModel> list, PlatformEntity platformEntity, final List<AccountEntity> list2, final List<PortfolioApplicationEntity> list3) {
        if (platformEntity == PlatformEntity.GB) {
            list.add(new SelectionDetailedRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13695getExplorePageCardPensionTransferTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13694getExplorePageCardPensionTransferTextJxLJQgU(), new MfSParam[0]), null, null, Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("telegram"))), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda15
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExploreViewModel.addPension$lambda$2(ExploreViewModel.this, list2, view);
                }
            }, 44, null));
        } else {
            list.add(new SelectionDetailedRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13687getExplorePageCardInvestmentOptionsPipTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13686getExplorePageCardInvestmentOptionsPipTextJxLJQgU(), new MfSParam[0]), null, null, Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("hourglass"))), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda16
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExploreViewModel.addPension$lambda$4(list3, this, view);
                }
            }, 44, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addPension$lambda$2(ExploreViewModel exploreViewModel, List list, View view) {
        exploreViewModel.trackers.trackEvent(new TrackableEvent.ExploreInvestmentOptionsSelected(TrackableEvent.ExploreInvestmentOptionsSelected.Type.Pension));
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
            List<AccountEntity> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (AccountEntity accountEntity : list2) {
                    if (Intrinsics.areEqual(accountEntity.getProduct().getId(), ProductEntity.SIPPDiscretionary.getKey()) || Intrinsics.areEqual(accountEntity.getProduct().getId(), ProductEntity.SIPPDiscretionaryV2.getKey())) {
                        AppRouter.navigateTo$default(exploreViewModel.appRouter, view.getContext(), new AppRoute.RouteToPension(AppRoute.RouteToPension.Variant.FindCheckAndTransfer), false, 4, null);
                        return;
                    }
                }
            }
            AppRouter.navigateTo$default(exploreViewModel.appRouter, view.getContext(), new AppRoute.RouteToNewProductIntroPage(ProductIntroType.SIPP, null, null, null, 14, null), false, 4, null);
            return;
        }
        AppRouter.navigateTo$default(exploreViewModel.appRouter, view.getContext(), new AppRoute.RouteToPension(AppRoute.RouteToPension.Variant.TransferOnly), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addPension$lambda$4(List list, ExploreViewModel exploreViewModel, View view) {
        Object obj;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            PortfolioApplicationEntity portfolioApplicationEntity = (PortfolioApplicationEntity) obj;
            if (portfolioApplicationEntity.getProduct().getType() == ProductEntity.PipDiscretionary && CollectionsKt.listOf((Object[]) new PortfolioApplicationEntity.Status[]{PortfolioApplicationEntity.Status.Draft, PortfolioApplicationEntity.Status.Confirmed}).contains(portfolioApplicationEntity.getStatus())) {
                break;
            }
        }
        PortfolioApplicationEntity portfolioApplicationEntity2 = (PortfolioApplicationEntity) obj;
        if (portfolioApplicationEntity2 != null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(exploreViewModel), null, null, new ExploreViewModel$addPension$2$1(exploreViewModel, view, portfolioApplicationEntity2, null), 3, null);
        } else {
            AppRouter.navigateTo$default(exploreViewModel.appRouter, view.getContext(), new AppRoute.RouteToNewProductIntroPage(ProductIntroType.PIP, null, null, null, 14, null), false, 4, null);
        }
    }

    private final void addManaged(List<AbsDashboardViewHolderModel> list, List<ProductsEntity.Product> list2) {
        List<ProductsEntity.Product> list3 = list2;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            return;
        }
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            if (CollectionsKt.listOf((Object[]) new InvestmentStrategyEntity[]{InvestmentStrategyEntity.Discretionary, InvestmentStrategyEntity.Advisory}).contains(((ProductsEntity.Product) it.next()).getInvestmentStrategy())) {
                list.add(new SelectionDetailedRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13685x1cdefa43(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13684getExplorePageCardInvestmentOptionsManagedPortfoliosTextJxLJQgU(), new MfSParam[0]), null, null, Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("user-account"))), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ExploreViewModel.addManaged$lambda$6(ExploreViewModel.this, view);
                    }
                }, 44, null));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addManaged$lambda$6(ExploreViewModel exploreViewModel, View view) {
        exploreViewModel.trackers.trackEvent(new TrackableEvent.ExploreInvestmentOptionsSelected(TrackableEvent.ExploreInvestmentOptionsSelected.Type.ManagedPortfolios));
        AppRouter.navigateTo$default(exploreViewModel.appRouter, view.getContext(), new AppRoute.RouteToProductList(AppRoute.RouteToProductList.Variant.ManagedPortfolios), false, 4, null);
    }

    private final void addShareInvesting(List<AbsDashboardViewHolderModel> list, List<ProductsEntity.Product> list2) {
        List<ProductsEntity.Product> list3 = list2;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            return;
        }
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            if (CollectionsKt.listOf((Object[]) new InvestmentStrategyEntity[]{InvestmentStrategyEntity.XO, InvestmentStrategyEntity.AdviceAndExecution}).contains(((ProductsEntity.Product) it.next()).getInvestmentStrategy())) {
                if (FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts())) {
                    list.add(new SelectionDetailedRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13689getExplorePageCardInvestmentOptionsShareInvestingTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13688getExplorePageCardInvestmentOptionsShareInvestingTextJxLJQgU(), new MfSParam[0]), null, null, Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("preference-horizontal"))), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ExploreViewModel.addShareInvesting$lambda$8(ExploreViewModel.this, view);
                        }
                    }, 44, null));
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addShareInvesting$lambda$8(ExploreViewModel exploreViewModel, View view) {
        exploreViewModel.trackers.trackEvent(new TrackableEvent.ExploreInvestmentOptionsSelected(TrackableEvent.ExploreInvestmentOptionsSelected.Type.ShareInvesting));
        AppRouter.navigateTo$default(exploreViewModel.appRouter, view.getContext(), new AppRoute.RouteToProductList(AppRoute.RouteToProductList.Variant.ShareInvesting), false, 4, null);
    }

    private final void addIsaCash(List<AbsDashboardViewHolderModel> list, PlatformEntity platformEntity) {
        if (platformEntity == PlatformEntity.GB) {
            list.add(new SelectionDetailedRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13693getExplorePageCardIsaCashTitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0]))), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13692getExplorePageCardIsaCashTextJxLJQgU(), new MfSParam[0]), null, null, Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("coins-01"))), CollectionsKt.listOf(new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13070getBadgesNewJxLJQgU(), new MfSParam[0]), TagView.Style.Positive.INSTANCE, null, null, 12, null)), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExploreViewModel.addIsaCash$lambda$9(ExploreViewModel.this, view);
                }
            }, 12, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addIsaCash$lambda$9(ExploreViewModel exploreViewModel, View view) {
        exploreViewModel.trackers.trackEvent(new TrackableEvent.ExploreInvestmentOptionsSelected(TrackableEvent.ExploreInvestmentOptionsSelected.Type.IsaCash));
        AppRouter.navigateTo$default(exploreViewModel.appRouter, view.getContext(), new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA_CASH, null, null, null, 14, null), false, 4, null);
    }

    private final void addGuidedJourney(List<AbsDashboardViewHolderModel> list, final PlatformEntity platformEntity, List<AccountEntity> list2, List<PortfolioApplicationEntity> list3) {
        if (list3.isEmpty() && !isNotAttached.hasPortfolios(list2) && FeatureProviders.INSTANCE.isEnabled(new Feature.GuidedJourneyPostSignup())) {
            list.add(new AlertRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13683getExplorePageCardInvestmentOptionsGuidedJourneyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13682getExplorePageCardInvestmentOptionsGuidedJourneyTextJxLJQgU(), new MfSParam[0]), new AlertStyle.Tip(HugeIcons.INSTANCE.getIcon("idea")), new AlertCta.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13681getExplorePageCardInvestmentOptionsGuidedJourneyLinkJxLJQgU(), new MfSParam[0]), null, new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit addGuidedJourney$lambda$10;
                    addGuidedJourney$lambda$10 = ExploreViewModel.addGuidedJourney$lambda$10(ExploreViewModel.this, platformEntity);
                    return addGuidedJourney$lambda$10;
                }
            }, 2, null), false, 16, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addGuidedJourney$lambda$10(ExploreViewModel exploreViewModel, PlatformEntity platformEntity) {
        exploreViewModel.trackers.trackEvent(new TrackableEvent.ExploreInvestmentOptionsSelected(TrackableEvent.ExploreInvestmentOptionsSelected.Type.GuidedJourney));
        exploreViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToGuidedJourney(new GuidedJourneyType.Explore(platformEntity), false, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getInfo(Context context, Continuation<? super List<? extends AbsDashboardViewHolderModel>> continuation) {
        ExploreViewModel$getInfo$1 exploreViewModel$getInfo$1;
        int i;
        List list;
        Context context2;
        List list2;
        ConsultantEntity consultantEntity;
        Function0<Unit> function0;
        if (continuation instanceof ExploreViewModel$getInfo$1) {
            exploreViewModel$getInfo$1 = (ExploreViewModel$getInfo$1) continuation;
            if ((exploreViewModel$getInfo$1.label & Integer.MIN_VALUE) != 0) {
                exploreViewModel$getInfo$1.label -= Integer.MIN_VALUE;
                Object obj = exploreViewModel$getInfo$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = exploreViewModel$getInfo$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    List createListBuilder = CollectionsKt.createListBuilder();
                    createListBuilder.add(new SectionTitleRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13718getExplorePageMoreInfoTitleJxLJQgU(), new MfSParam[0]), null, null, null, 14, null));
                    UserDataSource userDataSource = this.userDataSource;
                    exploreViewModel$getInfo$1.L$0 = context;
                    exploreViewModel$getInfo$1.L$1 = createListBuilder;
                    exploreViewModel$getInfo$1.L$2 = createListBuilder;
                    exploreViewModel$getInfo$1.I$0 = 0;
                    exploreViewModel$getInfo$1.label = 1;
                    Object userConsultant = userDataSource.getUserConsultant(exploreViewModel$getInfo$1);
                    if (userConsultant == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = createListBuilder;
                    obj = userConsultant;
                    context2 = context;
                    list2 = list;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = exploreViewModel$getInfo$1.I$0;
                    list2 = (List) exploreViewModel$getInfo$1.L$2;
                    list = (List) exploreViewModel$getInfo$1.L$1;
                    context2 = (Context) exploreViewModel$getInfo$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                consultantEntity = (ConsultantEntity) ((Either) obj).getOrNull();
                if (consultantEntity != null || !FeatureProviders.INSTANCE.isEnabled(new Feature.DedicatedConsultant())) {
                    consultantEntity = null;
                }
                function0 = new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit info$lambda$14$lambda$12;
                        info$lambda$14$lambda$12 = ExploreViewModel.getInfo$lambda$14$lambda$12(ExploreViewModel.this);
                        return info$lambda$14$lambda$12;
                    }
                };
                if (consultantEntity != null || (r14 = ProductUtils.INSTANCE.getDedicatedConsultantActionCard(context2, consultantEntity, function0)) == null) {
                    ActionCardRow consultantActionCardForExplore = ProductUtils.INSTANCE.getConsultantActionCardForExplore(function0);
                }
                list2.add(consultantActionCardForExplore);
                return CollectionsKt.build(list);
            }
        }
        exploreViewModel$getInfo$1 = new ExploreViewModel$getInfo$1(this, continuation);
        Object obj2 = exploreViewModel$getInfo$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = exploreViewModel$getInfo$1.label;
        if (i != 0) {
        }
        consultantEntity = (ConsultantEntity) ((Either) obj2).getOrNull();
        if (consultantEntity != null) {
        }
        consultantEntity = null;
        function0 = new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit info$lambda$14$lambda$12;
                info$lambda$14$lambda$12 = ExploreViewModel.getInfo$lambda$14$lambda$12(ExploreViewModel.this);
                return info$lambda$14$lambda$12;
            }
        };
        if (consultantEntity != null) {
        }
        ActionCardRow consultantActionCardForExplore2 = ProductUtils.INSTANCE.getConsultantActionCardForExplore(function0);
        list2.add(consultantActionCardForExplore2);
        return CollectionsKt.build(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getInfo$lambda$14$lambda$12(ExploreViewModel exploreViewModel) {
        exploreViewModel.trackers.trackEvent(new TrackableEvent.ExploreConsultantStarted());
        exploreViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.Explore, null, null, false, 14, null));
        return Unit.INSTANCE;
    }

    private final boolean showGSProductInterest(UserEntity user, List<AccountEntity> accounts) {
        if (user.getPlatform() != PlatformEntity.IT) {
            return false;
        }
        List<AccountEntity> list = accounts;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (AccountEntity accountEntity : list) {
            if (accountEntity.getProduct().getInvestmentStrategy() == InvestmentStrategyEntity.AdviceAndExecution && accountEntity.getProduct().getInvestmentType() == PortfolioTypeEntity.GIA) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0184 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getProductInterests(final UserEntity userEntity, List<AccountEntity> list, List<PortfolioApplicationEntity> list2, Continuation<? super List<? extends AbsDashboardViewHolderModel>> continuation) {
        ExploreViewModel$getProductInterests$1 exploreViewModel$getProductInterests$1;
        int i;
        List createListBuilder;
        ProductInterestsRow.ProductInterest[] productInterestArr;
        List<AccountEntity> list3;
        int i2;
        ProductInterestsRow.ProductInterest productInterest;
        int i3;
        Object invoke;
        List list4;
        List list5;
        ProductInterestsRow.ProductInterest[] productInterestArr2;
        if (continuation instanceof ExploreViewModel$getProductInterests$1) {
            exploreViewModel$getProductInterests$1 = (ExploreViewModel$getProductInterests$1) continuation;
            if ((exploreViewModel$getProductInterests$1.label & Integer.MIN_VALUE) != 0) {
                exploreViewModel$getProductInterests$1.label -= Integer.MIN_VALUE;
                Object obj = exploreViewModel$getProductInterests$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = exploreViewModel$getProductInterests$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    createListBuilder = CollectionsKt.createListBuilder();
                    if (!list2.isEmpty() || isNotAttached.hasPortfolios(list)) {
                        createListBuilder.add(new SectionTitleRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13417getDashboardProductInterestTitleJxLJQgU(), new MfSParam[0]), null, null, null, 14, null));
                        productInterestArr = new ProductInterestsRow.ProductInterest[5];
                        if (FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts())) {
                            list3 = list;
                            final AppRoute.ModalRouteShareInvestingStories.Action shareInvestingStoriesAction = DashboardViewModelCommon.INSTANCE.getShareInvestingStoriesAction(userEntity, list3);
                            if (shareInvestingStoriesAction != null) {
                                i2 = 1;
                                productInterest = new ProductInterestsRow.ProductInterest(R.drawable.interest_illustration_share_investing, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16010getPortfolioTagShareInvestingJxLJQgU(), new MfSParam[0]), MfTag.Style.Neutral, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13415getDashboardProductInterestShareInvestingTitleJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit productInterests$lambda$24$lambda$17$lambda$16;
                                        productInterests$lambda$24$lambda$17$lambda$16 = ExploreViewModel.getProductInterests$lambda$24$lambda$17$lambda$16(ExploreViewModel.this, shareInvestingStoriesAction);
                                        return productInterests$lambda$24$lambda$17$lambda$16;
                                    }
                                });
                                productInterestArr[0] = productInterest;
                                productInterestArr[i2] = new ProductInterestsRow.ProductInterest(R.drawable.interest_illustration_liquidity_plus, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16007getPortfolioTagLiquidityPlusJxLJQgU(), new MfSParam[0]), MfTag.Style.Info, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13414getDashboardProductInterestLiquidityPlusTitleJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit productInterests$lambda$24$lambda$18;
                                        productInterests$lambda$24$lambda$18 = ExploreViewModel.getProductInterests$lambda$24$lambda$18(ExploreViewModel.this, userEntity);
                                        return productInterests$lambda$24$lambda$18;
                                    }
                                });
                                productInterestArr[2] = (FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts()) || !showGSProductInterest(userEntity, list)) ? null : new ProductInterestsRow.ProductInterest(R.drawable.interest_illustration_gs_income, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16006getPortfolioTagGsJxLJQgU(), new MfSParam[0]), MfTag.Style.FeaturePrimaryInverted, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13412x8845ee0(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit productInterests$lambda$24$lambda$19;
                                        productInterests$lambda$24$lambda$19 = ExploreViewModel.getProductInterests$lambda$24$lambda$19(ExploreViewModel.this);
                                        return productInterests$lambda$24$lambda$19;
                                    }
                                });
                                ThematicThresholdUseCase thematicThresholdUseCase = this.thematicThresholdUseCase;
                                exploreViewModel$getProductInterests$1.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                exploreViewModel$getProductInterests$1.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                                exploreViewModel$getProductInterests$1.L$2 = SpillingKt.nullOutSpilledVariable(list2);
                                exploreViewModel$getProductInterests$1.L$3 = createListBuilder;
                                exploreViewModel$getProductInterests$1.L$4 = SpillingKt.nullOutSpilledVariable(createListBuilder);
                                exploreViewModel$getProductInterests$1.L$5 = productInterestArr;
                                exploreViewModel$getProductInterests$1.L$6 = productInterestArr;
                                exploreViewModel$getProductInterests$1.L$7 = createListBuilder;
                                exploreViewModel$getProductInterests$1.I$0 = 0;
                                i3 = 3;
                                exploreViewModel$getProductInterests$1.I$1 = 3;
                                exploreViewModel$getProductInterests$1.label = i2;
                                invoke = thematicThresholdUseCase.invoke(exploreViewModel$getProductInterests$1);
                                if (invoke != coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list4 = createListBuilder;
                                list5 = list4;
                                obj = invoke;
                                productInterestArr2 = productInterestArr;
                            }
                        } else {
                            list3 = list;
                        }
                        i2 = 1;
                        productInterest = null;
                        productInterestArr[0] = productInterest;
                        productInterestArr[i2] = new ProductInterestsRow.ProductInterest(R.drawable.interest_illustration_liquidity_plus, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16007getPortfolioTagLiquidityPlusJxLJQgU(), new MfSParam[0]), MfTag.Style.Info, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13414getDashboardProductInterestLiquidityPlusTitleJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit productInterests$lambda$24$lambda$18;
                                productInterests$lambda$24$lambda$18 = ExploreViewModel.getProductInterests$lambda$24$lambda$18(ExploreViewModel.this, userEntity);
                                return productInterests$lambda$24$lambda$18;
                            }
                        });
                        productInterestArr[2] = (FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts()) || !showGSProductInterest(userEntity, list)) ? null : new ProductInterestsRow.ProductInterest(R.drawable.interest_illustration_gs_income, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16006getPortfolioTagGsJxLJQgU(), new MfSParam[0]), MfTag.Style.FeaturePrimaryInverted, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13412x8845ee0(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit productInterests$lambda$24$lambda$19;
                                productInterests$lambda$24$lambda$19 = ExploreViewModel.getProductInterests$lambda$24$lambda$19(ExploreViewModel.this);
                                return productInterests$lambda$24$lambda$19;
                            }
                        });
                        ThematicThresholdUseCase thematicThresholdUseCase2 = this.thematicThresholdUseCase;
                        exploreViewModel$getProductInterests$1.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                        exploreViewModel$getProductInterests$1.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                        exploreViewModel$getProductInterests$1.L$2 = SpillingKt.nullOutSpilledVariable(list2);
                        exploreViewModel$getProductInterests$1.L$3 = createListBuilder;
                        exploreViewModel$getProductInterests$1.L$4 = SpillingKt.nullOutSpilledVariable(createListBuilder);
                        exploreViewModel$getProductInterests$1.L$5 = productInterestArr;
                        exploreViewModel$getProductInterests$1.L$6 = productInterestArr;
                        exploreViewModel$getProductInterests$1.L$7 = createListBuilder;
                        exploreViewModel$getProductInterests$1.I$0 = 0;
                        i3 = 3;
                        exploreViewModel$getProductInterests$1.I$1 = 3;
                        exploreViewModel$getProductInterests$1.label = i2;
                        invoke = thematicThresholdUseCase2.invoke(exploreViewModel$getProductInterests$1);
                        if (invoke != coroutine_suspended) {
                        }
                    }
                    return CollectionsKt.build(createListBuilder);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = exploreViewModel$getProductInterests$1.I$1;
                int i4 = exploreViewModel$getProductInterests$1.I$0;
                list4 = (List) exploreViewModel$getProductInterests$1.L$7;
                productInterestArr = (ProductInterestsRow.ProductInterest[]) exploreViewModel$getProductInterests$1.L$6;
                productInterestArr2 = (ProductInterestsRow.ProductInterest[]) exploreViewModel$getProductInterests$1.L$5;
                list5 = (List) exploreViewModel$getProductInterests$1.L$3;
                ResultKt.throwOnFailure(obj);
                productInterestArr[i3] = ((PortfolioConstraintAmountRange) ((Either) obj).getOrNull()) == null ? getProductInterests$lambda$24$getIfEnabled(new Feature.ThematicInvesting(), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        ProductInterestsRow.ProductInterest productInterests$lambda$24$lambda$22$lambda$21;
                        productInterests$lambda$24$lambda$22$lambda$21 = ExploreViewModel.getProductInterests$lambda$24$lambda$22$lambda$21(ExploreViewModel.this);
                        return productInterests$lambda$24$lambda$22$lambda$21;
                    }
                }) : null;
                productInterestArr2[4] = new ProductInterestsRow.ProductInterest(R.drawable.interest_illustration_esg, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16004getPortfolioTagEsgJxLJQgU(), new MfSParam[0]), MfTag.Style.Esg, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13413getDashboardProductInterestEsgTitleJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit productInterests$lambda$24$lambda$23;
                        productInterests$lambda$24$lambda$23 = ExploreViewModel.getProductInterests$lambda$24$lambda$23(ExploreViewModel.this);
                        return productInterests$lambda$24$lambda$23;
                    }
                });
                list4.add(new ProductInterestsRow(CollectionsKt.listOfNotNull((Object[]) productInterestArr2)));
                createListBuilder = list5;
                return CollectionsKt.build(createListBuilder);
            }
        }
        exploreViewModel$getProductInterests$1 = new ExploreViewModel$getProductInterests$1(this, continuation);
        Object obj2 = exploreViewModel$getProductInterests$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = exploreViewModel$getProductInterests$1.label;
        if (i != 0) {
        }
        productInterestArr[i3] = ((PortfolioConstraintAmountRange) ((Either) obj2).getOrNull()) == null ? getProductInterests$lambda$24$getIfEnabled(new Feature.ThematicInvesting(), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ProductInterestsRow.ProductInterest productInterests$lambda$24$lambda$22$lambda$21;
                productInterests$lambda$24$lambda$22$lambda$21 = ExploreViewModel.getProductInterests$lambda$24$lambda$22$lambda$21(ExploreViewModel.this);
                return productInterests$lambda$24$lambda$22$lambda$21;
            }
        }) : null;
        productInterestArr2[4] = new ProductInterestsRow.ProductInterest(R.drawable.interest_illustration_esg, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16004getPortfolioTagEsgJxLJQgU(), new MfSParam[0]), MfTag.Style.Esg, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13413getDashboardProductInterestEsgTitleJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit productInterests$lambda$24$lambda$23;
                productInterests$lambda$24$lambda$23 = ExploreViewModel.getProductInterests$lambda$24$lambda$23(ExploreViewModel.this);
                return productInterests$lambda$24$lambda$23;
            }
        });
        list4.add(new ProductInterestsRow(CollectionsKt.listOfNotNull((Object[]) productInterestArr2)));
        createListBuilder = list5;
        return CollectionsKt.build(createListBuilder);
    }

    private static final ProductInterestsRow.ProductInterest getProductInterests$lambda$24$getIfEnabled(Feature feature, Function0<ProductInterestsRow.ProductInterest> function0) {
        if (FeatureProviders.INSTANCE.isEnabled(feature)) {
            return function0.invoke();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductInterests$lambda$24$lambda$17$lambda$16(ExploreViewModel exploreViewModel, AppRoute.ModalRouteShareInvestingStories.Action action) {
        exploreViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteShareInvestingStories(false, action, 1, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductInterests$lambda$24$lambda$18(ExploreViewModel exploreViewModel, UserEntity userEntity) {
        exploreViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteLiquidityPlusStories(userEntity.getPlatform(), null, false, 6, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductInterests$lambda$24$lambda$19(ExploreViewModel exploreViewModel) {
        exploreViewModel.onClickGsCard();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductInterestsRow.ProductInterest getProductInterests$lambda$24$lambda$22$lambda$21(final ExploreViewModel exploreViewModel) {
        return new ProductInterestsRow.ProductInterest(R.drawable.interest_illustration_thematic_investing, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16011getPortfolioTagThematicJxLJQgU(), new MfSParam[0]), MfTag.Style.Tip, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13416getDashboardProductInterestThematicTitleJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit productInterests$lambda$24$lambda$22$lambda$21$lambda$20;
                productInterests$lambda$24$lambda$22$lambda$21$lambda$20 = ExploreViewModel.getProductInterests$lambda$24$lambda$22$lambda$21$lambda$20(ExploreViewModel.this);
                return productInterests$lambda$24$lambda$22$lambda$21$lambda$20;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductInterests$lambda$24$lambda$22$lambda$21$lambda$20(ExploreViewModel exploreViewModel) {
        exploreViewModel.trackers.trackEvent(new TrackableEvent.ProductInterestThematicSelected());
        exploreViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToProductIntroPage(com.moneyfarm.sections.productintro.ProductIntroType.THEMATICS));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductInterests$lambda$24$lambda$23(ExploreViewModel exploreViewModel) {
        exploreViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteEsgStories(false, 1, null));
        return Unit.INSTANCE;
    }

    private final void onClickGsCard() {
        this.trackers.trackEvent(new TrackableEvent.ProductInterestGsSelected());
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToProductIntroPage(com.moneyfarm.sections.productintro.ProductIntroType.GS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AbsDashboardViewHolderModel> getFaqs() {
        List createListBuilder = CollectionsKt.createListBuilder();
        List<FaqList.Item> faqs = ProductUtils.INSTANCE.getFaqs(CollectionsKt.listOf((Object[]) new FaqList.Item[]{new FaqList.Item.Faq(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13699getExplorePageFaqsQuestion1JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13696getExplorePageFaqsAnswer1JxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit faqs$lambda$29$lambda$25;
                faqs$lambda$29$lambda$25 = ExploreViewModel.getFaqs$lambda$29$lambda$25(ExploreViewModel.this);
                return faqs$lambda$29$lambda$25;
            }
        }), new FaqList.Item.Faq(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13700getExplorePageFaqsQuestion2JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13697getExplorePageFaqsAnswer2JxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit faqs$lambda$29$lambda$26;
                faqs$lambda$29$lambda$26 = ExploreViewModel.getFaqs$lambda$29$lambda$26(ExploreViewModel.this);
                return faqs$lambda$29$lambda$26;
            }
        }), new FaqList.Item.Faq(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13701getExplorePageFaqsQuestion3JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13698getExplorePageFaqsAnswer3JxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit faqs$lambda$29$lambda$27;
                faqs$lambda$29$lambda$27 = ExploreViewModel.getFaqs$lambda$29$lambda$27(ExploreViewModel.this);
                return faqs$lambda$29$lambda$27;
            }
        }), new FaqList.Item.ReadMore(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13702getExplorePageFaqsReadMoreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13703getExplorePageFaqsReadMoreLinkJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreViewModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit faqs$lambda$29$lambda$28;
                faqs$lambda$29$lambda$28 = ExploreViewModel.getFaqs$lambda$29$lambda$28(ExploreViewModel.this);
                return faqs$lambda$29$lambda$28;
            }
        })}));
        if (faqs != null) {
            createListBuilder.add(new FaqsRow(faqs));
        }
        return CollectionsKt.build(createListBuilder);
    }

    private static final void getFaqs$lambda$29$onItemTrack(ExploreViewModel exploreViewModel, int i) {
        exploreViewModel.trackers.trackEvent(new TrackableEvent.ExploreFaqItemStarted(i));
    }

    private static final void getFaqs$lambda$29$onReadMoreTrack(ExploreViewModel exploreViewModel) {
        exploreViewModel.trackers.trackEvent(new TrackableEvent.ExploreFaqMoreStarted());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqs$lambda$29$lambda$25(ExploreViewModel exploreViewModel) {
        getFaqs$lambda$29$onItemTrack(exploreViewModel, 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqs$lambda$29$lambda$26(ExploreViewModel exploreViewModel) {
        getFaqs$lambda$29$onItemTrack(exploreViewModel, 2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqs$lambda$29$lambda$27(ExploreViewModel exploreViewModel) {
        getFaqs$lambda$29$onItemTrack(exploreViewModel, 3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqs$lambda$29$lambda$28(ExploreViewModel exploreViewModel) {
        getFaqs$lambda$29$onReadMoreTrack(exploreViewModel);
        return Unit.INSTANCE;
    }

    public final void onAction(UiModelCta.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof ExploreAction)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        ExploreAction exploreAction = (ExploreAction) action;
        if (exploreAction instanceof ExploreAction.NavigateToExplore) {
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToExplore(true));
        } else {
            if (!(exploreAction instanceof ExploreAction.NavigateToLiquidityPlusStories)) {
                throw new NoWhenBranchMatchedException();
            }
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToExplore(true));
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteLiquidityPlusStories(((ExploreAction.NavigateToLiquidityPlusStories) action).getPlatform(), null, false, 6, null));
        }
    }

    /* compiled from: ExploreViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel$ExploreAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "NavigateToExplore", "NavigateToLiquidityPlusStories", "Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel$ExploreAction$NavigateToExplore;", "Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel$ExploreAction$NavigateToLiquidityPlusStories;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface ExploreAction extends UiModelCta.Action {

        /* compiled from: ExploreViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel$ExploreAction$NavigateToExplore;", "Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel$ExploreAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NavigateToExplore implements ExploreAction {
            public static final int $stable = 0;
            public static final NavigateToExplore INSTANCE = new NavigateToExplore();
            public static final Parcelable.Creator<NavigateToExplore> CREATOR = new Creator();

            /* compiled from: ExploreViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<NavigateToExplore> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToExplore createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return NavigateToExplore.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToExplore[] newArray(int i) {
                    return new NavigateToExplore[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavigateToExplore)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -618436747;
            }

            public String toString() {
                return "NavigateToExplore";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private NavigateToExplore() {
            }
        }

        /* compiled from: ExploreViewModel.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel$ExploreAction$NavigateToLiquidityPlusStories;", "Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel$ExploreAction;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NavigateToLiquidityPlusStories implements ExploreAction {
            public static final int $stable = 0;
            public static final Parcelable.Creator<NavigateToLiquidityPlusStories> CREATOR = new Creator();
            private final PlatformEntity platform;

            /* compiled from: ExploreViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<NavigateToLiquidityPlusStories> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToLiquidityPlusStories createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new NavigateToLiquidityPlusStories(PlatformEntity.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToLiquidityPlusStories[] newArray(int i) {
                    return new NavigateToLiquidityPlusStories[i];
                }
            }

            public static /* synthetic */ NavigateToLiquidityPlusStories copy$default(NavigateToLiquidityPlusStories navigateToLiquidityPlusStories, PlatformEntity platformEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    platformEntity = navigateToLiquidityPlusStories.platform;
                }
                return navigateToLiquidityPlusStories.copy(platformEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final PlatformEntity getPlatform() {
                return this.platform;
            }

            public final NavigateToLiquidityPlusStories copy(PlatformEntity platform) {
                Intrinsics.checkNotNullParameter(platform, "platform");
                return new NavigateToLiquidityPlusStories(platform);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NavigateToLiquidityPlusStories) && this.platform == ((NavigateToLiquidityPlusStories) other).platform;
            }

            public int hashCode() {
                return this.platform.hashCode();
            }

            public String toString() {
                return "NavigateToLiquidityPlusStories(platform=" + this.platform + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.platform.name());
            }

            public NavigateToLiquidityPlusStories(PlatformEntity platform) {
                Intrinsics.checkNotNullParameter(platform, "platform");
                this.platform = platform;
            }

            public final PlatformEntity getPlatform() {
                return this.platform;
            }
        }
    }
}
