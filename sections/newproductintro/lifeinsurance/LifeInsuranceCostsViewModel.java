package com.moneyfarm.sections.newproductintro.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranch;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import com.moneyfarm.ui.FeatureList;
import defpackage.isNotAttached;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: LifeInsuranceCostsViewModel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J:\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\n2\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000eH\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\fJ\u000e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\nJ\b\u0010\u001e\u001a\u00020\u001cH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\r\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceCostsViewModel;", "Lcom/moneyfarm/MfViewModel;", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "<init>", "(Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;)V", "getGetStaticFeesUseCase", "()Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "multiBranchLineFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "branchFlow", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;", "staticFeesFlow", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "uiModelFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "getUiModelFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "computeUIModel", "branch", "line", "staticFees", "selectBranch", "", "selectMultiBranchLine", "fetchStaticFees", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceCostsViewModel extends MfViewModel {
    private final MutableStateFlow<LifeInsuranceBranch> branchFlow;
    private final GetStaticFeesUseCase getStaticFeesUseCase;
    private final MutableStateFlow<LifeInsuranceLine.MultiBranch> multiBranchLineFlow;
    private final MutableStateFlow<Either<MfErrorEntity, StaticFeesEntity>> staticFeesFlow;
    private final StateFlow<List<LifeInsuranceBranchDetail.Section>> uiModelFlow;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: LifeInsuranceCostsViewModel.kt */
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

    public LifeInsuranceCostsViewModel(GetStaticFeesUseCase getStaticFeesUseCase) {
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        this.getStaticFeesUseCase = getStaticFeesUseCase;
        MutableStateFlow<LifeInsuranceLine.MultiBranch> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.first((List) DomainmodelExtensionsKt.getEntries(LifeInsuranceLine.MultiBranch.INSTANCE)));
        this.multiBranchLineFlow = MutableStateFlow;
        MutableStateFlow<LifeInsuranceBranch> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.branchFlow = MutableStateFlow2;
        MutableStateFlow<Either<MfErrorEntity, StaticFeesEntity>> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.staticFeesFlow = MutableStateFlow3;
        this.uiModelFlow = FlowKt.stateIn(FlowKt.combine(MutableStateFlow2, MutableStateFlow, MutableStateFlow3, new LifeInsuranceCostsViewModel$uiModelFlow$1(this)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), null);
    }

    public final GetStaticFeesUseCase getGetStaticFeesUseCase() {
        return this.getStaticFeesUseCase;
    }

    public final StateFlow<List<LifeInsuranceBranchDetail.Section>> getUiModelFlow() {
        return this.uiModelFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<LifeInsuranceBranchDetail.Section> computeUIModel(LifeInsuranceBranch branch, LifeInsuranceLine.MultiBranch line, Either<? extends MfErrorEntity, StaticFeesEntity> staticFees) {
        int i = branch == null ? -1 : WhenMappings.$EnumSwitchMapping$0[branch.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            Companion companion = INSTANCE;
            return CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new LifeInsuranceBranchDetail.Section[]{companion.getPageHeader(), new LifeInsuranceBranchDetail.Section.BranchSelector(branch.ordinal()), LifeInsuranceBranchDetail.INSTANCE.firstBranchLineFeesSection(staticFees), new LifeInsuranceBranchDetail.Section.SectionHeader(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13770xecaf34f(), new MfSParam[0])), new LifeInsuranceBranchDetail.Section.Features(CollectionsKt.listOf((Object[]) new FeatureList.Item[]{new FeatureList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13735xedbdb072(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13734x86121e47(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("coins-01"), null, 20, null), new FeatureList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13737xb0aa19d1(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13736x6b538d08(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("payment-success-01"), null, 20, null)}), null, 2, null)}), (Iterable) companion.getCommonSections());
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Companion companion2 = INSTANCE;
        return CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new LifeInsuranceBranchDetail.Section[]{companion2.getPageHeader(), new LifeInsuranceBranchDetail.Section.BranchSelector(branch.ordinal()), new LifeInsuranceBranchDetail.Section.MultiBranchLineSelector(DomainmodelExtensionsKt.getOrdinal(line)), LifeInsuranceBranchDetail.INSTANCE.multiBranchLineFeesSection(line, staticFees), new LifeInsuranceBranchDetail.Section.SectionHeader(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13770xecaf34f(), new MfSParam[0])), new LifeInsuranceBranchDetail.Section.Features(CollectionsKt.listOf((Object[]) new FeatureList.Item[]{new FeatureList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13741x51a86cbb(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13740x52a34de(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("coins-01"), null, 20, null), new FeatureList.Item(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13743x1494d61a(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13742xea6ba39f(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("payment-success-01"), null, 20, null)}), null, 2, null), new LifeInsuranceBranchDetail.Section.CostsComparison(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13745x3efc7482(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13744x4ee29837(), new MfSParam[0]))}), (Iterable) companion2.getCommonSections());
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
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsuranceCostsViewModel$fetchStaticFees$1(this, null), 3, null);
        }
    }

    /* compiled from: LifeInsuranceCostsViewModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceCostsViewModel$Companion;", "", "<init>", "()V", "PageHeader", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "getPageHeader", "()Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "CommonSections", "", "getCommonSections", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LifeInsuranceBranchDetail.Section getPageHeader() {
            return new LifeInsuranceBranchDetail.Section.SectionHeader(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13798getFeesTableSubtitleManagedPortfoliosJxLJQgU(), new MfSParam[0]));
        }

        public final List<LifeInsuranceBranchDetail.Section> getCommonSections() {
            return CollectionsKt.listOf((Object[]) new LifeInsuranceBranchDetail.Section[]{new LifeInsuranceBranchDetail.Section.SectionHeader(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13762getFeesTableBulletTitleManagedPortfoliosJxLJQgU(), new MfSParam[0])), new LifeInsuranceBranchDetail.Section.Features(FeesUtils.INSTANCE.getFeatures(PlatformEntity.IT, ProductEntity.LifeInsuranceDiscretionary).getFeatures(), null, 2, null)});
        }
    }
}
