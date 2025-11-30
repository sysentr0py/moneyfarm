package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.pension.add.AddPensionState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.push.g;
import defpackage.read;
import java.util.List;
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
/* compiled from: AddPensionViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.add.AddPensionViewModel$getCurrentRequests$1", f = "AddPensionViewModel.kt", i = {1, 1, 1, 2, 2, 2}, l = {263, 271, 275}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, g.h, "$i$a$-let-AddPensionViewModel$getCurrentRequests$1$1", OnfidoLauncher.KEY_RESULT, g.h, "$i$a$-let-AddPensionViewModel$getCurrentRequests$1$1"}, s = {"L$0", "L$2", "I$0", "L$0", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class AddPensionViewModel$getCurrentRequests$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AddPensionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddPensionViewModel$getCurrentRequests$1(AddPensionViewModel addPensionViewModel, Continuation<? super AddPensionViewModel$getCurrentRequests$1> continuation) {
        super(2, continuation);
        this.this$0 = addPensionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddPensionViewModel$getCurrentRequests$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddPensionViewModel$getCurrentRequests$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0060, code lost:
    
        if (r2 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bb  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PensionRepository pensionRepository;
        Object findCheckAndTransferRequests;
        Either either;
        AddPensionViewModel addPensionViewModel;
        MutableStateFlow mutableStateFlow;
        List list;
        int i;
        AppRoute.RouteToFindCheckAndTransferJourney.Step step;
        AppRoute.RouteToFindCheckAndTransferJourney.Step step2;
        Object shouldShowTransferInfoItem;
        AddPensionViewModel addPensionViewModel2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            pensionRepository = this.this$0.pensionRepository;
            this.label = 1;
            findCheckAndTransferRequests = pensionRepository.getFindCheckAndTransferRequests(FindCheckTransferEntity.Status.DRAFT.getKey(), this);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    addPensionViewModel2 = (AddPensionViewModel) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    shouldShowTransferInfoItem = obj;
                    addPensionViewModel2.navigateTo(new AddPensionState.Review(false, ((Boolean) shouldShowTransferInfoItem).booleanValue()));
                    return Unit.INSTANCE;
                }
                i = this.I$0;
                list = (List) this.L$2;
                addPensionViewModel = (AddPensionViewModel) this.L$1;
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                step = addPensionViewModel.startStep;
                if (step != AppRoute.RouteToFindCheckAndTransferJourney.Step.ManualProvider) {
                    step2 = addPensionViewModel.startStep;
                    if (step2 != AppRoute.RouteToFindCheckAndTransferJourney.Step.CurrentlyContributing) {
                        if (!read.isNotNullOrEmpty(list)) {
                            addPensionViewModel.navigateTo(new AddPensionState.PensionProviderSelect(new Pension(null, false, null, null, null, null, null, null, null, null, null, 2047, null), false));
                        } else {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                            this.L$1 = addPensionViewModel;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                            this.I$0 = i;
                            this.label = 3;
                            shouldShowTransferInfoItem = addPensionViewModel.shouldShowTransferInfoItem(this);
                            if (shouldShowTransferInfoItem != coroutine_suspended) {
                                addPensionViewModel2 = addPensionViewModel;
                                addPensionViewModel2.navigateTo(new AddPensionState.Review(false, ((Boolean) shouldShowTransferInfoItem).booleanValue()));
                            }
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            findCheckAndTransferRequests = obj;
        }
        either = (Either) findCheckAndTransferRequests;
        if (either instanceof Either.Left) {
            this.this$0.navigateTo(new AddPensionState.Error(false));
            return Unit.INSTANCE;
        }
        if (!(either instanceof Either.Right)) {
            throw new NoWhenBranchMatchedException();
        }
        PaginateEntity paginateEntity = (PaginateEntity) ((Either.Right) either).getOrNull();
        List items = paginateEntity != null ? paginateEntity.getItems() : null;
        addPensionViewModel = this.this$0;
        mutableStateFlow = addPensionViewModel._currentRequests;
        List emptyList = items == null ? CollectionsKt.emptyList() : items;
        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
        this.L$1 = addPensionViewModel;
        this.L$2 = items;
        this.I$0 = 0;
        this.label = 2;
        if (mutableStateFlow.emit(emptyList, this) != coroutine_suspended) {
            list = items;
            i = 0;
            step = addPensionViewModel.startStep;
            if (step != AppRoute.RouteToFindCheckAndTransferJourney.Step.ManualProvider) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
