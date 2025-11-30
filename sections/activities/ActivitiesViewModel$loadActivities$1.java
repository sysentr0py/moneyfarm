package com.moneyfarm.sections.activities;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.core.interactors.activities.GetActivitiesUseCase;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.activities.ActivitiesViewModel;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ActivitiesViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.activities.ActivitiesViewModel$loadActivities$1", f = "ActivitiesViewModel.kt", i = {1, 2}, l = {124, 131, 136}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT}, s = {"L$0", "L$0"})
/* loaded from: classes10.dex */
public final class ActivitiesViewModel$loadActivities$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ActivitiesViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivitiesViewModel$loadActivities$1(ActivitiesViewModel activitiesViewModel, Continuation<? super ActivitiesViewModel$loadActivities$1> continuation) {
        super(2, continuation);
        this.this$0 = activitiesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActivitiesViewModel$loadActivities$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ActivitiesViewModel$loadActivities$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        if (r2 == r1) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        GetActivitiesUseCase getActivitiesUseCase;
        ActivitiesViewModel.Date date;
        Set set;
        Set set2;
        Object invoke$default;
        Either either;
        MutableLiveData mutableLiveData;
        Object emptyState$default;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        Object emptyState$default2;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        MutableLiveData mutableLiveData6;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            getActivitiesUseCase = this.this$0.getActivitiesUseCase;
            date = this.this$0.mAppliedDateFilter;
            String fromDate = date.getFromDate();
            set = this.this$0.mAppliedDestinationFilters;
            set2 = this.this$0.mAppliedCategoryFilters;
            this.label = 1;
            invoke$default = GetActivitiesUseCase.invoke$default(getActivitiesUseCase, 0, 0, fromDate, null, set, set2, this, 11, null);
        } else {
            if (i != 1) {
                if (i == 2) {
                    mutableLiveData4 = (MutableLiveData) this.L$1;
                    either = (Either) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    emptyState$default2 = obj;
                    mutableLiveData4.postValue(emptyState$default2);
                    mutableLiveData5 = this.this$0.mEntriesLiveData;
                    mutableLiveData5.postValue(new LiveDataResult.Success(((Either.Right) either).getValue()));
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableLiveData2 = (MutableLiveData) this.L$1;
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                emptyState$default = obj;
                mutableLiveData2.postValue(emptyState$default);
                mutableLiveData6 = this.this$0.mEntriesLiveData;
                mutableLiveData6.postValue(new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue()));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            invoke$default = obj;
        }
        either = (Either) invoke$default;
        if (either instanceof Either.Right) {
            mutableLiveData3 = this.this$0.mEmptyStateLiveData;
            this.L$0 = either;
            this.L$1 = mutableLiveData3;
            this.label = 2;
            emptyState$default2 = ActivitiesViewModel.getEmptyState$default(this.this$0, (List) ((Either.Right) either).getValue(), false, this, 2, null);
            if (emptyState$default2 != coroutine_suspended) {
                mutableLiveData4 = mutableLiveData3;
                mutableLiveData4.postValue(emptyState$default2);
                mutableLiveData5 = this.this$0.mEntriesLiveData;
                mutableLiveData5.postValue(new LiveDataResult.Success(((Either.Right) either).getValue()));
                return Unit.INSTANCE;
            }
        } else if (either instanceof Either.Left) {
            mutableLiveData = this.this$0.mEmptyStateLiveData;
            this.L$0 = either;
            this.L$1 = mutableLiveData;
            this.label = 3;
            emptyState$default = ActivitiesViewModel.getEmptyState$default(this.this$0, null, true, this, 1, null);
            if (emptyState$default != coroutine_suspended) {
                mutableLiveData2 = mutableLiveData;
                mutableLiveData2.postValue(emptyState$default);
                mutableLiveData6 = this.this$0.mEntriesLiveData;
                mutableLiveData6.postValue(new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue()));
                return Unit.INSTANCE;
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return coroutine_suspended;
    }
}
