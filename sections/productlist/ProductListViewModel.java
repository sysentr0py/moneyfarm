package com.moneyfarm.sections.productlist;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import com.moneyfarm.sections.dashboard.shared.models.FaqsRow;
import com.moneyfarm.sections.dashboard.shared.models.ProductListHeaderRow;
import com.moneyfarm.sections.dashboard.shared.models.SectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.models.SelectionDetailedRow;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyType;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.ui.FaqList;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductListViewModel.kt */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 62\u00020\u0001:\u0003678B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013J*\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017H\u0002JN\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00182\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00182\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0018H\u0002J\u0012\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'H\u0002J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0018H\u0007J\u0018\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020'2\u0006\u0010 \u001a\u00020!H\u0002J\u001a\u0010,\u001a\u0004\u0018\u00010%2\u0006\u0010+\u001a\u00020'2\u0006\u0010 \u001a\u00020!H\u0002J,\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0003J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u000202H\u0007J\u0010\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u000205H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u00069"}, d2 = {"Lcom/moneyfarm/sections/productlist/ProductListViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "mContentsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/productlist/ProductListViewModel$UIState;", "contentsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getContentsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "fetchContents", "", "selectDataSet", "dataSet", "Lcom/moneyfarm/sections/productlist/ProductListViewModel$UIState$DataSet;", "getSelectedDataSet", "selectedDataSet", ECommerceParamNames.PRODUCTS, "", "", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "getProducts", "Lcom/moneyfarm/domain/entities/products/ProductsEntity$Product;", "accounts", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "applications", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "productIds", "", "getAdviceAndExecutionEntry", "Lcom/moneyfarm/sections/dashboard/shared/models/SelectionDetailedRow;", "investmentType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "getAdviceAndExecutionTags", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "getDiscretionaryEntry", "type", "getXoEntry", "getInfo", "faqs", "getFaqs", "onProductSelected", "productType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "onAction", UrlHandler.ACTION, "Lcom/moneyfarm/sections/productlist/ProductListViewModel$Action;", "Companion", "UIState", "Action", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductListViewModel extends MfViewModel {
    private final StateFlow<UIState> contentsFlow;
    private final MutableStateFlow<UIState> mContentsFlow;
    private final Trackers trackers;
    private final UserDataSource userDataSource;
    public static final int $stable = 8;

    /* compiled from: ProductListViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[InvestmentStrategyEntity.values().length];
            try {
                iArr[InvestmentStrategyEntity.Discretionary.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvestmentStrategyEntity.Advisory.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InvestmentStrategyEntity.XO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InvestmentStrategyEntity.AdviceAndExecution.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioTypeEntity.values().length];
            try {
                iArr2[PortfolioTypeEntity.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PortfolioTypeEntity.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PortfolioTypeEntity.JISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PortfolioTypeEntity.PIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PortfolioTypeEntity.SIPP.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PortfolioTypeEntity.LIFE_INSURANCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PlatformEntity.values().length];
            try {
                iArr3[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[UIState.DataSet.values().length];
            try {
                iArr4[UIState.DataSet.Discretionary.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[UIState.DataSet.Xo.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public ProductListViewModel(UserDataSource userDataSource, Trackers trackers) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.userDataSource = userDataSource;
        this.trackers = trackers;
        MutableStateFlow<UIState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UIState(null, null, null, null, null, 31, null));
        this.mContentsFlow = MutableStateFlow;
        this.contentsFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* compiled from: ProductListViewModel.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001'Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0005\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u001b\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0005HÆ\u0003J\u001b\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003Jk\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u00052\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R#\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/productlist/ProductListViewModel$UIState;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "selectedDataSet", "Lcom/moneyfarm/sections/productlist/ProductListViewModel$UIState$DataSet;", "headers", "", "Lcom/moneyfarm/sections/dashboard/shared/models/ProductListHeaderRow;", ECommerceParamNames.PRODUCTS, "", "info", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "<init>", "(Lcom/moneyfarm/sections/productlist/ProductListViewModel$UIState$DataSet;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lcom/moneyfarm/ui/viewholder/ViewHolderState;)V", "getSelectedDataSet", "()Lcom/moneyfarm/sections/productlist/ProductListViewModel$UIState$DataSet;", "getHeaders", "()Ljava/util/Map;", "getProducts", "getInfo", "getViewHolderState", "()Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "sortedItems", "getSortedItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "DataSet", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UIState extends AbsDashboardViewHolderModel {
        public static final int $stable = 8;
        private final Map<DataSet, ProductListHeaderRow> headers;
        private final Map<DataSet, List<AbsDashboardViewHolderModel>> info;
        private final Map<DataSet, List<AbsDashboardViewHolderModel>> products;
        private final DataSet selectedDataSet;
        private final ViewHolderState viewHolderState;

        public UIState() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ UIState copy$default(UIState uIState, DataSet dataSet, Map map, Map map2, Map map3, ViewHolderState viewHolderState, int i, Object obj) {
            if ((i & 1) != 0) {
                dataSet = uIState.selectedDataSet;
            }
            if ((i & 2) != 0) {
                map = uIState.headers;
            }
            if ((i & 4) != 0) {
                map2 = uIState.products;
            }
            if ((i & 8) != 0) {
                map3 = uIState.info;
            }
            if ((i & 16) != 0) {
                viewHolderState = uIState.viewHolderState;
            }
            ViewHolderState viewHolderState2 = viewHolderState;
            Map map4 = map2;
            return uIState.copy(dataSet, map, map4, map3, viewHolderState2);
        }

        /* renamed from: component1, reason: from getter */
        public final DataSet getSelectedDataSet() {
            return this.selectedDataSet;
        }

        public final Map<DataSet, ProductListHeaderRow> component2() {
            return this.headers;
        }

        public final Map<DataSet, List<AbsDashboardViewHolderModel>> component3() {
            return this.products;
        }

        public final Map<DataSet, List<AbsDashboardViewHolderModel>> component4() {
            return this.info;
        }

        /* renamed from: component5, reason: from getter */
        public final ViewHolderState getViewHolderState() {
            return this.viewHolderState;
        }

        public final UIState copy(DataSet selectedDataSet, Map<DataSet, ProductListHeaderRow> headers, Map<DataSet, ? extends List<? extends AbsDashboardViewHolderModel>> products, Map<DataSet, ? extends List<? extends AbsDashboardViewHolderModel>> info, ViewHolderState viewHolderState) {
            Intrinsics.checkNotNullParameter(selectedDataSet, "selectedDataSet");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(products, "products");
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
            return new UIState(selectedDataSet, headers, products, info, viewHolderState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIState)) {
                return false;
            }
            UIState uIState = (UIState) other;
            return this.selectedDataSet == uIState.selectedDataSet && Intrinsics.areEqual(this.headers, uIState.headers) && Intrinsics.areEqual(this.products, uIState.products) && Intrinsics.areEqual(this.info, uIState.info) && this.viewHolderState == uIState.viewHolderState;
        }

        public int hashCode() {
            return (((((((this.selectedDataSet.hashCode() * 31) + this.headers.hashCode()) * 31) + this.products.hashCode()) * 31) + this.info.hashCode()) * 31) + this.viewHolderState.hashCode();
        }

        public String toString() {
            return "UIState(selectedDataSet=" + this.selectedDataSet + ", headers=" + this.headers + ", products=" + this.products + ", info=" + this.info + ", viewHolderState=" + this.viewHolderState + ")";
        }

        public /* synthetic */ UIState(DataSet dataSet, Map map, Map map2, Map map3, ViewHolderState viewHolderState, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? DataSet.Discretionary : dataSet, (i & 2) != 0 ? MapsKt.emptyMap() : map, (i & 4) != 0 ? MapsKt.emptyMap() : map2, (i & 8) != 0 ? MapsKt.emptyMap() : map3, (i & 16) != 0 ? ViewHolderState.NOT_READY : viewHolderState);
        }

        public final DataSet getSelectedDataSet() {
            return this.selectedDataSet;
        }

        public final Map<DataSet, ProductListHeaderRow> getHeaders() {
            return this.headers;
        }

        public final Map<DataSet, List<AbsDashboardViewHolderModel>> getProducts() {
            return this.products;
        }

        public final Map<DataSet, List<AbsDashboardViewHolderModel>> getInfo() {
            return this.info;
        }

        public final ViewHolderState getViewHolderState() {
            return this.viewHolderState;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public UIState(DataSet selectedDataSet, Map<DataSet, ProductListHeaderRow> headers, Map<DataSet, ? extends List<? extends AbsDashboardViewHolderModel>> products, Map<DataSet, ? extends List<? extends AbsDashboardViewHolderModel>> info, ViewHolderState viewHolderState) {
            super(viewHolderState, null, 2, null);
            Intrinsics.checkNotNullParameter(selectedDataSet, "selectedDataSet");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(products, "products");
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
            this.selectedDataSet = selectedDataSet;
            this.headers = headers;
            this.products = products;
            this.info = info;
            this.viewHolderState = viewHolderState;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: ProductListViewModel.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tj\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/productlist/ProductListViewModel$UIState$DataSet;", "", "<init>", "(Ljava/lang/String;I)V", "Discretionary", "Xo", "label", "", "getLabel", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class DataSet {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ DataSet[] $VALUES;
            public static final DataSet Discretionary = new DataSet("Discretionary", 0);
            public static final DataSet Xo = new DataSet("Xo", 1);

            /* compiled from: ProductListViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[DataSet.values().length];
                    try {
                        iArr[DataSet.Discretionary.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[DataSet.Xo.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            private static final /* synthetic */ DataSet[] $values() {
                return new DataSet[]{Discretionary, Xo};
            }

            public static EnumEntries<DataSet> getEntries() {
                return $ENTRIES;
            }

            public static DataSet valueOf(String str) {
                return (DataSet) Enum.valueOf(DataSet.class, str);
            }

            public static DataSet[] values() {
                return (DataSet[]) $VALUES.clone();
            }

            private DataSet(String str, int i) {
            }

            static {
                DataSet[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            public final String getLabel() {
                String m12815getAccountSelectionSwitcherManagedPortfoliosJxLJQgU;
                MfS.Companion companion = MfS.INSTANCE;
                int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
                if (i == 1) {
                    m12815getAccountSelectionSwitcherManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m12815getAccountSelectionSwitcherManagedPortfoliosJxLJQgU();
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12815getAccountSelectionSwitcherManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m12816getAccountSelectionSwitcherShareInvestingJxLJQgU();
                }
                return companion.m12700smithersCeaDx_A(m12815getAccountSelectionSwitcherManagedPortfoliosJxLJQgU, new MfSParam[0]);
            }
        }

        public final List<AbsDashboardViewHolderModel> getSortedItems() {
            return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(this.headers.get(this.selectedDataSet)), (Iterable) this.products.getOrDefault(this.selectedDataSet, CollectionsKt.emptyList())), (Iterable) this.info.getOrDefault(this.selectedDataSet, CollectionsKt.emptyList()));
        }
    }

    public final StateFlow<UIState> getContentsFlow() {
        return this.contentsFlow;
    }

    public final void fetchContents() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductListViewModel$fetchContents$1(this, null), 3, null);
    }

    public final void selectDataSet(UIState.DataSet dataSet) {
        UIState value;
        UIState uIState;
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        MutableStateFlow<UIState> mutableStateFlow = this.mContentsFlow;
        do {
            value = mutableStateFlow.getValue();
            uIState = value;
        } while (!mutableStateFlow.compareAndSet(value, UIState.copy$default(uIState, uIState.getViewHolderState() == ViewHolderState.READY ? getSelectedDataSet(dataSet, uIState.getProducts()) : dataSet, null, null, null, null, 30, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UIState.DataSet getSelectedDataSet(UIState.DataSet selectedDataSet, Map<UIState.DataSet, ? extends List<? extends AbsDashboardViewHolderModel>> products) {
        List<? extends AbsDashboardViewHolderModel> list = products.get(selectedDataSet);
        return (list == null || list.isEmpty()) ? UIState.DataSet.Discretionary : selectedDataSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AbsDashboardViewHolderModel> getProducts(List<ProductsEntity.Product> products, List<AccountEntity> accounts, List<PortfolioApplicationEntity> applications, final PlatformEntity platform, List<String> productIds) {
        SelectionDetailedRow discretionaryEntry;
        List createListBuilder = CollectionsKt.createListBuilder();
        ArrayList arrayList = new ArrayList();
        for (Object obj : products) {
            if (productIds.contains(((ProductsEntity.Product) obj).getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList<ProductsEntity.Product> arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            for (ProductsEntity.Product product : arrayList2) {
                int i = WhenMappings.$EnumSwitchMapping$0[product.getInvestmentStrategy().ordinal()];
                if (i == 1 || i == 2) {
                    discretionaryEntry = getDiscretionaryEntry(product.getInvestmentType(), platform);
                } else if (i == 3) {
                    discretionaryEntry = getXoEntry(product.getInvestmentType(), platform);
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    discretionaryEntry = getAdviceAndExecutionEntry(product.getInvestmentType());
                }
                if (discretionaryEntry != null) {
                    arrayList3.add(discretionaryEntry);
                }
            }
            createListBuilder.addAll(arrayList3);
        }
        if (!createListBuilder.isEmpty() && applications.isEmpty() && !isNotAttached.hasPortfolios(accounts) && FeatureProviders.INSTANCE.isEnabled(new Feature.GuidedJourneyPostSignup())) {
            createListBuilder.add(new AlertRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12808getAccountSelectionGuidedJourneyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12807getAccountSelectionGuidedJourneyTextJxLJQgU(), new MfSParam[0]), null, new AlertCta.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12806getAccountSelectionGuidedJourneyLinkJxLJQgU(), new MfSParam[0]), null, new Function0() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit products$lambda$5$lambda$4;
                    products$lambda$5$lambda$4 = ProductListViewModel.getProducts$lambda$5$lambda$4(ProductListViewModel.this, platform);
                    return products$lambda$5$lambda$4;
                }
            }, 2, null), false, 20, null));
        }
        return CollectionsKt.build(createListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProducts$lambda$5$lambda$4(ProductListViewModel productListViewModel, PlatformEntity platformEntity) {
        productListViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToGuidedJourney(new GuidedJourneyType.Explore(platformEntity), false, 2, null));
        return Unit.INSTANCE;
    }

    private final SelectionDetailedRow getAdviceAndExecutionEntry(PortfolioTypeEntity investmentType) {
        switch (WhenMappings.$EnumSwitchMapping$1[investmentType.ordinal()]) {
            case 1:
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13299x675c7c4b(), new MfSParam[0]);
                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13298xe0b6c2f(), new MfSParam[0]);
                List<UiModelTag> adviceAndExecutionTags = getAdviceAndExecutionTags();
                int m11292constructorimpl = Illustration.Drawable.m11292constructorimpl(R.drawable.product_illustration_gia_advice_and_execution_small);
                return new SelectionDetailedRow(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, null, null, Illustration.Drawable.m11291boximpl(m11292constructorimpl), adviceAndExecutionTags, new View.OnClickListener() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductListViewModel.getAdviceAndExecutionEntry$lambda$6(ProductListViewModel.this, view);
                    }
                }, 12, null);
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAdviceAndExecutionEntry$lambda$6(ProductListViewModel productListViewModel, View view) {
        productListViewModel.onProductSelected(ProductIntroType.GIA_ADVICE_AND_EXECUTION);
    }

    public final List<UiModelTag> getAdviceAndExecutionTags() {
        return CollectionsKt.emptyList();
    }

    private final SelectionDetailedRow getDiscretionaryEntry(PortfolioTypeEntity type, PlatformEntity platform) {
        List listOf;
        switch (WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
            case 1:
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13302x6c44e8d6(), new MfSParam[0]);
                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13301x9ef5047a(), new MfSParam[0]);
                int i = WhenMappings.$EnumSwitchMapping$2[platform.ordinal()];
                if (i == 1) {
                    listOf = CollectionsKt.listOf(Companion.Tags.INSTANCE.unlimitedContribution());
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    listOf = CollectionsKt.listOf((Object[]) new UiModelTag[]{Companion.Tags.INSTANCE.taxEfficiency(), Companion.Tags.INSTANCE.pac()});
                }
                return new SelectionDetailedRow(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, null, null, Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.product_illustration_gia_small)), listOf, new View.OnClickListener() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductListViewModel.getDiscretionaryEntry$lambda$7(ProductListViewModel.this, view);
                    }
                }, 12, null);
            case 2:
                return new SelectionDetailedRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13304xb1facb1e(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13303x29fa10c2(), new MfSParam[0]), null, null, Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.product_illustration_isa_small)), CollectionsKt.listOf(Companion.Tags.INSTANCE.taxEfficiency()), new View.OnClickListener() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda10
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductListViewModel.getDiscretionaryEntry$lambda$8(ProductListViewModel.this, view);
                    }
                }, 12, null);
            case 3:
                return new SelectionDetailedRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13306x8058d0da(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13305x9213d97e(), new MfSParam[0]), null, null, Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.product_illustration_jisa_small)), CollectionsKt.listOf((Object[]) new UiModelTag[]{Companion.Tags.INSTANCE.taxEfficiency(), Companion.Tags.INSTANCE.succession()}), new View.OnClickListener() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda11
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductListViewModel.getDiscretionaryEntry$lambda$9(ProductListViewModel.this, view);
                    }
                }, 12, null);
            case 4:
                return new SelectionDetailedRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13310x966485fe(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13309xec2423a2(), new MfSParam[0]), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14442getMfmFutureDistributorDisclaimerLabelShortJxLJQgU(), new MfSParam(MfSParam.Key.DistributorName.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14437getMfmFutureDistributorDisclaimerDistributorNameJxLJQgU(), new MfSParam[0]))), Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.product_illustration_pension_small)), CollectionsKt.listOf((Object[]) new UiModelTag[]{Companion.Tags.INSTANCE.taxEfficiency(), Companion.Tags.INSTANCE.pac(), Companion.Tags.INSTANCE.succession()}), new View.OnClickListener() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda12
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductListViewModel.getDiscretionaryEntry$lambda$10(ProductListViewModel.this, view);
                    }
                }, 4, null);
            case 5:
                return new SelectionDetailedRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13312x84be3071(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13311x9a82ebd5(), new MfSParam[0]), null, null, Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.product_illustration_pension_small)), CollectionsKt.listOf((Object[]) new UiModelTag[]{Companion.Tags.INSTANCE.taxEfficiency(), Companion.Tags.INSTANCE.retirement()}), new View.OnClickListener() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda13
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductListViewModel.getDiscretionaryEntry$lambda$11(ProductListViewModel.this, view);
                    }
                }, 12, null);
            case 6:
                return new SelectionDetailedRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13308xe1e4b2d7(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13307xfb89bb(), new MfSParam[0]), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14442getMfmFutureDistributorDisclaimerLabelShortJxLJQgU(), new MfSParam(MfSParam.Key.DistributorName.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14437getMfmFutureDistributorDisclaimerDistributorNameJxLJQgU(), new MfSParam[0]))), Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.product_illustration_insurance_small)), CollectionsKt.listOf((Object[]) new UiModelTag[]{Companion.Tags.INSTANCE.taxEfficiency(), Companion.Tags.INSTANCE.succession()}), new View.OnClickListener() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda14
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductListViewModel.getDiscretionaryEntry$lambda$12(ProductListViewModel.this, view);
                    }
                }, 4, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDiscretionaryEntry$lambda$7(ProductListViewModel productListViewModel, View view) {
        productListViewModel.onProductSelected(ProductIntroType.GIA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDiscretionaryEntry$lambda$8(ProductListViewModel productListViewModel, View view) {
        productListViewModel.onProductSelected(ProductIntroType.ISA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDiscretionaryEntry$lambda$9(ProductListViewModel productListViewModel, View view) {
        productListViewModel.onProductSelected(ProductIntroType.JISA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDiscretionaryEntry$lambda$10(ProductListViewModel productListViewModel, View view) {
        productListViewModel.onProductSelected(ProductIntroType.PIP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDiscretionaryEntry$lambda$11(ProductListViewModel productListViewModel, View view) {
        productListViewModel.onProductSelected(ProductIntroType.SIPP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDiscretionaryEntry$lambda$12(ProductListViewModel productListViewModel, View view) {
        productListViewModel.onProductSelected(ProductIntroType.LIFE_INSURANCE);
    }

    private final SelectionDetailedRow getXoEntry(PortfolioTypeEntity type, PlatformEntity platform) {
        List listOf;
        int i;
        int i2 = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return null;
            }
            return new SelectionDetailedRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13316getCreatePortfolioPortfolioChoiceShareInvestingISATitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13315x474ccecc(), new MfSParam[0]), null, null, Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.product_illustration_isa_small)), CollectionsKt.listOf(Companion.Tags.INSTANCE.taxEfficiency()), new View.OnClickListener() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProductListViewModel.getXoEntry$lambda$14(ProductListViewModel.this, view);
                }
            }, 12, null);
        }
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13314getCreatePortfolioPortfolioChoiceShareInvestingGIATitleJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13313xbc47c284(), new MfSParam[0]);
        int i3 = WhenMappings.$EnumSwitchMapping$2[platform.ordinal()];
        if (i3 == 1) {
            listOf = CollectionsKt.listOf(Companion.Tags.INSTANCE.unlimitedContribution());
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            listOf = CollectionsKt.listOf((Object[]) new UiModelTag[]{Companion.Tags.INSTANCE.itEuMarket(), Companion.Tags.INSTANCE.usaMarket()});
        }
        List list = listOf;
        int i4 = WhenMappings.$EnumSwitchMapping$2[platform.ordinal()];
        if (i4 == 1) {
            i = R.drawable.product_illustration_gia_small;
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.drawable.product_illustration_gia_xo_it_small;
        }
        return new SelectionDetailedRow(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, null, null, Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(i)), list, new View.OnClickListener() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductListViewModel.getXoEntry$lambda$13(ProductListViewModel.this, view);
            }
        }, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getXoEntry$lambda$13(ProductListViewModel productListViewModel, View view) {
        productListViewModel.onProductSelected(ProductIntroType.GIA_XO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getXoEntry$lambda$14(ProductListViewModel productListViewModel, View view) {
        productListViewModel.onProductSelected(ProductIntroType.ISA_XO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AbsDashboardViewHolderModel> getInfo(UIState.DataSet dataSet, final PlatformEntity platform, List<? extends AbsDashboardViewHolderModel> faqs) {
        String m12700smithersCeaDx_A;
        List listOf;
        ActionCardRow consultantActionCard;
        List createListBuilder = CollectionsKt.createListBuilder();
        int i = WhenMappings.$EnumSwitchMapping$3[dataSet.ordinal()];
        if (i == 1) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12813getAccountSelectionMoreInfoTitleManagedPortfoliosJxLJQgU(), new MfSParam[0]);
            listOf = CollectionsKt.listOf((Object[]) new ActionCardRow[]{ProductUtils.INSTANCE.getPackagesCard(new Function0() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit info$lambda$18$lambda$15;
                    info$lambda$18$lambda$15 = ProductListViewModel.getInfo$lambda$18$lambda$15(ProductListViewModel.this);
                    return info$lambda$18$lambda$15;
                }
            }), ProductUtils.INSTANCE.getPerformanceCard(new Function0() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit info$lambda$18$lambda$16;
                    info$lambda$18$lambda$16 = ProductListViewModel.getInfo$lambda$18$lambda$16(ProductListViewModel.this, platform);
                    return info$lambda$18$lambda$16;
                }
            })});
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12814getAccountSelectionMoreInfoTitleShareInvestingJxLJQgU(), new MfSParam[0]);
            int i2 = WhenMappings.$EnumSwitchMapping$2[platform.ordinal()];
            if (i2 == 1) {
                consultantActionCard = ProductUtils.INSTANCE.getConsultantActionCard(new Function0() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit info$lambda$18$lambda$17;
                        info$lambda$18$lambda$17 = ProductListViewModel.getInfo$lambda$18$lambda$17(ProductListViewModel.this);
                        return info$lambda$18$lambda$17;
                    }
                });
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                consultantActionCard = null;
            }
            listOf = CollectionsKt.listOfNotNull(consultantActionCard);
        }
        String str = m12700smithersCeaDx_A;
        List list = listOf;
        if (!list.isEmpty() || !faqs.isEmpty()) {
            createListBuilder.add(new SectionTitleRow(str, null, null, null, 14, null));
        }
        createListBuilder.addAll(list);
        createListBuilder.addAll(faqs);
        return CollectionsKt.build(createListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getInfo$lambda$18$lambda$15(ProductListViewModel productListViewModel) {
        productListViewModel.onAction(Action.ShowPackages.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getInfo$lambda$18$lambda$16(ProductListViewModel productListViewModel, PlatformEntity platformEntity) {
        productListViewModel.onAction(new Action.ShowPerformance(platformEntity));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getInfo$lambda$18$lambda$17(ProductListViewModel productListViewModel) {
        productListViewModel.onAction(new Action.ShowConsultant(AppRoute.ModalRouteContactUs.CALL_REASON_XO));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AbsDashboardViewHolderModel> getFaqs(UIState.DataSet dataSet) {
        List<FaqList.Item> faqsDiscretionary;
        List createListBuilder = CollectionsKt.createListBuilder();
        int i = WhenMappings.$EnumSwitchMapping$3[dataSet.ordinal()];
        if (i == 1) {
            faqsDiscretionary = ProductUtils.INSTANCE.getFaqsDiscretionary(new Function1() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit faqs$lambda$23$lambda$19;
                    faqs$lambda$23$lambda$19 = ProductListViewModel.getFaqs$lambda$23$lambda$19(ProductListViewModel.this, ((Integer) obj).intValue());
                    return faqs$lambda$23$lambda$19;
                }
            }, new Function0() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit faqs$lambda$23$lambda$20;
                    faqs$lambda$23$lambda$20 = ProductListViewModel.getFaqs$lambda$23$lambda$20(ProductListViewModel.this);
                    return faqs$lambda$23$lambda$20;
                }
            });
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            faqsDiscretionary = ProductUtils.INSTANCE.getFaqsXo(new Function1() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit faqs$lambda$23$lambda$21;
                    faqs$lambda$23$lambda$21 = ProductListViewModel.getFaqs$lambda$23$lambda$21(ProductListViewModel.this, ((Integer) obj).intValue());
                    return faqs$lambda$23$lambda$21;
                }
            }, new Function0() { // from class: com.moneyfarm.sections.productlist.ProductListViewModel$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit faqs$lambda$23$lambda$22;
                    faqs$lambda$23$lambda$22 = ProductListViewModel.getFaqs$lambda$23$lambda$22(ProductListViewModel.this);
                    return faqs$lambda$23$lambda$22;
                }
            });
        }
        if (faqsDiscretionary != null) {
            createListBuilder.add(new FaqsRow(faqsDiscretionary));
        }
        return CollectionsKt.build(createListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqs$lambda$23$lambda$19(ProductListViewModel productListViewModel, int i) {
        productListViewModel.trackers.trackEvent(new TrackableEvent.ProductListFaqItemStarted(TrackableEvent.ProductListFaqItemStarted.Type.ManagedPortfolios, i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqs$lambda$23$lambda$20(ProductListViewModel productListViewModel) {
        productListViewModel.trackers.trackEvent(new TrackableEvent.ProductListFaqMoreStarted(TrackableEvent.ProductListFaqMoreStarted.Type.ManagedPortfolios));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqs$lambda$23$lambda$21(ProductListViewModel productListViewModel, int i) {
        productListViewModel.trackers.trackEvent(new TrackableEvent.ProductListFaqItemStarted(TrackableEvent.ProductListFaqItemStarted.Type.ShareInvesting, i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFaqs$lambda$23$lambda$22(ProductListViewModel productListViewModel) {
        productListViewModel.trackers.trackEvent(new TrackableEvent.ProductListFaqMoreStarted(TrackableEvent.ProductListFaqMoreStarted.Type.ShareInvesting));
        return Unit.INSTANCE;
    }

    public final void onProductSelected(ProductIntroType productType) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToNewProductIntroPage(productType, null, null, null, 14, null));
    }

    private final void onAction(Action action) {
        if (action instanceof Action.ShowConsultant) {
            this.trackers.trackEvent(new TrackableEvent.ProductListConsultantStarted());
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.ProductList, null, ((Action.ShowConsultant) action).getBookACallReason(), false, 10, null));
        } else if (action instanceof Action.ShowPackages) {
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToPackages());
        } else {
            if (!(action instanceof Action.ShowPerformance)) {
                throw new NoWhenBranchMatchedException();
            }
            this.trackers.trackEvent(new TrackableEvent.ProductListPerformanceStarted());
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToPerformanceBottomSheet(((Action.ShowPerformance) action).getPlatform()));
        }
    }

    /* compiled from: ProductListViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/productlist/ProductListViewModel$Action;", "", "ShowConsultant", "ShowPackages", "ShowPerformance", "Lcom/moneyfarm/sections/productlist/ProductListViewModel$Action$ShowConsultant;", "Lcom/moneyfarm/sections/productlist/ProductListViewModel$Action$ShowPackages;", "Lcom/moneyfarm/sections/productlist/ProductListViewModel$Action$ShowPerformance;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Action {

        /* compiled from: ProductListViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/productlist/ProductListViewModel$Action$ShowConsultant;", "Lcom/moneyfarm/sections/productlist/ProductListViewModel$Action;", "bookACallReason", "", "<init>", "(Ljava/lang/String;)V", "getBookACallReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ShowConsultant implements Action {
            public static final int $stable = 0;
            private final String bookACallReason;

            public static /* synthetic */ ShowConsultant copy$default(ShowConsultant showConsultant, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = showConsultant.bookACallReason;
                }
                return showConsultant.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getBookACallReason() {
                return this.bookACallReason;
            }

            public final ShowConsultant copy(String bookACallReason) {
                return new ShowConsultant(bookACallReason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowConsultant) && Intrinsics.areEqual(this.bookACallReason, ((ShowConsultant) other).bookACallReason);
            }

            public int hashCode() {
                String str = this.bookACallReason;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "ShowConsultant(bookACallReason=" + this.bookACallReason + ")";
            }

            public ShowConsultant(String str) {
                this.bookACallReason = str;
            }

            public final String getBookACallReason() {
                return this.bookACallReason;
            }
        }

        /* compiled from: ProductListViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/productlist/ProductListViewModel$Action$ShowPackages;", "Lcom/moneyfarm/sections/productlist/ProductListViewModel$Action;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ShowPackages implements Action {
            public static final int $stable = 0;
            public static final ShowPackages INSTANCE = new ShowPackages();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowPackages)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -911971481;
            }

            public String toString() {
                return "ShowPackages";
            }

            private ShowPackages() {
            }
        }

        /* compiled from: ProductListViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/productlist/ProductListViewModel$Action$ShowPerformance;", "Lcom/moneyfarm/sections/productlist/ProductListViewModel$Action;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ShowPerformance implements Action {
            public static final int $stable = 0;
            private final PlatformEntity platform;

            public static /* synthetic */ ShowPerformance copy$default(ShowPerformance showPerformance, PlatformEntity platformEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    platformEntity = showPerformance.platform;
                }
                return showPerformance.copy(platformEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final PlatformEntity getPlatform() {
                return this.platform;
            }

            public final ShowPerformance copy(PlatformEntity platform) {
                Intrinsics.checkNotNullParameter(platform, "platform");
                return new ShowPerformance(platform);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowPerformance) && this.platform == ((ShowPerformance) other).platform;
            }

            public int hashCode() {
                return this.platform.hashCode();
            }

            public String toString() {
                return "ShowPerformance(platform=" + this.platform + ")";
            }

            public ShowPerformance(PlatformEntity platform) {
                Intrinsics.checkNotNullParameter(platform, "platform");
                this.platform = platform;
            }

            public final PlatformEntity getPlatform() {
                return this.platform;
            }
        }
    }
}
