package com.moneyfarm.domain.fees;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.interactors.fees.GetCustomManagementFeesUseCase;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.portfolio.PortfolioProductType;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ManagementFeesEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.TagView;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PipFees.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.fees.PipFees$getBottomSheetData$1$1", f = "PipFees.kt", i = {2, 3, 3, 4, 4, 5, 5}, l = {32, 34, 43, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF, ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE, 57}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, "minimumInvestedAmount", OnfidoLauncher.KEY_RESULT, "minimumInvestedAmount", OnfidoLauncher.KEY_RESULT, "minimumInvestedAmount"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes9.dex */
public final class PipFees$getBottomSheetData$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Datamanager $datamanager;
    final /* synthetic */ GetCustomManagementFeesUseCase $getManagementFeesUseCase;
    final /* synthetic */ MutableStateFlow<FeesUtils.FeesUI> $this_apply;
    Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipFees$getBottomSheetData$1$1(MutableStateFlow<FeesUtils.FeesUI> mutableStateFlow, GetCustomManagementFeesUseCase getCustomManagementFeesUseCase, Datamanager datamanager, Continuation<? super PipFees$getBottomSheetData$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = mutableStateFlow;
        this.$getManagementFeesUseCase = getCustomManagementFeesUseCase;
        this.$datamanager = datamanager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PipFees$getBottomSheetData$1$1(this.$this_apply, this.$getManagementFeesUseCase, this.$datamanager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PipFees$getBottomSheetData$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x012f, code lost:
    
        if (r26.$this_apply.emit(new com.moneyfarm.domain.fees.FeesUtils.FeesUI.Error((com.moneyfarm.domain.entities.error.MfErrorEntity) ((arrow.core.Either.Left) r4).getValue()), r26) == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0237, code lost:
    
        if (r5.emit(new com.moneyfarm.domain.fees.FeesUtils.FeesUI.Success(new com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet.BottomSheetData(null, null, r11, r12, kotlin.collections.CollectionsKt.listOf(new com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet.TableData(r16, r17, null, r19, r2.getFeatures(r7, r8), null, null, 68, null)), r14, null, com.moneyfarm.i18n.MfS.INSTANCE.m12700smithersCeaDx_A(com.moneyfarm.i18n.MfSSmithersKey.INSTANCE.m13771getFeesTableCtaManagedPortfoliosJxLJQgU(), new com.moneyfarm.i18n.MfSParam[0]), 67, null)), r26) == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0097, code lost:
    
        if (r4 == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x007d, code lost:
    
        if (r2 == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0056, code lost:
    
        if (r26.$this_apply.emit(new com.moneyfarm.domain.fees.FeesUtils.FeesUI.Loading(true), r26) == r1) goto L53;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0009. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0133  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PlatformEntity platformEntity;
        Object invoke$default;
        Either either;
        Object portfolioSuggestionRules;
        PortfolioConstraintCreation[] portfolioConstraintCreationArr;
        PortfolioConstraintCreation portfolioConstraintCreation;
        Either either2;
        BigDecimal bigDecimal;
        PortfolioConstraintAmountRange range;
        ProductEntity productEntity;
        PlatformEntity platformEntity2;
        PlatformEntity platformEntity3;
        ProductEntity productEntity2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                List listOf = CollectionsKt.listOf(InvestmentAllocationEntity.Managed);
                CachePolicy.Refresh refresh = CachePolicy.Refresh.INSTANCE;
                platformEntity = PipFees.platform;
                this.label = 2;
                invoke$default = GetCustomManagementFeesUseCase.invoke$default(this.$getManagementFeesUseCase, platformEntity, refresh, null, null, listOf, "moneyfarm-eur-it", this, 12, null);
                break;
            case 2:
                ResultKt.throwOnFailure(obj);
                invoke$default = obj;
                either = (Either) invoke$default;
                this.L$0 = either;
                this.label = 3;
                portfolioSuggestionRules = this.$datamanager.portfolioSuggestionRules(PortfolioProductType.MfmItPipDis.getKey(), this);
                break;
            case 3:
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                portfolioSuggestionRules = obj;
                Either either3 = (Either) portfolioSuggestionRules;
                if (either3 instanceof Either.Right) {
                    portfolioConstraintCreationArr = PortfolioConstraintCreation.INSTANCE.parseConstraints((Map) ((Either.Right) either3).getValue());
                } else if (either3 instanceof Either.Left) {
                    portfolioConstraintCreationArr = new PortfolioConstraintCreation[0];
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                PortfolioConstraintCreation[] portfolioConstraintCreationArr2 = portfolioConstraintCreationArr;
                int length = portfolioConstraintCreationArr2.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        portfolioConstraintCreation = portfolioConstraintCreationArr2[i];
                        if (portfolioConstraintCreation.getReason() != PortfolioConstraintCreation.Reason.MinimumOneTimePersonalContributionAmount) {
                            i++;
                        }
                    } else {
                        portfolioConstraintCreation = null;
                    }
                }
                PortfolioConstraintCreation portfolioConstraintCreation2 = portfolioConstraintCreation;
                BigDecimal min = (portfolioConstraintCreation2 == null || (range = portfolioConstraintCreation2.getRange()) == null) ? null : range.getMin();
                this.L$0 = either;
                this.L$1 = min;
                this.label = 4;
                if (this.$this_apply.emit(new FeesUtils.FeesUI.Loading(false), this) != coroutine_suspended) {
                    BigDecimal bigDecimal2 = min;
                    either2 = either;
                    bigDecimal = bigDecimal2;
                    if (!(either2 instanceof Either.Left)) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                        this.label = 5;
                        break;
                    } else {
                        if (!(either2 instanceof Either.Right)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        MutableStateFlow<FeesUtils.FeesUI> mutableStateFlow = this.$this_apply;
                        List listOf2 = CollectionsKt.listOf(new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16009getPortfolioTagManagedPortfoliosJxLJQgU(), new MfSParam[0]), TagView.Style.Tip.INSTANCE, null, null, 12, null));
                        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13799getFeesTableSubtitleManagedPortfoliosPipJxLJQgU(), new MfSParam[0]);
                        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13801getFeesTableTextManagedPortfoliosPipJxLJQgU(), new MfSParam[0]);
                        String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13791getFeesTableManagedManagedPortfoliosJxLJQgU(), new MfSParam[0]);
                        FeesUtils feesUtils = FeesUtils.INSTANCE;
                        List<ManagementFeesEntity> list = (List) ((Either.Right) either2).getValue();
                        productEntity = PipFees.product;
                        InvestmentAllocationEntity investmentAllocationEntity = InvestmentAllocationEntity.Managed;
                        InvestmentStyleEntity investmentStyleEntity = InvestmentStyleEntity.ESG;
                        platformEntity2 = PipFees.platform;
                        List<FeesTableBottomSheet.TableData.SectionData> mapFeesFromProduct = feesUtils.mapFeesFromProduct(list, productEntity, investmentAllocationEntity, investmentStyleEntity, platformEntity2, bigDecimal);
                        BigDecimal bigDecimal3 = bigDecimal;
                        List listOf3 = CollectionsKt.listOf(new FeesTableBottomSheet.LinkData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13790getFeesTableManagedFooterManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13788getFeesTableLinks1PathManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13787getFeesTableLinks1FileNameManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("download-square-02")));
                        FeesUtils feesUtils2 = FeesUtils.INSTANCE;
                        platformEntity3 = PipFees.platform;
                        productEntity2 = PipFees.product;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(bigDecimal3);
                        this.label = 6;
                        break;
                    }
                }
                return coroutine_suspended;
            case 4:
                bigDecimal = (BigDecimal) this.L$1;
                either2 = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (!(either2 instanceof Either.Left)) {
                }
                break;
            case 5:
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
