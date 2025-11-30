package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$updateApplicationRowToLoading$1", f = "InvestmentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$updateApplicationRowToLoading$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $applicationId;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$updateApplicationRowToLoading$1(InvestmentsViewModel investmentsViewModel, String str, Continuation<? super InvestmentsViewModel$updateApplicationRowToLoading$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
        this.$applicationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$updateApplicationRowToLoading$1(this.this$0, this.$applicationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsViewModel$updateApplicationRowToLoading$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        LiveDataResult.Success success;
        List list;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0.mDashboardCardsFlow;
            String str = this.$applicationId;
            do {
                value = mutableStateFlow.getValue();
                success = (LiveDataResult) value;
                LiveDataResult.Success success2 = null;
                LiveDataResult.Success success3 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
                if (success3 != null && (list = (List) success3.getData()) != null) {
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
                    if (portfolioApplicationRow != null) {
                        int indexOf = list.indexOf(portfolioApplicationRow);
                        List mutableList = CollectionsKt.toMutableList((Collection) list);
                        mutableList.set(indexOf, PortfolioApplicationRow.copy$default(portfolioApplicationRow, null, null, null, null, null, null, null, null, null, null, null, null, ViewHolderState.LOADING, null, null, null, false, null, false, 520191, null));
                        success2 = new LiveDataResult.Success(mutableList);
                    }
                    if (success2 != null) {
                        success = success2;
                    }
                }
            } while (!mutableStateFlow.compareAndSet(value, success));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
