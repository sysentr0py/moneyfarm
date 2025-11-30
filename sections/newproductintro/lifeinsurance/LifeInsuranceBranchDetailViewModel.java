package com.moneyfarm.sections.newproductintro.lifeinsurance;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranch;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.adapter.PageHeaderAdapter;
import com.moneyfarm.ui.mappers.ComponentsMapperKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: LifeInsuranceBranchDetailViewModel.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u00152\u0006\u0010!\u001a\u00020\u00132\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0017H\u0002J\u000e\u0010#\u001a\u00020$2\u0006\u0010 \u001a\u00020\u0015J\u000e\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u0013J\b\u0010&\u001a\u00020$H\u0002R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0016\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00170\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailViewModel;", "Lcom/moneyfarm/sections/newproductintro/AbsProductIntroViewModel;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "getGetStaticFeesUseCase", "()Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "multiBranchLineFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "branchFlow", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;", "staticFeesFlow", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "uiModelFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail;", "getUiModelFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "computeUIModel", "branch", "line", "staticFees", "selectBranch", "", "selectMultiBranchLine", "fetchStaticFees", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceBranchDetailViewModel extends AbsProductIntroViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<LifeInsuranceBranch> branchFlow;
    private final GetStaticFeesUseCase getStaticFeesUseCase;
    private final MutableStateFlow<LifeInsuranceLine.MultiBranch> multiBranchLineFlow;
    private final MutableStateFlow<Either<MfErrorEntity, StaticFeesEntity>> staticFeesFlow;
    private final StateFlow<LifeInsuranceBranchDetail> uiModelFlow;

    /* compiled from: LifeInsuranceBranchDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LifeInsuranceBranch.values().length];
            try {
                iArr[LifeInsuranceBranch.FIRST_BRANCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LifeInsuranceBranch.MULTI_BRANCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final GetStaticFeesUseCase getGetStaticFeesUseCase() {
        return this.getStaticFeesUseCase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceBranchDetailViewModel(AppRouter appRouter, NavigationFlow<ProductIntroRoute> navigationFlow, UserDataSource userDataSource, GetStaticFeesUseCase getStaticFeesUseCase, Trackers trackers) {
        super(appRouter, navigationFlow, userDataSource, trackers);
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.getStaticFeesUseCase = getStaticFeesUseCase;
        MutableStateFlow<LifeInsuranceLine.MultiBranch> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.first((List) DomainmodelExtensionsKt.getEntries(LifeInsuranceLine.MultiBranch.INSTANCE)));
        this.multiBranchLineFlow = MutableStateFlow;
        MutableStateFlow<LifeInsuranceBranch> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.branchFlow = MutableStateFlow2;
        MutableStateFlow<Either<MfErrorEntity, StaticFeesEntity>> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.staticFeesFlow = MutableStateFlow3;
        this.uiModelFlow = FlowKt.stateIn(FlowKt.combine(MutableStateFlow2, MutableStateFlow, MutableStateFlow3, new LifeInsuranceBranchDetailViewModel$uiModelFlow$1(this)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), null);
    }

    public final StateFlow<LifeInsuranceBranchDetail> getUiModelFlow() {
        return this.uiModelFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LifeInsuranceBranchDetail computeUIModel(LifeInsuranceBranch branch, LifeInsuranceLine.MultiBranch line, Either<? extends MfErrorEntity, StaticFeesEntity> staticFees) {
        int i = branch == null ? -1 : WhenMappings.$EnumSwitchMapping$0[branch.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return new LifeInsuranceBranchDetail(1, new PageHeaderAdapter.Model(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16313x80683f90(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16231xc68ba850(), new MfSParam[0]), null, 0, R.drawable.product_illustration_insurance_sicura_100_large, false, null, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null), CollectionsKt.listOf((Object[]) new LifeInsuranceBranchDetail.Section[]{new LifeInsuranceBranchDetail.Section.SectionHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16226xe2f79e34(), new MfSParam[0])), new LifeInsuranceBranchDetail.Section.Features(CollectionsKt.listOf((Object[]) new FeatureList.Item[]{new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16222x609827ed(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16218xec809c65(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("shield-01"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16223xf4dc96ee(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16219x80c50b66(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("target-02"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16224x892105ef(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16220x15097a67(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("money-add-01"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16225x1d6574f0(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16221xa94de968(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("square-unlock-02"), null, 20, null)}), null, 2, null), LifeInsuranceBranchDetail.Section.Advantages.INSTANCE, new LifeInsuranceBranchDetail.Section.SectionHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16230xf4a3a702(), new MfSParam[0])), new LifeInsuranceBranchDetail.Section.Components(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16208xd3992902(), new MfSParam[0]), ComponentsMapperKt.toComponentsBreakdown(LifeInsuranceLine.FirstBranch.INSTANCE)), LifeInsuranceBranchDetail.INSTANCE.firstBranchLineFeesSection(staticFees)}));
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return new LifeInsuranceBranchDetail(0, new PageHeaderAdapter.Model(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16318x865d5899(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16247x567df359(), new MfSParam[0]), null, 0, R.drawable.product_illustration_insurance_sicura_dinamica_large, false, null, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null), CollectionsKt.listOf((Object[]) new LifeInsuranceBranchDetail.Section[]{new LifeInsuranceBranchDetail.Section.SectionHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16242x84ddbe7d(), new MfSParam[0])), new LifeInsuranceBranchDetail.Section.Features(CollectionsKt.listOf((Object[]) new FeatureList.Item[]{new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16237xfb7610c4(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16232x40ac47fc(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("shield-01"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16238x8fba7fc5(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16233xd4f0b6fd(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("target-02"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16239x23feeec6(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16234x693525fe(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("money-add-01"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16240xb8435dc7(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16235xfd7994ff(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("chart-evaluation"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16241x4c87ccc8(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16236x91be0400(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("square-unlock-02"), null, 20, null)}), null, 2, null), LifeInsuranceBranchDetail.Section.Advantages.INSTANCE, new LifeInsuranceBranchDetail.Section.SectionHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16246x512f53cb(), new MfSParam[0])), new LifeInsuranceBranchDetail.Section.MultiBranchLineSelector(DomainmodelExtensionsKt.getOrdinal(line)), new LifeInsuranceBranchDetail.Section.Components(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16208xd3992902(), new MfSParam[0]), ComponentsMapperKt.toComponentsBreakdown(line)), LifeInsuranceBranchDetail.INSTANCE.multiBranchLineFeesSection(line, staticFees)}));
    }

    public final void selectBranch(LifeInsuranceBranch branch) {
        Intrinsics.checkNotNullParameter(branch, "branch");
        this.branchFlow.tryEmit(branch);
        fetchStaticFees();
    }

    public final void selectMultiBranchLine(LifeInsuranceLine.MultiBranch line) {
        Intrinsics.checkNotNullParameter(line, "line");
        this.multiBranchLineFlow.tryEmit(line);
        fetchStaticFees();
    }

    private final void fetchStaticFees() {
        Either<MfErrorEntity, StaticFeesEntity> value = this.staticFeesFlow.getValue();
        if (value == null || !value.isRight()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsuranceBranchDetailViewModel$fetchStaticFees$1(this, null), 3, null);
        }
    }
}
