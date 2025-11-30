package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.sections.pension.add.AddPensionEvent;
import com.moneyfarm.sections.pension.add.AddPensionState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.push.g;
import java.util.ArrayList;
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
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AddPensionViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.add.AddPensionViewModel$cancelRequest$1", f = "AddPensionViewModel.kt", i = {3, 4, 4, 4, 5, 5, 5, 6, 6, 6}, l = {332, 334, 338, 340, 346, 347, 353}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, g.h, "$i$a$-let-AddPensionViewModel$cancelRequest$1$2", OnfidoLauncher.KEY_RESULT, g.h, "$i$a$-let-AddPensionViewModel$cancelRequest$1$2", OnfidoLauncher.KEY_RESULT, g.h, "$i$a$-let-AddPensionViewModel$cancelRequest$1$2"}, s = {"L$0", "L$0", "L$2", "I$0", "L$0", "L$2", "I$0", "L$0", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class AddPensionViewModel$cancelRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $createNewAfterCancel;
    final /* synthetic */ String $fctRequestId;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ AddPensionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddPensionViewModel$cancelRequest$1(AddPensionViewModel addPensionViewModel, String str, boolean z, Continuation<? super AddPensionViewModel$cancelRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = addPensionViewModel;
        this.$fctRequestId = str;
        this.$createNewAfterCancel = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddPensionViewModel$cancelRequest$1(this.this$0, this.$fctRequestId, this.$createNewAfterCancel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddPensionViewModel$cancelRequest$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d7, code lost:
    
        if (r2.emit(com.moneyfarm.sections.pension.add.AddPensionEvent.Error.INSTANCE, r20) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0096, code lost:
    
        if (r2.emit(com.moneyfarm.sections.pension.add.AddPensionEvent.Error.INSTANCE, r20) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b4, code lost:
    
        if (r2 == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x007a, code lost:
    
        if (r2 == r1) goto L62;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x01c4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PensionRepository pensionRepository;
        Object deleteFindCheckAndTransferRequest;
        PensionRepository pensionRepository2;
        Object findCheckAndTransferRequests;
        MutableSharedFlow mutableSharedFlow;
        Either either;
        ArrayList arrayList;
        AddPensionViewModel addPensionViewModel;
        MutableStateFlow mutableStateFlow;
        boolean z;
        MutableStateFlow mutableStateFlow2;
        AddPensionViewModel addPensionViewModel2;
        boolean z2;
        List items;
        MutableSharedFlow mutableSharedFlow2;
        MutableSharedFlow mutableSharedFlow3;
        AddPensionEvent.UpdatedRequestList updatedRequestList;
        boolean z3;
        AddPensionViewModel addPensionViewModel3;
        Pension pension;
        List list;
        Pension pension2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = 0;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                pensionRepository = this.this$0.pensionRepository;
                this.label = 1;
                deleteFindCheckAndTransferRequest = pensionRepository.deleteFindCheckAndTransferRequest(this.$fctRequestId, this);
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                deleteFindCheckAndTransferRequest = obj;
                Either either2 = (Either) deleteFindCheckAndTransferRequest;
                if (either2 instanceof Either.Left) {
                    mutableSharedFlow = this.this$0._event;
                    this.label = 2;
                    break;
                } else if (either2 instanceof Either.Right) {
                    pensionRepository2 = this.this$0.pensionRepository;
                    this.label = 3;
                    findCheckAndTransferRequests = pensionRepository2.getFindCheckAndTransferRequests(FindCheckTransferEntity.Status.DRAFT.getKey(), this);
                    break;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                return coroutine_suspended;
            case 2:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure(obj);
                findCheckAndTransferRequests = obj;
                either = (Either) findCheckAndTransferRequests;
                if (either instanceof Either.Left) {
                    mutableSharedFlow2 = this.this$0._event;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    this.label = 4;
                    break;
                } else {
                    if (!(either instanceof Either.Right)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    PaginateEntity paginateEntity = (PaginateEntity) ((Either.Right) either).getOrNull();
                    if (paginateEntity == null || (items = paginateEntity.getItems()) == null) {
                        arrayList = null;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : items) {
                            if (((FindCheckTransferEntity) obj2).getStatus() == FindCheckTransferEntity.Status.DRAFT) {
                                arrayList2.add(obj2);
                            }
                        }
                        arrayList = arrayList2;
                    }
                    addPensionViewModel = this.this$0;
                    boolean z4 = this.$createNewAfterCancel;
                    List list2 = arrayList;
                    if (list2 == null || list2.isEmpty()) {
                        mutableStateFlow = addPensionViewModel._currentRequests;
                        List emptyList = CollectionsKt.emptyList();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$1 = addPensionViewModel;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
                        this.Z$0 = z4;
                        this.I$0 = 0;
                        this.label = 7;
                        if (mutableStateFlow.emit(emptyList, this) != coroutine_suspended) {
                            z = z4;
                            if (!z) {
                                addPensionViewModel.pension = new Pension(null, false, null, null, null, null, null, null, null, null, null, 2047, null);
                                pension2 = addPensionViewModel.pension;
                                addPensionViewModel.navigateTo(new AddPensionState.PensionProviderSelect(pension2, false));
                            } else {
                                addPensionViewModel.navigateTo(new AddPensionState.Empty(false));
                            }
                            list = addPensionViewModel.navigationHistory;
                            list.clear();
                            return Unit.INSTANCE;
                        }
                    } else {
                        mutableStateFlow2 = addPensionViewModel._currentRequests;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$1 = addPensionViewModel;
                        this.L$2 = arrayList;
                        this.Z$0 = z4;
                        this.I$0 = 0;
                        this.label = 5;
                        if (mutableStateFlow2.emit(arrayList, this) != coroutine_suspended) {
                            addPensionViewModel2 = addPensionViewModel;
                            z2 = z4;
                            mutableSharedFlow3 = addPensionViewModel2._event;
                            updatedRequestList = new AddPensionEvent.UpdatedRequestList(arrayList);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                            this.L$1 = addPensionViewModel2;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
                            this.Z$0 = z2;
                            this.I$0 = i;
                            this.label = 6;
                            if (mutableSharedFlow3.emit(updatedRequestList, this) != coroutine_suspended) {
                                z3 = z2;
                                addPensionViewModel3 = addPensionViewModel2;
                                if (z3) {
                                    addPensionViewModel3.pension = new Pension(null, false, null, null, null, null, null, null, null, null, null, 2047, null);
                                    pension = addPensionViewModel3.pension;
                                    addPensionViewModel3.navigateTo(new AddPensionState.PensionProviderSelect(pension, true));
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 4:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 5:
                i = this.I$0;
                z2 = this.Z$0;
                arrayList = (List) this.L$2;
                addPensionViewModel2 = (AddPensionViewModel) this.L$1;
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutableSharedFlow3 = addPensionViewModel2._event;
                updatedRequestList = new AddPensionEvent.UpdatedRequestList(arrayList);
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.L$1 = addPensionViewModel2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.Z$0 = z2;
                this.I$0 = i;
                this.label = 6;
                if (mutableSharedFlow3.emit(updatedRequestList, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 6:
                z3 = this.Z$0;
                addPensionViewModel3 = (AddPensionViewModel) this.L$1;
                ResultKt.throwOnFailure(obj);
                if (z3) {
                }
                return Unit.INSTANCE;
            case 7:
                z = this.Z$0;
                addPensionViewModel = (AddPensionViewModel) this.L$1;
                ResultKt.throwOnFailure(obj);
                if (!z) {
                }
                list = addPensionViewModel.navigationHistory;
                list.clear();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
