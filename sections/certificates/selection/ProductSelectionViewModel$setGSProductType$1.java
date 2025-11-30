package com.moneyfarm.sections.certificates.selection;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.selection.models.GSProductCategoryTab;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionHeaderViewHolderModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionViewHolderModel;
import com.moneyfarm.sections.certificates.shared.interactors.GetAdviceAndExecutionProductFaqListUseCase;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductSelectionViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$setGSProductType$1", f = "ProductSelectionViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {178, 179}, m = "invokeSuspend", n = {"titleKey", "markdownKey", "illustration", "titleKey", "markdownKey", "illustration"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class ProductSelectionViewModel$setGSProductType$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DetailedInstrumentEntity.InstrumentProductType $certificateType;
    final /* synthetic */ GSProductCategoryTab $type;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ProductSelectionViewModel this$0;

    /* compiled from: ProductSelectionViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GSProductCategoryTab.values().length];
            try {
                iArr[GSProductCategoryTab.INCOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GSProductCategoryTab.GROWTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductSelectionViewModel$setGSProductType$1(GSProductCategoryTab gSProductCategoryTab, ProductSelectionViewModel productSelectionViewModel, DetailedInstrumentEntity.InstrumentProductType instrumentProductType, Continuation<? super ProductSelectionViewModel$setGSProductType$1> continuation) {
        super(2, continuation);
        this.$type = gSProductCategoryTab;
        this.this$0 = productSelectionViewModel;
        this.$certificateType = instrumentProductType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductSelectionViewModel$setGSProductType$1(this.$type, this.this$0, this.$certificateType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductSelectionViewModel$setGSProductType$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x011c, code lost:
    
        if (r6.emit(new com.moneyfarm.sections.certificates.selection.models.ProductSelectionFaqListModel(r8, r9.invoke(r17.$certificateType)), r17) == r1) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String m16814getProductSelectionGsIncomeHeaderTitleJxLJQgU;
        String m16813getProductSelectionGsIncomeHeaderMarkdownJxLJQgU;
        int i;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        String str;
        String str2;
        int i2;
        MutableStateFlow mutableStateFlow3;
        GetAdviceAndExecutionProductFaqListUseCase getAdviceAndExecutionProductFaqListUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            int i4 = WhenMappings.$EnumSwitchMapping$0[this.$type.ordinal()];
            if (i4 == 1) {
                m16814getProductSelectionGsIncomeHeaderTitleJxLJQgU = MfSSmithersKey.INSTANCE.m16814getProductSelectionGsIncomeHeaderTitleJxLJQgU();
                m16813getProductSelectionGsIncomeHeaderMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m16813getProductSelectionGsIncomeHeaderMarkdownJxLJQgU();
                i = R.drawable.ic_gs_discover_income;
            } else {
                if (i4 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                m16814getProductSelectionGsIncomeHeaderTitleJxLJQgU = MfSSmithersKey.INSTANCE.m16802getProductSelectionGsGrowthHeaderTitleJxLJQgU();
                m16813getProductSelectionGsIncomeHeaderMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m16801getProductSelectionGsGrowthHeaderMarkdownJxLJQgU();
                i = R.drawable.ic_gs_discover_growth;
            }
            int i5 = i;
            mutableStateFlow = this.this$0.headerStateFlow;
            mutableStateFlow.setValue(new ProductSelectionHeaderViewHolderModel(MfS.INSTANCE.m12700smithersCeaDx_A(m16814getProductSelectionGsIncomeHeaderTitleJxLJQgU, new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(m16813getProductSelectionGsIncomeHeaderMarkdownJxLJQgU, new MfSParam[0]), i5, null, ViewHolderState.LOADING, false, 40, null));
            mutableStateFlow2 = this.this$0.certificatesStateFlow;
            IntRange until = RangesKt.until(0, 3);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                ((IntIterator) it).nextInt();
                arrayList.add(new ProductSelectionViewHolderModel(ViewHolderState.LOADING, null, 2, null));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(m16814getProductSelectionGsIncomeHeaderTitleJxLJQgU);
            this.L$1 = SpillingKt.nullOutSpilledVariable(m16813getProductSelectionGsIncomeHeaderMarkdownJxLJQgU);
            this.I$0 = i5;
            this.label = 1;
            if (mutableStateFlow2.emit(arrayList, this) != coroutine_suspended) {
                str = m16813getProductSelectionGsIncomeHeaderMarkdownJxLJQgU;
                str2 = m16814getProductSelectionGsIncomeHeaderTitleJxLJQgU;
                i2 = i5;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        i2 = this.I$0;
        str = (String) this.L$1;
        str2 = (String) this.L$0;
        ResultKt.throwOnFailure(obj);
        mutableStateFlow3 = this.this$0.faqListStateFlow;
        ViewHolderState viewHolderState = ViewHolderState.READY;
        getAdviceAndExecutionProductFaqListUseCase = this.this$0.getAdviceAndExecutionProductFaqListUseCase;
        this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
        this.L$1 = SpillingKt.nullOutSpilledVariable(str);
        this.I$0 = i2;
        this.label = 2;
    }
}
