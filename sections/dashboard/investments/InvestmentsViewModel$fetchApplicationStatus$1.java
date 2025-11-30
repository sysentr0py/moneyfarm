package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchApplicationStatus$1", f = "InvestmentsViewModel.kt", i = {0}, l = {579}, m = "invokeSuspend", n = {"wizardType"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$fetchApplicationStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $applicationId;
    final /* synthetic */ ProductEntity $product;
    Object L$0;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* compiled from: InvestmentsViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductEntity.values().length];
            try {
                iArr[ProductEntity.GiaExecutionOnly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductEntity.IsaExecutionOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$fetchApplicationStatus$1(ProductEntity productEntity, InvestmentsViewModel investmentsViewModel, String str, Continuation<? super InvestmentsViewModel$fetchApplicationStatus$1> continuation) {
        super(2, continuation);
        this.$product = productEntity;
        this.this$0 = investmentsViewModel;
        this.$applicationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$fetchApplicationStatus$1(this.$product, this.this$0, this.$applicationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsViewModel$fetchApplicationStatus$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Wizard.Type type;
        Datamanager datamanager;
        Wizard.Type type2;
        MutableStateFlow mutableStateFlow;
        Object value;
        LiveDataResult liveDataResult;
        List list;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProductEntity productEntity = this.$product;
            int i2 = productEntity == null ? -1 : WhenMappings.$EnumSwitchMapping$0[productEntity.ordinal()];
            if (i2 == 1 || i2 == 2) {
                type = Wizard.Type.ShareInvesting;
            } else if (i2 == 3 || i2 == 4) {
                type = Wizard.Type.CreateSipp;
            } else {
                type = Wizard.Type.OnBoarding;
            }
            datamanager = this.this$0.dataManager;
            this.L$0 = type;
            this.label = 1;
            Object wizardFlows = datamanager.getWizardFlows(null, type, MapsKt.mapOf(TuplesKt.to("applicationId", this.$applicationId)), this);
            if (wizardFlows == coroutine_suspended) {
                return coroutine_suspended;
            }
            type2 = type;
            obj = wizardFlows;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Wizard.Type type3 = (Wizard.Type) this.L$0;
            ResultKt.throwOnFailure(obj);
            type2 = type3;
        }
        ApiResult apiResult = (ApiResult) obj;
        mutableStateFlow = this.this$0.mDashboardCardsFlow;
        InvestmentsViewModel investmentsViewModel = this.this$0;
        String str = this.$applicationId;
        do {
            value = mutableStateFlow.getValue();
            liveDataResult = (LiveDataResult) value;
            LiveDataResult.Success success = liveDataResult instanceof LiveDataResult.Success ? (LiveDataResult.Success) liveDataResult : null;
            if (success != null && (list = (List) success.getData()) != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    AbsDashboardViewHolderModel absDashboardViewHolderModel = (AbsDashboardViewHolderModel) obj2;
                    if ((absDashboardViewHolderModel instanceof PortfolioApplicationRow) && Intrinsics.areEqual(((PortfolioApplicationRow) absDashboardViewHolderModel).getPortfolioApplicationId(), str)) {
                        break;
                    }
                }
                PortfolioApplicationRow portfolioApplicationRow = obj2 instanceof PortfolioApplicationRow ? (PortfolioApplicationRow) obj2 : null;
                LiveDataResult update = portfolioApplicationRow != null ? investmentsViewModel.update(portfolioApplicationRow, str, (List<? extends AbsDashboardViewHolderModel>) list, (ApiResult<Wizard>) apiResult, type2) : null;
                if (update != null) {
                    liveDataResult = update;
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, liveDataResult));
        return Unit.INSTANCE;
    }
}
