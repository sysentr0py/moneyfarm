package com.moneyfarm.sections.portfolioanalytics.productdistribution;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.composables.models.BorderedListData;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductDistributionViewModel.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 22\u00020\u0001:\u000212B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eJ\u0006\u0010\u0012\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010J\u0006\u0010&\u001a\u00020\u0014J\u0006\u0010'\u001a\u00020#J\b\u0010(\u001a\u00020\u0014H\u0002J\u0012\u0010)\u001a\u00020\u00142\b\b\u0002\u0010*\u001a\u00020#H\u0002J$\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u000eH\u0082@¢\u0006\u0002\u00100R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u000e0\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u000e0\u001c0\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u00063"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/productdistribution/ProductDistributionViewModel;", "Landroidx/lifecycle/ViewModel;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/utils/PreferencesManager;)V", "segmentAmount", "", "segmentPercentage", "segments", "", "selectedSegment", "", "getSegments", "getSelectedSegment", "setSelectedSegment", "", "index", "itemsAmount", "", "Lcom/moneyfarm/sections/portfolioanalytics/productdistribution/ProductDistributionViewModel$UiItem;", "itemsPercentage", "_resultFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "resultFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getResultFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "privateModeFlow", "Lkotlinx/coroutines/flow/Flow;", "", "getPrivateModeFlow", "()Lkotlinx/coroutines/flow/Flow;", "onErrorRetry", "sensitiveContent", "fetchPortfolios", "onSegmentSelected", "forced", "buildItems", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "accounts", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "(Lcom/moneyfarm/domain/entities/user/UserEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "UiItem", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductDistributionViewModel extends ViewModel {
    private final MutableStateFlow<LiveDataResult<List<UiItem>>> _resultFlow;
    private final List<UiItem> itemsAmount;
    private final List<UiItem> itemsPercentage;
    private final PreferencesManager preferencesManager;
    private final StateFlow<LiveDataResult<List<UiItem>>> resultFlow;
    private final String segmentAmount;
    private final String segmentPercentage;
    private final List<String> segments;
    private int selectedSegment;
    private final UserDataSource userDataSource;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final List<ProductEntity> itemsSorting = CollectionsKt.listOf((Object[]) new ProductEntity[]{ProductEntity.IsaDiscretionary, ProductEntity.GiaDiscretionary, ProductEntity.GiaAdvisory, ProductEntity.PipDiscretionary, ProductEntity.SIPPDiscretionaryV2FAD, ProductEntity.SIPPDiscretionaryV2, ProductEntity.SIPPDiscretionary, ProductEntity.LifeInsuranceDiscretionary, ProductEntity.JisaDiscretionary, ProductEntity.GiaAdviceAndExecution, ProductEntity.IsaExecutionOnly, ProductEntity.GiaExecutionOnly, ProductEntity.IsaCash, ProductEntity.Unknown, null});
    private static final Comparator<Pair<ProductEntity, Double>> SortByProduct = new Comparator() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$special$$inlined$compareBy$1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            List list;
            List list2;
            ProductEntity productEntity = (ProductEntity) ((Pair) t).component1();
            list = ProductDistributionViewModel.itemsSorting;
            Integer valueOf = Integer.valueOf(list.indexOf(productEntity));
            ProductEntity productEntity2 = (ProductEntity) ((Pair) t2).component1();
            list2 = ProductDistributionViewModel.itemsSorting;
            return ComparisonsKt.compareValues(valueOf, Integer.valueOf(list2.indexOf(productEntity2)));
        }
    };

    /* compiled from: ProductDistributionViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProductEntity.values().length];
            try {
                iArr2[ProductEntity.GiaAdvisory.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ProductEntity.GiaDiscretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ProductEntity.IsaDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ProductEntity.JisaDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ProductEntity.PipDiscretionary.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ProductEntity.SIPPDiscretionary.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[ProductEntity.GiaAdviceAndExecution.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ProductEntity.GiaExecutionOnly.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[ProductEntity.IsaExecutionOnly.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[ProductEntity.IsaCash.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[ProductEntity.Unknown.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ProductDistributionViewModel(Datamanager datamanager, UserDataSource userDataSource, PreferencesManager preferencesManager) {
        String str;
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        this.userDataSource = userDataSource;
        this.preferencesManager = preferencesManager;
        int i = WhenMappings.$EnumSwitchMapping$0[datamanager.getPlatformEntity().ordinal()];
        if (i == 1) {
            str = "£";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "€";
        }
        this.segmentAmount = str;
        this.segmentPercentage = "%";
        this.segments = CollectionsKt.listOf((Object[]) new String[]{str, "%"});
        this.itemsAmount = new ArrayList();
        this.itemsPercentage = new ArrayList();
        MutableStateFlow<LiveDataResult<List<UiItem>>> MutableStateFlow = StateFlowKt.MutableStateFlow(new LiveDataResult.Loading(false, null, 3, null));
        this._resultFlow = MutableStateFlow;
        this.resultFlow = FlowKt.asStateFlow(MutableStateFlow);
        fetchPortfolios();
    }

    /* compiled from: ProductDistributionViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/productdistribution/ProductDistributionViewModel$UiItem;", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "data", "Lcom/moneyfarm/ds/composables/models/BorderedListData;", "<init>", "(DLcom/moneyfarm/ds/composables/models/BorderedListData;)V", "getAmount", "()D", "getData", "()Lcom/moneyfarm/ds/composables/models/BorderedListData;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UiItem {
        public static final int $stable = 8;
        private final double amount;
        private final BorderedListData data;

        public static /* synthetic */ UiItem copy$default(UiItem uiItem, double d, BorderedListData borderedListData, int i, Object obj) {
            if ((i & 1) != 0) {
                d = uiItem.amount;
            }
            if ((i & 2) != 0) {
                borderedListData = uiItem.data;
            }
            return uiItem.copy(d, borderedListData);
        }

        /* renamed from: component1, reason: from getter */
        public final double getAmount() {
            return this.amount;
        }

        /* renamed from: component2, reason: from getter */
        public final BorderedListData getData() {
            return this.data;
        }

        public final UiItem copy(double amount, BorderedListData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new UiItem(amount, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiItem)) {
                return false;
            }
            UiItem uiItem = (UiItem) other;
            return Double.compare(this.amount, uiItem.amount) == 0 && Intrinsics.areEqual(this.data, uiItem.data);
        }

        public int hashCode() {
            return (Double.hashCode(this.amount) * 31) + this.data.hashCode();
        }

        public String toString() {
            return "UiItem(amount=" + this.amount + ", data=" + this.data + ")";
        }

        public UiItem(double d, BorderedListData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.amount = d;
            this.data = data;
        }

        public final double getAmount() {
            return this.amount;
        }

        public final BorderedListData getData() {
            return this.data;
        }
    }

    public final List<String> getSegments() {
        return this.segments;
    }

    public final int getSelectedSegment() {
        return this.selectedSegment;
    }

    public final void setSelectedSegment(int index) {
        this.selectedSegment = index;
        onSegmentSelected$default(this, false, 1, null);
    }

    public final StateFlow<LiveDataResult<List<UiItem>>> getResultFlow() {
        return this.resultFlow;
    }

    public final Flow<Boolean> getPrivateModeFlow() {
        return this.preferencesManager.getPrivateModeFlow();
    }

    public final void onErrorRetry() {
        fetchPortfolios();
    }

    public final boolean sensitiveContent() {
        return Intrinsics.areEqual(this.segments.get(this.selectedSegment), this.segmentAmount);
    }

    private final void fetchPortfolios() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductDistributionViewModel$fetchPortfolios$1(this, null), 3, null);
    }

    static /* synthetic */ void onSegmentSelected$default(ProductDistributionViewModel productDistributionViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        productDistributionViewModel.onSegmentSelected(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSegmentSelected(boolean forced) {
        List<UiItem> list;
        if ((this._resultFlow.getValue() instanceof LiveDataResult.Success) || forced) {
            String str = this.segments.get(this.selectedSegment);
            if (Intrinsics.areEqual(str, this.segmentAmount)) {
                list = this.itemsAmount;
            } else {
                list = Intrinsics.areEqual(str, this.segmentPercentage) ? this.itemsPercentage : null;
            }
            if (list != null) {
                this._resultFlow.tryEmit(new LiveDataResult.Success(list));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0498  */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v54, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0223 -> B:10:0x0234). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x01a3 -> B:15:0x01c6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object buildItems(UserEntity userEntity, List<AccountEntity> list, Continuation<? super Boolean> continuation) {
        ProductDistributionViewModel$buildItems$1 productDistributionViewModel$buildItems$1;
        int i;
        ProductDistributionViewModel$buildItems$1 productDistributionViewModel$buildItems$12;
        ArrayList arrayList;
        Iterator it;
        int i2;
        int i3;
        Object obj;
        Object obj2;
        UserEntity userEntity2;
        List<AccountEntity> list2;
        Number marketValue;
        if (continuation instanceof ProductDistributionViewModel$buildItems$1) {
            productDistributionViewModel$buildItems$1 = (ProductDistributionViewModel$buildItems$1) continuation;
            if ((productDistributionViewModel$buildItems$1.label & Integer.MIN_VALUE) != 0) {
                productDistributionViewModel$buildItems$1.label -= Integer.MIN_VALUE;
                Object obj3 = productDistributionViewModel$buildItems$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productDistributionViewModel$buildItems$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    this.itemsAmount.clear();
                    this.itemsPercentage.clear();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : list) {
                        if (!((AccountEntity) obj4).getPortfolioPreviews().isEmpty()) {
                            arrayList2.add(obj4);
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj5 : arrayList2) {
                        String id = ((AccountEntity) obj5).getProduct().getId();
                        Object obj6 = linkedHashMap.get(id);
                        if (obj6 == null) {
                            obj6 = (List) new ArrayList();
                            linkedHashMap.put(id, obj6);
                        }
                        ((List) obj6).add(obj5);
                    }
                    Collection values = linkedHashMap.values();
                    productDistributionViewModel$buildItems$12 = productDistributionViewModel$buildItems$1;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(values, 10));
                    it = values.iterator();
                    i2 = 0;
                    i3 = 0;
                    obj = values;
                    obj2 = obj;
                    userEntity2 = userEntity;
                    list2 = list;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    double d = productDistributionViewModel$buildItems$1.D$0;
                    int i4 = productDistributionViewModel$buildItems$1.I$3;
                    int i5 = productDistributionViewModel$buildItems$1.I$2;
                    int i6 = productDistributionViewModel$buildItems$1.I$1;
                    int i7 = productDistributionViewModel$buildItems$1.I$0;
                    ?? r12 = (Collection) productDistributionViewModel$buildItems$1.L$11;
                    Iterator it2 = (Iterator) productDistributionViewModel$buildItems$1.L$9;
                    ProductEntity productEntity = (ProductEntity) productDistributionViewModel$buildItems$1.L$8;
                    List list3 = (List) productDistributionViewModel$buildItems$1.L$7;
                    Object obj7 = productDistributionViewModel$buildItems$1.L$6;
                    Iterator it3 = (Iterator) productDistributionViewModel$buildItems$1.L$5;
                    ?? r5 = (Collection) productDistributionViewModel$buildItems$1.L$4;
                    Object obj8 = (Iterable) productDistributionViewModel$buildItems$1.L$3;
                    Object obj9 = (Iterable) productDistributionViewModel$buildItems$1.L$2;
                    List<AccountEntity> list4 = (List) productDistributionViewModel$buildItems$1.L$1;
                    UserEntity userEntity3 = (UserEntity) productDistributionViewModel$buildItems$1.L$0;
                    ResultKt.throwOnFailure(obj3);
                    Object obj10 = obj8;
                    UserEntity userEntity4 = userEntity3;
                    Object portfolioDetail = obj3;
                    ArrayList arrayList3 = r12;
                    Iterator it4 = it3;
                    ProductDistributionViewModel$buildItems$1 productDistributionViewModel$buildItems$13 = productDistributionViewModel$buildItems$1;
                    list2 = list4;
                    List list5 = list3;
                    int i8 = i6;
                    ArrayList arrayList4 = r5;
                    ProductEntity productEntity2 = productEntity;
                    int i9 = i7;
                    Object next = obj7;
                    int i10 = i5;
                    obj = obj9;
                    PortfolioDefinition portfolioDefinition = (PortfolioDefinition) ((Either) portfolioDetail).getOrNull();
                    if (portfolioDefinition != null || (marketValue = portfolioDefinition.getMarketValue()) == null) {
                        return Boxing.boxBoolean(false);
                    }
                    double doubleValue = d + marketValue.doubleValue();
                    ArrayList arrayList5 = arrayList4;
                    double d2 = doubleValue;
                    Iterator it5 = it2;
                    int i11 = i9;
                    int i12 = i8;
                    ArrayList arrayList6 = arrayList3;
                    List list6 = list5;
                    userEntity2 = userEntity4;
                    if (!it5.hasNext()) {
                        List<AccountEntity> list7 = list2;
                        String str = (String) it5.next();
                        Object obj11 = obj;
                        UserDataSource userDataSource = this.userDataSource;
                        productDistributionViewModel$buildItems$13.L$0 = userEntity2;
                        userEntity4 = userEntity2;
                        productDistributionViewModel$buildItems$13.L$1 = SpillingKt.nullOutSpilledVariable(list7);
                        productDistributionViewModel$buildItems$13.L$2 = SpillingKt.nullOutSpilledVariable(obj11);
                        productDistributionViewModel$buildItems$13.L$3 = SpillingKt.nullOutSpilledVariable(obj10);
                        productDistributionViewModel$buildItems$13.L$4 = arrayList5;
                        productDistributionViewModel$buildItems$13.L$5 = it4;
                        productDistributionViewModel$buildItems$13.L$6 = SpillingKt.nullOutSpilledVariable(next);
                        productDistributionViewModel$buildItems$13.L$7 = SpillingKt.nullOutSpilledVariable(list6);
                        productDistributionViewModel$buildItems$13.L$8 = productEntity2;
                        productDistributionViewModel$buildItems$13.L$9 = it5;
                        productDistributionViewModel$buildItems$13.L$10 = SpillingKt.nullOutSpilledVariable(str);
                        productDistributionViewModel$buildItems$13.L$11 = arrayList6;
                        productDistributionViewModel$buildItems$13.I$0 = i11;
                        productDistributionViewModel$buildItems$13.I$1 = i12;
                        productDistributionViewModel$buildItems$13.I$2 = i10;
                        productDistributionViewModel$buildItems$13.I$3 = 0;
                        productDistributionViewModel$buildItems$13.D$0 = d2;
                        productDistributionViewModel$buildItems$13.label = 1;
                        portfolioDetail = userDataSource.getPortfolioDetail(str, productDistributionViewModel$buildItems$13);
                        if (portfolioDetail == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        arrayList4 = arrayList5;
                        d = d2;
                        list2 = list7;
                        obj = obj11;
                        list5 = list6;
                        arrayList3 = arrayList6;
                        i8 = i12;
                        i9 = i11;
                        it2 = it5;
                        PortfolioDefinition portfolioDefinition2 = (PortfolioDefinition) ((Either) portfolioDetail).getOrNull();
                        if (portfolioDefinition2 != null) {
                        }
                        return Boxing.boxBoolean(false);
                    }
                    arrayList6.add(TuplesKt.to(productEntity2, Boxing.boxDouble(d2)));
                    productDistributionViewModel$buildItems$12 = productDistributionViewModel$buildItems$13;
                    arrayList = arrayList5;
                    it = it4;
                    i2 = i11;
                    i3 = i12;
                    obj2 = obj10;
                    userEntity2 = userEntity2;
                    if (it.hasNext()) {
                        List plus = CollectionsKt.plus((Collection<? extends Pair>) arrayList, TuplesKt.to(null, Boxing.boxDouble(userEntity2.getFinancialInfo().getAvailableCash().doubleValue())));
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj12 : plus) {
                            if (((Number) ((Pair) obj12).getSecond()).doubleValue() > 0.0d) {
                                arrayList7.add(obj12);
                            }
                        }
                        List<Pair> sortedWith = CollectionsKt.sortedWith(arrayList7, SortByProduct);
                        boolean z = sortedWith instanceof Collection;
                        if (!z || !sortedWith.isEmpty()) {
                            for (Pair pair : sortedWith) {
                                List<String> managedProductIds = DomainmodelExtensionsKt.getManagedProductIds();
                                ProductEntity productEntity3 = (ProductEntity) pair.getFirst();
                                if (CollectionsKt.contains(managedProductIds, productEntity3 != null ? productEntity3.getKey() : null)) {
                                    ArrayList arrayList8 = new ArrayList();
                                    for (Object obj13 : sortedWith) {
                                        List<String> managedProductIds2 = DomainmodelExtensionsKt.getManagedProductIds();
                                        ProductEntity productEntity4 = (ProductEntity) ((Pair) obj13).getFirst();
                                        if (CollectionsKt.contains(managedProductIds2, productEntity4 != null ? productEntity4.getKey() : null)) {
                                            arrayList8.add(obj13);
                                        }
                                    }
                                    buildItems$lambda$18$addEntries(this, userEntity2, arrayList8);
                                    if (z || !sortedWith.isEmpty()) {
                                        for (Pair pair2 : sortedWith) {
                                            List<String> shareInvestingProductIds = DomainmodelExtensionsKt.getShareInvestingProductIds();
                                            ProductEntity productEntity5 = (ProductEntity) pair2.getFirst();
                                            if (CollectionsKt.contains(shareInvestingProductIds, productEntity5 != null ? productEntity5.getKey() : null)) {
                                                break;
                                            }
                                        }
                                    }
                                    if (FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts())) {
                                        buildItems$lambda$18$addItem(this, userEntity2, 0.0d, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13354x1e7c66c9(), new MfSParam[0]), new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$5
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                                                return Color.m6094boximpl(m20455invokeWaAFU9c(composer, num.intValue()));
                                            }

                                            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                                            public final long m20455invokeWaAFU9c(Composer composer, int i13) {
                                                composer.startReplaceGroup(-1498236933);
                                                ComposerKt.sourceInformation(composer, "C314@13971L6:ProductDistributionViewModel.kt#sasftu");
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1498236933, i13, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.<anonymous> (ProductDistributionViewModel.kt:314)");
                                                }
                                                long m12422getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getEquity().m12422getMain0d7_KjU();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                                composer.endReplaceGroup();
                                                return m12422getMain0d7_KjU;
                                            }
                                        });
                                        if (userEntity2.getPlatform() == PlatformEntity.GB) {
                                            if (!z || !sortedWith.isEmpty()) {
                                                for (Pair pair3 : sortedWith) {
                                                    List<String> savingsProductIds = DomainmodelExtensionsKt.getSavingsProductIds();
                                                    ProductEntity productEntity6 = (ProductEntity) pair3.getFirst();
                                                    if (CollectionsKt.contains(savingsProductIds, productEntity6 != null ? productEntity6.getKey() : null)) {
                                                        ArrayList arrayList9 = new ArrayList();
                                                        for (Object obj14 : sortedWith) {
                                                            List<String> savingsProductIds2 = DomainmodelExtensionsKt.getSavingsProductIds();
                                                            ProductEntity productEntity7 = (ProductEntity) ((Pair) obj14).getFirst();
                                                            if (CollectionsKt.contains(savingsProductIds2, productEntity7 != null ? productEntity7.getKey() : null)) {
                                                                arrayList9.add(obj14);
                                                            }
                                                        }
                                                        buildItems$lambda$18$addEntries(this, userEntity2, arrayList9);
                                                    }
                                                }
                                            }
                                            buildItems$lambda$18$addItem(this, userEntity2, 0.0d, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13352getDashboardInvestmentBreakdownCategorySavingsGroupJxLJQgU(), new MfSParam[0]), new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$8
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                                                    return Color.m6094boximpl(m20456invokeWaAFU9c(composer, num.intValue()));
                                                }

                                                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                                                public final long m20456invokeWaAFU9c(Composer composer, int i13) {
                                                    composer.startReplaceGroup(909209431);
                                                    ComposerKt.sourceInformation(composer, "C324@14477L6:ProductDistributionViewModel.kt#sasftu");
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(909209431, i13, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.<anonymous> (ProductDistributionViewModel.kt:324)");
                                                    }
                                                    long m12428getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12428getChild010d7_KjU();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                    composer.endReplaceGroup();
                                                    return m12428getChild010d7_KjU;
                                                }
                                            });
                                        }
                                        ArrayList arrayList10 = new ArrayList();
                                        for (Object obj15 : sortedWith) {
                                            if (((Pair) obj15).getFirst() == null) {
                                                arrayList10.add(obj15);
                                            }
                                        }
                                        buildItems$lambda$18$addEntries(this, userEntity2, arrayList10);
                                        return Boxing.boxBoolean(true);
                                    }
                                    ArrayList arrayList11 = new ArrayList();
                                    for (Object obj16 : sortedWith) {
                                        List<String> shareInvestingProductIds2 = DomainmodelExtensionsKt.getShareInvestingProductIds();
                                        ProductEntity productEntity8 = (ProductEntity) ((Pair) obj16).getFirst();
                                        if (CollectionsKt.contains(shareInvestingProductIds2, productEntity8 != null ? productEntity8.getKey() : null)) {
                                            arrayList11.add(obj16);
                                        }
                                    }
                                    buildItems$lambda$18$addEntries(this, userEntity2, arrayList11);
                                    if (userEntity2.getPlatform() == PlatformEntity.GB) {
                                    }
                                    ArrayList arrayList102 = new ArrayList();
                                    while (r2.hasNext()) {
                                    }
                                    buildItems$lambda$18$addEntries(this, userEntity2, arrayList102);
                                    return Boxing.boxBoolean(true);
                                }
                            }
                        }
                        buildItems$lambda$18$addItem(this, userEntity2, 0.0d, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13349xcfddcc29(), new MfSParam[0]), new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                                return Color.m6094boximpl(m20454invokeWaAFU9c(composer, num.intValue()));
                            }

                            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                            public final long m20454invokeWaAFU9c(Composer composer, int i13) {
                                composer.startReplaceGroup(781084356);
                                ComposerKt.sourceInformation(composer, "C305@13478L6:ProductDistributionViewModel.kt#sasftu");
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(781084356, i13, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.<anonymous> (ProductDistributionViewModel.kt:305)");
                                }
                                long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12414getMain0d7_KjU();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                composer.endReplaceGroup();
                                return m12414getMain0d7_KjU;
                            }
                        });
                        if (z) {
                        }
                        while (r5.hasNext()) {
                        }
                        if (FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts())) {
                        }
                        ArrayList arrayList112 = new ArrayList();
                        while (r6.hasNext()) {
                        }
                        buildItems$lambda$18$addEntries(this, userEntity2, arrayList112);
                        if (userEntity2.getPlatform() == PlatformEntity.GB) {
                        }
                        ArrayList arrayList1022 = new ArrayList();
                        while (r2.hasNext()) {
                        }
                        buildItems$lambda$18$addEntries(this, userEntity2, arrayList1022);
                        return Boxing.boxBoolean(true);
                    }
                    next = it.next();
                    List list8 = (List) next;
                    ProductEntity productEntity9 = DomainmodelExtensionsKt.toProductEntity(((AccountEntity) CollectionsKt.first(list8)).getProduct());
                    ArrayList arrayList12 = new ArrayList();
                    Iterator it6 = list8.iterator();
                    while (it6.hasNext()) {
                        List<AccountEntity> list9 = list2;
                        List<AccountEntity.PortfolioPreview> portfolioPreviews = ((AccountEntity) it6.next()).getPortfolioPreviews();
                        Object obj17 = obj;
                        Object obj18 = obj2;
                        ProductDistributionViewModel$buildItems$1 productDistributionViewModel$buildItems$14 = productDistributionViewModel$buildItems$12;
                        ArrayList arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(portfolioPreviews, 10));
                        Iterator it7 = portfolioPreviews.iterator();
                        while (it7.hasNext()) {
                            arrayList13.add(((AccountEntity.PortfolioPreview) it7.next()).getId());
                        }
                        CollectionsKt.addAll(arrayList12, arrayList13);
                        productDistributionViewModel$buildItems$12 = productDistributionViewModel$buildItems$14;
                        obj = obj17;
                        list2 = list9;
                        obj2 = obj18;
                    }
                    List<AccountEntity> list10 = list2;
                    obj10 = obj2;
                    ProductDistributionViewModel$buildItems$1 productDistributionViewModel$buildItems$15 = productDistributionViewModel$buildItems$12;
                    Iterator it8 = arrayList12.iterator();
                    it4 = it;
                    i11 = i2;
                    productEntity2 = productEntity9;
                    i10 = 0;
                    arrayList5 = arrayList;
                    arrayList6 = arrayList5;
                    list6 = list8;
                    productDistributionViewModel$buildItems$13 = productDistributionViewModel$buildItems$15;
                    i12 = i3;
                    d2 = 0.0d;
                    it5 = it8;
                    list2 = list10;
                    if (!it5.hasNext()) {
                    }
                }
            }
        }
        productDistributionViewModel$buildItems$1 = new ProductDistributionViewModel$buildItems$1(this, continuation);
        Object obj32 = productDistributionViewModel$buildItems$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productDistributionViewModel$buildItems$1.label;
        if (i != 0) {
        }
    }

    private static final UiItem buildItems$lambda$18$addItem$getItem(double d, String str, String str2, Function2<? super Composer, ? super Integer, Color> function2) {
        return new UiItem(d, new BorderedListData.WrapperItem(function2, CollectionsKt.listOf(new BorderedListData.Item(BorderedListData.Item.Style.Primary, str, str2, null, null, null, new BorderedListData.Action.Expandable(false), null, 184, null))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildItems$lambda$18$addItem(ProductDistributionViewModel productDistributionViewModel, UserEntity userEntity, double d, String str, Function2<? super Composer, ? super Integer, Color> function2) {
        productDistributionViewModel.itemsAmount.add(buildItems$lambda$18$addItem$getItem(d, str, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d, false, false, (String) null, false, 30, (Object) null), function2));
        productDistributionViewModel.itemsPercentage.add(buildItems$lambda$18$addItem$getItem(d, str, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(d != 0.0d ? d / userEntity.getFinancialInfo().getTotalMarketValue().doubleValue() : 0.0d), false, 2, null), function2));
    }

    private static final void buildItems$lambda$18$addCash(ProductDistributionViewModel productDistributionViewModel, UserEntity userEntity, double d) {
        buildItems$lambda$18$addItem(productDistributionViewModel, userEntity, d, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13348getDashboardInvestmentBreakdownCategoryAvailableCashJxLJQgU(), new MfSParam[0]), new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$addCash$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20457invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20457invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-2062934795);
                ComposerKt.sourceInformation(composer, "C169@6618L6:ProductDistributionViewModel.kt#sasftu");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2062934795, i, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.addCash.<anonymous> (ProductDistributionViewModel.kt:169)");
                }
                long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12430getMain0d7_KjU;
            }
        });
    }

    private static final void buildItems$lambda$18$addProduct(ProductDistributionViewModel productDistributionViewModel, UserEntity userEntity, ProductEntity productEntity, double d) {
        String m12700smithersCeaDx_A;
        Function2 function2;
        switch (WhenMappings.$EnumSwitchMapping$1[productEntity.ordinal()]) {
            case 1:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13350x2e1c6199(), new MfSParam(MfSParam.Key.Product.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16030getPortfolioTypeDisplayGIAAdvisoryJxLJQgU(), new MfSParam[0])));
                break;
            case 2:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13350x2e1c6199(), new MfSParam(MfSParam.Key.Product.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16031getPortfolioTypeDisplayGIADiscretionaryJxLJQgU(), new MfSParam[0])));
                break;
            case 3:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13350x2e1c6199(), new MfSParam(MfSParam.Key.Product.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16033getPortfolioTypeDisplayISAJxLJQgU(), new MfSParam[0])));
                break;
            case 4:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13350x2e1c6199(), new MfSParam(MfSParam.Key.Product.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16036getPortfolioTypeDisplayJISAJxLJQgU(), new MfSParam[0])));
                break;
            case 5:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13350x2e1c6199(), new MfSParam(MfSParam.Key.Product.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16037getPortfolioTypeDisplayLIFEINSURANCEJxLJQgU(), new MfSParam[0])));
                break;
            case 6:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13350x2e1c6199(), new MfSParam(MfSParam.Key.Product.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16040getPortfolioTypeDisplayPIPJxLJQgU(), new MfSParam[0])));
                break;
            case 7:
            case 8:
            case 9:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13350x2e1c6199(), new MfSParam(MfSParam.Key.Product.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16041getPortfolioTypeDisplaySIPPJxLJQgU(), new MfSParam[0])));
                break;
            case 10:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13355x4f7ed439(), new MfSParam(MfSParam.Key.Product.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16029getPortfolioTypeDisplayGIAAdviceAndExecutionJxLJQgU(), new MfSParam[0])));
                break;
            case 11:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13355x4f7ed439(), new MfSParam(MfSParam.Key.Product.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16032getPortfolioTypeDisplayGIAExecutionOnlyJxLJQgU(), new MfSParam[0])));
                break;
            case 12:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13355x4f7ed439(), new MfSParam(MfSParam.Key.Product.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16035getPortfolioTypeDisplayISAExecutionOnlyJxLJQgU(), new MfSParam[0])));
                break;
            case 13:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13353getDashboardInvestmentBreakdownCategorySavingsProductJxLJQgU(), new MfSParam(MfSParam.Key.Product.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16034getPortfolioTypeDisplayISACASHJxLJQgU(), new MfSParam[0])));
                break;
            case 14:
                m12700smithersCeaDx_A = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String str = m12700smithersCeaDx_A;
        switch (WhenMappings.$EnumSwitchMapping$1[productEntity.ordinal()]) {
            case 1:
            case 2:
                function2 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$addProduct$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20458invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20458invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(857608321);
                        ComposerKt.sourceInformation(composer, "C247@11073L6:ProductDistributionViewModel.kt#sasftu");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(857608321, i, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.addProduct.<anonymous> (ProductDistributionViewModel.kt:247)");
                        }
                        long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12414getMain0d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12414getMain0d7_KjU;
                    }
                };
                break;
            case 3:
                function2 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$addProduct$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20460invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20460invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(-1592457750);
                        ComposerKt.sourceInformation(composer, "C251@11235L6:ProductDistributionViewModel.kt#sasftu");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1592457750, i, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.addProduct.<anonymous> (ProductDistributionViewModel.kt:251)");
                        }
                        long m12410getChild020d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12410getChild020d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12410getChild020d7_KjU;
                    }
                };
                break;
            case 4:
                function2 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$addProduct$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20461invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20461invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(700198217);
                        ComposerKt.sourceInformation(composer, "C255@11401L6:ProductDistributionViewModel.kt#sasftu");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(700198217, i, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.addProduct.<anonymous> (ProductDistributionViewModel.kt:255)");
                        }
                        long m12411getChild030d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12411getChild030d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12411getChild030d7_KjU;
                    }
                };
                break;
            case 5:
                function2 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$addProduct$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20462invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20462invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(-1302113112);
                        ComposerKt.sourceInformation(composer, "C259@11576L6:ProductDistributionViewModel.kt#sasftu");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1302113112, i, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.addProduct.<anonymous> (ProductDistributionViewModel.kt:259)");
                        }
                        long m12410getChild020d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12410getChild020d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12410getChild020d7_KjU;
                    }
                };
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                function2 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$addProduct$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20463invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20463invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(990542855);
                        ComposerKt.sourceInformation(composer, "C266@11919L6:ProductDistributionViewModel.kt#sasftu");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(990542855, i, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.addProduct.<anonymous> (ProductDistributionViewModel.kt:266)");
                        }
                        long m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12409getChild010d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12409getChild010d7_KjU;
                    }
                };
                break;
            case 10:
                function2 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$addProduct$6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20464invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20464invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(-1011768474);
                        ComposerKt.sourceInformation(composer, "C270@12089L6:ProductDistributionViewModel.kt#sasftu");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1011768474, i, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.addProduct.<anonymous> (ProductDistributionViewModel.kt:270)");
                        }
                        long m12411getChild030d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12411getChild030d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12411getChild030d7_KjU;
                    }
                };
                break;
            case 11:
                function2 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$addProduct$7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20465invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20465invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(1280887493);
                        ComposerKt.sourceInformation(composer, "C274@12254L6:ProductDistributionViewModel.kt#sasftu");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1280887493, i, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.addProduct.<anonymous> (ProductDistributionViewModel.kt:274)");
                        }
                        long m12420getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getEquity().m12420getChild010d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12420getChild010d7_KjU;
                    }
                };
                break;
            case 12:
                function2 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$addProduct$8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20466invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20466invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(-721423836);
                        ComposerKt.sourceInformation(composer, "C278@12421L6:ProductDistributionViewModel.kt#sasftu");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-721423836, i, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.addProduct.<anonymous> (ProductDistributionViewModel.kt:278)");
                        }
                        long m12422getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getEquity().m12422getMain0d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12422getMain0d7_KjU;
                    }
                };
                break;
            case 13:
                function2 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$addProduct$9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20467invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20467invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(1571232131);
                        ComposerKt.sourceInformation(composer, "C282@12576L6:ProductDistributionViewModel.kt#sasftu");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1571232131, i, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.addProduct.<anonymous> (ProductDistributionViewModel.kt:282)");
                        }
                        long m12428getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12428getChild010d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12428getChild010d7_KjU;
                    }
                };
                break;
            case 14:
                function2 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$buildItems$6$addProduct$10
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20459invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20459invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(-431079198);
                        ComposerKt.sourceInformation(composer, "C286@12733L6:ProductDistributionViewModel.kt#sasftu");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-431079198, i, -1, "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel.buildItems.<anonymous>.addProduct.<anonymous> (ProductDistributionViewModel.kt:286)");
                        }
                        long m12585getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12585getLight0d7_KjU;
                    }
                };
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        buildItems$lambda$18$addItem(productDistributionViewModel, userEntity, d, str, function2);
    }

    private static final void buildItems$lambda$18$addEntries(ProductDistributionViewModel productDistributionViewModel, UserEntity userEntity, List<? extends Pair<? extends ProductEntity, Double>> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ProductEntity productEntity = (ProductEntity) pair.getFirst();
            if (productEntity != null) {
                buildItems$lambda$18$addProduct(productDistributionViewModel, userEntity, productEntity, ((Number) pair.getSecond()).doubleValue());
            } else {
                buildItems$lambda$18$addCash(productDistributionViewModel, userEntity, ((Number) pair.getSecond()).doubleValue());
            }
        }
    }

    /* compiled from: ProductDistributionViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R:\u0010\u0007\u001a.\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\n0\t0\bj\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\n0\t`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/productdistribution/ProductDistributionViewModel$Companion;", "", "<init>", "()V", "itemsSorting", "", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "SortByProduct", "Ljava/util/Comparator;", "Lkotlin/Pair;", "", "Lkotlin/Comparator;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
